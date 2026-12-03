package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class er8 implements Comparable {
    public final long X;
    public final byte[] Y;

    public er8(long j, byte[] bArr) {
        this.X = j;
        this.Y = bArr;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.X, ((er8) obj).X);
    }
}
