package defpackage;

import android.content.res.Resources;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class cb6 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ long h0;
    public final /* synthetic */ ll5 i0;
    public final /* synthetic */ int j0;

    public /* synthetic */ cb6(Object obj, long j, long j2, ll5 ll5Var, int i, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = j;
        this.h0 = j2;
        this.i0 = ll5Var;
        this.j0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Resources.NotFoundException {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.j0;
        Object obj3 = this.Y;
        switch (b) {
            case 0:
                ((Integer) obj2).intValue();
                int iT0 = o42.t0(i | 1);
                gb6.f((c39) obj3, this.Z, this.h0, this.i0, (lf1) obj, iT0);
                break;
            case 1:
                ((Integer) obj2).intValue();
                int iT02 = o42.t0(i | 1);
                gb6.e((c39) obj3, this.Z, this.h0, this.i0, (lf1) obj, iT02);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT03 = o42.t0(i | 1);
                s38.n0((ta7) obj3, this.Z, this.h0, this.i0, (lf1) obj, iT03);
                break;
        }
        return dj9Var;
    }
}
