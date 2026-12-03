package defpackage;

import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qp5 {
    public static final pp5 Companion = new pp5();
    public static final g84[] i = {null, null, null, null, null, null, null, q42.I(fc4.X, new bv4(26))};
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;
    public final String e;
    public final String f;
    public final boolean g;
    public final Set h;

    public /* synthetic */ qp5(int i2, String str, int i3, int i4, boolean z, String str2, String str3, boolean z2, Set set) {
        if ((i2 & 1) == 0) {
            str = UUID.randomUUID().toString();
            str.getClass();
        }
        this.a = str;
        if ((i2 & 2) == 0) {
            this.b = 7;
        } else {
            this.b = i3;
        }
        if ((i2 & 4) == 0) {
            this.c = 0;
        } else {
            this.c = i4;
        }
        if ((i2 & 8) == 0) {
            this.d = true;
        } else {
            this.d = z;
        }
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
        if ((i2 & 32) == 0) {
            this.f = null;
        } else {
            this.f = str3;
        }
        if ((i2 & 64) == 0) {
            this.g = false;
        } else {
            this.g = z2;
        }
        if ((i2 & 128) == 0) {
            this.h = le2.X;
        } else {
            this.h = set;
        }
    }

    public static qp5 a(qp5 qp5Var, int i2, int i3, boolean z, String str, String str2, boolean z2, int i4) {
        String str3 = qp5Var.a;
        if ((i4 & 2) != 0) {
            i2 = qp5Var.b;
        }
        int i5 = i2;
        if ((i4 & 4) != 0) {
            i3 = qp5Var.c;
        }
        int i6 = i3;
        if ((i4 & 8) != 0) {
            z = qp5Var.d;
        }
        boolean z3 = z;
        if ((i4 & 16) != 0) {
            str = qp5Var.e;
        }
        String str4 = str;
        if ((i4 & 32) != 0) {
            str2 = qp5Var.f;
        }
        String str5 = str2;
        boolean z4 = (i4 & 64) != 0 ? qp5Var.g : z2;
        Set set = (i4 & 128) != 0 ? qp5Var.h : le2.X;
        qp5Var.getClass();
        str3.getClass();
        set.getClass();
        return new qp5(str3, i5, i6, z3, str4, str5, z4, set);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qp5)) {
            return false;
        }
        qp5 qp5Var = (qp5) obj;
        return tt3.o0(this.a, qp5Var.a) && this.b == qp5Var.b && this.c == qp5Var.c && this.d == qp5Var.d && tt3.o0(this.e, qp5Var.e) && tt3.o0(this.f, qp5Var.f) && this.g == qp5Var.g && tt3.o0(this.h, qp5Var.h);
    }

    public final int hashCode() {
        int iD = u06.d(fo0.d(this.c, fo0.d(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d);
        String str = this.e;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        return this.h.hashCode() + u06.d((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MusicAlarm(id=");
        sb.append(this.a);
        sb.append(", hour=");
        sb.append(this.b);
        sb.append(", minute=");
        sb.append(this.c);
        sb.append(", enabled=");
        sb.append(this.d);
        sb.append(", playlistId=");
        um2.v(sb, this.e, ", playlistTitle=", this.f, ", random=");
        sb.append(this.g);
        sb.append(", days=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }

    public qp5(String str, int i2, int i3, boolean z, String str2, String str3, boolean z2, Set set) {
        set.getClass();
        this.a = str;
        this.b = i2;
        this.c = i3;
        this.d = z;
        this.e = str2;
        this.f = str3;
        this.g = z2;
        this.h = set;
    }
}
