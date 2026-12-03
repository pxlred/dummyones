package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class jx1 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ List Y;

    public /* synthetic */ jx1(List list, byte b) {
        this.X = b;
        this.Y = list;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        List list = this.Y;
        switch (b) {
            case 0:
                Object obj = list.get(2);
                obj.getClass();
                return (Integer) obj;
            case 1:
                int size = list.size();
                if (size < 1) {
                    size = 1;
                }
                return Integer.valueOf(size);
            default:
                return Integer.valueOf(list.size());
        }
    }
}
