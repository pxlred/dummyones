package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class os {
    public final String a;
    public final List b;
    public final String c;
    public final Long d;

    public os(String str, List list, String str2, Long l) {
        this.a = str;
        this.b = list;
        this.c = str2;
        this.d = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof os)) {
            return false;
        }
        os osVar = (os) obj;
        return this.a.equals(osVar.a) && this.b.equals(osVar.b) && tt3.o0(this.c, osVar.c) && tt3.o0(this.d, osVar.d);
    }

    public final int hashCode() {
        int iF = fo0.f(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iF + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.d;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "AppleTrack(title=" + this.a + ", artists=" + this.b + ", album=" + this.c + ", durationMs=" + this.d + ")";
    }
}
