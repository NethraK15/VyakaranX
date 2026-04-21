import pyiwn
import sys

try:
    iwn = pyiwn.IndoWordNet(pyiwn.Language.HINDI)
    word = "लड़का"
    synsets = iwn.synsets(word)
    if synsets:
        syn = synsets[0]
        # Display available relation types
        print(f"Relation Types: {dir(pyiwn.RelationType)}")
        for rel in pyiwn.RelationType:
            try:
                related = iwn.synset_relations(syn, rel)
                if related:
                    print(f"Relation {rel}: {related}")
            except Exception as e:
                pass
except Exception as e:
    print(f"Error: {e}")
    sys.exit(1)
