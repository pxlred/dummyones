package defpackage;

import android.opengl.GLES20;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nh0 {
    public final int a;
    public final int b;

    public nh0(int i) {
        this.b = i;
        int[] iArr = new int[1];
        GLES20.glGenBuffers(1, iArr, 0);
        k75.r();
        GLES20.glBindBuffer(35051, iArr[0]);
        k75.r();
        GLES20.glBufferData(35051, i, null, 35049);
        k75.r();
        GLES20.glBindBuffer(35051, 0);
        k75.r();
        this.a = iArr[0];
    }
}
