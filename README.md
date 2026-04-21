# 🕉️ VyakaranX: The Advanced Hindi Semantic Parser

**VyakaranX** is a high-fidelity, hybrid linguistic engine designed to parse, analyze, and semantically validate the Hindi language. It doesn't just check for "correct grammar"—it understands the **intent**, **logic**, and **semantics** behind the words.

Using a combination of **ANTLR4** for syntax and a custom **Semantic Hybrid Engine** (Manual Lexicon + WordNet), VyakaranX can detect when a sentence is grammatically correct but logically impossible.

---

## 🚀 Key Highlights

### 🧠 The Hybrid Knowledge Engine
VyakaranX uses a multi-layered approach to understand vocabulary:
- **Static Core Lexicon**: A high-speed Java-based lexicon for common human/animal entities, verbs, and pronouns.
- **Python-WordNet Integration**: For everything else, VyakaranX triggers a dynamic Python bridge to query real-time WordNet data, retrieving gender, animacy, and plurality for thousands of Hindi words.
- **Heuristic Fallback**: Intelligent guessing based on verb endings and sentence structure when data is unavailable.

### 🛡️ 15+ Advanced Semantic Rules
VyakaranX goes beyond standard parsers by enforcing strict semantic integrity:
1.  **Subject-Verb Agreement**: Ensures gender and plurality match between the actor and the action.
2.  **Ergative ('ने') Case**: Validates the complex 'Ne' postposition logic where verbs must agree with the *Object* in the past tense.
3.  **Animacy & Agency**: Catch errors like "The table is eating" or "The stone is speaking."
4.  **Cognitive Agency**: Non-human animates (animals) can perform physical actions but are restricted from cognitive actions like "writing a book" or "singing a song."
5.  **Spatial Reasoning**: Validates location compatibility (e.g., you can "swim" in "water" but not in "the sky").
6.  **Logical Contradiction Detection**: Flags paradoxical statements like "The fire is cold" or "The sun is blue."
7.  **Honorific Hierarchy**: Strictly enforces the level of respect (आप vs तुम vs तू) and ensures verb forms match the honorific level.
8.  **SOV Word Order**: Ensures the classic Hindi Subject-Object-Verb structure is maintained.

---

## 🎨 Interactive Experience (Web UI)

The project includes a modern **React-based Interactive Terminal** that provides real-time feedback as you type Hindi sentences.

### 🎥 Visual Features:
- **Dynamic Terminal Output**: Clean, box-formatted analysis for every sentence.
- **Component Breakdown**: Clearly identifies the **Subject**, **Object**, and **Verb** of each phrase.
- **Alert System**: Immediate visual feedback for Semantic Violations (e.g., "Rule 5 Violation: Logical Contradiction").
- **Glassmorphism Design**: A premium, dark-themed UI built with Tailwind CSS and Framer Motion.

---

## 🛠 Tech Stack

| Component | Technology |
| :--- | :--- |
| **Parser Engine** | ANTLR4, Java 17 |
| **Semantic Analysis** | Custom Java Visitor Pattern Logic |
| **Linguistic Data** | Python 3, Indo-WordNet API |
| **Web Interface** | React, Vite, Tailwind CSS |
| **Animation** | Framer Motion |
| **Communication** | Java ProcessBuilder (Bridge between Java & Python) |

---

## 📁 Project Structure

```text
VyakaranX/
├── src/
│   ├── gram.g4              # ANTLR4 Grammar for Hindi Syntax
│   ├── HindiSemanticVisitor.java # The Brain: 15+ Semantic Rules
│   ├── WordNetLexicon.java  # Java-Python WordNet Bridge
│   ├── SemanticApi.java     # Backend API for Web Integration
│   └── Main.java            # CLI Entry Point
├── web-ui/
│   ├── src/                 # React Frontend
│   └── server.js            # Node middleware
└── hindi_wordnet.py         # Python-based WordNet Connector
```

---

## 🚦 Getting Started

### Prerequisites
- **Java 17+**
- **Python 3.x** (+ `pyiwn` for WordNet)
- **Node.js** (for Web-UI)

### Installation & Run
1. **Clone & Init Git**:
   ```bash
   git init
   git add .
   git commit -m "Initial commit"
   ```

2. **Run Command Line Parser**:
   ```bash
   javac -cp "lib/antlr-4.x.jar;." src/*.java
   java -cp "lib/antlr-4.x.jar;." src.Main
   ```

3. **Run Web UI**:
   ```bash
   cd web-ui
   npm install
   npm run dev
   ```

---

## 📄 License
MIT License - Developed with ❤️ for the Hindi Language.
