package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w74 implements c85 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ h13 d;
    public final /* synthetic */ x74 e;
    public final /* synthetic */ c84 f;
    public final /* synthetic */ h13 g;

    public w74(int i, int i2, Map map, h13 h13Var, x74 x74Var, c84 c84Var, h13 h13Var2) {
        this.a = i;
        this.b = i2;
        this.c = map;
        this.d = h13Var;
        this.e = x74Var;
        this.f = c84Var;
        this.g = h13Var2;
    }

    @Override // defpackage.c85
    public final int a() {
        return this.b;
    }

    @Override // defpackage.c85
    public final int b() {
        return this.a;
    }

    @Override // defpackage.c85
    public final void c() {
        kq3 kq3Var;
        p74 p74Var = this.f.X;
        boolean zY0 = this.e.y0();
        h13 h13Var = this.g;
        if (!zY0 || (kq3Var = ((lq3) p74Var.J0.d).h1) == null) {
            h13Var.b(((lq3) p74Var.J0.d).t0);
        } else {
            h13Var.b(kq3Var.t0);
        }
    }

    @Override // defpackage.c85
    public final Map d() {
        return this.c;
    }

    @Override // defpackage.c85
    public final h13 g() {
        return this.d;
    }
}
