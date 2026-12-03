package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class wb3 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ ce3 Z;
    public final /* synthetic */ ny3 h0;
    public final /* synthetic */ boolean i0;
    public final /* synthetic */ short j0;
    public final /* synthetic */ byte k0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ wb3(List list, ce3 ce3Var, ny3 ny3Var, boolean z, int i, int i2, byte b) {
        this.X = b;
        this.Y = list;
        this.Z = ce3Var;
        this.h0 = ny3Var;
        this.i0 = z;
        this.j0 = i;
        this.k0 = i2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        short s = this.j0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(s | 1);
                s38.Z(this.Y, this.Z, this.h0, this.i0, (lf1) obj, iT0, this.k0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(s | 1);
                s38.i0(this.Y, this.Z, this.h0, this.i0, (lf1) obj, iT02, this.k0);
                break;
        }
        return dj9Var;
    }
}
