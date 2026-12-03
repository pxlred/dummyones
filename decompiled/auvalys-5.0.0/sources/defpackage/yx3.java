package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class yx3 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ aj0 Z;
    public final /* synthetic */ zq5 h0;

    public /* synthetic */ yx3(List list, aj0 aj0Var, zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = list;
        this.Z = aj0Var;
        this.h0 = zq5Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.h0;
        aj0 aj0Var = this.Z;
        List list = this.Y;
        float fFloatValue = ((Float) obj).floatValue();
        switch (b) {
            case 0:
                aj0Var.c1(vw3.k, list.get(v62.B(k75.m0(fFloatValue), 0, 5)));
                zq5Var.setValue(null);
                break;
            default:
                aj0Var.c1(vw3.T, list.get(v62.B(k75.m0(fFloatValue), 0, 2)));
                zq5Var.setValue(null);
                break;
        }
        return dj9Var;
    }
}
