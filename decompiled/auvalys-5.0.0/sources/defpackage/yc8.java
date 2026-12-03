package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yc8 {
    public final String a;
    public final List b;
    public final String c;
    public final Integer d;
    public final String e;
    public final boolean f;

    public yc8(String str, List list, String str2, Integer num, String str3, boolean z) {
        this.a = str;
        this.b = list;
        this.c = str2;
        this.d = num;
        this.e = str3;
        this.f = z;
    }

    public final String a() {
        return i81.Q0(this.b, ", ", null, null, new tb8((byte) 16), 30);
    }

    public final boolean b() {
        String str = this.e;
        return str != null && str.length() == 11;
    }

    public final String c() {
        String str = this.e;
        if (str != null) {
            return str;
        }
        Map map = ab9.a;
        return um2.k("q:", ab9.h(this.a), "|", ab9.h(a()));
    }

    public final String d() {
        String str = (String) i81.L0(this.b);
        String string = str != null ? rp8.D0(rp8.n0(str, " - Topic")).toString() : null;
        return string == null ? "" : string;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yc8)) {
            return false;
        }
        yc8 yc8Var = (yc8) obj;
        return this.a.equals(yc8Var.a) && this.b.equals(yc8Var.b) && tt3.o0(this.c, yc8Var.c) && tt3.o0(this.d, yc8Var.d) && tt3.o0(this.e, yc8Var.e) && this.f == yc8Var.f;
    }

    public final int hashCode() {
        int iF = fo0.f(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iF + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.e;
        return Boolean.hashCode(this.f) + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "SongQuery(title=" + this.a + ", artists=" + this.b + ", album=" + this.c + ", durationSec=" + this.d + ", videoId=" + this.e + ", isVideo=" + this.f + ")";
    }
}
