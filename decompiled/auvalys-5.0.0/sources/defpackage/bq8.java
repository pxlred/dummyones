package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bq8 extends o92 {
    public final float a;
    public final float b;
    public final int c;
    public final int d;
    public final tj e;

    public bq8(float f, float f2, int i, int i2, tj tjVar, int i3) {
        f = (i3 & 1) != 0 ? 0.0f : f;
        f2 = (i3 & 2) != 0 ? 4.0f : f2;
        i = (i3 & 4) != 0 ? 0 : i;
        i2 = (i3 & 8) != 0 ? 0 : i2;
        tjVar = (i3 & 16) != 0 ? null : tjVar;
        this.a = f;
        this.b = f2;
        this.c = i;
        this.d = i2;
        this.e = tjVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bq8)) {
            return false;
        }
        bq8 bq8Var = (bq8) obj;
        return this.a == bq8Var.a && this.b == bq8Var.b && this.c == bq8Var.c && this.d == bq8Var.d && tt3.o0(this.e, bq8Var.e);
    }

    public final int hashCode() {
        int iD = fo0.d(this.d, fo0.d(this.c, yf9.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
        tj tjVar = this.e;
        return iD + (tjVar != null ? tjVar.hashCode() : 0);
    }

    public final String toString() {
        String str = "Unknown";
        int i = this.c;
        String str2 = i == 0 ? "Butt" : i == 1 ? "Round" : i == 2 ? "Square" : "Unknown";
        int i2 = this.d;
        if (i2 == 0) {
            str = "Miter";
        } else if (i2 == 1) {
            str = "Round";
        } else if (i2 == 2) {
            str = "Bevel";
        }
        StringBuilder sbP = wl1.p("Stroke(width=", this.a, ", miter=", this.b, ", cap=");
        um2.v(sbP, str2, ", join=", str, ", pathEffect=");
        sbP.append(this.e);
        sbP.append(")");
        return sbP.toString();
    }
}
