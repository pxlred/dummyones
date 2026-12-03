package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qu2 implements ks2 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ArrayList Y;
    public final /* synthetic */ zq5 Z;

    public /* synthetic */ qu2(ArrayList arrayList, zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = arrayList;
        this.Z = zq5Var;
    }

    @Override // defpackage.ks2
    public final Object h(Object obj, ek1 ek1Var) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.Z;
        ArrayList arrayList = this.Y;
        switch (b) {
            case 0:
                ws3 ws3Var = (ws3) obj;
                if (ws3Var instanceof nu2) {
                    arrayList.add(ws3Var);
                } else if (ws3Var instanceof ou2) {
                    arrayList.remove(((ou2) ws3Var).a);
                }
                zq5Var.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
            default:
                ws3 ws3Var2 = (ws3) obj;
                if (ws3Var2 instanceof gv6) {
                    arrayList.add(ws3Var2);
                } else if (ws3Var2 instanceof hv6) {
                    arrayList.remove(((hv6) ws3Var2).a);
                } else if (ws3Var2 instanceof fv6) {
                    arrayList.remove(((fv6) ws3Var2).a);
                }
                zq5Var.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
        }
        return dj9Var;
    }
}
