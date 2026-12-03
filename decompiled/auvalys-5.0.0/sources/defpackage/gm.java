package defpackage;

import android.os.Parcelable;
import android.util.SparseArray;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class gm implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ du9 Y;

    public /* synthetic */ gm(du9 du9Var, byte b) {
        this.X = b;
        this.Y = du9Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        du9 du9Var = this.Y;
        switch (b) {
            case 0:
                km.g(du9Var);
                break;
            case 1:
                du9Var.G0.C();
                break;
            case 2:
                SparseArray<Parcelable> sparseArray = new SparseArray<>();
                du9Var.I0.saveHierarchyState(sparseArray);
                break;
            case 3:
                du9.h(du9Var);
                break;
            case 4:
                du9Var.M0.b(du9Var.I0);
                break;
            default:
                du9Var.L0.b(du9Var.I0);
                break;
        }
        return dj9Var;
    }
}
