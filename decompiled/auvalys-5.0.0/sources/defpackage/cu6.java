package defpackage;

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class cu6 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ gu6 Y;

    public /* synthetic */ cu6(gu6 gu6Var, byte b) {
        this.X = b;
        this.Y = gu6Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        hg9 hg9Var;
        byte b = this.X;
        gu6 gu6Var = this.Y;
        qq5 qq5Var = (qq5) obj;
        switch (b) {
            case 0:
                qq5Var.getClass();
                return (String) qq5Var.c(gu6Var);
            default:
                qq5Var.getClass();
                LinkedHashMap linkedHashMap = qq5Var.a;
                if (linkedHashMap.containsKey(gu6Var)) {
                    String str = (String) qq5Var.c(gu6Var);
                    if (tt3.o0(str, "HIGH")) {
                        xn8 xn8Var = xn8.X;
                        hg9Var = new hg9(xn8Var, xn8Var, xn8Var);
                    } else if (tt3.o0(str, "LOW")) {
                        xn8 xn8Var2 = xn8.Y;
                        hg9Var = new hg9(xn8Var2, xn8Var2, xn8Var2);
                    } else {
                        hg9Var = null;
                    }
                    if (hg9Var != null) {
                        xn8 xn8Var3 = (xn8) hg9Var.X;
                        xn8 xn8Var4 = (xn8) hg9Var.Y;
                        xn8 xn8Var5 = (xn8) hg9Var.Z;
                        s22.h0(qq5Var, dg6.b, xn8Var3);
                        s22.h0(qq5Var, dg6.c, xn8Var4);
                        s22.h0(qq5Var, dg6.d, xn8Var5);
                    }
                    qq5Var.b();
                    linkedHashMap.remove(gu6Var);
                }
                return dj9.a;
        }
    }
}
