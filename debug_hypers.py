import pyiwn
import sys
import traceback

iwn = pyiwn.IndoWordNet(pyiwn.Language.HINDI)
syns = iwn.synsets("शेर")
if syns:
    syn = syns[0]
    print(f"Synset: {syn}")
    try:
        hypers = iwn.synset_relation(syn, pyiwn.SynsetRelations.HYPERNYMY)
        print(f"Hypers: {hypers}")
    except Exception as e:
        traceback.print_exc()
