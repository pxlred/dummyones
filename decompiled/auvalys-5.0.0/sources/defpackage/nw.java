package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nw implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ nw(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
        this.i0 = obj4;
    }

    @Override // defpackage.f13
    public final Object a() {
        switch (this.X) {
            case 0:
                oc9 oc9Var = (oc9) this.Y;
                boolean zO0 = tt3.o0(oc9Var.a, (String) this.Z);
                wp7 wp7Var = (wp7) this.h0;
                if (zO0) {
                    wp7Var.b.u();
                } else {
                    wp7Var.c.a.l(oc9Var, (List) this.i0);
                }
                break;
            case 1:
                ms4 ms4Var = (ms4) this.Z;
                js4 js4Var = (js4) this.Y;
                if (tt3.o0(js4Var != null ? js4Var.a : null, ms4Var.a)) {
                    ((f13) this.h0).a();
                } else {
                    ((h13) this.i0).b(ms4Var);
                }
                break;
            default:
                h13 h13Var = (h13) this.Y;
                if (h13Var != null) {
                    h13Var.b((rk4) this.Z);
                } else {
                    xb8 xb8Var = (xb8) this.h0;
                    bh5 bh5Var = (bh5) ((h13) this.i0).b((rk4) this.Z);
                    bh5Var.getClass();
                    oc9 oc9VarD0 = n72.d0(xb8Var);
                    u02.G0 = new g76(oc9VarD0, bh5Var);
                    b14.c(oc9VarD0);
                }
                break;
        }
        return dj9.a;
    }
}
