import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import org.antlr.v4.runtime.tree.TerminalNode;
import org.antlr.v4.runtime.Token;

public class HindiSemanticVisitor extends grammBaseVisitor<String> {

    private static class WordInfo {
        String gender;    // MASC, FEM, NEUTRAL
        String plurality; // SING, PLUR
        boolean animate;
        boolean human;    // true only for human subjects
        String pos;       // NOUN, VERB, ADJ, PRON, NUM, POST, NEG
        boolean transitive; // for verbs
        String honorific; // for pronouns (HIGH, MID, LOW)
        
        WordInfo(String g, String p, boolean a, String pos) {
            this(g, p, a, false, pos, false, "MID");
        }
        
        WordInfo(String g, String p, boolean a, String pos, boolean trans) {
            this(g, p, a, false, pos, trans, "MID");
        }

        WordInfo(String g, String p, boolean a, String pos, boolean trans, String hon) {
            this(g, p, a, false, pos, trans, hon);
        }

        WordInfo(String g, String p, boolean a, boolean human, String pos, boolean trans, String hon) {
            this.gender = g;
            this.plurality = p;
            this.animate = a;
            this.human = human;
            this.pos = pos;
            this.transitive = trans;
            this.honorific = hon;
        }
    }

    private static final Map<String, WordInfo> LEXICON = new HashMap<>();

    static {
        // --- NOUNS MASC ---
        // Human MASC nouns
        String[] humanMascSing = {"राम", "लड़का", "लड़का", "बेटा", "भाई", "आदमी", "पिता", "राजा"};
        for (String s : humanMascSing) LEXICON.put(s, new WordInfo("MASC", "SING", true, true, "NOUN", false, "MID"));

        // Animal/Non-human animate MASC
        String[] animalMascSing = {"शेर", "पक्षी", "हाथी", "कुत्ता", "घोड़ा", "घोड़ा"};
        for (String s : animalMascSing) LEXICON.put(s, new WordInfo("MASC", "SING", true, false, "NOUN", false, "MID"));
        
        String[] humanMascPlur = {"लड़के", "लड़के", "बेटे", "भाई", "आदमी", "राजा", "बच्चे"};
        for (String s : humanMascPlur) LEXICON.put(s, new WordInfo("MASC", "PLUR", true, true, "NOUN", false, "MID"));

        String[] animalMascPlur = {"पक्षी", "हाथी", "कुत्ते", "घोड़े", "घोड़े"};
        for (String s : animalMascPlur) LEXICON.put(s, new WordInfo("MASC", "PLUR", true, false, "NOUN", false, "MID"));

        String[] mascSingInanimate = {"स्कूल", "आम", "नाम", "भारत", "देश", "आसमान", "रंग", "पानी", "पहाड़", "पहाड़", "शहर", "फल", "फूल", "चावल", "दूध", "मैदान", "नल", "तलाब", "समुद्र", "डर", "मेज", "मेज़", "मेज़"};
        for (String s : mascSingInanimate) LEXICON.put(s, new WordInfo("MASC", "SING", false, "NOUN"));

        // --- NOUNS FEM ---
        // Human FEM nouns
        String[] humanFemSing = {"लड़की", "लड़की", "बेटी", "बहन", "माता", "रानी", "सीता", "गीता"};
        for (String s : humanFemSing) LEXICON.put(s, new WordInfo("FEM", "SING", true, true, "NOUN", false, "MID"));

        // Animal/Non-human animate FEM
        String[] animalFemSing = {"मछली", "गाय", "चुहिया", "बिल्ली", "बकरी"};
        for (String s : animalFemSing) LEXICON.put(s, new WordInfo("FEM", "SING", true, false, "NOUN", false, "MID"));

        String[] humanFemPlur = {"लड़कियां", "लड़कियां", "बेटियां", "बहनें", "माताएं", "रानियां"};
        for (String s : humanFemPlur) LEXICON.put(s, new WordInfo("FEM", "PLUR", true, true, "NOUN", false, "MID"));

        String[] animalFemPlur = {"मछलियां", "गायें", "बिल्लियां", "बकरियां"};
        for (String s : animalFemPlur) LEXICON.put(s, new WordInfo("FEM", "PLUR", true, false, "NOUN", false, "MID"));

        String[] femSingInanimate = {"किताब", "नदी", "मेज़", "घास", "दिल्ली", "साइकिल", "कलम", "दाल", "रोटी", "सब्जी", "भाषा", "आग", "बर्फ", "हवा", "ठंड"};
        for (String s : femSingInanimate) LEXICON.put(s, new WordInfo("FEM", "SING", false, "NOUN"));

        // --- PRONOUNS ---
        LEXICON.put("मेरा", new WordInfo("MASC", "SING", true, "PRON"));
        LEXICON.put("मेरी", new WordInfo("FEM", "SING", true, "PRON"));
        LEXICON.put("मेरे", new WordInfo("MASC", "PLUR", true, "PRON"));
        LEXICON.put("आपका", new WordInfo("MASC", "SING", true, "PRON", false, "HIGH"));
        LEXICON.put("आपकी", new WordInfo("FEM", "SING", true, "PRON", false, "HIGH"));
        LEXICON.put("तुम", new WordInfo("NEUTRAL", "PLUR", true, "PRON", false, "MID"));
        LEXICON.put("हम", new WordInfo("NEUTRAL", "PLUR", true, "PRON"));
        LEXICON.put("आप", new WordInfo("NEUTRAL", "PLUR", true, "PRON", false, "HIGH"));
        LEXICON.put("वह", new WordInfo("NEUTRAL", "SING", true, "PRON"));
        LEXICON.put("यह", new WordInfo("NEUTRAL", "SING", true, "PRON"));
        LEXICON.put("तू", new WordInfo("NEUTRAL", "SING", true, "PRON", false, "LOW"));
        LEXICON.put("मुझे", new WordInfo("NEUTRAL", "SING", true, "PRON"));
        LEXICON.put("उसे", new WordInfo("NEUTRAL", "SING", true, "PRON"));

        // --- NUMBERS ---
        LEXICON.put("एक", new WordInfo("NEUTRAL", "SING", false, "NUM"));
        LEXICON.put("दो", new WordInfo("NEUTRAL", "PLUR", false, "NUM"));
        LEXICON.put("तीन", new WordInfo("NEUTRAL", "PLUR", false, "NUM"));
        LEXICON.put("चार", new WordInfo("NEUTRAL", "PLUR", false, "NUM"));

        // --- ADJECTIVES ---
        String[] mAdj = {"अच्छा", "बड़ा", "बड़ा", "नीला", "मीठा", "छोटा", "पीला", "काला", "सफ़ेद", "गंदा", "नया", "पुराना", "ठंडा", "गरम", "गर्म"};
        for (String s : mAdj) LEXICON.put(s, new WordInfo("MASC", "SING", false, "ADJ"));
        
        String[] fAdj = {"अच्छी", "बड़ी", "बड़ी", "नीली", "मीठी", "छोटी", "पीली", "काली", "सफ़ेद", "गंदी", "नई", "पुरानी", "ठंडी"};
        for (String s : fAdj) LEXICON.put(s, new WordInfo("FEM", "SING", false, "ADJ"));
        
        LEXICON.put("महान", new WordInfo("NEUTRAL", "SING", false, "ADJ"));
        LEXICON.put("सुंदर", new WordInfo("NEUTRAL", "SING", false, "ADJ"));

        // --- NEGATION ---
        LEXICON.put("नहीं", new WordInfo("NEUTRAL", "NEUTRAL", false, "NEG"));

        // --- POSTPOSITIONS ---
        LEXICON.put("का", new WordInfo("MASC", "SING", false, "POST"));
        LEXICON.put("के", new WordInfo("MASC", "PLUR", false, "POST"));
        LEXICON.put("की", new WordInfo("FEM", "SING", false, "POST"));
        LEXICON.put("ने", new WordInfo("NEUTRAL", "NEUTRAL", false, "POST"));
        LEXICON.put("को", new WordInfo("NEUTRAL", "NEUTRAL", false, "POST"));

        // --- VERBS ---
        // Intransitive
        String[] intrVerbs = {"सो", "सोता", "सोती", "सोते", "रो", "रोता", "रोती", "रोते", "हँस", "हँसता", "हँसती", "हँसते", "दौड़", "दौड़", "दौड़ता", "दौड़ता", "दौड़ती", "दौड़ती", "दौड़ते", "दौड़ते", "आ", "आता", "आती", "आते", "जा", "जाता", "जाती", "जाते", "बैठ", "बैठता", "बैठती", "बैठते", "सोया", "सोयी", "सोये", "दौड़ा", "दौड़", "दौड़ा", "दौड़ा", "गया", "गई", "गए", "बोल", "बोलता", "बोलती", "बोलते", "सोच", "सोचता", "सोचती", "सोचते"};
        for (String v : intrVerbs) LEXICON.put(v, new WordInfo("NEUTRAL", "NEUTRAL", false, "VERB", false));
        
        // Transitive
        String[] transVerbs = {"खा", "खाता", "खाती", "खाते", "पी", "पीता", "पीती", "पीते", "पढ़", "पढ़ा", "पढ़ता", "पढ़ती", "पढ़ते", "पढ़ा", "लिख", "लिखता", "लिखती", "लिखते", "गा", "गाता", "गाती", "गाते", "देख", "देखता", "देखती", "देखते", "कर", "करता", "करती", "करते", "खाया", "खाई", "खाए", "पढ़ा", "पढ़ा", "लिखा", "देखा"};
        for (String v : transVerbs) LEXICON.put(v, new WordInfo("NEUTRAL", "NEUTRAL", false, "VERB", true));

    }

    private static final Map<String, List<String>> CONTRADICTIONS = new HashMap<>();
    private static final Map<String, List<String>> SPATIAL_REQUIREMENTS = new HashMap<>();
    private static final Map<String, String> TEMPORAL_MARKERS = new HashMap<>();

    static {
        CONTRADICTIONS.put("आग", List.of("ठंडी", "ठंडा"));
        CONTRADICTIONS.put("बर्फ", List.of("गरम", "गर्म", "गर्मी"));
        CONTRADICTIONS.put("सूरज", List.of("ठंडा", "ठंडी"));
        CONTRADICTIONS.put("रात", List.of("उजाला", "सफ़ेद"));
        CONTRADICTIONS.put("अँधेरा", List.of("सफ़ेद", "उजाला"));

        // Verbs constrained by locations
        SPATIAL_REQUIREMENTS.put("तैर", List.of("पानी", "नदी", "समुद्र", "तलाब"));
        SPATIAL_REQUIREMENTS.put("उड़", List.of("आसमान", "हवा", "आकाश"));
        SPATIAL_REQUIREMENTS.put("उड़", List.of("आसमान", "हवा", "आकाश"));
        
        TEMPORAL_MARKERS.put("आज", "PRESENT");
        TEMPORAL_MARKERS.put("अब", "PRESENT");
        TEMPORAL_MARKERS.put("कल", "PAST_OR_FUTURE");
        TEMPORAL_MARKERS.put("था", "PAST");
        TEMPORAL_MARKERS.put("थी", "PAST");
        TEMPORAL_MARKERS.put("थे", "PAST");
    }

    private String formatBox(String type, String details, String alert) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n+-------------------------------------------------------------+\n");
        sb.append(String.format("| SENTENCE TYPE: %-44s |\n", type));
        sb.append("+-------------------------------------------------------------+\n");
        sb.append(details);
        if (alert != null && !alert.isEmpty() && !alert.startsWith("STATUS: Valid")) {
            sb.append("| ").append(alert).append("\n");
        } else {
            sb.append("| STATUS: Semantic Validation Passed.\n");
        }
        sb.append("+-------------------------------------------------------------+\n");
        return sb.toString();
    }

    private String guessGenderFromVerb(String verb) {
        if (verb == null) return "UNKNOWN";
        if (verb.endsWith("ता") || verb.endsWith("या") || verb.endsWith("ा")) return "MASC";
        if (verb.endsWith("ती") || verb.endsWith("ई") || verb.endsWith("ी")) return "FEM";
        if (verb.endsWith("ते") || verb.endsWith("ए")) return "MASC";
        if (verb.equals("था")) return "MASC";
        if (verb.equals("थी")) return "FEM";
        return "UNKNOWN";
    }

    private String guessPluralityFromVerb(String verb, String endVerb) {
        if (endVerb != null && endVerb.equals("हैं") || (verb != null && verb.endsWith("ते"))) return "PLUR";
        if (endVerb != null && endVerb.equals("है") || (verb != null && (verb.endsWith("ता") || verb.endsWith("ती")))) return "SING";
        return "UNKNOWN";
    }

    @Override
    public String visitGenericSentence(grammParser.GenericSentenceContext ctx) {
        List<String> words = new ArrayList<>();
        List<WordInfo> infos = new ArrayList<>();
        
        for (int i = 0; i < ctx.getChildCount(); i++) {
            String w = ctx.getChild(i).getText();
            if (!w.trim().isEmpty()) {
                words.add(w);
                infos.add(getExtendedWordInfo(w));
            }
        }
        
        if (words.isEmpty()) return "";

        String fullContent = String.join(" ", words);
        String endV = null; 
        // Find the last aux verb if any
        for (int i = words.size() - 1; i >= 0; i--) {
            String w = words.get(i);
            if (w.equals("है") || w.equals("हैं") || w.equals("हो") || w.equals("था") || w.equals("थी") || w.equals("थे")) {
                endV = w;
                break;
            }
        }
        String alert = "STATUS: Valid";
        List<String> errors = new ArrayList<>();

        // 1. Identify Key components (Subject, Object, Verb)
        int subjIdx = -1;
        int verbIdx = -1;
        int objIdx = -1;
        int negIdx = -1;
        boolean hasNe = false;
        boolean hasKo = false;

        for (int i = 0; i < words.size(); i++) {
            WordInfo info = infos.get(i);
            if (subjIdx == -1 && (info.pos.equals("NOUN") || info.pos.equals("PRON"))) {
                subjIdx = i;
            } else if (info.pos.equals("NEG")) {
                negIdx = i;
            } else if (info.pos.equals("VERB")) {
                verbIdx = i;
            } else if (info.pos.equals("POST")) {
                if (words.get(i).equals("ने")) hasNe = true;
                if (words.get(i).equals("को")) hasKo = true;
            }
        }

        // Heuristic for object: first noun that isn't the subject
        for (int i = 0; i < words.size(); i++) {
            if (i != subjIdx && infos.get(i).pos.equals("NOUN") && !words.get(i).equals("में") && !words.get(i).equals("पर")) {
                objIdx = i;
                break;
            }
        }

        // --- RULE 1: SUBJECT-VERB GENDER AGREEMENT ---
        if (subjIdx != -1 && verbIdx != -1 && !hasNe && !hasKo) {
            WordInfo sInfo = infos.get(subjIdx);
            String v = words.get(verbIdx);
            String vGen = guessGenderFromVerb(v);
            if (vGen.equals("UNKNOWN") && endV != null) vGen = guessGenderFromVerb(endV);
            if (!vGen.equals("UNKNOWN") && !sInfo.gender.equals("NEUTRAL") && !sInfo.gender.equals(vGen)) {
                errors.add("Rule 1: Gender Mismatch! '" + words.get(subjIdx) + "' (" + sInfo.gender + ") vs Verb (" + vGen + ")");
            }
        }

        // --- RULE 2: ERGATIVE ('ने') CASE AGREEMENT (Verb agrees with Object) ---
        if (hasNe && objIdx != -1 && verbIdx != -1) {
            WordInfo objInfo = infos.get(objIdx);
            String v = words.get(verbIdx);
            String vGen = guessGenderFromVerb(v);
            if (vGen.equals("UNKNOWN") && endV != null) vGen = guessGenderFromVerb(endV);
            if (!vGen.equals("UNKNOWN") && !objInfo.gender.equals("NEUTRAL") && !objInfo.gender.equals(vGen)) {
                errors.add("Rule 2: Ergative Agreement Failure! Verb (" + vGen + ") vs Object '" + words.get(objIdx) + "' (" + objInfo.gender + ")");
            }
        }

        // --- RULE 3: PLURALITY AGREEMENT ---
        if (subjIdx != -1 && !hasNe) {
            WordInfo sInfo = infos.get(subjIdx);
            String vPlur = "UNKNOWN";
            if (verbIdx != -1) vPlur = guessPluralityFromVerb(words.get(verbIdx), endV);
            else if (endV != null) vPlur = guessPluralityFromVerb(null, endV);

            if (!vPlur.equals("UNKNOWN") && !sInfo.plurality.equals(vPlur) && !words.get(subjIdx).equals("आप")) {
                errors.add("Rule 3: Plurality Mismatch! '" + words.get(subjIdx) + "' (" + sInfo.plurality + ") vs Verb (" + vPlur + ")");
            }
        }

        // --- RULE 4: ANIMACY & AGENCY VALIDATION ---
        // 4a: Inanimate subjects cannot perform any action verbs
        // 4b: Non-human animate subjects cannot perform cognitive/human-exclusive verbs
        if (subjIdx != -1) {
            WordInfo sInfo = infos.get(subjIdx);
            String subjectWord = words.get(subjIdx);
            for (String v : words) {
                if (!sInfo.animate) {
                    if (v.contains("खा") || v.contains("पी") || v.contains("गा") || v.contains("तैर") ||
                        v.contains("दौड़") || v.contains("दौड़") || v.contains("पढ़") || v.contains("पढ़ा") || v.contains("लिख") || v.contains("बोल") || v.contains("सोच")) {
                        errors.add("Rule 4: Animacy Violation! Inanimate '" + subjectWord + "' cannot perform '" + v + "'");
                        break;
                    }
                } else if (!sInfo.human) {
                    // Animals can eat/run/swim but NOT read, write, sing songs etc.
                    if (v.contains("पढ़") || v.contains("पढ़ा") || v.contains("लिख") || v.contains("गा") || v.contains("बोल") || v.contains("सोच")) {
                        errors.add("Rule 4: Human-Action Violation! Non-human '" + subjectWord + "' cannot perform cognitive action '" + v + "'");
                        break;
                    }
                }
            }
        }

        // --- RULE 4b: COMPOUND SENTENCE GENDER MISMATCH (via 'लेकिन'/'और'/'परंतु') ---
        if (fullContent.contains("लेकिन") || fullContent.contains("परंतु")) {
            // Split by conjunction and check each clause independently
            String[] conjunctions = {"लेकिन", "परंतु"};
            for (String conj : conjunctions) {
                if (!fullContent.contains(conj)) continue;
                String[] clauses = fullContent.split(conj);
                if (clauses.length < 2) continue;
                // Check if adjective in second clause matches the pronoun's implied gender
                String clause2 = clauses[1].trim();
                String[] clause2Words = clause2.split(" ");
                String clause2Subj = null; String clause2AdjGender = null;
                for (String cw : clause2Words) {
                    WordInfo cwi = getExtendedWordInfo(cw);
                    if (clause2Subj == null && (cwi.pos.equals("NOUN") || cwi.pos.equals("PRON"))) clause2Subj = cw;
                    if (cwi.pos.equals("ADJ") && !cwi.gender.equals("NEUTRAL")) clause2AdjGender = cwi.gender;
                }
                // If same subject pronoun (वह/यह) was used with FEM verb in clause 1 but MASC adj in clause 2
                if (clause2AdjGender != null) {
                    // Check the first clause's verb gender
                    String clause1VerbGender = guessGenderFromVerb(verbIdx != -1 ? words.get(verbIdx) : null);
                    if (clause1VerbGender.equals("UNKNOWN") && endV != null) clause1VerbGender = guessGenderFromVerb(endV);
                    if (!clause1VerbGender.equals("UNKNOWN") && !clause2AdjGender.equals(clause1VerbGender)) {
                        errors.add("Rule 4b: Compound Sentence Gender Mismatch! Clause 1 implies " + clause1VerbGender + " subject but clause 2 adjective '" + clause2AdjGender + "' disagrees.");
                    }
                }
            }
        }

        // --- RULE 5: LOGICAL CONTRADICTION ---
        for (String w1 : words) {
            if (CONTRADICTIONS.containsKey(w1)) {
                for (String w2 : words) {
                    if (CONTRADICTIONS.get(w1).contains(w2)) {
                        errors.add("Rule 5: Logical Contradiction! '" + w1 + "' cannot be '" + w2 + "'");
                    }
                }
            }
        }

        // --- RULE 6: SPATIAL/LOCATIONAL LOGIC ---
        for (String verbKey : SPATIAL_REQUIREMENTS.keySet()) {
            if (fullContent.contains(verbKey)) {
                List<String> validLocs = SPATIAL_REQUIREMENTS.get(verbKey);
                boolean hasAnyLoc = false, hasValidLoc = false;
                for (int i = 0; i < words.size(); i++) {
                    if (words.get(i).equals("में") || words.get(i).equals("पर")) {
                        hasAnyLoc = true;
                        if (i > 0 && validLocs.contains(words.get(i-1))) hasValidLoc = true;
                    }
                }
                if (hasAnyLoc && !hasValidLoc) {
                    errors.add("Rule 6: Spatial Mismatch! Cannot '" + verbKey + "' in that location");
                }
            }
        }

        // --- RULE 7: HONORIFIC 'आप' PLURALITY ---
        if (subjIdx != -1 && words.get(subjIdx).equals("आप")) {
            String vPlur = guessPluralityFromVerb(null, endV);
            if (vPlur.equals("SING")) {
                errors.add("Rule 7: Honorific Error! 'आप' requires a plural verb form (हैं/रहे)");
            }
        }

        // --- RULE 8: ADJECTIVE-NOUN AGREEMENT ---
        for (int i = 0; i < words.size() - 1; i++) {
            WordInfo current = infos.get(i);
            WordInfo next = infos.get(i+1);
            if (current.pos.equals("ADJ") && next.pos.equals("NOUN")) {
                if (!current.gender.equals("NEUTRAL") && !current.gender.equals(next.gender)) {
                    errors.add("Rule 8: Adjective Mismatch! '" + words.get(i) + "' (" + current.gender + ") vs '" + words.get(i+1) + "' (" + next.gender + ")");
                }
            }
        }

        // --- RULE 9: POSSESSIVE AGREEMENT (का/के/की) ---
        for (int i = 0; i < words.size() - 1; i++) {
            if (infos.get(i).pos.equals("POST") && (words.get(i).equals("का") || words.get(i).equals("के") || words.get(i).equals("की"))) {
                String marker = words.get(i);
                WordInfo nextInfo = infos.get(i+1);
                if (nextInfo.pos.equals("NOUN")) {
                    if (marker.equals("का") && (!nextInfo.gender.equals("MASC") || !nextInfo.plurality.equals("SING"))) {
                        errors.add("Rule 9: 'का' (MASC SING) doesn't match '" + words.get(i+1) + "' (" + nextInfo.gender + " " + nextInfo.plurality + ")");
                    } else if (marker.equals("के") && (!nextInfo.gender.equals("MASC") || !nextInfo.plurality.equals("PLUR"))) {
                        errors.add("Rule 9: 'के' (MASC PLUR) doesn't match '" + words.get(i+1) + "' (" + nextInfo.gender + " " + nextInfo.plurality + ")");
                    } else if (marker.equals("की") && !nextInfo.gender.equals("FEM")) {
                        errors.add("Rule 9: 'की' (FEM) doesn't match '" + words.get(i+1) + "' (" + nextInfo.gender + ")");
                    }
                }
            }
        }

        // --- RULE 10: HONORIFIC LEVEL AGREEMENT (तुम/तू) ---
        if (subjIdx != -1) {
            String subject = words.get(subjIdx);
            if (subject.equals("तुम") && endV != null && !endV.equals("हो") && !endV.equals("थे")) {
                errors.add("Rule 10: Intimacy Warning: 'तुम' should use 'हो', not '" + endV + "'");
            } else if (subject.equals("तू") && endV != null && !endV.equals("है") && !endV.equals("था")) {
                errors.add("Rule 10: 'तू' uses intimate form 'है/था', not '" + endV + "'");
            }
        }

        // --- RULE 11: NUMERAL-NOUN AGREEMENT ---
        for (int i = 0; i < words.size() - 1; i++) {
            if (infos.get(i).pos.equals("NUM") && !words.get(i).equals("एक")) {
                WordInfo nextInfo = infos.get(i+1);
                if (nextInfo.pos.equals("NOUN") && nextInfo.plurality.equals("SING")) {
                    errors.add("Rule 11: Quantitative mismatch: Noun '" + words.get(i+1) + "' should be plural after '" + words.get(i) + "'");
                }
            }
        }

        // --- RULE 12: NEGATION PLACEMENT ---
        if (negIdx != -1 && verbIdx != -1 && negIdx > verbIdx) {
            errors.add("Rule 12: Incorrect negation placement (should appear before the verb)");
        }

        // --- RULE 13: TRANSITIVE VS INTRANSITIVE VIOLATION ---
        if (verbIdx != -1) {
            WordInfo vInfo = infos.get(verbIdx);
            if (!vInfo.transitive && objIdx != -1) {
                errors.add("Rule 13: Intransitive verb '" + words.get(verbIdx) + "' cannot take an object '" + words.get(objIdx) + "'");
            }
        }

        // --- RULE 14: SOV WORD ORDER ---
        if (subjIdx != -1 && verbIdx != -1 && verbIdx < subjIdx) {
            errors.add("Rule 14: SOV Violation: Verb appears before subject");
        }
        if (objIdx != -1 && verbIdx != -1 && verbIdx < objIdx) {
            errors.add("Rule 14: SOV Violation: Verb appears before object");
        }

        // --- RULE 15: ERGATIVE 'ने' POSTPOSITION VALIDATION ---
        if (hasNe && verbIdx != -1) {
            WordInfo vInfo = infos.get(verbIdx);
            if (!vInfo.transitive) {
                errors.add("Rule 15: 'ने' cannot be used with intransitive verb '" + words.get(verbIdx) + "'");
            }
            String v = words.get(verbIdx);
            if (!(v.endsWith("ा") || v.endsWith("ी") || v.endsWith("े") || v.endsWith("या") || v.endsWith("ई") || v.endsWith("ए"))) {
                errors.add("Rule 15: 'ने' only allowed in perfective (past) aspect");
            }
        }

        if (!errors.isEmpty()) {
            alert = String.join("\n| ", errors);
        }

        String type = "HINDI STATEMENT";
        if (fullContent.contains("क्या") || fullContent.contains("?")) type = "QUESTION SENTENCE";
        else if (verbIdx == -1) type = "IDENTITY PHRASE";
        else type = "ACTION SENTENCE";

        String subjStr = (subjIdx != -1) ? words.get(subjIdx) : "---";
        String objStr = (objIdx != -1) ? words.get(objIdx) : "---";
        // Show both main verb + auxiliary (e.g. "खाता है" not just "है")
        String mainVerb = (verbIdx != -1) ? words.get(verbIdx) : null;
        String verbStr;
        if (mainVerb != null && endV != null && !mainVerb.equals(endV)) {
            verbStr = mainVerb + " " + endV;
        } else if (endV != null) {
            verbStr = endV;
        } else if (mainVerb != null) {
            verbStr = mainVerb;
        } else {
            verbStr = "---";
        }

        String details = String.format("| Content: %-51s |\n| Subject: %-51s |\n| Object:  %-51s |\n| Verb:    %-51s |\n", 
                                       fullContent, subjStr, objStr, verbStr);
        return formatBox(type, details, alert);

    }


    private WordInfo getExtendedWordInfo(String w) {
        // 1. Check local manual lexicon first
        if (LEXICON.containsKey(w)) return LEXICON.get(w);

        // 2. Fallback to WordNet
        WordNetLexicon.WordNetInfo wn = WordNetLexicon.lookup(w);
        if (wn != null) {
            String pos = "UNKNOWN";
            if (wn.pos.equals("noun")) pos = "NOUN";
            else if (wn.pos.equals("verb")) pos = "VERB";
            else if (wn.pos.equals("adjective")) pos = "ADJ";
            else if (wn.pos.equals("adverb")) pos = "ADJ";

            return new WordInfo(wn.gender, wn.plurality, wn.animate, pos, pos.equals("VERB"));
        }

        // 3. Last resort: Heuristics
        return new WordInfo("NEUTRAL", "SING", false, "UNKNOWN");
    }

    @Override
    protected String defaultResult() { return ""; }

    @Override
    protected String aggregateResult(String aggregate, String nextResult) {
        if (aggregate == null || aggregate.isEmpty()) return nextResult;
        if (nextResult == null || nextResult.isEmpty()) return aggregate;
        return aggregate + nextResult;
    }
}
