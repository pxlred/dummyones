package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e27 extends vt8 implements v13 {
    public boolean i0;
    public final /* synthetic */ j27 j0;
    public final /* synthetic */ int k0;
    public final /* synthetic */ int l0;
    public final /* synthetic */ int m0;
    public final /* synthetic */ ArrayList n0;
    public final /* synthetic */ int o0;
    public final /* synthetic */ List p0;
    public final /* synthetic */ boolean q0;
    public final /* synthetic */ Integer r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e27(j27 j27Var, int i, int i2, int i3, ArrayList arrayList, int i4, List list, boolean z, Integer num, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = j27Var;
        this.k0 = i;
        this.l0 = i2;
        this.m0 = i3;
        this.n0 = arrayList;
        this.o0 = i4;
        this.p0 = list;
        this.q0 = z;
        this.r0 = num;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((e27) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new e27(this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, ek1Var);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        boolean z = this.i0;
        ArrayList arrayList = this.n0;
        j27 j27Var = this.j0;
        if (!z) {
            x32.R(obj);
            px1 px1Var = w32.a;
            cj cjVar = new cj(arrayList, this.p0, this.q0, this.r0, j27Var, (ek1) null);
            this.i0 = true;
            obj = rr5.x0(px1Var, cjVar, this);
            jm1 jm1Var = jm1.X;
            if (obj == jm1Var) {
                return jm1Var;
            }
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        List list = (List) obj;
        dj9 dj9Var = dj9.a;
        if (list != null) {
            el2 el2Var = (el2) j27Var.d.a();
            if (this.k0 == j27Var.s && !j27Var.t) {
                el2Var.B1();
                if (el2Var.I) {
                    int iO0 = el2Var.O0();
                    int i = this.l0;
                    if (iO0 == i && el2Var.m0() == this.m0) {
                        int i2 = 0;
                        while (true) {
                            if (i2 < i) {
                                if (!tt3.o0(el2Var.M0(i2).a, ((rk5) arrayList.get(i2)).a)) {
                                    break;
                                }
                                i2++;
                            } else if (list.size() == i && i81.x1(list).size() == i) {
                                el2Var.r1(new t47(i81.r1(list), y57.X));
                                j27Var.u = this.o0;
                                j27Var.r();
                            }
                        }
                    }
                }
            }
        }
        return dj9Var;
    }
}
