package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qj4 extends vt8 implements v13 {
    public Iterator i0;
    public boolean j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ ad7 l0;
    public final /* synthetic */ bx7 m0;
    public final /* synthetic */ oc9[] n0;
    public final /* synthetic */ AtomicInteger o0;
    public final /* synthetic */ h13 p0;
    public final /* synthetic */ AtomicInteger q0;
    public final /* synthetic */ int r0;
    public final /* synthetic */ rj4 s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj4(ad7 ad7Var, bx7 bx7Var, oc9[] oc9VarArr, AtomicInteger atomicInteger, h13 h13Var, AtomicInteger atomicInteger2, int i, rj4 rj4Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = ad7Var;
        this.m0 = bx7Var;
        this.n0 = oc9VarArr;
        this.o0 = atomicInteger;
        this.p0 = h13Var;
        this.q0 = atomicInteger2;
        this.r0 = i;
        this.s0 = rj4Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((qj4) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        qj4 qj4Var = new qj4(this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, ek1Var);
        qj4Var.k0 = obj;
        return qj4Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Iterator it;
        im1 im1Var = (im1) this.k0;
        boolean z = this.j0;
        if (!z) {
            x32.R(obj);
            Iterable iterable = (Iterable) this.l0.X;
            ArrayList arrayList = new ArrayList(j81.r0(iterable, 10));
            int i = 0;
            for (Object obj2 : iterable) {
                int i2 = i + 1;
                if (i < 0) {
                    r55.l0();
                    throw null;
                }
                arrayList.add(rr5.v(im1Var, null, new pj4(this.m0, this.n0, i, this.o0, this.p0, this.q0, this.r0, this.s0, (ow9) obj2, null), 3));
                i = i2;
            }
            it = arrayList.iterator();
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.i0;
            x32.R(obj);
        }
        while (it.hasNext()) {
            pz1 pz1Var = (pz1) it.next();
            this.k0 = null;
            this.i0 = it;
            this.j0 = true;
            Object objH0 = pz1Var.h0(this);
            jm1 jm1Var = jm1.X;
            if (objH0 == jm1Var) {
                return jm1Var;
            }
        }
        return dj9.a;
    }
}
