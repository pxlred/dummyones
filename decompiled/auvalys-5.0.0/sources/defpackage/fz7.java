package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fz7 implements sc2 {
    public final int a;
    public final int b;

    public fz7(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.sc2
    public final void a(xc2 xc2Var) {
        int iB = v62.B(this.a, 0, ((n86) xc2Var.f).e());
        int iB2 = v62.B(this.b, 0, ((n86) xc2Var.f).e());
        if (iB < iB2) {
            xc2Var.i(iB, iB2);
        } else {
            xc2Var.i(iB2, iB);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fz7)) {
            return false;
        }
        fz7 fz7Var = (fz7) obj;
        return this.a == fz7Var.a && this.b == fz7Var.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        return wl1.l("SetSelectionCommand(start=", this.a, ", end=", this.b, ")");
    }
}
