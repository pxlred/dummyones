package defpackage;

import android.net.Uri;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bc5 {
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public final Uri a;
    public final String b;
    public final yb5 c;
    public final sb5 d;
    public final List e;
    public final String f;
    public final fm3 g;
    public final long h;

    static {
        String str = ao9.a;
        i = Integer.toString(0, 36);
        j = Integer.toString(1, 36);
        k = Integer.toString(2, 36);
        l = Integer.toString(3, 36);
        m = Integer.toString(4, 36);
        n = Integer.toString(5, 36);
        o = Integer.toString(6, 36);
        p = Integer.toString(7, 36);
    }

    public bc5(Uri uri, String str, yb5 yb5Var, sb5 sb5Var, List list, String str2, fm3 fm3Var, long j2) {
        this.a = uri;
        this.b = tj5.k(str);
        this.c = yb5Var;
        this.d = sb5Var;
        this.e = list;
        this.f = str2;
        this.g = fm3Var;
        cm3 cm3VarJ = fm3.j();
        for (int i2 = 0; i2 < fm3Var.size(); i2++) {
            ec5 ec5Var = (ec5) fm3Var.get(i2);
            ph0 ph0Var = new ph0();
            ph0Var.c = ec5Var.a;
            ph0Var.d = ec5Var.b;
            ph0Var.e = ec5Var.c;
            ph0Var.a = ec5Var.d;
            ph0Var.b = ec5Var.e;
            ph0Var.f = ec5Var.f;
            ph0Var.g = ec5Var.g;
            cm3VarJ.c(new dc5(ph0Var));
        }
        cm3VarJ.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bc5)) {
            return false;
        }
        bc5 bc5Var = (bc5) obj;
        return this.a.equals(bc5Var.a) && Objects.equals(this.b, bc5Var.b) && Objects.equals(this.c, bc5Var.c) && Objects.equals(this.d, bc5Var.d) && this.e.equals(bc5Var.e) && Objects.equals(this.f, bc5Var.f) && this.g.equals(bc5Var.g) && this.h == bc5Var.h;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        yb5 yb5Var = this.c;
        int iHashCode3 = (iHashCode2 + (yb5Var == null ? 0 : yb5Var.hashCode())) * 31;
        sb5 sb5Var = this.d;
        int iHashCode4 = (this.e.hashCode() + ((iHashCode3 + (sb5Var == null ? 0 : sb5Var.hashCode())) * 31)) * 31;
        return (int) (((this.g.hashCode() + ((iHashCode4 + (this.f != null ? r0.hashCode() : 0)) * 31)) * 31 * 31) + this.h);
    }
}
