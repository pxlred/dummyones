package defpackage;

import android.graphics.Matrix;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s30 implements ak3 {
    public final rx8 a;
    public final long b;
    public final int c;
    public final Matrix d;
    public final int e;

    public s30(rx8 rx8Var, long j, int i, Matrix matrix, int i2) {
        if (rx8Var == null) {
            w57.e("Null tagBundle");
            throw null;
        }
        this.a = rx8Var;
        this.b = j;
        this.c = i;
        this.d = matrix;
        this.e = i2;
    }

    @Override // defpackage.ak3
    public final rx8 d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s30)) {
            return false;
        }
        s30 s30Var = (s30) obj;
        return this.a.equals(s30Var.a) && this.b == s30Var.b && this.c == s30Var.c && this.d.equals(s30Var.d) && this.e == s30Var.e;
    }

    @Override // defpackage.ak3
    public final int f() {
        return this.e;
    }

    @Override // defpackage.ak3
    public final long g() {
        return this.b;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        long j = this.b;
        return this.e ^ ((((((iHashCode ^ ((int) ((j >>> 32) ^ j))) * 1000003) ^ this.c) * 1000003) ^ this.d.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImmutableImageInfo{tagBundle=");
        sb.append(this.a);
        sb.append(", timestamp=");
        sb.append(this.b);
        sb.append(", rotationDegrees=");
        sb.append(this.c);
        sb.append(", sensorToBufferTransformMatrix=");
        sb.append(this.d);
        sb.append(", flashState=");
        return u06.p(sb, this.e, "}");
    }
}
