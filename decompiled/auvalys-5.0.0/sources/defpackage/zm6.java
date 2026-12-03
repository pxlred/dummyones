package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zm6 {
    public final nj6 a;
    public final String b;
    public final ArrayList c;
    public final String d;
    public final Boolean e;

    public zm6(nj6 nj6Var, String str, ArrayList arrayList, String str2, Boolean bool) {
        this.a = nj6Var;
        this.b = str;
        this.c = arrayList;
        this.d = str2;
        this.e = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zm6)) {
            return false;
        }
        zm6 zm6Var = (zm6) obj;
        return this.a.equals(zm6Var.a) && tt3.o0(this.b, zm6Var.b) && this.c.equals(zm6Var.c) && tt3.o0(this.d, zm6Var.d) && tt3.o0(this.e, zm6Var.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iB = um2.b(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.d;
        int iHashCode2 = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.e;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "PodcastPage(podcast=" + this.a + ", description=" + this.b + ", episodes=" + this.c + ", continuation=" + this.d + ", saved=" + this.e + ")";
    }
}
