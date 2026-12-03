package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v09 {
    public static final u09 Companion = new u09();
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;

    public /* synthetic */ v09(int i, int i2, String str, String str2, boolean z) {
        if (1 != (i & 1)) {
            kz7.F0(i, 1, t09.a.d());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = 0;
        } else {
            this.c = i2;
        }
        if ((i & 8) == 0) {
            this.d = false;
        } else {
            this.d = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v09)) {
            return false;
        }
        v09 v09Var = (v09) obj;
        return tt3.o0(this.a, v09Var.a) && tt3.o0(this.b, v09Var.b) && this.c == v09Var.c && this.d == v09Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + fo0.d(this.c, u06.c(this.a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("TemuInvite(temuId=", this.a, ", inviter=", this.b, ", members=");
        sbO.append(this.c);
        sbO.append(", full=");
        sbO.append(this.d);
        sbO.append(")");
        return sbO.toString();
    }
}
