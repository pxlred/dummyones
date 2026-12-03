package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f6 {
    public final lj7 a;
    public final e6 b = new e6((byte) 3);
    public final xd5 c;
    public final xd5 d;
    public final xd5 e;
    public final xd5 f;
    public final xd5 g;
    public final xd5 h;
    public final xd5 i;

    public f6(lj7 lj7Var) {
        this.a = lj7Var;
        byte b = 21;
        this.c = new xd5(new e6((byte) 4), new d6((byte) 4), b);
        this.d = new xd5(new e6((byte) 5), new d6((byte) 5), b);
        this.e = new xd5(new e6((byte) 6), new d6((byte) 6), b);
        this.f = new xd5(new e6((byte) 7), new d6((byte) 0), b);
        this.g = new xd5(new e6((byte) 0), new d6((byte) 1), b);
        this.h = new xd5(new e6((byte) 1), new d6((byte) 2), b);
        this.i = new xd5(new e6((byte) 2), new d6((byte) 3), b);
    }

    public final Object a(String str, fk1 fk1Var) {
        return sd0.V(fk1Var, new w5(str, (byte) 13), this.a, true, false);
    }

    public final Object b(String str, fk1 fk1Var) {
        return sd0.V(fk1Var, new w5(str, (byte) 11), this.a, true, false);
    }

    public final Object c(String str, vt8 vt8Var) {
        return sd0.V(vt8Var, new w5(str, (byte) 2), this.a, true, false);
    }

    public final Object d(fk6 fk6Var, vt8 vt8Var) {
        Object objV = sd0.V(vt8Var, new y(this, fk6Var, (byte) 11), this.a, false, true);
        return objV == jm1.X ? objV : dj9.a;
    }

    public final Object e(rk6 rk6Var, fk1 fk1Var) {
        Object objV = sd0.V(fk1Var, new y(this, rk6Var, (byte) 10), this.a, false, true);
        return objV == jm1.X ? objV : dj9.a;
    }

    public final Object f(zc8 zc8Var, vt8 vt8Var) {
        Object objV = sd0.V(vt8Var, new y(this, zc8Var, (byte) 9), this.a, false, true);
        return objV == jm1.X ? objV : dj9.a;
    }
}
