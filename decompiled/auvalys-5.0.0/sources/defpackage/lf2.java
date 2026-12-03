package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lf2 {
    public final kn2 a;
    public final i78 b;
    public final pv0 c;
    public final bp7 d;
    public final dp9 e;
    public final boolean f;
    public final Map g;

    public /* synthetic */ lf2(kn2 kn2Var, i78 i78Var, pv0 pv0Var, bp7 bp7Var, dp9 dp9Var, LinkedHashMap linkedHashMap, int i) {
        this((i & 1) != 0 ? null : kn2Var, (i & 2) != 0 ? null : i78Var, (i & 4) != 0 ? null : pv0Var, (i & 8) != 0 ? null : bp7Var, (i & 16) != 0 ? null : dp9Var, (i & 32) == 0, (i & 64) != 0 ? he2.X : linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lf2)) {
            return false;
        }
        lf2 lf2Var = (lf2) obj;
        return tt3.o0(this.a, lf2Var.a) && tt3.o0(this.b, lf2Var.b) && tt3.o0(this.c, lf2Var.c) && tt3.o0(this.d, lf2Var.d) && tt3.o0(this.e, lf2Var.e) && this.f == lf2Var.f && tt3.o0(this.g, lf2Var.g);
    }

    public final int hashCode() {
        kn2 kn2Var = this.a;
        int iHashCode = (kn2Var != null ? kn2Var.hashCode() : 0) * 31;
        i78 i78Var = this.b;
        int iHashCode2 = (iHashCode + (i78Var != null ? i78Var.hashCode() : 0)) * 31;
        pv0 pv0Var = this.c;
        int iHashCode3 = (iHashCode2 + (pv0Var != null ? pv0Var.hashCode() : 0)) * 31;
        bp7 bp7Var = this.d;
        int iHashCode4 = (iHashCode3 + (bp7Var != null ? bp7Var.hashCode() : 0)) * 31;
        dp9 dp9Var = this.e;
        return this.g.hashCode() + u06.d((iHashCode4 + (dp9Var != null ? dp9Var.hashCode() : 0)) * 31, 31, this.f);
    }

    public final String toString() {
        return "EnterExitTransitionConfig(fade=" + this.a + ", slide=" + this.b + ", changeSize=" + this.c + ", scale=" + this.d + ", veil=" + this.e + ", hold=" + this.f + ", effectsMap=" + this.g + ")";
    }

    public lf2(kn2 kn2Var, i78 i78Var, pv0 pv0Var, bp7 bp7Var, dp9 dp9Var, boolean z, Map map) {
        this.a = kn2Var;
        this.b = i78Var;
        this.c = pv0Var;
        this.d = bp7Var;
        this.e = dp9Var;
        this.f = z;
        this.g = map;
    }
}
