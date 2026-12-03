package com.atilika.kuromoji.dict;

import com.atilika.kuromoji.util.StringUtils;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class InsertedDictionary implements Dictionary {
    private static final String DEFAULT_FEATURE = "*";
    private static final String FEATURE_SEPARATOR = ",";
    private final String[] featuresArray;
    private final String featuresString;

    public InsertedDictionary(int i) {
        this.featuresArray = new String[i];
        int i2 = 0;
        while (true) {
            String[] strArr = this.featuresArray;
            if (i2 >= i) {
                this.featuresString = StringUtils.join(strArr, FEATURE_SEPARATOR);
                return;
            } else {
                strArr[i2] = DEFAULT_FEATURE;
                i2++;
            }
        }
    }

    @Override // com.atilika.kuromoji.dict.Dictionary
    public String getAllFeatures(int i) {
        return this.featuresString;
    }

    @Override // com.atilika.kuromoji.dict.Dictionary
    public String[] getAllFeaturesArray(int i) {
        return this.featuresArray;
    }

    @Override // com.atilika.kuromoji.dict.Dictionary
    public String getFeature(int i, int... iArr) {
        int length = iArr.length;
        String[] strArr = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            strArr[i2] = DEFAULT_FEATURE;
        }
        return StringUtils.join(strArr, FEATURE_SEPARATOR);
    }

    @Override // com.atilika.kuromoji.dict.Dictionary
    public int getLeftId(int i) {
        return 0;
    }

    @Override // com.atilika.kuromoji.dict.Dictionary
    public int getRightId(int i) {
        return 0;
    }

    @Override // com.atilika.kuromoji.dict.Dictionary
    public int getWordCost(int i) {
        return 0;
    }
}
