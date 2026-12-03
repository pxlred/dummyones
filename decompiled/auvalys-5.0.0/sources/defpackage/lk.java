package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lk implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ArrayList Y;

    public /* synthetic */ lk(ArrayList arrayList, byte b) {
        this.X = b;
        this.Y = arrayList;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        ArrayList arrayList = this.Y;
        switch (b) {
            case 0:
                td6 td6Var = (td6) obj;
                int size = arrayList.size() - 1;
                if (size >= 0) {
                    int i = 0;
                    while (true) {
                        td6.C(td6Var, (ud6) arrayList.get(i), 0, 0);
                        if (i != size) {
                            i++;
                        }
                    }
                }
                break;
            case 1:
                arrayList.get(((Number) obj).intValue());
                break;
            case 2:
                arrayList.get(((Number) obj).intValue());
                break;
            case 3:
                arrayList.get(((Number) obj).intValue());
                break;
            case 4:
                arrayList.get(((Number) obj).intValue());
                break;
            default:
                arrayList.get(((Number) obj).intValue());
                break;
        }
        return null;
    }
}
