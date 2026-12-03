package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gr4 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ gr4(boolean z, Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = z;
        this.Z = obj;
        this.h0 = obj2;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        boolean z = this.Y;
        Object obj = this.h0;
        Object obj2 = this.Z;
        switch (b) {
            case 0:
                if (z) {
                    m52.f((th6) obj, (o27) obj2);
                    break;
                }
                break;
            default:
                String str = ((e67) obj2).a;
                zq5 zq5Var = (zq5) obj;
                zq5Var.setValue(z ? kz7.n0((Set) zq5Var.getValue(), str) : kz7.t0((Set) zq5Var.getValue(), str));
                break;
        }
        return dj9Var;
    }
}
