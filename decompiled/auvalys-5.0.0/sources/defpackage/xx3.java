package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xx3 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ew3 Y;
    public final /* synthetic */ List Z;
    public final /* synthetic */ zq5 h0;

    public /* synthetic */ xx3(ew3 ew3Var, List list, zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = ew3Var;
        this.Z = list;
        this.h0 = zq5Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.h0;
        List list = this.Z;
        switch (b) {
            case 0:
                zq5Var.setValue(ew3.a(this.Y, null, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, ((Number) list.get(v62.B(k75.m0(((Float) obj).floatValue()), 0, 5))).floatValue(), 0, false, 0.0f, null, 0.0f, 0.0f, 0.0f, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1025, 16383));
                break;
            default:
                zq5Var.setValue(ew3.a(this.Y, null, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0.0f, 0, false, 0.0f, null, 0.0f, 0.0f, 0.0f, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, ((Number) list.get(v62.B(k75.m0(((Float) obj).floatValue()), 0, 2))).floatValue(), -1, 8191));
                break;
        }
        return dj9Var;
    }
}
