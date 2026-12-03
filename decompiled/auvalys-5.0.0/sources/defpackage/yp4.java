package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yp4 {
    public static final xp4 Companion = new xp4();
    public final String a;
    public final long b;
    public final vl4 c;
    public final String d;
    public final mr4 e;
    public final gp4 f;
    public final Long g;

    static {
        fp4 fp4Var = gp4.Companion;
    }

    public /* synthetic */ yp4(int i, String str, long j, vl4 vl4Var, String str2, mr4 mr4Var, gp4 gp4Var, Long l) {
        if (1 != (i & 1)) {
            kz7.F0(i, 1, wp4.a.d());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = 0L;
        } else {
            this.b = j;
        }
        if ((i & 4) == 0) {
            this.c = new vl4();
        } else {
            this.c = vl4Var;
        }
        if ((i & 8) == 0) {
            this.d = "";
        } else {
            this.d = str2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = mr4Var;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = gp4Var;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = l;
        }
    }

    public static yp4 a(yp4 yp4Var, String str, mr4 mr4Var, Long l, int i) {
        String str2 = yp4Var.a;
        long j = yp4Var.b;
        vl4 vl4Var = yp4Var.c;
        if ((i & 8) != 0) {
            str = yp4Var.d;
        }
        String str3 = str;
        if ((i & 16) != 0) {
            mr4Var = yp4Var.e;
        }
        mr4 mr4Var2 = mr4Var;
        gp4 gp4Var = yp4Var.f;
        if ((i & 64) != 0) {
            l = yp4Var.g;
        }
        str2.getClass();
        vl4Var.getClass();
        str3.getClass();
        return new yp4(str2, j, vl4Var, str3, mr4Var2, gp4Var, l);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yp4)) {
            return false;
        }
        yp4 yp4Var = (yp4) obj;
        return tt3.o0(this.a, yp4Var.a) && this.b == yp4Var.b && tt3.o0(this.c, yp4Var.c) && tt3.o0(this.d, yp4Var.d) && tt3.o0(this.e, yp4Var.e) && tt3.o0(this.f, yp4Var.f) && tt3.o0(this.g, yp4Var.g);
    }

    public final int hashCode() {
        int iC = u06.c((this.c.hashCode() + wl1.c(this.b, this.a.hashCode() * 31, 31)) * 31, 31, this.d);
        mr4 mr4Var = this.e;
        int iHashCode = (iC + (mr4Var == null ? 0 : mr4Var.hashCode())) * 31;
        gp4 gp4Var = this.f;
        int iHashCode2 = (iHashCode + (gp4Var == null ? 0 : gp4Var.hashCode())) * 31;
        Long l = this.g;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbQ = wl1.q("LiveMsg(id=", this.a, ", at=", this.b);
        sbQ.append(", user=");
        sbQ.append(this.c);
        sbQ.append(", text=");
        sbQ.append(this.d);
        sbQ.append(", reply=");
        sbQ.append(this.e);
        sbQ.append(", invite=");
        sbQ.append(this.f);
        sbQ.append(", edited=");
        sbQ.append(this.g);
        sbQ.append(")");
        return sbQ.toString();
    }

    public yp4(String str, long j, vl4 vl4Var, String str2, mr4 mr4Var, gp4 gp4Var, Long l) {
        this.a = str;
        this.b = j;
        this.c = vl4Var;
        this.d = str2;
        this.e = mr4Var;
        this.f = gp4Var;
        this.g = l;
    }
}
