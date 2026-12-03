package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nj6 implements sp5 {
    public static final mj6 Companion = new mj6();
    public static final g84[] h = {null, null, null, q42.I(fc4.X, new yi6((byte) 3)), null, null, null};
    public final String a;
    public final String b;
    public final fv c;
    public final List d;
    public final String e;
    public final boolean f;
    public final Integer g;

    public /* synthetic */ nj6(int i, String str, String str2, fv fvVar, List list, String str3, boolean z, Integer num) {
        if (3 != (i & 3)) {
            kz7.F0(i, 3, lj6.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = fvVar;
        }
        if ((i & 8) == 0) {
            this.d = ge2.X;
        } else {
            this.d = list;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
        if ((i & 32) == 0) {
            this.f = false;
        } else {
            this.f = z;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = num;
        }
    }

    public static nj6 b(nj6 nj6Var, String str, String str2, fv fvVar, List list, Integer num, int i) {
        if ((i & 1) != 0) {
            str = nj6Var.a;
        }
        String str3 = str;
        if ((i & 2) != 0) {
            str2 = nj6Var.b;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            fvVar = nj6Var.c;
        }
        fv fvVar2 = fvVar;
        if ((i & 8) != 0) {
            list = nj6Var.d;
        }
        List list2 = list;
        String str5 = nj6Var.e;
        boolean z = (i & 32) != 0 ? nj6Var.f : true;
        if ((i & 64) != 0) {
            num = nj6Var.g;
        }
        nj6Var.getClass();
        str3.getClass();
        str4.getClass();
        list2.getClass();
        return new nj6(str3, str4, fvVar2, list2, str5, z, num);
    }

    @Override // defpackage.sp5
    public final List a() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nj6)) {
            return false;
        }
        nj6 nj6Var = (nj6) obj;
        return tt3.o0(this.a, nj6Var.a) && tt3.o0(this.b, nj6Var.b) && tt3.o0(this.c, nj6Var.c) && tt3.o0(this.d, nj6Var.d) && tt3.o0(this.e, nj6Var.e) && this.f == nj6Var.f && tt3.o0(this.g, nj6Var.g);
    }

    @Override // defpackage.sp5
    public final String getTitle() {
        return this.b;
    }

    public final int hashCode() {
        int iC = u06.c(this.a.hashCode() * 31, 31, this.b);
        fv fvVar = this.c;
        int iF = fo0.f((iC + (fvVar == null ? 0 : fvVar.hashCode())) * 31, 31, this.d);
        String str = this.e;
        int iD = u06.d((iF + (str == null ? 0 : str.hashCode())) * 31, 31, this.f);
        Integer num = this.g;
        return iD + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("Playlist(playlistId=", this.a, ", title=", this.b, ", author=");
        sbO.append(this.c);
        sbO.append(", thumbnails=");
        sbO.append(this.d);
        sbO.append(", subtitle=");
        sbO.append(this.e);
        sbO.append(", isPodcast=");
        sbO.append(this.f);
        sbO.append(", count=");
        sbO.append(this.g);
        sbO.append(")");
        return sbO.toString();
    }

    public nj6(String str, String str2, fv fvVar, List list, String str3, boolean z, Integer num) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = fvVar;
        this.d = list;
        this.e = str3;
        this.f = z;
        this.g = num;
    }

    public /* synthetic */ nj6(String str, String str2, fv fvVar, List list, String str3, boolean z, Integer num, int i) {
        this(str, str2, fvVar, list, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? false : z, (i & 64) != 0 ? null : num);
    }
}
