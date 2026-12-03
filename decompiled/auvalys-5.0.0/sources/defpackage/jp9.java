package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jp9 {
    public final yp a = new yp();

    public final void a(long j, long j2) {
        this.a.a(j, j2);
    }

    public final long b() {
        return c(yr8.a(Float.MAX_VALUE, Float.MAX_VALUE));
    }

    public final long c(long j) {
        if (gp9.b(j) <= 0.0f || gp9.c(j) <= 0.0f) {
            gq3.b("maximumVelocity should be a positive value. You specified=".concat(gp9.g(j)));
        }
        yp ypVar = this.a;
        return yr8.a(((ip9) ypVar.Y).b(gp9.b(j)), ((ip9) ypVar.Z).b(gp9.c(j)));
    }
}
