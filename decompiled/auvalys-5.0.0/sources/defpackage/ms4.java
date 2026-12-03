package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ms4 {
    public static final ls4 Companion = new ls4();
    public final String a;
    public final String b;
    public final String c;
    public final cp4 d;
    public final int e;
    public final mt4 f;

    public /* synthetic */ ms4(int i, String str, String str2, String str3, cp4 cp4Var, int i2, mt4 mt4Var) {
        if (1 != (i & 1)) {
            kz7.F0(i, 1, ks4.a.d());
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
            this.d = new cp4();
        } else {
            this.d = cp4Var;
        }
        if ((i & 16) == 0) {
            this.e = 0;
        } else {
            this.e = i2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = mt4Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ms4)) {
            return false;
        }
        ms4 ms4Var = (ms4) obj;
        return tt3.o0(this.a, ms4Var.a) && tt3.o0(this.b, ms4Var.b) && tt3.o0(this.c, ms4Var.c) && tt3.o0(this.d, ms4Var.d) && this.e == ms4Var.e && tt3.o0(this.f, ms4Var.f);
    }

    public final int hashCode() {
        int iD = fo0.d(this.e, (this.d.hashCode() + u06.c(u06.c(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 31, 31);
        mt4 mt4Var = this.f;
        return iD + (mt4Var == null ? 0 : mt4Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbO = um2.o("LiveRoomListing(id=", this.a, ", code=", this.b, ", name=");
        sbO.append(this.c);
        sbO.append(", host=");
        sbO.append(this.d);
        sbO.append(", members=");
        sbO.append(this.e);
        sbO.append(", song=");
        sbO.append(this.f);
        sbO.append(")");
        return sbO.toString();
    }
}
