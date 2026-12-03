package com.atilika.kuromoji.compile;

import com.atilika.kuromoji.trie.DoubleArrayTrie;
import com.atilika.kuromoji.trie.Trie;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class DoubleArrayTrieCompiler {
    public static DoubleArrayTrie build(List<String> list, boolean z) {
        Trie trie = new Trie();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            trie.add(it.next());
        }
        DoubleArrayTrie doubleArrayTrie = new DoubleArrayTrie(z);
        doubleArrayTrie.build(trie);
        return doubleArrayTrie;
    }
}
