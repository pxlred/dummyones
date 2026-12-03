package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kz0 {
    public String a = "";
    public int b = 1;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;

    public final String toString() {
        String str = this.a;
        int i = this.b;
        long j = this.c;
        long j2 = this.d;
        long j3 = this.e;
        long j4 = this.f;
        long j5 = this.g;
        long j6 = this.h;
        long j7 = this.i;
        long j8 = this.j;
        long j9 = this.k;
        StringBuilder sb = new StringBuilder("decoder ");
        sb.append(str);
        sb.append(" on ");
        sb.append(i);
        sb.append(" thread(s) (finding the packets ");
        sb.append(j);
        u06.B(sb, "; reading ", j2, ", decoding ");
        sb.append(j3);
        u06.B(sb, " summed over the threads); quick look: audio after ", j4, ", measuring ");
        sb.append(j5);
        u06.B(sb, ", recognising ", j6, "; whole song: waiting for audio ");
        sb.append(j7);
        u06.B(sb, ", measuring ", j8, ", recognising ");
        return u06.q(sb, j9, " (ms)");
    }
}
