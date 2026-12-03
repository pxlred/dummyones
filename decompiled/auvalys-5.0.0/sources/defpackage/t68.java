package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t68 {
    public final u68 a(String str) {
        Object tg7Var;
        if (str == null || rp8.e0(str)) {
            return new u68();
        }
        try {
            tg7Var = (u68) u68.j.b(serializer(), str);
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        Object u68Var = new u68();
        if (tg7Var instanceof tg7) {
            tg7Var = u68Var;
        }
        return (u68) tg7Var;
    }

    public final w44 serializer() {
        return s68.a;
    }
}
