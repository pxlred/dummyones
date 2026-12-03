package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class u49 {
    public static final String a = zp8.J(10, "H");

    public static long a(b89 b89Var, r02 r02Var, zv2 zv2Var) {
        nj njVarB = b(b89Var, r02Var, zv2Var, 1, false);
        return (hk8.b(njVarB.a.b()) << 32) | (hk8.b(njVarB.f) & 4294967295L);
    }

    public static final nj b(b89 b89Var, r02 r02Var, zv2 zv2Var, int i, boolean z) {
        String strQ0 = i81.Q0(v62.n0(0, i), "\n", null, null, new mu8((byte) 23), 30);
        ge2 ge2Var = ge2.X;
        return new nj(new rj(strQ0, b89Var, ge2Var, ge2Var, zv2Var, r02Var, z), i, 1, ri1.b(0, 0, 0, 0, 15));
    }
}
