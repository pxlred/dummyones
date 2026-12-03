package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wt5 {
    public final sj8 a = k75.k(xt5.f);
    public final sj8 b;
    public final y67 c;
    public final et d;
    public final et e;
    public tt5 f;
    public int g;
    public vt5 h;
    public final LinkedHashSet i;
    public final LinkedHashSet j;
    public final LinkedHashSet k;
    public boolean l;
    public boolean m;
    public boolean n;

    public wt5() {
        sj8 sj8VarK = k75.k(new ut5());
        this.b = sj8VarK;
        this.c = s22.k(sj8VarK);
        this.d = new et();
        this.e = new et();
        this.i = new LinkedHashSet();
        this.j = new LinkedHashSet();
        this.k = new LinkedHashSet();
    }

    public final void a(aj0 aj0Var, vt5 vt5Var, int i) {
        aj0Var.getClass();
        if (vt5Var.a == null) {
            (i != 0 ? i != 1 ? this.i : this.j : this.k).add(vt5Var);
            vt5Var.a = aj0Var;
            ((ut5) this.c.X.getValue()).getClass();
            vt5Var.b(i != 0 ? i != 1 ? this.n : this.l : this.m);
            return;
        }
        StringBuilder sb = new StringBuilder("Input '");
        sb.append(vt5Var);
        aj0 aj0Var2 = vt5Var.a;
        sb.append("' is already added to dispatcher ");
        sb.append(aj0Var2);
        sb.append('.');
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public final void b() {
        boolean z;
        boolean z2;
        ut5 ut5Var;
        et etVar = this.d;
        if (etVar.isEmpty()) {
            z = false;
        } else {
            Iterator it = etVar.iterator();
            while (it.hasNext()) {
                if (((tt5) it.next()).b) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        et etVar2 = this.e;
        if (etVar2.isEmpty()) {
            z2 = false;
        } else {
            Iterator it2 = etVar2.iterator();
            while (it2.hasNext()) {
                if (((tt5) it2.next()).b) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
        }
        boolean z3 = z || z2;
        boolean z4 = this.m != z;
        boolean z5 = this.l != z2;
        boolean z6 = this.n != z3;
        LinkedHashSet linkedHashSet = this.k;
        if (z4) {
            Iterator it3 = linkedHashSet.iterator();
            while (it3.hasNext()) {
                ((vt5) it3.next()).b(z);
            }
        }
        LinkedHashSet linkedHashSet2 = this.j;
        if (z5) {
            Iterator it4 = linkedHashSet2.iterator();
            while (it4.hasNext()) {
                ((vt5) it4.next()).b(z2);
            }
        }
        LinkedHashSet linkedHashSet3 = this.i;
        if (z6) {
            Iterator it5 = linkedHashSet3.iterator();
            while (it5.hasNext()) {
                ((vt5) it5.next()).b(z3);
            }
        }
        this.m = z;
        this.l = z2;
        this.n = z3;
        tt5 tt5VarC = this.f;
        if (tt5VarC == null) {
            tt5VarC = c(0);
        }
        tt5 tt5VarC2 = this.f;
        if (tt5VarC2 == null) {
            tt5VarC2 = c(0);
        }
        if (tt3.o0(tt5VarC2, tt5VarC)) {
            if (tt5VarC2 == null) {
                ut5Var = new ut5();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator<E> it6 = etVar.iterator();
                while (it6.hasNext()) {
                    boolean z7 = ((tt5) it6.next()).b;
                }
                Iterator<E> it7 = etVar2.iterator();
                while (it7.hasNext()) {
                    boolean z8 = ((tt5) it7.next()).b;
                }
                t32 t32Var = tt5VarC2.a;
                jk4 jk4VarI = r55.I();
                n81.v0(jk4VarI, arrayList);
                jk4VarI.add(t32Var);
                n81.v0(jk4VarI, ge2.X);
                ut5Var = new ut5(arrayList.size(), r55.A(jk4VarI));
            }
            sj8 sj8Var = this.b;
            if (tt3.o0((ut5) sj8Var.getValue(), ut5Var)) {
                return;
            }
            sj8Var.n(null, ut5Var);
            Iterator it8 = linkedHashSet.iterator();
            while (it8.hasNext()) {
                ((vt5) it8.next()).getClass();
            }
            Iterator it9 = linkedHashSet2.iterator();
            while (it9.hasNext()) {
                ((vt5) it9.next()).getClass();
            }
            Iterator it10 = linkedHashSet3.iterator();
            while (it10.hasNext()) {
                ((vt5) it10.next()).getClass();
            }
        }
    }

    public final tt5 c(int i) {
        Object next;
        Object next2;
        et etVar = this.e;
        et etVar2 = this.d;
        Object obj = null;
        if (i == -1) {
            Iterator it = etVar2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((tt5) next).b) {
                    break;
                }
            }
            tt5 tt5Var = (tt5) next;
            if (tt5Var != null) {
                return tt5Var;
            }
            Iterator it2 = etVar.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next3 = it2.next();
                if (((tt5) next3).b) {
                    obj = next3;
                    break;
                }
            }
            return (tt5) obj;
        }
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException(("Unsupported direction: '" + i + "'.").toString());
            }
            Iterator it3 = etVar2.iterator();
            while (it3.hasNext()) {
                ((tt5) it3.next()).getClass();
            }
            Iterator it4 = etVar.iterator();
            while (it4.hasNext()) {
                ((tt5) it4.next()).getClass();
            }
            return null;
        }
        Iterator it5 = etVar2.iterator();
        while (true) {
            if (!it5.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it5.next();
            if (((tt5) next2).b) {
                break;
            }
        }
        tt5 tt5Var2 = (tt5) next2;
        if (tt5Var2 != null) {
            return tt5Var2;
        }
        Iterator it6 = etVar.iterator();
        while (true) {
            if (!it6.hasNext()) {
                break;
            }
            Object next4 = it6.next();
            if (((tt5) next4).b) {
                obj = next4;
                break;
            }
        }
        return (tt5) obj;
    }
}
