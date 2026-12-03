package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g42 extends kl5 implements m92 {
    public ga4 s0;

    @Override // defpackage.m92
    public final void K0(r74 r74Var) {
        lt0 lt0Var = r74Var.X;
        ArrayList arrayList = this.s0.i;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ca4 ca4Var = (ca4) arrayList.get(i);
            v63 v63Var = ca4Var.o;
            if (v63Var != null) {
                long j = ca4Var.m;
                long j2 = v63Var.t;
                float f = ((int) (j >> 32)) - ((int) (j2 >> 32));
                float f2 = ((int) (j & 4294967295L)) - ((int) (4294967295L & j2));
                ((n85) lt0Var.Y.Y).J(f, f2);
                try {
                    a52.y(r74Var, v63Var);
                } finally {
                    ((n85) lt0Var.Y.Y).J(-f, -f2);
                }
            }
        }
        r74Var.d();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g42) && tt3.o0(this.s0, ((g42) obj).s0);
    }

    public final int hashCode() {
        return this.s0.hashCode();
    }

    @Override // defpackage.kl5
    public final void j1() {
        this.s0.j = this;
    }

    @Override // defpackage.kl5
    public final void k1() {
        ga4 ga4Var = this.s0;
        ga4Var.e();
        ga4Var.b = null;
        ga4Var.c = -1;
    }

    public final String toString() {
        return "DisplayingDisappearingItemsNode(animator=" + this.s0 + ")";
    }
}
