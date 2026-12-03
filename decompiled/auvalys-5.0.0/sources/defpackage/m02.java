package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m02 implements sc2 {
    public final int a;
    public final int b;

    public m02(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (i >= 0 && i2 >= 0) {
            return;
        }
        hq3.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i + " and " + i2 + " respectively.");
    }

    @Override // defpackage.sc2
    public final void a(xc2 xc2Var) {
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 < this.a) {
                int i4 = i3 + 1;
                int i5 = xc2Var.b;
                if (i5 <= i4) {
                    i3 = i5;
                    break;
                } else {
                    i3 = (Character.isHighSurrogate(xc2Var.d((i5 - i4) + (-1))) && Character.isLowSurrogate(xc2Var.d(xc2Var.b - i4))) ? i3 + 2 : i4;
                    i2++;
                }
            } else {
                break;
            }
        }
        int iE = 0;
        while (true) {
            if (i >= this.b) {
                break;
            }
            int i6 = iE + 1;
            int i7 = xc2Var.c;
            n86 n86Var = (n86) xc2Var.f;
            if (i7 + i6 >= n86Var.e()) {
                iE = n86Var.e() - xc2Var.c;
                break;
            } else {
                iE = (Character.isHighSurrogate(xc2Var.d((xc2Var.c + i6) + (-1))) && Character.isLowSurrogate(xc2Var.d(xc2Var.c + i6))) ? iE + 2 : i6;
                i++;
            }
        }
        int i8 = xc2Var.c;
        xc2Var.b(i8, iE + i8);
        int i9 = xc2Var.b;
        xc2Var.b(i9 - i3, i9);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m02)) {
            return false;
        }
        m02 m02Var = (m02) obj;
        return this.a == m02Var.a && this.b == m02Var.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        return wl1.l("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=", this.a, ", lengthAfterCursor=", this.b, ")");
    }
}
