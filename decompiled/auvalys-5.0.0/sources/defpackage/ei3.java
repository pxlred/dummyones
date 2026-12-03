package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ei3 implements v13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ long Y;
    public final /* synthetic */ ll5 Z;
    public final /* synthetic */ int h0;
    public final /* synthetic */ byte i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ei3(hl3 hl3Var, String str, ll5 ll5Var, long j, int i, int i2) {
        this.j0 = hl3Var;
        this.k0 = str;
        this.Z = ll5Var;
        this.Y = j;
        this.h0 = i;
        this.i0 = i2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.h0;
        Object obj3 = this.j0;
        Object obj4 = this.k0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(i | 1);
                fi3.a((hl3) obj3, (String) obj4, this.Z, this.Y, (lf1) obj, iT0, this.i0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(i | 1);
                sa7.d((List) obj3, (b89) obj4, this.Y, this.Z, (lf1) obj, iT02, this.i0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT03 = o42.t0(i | 1);
                gf8.m((String) obj4, (f13) obj3, this.Z, this.Y, (lf1) obj, iT03, this.i0);
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ei3(String str, f13 f13Var, ll5 ll5Var, long j, int i, int i2) {
        this.k0 = str;
        this.j0 = f13Var;
        this.Z = ll5Var;
        this.Y = j;
        this.h0 = i;
        this.i0 = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ei3(List list, b89 b89Var, long j, ll5 ll5Var, int i, int i2) {
        this.j0 = list;
        this.k0 = b89Var;
        this.Y = j;
        this.Z = ll5Var;
        this.h0 = i;
        this.i0 = i2;
    }
}
