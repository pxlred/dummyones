package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tq4 implements f13 {
    public final /* synthetic */ boolean X;
    public final /* synthetic */ mt4 Y;
    public final /* synthetic */ th6 Z;
    public final /* synthetic */ t98 h0;
    public final /* synthetic */ Context i0;

    public tq4(boolean z, mt4 mt4Var, th6 th6Var, t98 t98Var, Context context) {
        this.X = z;
        this.Y = mt4Var;
        this.Z = th6Var;
        this.h0 = t98Var;
        this.i0 = context;
    }

    @Override // defpackage.f13
    public final Object a() {
        if (!this.X) {
            c30 c30Var = uq4.a;
            bq bqVar = lq4.a;
            Integer numD = lq4.d();
            if (numD != null && numD.intValue() == 0) {
                e86 e86Var = jb9.a;
                jb9.b(uq4.f(((kp4) ln4.m.getValue()).a, this.i0), null);
            } else {
                mt4 mt4Var = this.Y;
                if (!lq4.a(r55.Y(mt4Var), false)) {
                    this.Z.a(r55.Y(i52.c0(mt4Var)));
                    lq4.s();
                }
                this.h0.put(mt4Var.a, Boolean.TRUE);
            }
        }
        return dj9.a;
    }
}
