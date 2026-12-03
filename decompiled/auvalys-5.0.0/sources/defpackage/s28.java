package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s28 {
    public final String a;
    public final String b;
    public final r28 c;
    public final List d;
    public final long e;
    public final int f;
    public final long g;

    public s28(String str, String str2, r28 r28Var, List list, long j, int i, long j2) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = r28Var;
        this.d = list;
        this.e = j;
        this.f = i;
        this.g = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s28)) {
            return false;
        }
        s28 s28Var = (s28) obj;
        return this.a.equals(s28Var.a) && tt3.o0(this.b, s28Var.b) && tt3.o0(this.c, s28Var.c) && this.d.equals(s28Var.d) && this.e == s28Var.e && this.f == s28Var.f && this.g == s28Var.g;
    }

    public final int hashCode() {
        int iC = u06.c(this.a.hashCode() * 31, 31, this.b);
        r28 r28Var = this.c;
        return Long.hashCode(this.g) + fo0.d(this.f, wl1.c(this.e, fo0.f((iC + (r28Var == null ? 0 : r28Var.hashCode())) * 31, 31, this.d), 31), 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("SharedPlaylist(code=", this.a, ", title=", this.b, ", owner=");
        sbO.append(this.c);
        sbO.append(", songs=");
        sbO.append(this.d);
        sbO.append(", updated=");
        sbO.append(this.e);
        sbO.append(", count=");
        sbO.append(this.f);
        return u06.r(sbO, ", dur=", this.g, ")");
    }
}
