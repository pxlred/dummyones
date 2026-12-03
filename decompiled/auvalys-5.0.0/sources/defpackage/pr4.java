package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pr4 {
    public static final or4 Companion = new or4();
    public static final g84[] g;
    public final yp4 a;
    public final int b;
    public final List c;
    public final long d;
    public final String e;
    public final boolean f;

    static {
        fp4 fp4Var = gp4.Companion;
        g = new g84[]{null, null, q42.I(fc4.X, new bd4((byte) 19)), null, null, null};
    }

    public /* synthetic */ pr4(int i, yp4 yp4Var, int i2, List list, long j, String str, boolean z) {
        if (1 != (i & 1)) {
            kz7.F0(i, 1, nr4.a.d());
            throw null;
        }
        this.a = yp4Var;
        if ((i & 2) == 0) {
            this.b = 0;
        } else {
            this.b = i2;
        }
        if ((i & 4) == 0) {
            this.c = ge2.X;
        } else {
            this.c = list;
        }
        if ((i & 8) == 0) {
            this.d = 0L;
        } else {
            this.d = j;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str;
        }
        if ((i & 32) == 0) {
            this.f = false;
        } else {
            this.f = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pr4)) {
            return false;
        }
        pr4 pr4Var = (pr4) obj;
        return tt3.o0(this.a, pr4Var.a) && this.b == pr4Var.b && tt3.o0(this.c, pr4Var.c) && this.d == pr4Var.d && tt3.o0(this.e, pr4Var.e) && this.f == pr4Var.f;
    }

    public final int hashCode() {
        int iC = wl1.c(this.d, fo0.f(fo0.d(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31);
        String str = this.e;
        return Boolean.hashCode(this.f) + ((iC + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "LiveReport(msg=" + this.a + ", count=" + this.b + ", reasons=" + this.c + ", firstAt=" + this.d + ", ch=" + this.e + ", hidden=" + this.f + ")";
    }
}
