package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bc implements sp5 {
    public static final ac Companion = new ac();
    public static final g84[] i;
    public final String a;
    public final String b;
    public final List c;
    public final Integer d;
    public final List e;
    public final boolean f;
    public final String g;
    public final String h;

    static {
        w6 w6Var = new w6((byte) 6);
        fc4 fc4Var = fc4.X;
        i = new g84[]{null, null, q42.I(fc4Var, w6Var), null, q42.I(fc4Var, new w6((byte) 7)), null, null, null};
    }

    public /* synthetic */ bc(int i2, String str, String str2, List list, Integer num, List list2, boolean z, String str3, String str4) {
        if (3 != (i2 & 3)) {
            kz7.F0(i2, 3, zb.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
        int i3 = i2 & 4;
        ge2 ge2Var = ge2.X;
        if (i3 == 0) {
            this.c = ge2Var;
        } else {
            this.c = list;
        }
        if ((i2 & 8) == 0) {
            this.d = null;
        } else {
            this.d = num;
        }
        if ((i2 & 16) == 0) {
            this.e = ge2Var;
        } else {
            this.e = list2;
        }
        if ((i2 & 32) == 0) {
            this.f = false;
        } else {
            this.f = z;
        }
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = str3;
        }
        if ((i2 & 128) == 0) {
            this.h = null;
        } else {
            this.h = str4;
        }
    }

    public static bc b(bc bcVar, String str, List list, List list2, int i2) {
        String str2 = bcVar.a;
        if ((i2 & 2) != 0) {
            str = bcVar.b;
        }
        String str3 = str;
        Integer num = bcVar.d;
        if ((i2 & 16) != 0) {
            list2 = bcVar.e;
        }
        List list3 = list2;
        boolean z = bcVar.f;
        String str4 = bcVar.g;
        String str5 = bcVar.h;
        str2.getClass();
        str3.getClass();
        list.getClass();
        list3.getClass();
        return new bc(str2, str3, list, num, list3, z, str4, str5);
    }

    @Override // defpackage.sp5
    public final List a() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bc)) {
            return false;
        }
        bc bcVar = (bc) obj;
        return tt3.o0(this.a, bcVar.a) && tt3.o0(this.b, bcVar.b) && tt3.o0(this.c, bcVar.c) && tt3.o0(this.d, bcVar.d) && tt3.o0(this.e, bcVar.e) && this.f == bcVar.f && tt3.o0(this.g, bcVar.g) && tt3.o0(this.h, bcVar.h);
    }

    @Override // defpackage.sp5
    public final String getTitle() {
        return this.b;
    }

    public final int hashCode() {
        int iF = fo0.f(u06.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        Integer num = this.d;
        int iD = u06.d(fo0.f((iF + (num == null ? 0 : num.hashCode())) * 31, 31, this.e), 31, this.f);
        String str = this.g;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.h;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("Album(browseId=", this.a, ", title=", this.b, ", artists=");
        sbO.append(this.c);
        sbO.append(", year=");
        sbO.append(this.d);
        sbO.append(", thumbnails=");
        sbO.append(this.e);
        sbO.append(", explicit=");
        sbO.append(this.f);
        sbO.append(", kind=");
        return um2.l(sbO, this.g, ", playlistId=", this.h, ")");
    }

    public bc(String str, String str2, List list, Integer num, List list2, boolean z, String str3, String str4) {
        str.getClass();
        str2.getClass();
        list.getClass();
        list2.getClass();
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = num;
        this.e = list2;
        this.f = z;
        this.g = str3;
        this.h = str4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ bc(String str, String str2, List list, Integer num, List list2, String str3, int i2) {
        int i3 = i2 & 4;
        ge2 ge2Var = ge2.X;
        this(str, str2, i3 != 0 ? ge2Var : list, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? ge2Var : list2, false, null, (i2 & 128) != 0 ? null : str3);
    }
}
