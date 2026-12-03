package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class pc implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ ny3 Z;

    public /* synthetic */ pc(List list, ny3 ny3Var, byte b) {
        this.X = b;
        this.Y = list;
        this.Z = ny3Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        ny3 ny3Var = this.Z;
        List list = this.Y;
        lb4 lb4Var = (lb4) obj;
        switch (b) {
            case 0:
                lb4Var.getClass();
                lb4Var.c0(list.size(), new z8(new n((byte) 4), list, (byte) 2), new b9(list, (byte) 1), new ce1(2039820996, true, new xc(list, ny3Var, (byte) 0)));
                break;
            default:
                lb4Var.getClass();
                lb4Var.c0(list.size(), new z8(new n((byte) 19), list, (byte) 6), new b9(list, (byte) 2), new ce1(2039820996, true, new xc(list, ny3Var, (byte) 1)));
                break;
        }
        return dj9Var;
    }
}
