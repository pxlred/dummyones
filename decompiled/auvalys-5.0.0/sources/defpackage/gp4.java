package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gp4 {
    public static final fp4 Companion = new fp4();
    public static final byte f;
    public final String a;
    public final String b;
    public final cp4 c;
    public final int d;
    public final mt4 e;

    static {
        lt4 lt4Var = mt4.Companion;
        f = (byte) 8;
    }

    public /* synthetic */ gp4(int i, String str, String str2, cp4 cp4Var, int i2, mt4 mt4Var) {
        if ((i & 1) == 0) {
            this.a = "";
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = new cp4();
        } else {
            this.c = cp4Var;
        }
        if ((i & 8) == 0) {
            this.d = 0;
        } else {
            this.d = i2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = mt4Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gp4)) {
            return false;
        }
        gp4 gp4Var = (gp4) obj;
        return tt3.o0(this.a, gp4Var.a) && tt3.o0(this.b, gp4Var.b) && tt3.o0(this.c, gp4Var.c) && this.d == gp4Var.d && tt3.o0(this.e, gp4Var.e);
    }

    public final int hashCode() {
        int iD = fo0.d(this.d, (this.c.hashCode() + u06.c(this.a.hashCode() * 31, 31, this.b)) * 31, 31);
        mt4 mt4Var = this.e;
        return iD + (mt4Var == null ? 0 : mt4Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbO = um2.o("LiveInvite(code=", this.a, ", name=", this.b, ", host=");
        sbO.append(this.c);
        sbO.append(", members=");
        sbO.append(this.d);
        sbO.append(", song=");
        sbO.append(this.e);
        sbO.append(")");
        return sbO.toString();
    }

    public gp4(String str, String str2, cp4 cp4Var, int i, mt4 mt4Var) {
        str2.getClass();
        cp4Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = cp4Var;
        this.d = i;
        this.e = mt4Var;
    }
}
