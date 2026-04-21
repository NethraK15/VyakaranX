import pyiwn
import sys
import json

sys.stdout.reconfigure(encoding='utf-8')

print(f"SynsetRelations members: {dir(pyiwn.SynsetRelations)}")
iwn = pyiwn.IndoWordNet(pyiwn.Language.HINDI)
synsets = iwn.synsets("लड़का")
if synsets:
    syn = synsets[0]
    print(f"Hypernyms of लड़का: {iwn.synset_relation(syn, pyiwn.SynsetRelations.HYPERNYM)}")
