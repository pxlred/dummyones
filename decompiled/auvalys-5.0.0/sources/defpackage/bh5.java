package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bh5 {
    public final String a;
    public final Integer b;
    public final boolean c;
    public final Long d;
    public final boolean e;
    public final f13 f;

    public bh5(String str, Integer num, Long l, boolean z, ra4 ra4Var, int i) {
        str = (i & 1) != 0 ? null : str;
        num = (i & 2) != 0 ? null : num;
        boolean z2 = (i & 4) == 0;
        l = (i & 8) != 0 ? null : l;
        z = (i & 16) != 0 ? false : z;
        ra4Var = (i & 32) != 0 ? null : ra4Var;
        this.a = str;
        this.b = num;
        this.c = z2;
        this.d = l;
        this.e = z;
        this.f = ra4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bh5)) {
            return false;
        }
        bh5 bh5Var = (bh5) obj;
        return tt3.o0(this.a, bh5Var.a) && tt3.o0(this.b, bh5Var.b) && this.c == bh5Var.c && tt3.o0(this.d, bh5Var.d) && this.e == bh5Var.e && tt3.o0(this.f, bh5Var.f);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iD = u06.d((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.c);
        Long l = this.d;
        int iD2 = u06.d((iD + (l == null ? 0 : l.hashCode())) * 31, 31, this.e);
        f13 f13Var = this.f;
        return iD2 + (f13Var != null ? f13Var.hashCode() : 0);
    }

    public final String toString() {
        return "MenuContext(playlistId=" + this.a + ", playlistPosition=" + this.b + ", fromCache=" + this.c + ", historyEventId=" + this.d + ", uploads=" + this.e + ", onSelectAll=" + this.f + ")";
    }
}
