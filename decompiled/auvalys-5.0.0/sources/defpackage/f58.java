package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f58 extends kl5 implements h74, ow7 {
    public boolean A0;
    public long B0;
    public long C0;
    public int D0;
    public byte E0;
    public t64 F0;
    public gs7 G0;
    public float s0;
    public float t0;
    public float u0;
    public float v0;
    public float w0;
    public float x0;
    public long y0;
    public p08 z0;

    @Override // defpackage.ow7
    public final void Z0(ww7 ww7Var) {
        if (this.A0) {
            uw7.n(ww7Var, this.z0);
        }
    }

    @Override // defpackage.kl5
    public final boolean g1() {
        return false;
    }

    @Override // defpackage.h74
    public final c85 j(e85 e85Var, x75 x75Var, long j) {
        ud6 ud6VarS = x75Var.S(j);
        return e85Var.c0(ud6VarS.X, ud6VarS.Y, he2.X, new y97(ud6VarS, this, (byte) 23));
    }

    public final String toString() {
        float f = this.s0;
        float f2 = this.t0;
        float f3 = this.u0;
        float f4 = this.v0;
        float f5 = this.w0;
        float f6 = this.x0;
        String strB = qd9.b(this.y0);
        p08 p08Var = this.z0;
        boolean z = this.A0;
        String strI = p81.i(this.B0);
        String strI2 = p81.i(this.C0);
        String strL = u06.l("CompositingStrategy(value=", this.D0, ")");
        String strQ = ah.Q(this.E0);
        t64 t64Var = this.F0;
        StringBuilder sbP = wl1.p("SimpleGraphicsLayerModifier(scaleX=", f, ", scaleY=", f2, ", alpha = ");
        u06.A(sbP, f3, ", translationX=0.0, translationY=0.0, shadowElevation=", f4, ", rotationX=0.0, rotationY=0.0, rotationZ=");
        u06.A(sbP, f5, ", cameraDistance=", f6, ", transformOrigin=");
        sbP.append(strB);
        sbP.append(", shape=");
        sbP.append(p08Var);
        sbP.append(", clip=");
        sbP.append(z);
        sbP.append(", renderEffect=null, ambientShadowColor=");
        sbP.append(strI);
        sbP.append(", spotShadowColor=");
        um2.v(sbP, strI2, ", compositingStrategy=", strL, ", blendMode=");
        sbP.append(strQ);
        sbP.append(", colorFilter=nulloutsets=");
        sbP.append(t64Var);
        sbP.append(")");
        return sbP.toString();
    }

    @Override // defpackage.ow7
    public final boolean y() {
        return false;
    }
}
