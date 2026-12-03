package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bw7 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 0;
    public boolean j0;
    public final /* synthetic */ bq k0;
    public final /* synthetic */ boolean l0;
    public final /* synthetic */ ArrayList m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bw7(bq bqVar, ArrayList arrayList, boolean z, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = bqVar;
        this.m0 = arrayList;
        this.l0 = z;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((bw7) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        ArrayList arrayList = this.m0;
        boolean z = this.l0;
        bq bqVar = this.k0;
        switch (b) {
            case 0:
                return new bw7(bqVar, arrayList, z, ek1Var);
            default:
                return new bw7(bqVar, z, arrayList, ek1Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        ArrayList arrayList = this.m0;
        bq bqVar = this.k0;
        jm1 jm1Var = jm1.X;
        boolean z = this.l0;
        switch (b) {
            case 0:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    this.j0 = true;
                    if (s57.C0.M(bqVar, arrayList, !z, this) == jm1Var) {
                        break;
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            default:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    s57 s57Var = s57.C0;
                    if (!z) {
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            if (((xb8) obj2).k == null) {
                                arrayList2.add(obj2);
                            }
                        }
                        arrayList = arrayList2;
                    }
                    this.j0 = true;
                    if (s57Var.N(bqVar, arrayList, !z, this) == jm1Var) {
                        break;
                    }
                } else if (!z3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
        }
        return jm1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bw7(bq bqVar, boolean z, ArrayList arrayList, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = bqVar;
        this.l0 = z;
        this.m0 = arrayList;
    }
}
