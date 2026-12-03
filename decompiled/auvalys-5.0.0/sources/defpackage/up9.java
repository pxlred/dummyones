package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class up9 implements f74 {
    public final t59 b;
    public final int c;
    public final wd9 d;
    public final f13 e;

    public up9(t59 t59Var, int i, wd9 wd9Var, f13 f13Var) {
        this.b = t59Var;
        this.c = i;
        this.d = wd9Var;
        this.e = f13Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof up9) {
            up9 up9Var = (up9) obj;
            if (this.b == up9Var.b && this.c == up9Var.c && this.d.equals(up9Var.d) && tt3.o0(this.e, up9Var.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + fo0.d(this.c, this.b.hashCode() * 31, 31)) * 31);
    }

    @Override // defpackage.f74
    public final c85 j(e85 e85Var, x75 x75Var, long j) {
        ud6 ud6VarS = x75Var.S(qi1.a(0, 0, 0, Integer.MAX_VALUE, 7, j));
        int iMin = Math.min(ud6VarS.Y, qi1.g(j));
        return e85Var.c0(ud6VarS.X, iMin, he2.X, new yl2(this, ud6VarS, iMin, (byte) 8));
    }

    public final String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.b + ", cursorOffset=" + this.c + ", transformedText=" + this.d + ", textLayoutResultProvider=" + this.e + ")";
    }
}
