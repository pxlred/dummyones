package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ez7 implements sc2 {
    public final cp a;
    public final int b;

    public ez7(String str, int i) {
        this.a = new cp(str);
        this.b = i;
    }

    @Override // defpackage.sc2
    public final void a(xc2 xc2Var) {
        String str = this.a.Y;
        int i = xc2Var.d;
        if (i != -1) {
            xc2Var.g(i, xc2Var.e, str);
            if (str.length() > 0) {
                xc2Var.h(i, str.length() + i);
            }
        } else {
            int i2 = xc2Var.b;
            xc2Var.g(i2, xc2Var.c, str);
            if (str.length() > 0) {
                xc2Var.h(i2, str.length() + i2);
            }
        }
        int i3 = xc2Var.b;
        int i4 = xc2Var.c;
        int i5 = i3 == i4 ? i4 : -1;
        int i6 = this.b;
        int iB = v62.B(i6 > 0 ? (i5 + i6) - 1 : (i5 + i6) - str.length(), 0, ((n86) xc2Var.f).e());
        xc2Var.i(iB, iB);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ez7)) {
            return false;
        }
        ez7 ez7Var = (ez7) obj;
        return tt3.o0(this.a.Y, ez7Var.a.Y) && this.b == ez7Var.b;
    }

    public final int hashCode() {
        return (this.a.Y.hashCode() * 31) + this.b;
    }

    public final String toString() {
        return "SetComposingTextCommand(text='" + this.a.Y + "', newCursorPosition=" + this.b + ")";
    }
}
