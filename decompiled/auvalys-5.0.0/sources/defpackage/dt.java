package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dt implements CharSequence {
    public final char[] X;
    public int Y;

    public dt(char[] cArr) {
        this.X = cArr;
        this.Y = cArr.length;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.X[i];
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.Y;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return zp8.E(this.X, i, Math.min(i2, this.Y));
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        int i = this.Y;
        return zp8.E(this.X, 0, Math.min(i, i));
    }
}
