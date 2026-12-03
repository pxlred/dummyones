package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i08 extends pl5 {
    public final float b;
    public final p08 c;
    public final boolean d;
    public final long e;
    public final long f;

    public i08(float f, p08 p08Var, boolean z, long j, long j2) {
        this.b = f;
        this.c = p08Var;
        this.d = z;
        this.e = j;
        this.f = j2;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new cd0(new gs7((Object) this, (byte) 5));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i08)) {
            return false;
        }
        i08 i08Var = (i08) obj;
        return d72.b(this.b, i08Var.b) && tt3.o0(this.c, i08Var.c) && this.d == i08Var.d && di9.a(this.e, i08Var.e) && di9.a(this.f, i08Var.f);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        yv5 yv5Var;
        cd0 cd0Var = (cd0) kl5Var;
        gs7 gs7Var = new gs7((Object) this, (byte) 5);
        cd0Var.s0 = gs7Var;
        if (cd0Var.X.r0 && (yv5Var = eh9.x0(cd0Var, 2).z0) != null) {
            yv5Var.a2(gs7Var, true);
        }
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + wl1.c(this.e, u06.d((this.c.hashCode() + (Float.hashCode(this.b) * 31)) * 31, 31, this.d), 31);
    }

    public final String toString() {
        String strC = d72.c(this.b);
        String strI = p81.i(this.e);
        String strI2 = p81.i(this.f);
        StringBuilder sb = new StringBuilder("ShadowGraphicsLayerElement(elevation=");
        sb.append(strC);
        sb.append(", shape=");
        sb.append(this.c);
        sb.append(", clip=");
        sb.append(this.d);
        sb.append(", ambientColor=");
        sb.append(strI);
        sb.append(", spotColor=");
        return u06.s(sb, strI2, ")");
    }
}
