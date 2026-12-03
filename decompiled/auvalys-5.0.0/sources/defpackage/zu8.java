package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zu8 {
    public final String a;
    public final String b;
    public final Long c;
    public final ArrayList d;
    public final String e;

    public zu8(String str, String str2, Long l, ArrayList arrayList, String str3) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = l;
        this.d = arrayList;
        this.e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zu8)) {
            return false;
        }
        zu8 zu8Var = (zu8) obj;
        return tt3.o0(this.a, zu8Var.a) && tt3.o0(this.b, zu8Var.b) && tt3.o0(this.c, zu8Var.c) && this.d.equals(zu8Var.d) && tt3.o0(this.e, zu8Var.e);
    }

    public final int hashCode() {
        int iC = u06.c(this.a.hashCode() * 31, 31, this.b);
        Long l = this.c;
        int iB = um2.b(this.d, (iC + (l == null ? 0 : l.hashCode())) * 31, 31);
        String str = this.e;
        return iB + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("SyncPlaylist(syncId=", this.a, ", name=", this.b, ", createdAt=");
        sbO.append(this.c);
        sbO.append(", songIds=");
        sbO.append(this.d);
        sbO.append(", browseId=");
        return u06.s(sbO, this.e, ")");
    }
}
