package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dk3 {
    public final Context a;
    public final wk3 b = wk3.o;
    public sw8 c = null;
    public sw8 d = null;
    public zd1 e = null;
    public final hn2 f = new hn2();

    public dk3(Context context) {
        this.a = context.getApplicationContext();
    }

    public final p77 a() {
        in2 in2Var = new in2(s55.R(this.f.a));
        wk3 wk3Var = this.b;
        wk3 wk3Var2 = new wk3(wk3Var.a, wk3Var.b, wk3Var.c, wk3Var.d, wk3Var.e, wk3Var.f, wk3Var.g, wk3Var.h, wk3Var.i, wk3Var.j, wk3Var.k, wk3Var.l, wk3Var.m, in2Var);
        sw8 sw8Var = new sw8(new dh2((byte) 24));
        sw8 sw8Var2 = this.c;
        if (sw8Var2 == null) {
            sw8Var2 = new sw8(new il1(this, (byte) 11));
        }
        sw8 sw8Var3 = this.d;
        if (sw8Var3 == null) {
            sw8Var3 = new sw8(new dh2((byte) 25));
        }
        zd1 zd1Var = this.e;
        if (zd1Var == null) {
            ge2 ge2Var = ge2.X;
            zd1Var = new zd1(ge2Var, ge2Var, ge2Var, ge2Var, ge2Var);
        }
        return new p77(new m77(this.a, wk3Var2, sw8Var, sw8Var2, sw8Var3, zd1Var));
    }
}
