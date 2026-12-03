package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ne4 implements h13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ int Y;
    public final /* synthetic */ pj8 Z;
    public final /* synthetic */ pj8 h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;

    public /* synthetic */ ne4(fg4 fg4Var, int i, fh4 fh4Var, aj0 aj0Var, pj8 pj8Var, pj8 pj8Var2, pj8 pj8Var3, wp7 wp7Var) {
        this.i0 = fg4Var;
        this.Y = i;
        this.j0 = fh4Var;
        this.k0 = aj0Var;
        this.Z = pj8Var;
        this.h0 = pj8Var2;
        this.l0 = pj8Var3;
        this.m0 = wp7Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012e  */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        um umVar;
        float f;
        float f2;
        float fFloatValue;
        Object value;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.m0;
        Object obj3 = this.l0;
        Object obj4 = this.k0;
        Object obj5 = this.j0;
        Object obj6 = this.i0;
        switch (b) {
            case 0:
                fg4 fg4Var = (fg4) obj6;
                wp7 wp7Var = (wp7) obj2;
                p84 p84Var = (p84) obj;
                p84Var.getClass();
                int i = this.Y;
                pj8 pj8Var = this.Z;
                pj8 pj8Var2 = this.h0;
                oz.k0(p84Var, "header", new ce1(-988996469, true, new cf4((fh4) obj5, i, (aj0) obj4, pj8Var, pj8Var2, (pj8) obj3, (byte) 2)));
                if (fg4Var != null) {
                    String str = fg4Var.b;
                    if (i == 0 && str.length() == 0) {
                        oz.k0(p84Var, "empty", yd5.i);
                    }
                    if (i == 0 && str.length() > 0) {
                        oz.k0(p84Var, "empty", yd5.j);
                    }
                    p84.c0(p84Var, fg4Var.a.size(), new g94(fg4Var, (byte) 10), null, new ce1(-663018639, true, new df4(wp7Var, fg4Var, pj8Var2, (byte) 3)), 12);
                    oz.k0(p84Var, "collections", new ce1(799570946, true, new cy1(wp7Var, fg4Var, (byte) 26)));
                    break;
                }
                break;
            default:
                u45 u45Var = (u45) obj6;
                v05 v05Var = (v05) obj5;
                c12 c12Var = (c12) obj4;
                um umVar2 = (um) obj3;
                wk7 wk7Var = (wk7) obj2;
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                long jH = u45Var.b.h();
                gq7 gq7Var = v05Var.o;
                float f3 = v05Var.B;
                boolean z = v05Var.h;
                q15 q15Var = v05Var.b;
                ArrayList arrayList = v05Var.j;
                boolean zIsEmpty = arrayList.isEmpty();
                int i2 = this.Y;
                long j = 0;
                if (zIsEmpty || !q15Var.j) {
                    umVar = umVar2;
                } else {
                    umVar = umVar2;
                    int iB = v62.B(v05Var.T.h(), 0, r55.R(arrayList));
                    int[] iArr = v05Var.O;
                    float f4 = ((i2 < 0 || i2 >= iArr.length) ? 0 : iArr[i2]) - ((iB < 0 || iB >= iArr.length) ? 0 : iArr[iB]);
                    if (v05Var.U < 0 ? f4 < 0.0f : f4 > 0.0f) {
                        float fAbs = (Math.abs(f4) / v05Var.y) * 20.0f;
                        if (fAbs > 200.0f) {
                            fAbs = 200.0f;
                        }
                        j = (long) (fAbs * 1000000.0f);
                    }
                }
                float fE = gq7Var.e(jH - j);
                long jH2 = u45Var.b.h();
                if (z || !q15Var.j) {
                    f = 0.0f;
                    f2 = 1.0f;
                } else {
                    float fC = wl1.C(Math.min(i2, 14), 40.0f, (jH2 - v05Var.W) / 1000000.0f, 450.0f);
                    f = 0.0f;
                    float fA = 1.0f - v62.A(fC, 0.0f, 1.0f);
                    f2 = 1.0f - ((fA * fA) * fA);
                }
                z63Var.f(((1.0f - f2) * v05Var.C) + (-fE));
                if (z) {
                    float fFloatValue2 = ((Number) c12Var.a.e()).floatValue() * f2;
                    pj8 pj8Var3 = this.Z;
                    if (pj8Var3 != null) {
                        value = pj8Var3.getValue();
                    } else {
                        pj8 pj8Var4 = this.h0;
                        if (pj8Var4 != null) {
                            value = pj8Var4.getValue();
                        } else {
                            fFloatValue = 1.0f;
                            z63Var.m(fFloatValue2 * fFloatValue);
                            float fFloatValue3 = ((Number) c12Var.b.e()).floatValue() * (pj8Var3 == null ? (((Number) pj8Var3.getValue()).floatValue() * 0.15f) + 0.85f : 1.0f);
                            z63Var.q(((Number) umVar.e()).floatValue() * fFloatValue3);
                            z63Var.i(((Number) umVar.e()).floatValue() * fFloatValue3);
                            z63Var.g(v05Var.d((((Number) c12Var.c.e()).floatValue() * f3) / 0.8f));
                        }
                    }
                    fFloatValue = ((Number) value).floatValue();
                    z63Var.m(fFloatValue2 * fFloatValue);
                    float fFloatValue32 = ((Number) c12Var.b.e()).floatValue() * (pj8Var3 == null ? (((Number) pj8Var3.getValue()).floatValue() * 0.15f) + 0.85f : 1.0f);
                    z63Var.q(((Number) umVar.e()).floatValue() * fFloatValue32);
                    z63Var.i(((Number) umVar.e()).floatValue() * fFloatValue32);
                    z63Var.g(v05Var.d((((Number) c12Var.c.e()).floatValue() * f3) / 0.8f));
                } else {
                    int i3 = v05Var.Q;
                    float f5 = i3 / 2.0f;
                    int[] iArr2 = v05Var.O;
                    float fAbs2 = i3 > 0 ? Math.abs((((((i2 < 0 || i2 >= v05Var.P.length) ? 0 : r14[i2]) / 2.0f) + ((i2 < 0 || i2 >= iArr2.length) ? 0 : iArr2[i2])) - fE) - f5) / v05Var.Q : f;
                    char c = fAbs2 < 0.28f ? (char) 0 : fAbs2 < 0.38f ? (char) 1 : (char) 2;
                    z63Var.m((c != 0 ? c != 1 ? 0.62f : 0.78f : 0.94f) * f2);
                    z63Var.q(((Number) umVar.e()).floatValue());
                    z63Var.i(((Number) umVar.e()).floatValue());
                    z63Var.g(v05Var.d(((c != 0 ? c != 1 ? 1.4f : 0.7f : f) * f3) / 0.8f));
                }
                int i4 = wk7Var.g;
                z63Var.N0(ut8.a(i4 == 6 ? 1.0f : i4 == 3 ? 0.5f : f, 0.5f));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ ne4(u45 u45Var, v05 v05Var, int i, c12 c12Var, pj8 pj8Var, vm vmVar, um umVar, wk7 wk7Var) {
        this.i0 = u45Var;
        this.j0 = v05Var;
        this.Y = i;
        this.k0 = c12Var;
        this.Z = pj8Var;
        this.h0 = vmVar;
        this.l0 = umVar;
        this.m0 = wk7Var;
    }
}
