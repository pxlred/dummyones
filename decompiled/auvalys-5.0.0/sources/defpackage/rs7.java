package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rs7 {
    public final String a;
    public final ss7 b;
    public final List c;
    public final List d;
    public final List e;
    public final List f;
    public final List g;
    public final List h;
    public final m38 i;
    public final boolean j;
    public final boolean k;
    public final sp5 l;

    public rs7(String str, ss7 ss7Var, List list, List list2, List list3, ArrayList arrayList, List list4, List list5, m38 m38Var, boolean z, sp5 sp5Var, int i) {
        int i2 = i & 4;
        ge2 ge2Var = ge2.X;
        list = i2 != 0 ? ge2Var : list;
        list2 = (i & 8) != 0 ? ge2Var : list2;
        list3 = (i & 16) != 0 ? ge2Var : list3;
        List list6 = (i & 32) != 0 ? ge2Var : arrayList;
        list4 = (i & 64) != 0 ? ge2Var : list4;
        list5 = (i & 128) != 0 ? ge2Var : list5;
        m38Var = (i & 256) != 0 ? null : m38Var;
        z = (i & 512) != 0 ? false : z;
        boolean z2 = (i & 1024) == 0;
        sp5Var = (i & 2048) != 0 ? null : sp5Var;
        ss7Var.getClass();
        list4.getClass();
        list5.getClass();
        this.a = str;
        this.b = ss7Var;
        this.c = list;
        this.d = list2;
        this.e = list3;
        this.f = list6;
        this.g = list4;
        this.h = list5;
        this.i = m38Var;
        this.j = z;
        this.k = z2;
        this.l = sp5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rs7)) {
            return false;
        }
        rs7 rs7Var = (rs7) obj;
        return this.a.equals(rs7Var.a) && this.b == rs7Var.b && this.c.equals(rs7Var.c) && this.d.equals(rs7Var.d) && this.e.equals(rs7Var.e) && this.f.equals(rs7Var.f) && this.g.equals(rs7Var.g) && this.h.equals(rs7Var.h) && tt3.o0(this.i, rs7Var.i) && this.j == rs7Var.j && this.k == rs7Var.k && tt3.o0(this.l, rs7Var.l);
    }

    public final int hashCode() {
        int iF = fo0.f(fo0.f(fo0.f(fo0.f(fo0.f(fo0.f((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h);
        m38 m38Var = this.i;
        int iD = u06.d(u06.d((iF + (m38Var == null ? 0 : m38Var.hashCode())) * 31, 31, this.j), 31, this.k);
        sp5 sp5Var = this.l;
        return iD + (sp5Var != null ? sp5Var.hashCode() : 0);
    }

    public final String toString() {
        return "Sec(key=" + this.a + ", kind=" + this.b + ", items=" + this.c + ", tracks=" + this.d + ", dial=" + this.e + ", fresh=" + this.f + ", community=" + this.g + ", moods=" + this.h + ", shelf=" + this.i + ", bigCards=" + this.j + ", wide=" + this.k + ", seed=" + this.l + ")";
    }
}
