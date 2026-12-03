package defpackage;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bi5 extends vf1 {
    public static final fc5 s;
    public final ga0[] k;
    public final ArrayList l;
    public final la9[] m;
    public final ArrayList n;
    public final zh0 o;
    public int p;
    public long[][] q;
    public e71 r;

    static {
        tb5 tb5Var = new tb5();
        tb5Var.a = "MergingMediaSource";
        s = tb5Var.a();
    }

    public bi5(ga0... ga0VarArr) {
        zh0 zh0Var = new zh0((byte) 28);
        this.k = ga0VarArr;
        this.o = zh0Var;
        this.n = new ArrayList(Arrays.asList(ga0VarArr));
        this.p = -1;
        this.l = new ArrayList(ga0VarArr.length);
        for (int i = 0; i < ga0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new la9[ga0VarArr.length];
        this.q = new long[0][];
        new HashMap();
        dt1.J(8, "expectedKeys");
        dt1.J(2, "expectedValuesPerKey");
        tc1 tc1VarB = tc1.b(8);
        ap5 ap5Var = new ap5();
        dt1.J(2, "expectedValuesPerKey");
        new bp5(tc1VarB).k0 = ap5Var;
    }

    @Override // defpackage.ga0
    public final boolean a(fc5 fc5Var) {
        ga0[] ga0VarArr = this.k;
        return ga0VarArr.length > 0 && ga0VarArr[0].a(fc5Var);
    }

    @Override // defpackage.ga0
    public final gd5 b(tf5 tf5Var, be beVar, long j) {
        ga0[] ga0VarArr = this.k;
        int length = ga0VarArr.length;
        gd5[] gd5VarArr = new gd5[length];
        la9[] la9VarArr = this.m;
        int iB = la9VarArr[0].b(tf5Var.a);
        for (int i = 0; i < length; i++) {
            tf5 tf5VarA = tf5Var.a(la9VarArr[i].l(iB));
            gd5VarArr[i] = ga0VarArr[i].b(tf5VarA, beVar, j - this.q[iB][i]);
            ((List) this.l.get(i)).add(new ai5(tf5VarA, gd5VarArr[i]));
        }
        return new zh5(this.o, this.q[iB], gd5VarArr);
    }

    @Override // defpackage.ga0
    public final fc5 h() {
        ga0[] ga0VarArr = this.k;
        return ga0VarArr.length > 0 ? ga0VarArr[0].h() : s;
    }

    @Override // defpackage.vf1, defpackage.ga0
    public final void j() throws e71 {
        e71 e71Var = this.r;
        if (e71Var != null) {
            throw e71Var;
        }
        super.j();
    }

    @Override // defpackage.ga0
    public final void m(wu1 wu1Var) {
        this.j = wu1Var;
        this.i = ao9.m(null);
        int i = 0;
        while (true) {
            ga0[] ga0VarArr = this.k;
            if (i >= ga0VarArr.length) {
                return;
            }
            y(Integer.valueOf(i), ga0VarArr[i]);
            i++;
        }
    }

    @Override // defpackage.ga0
    public final void o(gd5 gd5Var) {
        zh5 zh5Var = (zh5) gd5Var;
        int i = 0;
        while (true) {
            ga0[] ga0VarArr = this.k;
            if (i >= ga0VarArr.length) {
                return;
            }
            List list = (List) this.l.get(i);
            boolean[] zArr = zh5Var.Y;
            gd5[] gd5VarArr = zh5Var.X;
            gd5 gd5Var2 = zArr[i] ? ((i99) gd5VarArr[i]).X : gd5VarArr[i];
            int i2 = 0;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                }
                if (((ai5) list.get(i2)).b.equals(gd5Var2)) {
                    list.remove(i2);
                    break;
                }
                i2++;
            }
            ga0VarArr[i].o(zh5Var.Y[i] ? ((i99) gd5VarArr[i]).X : gd5VarArr[i]);
            i++;
        }
    }

    @Override // defpackage.vf1, defpackage.ga0
    public final void q() {
        super.q();
        Arrays.fill(this.m, (Object) null);
        this.p = -1;
        this.r = null;
        ArrayList arrayList = this.n;
        arrayList.clear();
        Collections.addAll(arrayList, this.k);
    }

    @Override // defpackage.ga0
    public final void t(fc5 fc5Var) {
        this.k[0].t(fc5Var);
    }

    @Override // defpackage.vf1
    public final tf5 u(Object obj, tf5 tf5Var) {
        int iIntValue = ((Integer) obj).intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(iIntValue);
        for (int i = 0; i < list.size(); i++) {
            if (((ai5) list.get(i)).a.equals(tf5Var)) {
                return ((ai5) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override // defpackage.vf1
    public final void x(Object obj, ga0 ga0Var, la9 la9Var) {
        int iH;
        Integer num = (Integer) obj;
        if (this.r != null) {
            return;
        }
        if (this.p == -1) {
            iH = la9Var.h();
            this.p = iH;
        } else {
            int iH2 = la9Var.h();
            int i = this.p;
            if (iH2 != i) {
                this.r = new e71();
                return;
            }
            iH = i;
        }
        int length = this.q.length;
        la9[] la9VarArr = this.m;
        if (length == 0) {
            this.q = (long[][]) Array.newInstance((Class<?>) Long.TYPE, iH, la9VarArr.length);
        }
        ArrayList arrayList = this.n;
        arrayList.remove(ga0Var);
        la9VarArr[num.intValue()] = la9Var;
        if (arrayList.isEmpty()) {
            n(la9VarArr[0]);
        }
    }
}
