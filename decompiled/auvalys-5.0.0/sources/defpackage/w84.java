package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class w84 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ zq5 Y;
    public final /* synthetic */ ArrayList Z;
    public final /* synthetic */ List h0;
    public final /* synthetic */ boolean i0;

    public /* synthetic */ w84(zq5 zq5Var, ArrayList arrayList, List list, boolean z, byte b) {
        this.X = b;
        this.Y = zq5Var;
        this.Z = arrayList;
        this.h0 = list;
        this.i0 = z;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        boolean z = this.i0;
        List list = this.h0;
        ArrayList arrayList = this.Z;
        zq5 zq5Var = this.Y;
        dj9 dj9Var = dj9.a;
        td6 td6Var = (td6) obj;
        switch (b) {
            case 0:
                td6Var.X = true;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((y84) arrayList.get(i)).m(td6Var, z);
                }
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((y84) list.get(i2)).m(td6Var, z);
                }
                td6Var.X = false;
                zq5Var.getValue();
                break;
            default:
                td6Var.X = true;
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    ((rb4) arrayList.get(i3)).n(td6Var, z);
                }
                int size4 = list.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    ((rb4) list.get(i4)).n(td6Var, z);
                }
                td6Var.X = false;
                zq5Var.getValue();
                break;
        }
        return dj9Var;
    }
}
