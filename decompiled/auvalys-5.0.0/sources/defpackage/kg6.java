package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kg6 extends vt8 implements x13 {
    public boolean i0;
    public /* synthetic */ ks2 j0;
    public /* synthetic */ Object[] k0;

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        kg6 kg6Var = new kg6(3, (ek1) obj3);
        kg6Var.j0 = (ks2) obj;
        kg6Var.k0 = (Object[]) obj2;
        return kg6Var.q(dj9.a);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        ks2 ks2Var = this.j0;
        Object[] objArr = this.k0;
        boolean z = this.i0;
        if (!z) {
            x32.R(obj);
            List listG1 = rt.g1(objArr);
            this.j0 = null;
            this.k0 = null;
            this.i0 = true;
            Object objH = ks2Var.h(listG1, this);
            jm1 jm1Var = jm1.X;
            if (objH == jm1Var) {
                return jm1Var;
            }
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }
}
