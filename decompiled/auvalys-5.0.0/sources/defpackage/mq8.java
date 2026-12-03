package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mq8 extends pl5 {
    public final i72 b;

    public mq8(i72 i72Var) {
        this.b = i72Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new nq8(st3.r, this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mq8)) {
            return false;
        }
        mq8 mq8Var = (mq8) obj;
        ak akVar = st3.r;
        return akVar.equals(akVar) && tt3.o0(this.b, mq8Var.b);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        nq8 nq8Var = (nq8) kl5Var;
        ak akVar = st3.r;
        if (!tt3.o0(nq8Var.t0, akVar)) {
            nq8Var.t0 = akVar;
            if (nq8Var.u0) {
                nq8Var.t1();
            }
        }
        nq8Var.s0 = this.b;
    }

    public final int hashCode() {
        int iD = u06.d(1022 * 31, 31, false);
        i72 i72Var = this.b;
        return iD + (i72Var != null ? i72Var.hashCode() : 0);
    }

    public final String toString() {
        return "StylusHoverIconModifierElement(icon=" + st3.r + ", overrideDescendants=false, touchBoundsExpansion=" + this.b + ")";
    }
}
