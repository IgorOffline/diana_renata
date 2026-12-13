import java.util.ArrayList;
import java.util.List;

public class MultiplyVisitor extends DianaRenataBaseVisitor<Void> {

    private final long factor;
    private final List<Long> results = new ArrayList<>();

    public MultiplyVisitor(long factor) {
        this.factor = factor;
    }

    @Override
    public Void visitNumber(DianaRenataParser.NumberContext ctx) {
        long value = Long.parseLong(ctx.NUMBER().getText());
        results.add(value * factor);
        return null;
    }

    public List<Long> getResults() {
        return results;
    }
}
