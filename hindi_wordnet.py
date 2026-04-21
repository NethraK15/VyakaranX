import pyiwn
import sys

# Set encoding for Windows
sys.stdout.reconfigure(encoding='utf-8')

class HindiWordNet:
    def __init__(self):
        try:
            self.iwn = pyiwn.IndoWordNet(pyiwn.Language.HINDI)
        except:
            self.iwn = None

    def lookup(self, word):
        if not self.iwn:
            return "ERROR|IndoWordNet not initialized"
        
        synsets = self.iwn.synsets(word)
        if not synsets:
            return "NOTFOUND"
        
        # We'll just return the best synset's info in a pipe-separated format
        syn = synsets[0]
        pos = syn.pos()
        gloss = syn.gloss()
        
        # Animacy check
        animate_tokens = ["जीव", "प्राणी", "पशु", "जानवर", "मनुष्य", "इंसान", "व्यक्ति", "पक्षी", "मछली", "जन्तु", "बच्चा"]
        is_animate = "false"
        if any(t in gloss for t in animate_tokens):
            is_animate = "true"
        
        # Simple Gender heuristic
        gender = "MASC" # Default
        if word.endsWith("ी") or word.endsWith("ी"):
            gender = "FEM"
        
        # Plurality heuristic
        plurality = "SING"
        if word.endsWith("े") or word.endsWith("यां"):
            plurality = "PLUR"

        return f"SUCCESS|{pos}|{is_animate}|{gender}|{plurality}|{gloss}"

if __name__ == "__main__":
    hwn = HindiWordNet()
    if len(sys.argv) > 1:
        word = sys.argv[1]
        # Use a safe way to check endings since word might be a string
        # actually word is already a string here.
        pos = "noun"
        is_animate = "false"
        synsets = hwn.iwn.synsets(word) if hwn.iwn else []
        if synsets:
            syn = synsets[0]
            pos = syn.pos()
            gloss = syn.gloss()
            animate_tokens = ["जीव", "प्राणी", "पशु", "जानवर", "मनुष्य", "इंसान", "व्यक्ति", "पक्षी", "मछली", "जन्तु", "बच्चा", "स्तनपायी", "चौपाया", "कीड़ा", "कीड़ा"]
            if any(t in gloss for t in animate_tokens):
                is_animate = "true"
            
            gender = "MASC"
            if word.endswith("ी") or word.endswith("ी"): gender = "FEM"
            
            plurality = "SING"
            if word.endswith("े") or word.endswith("यां"): plurality = "PLUR"
            
            print(f"SUCCESS|{pos}|{is_animate}|{gender}|{plurality}|{gloss}")
        else:
            print("NOTFOUND")
    else:
        print("ERROR|No word")
