package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rg2 {
    public static final qg2 Companion = new qg2();
    public static final g84[] f = {q42.I(fc4.X, new un1(24)), null, null, null, null};
    public final rp2 a;
    public final double b;
    public final double c;
    public final double d;
    public final boolean e;

    public /* synthetic */ rg2(int i, rp2 rp2Var, double d, double d2, double d3, boolean z) {
        if (2 != (i & 2)) {
            kz7.F0(i, 2, pg2.a.d());
            throw null;
        }
        this.a = (i & 1) == 0 ? rp2.Y : rp2Var;
        this.b = d;
        if ((i & 4) == 0) {
            this.c = 0.0d;
        } else {
            this.c = d2;
        }
        if ((i & 8) == 0) {
            this.d = 1.3d;
        } else {
            this.d = d3;
        }
        if ((i & 16) == 0) {
            this.e = true;
        } else {
            this.e = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rg2)) {
            return false;
        }
        rg2 rg2Var = (rg2) obj;
        return this.a == rg2Var.a && Double.compare(this.b, rg2Var.b) == 0 && Double.compare(this.c, rg2Var.c) == 0 && Double.compare(this.d, rg2Var.d) == 0 && this.e == rg2Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + u06.a(this.d, u06.a(this.c, u06.a(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        return "EqBand(type=" + this.a + ", freqHz=" + this.b + ", gainDb=" + this.c + ", q=" + this.d + ", enabled=" + this.e + ")";
    }

    public rg2(rp2 rp2Var, double d, double d2, double d3) {
        rp2Var.getClass();
        this.a = rp2Var;
        this.b = d;
        this.c = d2;
        this.d = d3;
        this.e = true;
    }
}
