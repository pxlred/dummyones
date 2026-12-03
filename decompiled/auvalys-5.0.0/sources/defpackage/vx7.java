package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vx7 implements tx7, dj0 {
    public final String a;
    public final v62 b;
    public final int c;
    public final List d;
    public final HashSet e;
    public final String[] f;
    public final tx7[] g;
    public final List[] h;
    public final boolean[] i;
    public final Map j;
    public final tx7[] k;
    public final sw8 l;

    public vx7(String str, v62 v62Var, int i, List list, l21 l21Var) {
        this.a = str;
        this.b = v62Var;
        this.c = i;
        this.d = l21Var.b;
        ArrayList arrayList = l21Var.c;
        this.e = i81.q1(arrayList);
        byte b = 0;
        this.f = (String[]) arrayList.toArray(new String[0]);
        this.g = oz.d0(l21Var.e);
        this.h = (List[]) l21Var.f.toArray(new List[0]);
        ArrayList arrayList2 = l21Var.g;
        boolean[] zArr = new boolean[arrayList2.size()];
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            zArr[i2] = ((Boolean) obj).booleanValue();
            i2++;
        }
        this.i = zArr;
        String[] strArr = this.f;
        strArr.getClass();
        yo3 yo3Var = new yo3(new x6(strArr, (byte) 9), b);
        ArrayList arrayList3 = new ArrayList(j81.r0(yo3Var, 10));
        Iterator it = yo3Var.iterator();
        while (true) {
            ja2 ja2Var = (ja2) it;
            if (!ja2Var.Y.hasNext()) {
                this.j = q65.m0(arrayList3);
                this.k = oz.d0(list);
                this.l = new sw8(new vy5(this, (byte) 25));
                return;
            }
            xo3 xo3Var = (xo3) ja2Var.next();
            arrayList3.add(new g76(xo3Var.b, Integer.valueOf(xo3Var.a)));
        }
    }

    @Override // defpackage.tx7
    public final String a() {
        return this.a;
    }

    @Override // defpackage.dj0
    public final Set b() {
        return this.e;
    }

    @Override // defpackage.tx7
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.j.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // defpackage.tx7
    public final v62 e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof vx7) {
            tx7 tx7Var = (tx7) obj;
            if (this.a.equals(tx7Var.a()) && Arrays.equals(this.k, ((vx7) obj).k)) {
                int iF = tx7Var.f();
                int i = this.c;
                if (i == iF) {
                    for (int i2 = 0; i2 < i; i2++) {
                        tx7[] tx7VarArr = this.g;
                        if (tt3.o0(tx7VarArr[i2].a(), tx7Var.j(i2).a()) && tt3.o0(tx7VarArr[i2].e(), tx7Var.j(i2).e())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.tx7
    public final int f() {
        return this.c;
    }

    @Override // defpackage.tx7
    public final String g(int i) {
        return this.f[i];
    }

    @Override // defpackage.tx7
    public final List getAnnotations() {
        return this.d;
    }

    public final int hashCode() {
        return ((Number) this.l.getValue()).intValue();
    }

    @Override // defpackage.tx7
    public final List i(int i) {
        return this.h[i];
    }

    @Override // defpackage.tx7
    public final tx7 j(int i) {
        return this.g[i];
    }

    @Override // defpackage.tx7
    public final boolean k(int i) {
        return this.i[i];
    }

    public final String toString() {
        return d6.f0(this);
    }
}
