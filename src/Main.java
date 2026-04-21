import java.io.IOException;
import java.util.Arrays;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.UIManager;
import javax.swing.plaf.FontUIResource;
import java.awt.Font;

import org.antlr.v4.gui.TreeViewer;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;

public class Main {

    public static void main(String[] args) throws IOException {

        // =============================
        // FORCE SWING UNICODE HINDI FONT
        // =============================
        Font hindiFont = new Font("Nirmala UI", Font.PLAIN, 16);

        UIManager.put("Label.font", new FontUIResource(hindiFont));
        UIManager.put("Tree.font", new FontUIResource(hindiFont));
        UIManager.put("Panel.font", new FontUIResource(hindiFont));
        UIManager.put("ToolTip.font", new FontUIResource(hindiFont));

        // =============================
        // READ INPUT FILE (from src)
        // =============================
        CharStream ip = CharStreams.fromStream(
                Main.class.getResourceAsStream("/wordnet_test_input")
        );

        // =============================
        // HINDI LEXER
        // =============================
        gram lexer = new gram(ip);
        Token token;

        System.out.println("===== TOKENS =====");
        while ((token = lexer.nextToken()).getType() != Token.EOF) {
            System.out.println(
                "line " + token.getLine() + ":" + token.getStartIndex() +
                " token <" + token.getType() + ", " + token.getText() + ">"
            );
        }

        lexer.reset();

        // =============================
        // HINDI PARSER
        // =============================
        CommonTokenStream tokStream = new CommonTokenStream(lexer);
        grammParser parser = new grammParser(tokStream);

        ParseTree tree = parser.prog();

        System.out.println("\nParse tree as String:\n" + tree.toStringTree(parser));

        // =============================
        // SEMANTIC ANALYSIS (VISITOR)
        // =============================
        System.out.println("\n" + "=".repeat(65));
        System.out.println("            FINAL SEMANTIC ANALYSIS REPORT           ");
        System.out.println("=".repeat(65));
        
        HindiSemanticVisitor visitor = new HindiSemanticVisitor();
        String result = visitor.visit(tree);
        
        if (result == null || result.isEmpty()) {
            System.out.println("| NO SEMANTIC ACTIONS WERE TRIGGERED OR ANALYZED.     |");
        } else {
            System.out.println(result);
        }
        
        System.out.println("=".repeat(65));
        System.out.println("            END OF SEMANTIC ANALYSIS                 ");
        System.out.println("=".repeat(65));

        // =============================
        // PARSE TREE VISUALIZATION (Clean Layout)
        // =============================
        JFrame frame = new JFrame("Hindi Language Parse Tree - Visualization");
        
        TreeViewer viewer = new TreeViewer(
                Arrays.asList(parser.getRuleNames()), tree);

        // Adjust font and scale for better visibility
        viewer.setFont(new Font("Nirmala UI", Font.PLAIN, 14));
        viewer.setScale(1.2); 

        // Wrap in JScrollPane to prevent "congested" overlapping
        javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(viewer);
        scrollPane.setHorizontalScrollBarPolicy(javax.swing.JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setVerticalScrollBarPolicy(javax.swing.JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        
        frame.getContentPane().add(scrollPane);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Use a set size for a clean first view
        frame.setSize(1200, 800);
        frame.setLocationRelativeTo(null); // Center on screen
        frame.setVisible(true);
    }
}