package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class my2 {
    public final jx2 a;
    public final long b;

    public my2(jx2 jx2Var, long j) {
        w02.z("format colorInfo must be set", jx2Var.E != null);
        int i = jx2Var.v;
        w02.y(i, "format width must be positive, but is: %s", i > 0);
        int i2 = jx2Var.w;
        w02.y(i2, "format height must be positive, but is: %s", i2 > 0);
        this.a = jx2Var;
        this.b = j;
    }
}
