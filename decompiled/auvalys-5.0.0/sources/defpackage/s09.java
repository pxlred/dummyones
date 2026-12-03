package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s09 {
    public static final r09 Companion = new r09();
    public static final g84[] f = {null, null, null, null, q42.I(fc4.X, new zg8((byte) 21))};
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final List e;

    public /* synthetic */ s09(int i, String str, String str2, long j, String str3, List list) {
        if (1 != (i & 1)) {
            kz7.F0(i, 1, q09.a.d());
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
            this.d = "";
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = ge2.X;
        } else {
            this.e = list;
        }
    }

    public final List a() {
        return i81.k1(this.e, eh9.c0(new mu8((byte) 15), new mu8((byte) 16)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s09)) {
            return false;
        }
        s09 s09Var = (s09) obj;
        return tt3.o0(this.a, s09Var.a) && tt3.o0(this.b, s09Var.b) && this.c == s09Var.c && tt3.o0(this.d, s09Var.d) && tt3.o0(this.e, s09Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + u06.c(wl1.c(this.c, u06.c(this.a.hashCode() * 31, 31, this.b), 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("TemuInfo(id=", this.a, ", code=", this.b, ", createdAt=");
        sbO.append(this.c);
        sbO.append(", createdBy=");
        sbO.append(this.d);
        sbO.append(", members=");
        sbO.append(this.e);
        sbO.append(")");
        return sbO.toString();
    }

    public s09(String str, String str2, long j, String str3, List list) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
        this.e = list;
    }
}
