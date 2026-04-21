import pyiwn
import sys
import json

sys.stdout.reconfigure(encoding='utf-8')

print(f"pyiwn dir: {dir(pyiwn)}")
iwn = pyiwn.IndoWordNet(pyiwn.Language.HINDI)
print(f"IndoWordNet dir: {dir(iwn)}")
word = "लड़का"
synsets = iwn.synsets(word)
if synsets:
    syn = synsets[0]
    print(f"Synset dir: {dir(syn)}")
