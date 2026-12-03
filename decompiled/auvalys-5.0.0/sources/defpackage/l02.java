package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l02 implements sc2 {
    public final int a;
    public final int b;

    public l02(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (i >= 0 && i2 >= 0) {
            return;
        }
        hq3.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i + " and " + i2 + " respectively.");
    }

    @Override // defpackage.sc2
    public final void a(xc2 xc2Var) {
        int i = xc2Var.c;
        n86 n86Var = (n86) xc2Var.f;
        int i2 = this.b;
        int iE = i + i2;
        if (((i ^ iE) & (i2 ^ iE)) < 0) {
            iE = n86Var.e();
        }
        xc2Var.b(xc2Var.c, Math.min(iE, n86Var.e()));
        int i3 = xc2Var.b;
        int i4 = this.a;
        int i5 = i3 - i4;
        if (((i4 ^ i3) & (i3 ^ i5)) < 0) {
            i5 = 0;
        }
        xc2Var.b(Math.max(0, i5), xc2Var.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l02)) {
            return false;
        }
        l02 l02Var = (l02) obj;
        return this.a == l02Var.a && this.b == l02Var.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        return wl1.l("DeleteSurroundingTextCommand(lengthBeforeCursor=", this.a, ", lengthAfterCursor=", this.b, ")");
    }
}
