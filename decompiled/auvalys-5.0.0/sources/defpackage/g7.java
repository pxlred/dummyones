package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g7 {
    public final String a;
    public final String b;
    public final String c;
    public final ArrayList d;

    public g7(String str, String str2, String str3, ArrayList arrayList) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g7)) {
            return false;
        }
        g7 g7Var = (g7) obj;
        return this.a.equals(g7Var.a) && tt3.o0(this.b, g7Var.b) && tt3.o0(this.c, g7Var.c) && this.d.equals(g7Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return this.d.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("AccountInfo(name=", this.a, ", email=", this.b, ", handle=");
        sbO.append(this.c);
        sbO.append(", thumbnails=");
        sbO.append(this.d);
        sbO.append(")");
        return sbO.toString();
    }
}
