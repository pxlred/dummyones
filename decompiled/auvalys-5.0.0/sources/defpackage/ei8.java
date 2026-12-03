package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ei8 {
    public final String a;
    public final String b;
    public final String c;
    public final Integer d;
    public final ArrayList e;
    public final int f;
    public final int g;

    public ei8(int i, int i2, Integer num, String str, String str2, String str3, ArrayList arrayList) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = num;
        this.e = arrayList;
        this.f = i;
        this.g = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ei8)) {
            return false;
        }
        ei8 ei8Var = (ei8) obj;
        return tt3.o0(this.a, ei8Var.a) && tt3.o0(this.b, ei8Var.b) && tt3.o0(this.c, ei8Var.c) && tt3.o0(this.d, ei8Var.d) && this.e.equals(ei8Var.e) && this.f == ei8Var.f && this.g == ei8Var.g;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.d;
        return Integer.hashCode(this.g) + fo0.d(this.f, um2.b(this.e, (iHashCode3 + (num != null ? num.hashCode() : 0)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("SpotifyTrackPage(name=", this.a, ", owner=", this.b, ", coverUrl=");
        sbO.append(this.c);
        sbO.append(", total=");
        sbO.append(this.d);
        sbO.append(", tracks=");
        sbO.append(this.e);
        sbO.append(", skipped=");
        sbO.append(this.f);
        sbO.append(", received=");
        return u06.p(sbO, this.g, ")");
    }
}
