package com.atilika.kuromoji.viterbi;

import com.atilika.kuromoji.TokenBase;
import com.atilika.kuromoji.dict.Dictionary;
import com.atilika.kuromoji.viterbi.ViterbiNode;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public interface TokenFactory<T extends TokenBase> {
    T createToken(int i, String str, ViterbiNode.Type type, int i2, Dictionary dictionary);
}
