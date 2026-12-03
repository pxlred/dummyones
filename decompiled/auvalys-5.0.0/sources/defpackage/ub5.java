package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ub5 {
    public long a;
    public long b = Long.MIN_VALUE;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;

    public final void a(long j) {
        b(ao9.L(j));
    }

    public final void b(long j) {
        w02.A(j == Long.MIN_VALUE || j >= 0);
        this.b = j;
    }

    public final void c(long j) {
        long jL = ao9.L(j);
        w02.A(jL >= 0);
        this.a = jL;
    }
}
