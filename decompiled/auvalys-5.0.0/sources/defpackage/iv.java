package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class iv {
    public static final hv Companion = new hv();
    public static final g84[] j = {null, null, q42.I(fc4.X, new w6(21)), null, null, null, null, null, null};
    public final yt a;
    public final String b;
    public final List c;
    public final kj4 d;
    public final kj4 e;
    public final String f;
    public final boolean g;
    public final String h;
    public final String i;

    public /* synthetic */ iv(int i, yt ytVar, String str, List list, kj4 kj4Var, kj4 kj4Var2, String str2, boolean z, String str3, String str4) {
        if (1 != (i & 1)) {
            kz7.F0(i, 1, gv.a.d());
            throw null;
        }
        this.a = ytVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = ge2.X;
        } else {
            this.c = list;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = kj4Var;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = kj4Var2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str2;
        }
        if ((i & 64) == 0) {
            this.g = false;
        } else {
            this.g = z;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str3;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.List] */
    public static iv a(iv ivVar, ArrayList arrayList, boolean z, int i) {
        yt ytVar = ivVar.a;
        String str = ivVar.b;
        ArrayList arrayList2 = arrayList;
        if ((i & 4) != 0) {
            arrayList2 = ivVar.c;
        }
        ArrayList arrayList3 = arrayList2;
        kj4 kj4Var = ivVar.d;
        kj4 kj4Var2 = ivVar.e;
        String str2 = ivVar.f;
        if ((i & 64) != 0) {
            z = ivVar.g;
        }
        String str3 = ivVar.h;
        String str4 = ivVar.i;
        ytVar.getClass();
        arrayList3.getClass();
        return new iv(ytVar, str, arrayList3, kj4Var, kj4Var2, str2, z, str3, str4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iv)) {
            return false;
        }
        iv ivVar = (iv) obj;
        return tt3.o0(this.a, ivVar.a) && tt3.o0(this.b, ivVar.b) && tt3.o0(this.c, ivVar.c) && tt3.o0(this.d, ivVar.d) && tt3.o0(this.e, ivVar.e) && tt3.o0(this.f, ivVar.f) && this.g == ivVar.g && tt3.o0(this.h, ivVar.h) && tt3.o0(this.i, ivVar.i);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iF = fo0.f((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c);
        kj4 kj4Var = this.d;
        int iHashCode2 = (iF + (kj4Var == null ? 0 : kj4Var.hashCode())) * 31;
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
        StringBuilder sb = new StringBuilder("ArtistSnapshot(artist=");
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

    public iv(yt ytVar, String str, List list, kj4 kj4Var, kj4 kj4Var2, String str2, boolean z, String str3, String str4) {
        this.a = ytVar;
        this.b = str;
        this.c = list;
        this.d = kj4Var;
        this.e = kj4Var2;
        this.f = str2;
        this.g = z;
        this.h = str3;
        this.i = str4;
    }
}
