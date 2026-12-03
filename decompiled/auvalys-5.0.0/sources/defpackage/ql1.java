package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ql1 extends pl5 {
    public final wd9 b;
    public final h69 c;
    public final rc4 d;
    public final boolean e;
    public final boolean f;
    public final gy5 g;
    public final b69 h;
    public final ol3 i;
    public final kv2 j;

    public ql1(wd9 wd9Var, h69 h69Var, rc4 rc4Var, boolean z, boolean z2, gy5 gy5Var, b69 b69Var, ol3 ol3Var, kv2 kv2Var) {
        this.b = wd9Var;
        this.c = h69Var;
        this.d = rc4Var;
        this.e = z;
        this.f = z2;
        this.g = gy5Var;
        this.h = b69Var;
        this.i = ol3Var;
        this.j = kv2Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        tl1 tl1Var = new tl1();
        tl1Var.u0 = this.b;
        tl1Var.v0 = this.c;
        tl1Var.w0 = this.d;
        tl1Var.x0 = this.e;
        tl1Var.y0 = this.f;
        tl1Var.z0 = this.g;
        b69 b69Var = this.h;
        tl1Var.A0 = b69Var;
        tl1Var.B0 = this.i;
        tl1Var.C0 = this.j;
        b69Var.f = new rl1(tl1Var, (byte) 4);
        return tl1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ql1) {
            ql1 ql1Var = (ql1) obj;
            if (this.b.equals(ql1Var.b) && tt3.o0(this.c, ql1Var.c) && this.d == ql1Var.d && this.e == ql1Var.e && this.f == ql1Var.f && this.g.equals(ql1Var.g) && this.h == ql1Var.h && tt3.o0(this.i, ql1Var.i) && tt3.o0(this.j, ql1Var.j)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        tl1 tl1Var = (tl1) kl5Var;
        boolean z = tl1Var.y0;
        byte b = 0;
        boolean z2 = z && !tl1Var.x0;
        ol3 ol3Var = tl1Var.B0;
        b69 b69Var = tl1Var.A0;
        boolean z3 = this.e;
        boolean z4 = this.f;
        boolean z5 = z4 && !z3;
        tl1Var.u0 = this.b;
        h69 h69Var = this.c;
        tl1Var.v0 = h69Var;
        tl1Var.w0 = this.d;
        tl1Var.x0 = z3;
        tl1Var.y0 = z4;
        tl1Var.z0 = this.g;
        b69 b69Var2 = this.h;
        tl1Var.A0 = b69Var2;
        ol3 ol3Var2 = this.i;
        tl1Var.B0 = ol3Var2;
        tl1Var.C0 = this.j;
        if (z4 != z || z5 != z2 || !tt3.o0(ol3Var2, ol3Var) || !q79.c(h69Var.b)) {
            y32.L(tl1Var);
        }
        if (b69Var2 != b69Var) {
            b69Var2.f = new rl1(tl1Var, b);
        }
    }

    public final int hashCode() {
        return this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + u06.d(u06.d(u06.d((this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31, 31, this.e), 31, this.f), 31, false)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CoreTextFieldSemanticsModifier(transformedText=" + this.b + ", value=" + this.c + ", state=" + this.d + ", readOnly=" + this.e + ", enabled=" + this.f + ", isPassword=false, offsetMapping=" + this.g + ", manager=" + this.h + ", imeOptions=" + this.i + ", focusRequester=" + this.j + ")";
    }
}
