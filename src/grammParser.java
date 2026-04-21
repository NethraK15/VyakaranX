// Generated from gramm.g4 by ANTLR 4.10.1
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast"})
public class grammParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.10.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		MERA=1, MERI=2, MERE=3, MUJHE=4, VAH=5, YAH=6, APKA=7, APKI=8, ACHHA=9, 
		MAHAN=10, BADA=11, NEELA=12, POSTPOSITION=13, QUESTION=14, HAI=15, HAIN=16, 
		THA=17, THI=18, HUN=19, HO=20, HINDI_WORD=21, WS=22, PUNCT=23, INVALID=24;
	public static final int
		RULE_prog = 0, RULE_sentence = 1, RULE_pronoun = 2, RULE_endVerb = 3;
	private static String[] makeRuleNames() {
		return new String[] {
			"prog", "sentence", "pronoun", "endVerb"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'\\u092E\\u0947\\u0930\\u093E'", "'\\u092E\\u0947\\u0930\\u0940'", 
			"'\\u092E\\u0947\\u0930\\u0947'", "'\\u092E\\u0941\\u091D\\u0947'", "'\\u0935\\u0939'", 
			"'\\u092F\\u0939'", "'\\u0906\\u092A\\u0915\\u093E'", "'\\u0906\\u092A\\u0915\\u0940'", 
			"'\\u0905\\u091A\\u094D\\u091B\\u093E'", "'\\u092E\\u0939\\u093E\\u0928'", 
			"'\\u092C\\u0921\\u093C\\u093E'", "'\\u0928\\u0940\\u0932\\u093E'", null, 
			null, "'\\u0939\\u0948'", "'\\u0939\\u0948\\u0902'", "'\\u0925\\u093E'", 
			"'\\u0925\\u0940'", "'\\u0939\\u0942\\u0901'", "'\\u0939\\u094B'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "MERA", "MERI", "MERE", "MUJHE", "VAH", "YAH", "APKA", "APKI", 
			"ACHHA", "MAHAN", "BADA", "NEELA", "POSTPOSITION", "QUESTION", "HAI", 
			"HAIN", "THA", "THI", "HUN", "HO", "HINDI_WORD", "WS", "PUNCT", "INVALID"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "gramm.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public grammParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	public static class ProgContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(grammParser.EOF, 0); }
		public List<SentenceContext> sentence() {
			return getRuleContexts(SentenceContext.class);
		}
		public SentenceContext sentence(int i) {
			return getRuleContext(SentenceContext.class,i);
		}
		public List<TerminalNode> PUNCT() { return getTokens(grammParser.PUNCT); }
		public TerminalNode PUNCT(int i) {
			return getToken(grammParser.PUNCT, i);
		}
		public ProgContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_prog; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof grammListener ) ((grammListener)listener).enterProg(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof grammListener ) ((grammListener)listener).exitProg(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof grammVisitor ) return ((grammVisitor<? extends T>)visitor).visitProg(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgContext prog() throws RecognitionException {
		ProgContext _localctx = new ProgContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_prog);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(10); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				setState(10);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case MERA:
				case MERI:
				case MERE:
				case MUJHE:
				case VAH:
				case YAH:
				case APKA:
				case APKI:
				case ACHHA:
				case MAHAN:
				case BADA:
				case NEELA:
				case POSTPOSITION:
				case QUESTION:
				case HAI:
				case HAIN:
				case THA:
				case THI:
				case HUN:
				case HO:
				case HINDI_WORD:
					{
					setState(8);
					sentence();
					}
					break;
				case PUNCT:
					{
					setState(9);
					match(PUNCT);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(12); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << MERA) | (1L << MERI) | (1L << MERE) | (1L << MUJHE) | (1L << VAH) | (1L << YAH) | (1L << APKA) | (1L << APKI) | (1L << ACHHA) | (1L << MAHAN) | (1L << BADA) | (1L << NEELA) | (1L << POSTPOSITION) | (1L << QUESTION) | (1L << HAI) | (1L << HAIN) | (1L << THA) | (1L << THI) | (1L << HUN) | (1L << HO) | (1L << HINDI_WORD) | (1L << PUNCT))) != 0) );
			setState(14);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class SentenceContext extends ParserRuleContext {
		public SentenceContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentence; }
	 
		public SentenceContext() { }
		public void copyFrom(SentenceContext ctx) {
			super.copyFrom(ctx);
		}
	}
	public static class GenericSentenceContext extends SentenceContext {
		public List<TerminalNode> HINDI_WORD() { return getTokens(grammParser.HINDI_WORD); }
		public TerminalNode HINDI_WORD(int i) {
			return getToken(grammParser.HINDI_WORD, i);
		}
		public List<PronounContext> pronoun() {
			return getRuleContexts(PronounContext.class);
		}
		public PronounContext pronoun(int i) {
			return getRuleContext(PronounContext.class,i);
		}
		public List<TerminalNode> POSTPOSITION() { return getTokens(grammParser.POSTPOSITION); }
		public TerminalNode POSTPOSITION(int i) {
			return getToken(grammParser.POSTPOSITION, i);
		}
		public List<TerminalNode> QUESTION() { return getTokens(grammParser.QUESTION); }
		public TerminalNode QUESTION(int i) {
			return getToken(grammParser.QUESTION, i);
		}
		public List<TerminalNode> ACHHA() { return getTokens(grammParser.ACHHA); }
		public TerminalNode ACHHA(int i) {
			return getToken(grammParser.ACHHA, i);
		}
		public List<TerminalNode> MAHAN() { return getTokens(grammParser.MAHAN); }
		public TerminalNode MAHAN(int i) {
			return getToken(grammParser.MAHAN, i);
		}
		public List<TerminalNode> BADA() { return getTokens(grammParser.BADA); }
		public TerminalNode BADA(int i) {
			return getToken(grammParser.BADA, i);
		}
		public List<TerminalNode> NEELA() { return getTokens(grammParser.NEELA); }
		public TerminalNode NEELA(int i) {
			return getToken(grammParser.NEELA, i);
		}
		public List<EndVerbContext> endVerb() {
			return getRuleContexts(EndVerbContext.class);
		}
		public EndVerbContext endVerb(int i) {
			return getRuleContext(EndVerbContext.class,i);
		}
		public GenericSentenceContext(SentenceContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof grammListener ) ((grammListener)listener).enterGenericSentence(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof grammListener ) ((grammListener)listener).exitGenericSentence(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof grammVisitor ) return ((grammVisitor<? extends T>)visitor).visitGenericSentence(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenceContext sentence() throws RecognitionException {
		SentenceContext _localctx = new SentenceContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_sentence);
		try {
			int _alt;
			_localctx = new GenericSentenceContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(25); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					setState(25);
					_errHandler.sync(this);
					switch (_input.LA(1)) {
					case HINDI_WORD:
						{
						setState(16);
						match(HINDI_WORD);
						}
						break;
					case MERA:
					case MERI:
					case MERE:
					case MUJHE:
					case VAH:
					case YAH:
					case APKA:
					case APKI:
						{
						setState(17);
						pronoun();
						}
						break;
					case POSTPOSITION:
						{
						setState(18);
						match(POSTPOSITION);
						}
						break;
					case QUESTION:
						{
						setState(19);
						match(QUESTION);
						}
						break;
					case ACHHA:
						{
						setState(20);
						match(ACHHA);
						}
						break;
					case MAHAN:
						{
						setState(21);
						match(MAHAN);
						}
						break;
					case BADA:
						{
						setState(22);
						match(BADA);
						}
						break;
					case NEELA:
						{
						setState(23);
						match(NEELA);
						}
						break;
					case HAI:
					case HAIN:
					case THA:
					case THI:
					case HUN:
					case HO:
						{
						setState(24);
						endVerb();
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(27); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,3,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class PronounContext extends ParserRuleContext {
		public TerminalNode MERA() { return getToken(grammParser.MERA, 0); }
		public TerminalNode MERI() { return getToken(grammParser.MERI, 0); }
		public TerminalNode MERE() { return getToken(grammParser.MERE, 0); }
		public TerminalNode MUJHE() { return getToken(grammParser.MUJHE, 0); }
		public TerminalNode VAH() { return getToken(grammParser.VAH, 0); }
		public TerminalNode YAH() { return getToken(grammParser.YAH, 0); }
		public TerminalNode APKA() { return getToken(grammParser.APKA, 0); }
		public TerminalNode APKI() { return getToken(grammParser.APKI, 0); }
		public PronounContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pronoun; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof grammListener ) ((grammListener)listener).enterPronoun(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof grammListener ) ((grammListener)listener).exitPronoun(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof grammVisitor ) return ((grammVisitor<? extends T>)visitor).visitPronoun(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PronounContext pronoun() throws RecognitionException {
		PronounContext _localctx = new PronounContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_pronoun);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(29);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << MERA) | (1L << MERI) | (1L << MERE) | (1L << MUJHE) | (1L << VAH) | (1L << YAH) | (1L << APKA) | (1L << APKI))) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class EndVerbContext extends ParserRuleContext {
		public TerminalNode HAI() { return getToken(grammParser.HAI, 0); }
		public TerminalNode HAIN() { return getToken(grammParser.HAIN, 0); }
		public TerminalNode THA() { return getToken(grammParser.THA, 0); }
		public TerminalNode THI() { return getToken(grammParser.THI, 0); }
		public TerminalNode HUN() { return getToken(grammParser.HUN, 0); }
		public TerminalNode HO() { return getToken(grammParser.HO, 0); }
		public EndVerbContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_endVerb; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof grammListener ) ((grammListener)listener).enterEndVerb(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof grammListener ) ((grammListener)listener).exitEndVerb(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof grammVisitor ) return ((grammVisitor<? extends T>)visitor).visitEndVerb(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EndVerbContext endVerb() throws RecognitionException {
		EndVerbContext _localctx = new EndVerbContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_endVerb);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(31);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << HAI) | (1L << HAIN) | (1L << THA) | (1L << THI) | (1L << HUN) | (1L << HO))) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u0018\"\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0001\u0000\u0001\u0000\u0004"+
		"\u0000\u000b\b\u0000\u000b\u0000\f\u0000\f\u0001\u0000\u0001\u0000\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0004\u0001\u001a\b\u0001\u000b\u0001\f"+
		"\u0001\u001b\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0000\u0000\u0004\u0000\u0002\u0004\u0006\u0000\u0002\u0001\u0000\u0001"+
		"\b\u0001\u0000\u000f\u0014(\u0000\n\u0001\u0000\u0000\u0000\u0002\u0019"+
		"\u0001\u0000\u0000\u0000\u0004\u001d\u0001\u0000\u0000\u0000\u0006\u001f"+
		"\u0001\u0000\u0000\u0000\b\u000b\u0003\u0002\u0001\u0000\t\u000b\u0005"+
		"\u0017\u0000\u0000\n\b\u0001\u0000\u0000\u0000\n\t\u0001\u0000\u0000\u0000"+
		"\u000b\f\u0001\u0000\u0000\u0000\f\n\u0001\u0000\u0000\u0000\f\r\u0001"+
		"\u0000\u0000\u0000\r\u000e\u0001\u0000\u0000\u0000\u000e\u000f\u0005\u0000"+
		"\u0000\u0001\u000f\u0001\u0001\u0000\u0000\u0000\u0010\u001a\u0005\u0015"+
		"\u0000\u0000\u0011\u001a\u0003\u0004\u0002\u0000\u0012\u001a\u0005\r\u0000"+
		"\u0000\u0013\u001a\u0005\u000e\u0000\u0000\u0014\u001a\u0005\t\u0000\u0000"+
		"\u0015\u001a\u0005\n\u0000\u0000\u0016\u001a\u0005\u000b\u0000\u0000\u0017"+
		"\u001a\u0005\f\u0000\u0000\u0018\u001a\u0003\u0006\u0003\u0000\u0019\u0010"+
		"\u0001\u0000\u0000\u0000\u0019\u0011\u0001\u0000\u0000\u0000\u0019\u0012"+
		"\u0001\u0000\u0000\u0000\u0019\u0013\u0001\u0000\u0000\u0000\u0019\u0014"+
		"\u0001\u0000\u0000\u0000\u0019\u0015\u0001\u0000\u0000\u0000\u0019\u0016"+
		"\u0001\u0000\u0000\u0000\u0019\u0017\u0001\u0000\u0000\u0000\u0019\u0018"+
		"\u0001\u0000\u0000\u0000\u001a\u001b\u0001\u0000\u0000\u0000\u001b\u0019"+
		"\u0001\u0000\u0000\u0000\u001b\u001c\u0001\u0000\u0000\u0000\u001c\u0003"+
		"\u0001\u0000\u0000\u0000\u001d\u001e\u0007\u0000\u0000\u0000\u001e\u0005"+
		"\u0001\u0000\u0000\u0000\u001f \u0007\u0001\u0000\u0000 \u0007\u0001\u0000"+
		"\u0000\u0000\u0004\n\f\u0019\u001b";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}