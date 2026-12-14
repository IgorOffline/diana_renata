/** Emits Rust source from a DianaRenata parse tree */
public class RustVisitor extends DianaRenataBaseVisitor<Void> {

  private static final String INDENT = "    ";

  private final StringBuilder out = new StringBuilder();

  @Override
  public Void visitFunction(DianaRenataParser.FunctionContext ctx) {
    String name = ctx.name.getText();
    String end = ctx.end.getText();
    if (!name.equals(end)) {
      throw new IllegalStateException(
          String.format(
              "line %d: function '%s' closed with 'do %s'", ctx.end.getLine(), name, end));
    }

    out.append("fn ").append(name).append("() {\n");
    visitChildren(ctx);
    out.append("}\n");
    return null;
  }

  /** print_line "..."_str -> println!("..."); print_line x -> println!("{}", x); */
  @Override
  public Void visitPrintLine(DianaRenataParser.PrintLineContext ctx) {
    String args =
        ctx.expr() instanceof DianaRenataParser.StrExprContext
            ? rust(ctx.expr())
            : "\"{}\", " + rust(ctx.expr());
    out.append(INDENT).append("println!(").append(args).append(");\n");
    return null;
  }

  /** val x to 10_i32 -> let x = 10i32; */
  @Override
  public Void visitValDecl(DianaRenataParser.ValDeclContext ctx) {
    out.append(INDENT)
        .append("let ")
        .append(ctx.ID().getText())
        .append(" = ")
        .append(rust(ctx.expr()))
        .append(";\n");
    return null;
  }

  private static String rust(DianaRenataParser.ExprContext expr) {
    return switch (expr) {
      // "..."_str -> "..."
      case DianaRenataParser.StrExprContext s -> s.STR().getText().replaceFirst("_str$", "");
      // 10_i32 -> 10i32
      case DianaRenataParser.IntExprContext i -> i.INT().getText().replace("_", "");
      case DianaRenataParser.IdExprContext id -> id.ID().getText();
      default -> throw new IllegalStateException("unknown expression: " + expr.getText());
    };
  }

  public String getOutput() {
    return out.toString();
  }
}
