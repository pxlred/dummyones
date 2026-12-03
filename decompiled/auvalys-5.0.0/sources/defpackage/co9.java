package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class co9 {
    public static final long a = ri1.b(0, 0, 0, 0, 5);
    public static final /* synthetic */ int b = 0;

    public static final n68 a(lj1 lj1Var, lf1 lf1Var) {
        Object obj;
        boolean zO0 = tt3.o0(lj1Var, kj1.d);
        b33 b33Var = (b33) lf1Var;
        boolean zH = b33Var.h(zO0);
        Object objP = b33Var.P();
        if (zH || objP == kf1.a) {
            if (zO0) {
                obj = n68.a;
            } else {
                ti1 ti1Var = new ti1();
                ti1Var.b = a;
                ti1Var.c = new ArrayList();
                obj = ti1Var;
            }
            objP = obj;
            b33Var.k0(objP);
        }
        return (n68) objP;
    }

    public static final long b(long j) {
        return (k75.m0(Float.intBitsToFloat((int) (j & 4294967295L))) & 4294967295L) | (k75.m0(Float.intBitsToFloat((int) (j >> 32))) << 32);
    }

    public static void c(String str) {
        throw new IllegalArgumentException(um2.k("Unsupported type: ", str, ". ", u06.n("If you wish to display this ", str, ", use androidx.compose.foundation.Image.")));
    }
}
