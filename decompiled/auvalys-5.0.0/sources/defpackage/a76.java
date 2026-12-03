package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a76 {
    public final lj7 a;
    public final dj5 b = new dj5((byte) 5);
    public final dj5 c = new dj5((byte) 6);
    public final xd5 d;
    public final xd5 e;
    public final xd5 f;

    public a76(lj7 lj7Var) {
        this.a = lj7Var;
        byte b = 21;
        this.d = new xd5(new dj5((byte) 7), new d6(b), b);
        this.e = new xd5(new dj5((byte) 8), new d6((byte) 22), b);
        this.f = new xd5(new dj5((byte) 9), new d6((byte) 23), b);
    }

    public final Object a(String str, vt8 vt8Var) {
        return sd0.V(vt8Var, new y05(str, (byte) 21), this.a, true, false);
    }

    public final Object b(du duVar, vt8 vt8Var) {
        Object objV = sd0.V(vt8Var, new ac4(this, duVar, (byte) 26), this.a, false, true);
        return objV == jm1.X ? objV : dj9.a;
    }
}
