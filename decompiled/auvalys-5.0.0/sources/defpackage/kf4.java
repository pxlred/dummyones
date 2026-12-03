package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class kf4 implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ byte Y;
    public final /* synthetic */ Object Z;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kf4(int i, int i2, List list) {
        this.Z = list;
        this.Y = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.Z;
        byte b2 = this.Y;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                oz.G((String) obj3, (lf1) obj, o42.t0(b2 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                kz7.y((List) obj3, b2, (lf1) obj, o42.t0(1));
                break;
            default:
                ((Integer) obj2).getClass();
                tt3.f(b2, (ce1) obj3, (lf1) obj, o42.t0(55));
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kf4(int i, ce1 ce1Var, int i2) {
        this.Y = i;
        this.Z = ce1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kf4(String str, int i) {
        this.Z = str;
        this.Y = i;
    }
}
