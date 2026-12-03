package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lu {
    public final yt a;
    public final String b;
    public final ArrayList c;
    public final kj4 d;
    public final kj4 e;
    public final String f;
    public final boolean g;
    public final String h;
    public final String i;

    public lu(yt ytVar, String str, ArrayList arrayList, kj4 kj4Var, kj4 kj4Var2, String str2, boolean z, String str3, String str4) {
        this.a = ytVar;
        this.b = str;
        this.c = arrayList;
        this.d = kj4Var;
        this.e = kj4Var2;
        this.f = str2;
        this.g = z;
        this.h = str3;
        this.i = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lu)) {
            return false;
        }
        lu luVar = (lu) obj;
        return this.a.equals(luVar.a) && tt3.o0(this.b, luVar.b) && this.c.equals(luVar.c) && tt3.o0(this.d, luVar.d) && tt3.o0(this.e, luVar.e) && tt3.o0(this.f, luVar.f) && this.g == luVar.g && tt3.o0(this.h, luVar.h) && tt3.o0(this.i, luVar.i);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iB = um2.b(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        kj4 kj4Var = this.d;
        int iHashCode2 = (iB + (kj4Var == null ? 0 : kj4Var.hashCode())) * 31;
        kj4 kj4Var2 = this.e;
        int iHashCode3 = (iHashCode2 + (kj4Var2 == null ? 0 : kj4Var2.hashCode())) * 31;
        String str2 = this.f;
        int iD = u06.d((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.g);
        String str3 = this.h;
        int iHashCode4 = (iD + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.i;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ArtistPage(artist=");
        sb.append(this.a);
        sb.append(", description=");
        sb.append(this.b);
        sb.append(", shelves=");
        sb.append(this.c);
        sb.append(", shuffle=");
        sb.append(this.d);
        sb.append(", radio=");
        sb.append(this.e);
        sb.append(", channelId=");
        sb.append(this.f);
        sb.append(", subscribed=");
        sb.append(this.g);
        sb.append(", subscribers=");
        sb.append(this.h);
        sb.append(", monthlyListeners=");
        return u06.s(sb, this.i, ")");
    }
}
