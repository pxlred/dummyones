package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ib2 {
    public final String a;
    public final h13 b;
    public final h13 c;
    public final boolean d;
    public final h13 e;
    public final h13 f;
    public final h13 g;
    public final h13 h;
    public final h13 i;
    public final h13 j;
    public final HashMap k;

    public ib2(String str, h13 h13Var, h13 h13Var2, boolean z, h13 h13Var3, h13 h13Var4, h13 h13Var5, h13 h13Var6, h13 h13Var7, h13 h13Var8) {
        str.getClass();
        h13Var.getClass();
        this.a = str;
        this.b = h13Var;
        this.c = h13Var2;
        this.d = z;
        this.e = h13Var3;
        this.f = h13Var4;
        this.g = h13Var5;
        this.h = h13Var6;
        this.i = h13Var7;
        this.j = h13Var8;
        this.k = new HashMap();
    }

    public final double a(zb2 zb2Var) {
        zb2Var.getClass();
        return (zb2Var.l == m91.h0 ? ah.e : ah.d).k(this, zb2Var);
    }

    public final hb2 b() {
        hb2 hb2Var = new hb2();
        String str = this.a;
        str.getClass();
        hb2Var.b = str;
        h13 h13Var = this.b;
        h13Var.getClass();
        hb2Var.c = h13Var;
        hb2Var.d = this.c;
        hb2Var.a = this.d;
        hb2Var.e = this.e;
        hb2Var.f = this.f;
        hb2Var.g = this.g;
        hb2Var.h = this.h;
        hb2Var.i = this.i;
        hb2Var.j = this.j;
        return hb2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ib2)) {
            return false;
        }
        ib2 ib2Var = (ib2) obj;
        return tt3.o0(this.a, ib2Var.a) && tt3.o0(this.b, ib2Var.b) && this.c.equals(ib2Var.c) && this.d == ib2Var.d && tt3.o0(this.e, ib2Var.e) && tt3.o0(this.f, ib2Var.f) && tt3.o0(this.g, ib2Var.g) && tt3.o0(this.h, ib2Var.h) && tt3.o0(this.i, ib2Var.i) && tt3.o0(this.j, ib2Var.j);
    }

    public final int hashCode() {
        int iD = u06.d((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31, this.d);
        h13 h13Var = this.e;
        int iHashCode = (iD + (h13Var == null ? 0 : h13Var.hashCode())) * 31;
        h13 h13Var2 = this.f;
        int iHashCode2 = (iHashCode + (h13Var2 == null ? 0 : h13Var2.hashCode())) * 31;
        h13 h13Var3 = this.g;
        int iHashCode3 = (iHashCode2 + (h13Var3 == null ? 0 : h13Var3.hashCode())) * 31;
        h13 h13Var4 = this.h;
        int iHashCode4 = (iHashCode3 + (h13Var4 == null ? 0 : h13Var4.hashCode())) * 31;
        h13 h13Var5 = this.i;
        int iHashCode5 = (iHashCode4 + (h13Var5 == null ? 0 : h13Var5.hashCode())) * 31;
        h13 h13Var6 = this.j;
        return iHashCode5 + (h13Var6 != null ? h13Var6.hashCode() : 0);
    }

    public final String toString() {
        return "DynamicColor(name=" + this.a + ", palette=" + this.b + ", tone=" + this.c + ", isBackground=" + this.d + ", chromaMultiplier=" + this.e + ", background=" + this.f + ", secondBackground=" + this.g + ", contrastCurve=" + this.h + ", toneDeltaPair=" + this.i + ", opacity=" + this.j + ")";
    }
}
