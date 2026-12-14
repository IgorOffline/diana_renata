import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import org.antlr.v4.runtime.BailErrorStrategy;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

public class Main {
  public static void main(String[] args) throws Exception {
    if (args.length == 0) {
      System.err.println("usage: Main <input.dren> [output.rs]");
      System.exit(2);
    }
    String inPath = args[0];
    String outPath = args.length > 1 ? args[1] : null;

    CharStream input = CharStreams.fromFileName(inPath);
    DianaRenataLexer lexer = new DianaRenataLexer(input);
    DianaRenataParser parser = new DianaRenataParser(new CommonTokenStream(lexer));
    parser.setErrorHandler(new BailErrorStrategy());
    ParseTree tree = parser.file();

    RustVisitor visitor = new RustVisitor();
    visitor.visit(tree);
    String rust = visitor.getOutput();

    if (outPath == null) {
      System.out.print(rust);
    } else {
      Files.writeString(Path.of(outPath), rust, StandardCharsets.UTF_8);
      System.out.println("wrote " + outPath);
    }
  }
}
