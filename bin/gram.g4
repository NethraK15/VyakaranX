
lexer grammar gram;

// =========================================================
// 1. BASIC HINDI UNICODE ATOM TOKENS (FRAGMENTS)
// =========================================================

fragment VOWEL      : '\u0904'..'\u0914' ; // Independent Vowels (अ to औ)
fragment CONSONANT  : '\u0915'..'\u0939' | '\u0958'..'\u095F' ; // Consonants (क to ह) and extended ones
fragment MATRA      : '\u093E'..'\u094C' ; // Vowel Signs/Matras (ा to ौ)
fragment NUKTA      : '\u093C' ;           // Nukta
fragment HALANT     : '\u094D' ;           // Virama (Halant)
fragment BINDU      : '\u0901' | '\u0902' | '\u0903' ; // Diacritics

// =========================================================
// 2. EXPLICIT INVALID PATTERNS (HIGH PRIORITY)
// =========================================================

// Independent Vowel + Matra (e.g., 'अि', 'औा')
INVALID_VOWEL_WITH_MATRA
    : VOWEL MATRA -> type(INVALID)
    ;
// NEW RULE: Consonant followed by an Independent Vowel (e.g., 'कअ', 'गइ')
INVALID_CONS_VOWEL
    : CONSONANT VOWEL -> type(INVALID)
    ;

// NEW RULE: Two Independent Vowels together (e.g., 'इअ', 'औई')
INVALID_DOUBLE_VOWEL
    : VOWEL VOWEL -> type(INVALID)
    ;

// Two Matras side-by-side (e.g., 'कीी')
INVALID_DOUBLE_MATRA
    : MATRA MATRA -> type(INVALID)
    ;

// Two Bindus side-by-side (e.g., 'कँः')
INVALID_DOUBLE_BINDU
    : BINDU BINDU -> type(INVALID)
    ;

// Isolated Matra or Halant
LONE_MATRA      : MATRA -> type(INVALID) ;
LONE_HALANT     : HALANT -> type(INVALID) ;


// =========================================================
// 3. FRAGMENTS FOR AKSHAR COMPONENTS (Building blocks)
// =========================================================

fragment AKSHAR_UNIT
    // Independent Vowel + Optional Bindu (e.g., अ, आँ)
    : VOWEL BINDU?
    // Consonant + (Halant + Consonant)* + Optional Nukta + Optional Matra + Optional Bindu
    | CONSONANT (HALANT CONSONANT)* NUKTA? MATRA? BINDU?
    ;


// =========================================================
// 4. KEYWORDS (Explicit tokens for Semantic Analysis)
// =========================================================

// =========================================================
// 4. KEYWORDS (Explicit tokens for Semantic Analysis)
// =========================================================

MERA  : 'मेरा' ;
MERI  : 'मेरी' ;
MERE  : 'मेरे' ;
MUJHE : 'मुझे' ;
VAH   : 'वह' ;
YAH   : 'यह' ;
APKA  : 'आपका' ;
APKI  : 'आपकी' ;

ACHHA : 'अच्छा' ;
MAHAN : 'महान' ;
BADA  : 'बड़ा' ;
NEELA : 'नीला' ;

// Postpositions
POSTPOSITION : 'का' | 'की' | 'के' | 'को' | 'ने' | 'से' | 'में' | 'पर' ;

// Question Words
QUESTION : 'क्या' | 'कैसे' | 'क्यों' | 'कहाँ' | 'कब' | 'कौन' | 'किसका' ;

// Auxiliary/End Verbs
HAI  : 'है' ;
HAIN : 'हैं' ;
THA  : 'था' ;
THI  : 'थी' ;
HUN  : 'हूँ' ;
HO   : 'हो' ;

// =========================================================
// 5. VALID WORD (Single token for a valid Hindi Word/Identifier)
// =========================================================

HINDI_WORD : AKSHAR_UNIT+ ;


// =========================================================
// 5. CATCH-ALLS (LOWEST PRIORITY)
// =========================================================

// Non-Devanagari Characters (e.g., 'H', '1', '$')
ERROR_CHAR
    : ~[\u0900-\u097F \t\r\n] -> type(INVALID)
    ;
    
// Whitespace (Skip all)
WS : [ \t\r\n\u00a0]+ -> skip ; 

// Punctuation (Keep as tokens for sentence separation)
PUNCT : [।|?.,!\-] ;

// Final Catch-all
INVALID : . ;