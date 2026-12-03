package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class v80 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ bq Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ List h0;
    public final /* synthetic */ boolean i0;
    public final /* synthetic */ f13 j0;
    public final /* synthetic */ int k0;

    public /* synthetic */ v80(bq bqVar, String str, List list, boolean z, f13 f13Var, int i, byte b) {
        this.X = b;
        this.Y = bqVar;
        this.Z = str;
        this.h0 = list;
        this.i0 = z;
        this.j0 = f13Var;
        this.k0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.k0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(i | 1);
                dt1.k(this.Y, this.Z, this.h0, this.i0, this.j0, (lf1) obj, iT0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(i | 1);
                f72.b(this.Y, this.Z, this.h0, this.i0, this.j0, (lf1) obj, iT02);
                break;
        }
        return dj9Var;
    }
}
