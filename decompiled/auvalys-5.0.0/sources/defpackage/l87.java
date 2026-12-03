package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l87 {
    public static final l87 n = new l87(m90.X, new long[0], new long[0], -1, new long[24], -1, 0, 0, null, null, 0, 0, 0);
    public final m90 a;
    public final long[] b;
    public final long[] c;
    public final int d;
    public final long[] e;
    public final int f;
    public final int g;
    public final int h;
    public final String i;
    public final long[] j;
    public final int k;
    public final long l;
    public final int m;

    public l87(m90 m90Var, long[] jArr, long[] jArr2, int i, long[] jArr3, int i2, int i3, int i4, String str, long[] jArr4, int i5, long j, int i6) {
        this.a = m90Var;
        this.b = jArr;
        this.c = jArr2;
        this.d = i;
        this.e = jArr3;
        this.f = i2;
        this.g = i3;
        this.h = i4;
        this.i = str;
        this.j = jArr4;
        this.k = i5;
        this.l = j;
        this.m = i6;
    }

    public final boolean a() {
        int i = 0;
        for (long j : this.b) {
            if (j > 0) {
                i++;
            }
        }
        return i >= 2;
    }

    public final int b() {
        Object obj;
        long[] jArr = this.j;
        if (jArr == null) {
            return -1;
        }
        Iterator it = rt.N0(jArr).iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                long j = jArr[((Number) next).intValue()];
                do {
                    Object next2 = it.next();
                    long j2 = jArr[((Number) next2).intValue()];
                    if (j < j2) {
                        next = next2;
                        j = j2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        Integer num = (Integer) obj;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public final long c(int i, int i2) {
        int i3 = ((i % 24) + 24) % 24;
        int i4 = ((i2 % 24) + 24) % 24;
        long j = 0;
        do {
            j += (i3 < 0 || i3 >= 24) ? 0L : this.e[i3];
            i3 = (i3 + 1) % 24;
        } while (i3 != i4);
        return j;
    }
}
