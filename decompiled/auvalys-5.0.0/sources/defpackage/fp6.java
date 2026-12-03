package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fp6 {
    public static final ep6 Companion = new ep6();
    public static final g84[] p;
    public final or6 a;
    public final List b;
    public final List c;
    public final bt d;
    public final c53 e;
    public final j80 f;
    public final float g;
    public final dd6 h;
    public final wy4 i;
    public final List j;
    public final List k;
    public final im2 l;
    public final int m;
    public final cs6 n;
    public final lm5 o;

    static {
        yi6 yi6Var = new yi6((byte) 9);
        fc4 fc4Var = fc4.X;
        p = new g84[]{q42.I(fc4Var, yi6Var), q42.I(fc4Var, new yi6((byte) 10)), q42.I(fc4Var, new yi6((byte) 11)), q42.I(fc4Var, new yi6((byte) 12)), null, q42.I(fc4Var, new yi6((byte) 13)), null, null, null, q42.I(fc4Var, new yi6((byte) 14)), q42.I(fc4Var, new yi6((byte) 15)), q42.I(fc4Var, new yi6((byte) 16)), null, null, null};
    }

    public /* synthetic */ fp6(int i, or6 or6Var, List list, List list2, bt btVar, c53 c53Var, j80 j80Var, float f, dd6 dd6Var, wy4 wy4Var, List list3, List list4, im2 im2Var, int i2, cs6 cs6Var, lm5 lm5Var) {
        this.a = (i & 1) == 0 ? or6.i0 : or6Var;
        int i3 = i & 2;
        ge2 ge2Var = ge2.X;
        if (i3 == 0) {
            this.b = ge2Var;
        } else {
            this.b = list;
        }
        if ((i & 4) == 0) {
            this.c = ge2Var;
        } else {
            this.c = list2;
        }
        if ((i & 8) == 0) {
            this.d = bt.Y;
        } else {
            this.d = btVar;
        }
        if ((i & 16) == 0) {
            this.e = new c53(0.0f, 8191, false);
        } else {
            this.e = c53Var;
        }
        if ((i & 32) == 0) {
            this.f = j80.Y;
        } else {
            this.f = j80Var;
        }
        if ((i & 64) == 0) {
            this.g = 0.5f;
        } else {
            this.g = f;
        }
        if ((i & 128) == 0) {
            this.h = new dd6(0.0f, 0.0f, 0.0f, null, 2047);
        } else {
            this.h = dd6Var;
        }
        if ((i & 256) == 0) {
            this.i = new wy4();
        } else {
            this.i = wy4Var;
        }
        if ((i & 512) == 0) {
            this.j = ge2Var;
        } else {
            this.j = list3;
        }
        if ((i & 1024) == 0) {
            this.k = ge2Var;
        } else {
            this.k = list4;
        }
        if ((i & 2048) == 0) {
            this.l = im2.Y;
        } else {
            this.l = im2Var;
        }
        if ((i & 4096) == 0) {
            this.m = 92;
        } else {
            this.m = i2;
        }
        this.n = (i & 8192) == 0 ? null : cs6Var;
        this.o = (i & 16384) == 0 ? new lm5() : lm5Var;
    }

    public static fp6 a(fp6 fp6Var, or6 or6Var, List list, List list2, bt btVar, c53 c53Var, j80 j80Var, float f, dd6 dd6Var, wy4 wy4Var, ArrayList arrayList, ArrayList arrayList2, im2 im2Var, int i, cs6 cs6Var, lm5 lm5Var, int i2) {
        or6 or6Var2 = (i2 & 1) != 0 ? fp6Var.a : or6Var;
        List list3 = (i2 & 2) != 0 ? fp6Var.b : list;
        List list4 = (i2 & 4) != 0 ? fp6Var.c : list2;
        bt btVar2 = (i2 & 8) != 0 ? fp6Var.d : btVar;
        c53 c53Var2 = (i2 & 16) != 0 ? fp6Var.e : c53Var;
        j80 j80Var2 = (i2 & 32) != 0 ? fp6Var.f : j80Var;
        float f2 = (i2 & 64) != 0 ? fp6Var.g : f;
        dd6 dd6Var2 = (i2 & 128) != 0 ? fp6Var.h : dd6Var;
        wy4 wy4Var2 = (i2 & 256) != 0 ? fp6Var.i : wy4Var;
        List list5 = (i2 & 512) != 0 ? fp6Var.j : arrayList;
        List list6 = (i2 & 1024) != 0 ? fp6Var.k : arrayList2;
        im2 im2Var2 = (i2 & 2048) != 0 ? fp6Var.l : im2Var;
        int i3 = (i2 & 4096) != 0 ? fp6Var.m : i;
        cs6 cs6Var2 = (i2 & 8192) != 0 ? fp6Var.n : cs6Var;
        lm5 lm5Var2 = (i2 & 16384) != 0 ? fp6Var.o : lm5Var;
        fp6Var.getClass();
        or6Var2.getClass();
        list3.getClass();
        list4.getClass();
        btVar2.getClass();
        c53Var2.getClass();
        j80Var2.getClass();
        dd6Var2.getClass();
        wy4Var2.getClass();
        list5.getClass();
        list6.getClass();
        im2Var2.getClass();
        lm5Var2.getClass();
        return new fp6(or6Var2, list3, list4, btVar2, c53Var2, j80Var2, f2, dd6Var2, wy4Var2, list5, list6, im2Var2, i3, cs6Var2, lm5Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fp6)) {
            return false;
        }
        fp6 fp6Var = (fp6) obj;
        return this.a == fp6Var.a && tt3.o0(this.b, fp6Var.b) && tt3.o0(this.c, fp6Var.c) && this.d == fp6Var.d && tt3.o0(this.e, fp6Var.e) && this.f == fp6Var.f && Float.compare(this.g, fp6Var.g) == 0 && tt3.o0(this.h, fp6Var.h) && tt3.o0(this.i, fp6Var.i) && tt3.o0(this.j, fp6Var.j) && tt3.o0(this.k, fp6Var.k) && this.l == fp6Var.l && this.m == fp6Var.m && tt3.o0(this.n, fp6Var.n) && tt3.o0(this.o, fp6Var.o);
    }

    public final int hashCode() {
        int iD = fo0.d(this.m, (this.l.hashCode() + fo0.f(fo0.f((this.i.hashCode() + ((this.h.hashCode() + yf9.b(this.g, (this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + fo0.f(fo0.f(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 31)) * 31)) * 31, 31)) * 31)) * 31, 31, this.j), 31, this.k)) * 31, 31);
        cs6 cs6Var = this.n;
        return this.o.hashCode() + ((iD + (cs6Var == null ? 0 : cs6Var.hashCode())) * 31);
    }

    public final String toString() {
        return "PosterDoc(shape=" + this.a + ", songs=" + this.b + ", cards=" + this.c + ", arrangement=" + this.d + ", glass=" + this.e + ", background=" + this.f + ", vignette=" + this.g + ", photo=" + this.h + ", look=" + this.i + ", stickers=" + this.j + ", texts=" + this.k + ", format=" + this.l + ", jpegQuality=" + this.m + ", video=" + this.n + ", motion=" + this.o + ")";
    }

    public fp6(or6 or6Var, List list, List list2, bt btVar, c53 c53Var, j80 j80Var, float f, dd6 dd6Var, wy4 wy4Var, List list3, List list4, im2 im2Var, int i, cs6 cs6Var, lm5 lm5Var) {
        list.getClass();
        list2.getClass();
        this.a = or6Var;
        this.b = list;
        this.c = list2;
        this.d = btVar;
        this.e = c53Var;
        this.f = j80Var;
        this.g = f;
        this.h = dd6Var;
        this.i = wy4Var;
        this.j = list3;
        this.k = list4;
        this.l = im2Var;
        this.m = i;
        this.n = cs6Var;
        this.o = lm5Var;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ fp6(List list, List list2, int i) {
        or6 or6Var = or6.i0;
        int i2 = i & 2;
        ge2 ge2Var = ge2.X;
        this(or6Var, i2 != 0 ? ge2Var : list, (i & 4) != 0 ? ge2Var : list2, bt.Y, new c53(0.0f, 8191, false), j80.Y, 0.5f, new dd6(0.0f, 0.0f, 0.0f, null, 2047), new wy4(), ge2Var, ge2Var, im2.Y, 92, null, new lm5());
    }
}
