package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h27 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ j27 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h27(j27 j27Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = j27Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((h27) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        j27 j27Var = this.k0;
        switch (b) {
            case 0:
                return new h27(j27Var, ek1Var, (byte) 0);
            default:
                return new h27(j27Var, ek1Var, (byte) 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x018e  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        List list;
        String str;
        a27 y17Var;
        t47 t47Var;
        t47 t47VarO;
        byte b = 0;
        ek1 ek1Var = null;
        switch (this.i0) {
            case 0:
                dj9 dj9Var = dj9.a;
                jm1 jm1Var = jm1.X;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    px1 px1Var = w32.a;
                    mw1 mw1Var = mw1.Z;
                    g27 g27Var = new g27(this.k0, ek1Var, b);
                    this.j0 = true;
                    obj = rr5.x0(mw1Var, g27Var, this);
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
                hg9 hg9Var = (hg9) obj;
                co7 co7Var = (co7) hg9Var.X;
                io7 io7Var = (io7) hg9Var.Y;
                fo7 fo7Var = (fo7) hg9Var.Z;
                el2 el2Var = (el2) this.k0.d.a();
                if (!this.k0.p && el2Var.O0() <= 0 && co7Var != null && !co7Var.a.isEmpty()) {
                    List list2 = co7Var.a;
                    ArrayList arrayList = new ArrayList(j81.r0(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(n72.a0((zn7) it.next()));
                    }
                    this.k0.getClass();
                    int iE = j27.e(co7Var, io7Var);
                    this.k0.k = co7Var.c;
                    el2Var.T(arrayList, iE, io7Var != null ? io7Var.c : 0L);
                    vc5 vc5Var = new vc5();
                    vc5Var.a = co7Var.c;
                    el2Var.k0(new wc5(vc5Var));
                    if (((Boolean) this.k0.e.T0(dg6.x)).booleanValue() && io7Var != null) {
                        el2Var.n0(io7Var.d);
                        el2Var.u(io7Var.e);
                    }
                    el2Var.B1();
                    if (el2Var.I) {
                        List list3 = co7Var.b;
                        if (list3 != null) {
                            int[] iArrR1 = i81.r1(list3);
                            int size = arrayList.size();
                            if (iArrR1.length != size || !rt.Y0(iArrR1).equals(i81.s1(v62.n0(0, size)))) {
                                iArrR1 = new int[size];
                                for (int i = 0; i < size; i++) {
                                    iArrR1[i] = i;
                                }
                            }
                            t47Var = new t47(iArrR1, y57.X);
                        } else {
                            t47Var = null;
                        }
                        if (t47Var == null) {
                            int size2 = arrayList.size();
                            this.k0.getClass();
                            t47VarO = o42.O(size2, iE, y57.X);
                        } else {
                            t47VarO = t47Var;
                        }
                        el2Var.r1(t47VarO);
                        j27 j27Var = this.k0;
                        if (t47Var == null) {
                            j27Var.j(iE);
                        } else {
                            j27Var.t = true;
                        }
                    }
                    el2Var.V(false);
                    el2Var.c();
                    wn7 wn7Var = co7Var.d;
                    if (wn7Var != null) {
                        j27 j27Var2 = this.k0;
                        String str2 = wn7Var.a;
                        if (tt3.o0(str2, "radio")) {
                            String str3 = wn7Var.b;
                            y17Var = str3 != null ? new z17(str3, wn7Var.c, wn7Var.d) : null;
                            j27Var2.h = y17Var;
                        } else {
                            if (tt3.o0(str2, "pages") && (str = wn7Var.c) != null) {
                                y17Var = new y17(str, wn7Var.d);
                            }
                            j27Var2.h = y17Var;
                        }
                    }
                    if (fo7Var != null && (list = fo7Var.a) != null) {
                        sj8 sj8Var = yf6.g;
                        ArrayList arrayList2 = new ArrayList(j81.r0(list, 10));
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(n72.a0((zn7) it2.next()));
                        }
                        sj8Var.getClass();
                        sj8Var.n(null, arrayList2);
                    }
                }
                return dj9Var;
            default:
                jm1 jm1Var2 = jm1.X;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    this.j0 = true;
                    if (s38.z0(1500L, this) == jm1Var2) {
                        return jm1Var2;
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                this.k0.p(false);
                return dj9.a;
        }
    }
}
