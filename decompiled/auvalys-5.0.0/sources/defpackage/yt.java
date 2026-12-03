package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yt implements sp5 {
    public static final xt Companion = new xt();
    public static final g84[] f = {null, null, q42.I(fc4.X, new w6(20)), null, null};
    public final String a;
    public final String b;
    public final List c;
    public final String d;
    public final boolean e;

    public /* synthetic */ yt(int i, String str, String str2, List list, String str3, boolean z) {
        if (3 != (i & 3)) {
            kz7.F0(i, 3, wt.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
        if ((i & 4) == 0) {
            this.c = ge2.X;
        } else {
            this.c = list;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = false;
        } else {
            this.e = z;
        }
    }

    @Override // defpackage.sp5
    public final List a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yt)) {
            return false;
        }
        yt ytVar = (yt) obj;
        return tt3.o0(this.a, ytVar.a) && tt3.o0(this.b, ytVar.b) && tt3.o0(this.c, ytVar.c) && tt3.o0(this.d, ytVar.d) && this.e == ytVar.e;
    }

    @Override // defpackage.sp5
    public final String getTitle() {
        return this.b;
    }

    public final int hashCode() {
        int iF = fo0.f(u06.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return Boolean.hashCode(this.e) + ((iF + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("Artist(browseId=", this.a, ", title=", this.b, ", thumbnails=");
        sbO.append(this.c);
        sbO.append(", subtitle=");
        sbO.append(this.d);
        sbO.append(", isChannel=");
        return u06.t(sbO, this.e, ")");
    }

    public yt(String str, String str2, List list, String str3, boolean z) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = str3;
        this.e = z;
    }

    public /* synthetic */ yt(String str, String str2, List list, String str3, boolean z, int i) {
        this(str, str2, (i & 4) != 0 ? ge2.X : list, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? false : z);
    }
}
