package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r12 {
    public static final r12 h = new r12(33, false, 256, 4096, 8, 60.0f, 0);
    public final int a;
    public final boolean b;
    public final int c;
    public final long d;
    public final int e;
    public final float f;
    public final int g;

    public r12(int i, boolean z, int i2, long j, int i3, float f, int i4) {
        this.a = i;
        this.b = z;
        this.c = i2;
        this.d = j;
        this.e = i3;
        this.f = f;
        this.g = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r12)) {
            return false;
        }
        r12 r12Var = (r12) obj;
        return this.a == r12Var.a && this.b == r12Var.b && this.c == r12Var.c && this.d == r12Var.d && this.e == r12Var.e && Float.compare(this.f, r12Var.f) == 0 && this.g == r12Var.g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g) + yf9.b(this.f, fo0.d(this.e, wl1.c(this.d, fo0.d(this.c, u06.d(Integer.hashCode(this.a) * 31, 31, this.b), 31), 31), 31), 31);
    }

    public final String toString() {
        return "DeviceProfile(sdk=" + this.a + ", lowRam=" + this.b + ", memoryClassMb=" + this.c + ", totalRamMb=" + this.d + ", cores=" + this.e + ", maxRefreshHz=" + this.f + ", mediaPerfClass=" + this.g + ")";
    }
}
