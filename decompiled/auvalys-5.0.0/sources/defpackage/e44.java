package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e44 implements w44 {
    public static final e44 a = new e44();
    public static final vx7 b = n62.r("kotlinx.serialization.json.JsonPrimitive", rv6.q, new tx7[0]);

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        d34 d34VarE = w22.e(pt1Var);
        h34 h34VarH = d34VarE.h();
        if (h34VarH instanceof c44) {
            return (c44) h34VarH;
        }
        throw new f34(e32.m(-1, "Unexpected JSON element, expected JsonPrimitive, had " + dd7.a(h34VarH.getClass()), null, null, d34VarE.x().a.j ? e32.C(h34VarH.toString(), -1).toString() : null));
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        c44 c44Var = (c44) obj;
        c44Var.getClass();
        w22.f(ep8Var);
        if (c44Var instanceof u34) {
            ep8Var.t(v34.a, u34.INSTANCE);
        } else {
            ep8Var.t(s34.a, (r34) c44Var);
        }
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return b;
    }
}
