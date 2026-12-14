import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Emits Rust source from a DianaRenata parse tree */
public class RustVisitor extends DianaRenataBaseVisitor<Void> {

  private static final String INDENT = "    ";

  // gfx_main window settings (macroquad)
  private static final int GFX_WIDTH = 1152;
  private static final int GFX_HEIGHT = 648;
  private static final String GFX_BACKGROUND = "macroquad::color::DARKBLUE";

  /** Functions with these names are not emitted: their bodies run every frame of gfx_main */
  private static final Set<String> GFX_HOOKS = Set.of("gfx_key_down");

  private final StringBuilder out = new StringBuilder();
  private final Map<String, DianaRenataParser.FunctionContext> hooks = new LinkedHashMap<>();
  private int depth = 0;
  private boolean inGfx = false;
  private boolean hooksEmitted = false;
  private boolean closeAfterSeen = false;

  @Override
  public Void visitFile(DianaRenataParser.FileContext ctx) {
    // gfx_main is Rust's `main`, so it clashes with a plain `main`
    Map<String, Integer> defined = new HashMap<>();
    for (var fn : ctx.function()) {
      String name = rustName(fn);
      Integer first = defined.putIfAbsent(name, fn.start.getLine());
      if (first != null) {
        throw CompileError.at(fn, "function '" + name + "' already defined on line " + first);
      }
    }

    for (var fn : ctx.function()) {
      if (fn.header() instanceof DianaRenataParser.PlainHeaderContext h
          && GFX_HOOKS.contains(h.name.getText())) {
        expectEnd(fn, h.name.getText());
        hooks.put(h.name.getText(), fn);
      }
    }
    for (var fn : ctx.function()) {
      if (!hooks.containsValue(fn)) {
        visit(fn);
      }
    }
    if (!hooks.isEmpty() && !hooksEmitted) {
      throw CompileError.at(
          hooks.values().iterator().next(),
          String.join(", ", hooks.keySet()) + " needs a gfx_main with close_after to run in");
    }
    return null;
  }

  /** `name di ... do name` -> fn name() { ... } */
  @Override
  public Void visitFunction(DianaRenataParser.FunctionContext ctx) {
    switch (ctx.header()) {
      case DianaRenataParser.PlainHeaderContext h -> {
        String name = h.name.getText();
        expectEnd(ctx, name);
        line("fn " + name + "() {");
      }
      // `gfx_main as title di ... do main` -> macroquad window + async main
      case DianaRenataParser.GfxHeaderContext h -> {
        expectEnd(ctx, "main");
        inGfx = true;
        closeAfterSeen = false;
        windowConf(h.title.getText());
        line("#[macroquad::main(window_conf)]");
        line("async fn main() {");
      }
      default -> throw CompileError.at(ctx, "unknown header: " + ctx.header().getText());
    }

    block(ctx.statement());
    line("}");
    inGfx = false;
    return null;
  }

  /** print_line "..."_str -> println!("..."); print_line x -> println!("{}", x); */
  @Override
  public Void visitPrintLine(DianaRenataParser.PrintLineContext ctx) {
    String args =
        ctx.expr() instanceof DianaRenataParser.StrExprContext
            ? rust(ctx.expr())
            : "\"{}\", " + rust(ctx.expr());
    line("println!(" + args + ");");
    return null;
  }

  /** val x to 10_i32 -> let x = 10i32; */
  @Override
  public Void visitValDecl(DianaRenataParser.ValDeclContext ctx) {
    line("let " + ctx.ID().getText() + " = " + rust(ctx.expr()) + ";");
    return null;
  }

  /** if <cond> di ... do if -> if <cond> { ... } */
  @Override
  public Void visitIfStmt(DianaRenataParser.IfStmtContext ctx) {
    line("if " + rust(ctx.cond()) + " {");
    block(ctx.statement());
    line("}");
    return null;
  }

  /**
   * close_after 1_250_ms [with di ... do close_after] -> frame loop that runs the gfx hooks every
   * frame, then the body once the time is up, and exits
   */
  @Override
  public Void visitCloseAfter(DianaRenataParser.CloseAfterContext ctx) {
    // It opens the frame loop, so it must sit directly in gfx_main, and only once
    boolean topLevelOfGfxMain =
        ctx.getParent().getParent() instanceof DianaRenataParser.FunctionContext fn
            && fn.header() instanceof DianaRenataParser.GfxHeaderContext;
    if (!topLevelOfGfxMain) {
      throw CompileError.at(ctx, "close_after must be a top-level statement of gfx_main");
    }
    if (closeAfterSeen) {
      throw CompileError.at(ctx, "gfx_main can only have one close_after");
    }
    closeAfterSeen = true;
    long millis = intValue(ctx.millis.getText());

    line("let gfx_start_time = macroquad::time::get_time();");
    blank();
    line("loop {");
    depth++;
    line("macroquad::window::clear_background(" + GFX_BACKGROUND + ");");
    blank();
    for (var hook : hooks.values()) {
      hook.statement().forEach(this::visit);
      blank();
    }
    hooksEmitted = true;
    line("if macroquad::time::get_time() - gfx_start_time >= " + seconds(millis) + " {");
    block(ctx.statement());
    depth++;
    line("break;");
    depth--;
    line("}");
    blank();
    line("macroquad::window::next_frame().await;");
    depth--;
    line("}");
    return null;
  }

  private void windowConf(String title) {
    line("fn window_conf() -> macroquad::window::Conf {");
    depth++;
    line("macroquad::window::Conf {");
    depth++;
    line("window_title: \"" + title + "\".to_owned(),");
    line("window_width: " + GFX_WIDTH + ",");
    line("window_height: " + GFX_HEIGHT + ",");
    line("window_resizable: false,");
    line("fullscreen: false,");
    line("..Default::default()");
    depth--;
    line("}");
    depth--;
    line("}");
    blank();
  }

  private void block(List<DianaRenataParser.StatementContext> statements) {
    depth++;
    statements.forEach(this::visit);
    depth--;
  }

  private void line(String text) {
    out.append(INDENT.repeat(depth)).append(text).append('\n');
  }

  private void blank() {
    out.append('\n');
  }

  private void requireGfx(org.antlr.v4.runtime.ParserRuleContext ctx, String what) {
    if (!inGfx) {
      throw CompileError.at(ctx, what + " is only allowed in gfx_main or a gfx hook");
    }
  }

  /** `do <name>` must repeat the function's name (`main` for gfx_main) */
  private static void expectEnd(DianaRenataParser.FunctionContext ctx, String name) {
    if (!name.equals(ctx.end.getText())) {
      throw CompileError.at(
          ctx.end,
          "function '"
              + name
              + "' must be closed with 'do "
              + name
              + "', not 'do "
              + ctx.end.getText()
              + "'");
    }
  }

  private static String rustName(DianaRenataParser.FunctionContext fn) {
    return fn.header() instanceof DianaRenataParser.PlainHeaderContext h
        ? h.name.getText()
        : "main";
  }

  private String rust(DianaRenataParser.CondContext cond) {
    return switch (cond) {
      // gfx_key eq key_w -> macroquad::input::is_key_down(macroquad::input::KeyCode::W)
      case DianaRenataParser.KeyDownCondContext k -> {
        requireGfx(k, "gfx_key");
        yield "macroquad::input::is_key_down(macroquad::input::KeyCode::" + keyCode(k.key) + ")";
      }
      default -> throw CompileError.at(cond, "unknown condition: " + cond.getText());
    };
  }

  /** key_w -> W, key_space -> Space */
  private static String keyCode(org.antlr.v4.runtime.Token key) {
    String text = key.getText();
    if (!text.startsWith("key_") || text.length() == "key_".length()) {
      throw CompileError.at(key, "expected a key like key_w, got '" + text + "'");
    }
    String name = text.substring("key_".length());
    return name.length() == 1
        ? name.toUpperCase()
        : Character.toUpperCase(name.charAt(0)) + name.substring(1);
  }

  private static String rust(DianaRenataParser.ExprContext expr) {
    return switch (expr) {
      // "..."_str -> "..."
      case DianaRenataParser.StrExprContext s -> s.STR().getText().replaceFirst("_str$", "");
      // 10_i32 -> 10i32, 1_250_u32 -> 1250u32
      case DianaRenataParser.IntExprContext i -> i.INT().getText().replace("_", "");
      case DianaRenataParser.IdExprContext id -> id.ID().getText();
      default -> throw CompileError.at(expr, "unknown expression: " + expr.getText());
    };
  }

  /** 1_250_ms -> 1250 (drops the suffix and digit separators) */
  private static long intValue(String literal) {
    return Long.parseLong(literal.substring(0, literal.lastIndexOf('_')).replace("_", ""));
  }

  /** 1250 ms -> "1.250" (seconds, as an f64 literal) */
  private static String seconds(long millis) {
    return String.format("%d.%03d", millis / 1000, millis % 1000);
  }

  public String getOutput() {
    return out.toString();
  }
}
