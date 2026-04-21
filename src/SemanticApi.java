import java.io.IOException;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.ParseTree;

public class SemanticApi {

    public static void main(String[] args) throws IOException {
        java.util.Scanner scanner = new java.util.Scanner(System.in, "UTF-8");
        StringBuilder sbInput = new StringBuilder();
        if (scanner.hasNextLine()) {
            sbInput.append(scanner.nextLine());
        }
        
        String inputSentence = sbInput.toString();
        if (inputSentence.isEmpty()) {
            return;
        }

        // Use UTF-8 for output as well
        java.io.PrintStream out = new java.io.PrintStream(System.out, true, "UTF-8");
        System.setOut(out);

        CharStream ip = CharStreams.fromString(inputSentence);

        // HINDI LEXER
        gram lexer = new gram(ip);
        CommonTokenStream tokStream = new CommonTokenStream(lexer);

        // HINDI PARSER
        grammParser parser = new grammParser(tokStream);
        ParseTree tree = parser.prog();

        // SEMANTIC ANALYSIS (VISITOR)
        HindiSemanticVisitor visitor = new HindiSemanticVisitor();
        String result = visitor.visit(tree);

        // Build a JSON-like representation
        // For simplicity, we'll return the visitor's textual output for now,
        // but let's also output the parse tree structure as JSON.
        
        String treeJson = buildTreeJson(tree, parser);
        
        System.out.println("{");
        System.out.println("  \"report\": \"" + escapeJson(result) + "\",");
        System.out.println("  \"tree\": " + treeJson);
        System.out.println("}");
    }

    private static String buildTreeJson(ParseTree tree, Parser parser) {
        StringBuilder sb = new StringBuilder();
        sb.append("{ \"name\": \"").append(escapeJson(tree.getClass().getSimpleName().replace("Context", ""))).append("\",");
        
        String text = tree.getText();
        if (tree.getChildCount() == 0) {
            sb.append(" \"text\": \"").append(escapeJson(text)).append("\"");
        } else {
            sb.append(" \"children\": [");
            for (int i = 0; i < tree.getChildCount(); i++) {
                sb.append(buildTreeJson(tree.getChild(i), parser));
                if (i < tree.getChildCount() - 1) sb.append(",");
            }
            sb.append("]");
        }
        sb.append("}");
        return sb.toString();
    }

    private static String escapeJson(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r");
    }
}
