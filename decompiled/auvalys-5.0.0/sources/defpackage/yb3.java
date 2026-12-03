package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class yb3 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ short Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ w13 i0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yb3(Object obj, Object obj2, w13 w13Var, int i, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.i0 = w13Var;
        this.Y = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        short s = this.Y;
        w13 w13Var = this.i0;
        Object obj3 = this.h0;
        Object obj4 = this.Z;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                s38.J((List) obj4, (ce3) obj3, (h13) w13Var, (lf1) obj, o42.t0(s | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                k07.f((String) obj4, (String) obj3, (f13) w13Var, (lf1) obj, o42.t0(s | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                y12.z((h78) obj4, (f13) obj3, (f13) w13Var, (lf1) obj, o42.t0(s | 1));
                break;
        }
        return dj9Var;
    }
}
