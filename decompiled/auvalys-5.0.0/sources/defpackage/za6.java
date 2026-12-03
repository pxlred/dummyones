package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class za6 {
    public static final za6 j = new za6(true, true, true, true, true, true, true, true, true);
    public static final za6 k = new za6(false, false, false, false, false, false, false, false, false);
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public za6(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
        this.g = z7;
        this.h = z8;
        this.i = z9;
    }

    public static za6 a(za6 za6Var, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i) {
        if ((i & 4) != 0) {
            z3 = za6Var.c;
        }
        boolean z6 = z3;
        if ((i & 8) != 0) {
            z4 = za6Var.d;
        }
        return new za6(z, z2, z6, z4, za6Var.e, z5, za6Var.g, za6Var.h, za6Var.i);
    }

    public final int b() {
        List listC = c();
        int i = 0;
        if (listC.isEmpty()) {
            return 0;
        }
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            if (((Boolean) it.next()).booleanValue() && (i = i + 1) < 0) {
                r55.k0();
                throw null;
            }
        }
        return i;
    }

    public final List c() {
        return r55.Z(Boolean.valueOf(this.a), Boolean.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d), Boolean.valueOf(this.e), Boolean.valueOf(this.f), Boolean.valueOf(this.g), Boolean.valueOf(this.h), Boolean.valueOf(this.i));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof za6)) {
            return false;
        }
        za6 za6Var = (za6) obj;
        return this.a == za6Var.a && this.b == za6Var.b && this.c == za6Var.c && this.d == za6Var.d && this.e == za6Var.e && this.f == za6Var.f && this.g == za6Var.g && this.h == za6Var.h && this.i == za6Var.i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.i) + u06.d(u06.d(u06.d(u06.d(u06.d(u06.d(u06.d(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PerfChoices(glassBlur=");
        sb.append(this.a);
        sb.append(", glassLens=");
        sb.append(this.b);
        sb.append(", lyricBlur=");
        u06.C(sb, this.c, ", animatedCovers=", this.d, ", smoothMotion=");
        u06.C(sb, this.e, ", highRefresh=", this.f, ", fullImages=");
        u06.C(sb, this.g, ", prepareScreens=", this.h, ", video1080=");
        return u06.t(sb, this.i, ")");
    }
}
