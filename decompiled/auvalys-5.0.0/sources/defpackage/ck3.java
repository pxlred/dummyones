package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ck3 implements v13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ ll5 Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ float h0;
    public final /* synthetic */ int i0;
    public final /* synthetic */ byte j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ck3(d76 d76Var, String str, ll5 ll5Var, qd qdVar, lj1 lj1Var, float f, int i, int i2) {
        this.k0 = d76Var;
        this.Z = str;
        this.Y = ll5Var;
        this.l0 = qdVar;
        this.m0 = lj1Var;
        this.h0 = f;
        this.i0 = i;
        this.j0 = i2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.i0;
        Object obj3 = this.m0;
        Object obj4 = this.l0;
        Object obj5 = this.k0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(i | 1);
                o32.c((d76) obj5, this.Z, this.Y, (qd) obj4, (lj1) obj3, this.h0, (lf1) obj, iT0, this.j0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(i | 1);
                o42.v((List) obj5, this.Y, (fk7) obj4, this.Z, (j71) obj3, this.h0, (lf1) obj, iT02, this.j0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT03 = o42.t0(i | 1);
                vm9.a(this.Z, (String) obj5, this.h0, this.Y, (String) obj4, (p81) obj3, (lf1) obj, iT03, this.j0);
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ck3(String str, String str2, float f, ll5 ll5Var, String str3, p81 p81Var, int i, int i2) {
        this.Z = str;
        this.k0 = str2;
        this.h0 = f;
        this.Y = ll5Var;
        this.l0 = str3;
        this.m0 = p81Var;
        this.i0 = i;
        this.j0 = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ck3(List list, ll5 ll5Var, fk7 fk7Var, String str, j71 j71Var, float f, int i, int i2) {
        this.k0 = list;
        this.Y = ll5Var;
        this.l0 = fk7Var;
        this.Z = str;
        this.m0 = j71Var;
        this.h0 = f;
        this.i0 = i;
        this.j0 = i2;
    }
}
