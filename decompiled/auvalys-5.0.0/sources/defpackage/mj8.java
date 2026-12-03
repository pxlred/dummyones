package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mj8 {
    public final wa a;
    public final xa b;
    public final v70 c;
    public final pr2 d;
    public final List e;
    public final List f;
    public final List g;
    public final Boolean h;
    public final Boolean i;
    public final Boolean j;

    public mj8(wa waVar, xa xaVar, v70 v70Var, ah ahVar, pr2 pr2Var, List list, List list2, List list3, Boolean bool, Boolean bool2, Boolean bool3) {
        this.a = waVar;
        this.b = xaVar;
        this.c = v70Var;
        this.d = pr2Var;
        this.e = list;
        this.f = list2;
        this.g = list3;
        this.h = bool;
        this.i = bool2;
        this.j = bool3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mj8)) {
            return false;
        }
        mj8 mj8Var = (mj8) obj;
        return tt3.o0(this.a, mj8Var.a) && tt3.o0(this.b, mj8Var.b) && tt3.o0(this.c, mj8Var.c) && tt3.o0(null, null) && tt3.o0(this.d, mj8Var.d) && tt3.o0(this.e, mj8Var.e) && tt3.o0(this.f, mj8Var.f) && tt3.o0(this.g, mj8Var.g) && tt3.o0(this.h, mj8Var.h) && tt3.o0(this.i, mj8Var.i) && tt3.o0(this.j, mj8Var.j);
    }

    public final int hashCode() {
        wa waVar = this.a;
        int iHashCode = (waVar == null ? 0 : Integer.hashCode(waVar.a)) * 31;
        xa xaVar = this.b;
        int iHashCode2 = (iHashCode + (xaVar == null ? 0 : Integer.hashCode(xaVar.a))) * 31;
        v70 v70Var = this.c;
        int iHashCode3 = (((iHashCode2 + (v70Var == null ? 0 : Integer.hashCode(v70Var.a))) * 31) + 0) * 31;
        pr2 pr2Var = this.d;
        int iHashCode4 = (iHashCode3 + (pr2Var == null ? 0 : Integer.hashCode(pr2Var.a))) * 31;
        List list = this.e;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.f;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List list3 = this.g;
        int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Boolean bool = this.h;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.i;
        int iHashCode9 = (iHashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.j;
        return iHashCode9 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        return "State3A(aeMode=" + this.a + ", afMode=" + this.b + ", awbMode=" + this.c + ", controlMode=" + ((Object) null) + ", flashMode=" + this.d + ", aeRegions=" + this.e + ", afRegions=" + this.f + ", awbRegions=" + this.g + ", aeLock=" + this.h + ", afLock=" + this.i + ", awbLock=" + this.j + ")";
    }
}
