package com.atilika.kuromoji.dict;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public interface Dictionary {
    String getAllFeatures(int i);

    String[] getAllFeaturesArray(int i);

    String getFeature(int i, int... iArr);

    int getLeftId(int i);

    int getRightId(int i);

    int getWordCost(int i);
}
