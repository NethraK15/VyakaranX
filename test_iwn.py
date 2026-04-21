import pyiwn
import sys
import json

# Set stdout to use utf-8
sys.stdout.reconfigure(encoding='utf-8')

try:
    iwn = pyiwn.IndoWordNet(pyiwn.Language.HINDI)
    
    words = ["लड़का", "लड़की", "सेब", "दौड़ना", "अच्छा"]
    results = []
    for word in words:
        word_data = {"word": word, "synsets": []}
        synsets = iwn.synsets(word)
        for syn in synsets:
            syn_info = {
                "pos": syn.pos(),
                "gloss": syn.gloss(),
                "examples": syn.examples(),
                "lemmas": syn.lemma_names()
            }
            word_data["synsets"].append(syn_info)
        results.append(word_data)
    
    print(json.dumps(results, ensure_ascii=False, indent=2))
except Exception as e:
    print(f"Error: {e}")
    sys.exit(1)
