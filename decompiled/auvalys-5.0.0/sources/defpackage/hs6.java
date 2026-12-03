package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class hs6 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ h13 Z;

    public /* synthetic */ hs6(byte b, h13 h13Var, String str) {
        this.X = b;
        this.Y = str;
        this.Z = h13Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        h13 h13Var = this.Z;
        String str = this.Y;
        switch (b) {
            case 0:
                fp6 fp6Var = (fp6) obj;
                fp6Var.getClass();
                or6 or6Var = fp6Var.a;
                List<w69> list = fp6Var.k;
                ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                for (w69 w69VarA : list) {
                    if (tt3.o0(w69VarA.a, str)) {
                        w69 w69Var = (w69) h13Var.b(w69VarA);
                        float fA = v62.A(w69Var.e, 0.0f, or6Var.X);
                        float fA2 = v62.A(w69Var.f, 0.0f, or6Var.Y);
                        float fA3 = v62.A(w69Var.g, 0.3f, 4.0f);
                        float f = w69Var.h % 360.0f;
                        if (f > 180.0f) {
                            f -= 360.0f;
                        }
                        if (f < -180.0f) {
                            f += 360.0f;
                        }
                        w69VarA = w69.a(w69Var, null, null, null, 0, fA, fA2, fA3, f, 15);
                    }
                    arrayList.add(w69VarA);
                }
                return fp6.a(fp6Var, null, null, null, null, null, null, 0.0f, null, null, null, arrayList, null, 0, null, null, 31743);
            default:
                fp6 fp6Var2 = (fp6) obj;
                fp6Var2.getClass();
                or6 or6Var2 = fp6Var2.a;
                List<dm8> list2 = fp6Var2.j;
                ArrayList arrayList2 = new ArrayList(j81.r0(list2, 10));
                for (dm8 dm8VarA : list2) {
                    if (tt3.o0(dm8VarA.a, str)) {
                        dm8 dm8Var = (dm8) h13Var.b(dm8VarA);
                        float fA4 = v62.A(dm8Var.d, 0.0f, or6Var2.X);
                        float fA5 = v62.A(dm8Var.e, 0.0f, or6Var2.Y);
                        float fA6 = v62.A(dm8Var.f, 0.25f, 4.0f);
                        float f2 = dm8Var.g % 360.0f;
                        if (f2 > 180.0f) {
                            f2 -= 360.0f;
                        }
                        if (f2 < -180.0f) {
                            f2 += 360.0f;
                        }
                        dm8VarA = dm8.a(dm8Var, null, fA4, fA5, fA6, f2, false, 135);
                    }
                    arrayList2.add(dm8VarA);
                }
                return fp6.a(fp6Var2, null, null, null, null, null, null, 0.0f, null, null, arrayList2, null, null, 0, null, null, 32255);
        }
    }
}
