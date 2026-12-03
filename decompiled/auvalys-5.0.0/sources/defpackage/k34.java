package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k34 implements w44 {
    public static final k34 a = new k34();
    public static final vx7 b = n62.q("kotlinx.serialization.json.JsonElement", bo6.i, new tx7[0], new ov3(16));

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        return w22.e(pt1Var).h();
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        h34 h34Var = (h34) obj;
        h34Var.getClass();
        w22.f(ep8Var);
        if (h34Var instanceof c44) {
            ep8Var.t(e44.a, h34Var);
            return;
        }
        if (h34Var instanceof x34) {
            ep8Var.t(a44.a, h34Var);
        } else if (h34Var instanceof w24) {
            ep8Var.t(z24.a, h34Var);
        } else {
            k91.d();
        }
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return b;
    }
}
