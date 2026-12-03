package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w37 implements f13 {
    public final /* synthetic */ boolean X;
    public final /* synthetic */ s27 Y;
    public final /* synthetic */ th6 Z;
    public final /* synthetic */ zq5 h0;

    public w37(boolean z, s27 s27Var, th6 th6Var, zq5 zq5Var) {
        this.X = z;
        this.Y = s27Var;
        this.Z = th6Var;
        this.h0 = zq5Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        boolean z = this.X;
        s27 s27Var = this.Y;
        if (z) {
            rb2 rb2Var = o47.a;
            zq5 zq5Var = this.h0;
            Set set = (Set) zq5Var.getValue();
            int i = s27Var.a;
            zq5Var.setValue(set.contains(Integer.valueOf(i)) ? kz7.n0((Set) zq5Var.getValue(), Integer.valueOf(i)) : kz7.t0((Set) zq5Var.getValue(), Integer.valueOf(i)));
        } else {
            int i2 = s27Var.a;
            th6 th6Var = this.Z;
            if (i2 == th6Var.l.h()) {
                th6Var.u();
            } else {
                th6Var.v(4000L, new hg(s27Var.a, (byte) 9));
            }
        }
        return dj9.a;
    }
}
