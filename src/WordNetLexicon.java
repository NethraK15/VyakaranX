import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class WordNetLexicon {

    public static class WordNetInfo {
        public String pos;
        public boolean animate;
        public String gender;
        public String plurality;
        public String gloss;
    }

    private static final Map<String, WordNetInfo> cache = new HashMap<>();

    public static WordNetInfo lookup(String word) {
        if (cache.containsKey(word)) return cache.get(word);
        try {
            ProcessBuilder pb = new ProcessBuilder("python", "hindi_wordnet.py", word);
            pb.environment().put("PYTHONUTF8", "1");
            Process p = pb.start();
            BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream(), "UTF-8"));
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("SUCCESS|")) {
                    String[] parts = line.split("\\|");
                    if (parts.length >= 6) {
                        WordNetInfo info = new WordNetInfo();
                        info.pos = parts[1];
                        info.animate = parts[2].equals("true");
                        info.gender = parts[3];
                        info.plurality = parts[4];
                        info.gloss = parts[5];
                        cache.put(word, info);
                        return info;
                    }
                }
            }
            p.waitFor();
        } catch (Exception e) {
            // ignore
        }
        cache.put(word, null);
        return null;
    }
}
