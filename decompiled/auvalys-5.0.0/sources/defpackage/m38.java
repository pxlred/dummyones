package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m38 {
    public static final l38 Companion = new l38();
    public static final g84[] g;
    public final String a;
    public final List b;
    public final kj4 c;
    public final String d;
    public final String e;
    public final List f;

    static {
        su7 su7Var = new su7((byte) 16);
        fc4 fc4Var = fc4.X;
        g = new g84[]{null, q42.I(fc4Var, su7Var), null, null, null, q42.I(fc4Var, new su7((byte) 17))};
    }

    public /* synthetic */ m38(int i, String str, List list, kj4 kj4Var, String str2, String str3, List list2) {
        if (3 != (i & 3)) {
            kz7.F0(i, 3, k38.a.d());
            throw null;
        }
        this.a = str;
        this.b = list;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = kj4Var;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
        if ((i & 32) == 0) {
            this.f = ge2.X;
        } else {
            this.f = list2;
        }
    }

    public static m38 a(m38 m38Var, List list) {
        String str = m38Var.a;
        kj4 kj4Var = m38Var.c;
        String str2 = m38Var.d;
        String str3 = m38Var.e;
        List list2 = m38Var.f;
        m38Var.getClass();
        list2.getClass();
        return new m38(str, list, kj4Var, str2, str3, list2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m38)) {
            return false;
        }
        m38 m38Var = (m38) obj;
        return tt3.o0(this.a, m38Var.a) && tt3.o0(this.b, m38Var.b) && tt3.o0(this.c, m38Var.c) && tt3.o0(this.d, m38Var.d) && tt3.o0(this.e, m38Var.e) && tt3.o0(this.f, m38Var.f);
    }

    public final int hashCode() {
        String str = this.a;
        int iF = fo0.f((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        kj4 kj4Var = this.c;
        int iHashCode = (iF + (kj4Var == null ? 0 : kj4Var.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        return this.f.hashCode() + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Shelf(title=" + this.a + ", items=" + this.b + ", more=" + this.c + ", continuation=" + this.d + ", label=" + this.e + ", thumbnails=" + this.f + ")";
    }

    public m38(String str, List list, kj4 kj4Var, String str2, String str3, List list2) {
        this.a = str;
        this.b = list;
        this.c = kj4Var;
        this.d = str2;
        this.e = str3;
        this.f = list2;
    }

    public /* synthetic */ m38(int i, String str, String str2, ArrayList arrayList) {
        this(str, arrayList, null, (i & 8) != 0 ? null : str2, null, ge2.X);
    }
}
