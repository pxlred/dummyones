package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o76 {
    public final nj a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final float f;
    public final float g;

    public o76(nj njVar, int i, int i2, int i3, int i4, float f, float f2) {
        this.a = njVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = f;
        this.g = f2;
    }

    public final qc7 a(qc7 qc7Var) {
        return qc7Var.j((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(this.f) & 4294967295L));
    }

    public final long b(long j, boolean z) {
        if (z) {
            long j2 = q79.b;
            if (q79.b(j, j2)) {
                return j2;
            }
        }
        int i = q79.c;
        int i2 = this.b;
        return or8.a(((int) (j >> 32)) + i2, ((int) (j & 4294967295L)) + i2);
    }

    public final qc7 c(qc7 qc7Var) {
        float f = -this.f;
        return qc7Var.j((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L));
    }

    public final int d(int i) {
        int i2 = this.c;
        int i3 = this.b;
        return v62.B(i, i3, i2) - i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o76) {
            o76 o76Var = (o76) obj;
            if (this.a == o76Var.a && this.b == o76Var.b && this.c == o76Var.c && this.d == o76Var.d && this.e == o76Var.e && Float.compare(this.f, o76Var.f) == 0 && Float.compare(this.g, o76Var.g) == 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.g) + yf9.b(this.f, fo0.d(this.e, fo0.d(this.d, fo0.d(this.c, fo0.d(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphInfo(paragraph=");
        sb.append(this.a);
        sb.append(", startIndex=");
        sb.append(this.b);
        sb.append(", endIndex=");
        u06.v(this.c, this.d, ", startLineIndex=", ", endLineIndex=", sb);
        sb.append(this.e);
        sb.append(", top=");
        sb.append(this.f);
        sb.append(", bottom=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }
}
