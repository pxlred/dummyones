package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class p19 implements f13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ List Z;
    public final /* synthetic */ wp7 h0;
    public final /* synthetic */ String i0;

    public /* synthetic */ p19(boolean z, wp7 wp7Var, List list, String str) {
        this.Y = z;
        this.h0 = wp7Var;
        this.Z = list;
        this.i0 = str;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        String str = this.i0;
        wp7 wp7Var = this.h0;
        List list = this.Z;
        boolean z = this.Y;
        switch (b) {
            case 0:
                if (!z) {
                    rw.o(list, wp7Var, str, 0, Boolean.FALSE);
                    break;
                } else {
                    wp7Var.b.u();
                    break;
                }
            default:
                if (z) {
                    rw.o(list, wp7Var, str, 0, Boolean.TRUE);
                    break;
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ p19(boolean z, List list, wp7 wp7Var, String str) {
        this.Y = z;
        this.Z = list;
        this.h0 = wp7Var;
        this.i0 = str;
    }
}
