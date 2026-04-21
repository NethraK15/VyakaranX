import pyiwn
import sys

sys.stdout.reconfigure(encoding='utf-8')
iwn = pyiwn.IndoWordNet(pyiwn.Language.HINDI)

words = ["गरम", "ठंडा", "सफेद", "काला"]
for word in words:
    print(f"Word: {word}")
    synsets = iwn.synsets(word)
    for syn in synsets:
        ants = iwn.synset_relation(syn, pyiwn.SynsetRelations.ANTONYMY) # Wait, let's check exact name
        # dir(pyiwn.SynsetRelations) showed 'SIMILAR', maybe ANTONYMY is missing or named differently?
        # Actually I didn't see ANTONYMY in the list.
        pass
print(f"Relations: {dir(pyiwn.SynsetRelations)}")
