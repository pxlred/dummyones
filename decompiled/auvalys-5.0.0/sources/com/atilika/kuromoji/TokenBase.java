package com.atilika.kuromoji;

import com.atilika.kuromoji.dict.Dictionary;
import com.atilika.kuromoji.viterbi.ViterbiNode;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class TokenBase {
    private static final int META_DATA_SIZE = 4;
    private final Dictionary dictionary;
    private final int position;
    private final String surface;
    private final ViterbiNode.Type type;
    private final int wordId;

    public TokenBase(int i, String str, ViterbiNode.Type type, int i2, Dictionary dictionary) {
        this.wordId = i;
        this.surface = str;
        this.type = type;
        this.position = i2;
        this.dictionary = dictionary;
    }

    public String getAllFeatures() {
        return this.dictionary.getAllFeatures(this.wordId);
    }

    public String[] getAllFeaturesArray() {
        return this.dictionary.getAllFeaturesArray(this.wordId);
    }

    public String getFeature(int i) {
        return this.dictionary.getFeature(this.wordId, i - 4);
    }

    public int getPosition() {
        return this.position;
    }

    public String getSurface() {
        return this.surface;
    }

    public boolean isKnown() {
        return this.type == ViterbiNode.Type.KNOWN;
    }

    public boolean isUser() {
        return this.type == ViterbiNode.Type.USER;
    }

    public String toString() {
        return "Token{surface='" + this.surface + "', position=" + this.position + ", type=" + this.type + ", dictionary=" + this.dictionary + ", wordId=" + this.wordId + '}';
    }
}
