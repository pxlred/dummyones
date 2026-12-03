package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ko5 implements b85 {
    public final jo5 a;

    public ko5(jo5 jo5Var) {
        this.a = jo5Var;
    }

    @Override // defpackage.b85
    public final int a(kt3 kt3Var, List list, int i) {
        return this.a.a(kt3Var, m52.t(kt3Var), i);
    }

    @Override // defpackage.b85
    public final c85 b(e85 e85Var, List list, long j) {
        return this.a.b(e85Var, m52.t(e85Var), j);
    }

    @Override // defpackage.b85
    public final int c(kt3 kt3Var, List list, int i) {
        return this.a.c(kt3Var, m52.t(kt3Var), i);
    }

    @Override // defpackage.b85
    public final int d(kt3 kt3Var, List list, int i) {
        return this.a.d(kt3Var, m52.t(kt3Var), i);
    }

    @Override // defpackage.b85
    public final int e(kt3 kt3Var, List list, int i) {
        return this.a.e(kt3Var, m52.t(kt3Var), i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ko5) && tt3.o0(this.a, ((ko5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "MultiContentMeasurePolicyImpl(measurePolicy=" + this.a + ")";
    }
}
