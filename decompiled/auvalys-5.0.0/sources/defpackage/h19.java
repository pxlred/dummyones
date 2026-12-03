package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h19 {
    public static final g19 Companion = new g19();
    public final String a;
    public final String b;
    public final long c;
    public final Long d;
    public final String e;

    public /* synthetic */ h19(int i, String str, String str2, long j, Long l, String str3) {
        if (1 != (i & 1)) {
            kz7.F0(i, 1, f19.a.d());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = 0L;
        } else {
            this.c = j;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = l;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h19)) {
            return false;
        }
        h19 h19Var = (h19) obj;
        return tt3.o0(this.a, h19Var.a) && tt3.o0(this.b, h19Var.b) && this.c == h19Var.c && tt3.o0(this.d, h19Var.d) && tt3.o0(this.e, h19Var.e);
    }

    public final int hashCode() {
        int iC = wl1.c(this.c, u06.c(this.a.hashCode() * 31, 31, this.b), 31);
        Long l = this.d;
        int iHashCode = (iC + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.e;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("TemuMemberInfo(id=", this.a, ", name=", this.b, ", joinedAt=");
        sbO.append(this.c);
        sbO.append(", tasteAt=");
        sbO.append(this.d);
        sbO.append(", avatar=");
        sbO.append(this.e);
        sbO.append(")");
        return sbO.toString();
    }

    public h19(String str, String str2, long j, Long l, String str3) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = l;
        this.e = str3;
    }
}
