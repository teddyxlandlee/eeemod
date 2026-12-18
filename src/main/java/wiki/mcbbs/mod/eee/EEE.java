package wiki.mcbbs.mod.eee;

import xland.mcmod.enchlevellangpatch.api.EnchantmentLevelLangPatch;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

public class EEE {
    private final String whitelist = "()（）,.!，。！:：;；?？'‘’\"“”[]【】{}「」『』";
    private static final int MAX_SIZE = 16384;
    private final ConcurrentHashMap<String, String> lruCache = new ConcurrentHashMap<>(MAX_SIZE);
    private final ConcurrentLinkedQueue<Object> queue = new ConcurrentLinkedQueue<>();

    public EEE() {
        EnchantmentLevelLangPatch.registerPatch(s -> true, (translationStorage, key) -> {
            final String originalValue = translationStorage.getOrDefault(key, key);
            String mappedValue = lruCache.get(originalValue);
            if (mappedValue != null) return mappedValue;

            final StringBuilder sb = new StringBuilder(originalValue);
            for (int i = sb.length() - 1; i >= 0; i--) {
                final char c = sb.charAt(i);
                if (!Character.isWhitespace(c) && whitelist.indexOf(c) < 0) {
                    sb.setCharAt(i, 'e');
                }
            }

            mappedValue = sb.toString();

            if (lruCache.putIfAbsent(originalValue, mappedValue) == null) {
                // new cache
                queue.offer(originalValue);
                while (queue.size() > MAX_SIZE) {
                    Object removedKey = queue.poll();
                    if (removedKey == null) break;  // queue already empty
                    ((java.util.Map<?, ?>) lruCache).remove(removedKey);
                    // don't need remove(key, value) to guarantee race-free
                }
            }
            return mappedValue;
        });
        // Config override is no longer required, because LangPatch applies configs in the very end.
    }
}
