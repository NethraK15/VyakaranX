import React, { useState, useMemo, useRef, useEffect } from 'react';
import axios from 'axios';
import Tree from 'react-d3-tree';
import {
  BookOpen, Brain, TreePine, CheckCircle2, AlertTriangle, User, Package,
  Activity, MessageSquareHeart, Loader2, Sparkles, ChevronRight, Star,
  BookMarked, ListChecks, X, Copy, Check, ChevronDown, ChevronUp, Play
} from 'lucide-react';
import { motion, AnimatePresence } from 'framer-motion';

const API_BASE = 'http://localhost:5000/api';

/* ── DATA ─────────────────────────────────────────────────────────── */
const EXAMPLES = [
  'राम पानी पीता है',
  'लड़की किताब पढ़ती है',
  'शेर घास खाता है',
  'बर्फ गर्म होती है',
];

const RULES = [
  { id: 1, color: '#6366f1', emoji: '🔤', title: 'Subject-Verb Gender Agreement', desc: 'The verb must agree in gender with the subject.', good: 'लड़की किताब पढ़ती है', bad: 'लड़की किताब पढ़ता है' },
  { id: 2, color: '#8b5cf6', emoji: '🔁', title: 'Ergative (ने) Case Agreement', desc: 'When "ने" is used, the verb agrees with the object, not the subject.', good: 'राम ने किताब पढ़ी', bad: 'राम ने किताब पढ़ा' },
  { id: 3, color: '#06b6d4', emoji: '🔢', title: 'Plurality Agreement', desc: 'The verb form must match the singular/plural number of the subject.', good: 'लड़के खाते हैं', bad: 'लड़के खाता है' },
  { id: 4, color: '#10b981', emoji: '🐾', title: 'Animacy & Agency', desc: 'Only animate (living) beings can perform action verbs like eat, run, read.', good: 'राम पानी पीता है', bad: 'पानी किताब पढ़ता है' },
  { id: 5, color: '#f59e0b', emoji: '⚡', title: 'Logical Contradiction', desc: 'Words that contradict each other semantically cannot coexist (e.g. ice can\'t be hot).', good: 'आग गरम है', bad: 'बर्फ गर्म होती है' },
  { id: 6, color: '#ef4444', emoji: '📍', title: 'Spatial/Locational Logic', desc: 'Spatial verbs require a valid matching location (e.g. swimming requires water).', good: 'मछली पानी में तैरती है', bad: 'मछली पहाड़ पर तैरती है' },
  { id: 7, color: '#ec4899', emoji: '🙏', title: 'Honorific "आप" Plurality', desc: '"आप" is a formal pronoun and must always take a plural verb form.', good: 'आप खाते हैं', bad: 'आप खाता है' },
  { id: 8, color: '#84cc16', emoji: '✏️', title: 'Adjective-Noun Agreement', desc: 'Adjectives must match the gender and number of the noun they describe.', good: 'अच्छी लड़की', bad: 'अच्छा लड़की' },
  { id: 9, color: '#0ea5e9', emoji: '📎', title: 'Possessive (का/के/की) Agreement', desc: '"का" (MASC SING), "के" (MASC PLUR), "की" (FEM) must match the following noun.', good: 'राम की किताब', bad: 'राम का किताब' },
  { id: 10, color: '#f97316', emoji: '🗣️', title: 'Honorific Level Agreement', desc: '"आप" → formal (हैं/हो). "तुम" → informal (हो). "तू" → intimate (है/था).', good: 'तुम खाते हो', bad: 'तुम खाते हैं' },
  { id: 11, color: '#a855f7', emoji: '🔢', title: 'Numeral-Noun Agreement', desc: 'Numerals greater than one require a plural noun.', good: 'दो लड़के', bad: 'दो लड़का' },
  { id: 12, color: '#14b8a6', emoji: '🚫', title: 'Negation Placement', desc: '"नहीं" must appear before the verb, not after it.', good: 'राम नहीं खाता है', bad: 'राम खाता नहीं' },
  { id: 13, color: '#fb923c', emoji: '↔️', title: 'Transitive vs Intransitive', desc: 'Intransitive verbs (sleep, run) cannot take a direct object.', good: 'लड़का दौड़ता है', bad: 'लड़का किताब दौड़ता है' },
  { id: 14, color: '#64748b', emoji: '📐', title: 'SOV Word Order', desc: 'Hindi follows Subject-Object-Verb (SOV) order. The verb must come last.', good: 'राम पानी पीता है', bad: 'पीता है राम पानी' },
  { id: 15, color: '#dc2626', emoji: '✅', title: 'Ergative (ने) Postposition Validation', desc: '"ने" is only valid with past-tense transitive verbs.', good: 'राम ने खाना खाया', bad: 'राम ने सोया' },
];

const SAMPLE_SENTENCES = [
  {
    cat: '✅ Correct Sentences', color: '#10b981', bg: '#f0fdf4', border: '#a7f3d0', items: [
      { s: 'राम पानी पीता है', note: 'Simple action sentence (MASC subject + MASC verb)' },
      { s: 'लड़की किताब पढ़ती है', note: 'FEM subject + FEM verb agreement' },
      { s: 'लड़के खेलते हैं', note: 'Plural subject with plural verb' },
      { s: 'आप क्या खाते हैं', note: 'Formal pronoun with correct plural' },
      { s: 'राम ने किताब पढ़ी', note: 'Ergative "ने" with FEM object' },
      { s: 'मछली पानी में तैरती है', note: 'Valid spatial logic' },
      { s: 'अच्छी लड़की पढ़ती है', note: 'FEM adjective + FEM noun agreement' },
      { s: 'दो लड़के खेलते हैं', note: 'Numeral + plural noun' },
    ]
  },
  {
    cat: '❌ Semantic Violations', color: '#dc2626', bg: '#fef2f2', border: '#fecaca', items: [
      { s: 'शेर घास खाता है', note: 'Rule 4: Animacy — lion doesn\'t eat grass (logically unusual)' },
      { s: 'बर्फ गर्म होती है', note: 'Rule 5: Contradiction — ice cannot be hot' },
      { s: 'लड़की किताब पढ़ता है', note: 'Rule 1: Gender mismatch — FEM subject, MASC verb' },
      { s: 'राम ने सोया', note: 'Rule 15: "ने" with intransitive verb' },
      { s: 'लड़के खाता है', note: 'Rule 3: Plurality mismatch — plural subject, singular verb' },
      { s: 'अच्छा लड़की पढ़ती है', note: 'Rule 8: Adjective (MASC) + noun (FEM) mismatch' },
      { s: 'राम का किताब', note: 'Rule 9: "का" (MASC) doesn\'t match किताब (FEM)' },
      { s: 'तुम खाते हैं', note: 'Rule 10: "तुम" should use "हो", not "हैं"' },
    ]
  },
];

/* ── Floating Hindi Alphabets Background ──────────────────────── */
const HINDI_CHARS = [
  'अ', 'आ', 'इ', 'ई', 'उ', 'ऊ', 'ए', 'ऐ', 'ओ', 'औ',
  'क', 'ख', 'ग', 'घ', 'च', 'छ', 'ज', 'झ', 'ट', 'ठ',
  'ड', 'ढ', 'त', 'थ', 'द', 'ध', 'न', 'प', 'फ', 'ब',
  'भ', 'म', 'य', 'र', 'ल', 'व', 'श', 'ष', 'स', 'ह',
  'क्ष', 'त्र', 'ज्ञ', 'श्र', 'ण', 'ञ', 'ट', 'ध', 'फ', 'ढ'
];

// Deterministic positions so they don't re-randomize on re-render
const FLOAT_ITEMS = Array.from({ length: 18 }, (_, i) => ({
  id: i,
  char: HINDI_CHARS[i % HINDI_CHARS.length],
  // Put half on the far left (0-12%) and half on the far right (86-96%)
  left: `${i % 2 === 0 ? (i * 4.3) % 12 : 86 + ((i * 3.7) % 10)}%`,
  top: `${(i * 9.1 + 3) % 100}%`,
  size: [36, 48, 64, 80, 96][i % 5], // Made them much bigger
  duration: 8 + (i % 7) * 2,
  delay: (i % 9) * -2.1,
  opacity: [0.24, 0.28, 0.35, 0.26, 0.32][i % 5], // Increased opacity greatly
}));

const FloatingAlphabets = () => (
  <div style={{
    position: 'absolute', inset: 0, pointerEvents: 'none', zIndex: 0, overflow: 'hidden', minHeight: '100%',
  }}>
    {FLOAT_ITEMS.map(item => (
      <motion.span
        key={item.id}
        className="hindi-text"
        animate={{ y: [0, -40, 0], rotate: [0, 8, -8, 0], scale: [1, 1.08, 1] }}
        transition={{ duration: item.duration, delay: item.delay, repeat: Infinity, ease: 'easeInOut' }}
        style={{
          position: 'absolute',
          left: item.left,
          top: item.top,
          fontSize: item.size,
          fontWeight: 800,
          opacity: item.opacity,
          color: ['#6366f1', '#8b5cf6', '#06b6d4', '#10b981', '#f59e0b'][item.id % 5],
          userSelect: 'none',
          lineHeight: 1,
        }}
      >
        {item.char}
      </motion.span>
    ))}
  </div>
);

/* ── Subcomponents ────────────────────────────────────────────────── */
const Chip = ({ text, onClick }) => (
  <button onClick={onClick} className="chip">
    <Play size={12} style={{ marginRight: 6, opacity: 0.7 }} />
    {text}
  </button>
);

const GrammarRow = ({ icon: Icon, label, value, color }) => (
  <div className="grammar-row">
    <span className="grammar-label"><Icon size={15} /> {label}</span>
    <span className="grammar-value" style={{ color, background: `${color}15` }}>{value}</span>
  </div>
);

const CustomNode = ({ nodeDatum }) => {
  const isLeaf = !nodeDatum.children || nodeDatum.children.length === 0;
  const hasWord = !!nodeDatum.text;
  const w = hasWord ? 190 : 170;
  const h = hasWord ? 76 : 54;
  const rx = 18;
  return (
    <g>
      <rect width={w} height={h} x={-w / 2} y={-h / 2} rx={rx}
        fill={isLeaf ? '#ecfdf5' : '#eef2ff'} stroke={isLeaf ? '#34d399' : '#818cf8'} strokeWidth="2.5"
        style={{ filter: 'drop-shadow(0 3px 8px rgba(99,102,241,0.12))' }}
      />
      {/* Grammar label at top */}
      <text fill={isLeaf ? '#059669' : '#6366f1'} fontSize="10" fontWeight="800"
        textAnchor="middle" dominantBaseline="middle"
        y={hasWord ? -(h / 2 - 14) : 0}
        style={{ fontFamily: 'Outfit, sans-serif', letterSpacing: '0.5px', textTransform: 'uppercase', opacity: 0.7 }}>
        {nodeDatum.name.replace(/Context|context/g, '')}
      </text>
      {/* Hindi word at bottom */}
      {hasWord && (
        <text fill="#1e293b" fontSize="16" fontWeight="800"
          textAnchor="middle" dominantBaseline="middle"
          y={(h / 2 - 14)}
          style={{ fontFamily: "'Baloo 2', 'Nirmala UI', sans-serif" }}>
          {nodeDatum.text}
        </text>
      )}
    </g>
  );
};

/* ── Copy Button ─────────────────────────────────────── */
const CopyBtn = ({ text, onAnalyze }) => {
  const [copied, setCopied] = useState(false);
  const handleCopy = () => {
    navigator.clipboard.writeText(text);
    setCopied(true);
    setTimeout(() => setCopied(false), 1500);
  };
  return (
    <div style={{ display: 'flex', gap: 6, flexShrink: 0 }}>
      <button onClick={handleCopy} title="Copy" style={{ display: 'inline-flex', alignItems: 'center', gap: 4, padding: '6px 12px', borderRadius: 10, background: copied ? '#f0fdf4' : '#f8fafc', border: `1.5px solid ${copied ? '#86efac' : '#e2e8f0'}`, color: copied ? '#16a34a' : '#64748b', cursor: 'pointer', fontSize: 12, fontWeight: 600, transition: 'all 0.15s' }}>
        {copied ? <Check size={13} /> : <Copy size={13} />}
        {copied ? 'Copied!' : 'Copy'}
      </button>
      <button onClick={() => onAnalyze(text)} title="Analyze" style={{ display: 'inline-flex', alignItems: 'center', gap: 4, padding: '6px 14px', borderRadius: 10, background: 'linear-gradient(135deg,#6366f1,#8b5cf6)', border: 'none', color: 'white', cursor: 'pointer', fontSize: 12, fontWeight: 700, boxShadow: '0 2px 8px rgba(99,102,241,0.25)', transition: 'all 0.15s' }}>
        <Play size={12} /> Try
      </button>
    </div>
  );
};

/* ── Modal ─────────────────────────────────────────────────────────── */
const Modal = ({ title, emoji, onClose, children }) => (
  <AnimatePresence>
    <motion.div
      initial={{ opacity: 0 }} animate={{ opacity: 1 }} exit={{ opacity: 0 }}
      onClick={onClose}
      style={{ position: 'fixed', inset: 0, background: 'rgba(15,23,42,0.55)', backdropFilter: 'blur(6px)', zIndex: 1000, display: 'flex', alignItems: 'center', justifyContent: 'center', padding: 16 }}
    >
      <motion.div
        initial={{ scale: 0.88, opacity: 0, y: 32 }} animate={{ scale: 1, opacity: 1, y: 0 }} exit={{ scale: 0.92, opacity: 0 }}
        transition={{ type: 'spring', stiffness: 320, damping: 28 }}
        onClick={e => e.stopPropagation()}
        style={{ background: 'white', borderRadius: 28, width: '100%', maxWidth: 780, maxHeight: '88vh', overflow: 'hidden', display: 'flex', flexDirection: 'column', boxShadow: '0 32px 80px rgba(0,0,0,0.22)' }}
      >
        {/* Modal Header */}
        <div style={{ padding: '24px 28px 20px', borderBottom: '2px solid #f1f5f9', display: 'flex', alignItems: 'center', justifyContent: 'space-between', flexShrink: 0 }}>
          <div style={{ display: 'flex', alignItems: 'center', gap: 12 }}>
            <span style={{ fontSize: 28 }}>{emoji}</span>
            <h2 style={{ fontSize: 22, color: '#1e293b', margin: 0 }}>{title}</h2>
          </div>
          <button onClick={onClose} style={{ background: '#f1f5f9', border: 'none', borderRadius: 12, padding: '8px 10px', cursor: 'pointer', display: 'inline-flex', color: '#64748b', transition: 'all 0.15s' }}
            onMouseOver={e => e.currentTarget.style.background = '#e2e8f0'} onMouseOut={e => e.currentTarget.style.background = '#f1f5f9'}>
            <X size={20} />
          </button>
        </div>
        {/* Modal Body */}
        <div style={{ overflowY: 'auto', padding: '20px 28px 28px', flex: 1 }} className="custom-scrollbar">
          {children}
        </div>
      </motion.div>
    </motion.div>
  </AnimatePresence>
);

/* ── Rules Panel Content ─────────────────────────────── */
const RulesContent = () => {
  const [expanded, setExpanded] = useState(null);
  return (
    <div style={{ display: 'flex', flexDirection: 'column', gap: 10 }}>
      <p style={{ fontSize: 14, color: '#64748b', marginBottom: 8, fontWeight: 500 }}>
        The analyzer checks 15 semantic and grammatical rules for every Hindi sentence.
      </p>
      {RULES.map(r => (
        <div key={r.id} style={{ borderRadius: 18, border: `2px solid`, borderColor: expanded === r.id ? r.color + '55' : '#f1f5f9', overflow: 'hidden', transition: 'all 0.2s', background: expanded === r.id ? r.color + '08' : 'white' }}>
          <button
            onClick={() => setExpanded(expanded === r.id ? null : r.id)}
            style={{ width: '100%', display: 'flex', alignItems: 'center', gap: 12, padding: '14px 18px', background: 'transparent', border: 'none', cursor: 'pointer', textAlign: 'left' }}
          >
            <span style={{ width: 32, height: 32, borderRadius: 10, background: r.color + '18', display: 'inline-flex', alignItems: 'center', justifyContent: 'center', fontSize: 16, flexShrink: 0 }}>{r.emoji}</span>
            <span style={{ flex: 1, fontWeight: 700, color: '#1e293b', fontSize: 15 }}>
              <span style={{ color: r.color, marginRight: 6, fontSize: 12, fontWeight: 800, textTransform: 'uppercase', letterSpacing: '0.5px' }}>Rule {r.id}</span>
              {r.title}
            </span>
            {expanded === r.id ? <ChevronUp size={18} color="#94a3b8" /> : <ChevronDown size={18} color="#94a3b8" />}
          </button>
          <AnimatePresence>
            {expanded === r.id && (
              <motion.div initial={{ height: 0, opacity: 0 }} animate={{ height: 'auto', opacity: 1 }} exit={{ height: 0, opacity: 0 }} style={{ overflow: 'hidden' }}>
                <div style={{ padding: '0 18px 18px 62px' }}>
                  <p style={{ fontSize: 14, color: '#475569', marginBottom: 14, lineHeight: 1.6 }}>{r.desc}</p>
                  <div style={{ display: 'grid', gridTemplateColumns: '1fr 1fr', gap: 10 }}>
                    <div style={{ background: '#f0fdf4', border: '1.5px solid #86efac', borderRadius: 12, padding: '12px 14px' }}>
                      <span style={{ fontSize: 11, fontWeight: 800, color: '#16a34a', textTransform: 'uppercase', letterSpacing: '0.5px', display: 'block', marginBottom: 6 }}>✅ Valid</span>
                      <span className="hindi-text" style={{ fontSize: 16, fontWeight: 700, color: '#14532d' }}>{r.good}</span>
                    </div>
                    <div style={{ background: '#fef2f2', border: '1.5px solid #fca5a5', borderRadius: 12, padding: '12px 14px' }}>
                      <span style={{ fontSize: 11, fontWeight: 800, color: '#dc2626', textTransform: 'uppercase', letterSpacing: '0.5px', display: 'block', marginBottom: 6 }}>❌ Violation</span>
                      <span className="hindi-text" style={{ fontSize: 16, fontWeight: 700, color: '#7f1d1d' }}>{r.bad}</span>
                    </div>
                  </div>
                </div>
              </motion.div>
            )}
          </AnimatePresence>
        </div>
      ))}
    </div>
  );
};

/* ── Sample Sentences Content ─────────────────────────── */
const SamplesContent = ({ onAnalyze, onClose }) => (
  <div style={{ display: 'flex', flexDirection: 'column', gap: 24 }}>
    <p style={{ fontSize: 14, color: '#64748b', fontWeight: 500 }}>
      Try these sentences in the analyzer! Click <strong>Try</strong> to auto-analyze, or <strong>Copy</strong> to paste manually.
    </p>
    {SAMPLE_SENTENCES.map(group => (
      <div key={group.cat}>
        <h3 style={{ fontSize: 15, color: '#1e293b', marginBottom: 12, paddingBottom: 8, borderBottom: '2px solid #f1f5f9' }}>{group.cat}</h3>
        <div style={{ display: 'flex', flexDirection: 'column', gap: 8 }}>
          {group.items.map(item => (
            <div key={item.s} style={{ display: 'flex', alignItems: 'center', justifyContent: 'space-between', gap: 12, background: group.bg, border: `2px solid ${group.border}`, borderRadius: 16, padding: '12px 16px', flexWrap: 'wrap', rowGap: 8 }}>
              <div style={{ flex: 1, minWidth: 0 }}>
                <span className="hindi-text" style={{ fontSize: 18, fontWeight: 700, color: group.color, display: 'block' }}>{item.s}</span>
                <span style={{ fontSize: 12, color: '#64748b', marginTop: 2, display: 'block' }}>{item.note}</span>
              </div>
              <CopyBtn text={item.s} onAnalyze={(s) => { onAnalyze(s); onClose(); }} />
            </div>
          ))}
        </div>
      </div>
    ))}
  </div>
);

/* ── Note Content ─────────────────────────────── */
const CREATORS = [
  { name: 'Nethra Kanagaraj', emoji: '🌸', color: '#1d4ed8', bg: '#eff6ff', border: '#bfdbfe' },
  { name: 'S Adwaitha', emoji: '🌼', color: '#7c3aed', bg: '#f5f3ff', border: '#ddd6fe' },
  { name: 'Muppidi Chandana', emoji: '🌺', color: '#0891b2', bg: '#ecfeff', border: '#a5f3fc' },
];

const NoteContent = () => (
  <div style={{ display: 'flex', flexDirection: 'column', alignItems: 'center', gap: 32, padding: '8px 0 16px' }}>

    {/* Heart icon */}
    <motion.div initial={{ scale: 0 }} animate={{ scale: 1 }} transition={{ type: 'spring', stiffness: 300, damping: 18 }}>
      <span style={{ fontSize: 64 }}>💝</span>
    </motion.div>

    <div style={{ textAlign: 'center' }}>
      <h3 style={{ fontSize: 20, color: '#1e293b', marginBottom: 8 }}>This project was crafted with love by</h3>
      <p style={{ fontSize: 14, color: '#94a3b8', fontWeight: 500 }}>Three students passionate about linguistics & code 🎓</p>
    </div>

    {/* Creator Cards */}
    <div style={{ display: 'flex', flexDirection: 'column', gap: 14, width: '100%' }}>
      {CREATORS.map((c, i) => (
        <motion.div key={c.name}
          initial={{ opacity: 0, x: -24 }} animate={{ opacity: 1, x: 0 }} transition={{ delay: i * 0.12 }}
          style={{ display: 'flex', alignItems: 'center', gap: 16, background: c.bg, border: `2px solid ${c.border}`, borderRadius: 20, padding: '18px 22px' }}
        >
          <span style={{ width: 52, height: 52, borderRadius: '50%', background: 'white', display: 'flex', alignItems: 'center', justifyContent: 'center', fontSize: 26, flexShrink: 0, boxShadow: `0 4px 14px ${c.border}` }}>{c.emoji}</span>
          <div>
            <p style={{ fontSize: 19, fontWeight: 800, color: c.color, margin: 0 }}>{c.name}</p>
            <p style={{ fontSize: 13, color: '#94a3b8', margin: '2px 0 0', fontWeight: 500 }}>B.Tech CSE · Hindi NLP Project</p>
          </div>
        </motion.div>
      ))}
    </div>

    {/* Message */}
    <div style={{ background: 'linear-gradient(135deg, #fdf2f8 0%, #f5f3ff 50%, #ecfeff 100%)', border: '2px solid #e0e7ff', borderRadius: 20, padding: '20px 24px', textAlign: 'center', width: '100%' }}>
      <p style={{ fontSize: 16, color: '#4f46e5', fontWeight: 700, lineHeight: 1.7, margin: 0 }}>
        "We built this tool to make Hindi grammar fun & accessible for students everywhere.
        Every rule, every animation, every word — made with 💜"
      </p>
    </div>

    <p style={{ fontSize: 13, color: '#cbd5e1', fontWeight: 500, textAlign: 'center' }}>
      Hindi Semantic Parser · 2025–2026 · Made with React, Java & ANTLR
    </p>
  </div>
);

/* ── App ─────────────────────────────────────────────────────────── */
const App = () => {
  const [input, setInput] = useState('');
  const [loading, setLoading] = useState(false);
  const [result, setResult] = useState(null);
  const [error, setError] = useState(null);
  const [showRules, setShowRules] = useState(false);
  const [showSamples, setShowSamples] = useState(false);
  const [showNote, setShowNote] = useState(false);
  const inputRef = useRef(null);

  useEffect(() => { inputRef.current?.focus(); }, []);

  const analyze = async (sentence) => {
    const text = (sentence ?? input).trim();
    if (!text || loading) return;
    setInput(text);
    setLoading(true);
    setError(null);
    setResult(null);
    try {
      const res = await axios.post(`${API_BASE}/analyze`, { sentence: text });
      setResult(res.data);
    } catch (err) {
      setError(err.response?.data?.error || '⚡ Server not reachable. Make sure the backend is running on port 5000.');
    } finally {
      setLoading(false);
    }
  };

  const parsedData = useMemo(() => {
    if (!result?.report) return null;
    const lines = result.report.split('\n');
    const data = { subject: '—', object: '—', verb: '—', status: 'valid', violations: [] };
    lines.forEach(line => {
      if (line.includes('Subject:')) data.subject = line.split('Subject:')[1].trim().replace(/\|/g, '').trim();
      if (line.includes('Object:')) data.object = line.split('Object:')[1].trim().replace(/\|/g, '').trim();
      if (line.includes('Verb:')) data.verb = line.split('Verb:')[1].trim().replace(/\|/g, '').trim();
      const lo = line.toLowerCase();
      if (lo.includes('rule') || lo.includes('mismatch') || lo.includes('violation') || lo.includes('error')) {
        const msg = line.replace(/^\|\s*/, '').replace(/\s*\|$/, '').trim();
        if (msg) { data.violations.push(msg); data.status = 'invalid'; }
      }
    });
    return data;
  }, [result]);

  return (
    <div style={{
      minHeight: '100vh',
      display: 'flex', flexDirection: 'column', alignItems: 'center',
      position: 'relative',
      background: 'linear-gradient(135deg, #eef2ff 0%, #e0f2fe 40%, #f0fdf4 80%, #fdf4ff 100%)',
    }}>
      {/* Glowing orb accents */}
      <div style={{ position: 'fixed', top: '-10%', left: '-8%', width: 480, height: 480, borderRadius: '50%', background: 'radial-gradient(circle, rgba(99,102,241,0.12) 0%, transparent 70%)', pointerEvents: 'none', zIndex: 0 }} />
      <div style={{ position: 'fixed', bottom: '-12%', right: '-8%', width: 520, height: 520, borderRadius: '50%', background: 'radial-gradient(circle, rgba(16,185,129,0.1) 0%, transparent 70%)', pointerEvents: 'none', zIndex: 0 }} />
      <div style={{ position: 'fixed', top: '40%', right: '5%', width: 320, height: 320, borderRadius: '50%', background: 'radial-gradient(circle, rgba(245,158,11,0.07) 0%, transparent 70%)', pointerEvents: 'none', zIndex: 0 }} />

      {/* Floating Hindi Alphabets */}
      <FloatingAlphabets />

      {/* ── HEADER ─────────────────────────────── */}
      <header style={{ width: '100%', textAlign: 'center', padding: '52px 24px 36px' }}>
        <div style={{ display: 'flex', justifyContent: 'center', gap: 20, marginBottom: 24 }}>
          <motion.div initial={{ y: -20, opacity: 0 }} animate={{ y: 0, opacity: 1 }} transition={{ delay: 0 }} className="float-anim"
            style={{ background: '#fef3c7', borderRadius: 18, padding: 12, display: 'inline-flex', boxShadow: '0 4px 16px rgba(245,158,11,0.2)' }}>
            <BookOpen size={26} color="#d97706" />
          </motion.div>
          <motion.div initial={{ y: -20, opacity: 0 }} animate={{ y: 0, opacity: 1 }} transition={{ delay: 0.1 }} className="float-anim-2"
            style={{ background: '#eef2ff', borderRadius: 18, padding: 12, display: 'inline-flex', boxShadow: '0 4px 16px rgba(99,102,241,0.2)' }}>
            <Brain size={26} color="#6366f1" />
          </motion.div>
          <motion.div initial={{ y: -20, opacity: 0 }} animate={{ y: 0, opacity: 1 }} transition={{ delay: 0.2 }} className="float-anim-3"
            style={{ background: '#f0fdf4', borderRadius: 18, padding: 12, display: 'inline-flex', boxShadow: '0 4px 16px rgba(16,185,129,0.2)' }}>
            <TreePine size={26} color="#10b981" />
          </motion.div>
        </div>
        <motion.h1 initial={{ opacity: 0, y: 20 }} animate={{ opacity: 1, y: 0 }}
          style={{ fontSize: 'clamp(2rem, 5vw, 3.4rem)', margin: '0 auto 12px', lineHeight: 1.1 }}>
          Hindi <span className="gradient-text">Sentence Analyzer</span>
        </motion.h1>
        <motion.p initial={{ opacity: 0 }} animate={{ opacity: 1 }} transition={{ delay: 0.2 }}
          style={{ fontSize: 17, color: '#64748b', fontWeight: 500, marginBottom: 22 }}>
          Understand how Hindi sentences work! 🇮🇳
        </motion.p>

        {/* ── NAV BUTTONS ─────────── */}
        <motion.div initial={{ opacity: 0, y: 10 }} animate={{ opacity: 1, y: 0 }} transition={{ delay: 0.3 }}
          style={{ display: 'flex', gap: 12, justifyContent: 'center', flexWrap: 'wrap' }}>
          <button onClick={() => setShowRules(true)} className="nav-btn nav-btn-purple">
            <ListChecks size={17} /> 15 Rules
          </button>
          <button onClick={() => setShowSamples(true)} className="nav-btn nav-btn-emerald">
            <BookMarked size={17} /> Sample Sentences
          </button>
        </motion.div>
      </header>

      {/* ── MAIN ─────────────────────────────── */}
      <main style={{ width: '100%', maxWidth: 900, padding: '0 24px 80px', display: 'flex', flexDirection: 'column', alignItems: 'center', gap: 32 }}>

        {/* ── INPUT ─────────────────────────── */}
        <motion.div initial={{ opacity: 0, y: 24 }} animate={{ opacity: 1, y: 0 }} transition={{ delay: 0.15 }} style={{ width: '100%' }}>
          <form
            onSubmit={(e) => { e.preventDefault(); analyze(); }}
            style={{ display: 'flex', alignItems: 'center', gap: 12, background: 'rgba(255,255,255,0.95)', border: '3px solid rgba(99,102,241,0.15)', borderRadius: 28, padding: '10px 10px 10px 24px', boxShadow: '0 8px 40px rgba(99,102,241,0.1)', transition: 'border-color 0.2s' }}
            onFocus={e => e.currentTarget.style.borderColor = 'rgba(99,102,241,0.4)'}
            onBlur={e => e.currentTarget.style.borderColor = 'rgba(99,102,241,0.15)'}
          >
            <input ref={inputRef} type="text" value={input} onChange={e => setInput(e.target.value)}
              placeholder="यहाँ हिंदी वाक्य लिखें..." className="hindi-text"
              style={{ flex: 1, border: 'none', outline: 'none', background: 'transparent', fontSize: 'clamp(1.2rem, 3vw, 1.6rem)', fontWeight: 700, color: '#1e293b', minWidth: 0 }}
            />
            <button type="submit" disabled={loading || !input.trim()} className="btn-analyze">
              {loading ? <><Loader2 size={20} className="animate-spin" /> Analyzing...</> : <><Sparkles size={18} /> Analyze</>}
            </button>
          </form>
          <div style={{ display: 'flex', flexWrap: 'wrap', gap: 10, justifyContent: 'center', marginTop: 18 }}>
            {EXAMPLES.map(ex => <Chip key={ex} text={ex} onClick={() => analyze(ex)} />)}
          </div>
        </motion.div>

        {/* ── ERROR ─────────────────────────── */}
        <AnimatePresence>
          {error && (
            <motion.div initial={{ opacity: 0, y: -10 }} animate={{ opacity: 1, y: 0 }} exit={{ opacity: 0 }}
              style={{ width: '100%', background: '#fef2f2', border: '2px solid #fecaca', borderRadius: 20, padding: '18px 24px', color: '#dc2626', fontWeight: 600, textAlign: 'center' }}>
              {error}
            </motion.div>
          )}
        </AnimatePresence>

        {/* ── RESULTS ─────────────────────────── */}
        <AnimatePresence>
          {result && parsedData && (
            <motion.div initial={{ opacity: 0, y: 30 }} animate={{ opacity: 1, y: 0 }} exit={{ opacity: 0 }} transition={{ duration: 0.4 }}
              style={{ width: '100%', display: 'flex', flexDirection: 'column', gap: 24 }}>

              {/* 3 Cards */}
              <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(260px, 1fr))', gap: 20, width: '100%' }}>

                {/* Card 1 — Grammar */}
                <div className="result-card">
                  <div style={{ display: 'flex', alignItems: 'center', gap: 12, paddingBottom: 16, borderBottom: '2px solid #f1f5f9' }}>
                    <span style={{ background: '#eef2ff', borderRadius: 14, padding: 10, display: 'inline-flex' }}><Activity size={22} color="#6366f1" /></span>
                    <div>
                      <h3 style={{ fontSize: 17, color: '#1e293b', margin: 0 }}>Grammar Structure</h3>
                      <p style={{ fontSize: 12, color: '#94a3b8', margin: 0 }}>Subject · Object · Verb</p>
                    </div>
                  </div>
                  <div style={{ display: 'flex', flexDirection: 'column', gap: 10 }}>
                    <GrammarRow icon={User} label="Subject" value={parsedData.subject} color="#6366f1" />
                    <GrammarRow icon={Package} label="Object" value={parsedData.object} color="#0891b2" />
                    <GrammarRow icon={Activity} label="Verb" value={parsedData.verb} color="#d97706" />
                  </div>
                </div>

                {/* Card 2 — Semantics */}
                <div className="result-card" style={{ alignItems: 'center', textAlign: 'center', justifyContent: 'center' }}>
                  <div style={{ display: 'flex', alignItems: 'center', gap: 12, paddingBottom: 16, borderBottom: '2px solid #f1f5f9', width: '100%' }}>
                    <span style={{ background: '#fef3c7', borderRadius: 14, padding: 10, display: 'inline-flex' }}><Sparkles size={22} color="#d97706" /></span>
                    <div style={{ textAlign: 'left' }}>
                      <h3 style={{ fontSize: 17, color: '#1e293b', margin: 0 }}>Does it make sense?</h3>
                      <p style={{ fontSize: 12, color: '#94a3b8', margin: 0 }}>Semantic validity check</p>
                    </div>
                  </div>
                  <div style={{ flex: 1, display: 'flex', flexDirection: 'column', alignItems: 'center', justifyContent: 'center', gap: 16, padding: '8px 0' }}>
                    {parsedData.status === 'valid' ? (
                      <>
                        <div className="bounce-in" style={{ width: 88, height: 88, background: '#d1fae5', borderRadius: '50%', display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
                          <CheckCircle2 size={52} color="#10b981" />
                        </div>
                        <div><p style={{ fontSize: 22, fontWeight: 800, color: '#059669', margin: 0 }}>Yes! ✔</p>
                          <p style={{ fontSize: 14, color: '#64748b', margin: '4px 0 0' }}>Logically correct sentence</p></div>
                      </>
                    ) : (
                      <>
                        <div className="bounce-in" style={{ width: 88, height: 88, background: '#fef3c7', borderRadius: '50%', display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
                          <AlertTriangle size={52} color="#f59e0b" />
                        </div>
                        <div><p style={{ fontSize: 22, fontWeight: 800, color: '#d97706', margin: 0 }}>Wait... ⚠️</p>
                          <p style={{ fontSize: 14, color: '#64748b', margin: '4px 0 0' }}>Something seems unusual</p></div>
                      </>
                    )}
                  </div>
                </div>

                {/* Card 3 — Teacher's Note */}
                <div className="result-card" style={{ background: 'linear-gradient(135deg, rgba(238,242,255,0.9) 0%, rgba(240,253,244,0.9) 100%)', borderColor: 'rgba(99,102,241,0.15)' }}>
                  <div style={{ display: 'flex', alignItems: 'center', gap: 12, paddingBottom: 16, borderBottom: '2px solid rgba(99,102,241,0.12)' }}>
                    <span style={{ background: 'white', borderRadius: 14, padding: 10, display: 'inline-flex', boxShadow: '0 2px 8px rgba(99,102,241,0.1)' }}><MessageSquareHeart size={22} color="#6366f1" /></span>
                    <div>
                      <h3 style={{ fontSize: 17, color: '#1e293b', margin: 0 }}>Teacher's Note</h3>
                      <p style={{ fontSize: 12, color: '#94a3b8', margin: 0 }}>Feedback & explanation</p>
                    </div>
                  </div>
                  <div style={{ flex: 1, display: 'flex', flexDirection: 'column', gap: 10 }}>
                    {parsedData.violations.length > 0 ? (
                      <>
                        <p style={{ fontSize: 13, color: '#64748b', fontWeight: 600 }}>I found some interesting points:</p>
                        {parsedData.violations.map((v, i) => (
                          <div key={i} style={{ display: 'flex', gap: 10, alignItems: 'flex-start', background: 'rgba(255,255,255,0.7)', borderRadius: 14, padding: '12px 14px', border: '1px solid rgba(99,102,241,0.12)', fontSize: 13, color: '#475569' }}>
                            <span style={{ flexShrink: 0 }}>👉</span><span>{v}</span>
                          </div>
                        ))}
                      </>
                    ) : (
                      <div style={{ flex: 1, display: 'flex', flexDirection: 'column', alignItems: 'center', justifyContent: 'center', gap: 12, textAlign: 'center', padding: '12px 0' }}>
                        <Star size={40} color="#6366f1" fill="#c7d2fe" strokeWidth={1.5} />
                        <p style={{ fontSize: 15, fontWeight: 700, color: '#4f46e5', lineHeight: 1.5 }}>
                          Great! This sentence follows correct Hindi grammar and logic. Keep it up! 👏
                        </p>
                      </div>
                    )}
                  </div>
                </div>
              </div>

              {/* Parse Tree */}
              <div className="glass-card" style={{ padding: 32, width: '100%' }}>
                <div style={{ display: 'flex', alignItems: 'center', gap: 16, marginBottom: 24 }}>
                  <span style={{ background: '#f0fdf4', borderRadius: 18, padding: 14, display: 'inline-flex', boxShadow: '0 4px 12px rgba(16,185,129,0.15)' }}><TreePine size={28} color="#10b981" /></span>
                  <div>
                    <h2 style={{ fontSize: 22, color: '#1e293b', margin: 0 }}>Visual Sentence Tree</h2>
                    <p style={{ fontSize: 14, color: '#64748b', margin: '2px 0 0' }}>See how the parts of your sentence connect! 🌳</p>
                  </div>
                </div>
                <div style={{ height: 520, borderRadius: 20, background: 'rgba(238,242,255,0.3)', border: '2px solid rgba(199,210,254,0.4)', overflow: 'hidden', position: 'relative', width: '100%' }}>
                  <Tree data={result.tree} orientation="vertical" pathFunc="step" translate={{ x: 380, y: 80 }} nodeSize={{ x: 210, y: 130 }}
                    renderCustomNodeElement={(rd3tProps) => <CustomNode {...rd3tProps} />}
                    collapsible={false} zoomable={true} separation={{ siblings: 1.2, nonSiblings: 1.4 }} />
                </div>
              </div>
            </motion.div>
          )}
        </AnimatePresence>
      </main>

      {/* ── FOOTER ─────────────────────────────── */}
      <footer style={{ textAlign: 'center', padding: '28px 24px 40px', display: 'flex', flexDirection: 'column', alignItems: 'center', gap: 16 }}>
        <p style={{ color: '#94a3b8', fontSize: 14, fontWeight: 500 }}>Built with ❤️ for students learning Hindi Grammar 🇮🇳</p>
        <button onClick={() => setShowNote(true)}
          style={{ display: 'inline-flex', alignItems: 'center', gap: 8, padding: '10px 22px', borderRadius: 50, background: 'rgba(255,255,255,0.8)', border: '2px solid rgba(236,72,153,0.2)', color: '#db2777', fontWeight: 700, fontSize: 14, cursor: 'pointer', transition: 'all 0.2s', backdropFilter: 'blur(8px)', boxShadow: '0 2px 12px rgba(236,72,153,0.1)' }}
          onMouseOver={e => { e.currentTarget.style.background = '#fdf2f8'; e.currentTarget.style.borderColor = 'rgba(236,72,153,0.4)'; e.currentTarget.style.transform = 'translateY(-2px)'; e.currentTarget.style.boxShadow = '0 6px 20px rgba(236,72,153,0.18)'; }}
          onMouseOut={e => { e.currentTarget.style.background = 'rgba(255,255,255,0.8)'; e.currentTarget.style.borderColor = 'rgba(236,72,153,0.2)'; e.currentTarget.style.transform = 'translateY(0)'; e.currentTarget.style.boxShadow = '0 2px 12px rgba(236,72,153,0.1)'; }}
        >
          💌 Note from us
        </button>
      </footer>

      {/* ── MODALS ─────────────────────────────── */}
      {showRules && (
        <Modal title="15 Semantic Rules" emoji="📐" onClose={() => setShowRules(false)}>
          <RulesContent />
        </Modal>
      )}
      {showSamples && (
        <Modal title="Sample Sentences" emoji="📚" onClose={() => setShowSamples(false)}>
          <SamplesContent onAnalyze={analyze} onClose={() => setShowSamples(false)} />
        </Modal>
      )}
      {showNote && (
        <Modal title="Note from Us" emoji="💌" onClose={() => setShowNote(false)}>
          <NoteContent />
        </Modal>
      )}
    </div>
  );
};

export default App;
