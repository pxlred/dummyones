package com.atilika.kuromoji.viterbi;

import com.atilika.kuromoji.TokenBase;
import com.atilika.kuromoji.dict.Dictionary;
import com.atilika.kuromoji.viterbi.ViterbiNode;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public interface TokenFactory<T extends TokenBase> {
    T createToken(int i, String str, ViterbiNode.Type type, int i2, Dictionary dictionary);
}
