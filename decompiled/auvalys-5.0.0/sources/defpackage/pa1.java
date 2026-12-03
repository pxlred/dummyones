package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pa1 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 1;
    public boolean j0;
    public final /* synthetic */ int k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pa1(j27 j27Var, fc5 fc5Var, z17 z17Var, int i, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = j27Var;
        this.m0 = fc5Var;
        this.n0 = z17Var;
        this.k0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((pa1) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.n0;
        Object obj3 = this.m0;
        Object obj4 = this.l0;
        switch (b) {
            case 0:
                return new pa1((js2[]) obj4, this.k0, (AtomicInteger) obj3, (hg0) obj2, ek1Var);
            default:
                return new pa1((j27) obj4, (fc5) obj3, (z17) obj2, this.k0, ek1Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        switch (this.i0) {
            case 0:
                AtomicInteger atomicInteger = (AtomicInteger) this.m0;
                hg0 hg0Var = (hg0) this.n0;
                jm1 jm1Var = jm1.X;
                boolean z = this.j0;
                try {
                    if (!z) {
                        x32.R(obj);
                        js2[] js2VarArr = (js2[]) this.l0;
                        int i = this.k0;
                        js2 js2Var = js2VarArr[i];
                        oa1 oa1Var = new oa1(hg0Var, i);
                        this.j0 = true;
                        if (js2Var.a(oa1Var, this) == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (!z) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                    if (atomicInteger.decrementAndGet() == 0) {
                        hg0Var.d(null);
                    }
                    return dj9.a;
                } finally {
                    if (atomicInteger.decrementAndGet() == 0) {
                        hg0Var.d(null);
                    }
                }
            default:
                dj9 dj9Var = dj9.a;
                jm1 jm1Var2 = jm1.X;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    j27 j27Var = (j27) this.l0;
                    String str = ((fc5) this.m0).a;
                    str.getClass();
                    this.j0 = true;
                    obj = j27Var.n(str, this);
                    if (obj == jm1Var2) {
                        return jm1Var2;
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                b27 b27Var = (b27) obj;
                z17 z17Var = (z17) this.n0;
                int i2 = 0;
                z17Var.c = false;
                int i3 = this.k0;
                j27 j27Var2 = (j27) this.l0;
                if (i3 == j27Var2.i && j27Var2.h == z17Var) {
                    if (b27Var == null) {
                        z17Var.a = 3;
                    } else {
                        z17Var.e = b27Var.b;
                        z17Var.f = b27Var.c;
                        ArrayList arrayList = b27Var.a;
                        fc5 fc5Var = (fc5) this.m0;
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj2 = arrayList.get(i4);
                            i4++;
                            if (!tt3.o0(((oc9) obj2).a, fc5Var.a)) {
                                arrayList2.add(obj2);
                            }
                        }
                        ArrayList arrayListV = j27Var2.v(arrayList2, false);
                        j27 j27Var3 = (j27) this.l0;
                        if (!arrayListV.isEmpty()) {
                            el2 el2Var = (el2) j27Var3.d.a();
                            u02.s0 = jr3.a;
                            try {
                                ArrayList arrayList3 = new ArrayList(j81.r0(arrayListV, 10));
                                int size2 = arrayListV.size();
                                while (i2 < size2) {
                                    Object obj3 = arrayListV.get(i2);
                                    i2++;
                                    arrayList3.add(n72.f0(n72.b0((oc9) obj3), "queue_origin", "added"));
                                }
                                el2Var.u0(arrayList3);
                                u02.s0 = null;
                                if (el2Var.i() == 4) {
                                    el2Var.c0();
                                    el2Var.V(true);
                                }
                                j27Var3.r();
                            } catch (Throwable th) {
                                u02.s0 = null;
                                throw th;
                            }
                        }
                    }
                }
                return dj9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pa1(js2[] js2VarArr, int i, AtomicInteger atomicInteger, hg0 hg0Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = js2VarArr;
        this.k0 = i;
        this.m0 = atomicInteger;
        this.n0 = hg0Var;
    }
}
