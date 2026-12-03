package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m31 extends pl5 {
    public final xe b;
    public final boolean c;
    public final int d;
    public final qo e;

    public m31(xe xeVar, boolean z, int i, hq2 hq2Var) {
        this.b = xeVar;
        this.c = z;
        this.d = i;
        this.e = hq2Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new q31(this.b, this.c, this.d, this.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m31)) {
            return false;
        }
        m31 m31Var = (m31) obj;
        return tt3.o0(this.b, m31Var.b) && this.c == m31Var.c && this.d == m31Var.d && tt3.o0(this.e, m31Var.e);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        q31 q31Var = (q31) kl5Var;
        xe xeVar = this.b;
        q31Var.u0 = xeVar;
        q31Var.v0 = this.c;
        qo qoVar = this.e;
        q31Var.x0 = qoVar;
        int i = q31Var.w0;
        int i2 = this.d;
        if (i == i2) {
            return;
        }
        q31Var.w0 = i2;
        rr5.Y(q31Var.f1(), null, null, new k0(xeVar, qoVar, null, (byte) 27), 3);
    }

    public final int hashCode() {
        return this.e.hashCode() + fo0.d(this.d, u06.d(this.b.hashCode() * 31, 31, this.c), 31);
    }

    public final String toString() {
        int i = this.d;
        return "ClockDialModifier(state=" + this.b + ", autoSwitchToMinute=" + this.c + ", selection=" + (i == 0 ? "Hour" : i == 1 ? "Minute" : "") + ", animationSpec=" + this.e + ")";
    }
}
