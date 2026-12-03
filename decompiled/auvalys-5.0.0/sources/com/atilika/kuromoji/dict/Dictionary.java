package com.atilika.kuromoji.dict;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public interface Dictionary {
    String getAllFeatures(int i);

    String[] getAllFeaturesArray(int i);

    String getFeature(int i, int... iArr);

    int getLeftId(int i);

    int getRightId(int i);

    int getWordCost(int i);
}
