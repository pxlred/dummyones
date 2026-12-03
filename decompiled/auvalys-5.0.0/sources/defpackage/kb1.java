package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kb1 implements sc2 {
    public final cp a;
    public final int b;

    public kb1(String str, int i) {
        this(new cp(str), i);
    }

    @Override // defpackage.sc2
    public final void a(xc2 xc2Var) {
        int i = xc2Var.d;
        cp cpVar = this.a;
        if (i != -1) {
            xc2Var.g(i, xc2Var.e, cpVar.Y);
        } else {
            xc2Var.g(xc2Var.b, xc2Var.c, cpVar.Y);
        }
        int i2 = xc2Var.b;
        int i3 = xc2Var.c;
        int i4 = i2 == i3 ? i3 : -1;
        int i5 = this.b;
        int iB = v62.B(i5 > 0 ? (i4 + i5) - 1 : (i4 + i5) - cpVar.Y.length(), 0, ((n86) xc2Var.f).e());
        xc2Var.i(iB, iB);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kb1)) {
            return false;
        }
        kb1 kb1Var = (kb1) obj;
        return tt3.o0(this.a.Y, kb1Var.a.Y) && this.b == kb1Var.b;
    }

    public final int hashCode() {
        return (this.a.Y.hashCode() * 31) + this.b;
    }

    public final String toString() {
        return "CommitTextCommand(text='" + this.a.Y + "', newCursorPosition=" + this.b + ")";
    }

    public kb1(cp cpVar, int i) {
        this.a = cpVar;
        this.b = i;
    }
}
