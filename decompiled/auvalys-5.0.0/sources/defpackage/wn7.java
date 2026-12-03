package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wn7 {
    public static final vn7 Companion = new vn7();
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public /* synthetic */ wn7(int i, String str, String str2, String str3, String str4) {
        if (1 != (i & 1)) {
            kz7.F0(i, 1, un7.a.d());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wn7)) {
            return false;
        }
        wn7 wn7Var = (wn7) obj;
        return tt3.o0(this.a, wn7Var.a) && tt3.o0(this.b, wn7Var.b) && tt3.o0(this.c, wn7Var.c) && tt3.o0(this.d, wn7Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return um2.l(um2.o("SavedFeed(kind=", this.a, ", seedId=", this.b, ", playlistId="), this.c, ", continuation=", this.d, ")");
    }

    public wn7(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }
}
