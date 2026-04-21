grammar gramm;
options {
    tokenVocab = gram;
}

prog
    : (sentence | PUNCT)+ EOF
    ;

sentence
    : (HINDI_WORD | pronoun | POSTPOSITION | QUESTION | ACHHA | MAHAN | BADA | NEELA | endVerb)+ # GenericSentence
    ;

pronoun
    : MERA | MERI | MERE | MUJHE | VAH | YAH | APKA | APKI
    ;

endVerb
    : (HAI | HAIN | THA | THI | HUN | HO)
    ;