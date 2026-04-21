// Generated from gramm.g4 by ANTLR 4.10.1
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link grammParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface grammVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link grammParser#prog}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProg(grammParser.ProgContext ctx);
	/**
	 * Visit a parse tree produced by the {@code GenericSentence}
	 * labeled alternative in {@link grammParser#sentence}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGenericSentence(grammParser.GenericSentenceContext ctx);
	/**
	 * Visit a parse tree produced by {@link grammParser#pronoun}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPronoun(grammParser.PronounContext ctx);
	/**
	 * Visit a parse tree produced by {@link grammParser#endVerb}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEndVerb(grammParser.EndVerbContext ctx);
}