package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nz6 implements sf5 {
    public final yr1 a;
    public final dp5 b;
    public final eq c;
    public ww1 d;
    public jx2 e;

    public nz6(yr1 yr1Var, gn2 gn2Var) {
        dp5 dp5Var = new dp5(gn2Var, (byte) 2);
        eq eqVar = new eq((byte) 19);
        ww1 ww1Var = new ww1();
        this.a = yr1Var;
        this.b = dp5Var;
        this.c = eqVar;
        this.d = ww1Var;
    }

    @Override // defpackage.sf5
    public final sf5 e(ww1 ww1Var) {
        w02.F("MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.", ww1Var);
        this.d = ww1Var;
        return this;
    }

    @Override // defpackage.sf5
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final oz6 c(fc5 fc5Var) {
        ia2 ia2Var;
        fc5Var.b.getClass();
        yr1 yr1Var = this.a;
        dp5 dp5Var = this.b;
        eq eqVar = this.c;
        fc5Var.b.getClass();
        yb5 yb5Var = fc5Var.b.c;
        if (yb5Var == null) {
            ia2Var = ia2.a;
        } else {
            synchronized (eqVar.Y) {
                try {
                    if (!yb5Var.equals((yb5) eqVar.Z)) {
                        eqVar.Z = yb5Var;
                        eqVar.h0 = eq.r(yb5Var);
                    }
                    ia2Var = (nv1) eqVar.h0;
                    ia2Var.getClass();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return new oz6(fc5Var, yr1Var, dp5Var, ia2Var, this.d, this.e);
    }
}
