package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kq9 {
    public static final kq9 l = new kq9(-1, 1, -1, -1, 1.0f, -1, -1, -1, -1, -1, -1);
    public final int a;
    public final boolean b;
    public final int c;
    public final int d;
    public final float e;
    public final int f;
    public final int g;
    public final long h;
    public final int i;
    public final int j;
    public final int k;

    /* JADX WARN: Multi-variable type inference failed */
    public kq9(int i, int i2, int i3, int i4, float f, int i5, int i6, long j, int i7, int i8, int i9) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = f;
        this.f = i5;
        this.g = i6;
        this.h = j;
        this.i = i7;
        this.j = i8;
        this.k = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kq9)) {
            return false;
        }
        kq9 kq9Var = (kq9) obj;
        return this.a == kq9Var.a && this.b == kq9Var.b && this.c == kq9Var.c && this.d == kq9Var.d && this.e == kq9Var.e && this.f == kq9Var.f && this.g == kq9Var.g && this.h == kq9Var.h && this.i == kq9Var.i && this.j == kq9Var.j && this.k == kq9Var.k;
    }

    public final int hashCode() {
        int iFloatToIntBits = (((((Float.floatToIntBits(this.e) + ((((((((217 + this.a) * 31) + (this.b ? 1 : 0)) * 31) + this.c) * 31) + this.d) * 31)) * 31) + this.f) * 31) + this.g) * 31;
        long j = this.h;
        return ((((((iFloatToIntBits + ((int) (j ^ (j >>> 32)))) * 31) + this.i) * 31) + this.j) * 31) + this.k;
    }

    public final String toString() {
        return "VideoEncoderSettings{bitrate=" + this.a + ", bitrateMode=" + (this.b ? 1 : 0) + ", profile=" + this.c + ", level=" + this.d + ", iFrameIntervalSeconds=" + this.e + ", operatingRate=" + this.f + ", priority=" + this.g + ", repeatPreviousFrameIntervalUs=" + this.h + ", maxBFrames=" + this.i + ", numNonBidirectionalTemporalLayers=" + this.j + ", numBidirectionalTemporalLayers=" + this.k + '}';
    }
}
