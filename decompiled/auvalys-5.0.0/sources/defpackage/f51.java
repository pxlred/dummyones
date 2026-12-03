package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class f51 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ g51 Y;
    public final /* synthetic */ List Z;

    public /* synthetic */ f51(g51 g51Var, List list, byte b) {
        this.X = b;
        this.Y = g51Var;
        this.Z = list;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        List list = this.Z;
        g51 g51Var = this.Y;
        pm7 pm7Var = (pm7) obj;
        switch (b) {
            case 0:
                pm7Var.getClass();
                g51Var.c.e0(pm7Var, list);
                break;
            default:
                pm7Var.getClass();
                g51Var.b.e0(pm7Var, list);
                break;
        }
        return dj9Var;
    }
}
