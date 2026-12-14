/** Emits Rust source from a DianaRenata parse tree. */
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

  @Override
  public Void visitPrintLine(DianaRenataParser.PrintLineContext ctx) {
    String token = ctx.STR().getText();
    // "..."_str -> "..."
    String literal = token.substring(0, token.length() - "_str".length());
    out.append(INDENT).append("println!(").append(literal).append(");\n");
    return null;
  }

  public String getOutput() {
    return out.toString();
  }
}
