package com.atilika.kuromoji.dict;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class DictionaryEntryBase {
    protected final short leftId;
    protected final short rightId;
    protected final String surface;
    protected final short wordCost;

    public DictionaryEntryBase(String str, short s, short s2, short s3) {
        this.surface = str;
        this.leftId = s;
        this.rightId = s2;
        this.wordCost = s3;
    }

    public short getLeftId() {
        return this.leftId;
    }

    public short getRightId() {
        return this.rightId;
    }

    public String getSurface() {
        return this.surface;
    }

    public short getWordCost() {
        return this.wordCost;
    }
}
