const express = require('express');
const cors = require('cors');
const { spawn } = require('child_process');
const path = require('path');

const app = express();
const port = 5000;

app.use(cors());
app.use(express.json());

// Path to the project root and jars
const ROOT_DIR = path.join(__dirname, '..');
const BIN_DIR = path.join(ROOT_DIR, 'bin');
const ANTLR_JAR = 'C:/Users/nethr/Downloads/antlr-4.10.1-complete.jar';

app.post('/api/analyze', (req, res) => {
    const { sentence } = req.body;
    if (!sentence) {
        return res.status(400).json({ error: 'No sentence provided' });
    }

    console.log(`Analyzing: ${sentence}`);

    // Spawn Java process
    const javaProcess = spawn('java', [
        '-Dfile.encoding=UTF-8',
        '-cp', `${BIN_DIR};${ANTLR_JAR}`,
        'SemanticApi'
    ], {
        cwd: ROOT_DIR,
        env: { ...process.env, PYTHONUTF8: '1' }
    });

    let output = '';
    let errorOutput = '';

    javaProcess.stdin.write(Buffer.from(sentence, 'utf-8'));
    javaProcess.stdin.end();

    javaProcess.stdout.on('data', (data) => {
        output += data.toString('utf-8');
    });

    javaProcess.stderr.on('data', (data) => {
        errorOutput += data.toString('utf-8');
    });

    javaProcess.on('close', (code) => {
        if (code !== 0) {
            console.error(`Java process exited with code ${code}`);
            console.error(`Error: ${errorOutput}`);
            return res.status(500).json({ error: 'Analysis failed', details: errorOutput });
        }

        try {
            // Find the JSON block in the output
            const jsonStart = output.indexOf('{');
            const jsonEnd = output.lastIndexOf('}') + 1;
            if (jsonStart === -1 || jsonEnd === 0) {
                throw new Error('No JSON output found');
            }
            const jsonStr = output.substring(jsonStart, jsonEnd);
            const result = JSON.parse(jsonStr);
            res.json(result);
        } catch (e) {
            res.status(500).json({ error: 'Failed to parse analysis results', raw: output });
        }
    });
});

app.listen(port, () => {
    console.log(`Server running at http://localhost:${port}`);
});
