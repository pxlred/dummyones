package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.util.Log;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nm9 {
    public final tp0 a;
    public final wn0 b;
    public final jr1 c;
    public final i6a d;
    public final uz4 e;
    public final sq0 f;
    public final a07 g;
    public final a07 h;
    public final es0 i;
    public final no0 j;
    public final ms8 k;
    public final Object l;
    public final LinkedHashSet m;
    public final LinkedHashSet n;
    public boolean o;
    public boolean p;
    public boolean q;
    public final LinkedHashSet r;
    public final wi5 s;
    public final xi t;
    public final gs7 u;
    public volatile nr1 v;
    public final ArrayList w;
    public final Set x;

    public nm9(tp0 tp0Var, wn0 wn0Var, jr1 jr1Var, i6a i6aVar, uz4 uz4Var, Set set, hk0 hk0Var, sq0 sq0Var, or1 or1Var, a07 a07Var, a07 a07Var2, pe2 pe2Var, sp0 sp0Var, es0 es0Var, no0 no0Var, ms8 ms8Var, Context context, b42 b42Var) {
        wn0Var.getClass();
        i6aVar.getClass();
        uz4Var.getClass();
        set.getClass();
        hk0Var.getClass();
        sq0Var.getClass();
        or1Var.getClass();
        a07Var.getClass();
        a07Var2.getClass();
        pe2Var.getClass();
        sp0Var.getClass();
        no0Var.getClass();
        ms8Var.getClass();
        this.a = tp0Var;
        this.b = wn0Var;
        this.c = jr1Var;
        this.d = i6aVar;
        this.e = uz4Var;
        this.f = sq0Var;
        this.g = or1Var;
        this.h = a07Var2;
        this.i = es0Var;
        this.j = no0Var;
        this.k = ms8Var;
        this.l = new Object();
        this.m = new LinkedHashSet();
        this.n = new LinkedHashSet();
        this.p = true;
        this.q = true;
        this.r = new LinkedHashSet();
        this.s = new wi5(sp0Var, new vi5(), b42Var);
        this.t = new xi(sp0Var.b);
        this.u = new gs7((Object) this, (byte) 25);
        this.w = new ArrayList();
        Set setW1 = i81.w1(set);
        setW1.add(hk0Var);
        this.x = setW1;
    }

    public final boolean a(LinkedHashSet linkedHashSet) {
        if (((Boolean) this.i.X.a(es0.p0, Boolean.TRUE)).booleanValue() && !this.m.contains(this.s) && i(linkedHashSet)) {
            b();
            return true;
        }
        if (!linkedHashSet.contains(this.s) || i(linkedHashSet)) {
            return false;
        }
        wi5 wi5Var = this.s;
        wi5Var.getClass();
        synchronized (this.l) {
            if (this.n.remove(wi5Var)) {
                k();
            }
        }
        f(r55.Y(wi5Var));
        wi5Var.D((ep0) this.g.get());
        return true;
    }

    public final void b() {
        wi5 wi5Var = this.s;
        wi5Var.b((ep0) this.g.get(), null, null, null);
        wi5Var.I();
        c(r55.Y(wi5Var));
        synchronized (this.l) {
            if (this.n.add(wi5Var)) {
                k();
            }
        }
    }

    public final void c(List list) {
        synchronized (this.l) {
            if (list.isEmpty()) {
                if (o32.P(5, "CXCP")) {
                    Log.w("CXCP", "Attach [] from " + this + " (Ignored)");
                }
                return;
            }
            if (o32.P(3, "CXCP")) {
                Log.d("CXCP", "Attaching " + list + " from " + this);
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!this.m.contains((jl9) obj)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                ((jl9) obj2).v();
            }
            if (this.m.addAll(list) && !a(i81.N0(this.m, this.n))) {
                m();
                this.e.a(i81.s1(this.m));
                j(this.m);
            }
            if (this.p) {
                int size2 = arrayList.size();
                while (i < size2) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((jl9) obj3).s();
                }
            } else {
                this.r.addAll(arrayList);
            }
        }
    }

    public final Object d(vt8 vt8Var) {
        List listS1;
        synchronized (this.l) {
            e();
            this.s.z();
            listS1 = i81.s1(this.w);
        }
        Object objT0 = oz.t0(listS1, vt8Var);
        return objT0 == jm1.X ? objT0 : dj9.a;
    }

    public final void e() {
        t14 t14VarB;
        rl9 rl9VarG = g();
        this.v = null;
        wn0 wn0Var = this.b;
        yo0 yo0Var = (yo0) this.h.get();
        wn0Var.getClass();
        yo0Var.getClass();
        synchronized (wn0Var.b) {
            try {
                if (wn0Var.f) {
                    ArrayList arrayList = wn0Var.d;
                    lp0 lp0Var = (lp0) y76.X(yo0Var);
                    String str = lp0Var != null ? ((uk0) lp0Var).X : null;
                    vo0 vo0Var = str != null ? new vo0(str) : null;
                    if (vo0Var == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    arrayList.remove(vo0Var.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (rl9VarG != null) {
            if (rl9VarG.h.a()) {
                rl9VarG.c.close();
                t14VarB = rr5.Y(rl9VarG.b.e, null, null, new ql9(null, rl9VarG), 3);
            } else {
                t14VarB = l6a.b(dj9.a);
            }
            this.w.add(t14VarB);
            t14VarB.n0(new rm8((Object) this, (Object) t14VarB, (byte) 24));
        }
        synchronized (this.l) {
        }
    }

    public final void f(List list) {
        synchronized (this.l) {
            if (list.isEmpty()) {
                if (o32.P(5, "CXCP")) {
                    Log.w("CXCP", "Detaching [] from " + this + " (Ignored)");
                }
                return;
            }
            if (o32.P(3, "CXCP")) {
                Log.d("CXCP", "Detaching " + list + " from " + this);
            }
            this.n.removeAll(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jl9 jl9Var = (jl9) it.next();
                if (this.m.contains(jl9Var)) {
                    jl9Var.w();
                }
            }
            if (this.m.removeAll(list)) {
                if (a(i81.N0(this.m, this.n))) {
                    return;
                }
                if (this.m.isEmpty()) {
                    this.d.d(false);
                    this.e.a(ge2.X);
                } else {
                    m();
                    this.e.a(i81.s1(this.m));
                }
                j(this.m);
            }
            this.r.removeAll(list);
        }
    }

    public final rl9 g() {
        nr1 nr1Var = this.v;
        if (nr1Var != null) {
            return (rl9) nr1Var.m.get();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int h() {
        boolean z;
        synchronized (this.l) {
            wn0 wn0Var = this.b;
            synchronized (wn0Var.b) {
                z = wn0Var.e;
            }
            return z == 2 ? 1 : 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0346 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01a3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(LinkedHashSet linkedHashSet) {
        int i;
        ArrayList arrayList;
        int size;
        int i2;
        ms8 ms8Var;
        boolean z;
        boolean z2;
        int i3;
        boolean zA;
        im9 im9Var;
        jl9 jl9Var;
        Size sizeC;
        z30 z30Var;
        int i4;
        List listY;
        int i5 = 0;
        Integer num = 0;
        if (((Boolean) this.i.X.a(es0.p0, Boolean.TRUE)).booleanValue() && !linkedHashSet.isEmpty()) {
            Iterator it = linkedHashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                jl9 jl9Var2 = (jl9) it.next();
                wi5 wi5Var = this.s;
                if (!tt3.o0(jl9Var2, wi5Var)) {
                    List listB = jl9Var2.s.b();
                    listB.getClass();
                    if (!listB.isEmpty()) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : this.m) {
                            if (!tt3.o0((jl9) obj, wi5Var)) {
                                arrayList2.add(obj);
                            }
                        }
                        if (!arrayList2.isEmpty() && !arrayList2.isEmpty()) {
                            ky7 ky7Var = new ky7();
                            int size2 = arrayList2.size();
                            int i6 = i5;
                            while (i6 < size2) {
                                Object obj2 = arrayList2.get(i6);
                                i6++;
                                ky7Var.a(((jl9) obj2).s);
                            }
                            ly7 ly7VarB = ky7Var.b();
                            List listUnmodifiableList = Collections.unmodifiableList(ly7VarB.g.a);
                            listUnmodifiableList.getClass();
                            List listB2 = ly7VarB.b();
                            listB2.getClass();
                            if (!listB2.isEmpty()) {
                                if (listB2.isEmpty()) {
                                    i = 1;
                                    boolean zIsEmpty = listUnmodifiableList.isEmpty();
                                    if (i == 0 || zIsEmpty) {
                                        if (wi5Var.c() == null) {
                                            wi5Var.I();
                                        }
                                        arrayList = new ArrayList();
                                        size = arrayList2.size();
                                        i2 = i5;
                                        while (true) {
                                            ms8Var = this.k;
                                            if (i2 < size) {
                                                z = i5;
                                                z2 = true;
                                                break;
                                            }
                                            Object obj3 = arrayList2.get(i2);
                                            i2++;
                                            jl9Var = (jl9) obj3;
                                            sizeC = jl9Var.c();
                                            z30Var = jl9Var.i;
                                            if (sizeC == null || z30Var == null) {
                                                break;
                                            }
                                            rs8 rs8VarP = ms8Var.p(h(), jl9Var.h.b(), sizeC, jl9Var.h.n());
                                            int iB = jl9Var.h.b();
                                            sb2 sb2Var = z30Var.c;
                                            if (jl9Var instanceof eo8) {
                                                im9 im9Var2 = ((eo8) jl9Var).h;
                                                im9Var2.getClass();
                                                i4 = i5;
                                                listY = (List) ((fo8) im9Var2).d(fo8.Y);
                                                listY.getClass();
                                            } else {
                                                i4 = i5;
                                                listY = r55.Y(jl9Var.h.o());
                                            }
                                            List list = listY;
                                            wg1 wg1VarV = z30Var.f;
                                            if (wg1VarV == null) {
                                                wg1VarV = mq5.v();
                                            }
                                            wg1 wg1Var = wg1VarV;
                                            int i7 = z30Var.d;
                                            Range range = z30Var.e;
                                            Boolean bool = (Boolean) jl9Var.h.a(im9.U, Boolean.FALSE);
                                            Objects.requireNonNull(bool);
                                            arrayList.add(new d30(rs8VarP, iB, sizeC, sb2Var, list, wg1Var, i7, range, bool.booleanValue(), jl9Var.h.r(sizeC)));
                                            i5 = i4;
                                        }
                                        z = i5;
                                        z2 = true;
                                        if (o32.P(5, "CXCP")) {
                                            Log.w("CXCP", "Invalid surface resolution or stream spec is found.");
                                        }
                                        arrayList.clear();
                                        if (arrayList.isEmpty()) {
                                            ArrayList arrayList3 = new ArrayList();
                                            int size3 = arrayList2.size();
                                            int i8 = z;
                                            while (i8 < size3) {
                                                Object obj4 = arrayList2.get(i8);
                                                i8++;
                                                jl9 jl9Var3 = (jl9) obj4;
                                                im9 im9Var3 = jl9Var3.h;
                                                Integer num2 = (Integer) im9Var3.a(bk3.r, num);
                                                List listUnmodifiableList2 = num2.intValue() != 0 ? Collections.unmodifiableList(Arrays.asList(Integer.valueOf(im9Var3.b()), num2)) : Collections.singletonList(Integer.valueOf(im9Var3.b()));
                                                listUnmodifiableList2.getClass();
                                                List listB3 = jl9Var3.s.b();
                                                listB3.getClass();
                                                int i9 = z;
                                                for (Object obj5 : listB3) {
                                                    int i10 = i9 + 1;
                                                    if (i9 < 0) {
                                                        r55.l0();
                                                        throw null;
                                                    }
                                                    oz1 oz1Var = (oz1) obj5;
                                                    Integer num3 = num;
                                                    Integer num4 = (Integer) ((i9 < 0 || i9 >= listUnmodifiableList2.size()) ? (Integer) i81.J0(listUnmodifiableList2) : listUnmodifiableList2.get(i9));
                                                    int iH = h();
                                                    num4.getClass();
                                                    int iIntValue = num4.intValue();
                                                    Size size4 = oz1Var.h;
                                                    size4.getClass();
                                                    arrayList3.add(ms8Var.p(iH, iIntValue, size4, jl9Var3.h.n()));
                                                    i9 = i10;
                                                    num = num3;
                                                    size3 = size3;
                                                }
                                            }
                                            int iH2 = h();
                                            Iterator it2 = this.t.u(arrayList, r55.Y(wi5Var.h), r55.Y(num)).entrySet().iterator();
                                            while (true) {
                                                if (!it2.hasNext()) {
                                                    i3 = 8;
                                                    break;
                                                }
                                                i3 = 10;
                                                if (((sb2) ((Map.Entry) it2.next()).getValue()).b == 10) {
                                                    break;
                                                }
                                            }
                                            int i11 = i3;
                                            boolean zA2 = jp8.a(arrayList2);
                                            mt9 mt9VarI = jp8.i(arrayList2, new nk9((byte) 4));
                                            ArrayList arrayList4 = new ArrayList();
                                            int size5 = arrayList2.size();
                                            int i12 = z;
                                            while (i12 < size5) {
                                                Object obj6 = arrayList2.get(i12);
                                                i12++;
                                                if (obj6 instanceof tj3) {
                                                    arrayList4.add(obj6);
                                                }
                                            }
                                            tj3 tj3Var = (tj3) i81.L0(arrayList4);
                                            boolean z3 = (tj3Var == null || (im9Var = tj3Var.h) == null || im9Var.b() != 4101) ? z : z2;
                                            Range range2 = z30.h;
                                            range2.getClass();
                                            ls8 ls8Var = new ls8(iH2, i11, zA2, mt9VarI, z3, false, false, false, range2, false);
                                            ArrayList arrayList5 = new ArrayList();
                                            arrayList5.addAll(arrayList3);
                                            int iH3 = h();
                                            int iB2 = wi5Var.h.b();
                                            Size sizeC2 = wi5Var.c();
                                            sizeC2.getClass();
                                            arrayList5.add(ms8Var.p(iH3, iB2, sizeC2, wi5Var.h.n()));
                                            ge2 ge2Var = ge2.X;
                                            zA = this.k.a(ls8Var, arrayList5, he2.X, ge2Var, ge2Var);
                                            if (o32.P(3, "CXCP")) {
                                                Log.d("CXCP", "Combination of " + arrayList3 + " + " + wi5Var + " is supported: " + zA);
                                            }
                                        } else {
                                            zA = z;
                                        }
                                        return !zA ? z2 : z;
                                    }
                                } else {
                                    Iterator it3 = listB2.iterator();
                                    while (it3.hasNext()) {
                                        if (!tt3.o0(((oz1) it3.next()).j, MediaCodec.class)) {
                                            i = i5;
                                            break;
                                        }
                                    }
                                    i = 1;
                                    boolean zIsEmpty2 = listUnmodifiableList.isEmpty();
                                    if (i == 0) {
                                    }
                                    if (wi5Var.c() == null) {
                                    }
                                    arrayList = new ArrayList();
                                    size = arrayList2.size();
                                    i2 = i5;
                                    while (true) {
                                        ms8Var = this.k;
                                        if (i2 < size) {
                                        }
                                        wg1 wg1Var2 = wg1VarV;
                                        int i72 = z30Var.d;
                                        Range range3 = z30Var.e;
                                        Boolean bool2 = (Boolean) jl9Var.h.a(im9.U, Boolean.FALSE);
                                        Objects.requireNonNull(bool2);
                                        arrayList.add(new d30(rs8VarP, iB, sizeC, sb2Var, list, wg1Var2, i72, range3, bool2.booleanValue(), jl9Var.h.r(sizeC)));
                                        i5 = i4;
                                    }
                                    z = i5;
                                    z2 = true;
                                    if (o32.P(5, "CXCP")) {
                                    }
                                    arrayList.clear();
                                    if (arrayList.isEmpty()) {
                                    }
                                    if (!zA) {
                                    }
                                }
                            }
                        }
                    }
                }
                num = num;
                i5 = i5;
            }
        }
        return i5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(LinkedHashSet linkedHashSet) {
        e();
        List listS1 = i81.s1(linkedHashSet);
        Object[] objArr = 0;
        if (listS1.isEmpty()) {
            for (ol9 ol9Var : this.x) {
                ol9Var.b(null);
                ol9Var.reset();
            }
            return;
        }
        if (!this.p) {
            Iterator it = this.x.iterator();
            while (it.hasNext()) {
                ((ol9) it.next()).b(null);
            }
        }
        synchronized (this.l) {
        }
        ny7 ny7Var = new ny7(listS1, this.q);
        no0 no0Var = this.j;
        gs7 gs7Var = this.u;
        sq0 sq0Var = this.f;
        synchronized (this.l) {
        }
        no0Var.getClass();
        gs7Var.getClass();
        sq0Var.getClass();
        q63 q63Var = new q63(sq0Var);
        ll9 ll9Var = new ll9(gs7Var, q63Var, ny7Var, new sw8(new dv8(ny7Var, no0Var, q63Var, (byte) 4)));
        if (!this.p) {
            wn0 wn0Var = this.b;
            yo0 yo0Var = (yo0) this.h.get();
            wn0Var.getClass();
            yo0Var.getClass();
            synchronized (wn0Var.b) {
                try {
                    if (wn0Var.f) {
                        ArrayList arrayList = wn0Var.d;
                        lp0 lp0Var = (lp0) y76.X(yo0Var);
                        String str = lp0Var != null ? ((uk0) lp0Var).X : null;
                        vo0 vo0Var = str != null ? new vo0(str) : null;
                        if (vo0Var == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        arrayList.add(vo0Var.a);
                        synchronized (wn0Var.b) {
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        lr1 lr1Var = (lr1) this.c.get();
        lr1Var.getClass();
        this.v = new nr1(lr1Var.a, lr1Var.b, ll9Var);
        rl9 rl9VarG = g();
        if (rl9VarG == null) {
            qi0.p("Required value was null.");
            return;
        }
        rr5.Y(rl9VarG.b.e, null, null, new hr((ek1) (objArr == true ? 1 : 0), (Object) rl9VarG, (byte) 20), 3);
        Iterator it2 = this.x.iterator();
        while (it2.hasNext()) {
            ((ol9) it2.next()).b(rl9VarG.c);
        }
        rr5.Y(rl9VarG.b.e, null, null, new ql9(null, rl9VarG, this.o), 3);
        l(i81.N0(this.m, this.n));
        if (o32.P(3, "CXCP")) {
            Log.d("CXCP", "Notifying " + this.r + " camera control ready");
        }
        Iterator it3 = this.r.iterator();
        while (it3.hasNext()) {
            ((jl9) it3.next()).s();
        }
        this.r.clear();
    }

    public final void k() {
        if (this.m.isEmpty()) {
            return;
        }
        LinkedHashSet linkedHashSetN0 = i81.N0(this.m, this.n);
        if (((Boolean) this.i.X.a(es0.p0, Boolean.TRUE)).booleanValue() && !this.m.contains(this.s) && i(linkedHashSetN0)) {
            b();
            return;
        }
        if (!linkedHashSetN0.contains(this.s) || i(linkedHashSetN0)) {
            l(linkedHashSetN0);
            return;
        }
        wi5 wi5Var = this.s;
        wi5Var.getClass();
        synchronized (this.l) {
            if (this.n.remove(wi5Var)) {
                k();
            }
        }
        f(r55.Y(wi5Var));
        wi5Var.D((ep0) this.g.get());
    }

    public final void l(LinkedHashSet linkedHashSet) {
        rl9 rl9VarG = g();
        if (rl9VarG != null) {
            rl9VarG.c.f(linkedHashSet, this.q);
            for (ol9 ol9Var : this.x) {
                if (ol9Var instanceof mm9) {
                    ((mm9) ol9Var).a(linkedHashSet);
                }
            }
        }
    }

    public final void m() {
        boolean z = false;
        LinkedHashSet linkedHashSet = this.m;
        if (linkedHashSet == null || !linkedHashSet.isEmpty()) {
            Iterator it = linkedHashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((Boolean) ((jl9) it.next()).h.a(im9.W, Boolean.FALSE)).booleanValue()) {
                    z = true;
                    break;
                }
            }
        }
        this.d.d(z);
    }

    public final String toString() {
        return "UseCaseManager<" + this.j + ">";
    }
}
