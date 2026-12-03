package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fj0 {
    public final LinkedHashSet a;
    public final ArrayList b;
    public final ArrayList c;
    public final ArrayList d;
    public final ArrayList e;
    public final eo8 f;
    public final jl9 g;
    public final HashMap h;
    public final go8 i;
    public final go8 j;

    public fj0(LinkedHashSet linkedHashSet, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, eo8 eo8Var, jl9 jl9Var, HashMap map, go8 go8Var, go8 go8Var2) {
        go8Var.getClass();
        this.a = linkedHashSet;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = arrayList3;
        this.e = arrayList4;
        this.f = eo8Var;
        this.g = jl9Var;
        this.h = map;
        this.i = go8Var;
        this.j = go8Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fj0)) {
            return false;
        }
        fj0 fj0Var = (fj0) obj;
        return this.a.equals(fj0Var.a) && this.b.equals(fj0Var.b) && this.c.equals(fj0Var.c) && this.d.equals(fj0Var.d) && this.e.equals(fj0Var.e) && tt3.o0(this.f, fj0Var.f) && tt3.o0(this.g, fj0Var.g) && this.h.equals(fj0Var.h) && tt3.o0(this.i, fj0Var.i) && tt3.o0(this.j, fj0Var.j);
    }

    public final int hashCode() {
        int iB = um2.b(this.e, um2.b(this.d, um2.b(this.c, um2.b(this.b, this.a.hashCode() * 31, 31), 31), 31), 31);
        eo8 eo8Var = this.f;
        int iHashCode = (iB + (eo8Var == null ? 0 : eo8Var.hashCode())) * 31;
        jl9 jl9Var = this.g;
        int iHashCode2 = (this.i.hashCode() + ((this.h.hashCode() + ((iHashCode + (jl9Var == null ? 0 : jl9Var.hashCode())) * 31)) * 31)) * 31;
        go8 go8Var = this.j;
        return iHashCode2 + (go8Var != null ? go8Var.hashCode() : 0);
    }

    public final String toString() {
        return "CalculatedUseCaseInfo(appUseCases=" + this.a + ", cameraUseCases=" + this.b + ", cameraUseCasesToAttach=" + this.c + ", cameraUseCasesToKeep=" + this.d + ", cameraUseCasesToDetach=" + this.e + ", streamSharing=" + this.f + ", placeholderForExtensions=" + this.g + ", useCaseConfigs=" + this.h + ", primaryStreamSpecResult=" + this.i + ", secondaryStreamSpecResult=" + this.j + ")";
    }
}
