/** Emits Rust source from a DianaRenata parse tree */
public class RustVisitor extends DianaRenataBaseVisitor<Void> {

  private static final String INDENT = "    ";

  // gfx_main window settings (macroquad)
  private static final int GFX_WIDTH = 1152;
  private static final int GFX_HEIGHT = 648;
  private static final String GFX_BACKGROUND = "macroquad::color::DARKBLUE";

  private final StringBuilder out = new StringBuilder();
  private int depth = 0;
  private boolean inGfx = false;

  /** `name di ... do name` -> fn name() { ... } */
  @Override
  public Void visitFunction(DianaRenataParser.FunctionContext ctx) {
    String end = ctx.end.getText();

    switch (ctx.header()) {
      case DianaRenataParser.PlainHeaderContext h -> {
        String name = h.name.getText();
        expectEnd(ctx, name, end);
        line("fn " + name + "() {");
      }
      // `gfx_main as title di ... do main` -> macroquad window + async main
      case DianaRenataParser.GfxHeaderContext h -> {
        expectEnd(ctx, "main", end);
        inGfx = true;
        windowConf(h.title.getText());
        line("#[macroquad::main(window_conf)]");
        line("async fn main() {");
      }
      default -> throw new IllegalStateException("unknown header: " + ctx.header().getText());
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

  /** close_after 1_250_ms with di ... do close_after -> frame loop that runs the body and exits */
  @Override
  public Void visitCloseAfter(DianaRenataParser.CloseAfterContext ctx) {
    if (!inGfx) {
      throw new IllegalStateException(
          String.format("line %d: close_after is only allowed in gfx_main", ctx.start.getLine()));
    }
    long millis = intValue(ctx.millis.getText());

    line("let gfx_start_time = macroquad::time::get_time();");
    blank();
    line("loop {");
    depth++;
    line("macroquad::window::clear_background(" + GFX_BACKGROUND + ");");
    blank();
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

  private void block(java.util.List<DianaRenataParser.StatementContext> statements) {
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

  private static void expectEnd(DianaRenataParser.FunctionContext ctx, String name, String end) {
    if (!name.equals(end)) {
      throw new IllegalStateException(
          String.format(
              "line %d: function '%s' closed with 'do %s'", ctx.end.getLine(), name, end));
    }
  }

  private static String rust(DianaRenataParser.ExprContext expr) {
    return switch (expr) {
      // "..."_str -> "..."
      case DianaRenataParser.StrExprContext s -> s.STR().getText().replaceFirst("_str$", "");
      // 10_i32 -> 10i32, 1_250_u32 -> 1250u32
      case DianaRenataParser.IntExprContext i -> i.INT().getText().replace("_", "");
      case DianaRenataParser.IdExprContext id -> id.ID().getText();
      default -> throw new IllegalStateException("unknown expression: " + expr.getText());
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
