package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a15 {
    public final lj7 a;
    public final xd5 b;
    public final xd5 c;
    public final xd5 d;

    public a15(lj7 lj7Var) {
        this.a = lj7Var;
        byte b = 21;
        this.b = new xd5(new e6((byte) 20), new d6((byte) 13), b);
        this.c = new xd5(new e6((byte) 21), new d6((byte) 14), b);
        this.d = new xd5(new e6((byte) 22), new d6((byte) 15), b);
    }

    public final Object a(String str, w25 w25Var) {
        Object objV = sd0.V(w25Var, new y05(str, (byte) 4), this.a, false, true);
        return objV == jm1.X ? objV : dj9.a;
    }

    public final Object b(String str, fk1 fk1Var) {
        return sd0.V(fk1Var, new y05(str, (byte) 5), this.a, true, false);
    }

    public final Object c(c15 c15Var, fk1 fk1Var) {
        Object objV = sd0.V(fk1Var, new ac4(this, c15Var, (byte) 11), this.a, false, true);
        return objV == jm1.X ? objV : dj9.a;
    }
}
