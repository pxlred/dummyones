package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bw2 implements zv2 {
    public final ii a;
    public final ji b;
    public final ka4 c;
    public final gw2 d;
    public final cj4 e;
    public final x41 f;

    public bw2(ii iiVar, ji jiVar) {
        ka4 ka4Var = cw2.a;
        gw2 gw2Var = new gw2(cw2.b);
        cj4 cj4Var = new cj4((byte) 21);
        this.a = iiVar;
        this.b = jiVar;
        this.c = ka4Var;
        this.d = gw2Var;
        this.e = cj4Var;
        this.f = new x41((Object) this, (byte) 18);
    }

    public final qh9 a(nh9 nh9Var) {
        ka4 ka4Var = this.c;
        jr2 jr2Var = new jr2(this, nh9Var, (byte) 3);
        synchronized (((jm8) ka4Var.Y)) {
            qh9 qh9Var = (qh9) ((l78) ka4Var.Z).d(nh9Var);
            if (qh9Var != null) {
                if (qh9Var.c()) {
                    return qh9Var;
                }
            }
            try {
                qh9 qh9Var2 = (qh9) jr2Var.b(new rm8((Object) ka4Var, (Object) nh9Var, (byte) 22));
                synchronized (((jm8) ka4Var.Y)) {
                    if (((l78) ka4Var.Z).d(nh9Var) == null && qh9Var2.c()) {
                        ((l78) ka4Var.Z).f(nh9Var, qh9Var2);
                    }
                }
                return qh9Var2;
            } catch (Exception e) {
                throw new IllegalStateException("Could not load font", e);
            }
        }
    }

    public final qh9 b(aw2 aw2Var, ax2 ax2Var, int i, int i2) {
        int i3 = this.b.X;
        return a(new nh9(aw2Var, (i3 == 0 || i3 == Integer.MAX_VALUE) ? ax2Var : new ax2(v62.B(ax2Var.X + i3, 1, 1000)), i, i2, null));
    }
}
