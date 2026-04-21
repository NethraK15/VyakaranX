import pyiwn
import sys
import json

sys.stdout.reconfigure(encoding='utf-8')

iwn = pyiwn.IndoWordNet(pyiwn.Language.HINDI)
words = ["लड़का", "मेज", "राम"]
for word in words:
    print(f"Word: {word}")
    synsets = iwn.synsets(word)
    for syn in synsets:
        print(f"  POS: {syn.pos()}")
        print(f"  Ontology: {syn.ontology_nodes()}")
        # Traverse hypernymy to see if we find 'animate'
        try:
            curr = syn
            path = []
            while True:
                hypers = iwn.synset_relation(curr, pyiwn.SynsetRelations.HYPERNYMY)
                if not hypers: break
                curr = hypers[0]
                path.append(curr.head_word())
            print(f"  Hypernym Path: {' -> '.join(path)}")
        except:
            pass
    print("-" * 20)
