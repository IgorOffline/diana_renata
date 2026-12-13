import java.util.stream.Collectors;

import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

public class Main {
    public static void main(String[] args) throws Exception {
        String path = args.length > 0 ? args[0] : "input.txt";

        CharStream input = CharStreams.fromFileName(path);
        DianaRenataLexer lexer = new DianaRenataLexer(input);
        DianaRenataParser parser = new DianaRenataParser(new CommonTokenStream(lexer));
        ParseTree tree = parser.file();

        MultiplyVisitor visitor = new MultiplyVisitor(10);
        visitor.visit(tree);

        System.out.println(visitor.getResults().stream()
                .map(String::valueOf)
                .collect(Collectors.joining(" ")));
    }
}
