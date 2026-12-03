package defpackage;

import android.util.Pair;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jd5 {
    public final ku1 c;
    public final dx8 d;
    public final vl1 e;
    public long f;
    public int g;
    public boolean h;
    public hd5 i;
    public hd5 j;
    public hd5 k;
    public hd5 l;
    public hd5 m;
    public int n;
    public Object o;
    public long p;
    public final ia9 a = new ia9();
    public final ka9 b = new ka9();
    public ArrayList q = new ArrayList();

    public jd5(ku1 ku1Var, dx8 dx8Var, vl1 vl1Var) {
        this.c = ku1Var;
        this.d = dx8Var;
        this.e = vl1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static tf5 o(la9 la9Var, Object obj, long j, long j2, ka9 ka9Var, ia9 ia9Var) {
        la9Var.g(obj, ia9Var);
        la9Var.n(ia9Var.c, ka9Var);
        int iB = la9Var.b(obj);
        Object obj2 = obj;
        while (true) {
            int i = ia9Var.g.a;
            if (i == 0) {
                break;
            }
            if ((i == 1 && ia9Var.g(0)) || !ia9Var.h(ia9Var.g.d)) {
                break;
            }
            long j3 = 0;
            if (ia9Var.c(0L) != -1) {
                break;
            }
            if (ia9Var.d != 0) {
                int i2 = i - (ia9Var.g(i + (-1)) ? 2 : 1);
                for (int i3 = 0; i3 <= i2; i3++) {
                    j3 += ia9Var.g.a(i3).j;
                }
                if (ia9Var.d > j3) {
                    break;
                }
                if (iB > ka9Var.m) {
                    break;
                }
                la9Var.f(iB, ia9Var, true);
                obj2 = ia9Var.b;
                obj2.getClass();
                iB++;
            }
        }
        la9Var.g(obj2, ia9Var);
        int iC = ia9Var.c(j);
        return iC == -1 ? new tf5(ia9Var.b(j), j2, obj2) : new tf5(obj2, iC, ia9Var.f(iC), j2, -1);
    }

    public final hd5 a() {
        hd5 hd5Var = this.i;
        if (hd5Var == null) {
            return null;
        }
        if (hd5Var == this.j) {
            this.j = hd5Var.m;
        }
        if (hd5Var == this.k) {
            this.k = hd5Var.m;
        }
        hd5Var.i();
        int i = this.n - 1;
        this.n = i;
        if (i == 0) {
            this.l = null;
            hd5 hd5Var2 = this.i;
            this.o = hd5Var2.b;
            this.p = hd5Var2.g.a.d;
        }
        this.i = this.i.m;
        l();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        hd5 hd5Var = this.i;
        hd5Var.getClass();
        this.o = hd5Var.b;
        this.p = hd5Var.g.a.d;
        while (hd5Var != null) {
            hd5Var.i();
            hd5Var = hd5Var.m;
        }
        this.i = null;
        this.l = null;
        this.j = null;
        this.k = null;
        this.n = 0;
        l();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006b A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final id5 c(la9 la9Var, hd5 hd5Var, long j) {
        la9 la9Var2;
        Object obj;
        long j2;
        long j3;
        ia9 ia9Var;
        ka9 ka9Var;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        long jMax;
        Pair pairJ;
        ka9 ka9Var2;
        long j9;
        id5 id5Var = hd5Var.g;
        tf5 tf5Var = id5Var.a;
        long j10 = id5Var.d;
        int iB = la9Var.b(tf5Var.a);
        int i = this.g;
        boolean z = this.h;
        ia9 ia9Var2 = this.a;
        ka9 ka9Var3 = this.b;
        int iD = la9Var.d(iB, ia9Var2, ka9Var3, i, z);
        if (iD == -1) {
            return null;
        }
        int i2 = la9Var.f(iD, ia9Var2, true).c;
        Object obj2 = ia9Var2.b;
        obj2.getClass();
        long j11 = tf5Var.d;
        if (la9Var.m(i2, ka9Var3, 0L).l == iD) {
            int i3 = ia9Var2.c;
            if (ia9Var2.d != -9223372036854775807L) {
                jMax = -9223372036854775807L;
                pairJ = la9Var.j(ka9Var3, ia9Var2, i2, -9223372036854775807L, jMax);
                if (pairJ != null) {
                    return null;
                }
                Object obj3 = pairJ.first;
                long jLongValue = ((Long) pairJ.second).longValue();
                hd5 hd5Var2 = hd5Var.m;
                if (hd5Var2 == null || !hd5Var2.b.equals(obj3)) {
                    long jQ = q(obj3);
                    if (jQ == -1) {
                        jQ = this.f;
                        ka9Var2 = ka9Var3;
                        this.f = jQ + 1;
                    } else {
                        ka9Var2 = ka9Var3;
                    }
                    la9Var2 = la9Var;
                    obj = obj3;
                    j3 = -9223372036854775807L;
                    j2 = jQ;
                    j9 = jMax;
                    ka9Var = ka9Var2;
                    ia9Var = ia9Var2;
                } else {
                    long j12 = hd5Var2.g.a.d;
                    la9Var2 = la9Var;
                    j3 = -9223372036854775807L;
                    j9 = jMax;
                    ka9Var = ka9Var3;
                    ia9Var = ia9Var2;
                    obj = obj3;
                    j2 = j12;
                }
                j4 = jLongValue;
                j5 = j9;
            } else {
                la9Var.n(i3, ka9Var3);
                if (ka9Var3.g && !ka9Var3.i) {
                    jMax = Math.max(0L, j);
                }
                pairJ = la9Var.j(ka9Var3, ia9Var2, i2, -9223372036854775807L, jMax);
                if (pairJ != null) {
                }
            }
        } else {
            la9Var2 = la9Var;
            obj = obj2;
            j2 = j11;
            j3 = 0;
            ia9Var = ia9Var2;
            ka9Var = ka9Var3;
            j4 = 0;
            j5 = -9223372036854775807L;
        }
        tf5 tf5VarO = o(la9Var2, obj, j4, j2, ka9Var, ia9Var);
        if (j3 == -9223372036854775807L || j10 == -9223372036854775807L) {
            j6 = j4;
            j7 = j5;
            j8 = j3;
        } else {
            int i4 = la9Var2.g(tf5Var.a, ia9Var).g.a;
            int i5 = ia9Var.g.d;
            boolean z2 = i4 > 0 && ia9Var.h(i5) && (i4 > 1 || ia9Var.d(i5) != Long.MIN_VALUE);
            if (tf5VarO.b() && z2) {
                j6 = j4;
                j8 = j10;
                j7 = j5;
            } else {
                if (z2) {
                    j6 = j10;
                }
                j7 = j5;
                j8 = j3;
            }
        }
        return e(la9Var2, tf5VarO, j8, j6, j7);
    }

    public final id5 d(la9 la9Var, hd5 hd5Var, long j) {
        la9 la9Var2;
        id5 id5Var = hd5Var.g;
        long j2 = (hd5Var.p + id5Var.f) - j;
        if (id5Var.i) {
            return c(la9Var, hd5Var, j2);
        }
        tf5 tf5Var = id5Var.a;
        Object obj = tf5Var.a;
        int i = tf5Var.e;
        ia9 ia9Var = this.a;
        la9Var.g(obj, ia9Var);
        boolean z = id5Var.h;
        if (!tf5Var.b()) {
            if (i != -1 && ia9Var.g(i)) {
                return c(la9Var, hd5Var, j2);
            }
            int iF = ia9Var.f(i);
            boolean z2 = ia9Var.h(i) && ia9Var.e(i, iF) == 3;
            if (iF != ia9Var.g.a(i).b && !z2) {
                return f(la9Var, tf5Var.a, tf5Var.e, iF, id5Var.f, tf5Var.d, z);
            }
            la9Var.g(obj, ia9Var);
            long jD = ia9Var.d(i);
            return g(la9Var, tf5Var.a, jD == Long.MIN_VALUE ? ia9Var.d : ia9Var.g.a(i).j + jD, -9223372036854775807L, id5Var.f, tf5Var.d, false);
        }
        int i2 = tf5Var.b;
        int i3 = ia9Var.g.a(i2).b;
        if (i3 == -1) {
            return null;
        }
        int iA = ia9Var.g.a(i2).a(tf5Var.c);
        if (iA < i3) {
            return f(la9Var, tf5Var.a, i2, iA, id5Var.d, tf5Var.d, z);
        }
        long jLongValue = id5Var.d;
        long jMax = -9223372036854775807L;
        if (jLongValue == -9223372036854775807L) {
            int i4 = ia9Var.c;
            long j3 = ia9Var.d;
            ka9 ka9Var = this.b;
            if (j3 == -9223372036854775807L) {
                la9Var.n(i4, ka9Var);
                if (ka9Var.g && !ka9Var.i) {
                    jMax = Math.max(0L, j2);
                }
            }
            long j4 = jMax;
            la9Var2 = la9Var;
            Pair pairJ = la9Var2.j(ka9Var, ia9Var, ia9Var.c, -9223372036854775807L, j4);
            if (pairJ == null) {
                return null;
            }
            jLongValue = ((Long) pairJ.second).longValue();
            jMax = j4;
        } else {
            la9Var2 = la9Var;
        }
        int i5 = tf5Var.b;
        la9Var2.g(obj, ia9Var);
        long jD2 = ia9Var.d(i5);
        return g(la9Var2, tf5Var.a, Math.max(jD2 == Long.MIN_VALUE ? ia9Var.d : ia9Var.g.a(i5).j + jD2, jLongValue), jMax, id5Var.d, tf5Var.d, z);
    }

    public final id5 e(la9 la9Var, tf5 tf5Var, long j, long j2, long j3) {
        la9Var.g(tf5Var.a, this.a);
        boolean zB = tf5Var.b();
        Object obj = tf5Var.a;
        return zB ? f(la9Var, obj, tf5Var.b, tf5Var.c, j, tf5Var.d, false) : g(la9Var, obj, j2, j3, j, tf5Var.d, false);
    }

    public final id5 f(la9 la9Var, Object obj, int i, int i2, long j, long j2, boolean z) {
        tf5 tf5Var = new tf5(obj, i, i2, j2, -1);
        ia9 ia9Var = this.a;
        long jA = la9Var.g(obj, ia9Var).a(i, i2);
        long jMax = i2 == ia9Var.f(i) ? ia9Var.g.b : 0L;
        boolean zH = ia9Var.h(i);
        if (jA != -9223372036854775807L && jMax >= jA) {
            jMax = Math.max(0L, jA - 1);
        }
        return new id5(tf5Var, jMax, -9223372036854775807L, j, -9223372036854775807L, jA, z, zH, false, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final id5 g(la9 la9Var, Object obj, long j, long j2, long j3, long j4, boolean z) {
        ea eaVarA;
        int i;
        boolean z2;
        long j5;
        long jD;
        long j6;
        long jMax;
        ia9 ia9Var = this.a;
        la9Var.g(obj, ia9Var);
        int iB = ia9Var.b(j);
        int i2 = 1;
        if (iB == -1) {
            ga gaVar = ia9Var.g;
            if (gaVar.a <= 0 || !ia9Var.h(gaVar.d)) {
                z2 = false;
                break;
            }
            z2 = true;
        } else if (ia9Var.h(iB) && ia9Var.d(iB) == ia9Var.d && (i = (eaVarA = ia9Var.g.a(iB)).b) != -1) {
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = eaVarA.f[i3];
                if (i4 == 0 || i4 == 1) {
                    z2 = false;
                    break;
                }
            }
            z2 = true;
            iB = -1;
        }
        tf5 tf5Var = new tf5(iB, j4, obj);
        boolean z3 = !tf5Var.b() && iB == -1;
        boolean zJ = j(la9Var, tf5Var);
        boolean zI = i(la9Var, tf5Var, z3);
        boolean z4 = (iB == -1 || !ia9Var.h(iB) || ia9Var.g(iB)) ? false : true;
        boolean z5 = iB != -1 && ia9Var.g(iB) && ia9Var.h(iB);
        if (iB == -1 || z5) {
            if (!z2) {
                j5 = -9223372036854775807L;
                j6 = (j5 != -9223372036854775807L || j5 == Long.MIN_VALUE) ? ia9Var.d : j5;
                if (j6 != -9223372036854775807L || j < j6) {
                    jMax = j;
                } else {
                    if (!zI && z2) {
                        i2 = 0;
                    }
                    jMax = Math.max(0L, j6 - i2);
                }
                return new id5(tf5Var, jMax, j2, j3, j5, j6, z, z4, z3, zJ, zI);
            }
            jD = ia9Var.d;
        } else {
            jD = ia9Var.d(iB);
        }
        j5 = jD;
        if (j5 != -9223372036854775807L) {
        }
        if (j6 != -9223372036854775807L) {
            jMax = j;
        }
        return new id5(tf5Var, jMax, j2, j3, j5, j6, z, z4, z3, zJ, zI);
    }

    public final id5 h(la9 la9Var, id5 id5Var) {
        boolean z;
        tf5 tf5Var = id5Var.a;
        int i = tf5Var.e;
        boolean zH = false;
        boolean z2 = !tf5Var.b() && i == -1;
        int i2 = tf5Var.b;
        boolean zJ = j(la9Var, tf5Var);
        boolean zI = i(la9Var, tf5Var, z2);
        Object obj = tf5Var.a;
        ia9 ia9Var = this.a;
        la9Var.g(obj, ia9Var);
        long jD = (tf5Var.b() || i == -1) ? -9223372036854775807L : ia9Var.d(i);
        long jA = tf5Var.b() ? ia9Var.a(i2, tf5Var.c) : (jD == -9223372036854775807L || jD == Long.MIN_VALUE) ? ia9Var.d : jD;
        if (!tf5Var.b()) {
            if (i != -1 && ia9Var.h(i)) {
                z = true;
            }
            return new id5(tf5Var, id5Var.b, id5Var.c, id5Var.d, jD, jA, id5Var.g, z, z2, zJ, zI);
        }
        zH = ia9Var.h(i2);
        z = zH;
        return new id5(tf5Var, id5Var.b, id5Var.c, id5Var.d, jD, jA, id5Var.g, z, z2, zJ, zI);
    }

    public final boolean i(la9 la9Var, tf5 tf5Var, boolean z) {
        int iB = la9Var.b(tf5Var.a);
        ia9 ia9Var = this.a;
        int i = la9Var.f(iB, ia9Var, false).c;
        ka9 ka9Var = this.b;
        return !la9Var.m(i, ka9Var, 0L).g && la9Var.d(iB, ia9Var, ka9Var, this.g, this.h) == -1 && z;
    }

    public final boolean j(la9 la9Var, tf5 tf5Var) {
        boolean z = !tf5Var.b() && tf5Var.e == -1;
        Object obj = tf5Var.a;
        if (z) {
            if (la9Var.m(la9Var.g(obj, this.a).c, this.b, 0L).m == la9Var.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void k() {
        hd5 hd5Var = this.m;
        if (hd5Var == null || hd5Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                hd5 hd5Var2 = (hd5) this.q.get(i);
                if (!hd5Var2.h()) {
                    this.m = hd5Var2;
                    return;
                }
            }
        }
    }

    public final void l() {
        cm3 cm3VarJ = fm3.j();
        for (hd5 hd5Var = this.i; hd5Var != null; hd5Var = hd5Var.m) {
            cm3VarJ.c(hd5Var.g.a);
        }
        hd5 hd5Var2 = this.j;
        this.d.f(new g0((Object) this, (Object) cm3VarJ, (Object) (hd5Var2 == null ? null : hd5Var2.g.a), (byte) 19));
    }

    public final void m(long j) {
        hd5 hd5Var = this.l;
        if (hd5Var != null) {
            w02.L(hd5Var.m == null);
            if (hd5Var.e) {
                hd5Var.a.q(j - hd5Var.p);
            }
        }
    }

    public final int n(hd5 hd5Var) {
        hd5Var.getClass();
        int i = 0;
        if (hd5Var != this.l) {
            this.l = hd5Var;
            while (true) {
                hd5Var = hd5Var.m;
                if (hd5Var == null) {
                    break;
                }
                hd5 hd5Var2 = this.j;
                if (hd5Var == hd5Var2) {
                    hd5Var2 = this.i;
                    this.j = hd5Var2;
                    this.k = hd5Var2;
                    i = 3;
                }
                if (hd5Var == this.k) {
                    this.k = hd5Var2;
                    i |= 2;
                }
                hd5Var.i();
                this.n--;
            }
            hd5 hd5Var3 = this.l;
            hd5Var3.getClass();
            if (hd5Var3.m != null) {
                hd5Var3.b();
                hd5Var3.m = null;
                hd5Var3.c();
            }
            l();
        }
        return i;
    }

    public final tf5 p(la9 la9Var, Object obj, long j) {
        long jQ;
        int iB;
        ia9 ia9Var = this.a;
        int i = la9Var.g(obj, ia9Var).c;
        Object obj2 = this.o;
        if (obj2 == null || (iB = la9Var.b(obj2)) == -1 || la9Var.f(iB, ia9Var, false).c != i) {
            hd5 hd5Var = this.i;
            while (true) {
                if (hd5Var == null) {
                    hd5 hd5Var2 = this.i;
                    while (true) {
                        if (hd5Var2 != null) {
                            int iB2 = la9Var.b(hd5Var2.b);
                            if (iB2 != -1 && la9Var.f(iB2, ia9Var, false).c == i) {
                                jQ = hd5Var2.g.a.d;
                                break;
                            }
                            hd5Var2 = hd5Var2.m;
                        } else {
                            jQ = q(obj);
                            if (jQ == -1) {
                                jQ = this.f;
                                this.f = 1 + jQ;
                                if (this.i == null) {
                                    this.o = obj;
                                    this.p = jQ;
                                }
                            }
                        }
                    }
                } else {
                    if (hd5Var.b.equals(obj)) {
                        jQ = hd5Var.g.a.d;
                        break;
                    }
                    hd5Var = hd5Var.m;
                }
            }
        } else {
            jQ = this.p;
        }
        la9Var.g(obj, ia9Var);
        int i2 = ia9Var.c;
        ka9 ka9Var = this.b;
        la9Var.n(i2, ka9Var);
        Object obj3 = obj;
        boolean z = false;
        for (int iB3 = la9Var.b(obj); iB3 >= ka9Var.l; iB3--) {
            la9Var.f(iB3, ia9Var, true);
            boolean z2 = ia9Var.g.a > 0;
            z |= z2;
            if (ia9Var.c(ia9Var.d) != -1) {
                obj3 = ia9Var.b;
                obj3.getClass();
            }
            if (z && (!z2 || ia9Var.d != 0)) {
                break;
            }
        }
        return o(la9Var, obj3, j, jQ, ka9Var, ia9Var);
    }

    public final long q(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            hd5 hd5Var = (hd5) this.q.get(i);
            if (hd5Var.b.equals(obj)) {
                return hd5Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int r(la9 la9Var) {
        la9 la9Var2;
        hd5 hd5Var;
        hd5 hd5Var2 = this.i;
        if (hd5Var2 == null) {
            return 0;
        }
        int iB = la9Var.b(hd5Var2.b);
        while (true) {
            la9Var2 = la9Var;
            iB = la9Var2.d(iB, this.a, this.b, this.g, this.h);
            while (true) {
                hd5Var = hd5Var2.m;
                if (hd5Var == null || hd5Var2.g.i) {
                    break;
                }
                hd5Var2 = hd5Var;
            }
            if (iB == -1 || hd5Var == null || la9Var2.b(hd5Var.b) != iB) {
                break;
            }
            hd5Var2 = hd5Var;
            la9Var = la9Var2;
        }
        int iN = n(hd5Var2);
        hd5Var2.g = h(la9Var2, hd5Var2.g);
        return iN;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int s(la9 la9Var, long j, long j2, long j3) {
        long j4;
        int i;
        id5 id5VarB;
        int i2;
        hd5 hd5Var = this.i;
        hd5 hd5Var2 = null;
        while (hd5Var != null) {
            id5 id5Var = hd5Var.g;
            if (hd5Var2 != null) {
                id5 id5VarD = d(la9Var, hd5Var2, j);
                if (id5VarD != null) {
                    long j5 = id5VarD.b;
                    tf5 tf5Var = id5Var.a;
                    long j6 = id5Var.c;
                    j4 = -9223372036854775807L;
                    long j7 = id5Var.b;
                    i = 0;
                    if (tf5Var.equals(id5VarD.a)) {
                        if (j7 != j5) {
                            if (j6 != -9223372036854775807L) {
                                long j8 = id5VarD.c;
                                if (j8 != -9223372036854775807L) {
                                    if (Math.abs((j5 - j8) - (j7 - j6)) >= 5000000) {
                                    }
                                }
                            }
                        }
                        id5VarB = j7 != j5 ? id5VarD.b(j7, j6) : id5VarD;
                    }
                }
                return n(hd5Var2);
            }
            id5VarB = h(la9Var, id5Var);
            j4 = -9223372036854775807L;
            i = 0;
            long j9 = id5VarB.f;
            long j10 = id5Var.d;
            long j11 = id5Var.f;
            hd5Var.g = id5VarB.a(j10);
            if (j11 != j9) {
                hd5Var.k();
                long j12 = j9 == j4 ? Long.MAX_VALUE : j9 + hd5Var.p;
                int i3 = 1;
                int i4 = (hd5Var != this.j || hd5Var.g.h || (j2 != Long.MIN_VALUE && j2 < j12)) ? i : 1;
                int i5 = (hd5Var != this.k || (j3 != Long.MIN_VALUE && j3 < j12)) ? i : 1;
                int iN = n(hd5Var);
                if (iN != 0) {
                    return iN;
                }
                if (j11 == j4 && id5Var.e == Long.MIN_VALUE) {
                    long j13 = id5VarB.e;
                    if (j13 != j4 && j13 != Long.MIN_VALUE) {
                        i2 = 1;
                    }
                } else {
                    i2 = i;
                }
                if (i4 == 0 || (j11 == j4 && i2 == 0)) {
                    i3 = i;
                }
                return i5 != 0 ? i3 | 2 : i3;
            }
            hd5Var2 = hd5Var;
            hd5Var = hd5Var.m;
        }
        return 0;
    }
}
