package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zz6 {
    public final xz6 a;
    public final boolean b;
    public final n98 c;
    public final h13 d;
    public final boolean e;
    public final Object f;
    public boolean g = true;

    public zz6(xz6 xz6Var, Object obj, boolean z, n98 n98Var, h13 h13Var, boolean z2) {
        this.a = xz6Var;
        this.b = z;
        this.c = n98Var;
        this.d = h13Var;
        this.e = z2;
        this.f = obj;
    }

    public final Object a() {
        if (this.b) {
            return null;
        }
        Object obj = this.f;
        if (obj != null) {
            return obj;
        }
        pf1.b("Unexpected form of a provided value");
        ju1.j();
        return null;
    }
}
