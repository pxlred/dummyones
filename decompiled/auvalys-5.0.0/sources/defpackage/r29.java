package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r29 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ List Y;

    public /* synthetic */ r29(List list, byte b) {
        this.X = b;
        this.Y = list;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        List list = this.Y;
        switch (b) {
            case 0:
                list.get(((Number) obj).intValue());
                break;
            default:
                list.get(((Number) obj).intValue());
                break;
        }
        return null;
    }
}
