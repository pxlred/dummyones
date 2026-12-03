package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class w66 {
    public static final j3 a;
    public static final n66 b;

    static {
        j3 j3Var = new j3((byte) 1);
        a = j3Var;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        b = new n66(i, i2, i3, i4, 0, 0, s57.B0, new l94((byte) 2), r55.h(de2.X), j3Var, ri1.b(0, 0, 0, 0, 15));
    }

    public static final long a(n66 n66Var, int i) {
        int i2 = n66Var.c;
        int i3 = n66Var.b;
        long j = i * (i2 + i3);
        int i4 = -n66Var.f;
        long j2 = ((j + i4) + n66Var.d) - i2;
        int i5 = (int) (n66Var.e == q26.Y ? n66Var.i() >> 32 : n66Var.i() & 4294967295L);
        long jB = j2 - (i5 - v62.B(n66Var.n.D(i5, i3, i4, r2), 0, i5));
        if (jB < 0) {
            return 0L;
        }
        return jB;
    }

    public static final kx1 b(int i, f13 f13Var, lf1 lf1Var, int i2) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        Object[] objArr = new Object[0];
        ya4 ya4Var = kx1.H;
        boolean zE = ((b33) lf1Var).e(i) | ((b33) lf1Var).d(0.0f) | ((b33) lf1Var).g(f13Var);
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        if (zE || objP == kf1.a) {
            objP = new t62(i, (Object) f13Var, (byte) 3);
            b33Var.k0(objP);
        }
        kx1 kx1Var = (kx1) f72.V(objArr, ya4Var, (f13) objP, b33Var, 0);
        kx1Var.G.setValue(f13Var);
        return kx1Var;
    }
}
