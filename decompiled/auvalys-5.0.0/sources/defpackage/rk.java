package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rk extends kl5 implements gg1, sx5, m92, v64 {
    public ww6 A0;
    public wi7 B0;
    public ii7 C0;
    public ji7 D0;
    public final aq5 s0;
    public final f13 t0;
    public float u0;
    public boolean w0;
    public long v0 = 0;
    public final lq5 x0 = new lq5();
    public final um y0 = rr5.a(0.0f);
    public final um z0 = rr5.a(0.0f);

    public rk(aq5 aq5Var, g02 g02Var) {
        this.s0 = aq5Var;
        this.t0 = g02Var;
    }

    @Override // defpackage.sx5
    public final void J0() {
        r1(true);
    }

    @Override // defpackage.m92
    public final void K0(r74 r74Var) throws Throwable {
        eq eqVar;
        long j;
        r74Var.d();
        lt0 lt0Var = r74Var.X;
        it0 it0VarZ = lt0Var.Y.z();
        ji7 ji7Var = this.D0;
        if (ji7Var != null) {
            wi7 wi7VarR1 = r1(false);
            float f = wi7VarR1.d instanceof ui7 ? 0.1f : 0.0f;
            ji7Var.e(f, k75.m0(this.u0), this.v0, wi7VarR1.c.a());
            ji7Var.draw(xf.b(it0VarZ));
        }
        float fFloatValue = ((Number) this.y0.e()).floatValue();
        if (fFloatValue > 0.0f) {
            wi7 wi7VarR12 = r1(false);
            long jC = p81.c(wi7VarR12.c.a(), fFloatValue);
            if (wi7VarR12.a) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (lt0Var.b() >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (lt0Var.b() & 4294967295L));
                eq eqVar2 = lt0Var.Y;
                long jF = eqVar2.F();
                eqVar2.z().i();
                try {
                    ((n85) eqVar2.Y).x(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2, 1);
                    try {
                        eqVar = eqVar2;
                        j = jF;
                        try {
                            n92.X0(r74Var, jC, this.u0, 0L, 0.0f, null, 0, 124);
                            wl1.t(eqVar, j);
                        } catch (Throwable th) {
                            th = th;
                            wl1.t(eqVar, j);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        eqVar = eqVar2;
                        j = jF;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    eqVar = eqVar2;
                    j = jF;
                }
            } else {
                n92.X0(r74Var, jC, this.u0, 0L, 0.0f, null, 0, 124);
            }
        }
        if (((Number) this.z0.e()).floatValue() > 0.0f) {
            ww6 ww6Var = this.A0;
            if (ww6Var == null) {
                ww6Var = new ww6(this);
            }
            this.A0 = ww6Var;
            r1(false);
        }
    }

    @Override // defpackage.v64, defpackage.g85
    public final void d(long j) {
        this.w0 = true;
        this.v0 = y32.e0(j);
        if (t1(r1(false))) {
            y12.i0(this);
        }
        lq5 lq5Var = this.x0;
        Object[] objArr = lq5Var.a;
        int i = lq5Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            s1((iv6) objArr[i2]);
        }
        lq5Var.d();
    }

    @Override // defpackage.kl5
    public final boolean g1() {
        return false;
    }

    @Override // defpackage.kl5
    public final void j1() {
        r1(false);
        rr5.Y(f1(), null, null, new ub7(this, null, (byte) 5), 3);
    }

    @Override // defpackage.kl5
    public final void k1() {
        ii7 ii7Var = this.C0;
        if (ii7Var != null) {
            this.D0 = null;
            y12.i0(this);
            ya4 ya4Var = ii7Var.k0;
            ji7 ji7Var = (ji7) ((LinkedHashMap) ya4Var.X).get(this);
            if (ji7Var != null) {
                ji7Var.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) ya4Var.X;
                ji7 ji7Var2 = (ji7) linkedHashMap.get(this);
                if (ji7Var2 != null) {
                }
                linkedHashMap.remove(this);
                ii7Var.j0.add(ji7Var);
            }
        }
        this.A0 = null;
        this.B0 = null;
        this.w0 = false;
        this.v0 = 0L;
        this.u0 = 0.0f;
        this.x0.d();
    }

    public final wi7 r1(boolean z) {
        boolean z2;
        wi7 wi7Var = this.B0;
        ad7 ad7Var = new ad7();
        if (z || wi7Var == null) {
            f72.P(this, new sf6(ad7Var, this, (byte) 20));
            Object obj = ad7Var.X;
            if (obj == null) {
                tt3.N0("resolvedConfiguration");
                throw null;
            }
            z2 = !((wi7) obj).equals(wi7Var);
        } else {
            ad7Var.X = wi7Var;
            z2 = false;
        }
        Object obj2 = ad7Var.X;
        if (obj2 == null) {
            tt3.N0("resolvedConfiguration");
            throw null;
        }
        wi7 wi7Var2 = (wi7) obj2;
        this.B0 = wi7Var2;
        if (z2) {
            t1(wi7Var2);
            y12.i0(this);
        }
        Object obj3 = ad7Var.X;
        if (obj3 != null) {
            return (wi7) obj3;
        }
        tt3.N0("resolvedConfiguration");
        throw null;
    }

    public final void s1(iv6 iv6Var) {
        ji7 ji7Var;
        if (!(iv6Var instanceof gv6)) {
            if (iv6Var instanceof hv6) {
                ji7 ji7Var2 = this.D0;
                if (ji7Var2 != null) {
                    ji7Var2.d();
                    return;
                }
                return;
            }
            if (!(iv6Var instanceof fv6) || (ji7Var = this.D0) == null) {
                return;
            }
            ji7Var.d();
            return;
        }
        gv6 gv6Var = (gv6) iv6Var;
        long j = this.v0;
        float f = this.u0;
        ii7 ii7Var = this.C0;
        if (ii7Var == null) {
            Object obj = (View) dt1.M(this, ch.f);
            while (!(obj instanceof ViewGroup)) {
                Object parent = ((View) obj).getParent();
                if (!(parent instanceof View)) {
                    ju1.o("Couldn't find a valid parent for ", obj, ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?");
                    return;
                }
                obj = parent;
            }
            ViewGroup viewGroup = (ViewGroup) obj;
            int childCount = viewGroup.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    ii7 ii7Var2 = new ii7(viewGroup.getContext());
                    viewGroup.addView(ii7Var2);
                    ii7Var = ii7Var2;
                    break;
                } else {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt instanceof ii7) {
                        ii7Var = (ii7) childAt;
                        break;
                    }
                    i++;
                }
            }
            this.C0 = ii7Var;
        }
        ArrayList arrayList = ii7Var.i0;
        ya4 ya4Var = ii7Var.k0;
        LinkedHashMap linkedHashMap = (LinkedHashMap) ya4Var.X;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) ya4Var.X;
        LinkedHashMap linkedHashMap3 = (LinkedHashMap) ya4Var.Y;
        ji7 ji7Var3 = (ji7) linkedHashMap.get(this);
        if (ji7Var3 == null) {
            ArrayList arrayList2 = ii7Var.j0;
            arrayList2.getClass();
            ji7Var3 = (ji7) (arrayList2.isEmpty() ? null : arrayList2.remove(0));
            if (ji7Var3 == null) {
                if (ii7Var.l0 > r55.R(arrayList)) {
                    ji7Var3 = new ji7(ii7Var.getContext());
                    ii7Var.addView(ji7Var3);
                    arrayList.add(ji7Var3);
                } else {
                    ji7Var3 = (ji7) arrayList.get(ii7Var.l0);
                    rk rkVar = (rk) linkedHashMap3.get(ji7Var3);
                    if (rkVar != null) {
                        rkVar.D0 = null;
                        y12.i0(rkVar);
                        ji7 ji7Var4 = (ji7) linkedHashMap2.get(rkVar);
                        if (ji7Var4 != null) {
                        }
                        linkedHashMap2.remove(rkVar);
                        ji7Var3.c();
                    }
                }
                int i2 = ii7Var.l0;
                if (i2 < ii7Var.h0 - 1) {
                    ii7Var.l0 = i2 + 1;
                } else {
                    ii7Var.l0 = 0;
                }
            }
            linkedHashMap2.put(this, ji7Var3);
            linkedHashMap3.put(ji7Var3, this);
        }
        wi7 wi7VarR1 = r1(false);
        ji7 ji7Var5 = ji7Var3;
        ji7Var5.b(gv6Var, wi7VarR1.a, j, k75.m0(f), wi7VarR1.c.a(), wi7VarR1.d instanceof ui7 ? 0.1f : 0.0f, new x6(this, (byte) 5));
        this.D0 = ji7Var5;
        y12.i0(this);
    }

    public final boolean t1(wi7 wi7Var) {
        float fD0;
        if (!this.w0) {
            return false;
        }
        r02 r02Var = eh9.A0(this).C0;
        if (Float.isNaN(wi7Var.b)) {
            boolean z = wi7Var.a;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (this.v0 >> 32));
            fD0 = dy5.d((Float.floatToRawIntBits(Float.intBitsToFloat((int) (r2 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)) / 2.0f;
            if (z) {
                fD0 += r02Var.D0(10.0f);
            }
        } else {
            fD0 = r02Var.D0(wi7Var.b);
        }
        boolean z2 = this.u0 == fD0;
        boolean z3 = !z2;
        if (!z2) {
            this.u0 = fD0;
        }
        return z3;
    }
}
