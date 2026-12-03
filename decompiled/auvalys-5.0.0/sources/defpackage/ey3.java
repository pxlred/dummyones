package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ey3 implements h13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ int Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ ey3(no5 no5Var, xi0 xi0Var, int i, int i2) {
        this.h0 = no5Var;
        this.i0 = xi0Var;
        this.Y = i;
        this.Z = i2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.Z;
        int i2 = this.Y;
        Object obj2 = this.i0;
        Object obj3 = this.h0;
        switch (b) {
            case 0:
                vn6 vn6Var = (vn6) obj3;
                dy5 dy5Var = (dy5) obj;
                float fIntBitsToFloat = (Float.intBitsToFloat((int) (dy5Var.a >> 32)) / ((int) (((cu8) vn6Var).C0 >> 32))) * i2;
                float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (dy5Var.a & 4294967295L)) / ((int) (((cu8) vn6Var).C0 & 4294967295L))) * i;
                dy5 dy5Var2 = new dy5((Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
                ArrayList arrayList = ky3.a;
                ((zq5) obj2).setValue(dy5Var2);
                break;
            default:
                ((no5) obj3).h((xi0) obj2, i2, i, ((Integer) obj).intValue());
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ ey3(vn6 vn6Var, int i, int i2, zq5 zq5Var) {
        this.h0 = vn6Var;
        this.Y = i;
        this.Z = i2;
        this.i0 = zq5Var;
    }
}
