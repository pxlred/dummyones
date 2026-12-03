package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class v73 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ArrayList Y;
    public final /* synthetic */ int[] Z;

    public /* synthetic */ v73(ArrayList arrayList, int[] iArr, byte b) {
        this.X = b;
        this.Y = arrayList;
        this.Z = iArr;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int[] iArr = this.Z;
        ArrayList arrayList = this.Y;
        td6 td6Var = (td6) obj;
        switch (b) {
            case 0:
                td6Var.getClass();
                Iterator it = arrayList.iterator();
                int i = 0;
                while (it.hasNext()) {
                    td6Var.x((ud6) it.next(), 0, iArr[i], 0.0f);
                    i++;
                }
                return dj9Var;
            default:
                td6Var.getClass();
                int size = arrayList.size();
                int i2 = 0;
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    int i4 = i2 + 1;
                    if (i2 < 0) {
                        r55.l0();
                        throw null;
                    }
                    td6Var.x((ud6) obj2, 0, iArr[i2], 0.0f);
                    i2 = i4;
                }
                return dj9Var;
        }
    }
}
