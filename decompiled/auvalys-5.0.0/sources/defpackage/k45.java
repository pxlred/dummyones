package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k45 implements v13 {
    public final /* synthetic */ im1 X;
    public final /* synthetic */ k35 Y;
    public final /* synthetic */ fc5 Z;
    public final /* synthetic */ k67 h0;
    public final /* synthetic */ f13 i0;

    public k45(im1 im1Var, k35 k35Var, fc5 fc5Var, k67 k67Var, f13 f13Var) {
        this.X = im1Var;
        this.Y = k35Var;
        this.Z = fc5Var;
        this.h0 = k67Var;
        this.i0 = f13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        lf1 lf1Var = (lf1) obj;
        int iIntValue = ((Number) obj2).intValue();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
            String strI = un9.i(R.string.lyrics_use_anyway, b33Var);
            long j = ((k76) b33Var.k(i89.a)).e;
            boolean zI = b33Var.i(this.X) | b33Var.i(this.Y);
            fc5 fc5Var = this.Z;
            boolean zI2 = zI | b33Var.i(fc5Var) | b33Var.i(this.h0) | b33Var.g(this.i0);
            Object objP = b33Var.P();
            if (zI2 || objP == kf1.a) {
                hi2 hi2Var = new hi2(this.X, this.Y, fc5Var, this.h0, this.i0);
                b33Var.k0(hi2Var);
                objP = hi2Var;
            }
            rr5.k(strI, j, null, (f13) objP, b33Var, 384);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }
}
