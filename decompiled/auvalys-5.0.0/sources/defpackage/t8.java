package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class t8 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ wp7 Z;

    public /* synthetic */ t8(byte b, wp7 wp7Var, List list) {
        this.X = b;
        this.Y = list;
        this.Z = wp7Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        byte b2 = 13;
        byte b3 = 0;
        byte b4 = 2;
        dj9 dj9Var = dj9.a;
        wp7 wp7Var = this.Z;
        List list = this.Y;
        switch (b) {
            case 0:
                p84 p84Var = (p84) obj;
                p84Var.getClass();
                p84Var.b0(list.size(), new z8(new n((byte) 2), list, (byte) 1), null, new b9(list, (byte) 0), new ce1(-1942245546, true, new c9(b3, wp7Var, list)));
                break;
            case 1:
                lb4 lb4Var = (lb4) obj;
                lb4Var.getClass();
                lb4Var.c0(list.size(), new z8(new ne1((byte) 20), list, (byte) 19), new b9(list, (byte) 13), new ce1(2039820996, true, new c9(b4, wp7Var, list)));
                break;
            case 2:
                lb4 lb4Var2 = (lb4) obj;
                lb4Var2.getClass();
                lb4Var2.c0(list.size(), new yf4(new wr4((byte) 17), list, b2), new vv4(list, (byte) 0), new ce1(802480018, true, new c9((byte) 4, wp7Var, list)));
                break;
            default:
                lb4 lb4Var3 = (lb4) obj;
                lb4Var3.getClass();
                lb4Var3.c0(list.size(), new ls7(new hg8((byte) 2), list, (byte) 17), new vv4(list, (byte) 23), new ce1(802480018, true, new c9((byte) 5, wp7Var, list)));
                if (list.size() <= 1) {
                    lb4.b0(lb4Var3, null, sg0.j, 3);
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
