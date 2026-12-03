package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e14 {
    public final im1 a;
    public final wp7 b;
    public final e86 c;
    public final e86 d = n62.N(ge2.X);
    public final e86 e;
    public final e86 f;
    public String g;
    public final e86 h;

    public e14(im1 im1Var, wp7 wp7Var) {
        this.a = im1Var;
        this.b = wp7Var;
        this.c = n62.N(wp7Var.d.get("title"));
        e86 e86VarN = n62.N(null);
        this.e = e86VarN;
        Boolean bool = Boolean.FALSE;
        this.f = n62.N(bool);
        this.h = n62.N(bool);
        e86VarN.setValue(null);
        rr5.Y(im1Var, null, null, new j9(this, null, (byte) 16), 3);
    }

    public final void a() {
        String str = this.g;
        if (str == null) {
            return;
        }
        e86 e86Var = this.h;
        if (((Boolean) e86Var.getValue()).booleanValue()) {
            return;
        }
        e86Var.setValue(Boolean.TRUE);
        rr5.Y(this.a, null, null, new i53(this, str, null, (byte) 9), 3);
    }
}
