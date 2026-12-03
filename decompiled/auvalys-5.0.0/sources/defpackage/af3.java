package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class af3 implements f74 {
    public final t59 b;
    public final int c;
    public final wd9 d;
    public final f13 e;

    public af3(t59 t59Var, int i, wd9 wd9Var, f13 f13Var) {
        this.b = t59Var;
        this.c = i;
        this.d = wd9Var;
        this.e = f13Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof af3) {
            af3 af3Var = (af3) obj;
            if (this.b == af3Var.b && this.c == af3Var.c && this.d.equals(af3Var.d) && tt3.o0(this.e, af3Var.e)) {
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
        long j2;
        if (x75Var.P(qi1.g(j)) < qi1.h(j)) {
            j2 = j;
        } else {
            j2 = j;
            j = qi1.a(0, Integer.MAX_VALUE, 0, 0, 13, j2);
        }
        ud6 ud6VarS = x75Var.S(j);
        int iMin = Math.min(ud6VarS.X, qi1.h(j2));
        return e85Var.c0(iMin, ud6VarS.Y, he2.X, new h12((byte) 1, iMin, this, e85Var, ud6VarS));
    }

    public final String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.b + ", cursorOffset=" + this.c + ", transformedText=" + this.d + ", textLayoutResultProvider=" + this.e + ")";
    }
}
