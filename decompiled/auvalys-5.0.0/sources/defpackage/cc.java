package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cc {
    public final lj7 a;
    public final xd5 b = new xd5((Object) new e6((byte) 8), (Object) new d6(7), (byte) 21);

    public cc(lj7 lj7Var) {
        this.a = lj7Var;
    }

    public final Object a(String str, fk1 fk1Var) {
        return sd0.V(fk1Var, new w5(str, (byte) 20), this.a, true, false);
    }

    public final lt2 b(String str) {
        str.getClass();
        w5 w5Var = new w5(str, (byte) 21);
        return t32.r(this.a, new String[]{"album"}, w5Var);
    }

    public final Object c(dc dcVar, fk1 fk1Var) {
        Object objV = sd0.V(fk1Var, new y(this, dcVar, (byte) 12), this.a, false, true);
        return objV == jm1.X ? objV : dj9.a;
    }
}
