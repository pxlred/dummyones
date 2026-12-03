package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class cj5 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ej5 Y;
    public final /* synthetic */ ArrayList Z;

    public /* synthetic */ cj5(ej5 ej5Var, ArrayList arrayList, byte b) {
        this.X = b;
        this.Y = ej5Var;
        this.Z = arrayList;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        ArrayList arrayList = this.Z;
        ej5 ej5Var = this.Y;
        pm7 pm7Var = (pm7) obj;
        switch (b) {
            case 0:
                pm7Var.getClass();
                ej5Var.k.T(pm7Var, arrayList);
                break;
            case 1:
                pm7Var.getClass();
                ej5Var.m.T(pm7Var, arrayList);
                break;
            case 2:
                pm7Var.getClass();
                ej5Var.j.T(pm7Var, arrayList);
                break;
            case 3:
                pm7Var.getClass();
                ej5Var.f.e0(pm7Var, arrayList);
                break;
            default:
                pm7Var.getClass();
                ej5Var.l.T(pm7Var, arrayList);
                break;
        }
        return dj9Var;
    }
}
