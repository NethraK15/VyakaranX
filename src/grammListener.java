// Generated from gramm.g4 by ANTLR 4.10.1
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link grammParser}.
 */
public interface grammListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link grammParser#prog}.
	 * @param ctx the parse tree
	 */
	void enterProg(grammParser.ProgContext ctx);
	/**
	 * Exit a parse tree produced by {@link grammParser#prog}.
	 * @param ctx the parse tree
	 */
	void exitProg(grammParser.ProgContext ctx);
	/**
	 * Enter a parse tree produced by the {@code GenericSentence}
	 * labeled alternative in {@link grammParser#sentence}.
	 * @param ctx the parse tree
	 */
	void enterGenericSentence(grammParser.GenericSentenceContext ctx);
	/**
	 * Exit a parse tree produced by the {@code GenericSentence}
	 * labeled alternative in {@link grammParser#sentence}.
	 * @param ctx the parse tree
	 */
	void exitGenericSentence(grammParser.GenericSentenceContext ctx);
	/**
	 * Enter a parse tree produced by {@link grammParser#pronoun}.
	 * @param ctx the parse tree
	 */
	void enterPronoun(grammParser.PronounContext ctx);
	/**
	 * Exit a parse tree produced by {@link grammParser#pronoun}.
	 * @param ctx the parse tree
	 */
	void exitPronoun(grammParser.PronounContext ctx);
	/**
	 * Enter a parse tree produced by {@link grammParser#endVerb}.
	 * @param ctx the parse tree
	 */
	void enterEndVerb(grammParser.EndVerbContext ctx);
	/**
	 * Exit a parse tree produced by {@link grammParser#endVerb}.
	 * @param ctx the parse tree
	 */
	void exitEndVerb(grammParser.EndVerbContext ctx);
}