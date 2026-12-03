package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ed9 {
    public final long a;
    public final long b;
    public final boolean c;

    public ed9(long j, long j2, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = z;
    }

    public final ed9 a(ed9 ed9Var) {
        return new ed9(dy5.f(this.a, ed9Var.a), Math.max(this.b, ed9Var.b), this.c || ed9Var.c);
    }
}
