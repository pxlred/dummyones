package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class w63 extends pl5 {
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final long g;
    public final p08 h;
    public final boolean i;
    public final int j;
    public final t64 k;

    public w63(float f, float f2, float f3, float f4, float f5, long j, p08 p08Var, boolean z, int i, t64 t64Var) {
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = f5;
        this.g = j;
        this.h = p08Var;
        this.i = z;
        this.j = i;
        this.k = t64Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        f58 f58Var = new f58();
        f58Var.s0 = this.b;
        f58Var.t0 = this.c;
        f58Var.u0 = this.d;
        f58Var.v0 = this.e;
        f58Var.w0 = this.f;
        f58Var.x0 = 8.0f;
        f58Var.y0 = this.g;
        f58Var.z0 = this.h;
        f58Var.A0 = this.i;
        f58Var.B0 = -72057594037927936L;
        f58Var.C0 = -72057594037927936L;
        f58Var.D0 = this.j;
        f58Var.E0 = (byte) 3;
        f58Var.F0 = this.k;
        f58Var.G0 = new gs7((Object) f58Var, (byte) 8);
        return f58Var;
    }

    public final boolean equals(Object obj) {
        boolean zA = di9.a(-72057594037927936L, -72057594037927936L);
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w63)) {
            return false;
        }
        w63 w63Var = (w63) obj;
        return Float.compare(this.b, w63Var.b) == 0 && Float.compare(this.c, w63Var.c) == 0 && Float.compare(this.d, w63Var.d) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.e, w63Var.e) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.f, w63Var.f) == 0 && Float.compare(8.0f, 8.0f) == 0 && qd9.a(this.g, w63Var.g) && tt3.o0(this.h, w63Var.h) && this.i == w63Var.i && zA && zA && this.j == w63Var.j && tt3.o0(this.k, w63Var.k);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        yv5 yv5Var;
        f58 f58Var = (f58) kl5Var;
        f58Var.s0 = this.b;
        f58Var.t0 = this.c;
        f58Var.u0 = this.d;
        f58Var.v0 = this.e;
        f58Var.w0 = this.f;
        f58Var.x0 = 8.0f;
        f58Var.y0 = this.g;
        f58Var.z0 = this.h;
        f58Var.A0 = this.i;
        f58Var.B0 = -72057594037927936L;
        f58Var.C0 = -72057594037927936L;
        f58Var.D0 = this.j;
        f58Var.E0 = (byte) 3;
        f58Var.F0 = this.k;
        gs7 gs7Var = f58Var.G0;
        if (f58Var.X.r0 && (yv5Var = eh9.x0(f58Var, 2).z0) != null) {
            yv5Var.a2(gs7Var, true);
        }
    }

    public final int hashCode() {
        return this.k.hashCode() + fo0.d(3, fo0.d(this.j, wl1.c(-72057594037927936L, wl1.c(-72057594037927936L, u06.d((this.h.hashCode() + wl1.c(this.g, yf9.b(8.0f, yf9.b(this.f, yf9.b(0.0f, yf9.b(0.0f, yf9.b(this.e, yf9.b(0.0f, yf9.b(0.0f, yf9.b(this.d, yf9.b(this.c, Float.hashCode(this.b) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31)) * 31, 961, this.i), 31), 31), 31), 961);
    }

    public final String toString() {
        String strB = qd9.b(this.g);
        String strI = p81.i(-72057594037927936L);
        String strI2 = p81.i(-72057594037927936L);
        String strL = u06.l("CompositingStrategy(value=", this.j, ")");
        String strQ = ah.Q(3);
        StringBuilder sbP = wl1.p("GraphicsLayerElement(scaleX=", this.b, ", scaleY=", this.c, ", alpha=");
        u06.A(sbP, this.d, ", translationX=0.0, translationY=0.0, shadowElevation=", this.e, ", rotationX=0.0, rotationY=0.0, rotationZ=");
        sbP.append(this.f);
        sbP.append(", cameraDistance=8.0, transformOrigin=");
        sbP.append(strB);
        sbP.append(", shape=");
        sbP.append(this.h);
        sbP.append(", clip=");
        sbP.append(this.i);
        sbP.append(", renderEffect=null, ambientShadowColor=");
        um2.v(sbP, strI, ", spotShadowColor=", strI2, ", compositingStrategy=");
        um2.v(sbP, strL, ", blendMode=", strQ, ", colorFilter=null, outsets=");
        sbP.append(this.k);
        sbP.append(")");
        return sbP.toString();
    }
}
