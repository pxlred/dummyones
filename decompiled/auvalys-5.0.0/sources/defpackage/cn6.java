package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cn6 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ oc9 Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ b66 h0;
    public final /* synthetic */ List i0;
    public final /* synthetic */ int j0;

    public /* synthetic */ cn6(oc9 oc9Var, String str, b66 b66Var, List list, int i, byte b) {
        this.X = b;
        this.Y = oc9Var;
        this.Z = str;
        this.h0 = b66Var;
        this.i0 = list;
        this.j0 = i;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.j0;
        List list = this.i0;
        b66 b66Var = this.h0;
        String str = this.Z;
        oc9 oc9Var = this.Y;
        switch (b) {
            case 0:
                if (!tt3.o0(oc9Var.a, str)) {
                    b66.b(b66Var, list, i, 4);
                    break;
                } else {
                    b66Var.c();
                    break;
                }
            default:
                if (!tt3.o0(oc9Var.a, str)) {
                    b66.b(b66Var, list, i, 4);
                    break;
                } else {
                    b66Var.c();
                    break;
                }
        }
        return dj9Var;
    }
}
