package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pk6 {
    public final nj6 a;
    public final String b;
    public final String c;
    public final ArrayList d;
    public final String e;
    public final boolean f;
    public final Integer g;

    public pk6(nj6 nj6Var, String str, String str2, ArrayList arrayList, String str3, boolean z, Integer num) {
        this.a = nj6Var;
        this.b = str;
        this.c = str2;
        this.d = arrayList;
        this.e = str3;
        this.f = z;
        this.g = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pk6)) {
            return false;
        }
        pk6 pk6Var = (pk6) obj;
        return this.a.equals(pk6Var.a) && tt3.o0(this.b, pk6Var.b) && tt3.o0(this.c, pk6Var.c) && this.d.equals(pk6Var.d) && tt3.o0(this.e, pk6Var.e) && this.f == pk6Var.f && tt3.o0(this.g, pk6Var.g);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iB = um2.b(this.d, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.e;
        int iD = u06.d((iB + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.f);
        Integer num = this.g;
        return iD + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "PlaylistPage(playlist=" + this.a + ", description=" + this.b + ", summary=" + this.c + ", tracks=" + this.d + ", continuation=" + this.e + ", editable=" + this.f + ", count=" + this.g + ")";
    }
}
