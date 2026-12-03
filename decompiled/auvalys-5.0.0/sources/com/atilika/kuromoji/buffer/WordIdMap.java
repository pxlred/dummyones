package com.atilika.kuromoji.buffer;

import com.atilika.kuromoji.io.IntegerArrayIO;
import java.io.InputStream;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class WordIdMap {
    private final int[] empty = new int[0];
    private final int[] indices;
    private final int[] wordIds;

    public WordIdMap(InputStream inputStream) {
        this.indices = IntegerArrayIO.readArray(inputStream);
        this.wordIds = IntegerArrayIO.readArray(inputStream);
    }

    public int[] lookUp(int i) {
        int i2 = this.indices[i];
        if (i2 == -1) {
            return this.empty;
        }
        int[] iArr = this.wordIds;
        int i3 = i2 + 1;
        return Arrays.copyOfRange(iArr, i3, iArr[i2] + i3);
    }
}
