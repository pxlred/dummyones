package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rg8 {
    public final String a;
    public final String b;
    public final ArrayList c;
    public final int d;

    public rg8(int i, String str, String str2, ArrayList arrayList) {
        this.a = str;
        this.b = str2;
        this.c = arrayList;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rg8)) {
            return false;
        }
        rg8 rg8Var = (rg8) obj;
        return tt3.o0(this.a, rg8Var.a) && tt3.o0(this.b, rg8Var.b) && this.c.equals(rg8Var.c) && this.d == rg8Var.d;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return Integer.hashCode(this.d) + um2.b(this.c, (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("SpotifyEmbedPage(title=", this.a, ", coverUrl=", this.b, ", tracks=");
        sbO.append(this.c);
        sbO.append(", skipped=");
        sbO.append(this.d);
        sbO.append(")");
        return sbO.toString();
    }
}
