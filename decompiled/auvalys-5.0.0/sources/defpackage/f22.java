package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f22 {
    public final String a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final f13 g;

    public f22(String str, boolean z, boolean z2, boolean z3, boolean z4, f13 f13Var, int i) {
        z = (i & 2) != 0 ? false : z;
        z2 = (i & 4) != 0 ? false : z2;
        z3 = (i & 8) != 0 ? true : z3;
        boolean z5 = (i & 16) == 0;
        z4 = (i & 32) != 0 ? false : z4;
        str.getClass();
        f13Var.getClass();
        this.a = str;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z5;
        this.f = z4;
        this.g = f13Var;
    }
}
