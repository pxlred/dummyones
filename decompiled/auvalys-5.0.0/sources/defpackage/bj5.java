package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class bj5 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ej5 Y;
    public final /* synthetic */ List Z;

    public /* synthetic */ bj5(ej5 ej5Var, List list, byte b) {
        this.X = b;
        this.Y = ej5Var;
        this.Z = list;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        List list = this.Z;
        ej5 ej5Var = this.Y;
        pm7 pm7Var = (pm7) obj;
        switch (b) {
            case 0:
                pm7Var.getClass();
                return ej5Var.b.h0(pm7Var, list);
            case 1:
                pm7Var.getClass();
                ej5Var.e.e0(pm7Var, list);
                return dj9Var;
            case 2:
                pm7Var.getClass();
                ej5Var.h.e0(pm7Var, list);
                return dj9Var;
            case 3:
                pm7Var.getClass();
                return ej5Var.g.h0(pm7Var, list);
            case 4:
                pm7Var.getClass();
                return ej5Var.c.h0(pm7Var, list);
            default:
                pm7Var.getClass();
                ej5Var.i.T(pm7Var, list);
                return dj9Var;
        }
    }
}
