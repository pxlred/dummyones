package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class gy3 implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ int Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ gy3(int i, int i2, ps3 ps3Var, h13 h13Var, int i3) {
        this.Y = i;
        this.Z = i2;
        this.h0 = ps3Var;
        this.i0 = h13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.i0;
        Object obj4 = this.h0;
        switch (b) {
            case 0:
                vn6 vn6Var = (vn6) obj4;
                rn6 rn6Var = (rn6) obj;
                rn6Var.getClass();
                long j = rn6Var.c;
                float fIntBitsToFloat = (Float.intBitsToFloat((int) (j >> 32)) / ((int) (((cu8) vn6Var).C0 >> 32))) * this.Y;
                float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (j & 4294967295L)) / ((int) (((cu8) vn6Var).C0 & 4294967295L))) * this.Z;
                dy5 dy5Var = new dy5((Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
                ArrayList arrayList = ky3.a;
                ((zq5) obj3).setValue(dy5Var);
                break;
            default:
                ((Integer) obj2).getClass();
                l80.r(this.Y, this.Z, (ps3) obj4, (h13) obj3, (lf1) obj, o42.t0(1));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ gy3(vn6 vn6Var, int i, int i2, zq5 zq5Var) {
        this.h0 = vn6Var;
        this.Y = i;
        this.Z = i2;
        this.i0 = zq5Var;
    }
}
