# Hindi Semantic Analyzer - Interactive UI

A modern web interface for the Hindi Semantic Parser.

## Prerequisites
- Node.js (v20+)
- Java JDK
- ANTLR 4.10.1 Complete JAR (expected at `C:/Users/nethr/Downloads/antlr-4.10.1-complete.jar`)

## How to Run

### 1. Start the Backend
Open a terminal in `web-ui/` and run:
```bash
node server.js
```
The server will start on [http://localhost:5000](http://localhost:5000).

### 2. Start the Frontend
Open another terminal in `web-ui/client/` and run:
```bash
npm run dev
```
The UI will be available at [http://localhost:5173](http://localhost:5173).

## Features
- **Real-time Analysis**: Type any Hindi sentence to see semantic violations.
- **Visual Parse Tree**: Interactive tree diagram showing the grammatical structure.
- **Detailed Reports**: In-depth explanation of rule triggers and mismatches.
- **WordNet Integration**: Transparently fetches lexical info for unknown words.
