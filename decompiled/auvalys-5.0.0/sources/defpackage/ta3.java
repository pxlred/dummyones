package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ta3 {
    public final long a;
    public final long b;
    public final float c;
    public final long d;
    public final long e;

    public ta3(long j, long j2, long j3, float f) {
        this.a = j;
        this.b = j2;
        this.c = f;
        this.d = j3;
        this.e = 0L;
    }

    public final String toString() {
        return "HistoricalChange(uptimeMillis=" + this.a + ", position=" + dy5.h(this.b) + ", scaleFactor=" + this.c + ", panOffset=" + dy5.h(this.d) + ")";
    }

    public ta3(long j, long j2, float f, long j3, long j4) {
        this(j, j2, j3, f);
        this.e = j4;
    }
}
