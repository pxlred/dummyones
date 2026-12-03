package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s08 {
    public y64 a;
    public long b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public final Object g;

    public s08(y64 y64Var, r02 r02Var, zv2 zv2Var, b89 b89Var, Object obj) {
        this.a = y64Var;
        this.c = r02Var;
        this.d = zv2Var;
        this.e = b89Var;
        this.f = obj;
        this.g = n62.N(Boolean.TRUE);
        this.b = 0L;
    }

    public static void a(s08 s08Var, y64 y64Var, r02 r02Var, b89 b89Var, int i) {
        if ((i & 1) != 0) {
            y64Var = s08Var.a;
        }
        if ((i & 2) != 0) {
            r02Var = (r02) s08Var.c;
        }
        zv2 zv2Var = (zv2) s08Var.d;
        if ((i & 8) != 0) {
            b89Var = (b89) s08Var.e;
        }
        Object obj = s08Var.f;
        y64 y64Var2 = s08Var.a;
        e86 e86Var = (e86) s08Var.g;
        if (y64Var == y64Var2 && tt3.o0(r02Var, (r02) s08Var.c) && tt3.o0(zv2Var, (zv2) s08Var.d) && tt3.o0(b89Var, (b89) s08Var.e)) {
            if (tt3.o0(obj, s08Var.f)) {
                return;
            }
            s08Var.f = obj;
            e86Var.setValue(Boolean.TRUE);
            return;
        }
        s08Var.a = y64Var;
        s08Var.c = r02Var;
        s08Var.d = zv2Var;
        s08Var.e = b89Var;
        e86Var.setValue(Boolean.TRUE);
    }

    public s08(f13 f13Var) {
        f13Var.getClass();
        this.c = f13Var;
        this.b = 9205357640488583168L;
        this.g = new r08(this, (byte) 0);
    }
}
