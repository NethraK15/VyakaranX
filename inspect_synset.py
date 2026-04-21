import pyiwn
import sys
import json

sys.stdout.reconfigure(encoding='utf-8')

try:
    iwn = pyiwn.IndoWordNet(pyiwn.Language.HINDI)
    word = "लड़का"
    synsets = iwn.synsets(word)
    if synsets:
        syn = synsets[0]
        print(f"Attributes of Synset: {dir(syn)}")
        # Check if hypernyms exist
        print(f"Hypernyms: {syn.hypernyms()}")
        
except Exception as e:
    print(f"Error: {e}")
    sys.exit(1)
