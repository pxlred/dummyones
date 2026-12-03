package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lf0 {
    public final String a;
    public final ArrayList b;
    public final String c;

    public lf0(String str, String str2, ArrayList arrayList) {
        this.a = str;
        this.b = arrayList;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lf0)) {
            return false;
        }
        lf0 lf0Var = (lf0) obj;
        return tt3.o0(this.a, lf0Var.a) && this.b.equals(lf0Var.b) && tt3.o0(this.c, lf0Var.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iB = um2.b(this.b, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.c;
        return iB + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BrowsePage(title=");
        sb.append(this.a);
        sb.append(", shelves=");
        sb.append(this.b);
        sb.append(", continuation=");
        return u06.s(sb, this.c, ")");
    }
}
