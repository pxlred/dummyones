package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class rc implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ b66 Z;
    public final /* synthetic */ List h0;

    public /* synthetic */ rc(boolean z, b66 b66Var, List list, byte b) {
        this.X = b;
        this.Y = z;
        this.Z = b66Var;
        this.h0 = list;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        List list = this.h0;
        b66 b66Var = this.Z;
        boolean z = this.Y;
        switch (b) {
            case 0:
                if (!z) {
                    b66.b(b66Var, list, 0, 6);
                    break;
                } else {
                    b66Var.c();
                    break;
                }
            default:
                if (!z) {
                    b66.b(b66Var, list, 0, 6);
                    break;
                } else {
                    b66Var.c();
                    break;
                }
        }
        return dj9Var;
    }
}
