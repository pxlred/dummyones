package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ow9 {
    public final String a;
    public final List b;
    public final Integer c;
    public final String d;

    public ow9(String str, List list, Integer num, String str2) {
        this.a = str;
        this.b = list;
        this.c = num;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ow9)) {
            return false;
        }
        ow9 ow9Var = (ow9) obj;
        return tt3.o0(this.a, ow9Var.a) && tt3.o0(this.b, ow9Var.b) && tt3.o0(this.c, ow9Var.c) && tt3.o0(this.d, ow9Var.d);
    }

    public final int hashCode() {
        int iF = fo0.f(this.a.hashCode() * 31, 31, this.b);
        Integer num = this.c;
        int iHashCode = (iF + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.d;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "WantedSong(title=" + this.a + ", artists=" + this.b + ", durationSec=" + this.c + ", album=" + this.d + ")";
    }
}
