package defpackage;

import android.graphics.Bitmap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class om8 {
    public final Bitmap a;
    public final hf2 b;
    public final int c;
    public final int d;
    public final g76 e;

    public om8(Bitmap bitmap, hf2 hf2Var, int i, int i2, g76 g76Var) {
        bitmap.getClass();
        hf2Var.getClass();
        this.a = bitmap;
        this.b = hf2Var;
        this.c = i;
        this.d = i2;
        this.e = g76Var;
    }

    public final boolean a(om8 om8Var) {
        if (om8Var == null || om8Var.a != this.a || om8Var.b != this.b || !tt3.o0(om8Var.e, this.e)) {
            return false;
        }
        int i = om8Var.c;
        int i2 = this.c;
        if (Math.abs(i - i2) > Math.max(8, i2 / 10)) {
            return false;
        }
        int i3 = om8Var.d;
        int i4 = this.d;
        return Math.abs(i3 - i4) <= Math.max(8, i4 / 10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof om8)) {
            return false;
        }
        om8 om8Var = (om8) obj;
        return tt3.o0(this.a, om8Var.a) && this.b == om8Var.b && this.c == om8Var.c && this.d == om8Var.d && tt3.o0(this.e, om8Var.e);
    }

    public final int hashCode() {
        int iD = fo0.d(this.d, fo0.d(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31), 31);
        g76 g76Var = this.e;
        return iD + (g76Var == null ? 0 : g76Var.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Want(source=");
        sb.append(this.a);
        sb.append(", level=");
        sb.append(this.b);
        sb.append(", outW=");
        u06.v(this.c, this.d, ", outH=", ", ai=", sb);
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
