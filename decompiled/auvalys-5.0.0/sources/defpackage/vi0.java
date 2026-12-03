package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vi0 {
    public final b79 a;

    public vi0(b79 b79Var) {
        this.a = b79Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vi0)) {
            return false;
        }
        b79 b79Var = this.a;
        cp cpVar = b79Var.a;
        b79 b79Var2 = ((vi0) obj).a;
        return tt3.o0(cpVar, b79Var2.a) && b79Var.b.c(b79Var2.b) && tt3.o0(b79Var.c, b79Var2.c) && b79Var.d == b79Var2.d && b79Var.e == b79Var2.e && b79Var.f == b79Var2.f && tt3.o0(b79Var.g, b79Var2.g) && b79Var.h == b79Var2.h && b79Var.i == b79Var2.i && qi1.b(b79Var.j, b79Var2.j);
    }

    public final int hashCode() {
        b79 b79Var = this.a;
        int iHashCode = b79Var.a.hashCode() * 31;
        b89 b89Var = b79Var.b;
        ke8 ke8Var = b89Var.a;
        int iHashCode2 = Long.hashCode(ke8Var.b) * 31;
        ax2 ax2Var = ke8Var.c;
        int i = (iHashCode2 + (ax2Var != null ? ax2Var.X : 0)) * 31;
        ww2 ww2Var = ke8Var.d;
        int iHashCode3 = (i + (ww2Var != null ? Integer.hashCode(ww2Var.a) : 0)) * 31;
        xw2 xw2Var = ke8Var.e;
        int iHashCode4 = (iHashCode3 + (xw2Var != null ? Integer.hashCode(xw2Var.a) : 0)) * 31;
        aw2 aw2Var = ke8Var.f;
        int iHashCode5 = (iHashCode4 + (aw2Var != null ? aw2Var.hashCode() : 0)) * 31;
        String str = ke8Var.g;
        int iC = wl1.c(ke8Var.h, (iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31);
        la0 la0Var = ke8Var.i;
        int iHashCode6 = (iC + (la0Var != null ? Float.hashCode(la0Var.a) : 0)) * 31;
        m69 m69Var = ke8Var.j;
        int iHashCode7 = (iHashCode6 + (m69Var != null ? m69Var.hashCode() : 0)) * 31;
        vw4 vw4Var = ke8Var.k;
        int iC2 = wl1.c(ke8Var.l, (iHashCode7 + (vw4Var != null ? vw4Var.X.hashCode() : 0)) * 31, 31);
        we6 we6Var = ke8Var.o;
        int iHashCode8 = (b89Var.b.hashCode() + ((iC2 + (we6Var != null ? we6Var.hashCode() : 0)) * 31)) * 31;
        bf6 bf6Var = b89Var.c;
        return Long.hashCode(b79Var.j) + ((b79Var.i.hashCode() + ((b79Var.h.hashCode() + ((b79Var.g.hashCode() + fo0.d(b79Var.f, u06.d((fo0.f((iHashCode8 + (bf6Var != null ? bf6Var.hashCode() : 0) + iHashCode) * 31, 31, b79Var.c) + b79Var.d) * 31, 31, b79Var.e), 31)) * 31)) * 31)) * 31);
    }
}
