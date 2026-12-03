package defpackage;

import java.util.Comparator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class dd1 implements Comparator {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ dd1(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.X;
        Object obj3 = this.Y;
        switch (b) {
            case 0:
                for (h13 h13Var : (h13[]) obj3) {
                    int iD0 = eh9.d0((Comparable) h13Var.b(obj), (Comparable) h13Var.b(obj2));
                    if (iD0 != 0) {
                        break;
                    }
                }
                break;
            case 4:
                n95 n95Var = (n95) obj3;
                break;
        }
        return ((Number) ((hs7) obj3).l(obj, obj2)).intValue();
    }
}
