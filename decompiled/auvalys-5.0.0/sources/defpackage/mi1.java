package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mi1 {
    public final float a;
    public final double b;
    public final int c;
    public final long d;
    public int e;

    public mi1(long j, float f, int i) {
        w02.A(j > 0);
        w02.A(f > 0.0f);
        w02.A(0 < j);
        this.d = j;
        this.a = f;
        this.c = Math.max(Math.round((j / 1000000.0f) * f), 1);
        this.b = 1000000.0f / f;
    }

    public final mi1 a() {
        return new mi1(this.d, this.a, 0);
    }

    public final boolean b() {
        return this.e < this.c;
    }
}
