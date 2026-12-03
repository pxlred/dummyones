package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v34 implements w44 {
    public static final v34 a = new v34();
    public static final vx7 b = n62.r("kotlinx.serialization.json.JsonNull", xx7.i, new tx7[0]);

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        w22.e(pt1Var);
        if (pt1Var.v()) {
            throw new f34(e32.m(-1, "Expected 'null' literal", null, null, null));
        }
        return u34.INSTANCE;
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        ((u34) obj).getClass();
        w22.f(ep8Var);
        ep8Var.q();
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return b;
    }
}
