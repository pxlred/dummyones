package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class fk implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ byte Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fk(String str, ArrayList arrayList, int i, String str2, h13 h13Var, int i2, int i3) {
        this.X = (byte) 4;
        this.h0 = str;
        this.i0 = arrayList;
        this.Y = i;
        this.j0 = str2;
        this.k0 = h13Var;
        this.Z = i3;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        int i = this.Y;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.k0;
        Object obj4 = this.j0;
        Object obj5 = this.i0;
        Object obj6 = this.h0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                mk.a((vo6) obj6, (f13) obj5, (wo6) obj4, (ce1) obj3, (lf1) obj, o42.t0(1 | i), this.Z);
                break;
            case 1:
                ((Integer) obj2).getClass();
                y06.c((fc5) obj6, (ll5) obj5, (String) obj4, (p08) obj3, (lf1) obj, o42.t0(1 | i), this.Z);
                break;
            case 2:
                ((Integer) obj2).getClass();
                n62.c((String) obj6, (List) obj4, (f13) obj5, (String) obj3, (lf1) obj, o42.t0(1 | i), this.Z);
                break;
            case 3:
                ((Integer) obj2).getClass();
                a66.g((String) obj6, (f13) obj5, (f13) obj4, (x13) obj3, (lf1) obj, o42.t0(i | 1), this.Z);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(1);
                j18.b((String) obj6, (ArrayList) obj5, this.Y, (String) obj4, (h13) obj3, (lf1) obj, iT0, this.Z);
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fk(Object obj, Object obj2, Object obj3, Object obj4, int i, int i2, byte b) {
        this.X = b;
        this.h0 = obj;
        this.i0 = obj2;
        this.j0 = obj3;
        this.k0 = obj4;
        this.Y = i;
        this.Z = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fk(String str, List list, f13 f13Var, String str2, int i, int i2) {
        this.X = (byte) 2;
        this.h0 = str;
        this.j0 = list;
        this.i0 = f13Var;
        this.k0 = str2;
        this.Y = i;
        this.Z = i2;
    }
}
