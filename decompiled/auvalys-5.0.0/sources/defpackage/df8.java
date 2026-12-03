package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class df8 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ll5 Y;
    public final /* synthetic */ float Z;
    public final /* synthetic */ int h0;
    public final /* synthetic */ byte i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ df8(Object obj, ll5 ll5Var, float f, Object obj2, int i, int i2, byte b) {
        this.X = b;
        this.j0 = obj;
        this.Y = ll5Var;
        this.Z = f;
        this.k0 = obj2;
        this.h0 = i;
        this.i0 = i2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.h0;
        Object obj3 = this.k0;
        Object obj4 = this.j0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(i | 1);
                gf8.D((String) obj4, this.Y, this.Z, (p08) obj3, (lf1) obj, iT0, this.i0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(i | 1);
                gf8.q((List) obj4, this.Y, this.Z, (j71) obj3, (lf1) obj, iT02, this.i0);
                break;
        }
        return dj9Var;
    }
}
