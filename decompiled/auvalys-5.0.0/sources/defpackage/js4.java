package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class js4 {
    public static final is4 Companion = new is4();
    public static final g84[] l = {null, null, null, null, null, null, null, null, q42.I(fc4.X, new bd4(20)), null, null};
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final String f;
    public final boolean g;
    public final long h;
    public final List i;
    public final iq4 j;
    public final w24 k;

    public /* synthetic */ js4(int i, String str, String str2, String str3, String str4, boolean z, String str5, boolean z2, long j, List list, iq4 iq4Var, w24 w24Var) {
        if (1 != (i & 1)) {
            kz7.F0(i, 1, hs4.a.d());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = "";
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = "";
        } else {
            this.d = str4;
        }
        if ((i & 16) == 0) {
            this.e = false;
        } else {
            this.e = z;
        }
        if ((i & 32) == 0) {
            this.f = "host";
        } else {
            this.f = str5;
        }
        if ((i & 64) == 0) {
            this.g = true;
        } else {
            this.g = z2;
        }
        if ((i & 128) == 0) {
            this.h = 0L;
        } else {
            this.h = j;
        }
        if ((i & 256) == 0) {
            this.i = ge2.X;
        } else {
            this.i = list;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = iq4Var;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = w24Var;
        }
    }

    public final boolean a() {
        return tt3.o0(this.f, "all");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof js4)) {
            return false;
        }
        js4 js4Var = (js4) obj;
        return tt3.o0(this.a, js4Var.a) && tt3.o0(this.b, js4Var.b) && tt3.o0(this.c, js4Var.c) && tt3.o0(this.d, js4Var.d) && this.e == js4Var.e && tt3.o0(this.f, js4Var.f) && this.g == js4Var.g && this.h == js4Var.h && tt3.o0(this.i, js4Var.i) && tt3.o0(this.j, js4Var.j) && tt3.o0(this.k, js4Var.k);
    }

    public final int hashCode() {
        int iF = fo0.f(wl1.c(this.h, u06.d(u06.c(u06.d(u06.c(u06.c(u06.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31), 31, this.i);
        iq4 iq4Var = this.j;
        int iHashCode = (iF + (iq4Var == null ? 0 : iq4Var.hashCode())) * 31;
        w24 w24Var = this.k;
        return iHashCode + (w24Var != null ? w24Var.X.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("LiveRoomInfo(id=", this.a, ", code=", this.b, ", name=");
        um2.v(sbO, this.c, ", host=", this.d, ", listed=");
        sbO.append(this.e);
        sbO.append(", control=");
        sbO.append(this.f);
        sbO.append(", suggest=");
        sbO.append(this.g);
        sbO.append(", createdAt=");
        sbO.append(this.h);
        sbO.append(", members=");
        sbO.append(this.i);
        sbO.append(", play=");
        sbO.append(this.j);
        sbO.append(", suggestions=");
        sbO.append(this.k);
        sbO.append(")");
        return sbO.toString();
    }

    public js4(String str, String str2, String str3, String str4, boolean z, String str5, boolean z2, long j, List list, iq4 iq4Var, w24 w24Var) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
        this.f = str5;
        this.g = z2;
        this.h = j;
        this.i = list;
        this.j = iq4Var;
        this.k = w24Var;
    }
}
