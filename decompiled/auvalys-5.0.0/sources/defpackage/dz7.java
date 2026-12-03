package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dz7 implements sc2 {
    public final int a;
    public final int b;

    public dz7(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.sc2
    public final void a(xc2 xc2Var) {
        boolean z = xc2Var.d != -1;
        n86 n86Var = (n86) xc2Var.f;
        if (z) {
            xc2Var.d = -1;
            xc2Var.e = -1;
        }
        int iB = v62.B(this.a, 0, n86Var.e());
        int iB2 = v62.B(this.b, 0, n86Var.e());
        if (iB != iB2) {
            if (iB < iB2) {
                xc2Var.h(iB, iB2);
            } else {
                xc2Var.h(iB2, iB);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dz7)) {
            return false;
        }
        dz7 dz7Var = (dz7) obj;
        return this.a == dz7Var.a && this.b == dz7Var.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        return wl1.l("SetComposingRegionCommand(start=", this.a, ", end=", this.b, ")");
    }
}
