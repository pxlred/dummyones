package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class bz3 implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ String Y;
    public final /* synthetic */ f13 Z;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ int i0;
    public final /* synthetic */ short j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ w13 o0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bz3(wp7 wp7Var, String str, List list, x42 x42Var, Map map, h13 h13Var, boolean z, f13 f13Var, int i, int i2) {
        this.k0 = wp7Var;
        this.Y = str;
        this.l0 = list;
        this.m0 = x42Var;
        this.n0 = map;
        this.o0 = h13Var;
        this.h0 = z;
        this.Z = f13Var;
        this.i0 = i;
        this.j0 = i2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.i0;
        w13 w13Var = this.o0;
        Object obj3 = this.n0;
        Object obj4 = this.m0;
        Object obj5 = this.l0;
        Object obj6 = this.k0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(i | 1);
                kz7.k((wp7) obj6, this.Y, (List) obj5, (x42) obj4, (Map) obj3, (h13) w13Var, this.h0, this.Z, (lf1) obj, iT0, this.j0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(i | 1);
                f72.s(this.Y, (String) obj6, (String) obj5, (String) obj4, this.Z, (f13) obj3, this.h0, (v13) w13Var, (lf1) obj, iT02, this.j0);
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bz3(String str, String str2, String str3, String str4, f13 f13Var, f13 f13Var2, boolean z, v13 v13Var, int i, int i2) {
        this.Y = str;
        this.k0 = str2;
        this.l0 = str3;
        this.m0 = str4;
        this.Z = f13Var;
        this.n0 = f13Var2;
        this.h0 = z;
        this.o0 = v13Var;
        this.i0 = i;
        this.j0 = i2;
    }
}
