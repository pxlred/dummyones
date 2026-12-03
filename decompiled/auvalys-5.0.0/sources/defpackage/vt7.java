package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vt7 {
    public final Object a;
    public final x13 b;
    public final x13 c;
    public final Object d;
    public final vt8 e;
    public final x13 f;
    public Object g;
    public int h = -1;
    public final /* synthetic */ xt7 i;

    public vt7(xt7 xt7Var, Object obj, x13 x13Var, x13 x13Var2, Object obj2, vt8 vt8Var, x13 x13Var3) {
        this.i = xt7Var;
        this.a = obj;
        this.b = x13Var;
        this.c = x13Var2;
        this.d = obj2;
        this.e = vt8Var;
        this.f = x13Var3;
    }

    public final void a() {
        Object obj = this.g;
        if (obj instanceof qt7) {
            ((qt7) obj).h(this.h, this.i.X);
            return;
        }
        m42 m42Var = obj instanceof m42 ? (m42) obj : null;
        if (m42Var != null) {
            m42Var.a();
        }
    }
}
