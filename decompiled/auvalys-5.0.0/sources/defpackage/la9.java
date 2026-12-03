package defpackage;

import android.util.Pair;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class la9 {
    public static final ha9 a = new ha9();
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = ao9.a;
        b = Integer.toString(0, 36);
        c = Integer.toString(1, 36);
        d = Integer.toString(2, 36);
    }

    public int a(boolean z) {
        return p() ? -1 : 0;
    }

    public int b(Object obj) {
        return obj == y65.i ? 0 : -1;
    }

    public int c(boolean z) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i, ia9 ia9Var, ka9 ka9Var, int i2, boolean z) {
        int i3 = f(i, ia9Var, false).c;
        if (m(i3, ka9Var, 0L).m != i) {
            return i + 1;
        }
        int iE = e(i3, i2, z);
        if (iE == -1) {
            return -1;
        }
        return m(iE, ka9Var, 0L).l;
    }

    public int e(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == c(z)) {
                return -1;
            }
            return i + 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == c(z) ? a(z) : i + 1;
        }
        w57.m();
        return 0;
    }

    public boolean equals(Object obj) {
        int iC;
        if (this != obj) {
            if (obj instanceof la9) {
                la9 la9Var = (la9) obj;
                if (la9Var.o() == o() && la9Var.h() == h()) {
                    ka9 ka9Var = new ka9();
                    ia9 ia9Var = new ia9();
                    ka9 ka9Var2 = new ka9();
                    ia9 ia9Var2 = new ia9();
                    int i = 0;
                    while (true) {
                        if (i >= o()) {
                            int i2 = 0;
                            while (true) {
                                if (i2 >= h()) {
                                    int iA = a(true);
                                    if (iA == la9Var.a(true) && (iC = c(true)) == la9Var.c(true)) {
                                        while (iA != iC) {
                                            int iE = e(iA, 0, true);
                                            if (iE == la9Var.e(iA, 0, true)) {
                                                iA = iE;
                                            }
                                        }
                                    }
                                } else {
                                    if (!f(i2, ia9Var, true).equals(la9Var.f(i2, ia9Var2, true))) {
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        } else {
                            if (!m(i, ka9Var, 0L).equals(la9Var.m(i, ka9Var2, 0L))) {
                                break;
                            }
                            i++;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public ia9 f(int i, ia9 ia9Var, boolean z) {
        ia9Var.i(z ? 0 : null, z ? y65.i : null, 0, -9223372036854775807L, 0L, ga.f, true);
        return ia9Var;
    }

    public ia9 g(Object obj, ia9 ia9Var) {
        return f(b(obj), ia9Var, true);
    }

    public int h() {
        return 1;
    }

    public int hashCode() {
        ka9 ka9Var = new ka9();
        ia9 ia9Var = new ia9();
        int iO = o() + 217;
        for (int i = 0; i < o(); i++) {
            iO = (iO * 31) + m(i, ka9Var, 0L).hashCode();
        }
        int iH = h() + (iO * 31);
        for (int i2 = 0; i2 < h(); i2++) {
            iH = (iH * 31) + f(i2, ia9Var, true).hashCode();
        }
        int iA = a(true);
        while (iA != -1) {
            iH = (iH * 31) + iA;
            iA = e(iA, 0, true);
        }
        return iH;
    }

    public final Pair i(ka9 ka9Var, ia9 ia9Var, int i, long j) {
        Pair pairJ = j(ka9Var, ia9Var, i, j, 0L);
        pairJ.getClass();
        return pairJ;
    }

    public final Pair j(ka9 ka9Var, ia9 ia9Var, int i, long j, long j2) {
        w02.D(i, o());
        m(i, ka9Var, j2);
        if (j == -9223372036854775807L) {
            j = ka9Var.j;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = ka9Var.l;
        f(i2, ia9Var, false);
        while (i2 < ka9Var.m && ia9Var.e != j) {
            int i3 = i2 + 1;
            if (f(i3, ia9Var, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, ia9Var, true);
        long jMin = j - ia9Var.e;
        long j3 = ia9Var.d;
        if (j3 != -9223372036854775807L) {
            jMin = Math.min(jMin, j3 - 1);
        }
        long jMax = Math.max(0L, jMin);
        Object obj = ia9Var.b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(jMax));
    }

    public int k(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == a(z)) {
                return -1;
            }
            return i - 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == a(z) ? c(z) : i - 1;
        }
        w57.m();
        return 0;
    }

    public Object l(int i) {
        return y65.i;
    }

    public ka9 m(int i, ka9 ka9Var, long j) {
        throw new IndexOutOfBoundsException();
    }

    public final void n(int i, ka9 ka9Var) {
        m(i, ka9Var, 0L);
    }

    public int o() {
        return 1;
    }

    public final boolean p() {
        return o() == 0;
    }
}
