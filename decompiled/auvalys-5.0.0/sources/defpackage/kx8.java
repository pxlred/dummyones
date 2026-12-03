package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kx8 {
    public final float a;
    public final int b;
    public final boolean c;

    public kx8(float f, int i, boolean z) {
        this.a = f;
        this.b = i;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kx8)) {
            return false;
        }
        kx8 kx8Var = (kx8) obj;
        return Float.compare(this.a, kx8Var.a) == 0 && this.b == kx8Var.b && this.c == kx8Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + fo0.d(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SystemVolumeState(fraction=");
        sb.append(this.a);
        sb.append(", steps=");
        sb.append(this.b);
        sb.append(", muted=");
        return u06.t(sb, this.c, ")");
    }
}
