package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l79 {
    public final zv2 a;
    public final r02 b;
    public final y64 c;
    public final z44 d;

    public l79(zv2 zv2Var, r02 r02Var, y64 y64Var, int i) {
        this.a = zv2Var;
        this.b = r02Var;
        this.c = y64Var;
        this.d = i > 0 ? new z44(i) : null;
    }

    public static c79 a(l79 l79Var, String str, b89 b89Var, long j, int i) {
        c79 c79Var;
        boolean z = (i & 8) != 0;
        int iH = Integer.MAX_VALUE;
        int i2 = (i & 16) != 0 ? Integer.MAX_VALUE : 1;
        long jB = (i & 32) != 0 ? ri1.b(0, 0, 0, 0, 15) : j;
        y64 y64Var = l79Var.c;
        r02 r02Var = l79Var.b;
        zv2 zv2Var = l79Var.a;
        l79Var.getClass();
        cp cpVar = new cp(str);
        z44 z44Var = l79Var.d;
        ge2 ge2Var = ge2.X;
        boolean z2 = z;
        b79 b79Var = new b79(cpVar, b89Var, ge2Var, i2, z2, 1, r02Var, y64Var, zv2Var, jB);
        int i3 = i2;
        c79 c79Var2 = null;
        if (z44Var != null) {
            vi0 vi0Var = new vi0(b79Var);
            l78 l78Var = (l78) z44Var.Y;
            if (l78Var != null) {
                c79Var = (c79) l78Var.d(vi0Var);
            } else if (tt3.o0((vi0) z44Var.Z, vi0Var)) {
                c79Var = (c79) z44Var.h0;
            }
            if (c79Var != null && !c79Var.b.a.a()) {
                c79Var2 = c79Var;
            }
        }
        if (c79Var2 != null) {
            return new c79(b79Var, c79Var2.b, ri1.d(jB, (((int) Math.ceil(r0.d)) << 32) | (((int) Math.ceil(r0.e)) & 4294967295L)));
        }
        r81 r81Var = new r81(cpVar, r02Var, zv2Var, ut8.p(b89Var, y64Var), ge2Var, z2);
        int iJ = qi1.j(jB);
        if (z2 && qi1.d(jB)) {
            iH = qi1.h(jB);
        }
        int iB = iH;
        if (iJ != iB) {
            iB = v62.B((int) Math.ceil(r81Var.c()), iJ, iB);
        }
        c79 c79Var3 = new c79(b79Var, new oo5(r81Var, s55.z(0, iB, 0, qi1.g(jB)), i3, 1), ri1.d(jB, (((int) Math.ceil(r5.e)) & 4294967295L) | (((int) Math.ceil(r5.d)) << 32)));
        if (z44Var != null) {
            l78 l78Var2 = (l78) z44Var.Y;
            if (l78Var2 != null) {
                l78Var2.f(new vi0(b79Var), c79Var3);
                return c79Var3;
            }
            z44Var.Z = new vi0(b79Var);
            z44Var.h0 = c79Var3;
        }
        return c79Var3;
    }
}
