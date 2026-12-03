package defpackage;

import android.opengl.Matrix;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jn7 extends go0 {
    public final float[] l = k75.w();

    @Override // defpackage.go0
    public final float[] f(d68 d68Var, y36 y36Var) {
        float[] fArrF = super.f(d68Var, y36Var);
        float[] fArr = this.l;
        Matrix.invertM(fArr, 0, fArrF, 0);
        return fArr;
    }
}
