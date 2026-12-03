package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v45 {
    public final b15 a;
    public final List b;
    public final int c;
    public final long[] d;
    public final long[] e;
    public final long[] f;
    public final int[] g;

    public v45(b15 b15Var) {
        long j;
        long j2;
        long jMax;
        long j3;
        b15Var.getClass();
        this.a = b15Var;
        List list = b15Var.a;
        this.b = list;
        int size = list.size();
        this.c = size;
        this.d = new long[size];
        this.e = new long[size];
        this.f = new long[size];
        int i = size - 1;
        long j4 = Long.MAX_VALUE;
        while (true) {
            j = 0;
            if (-1 >= i) {
                break;
            }
            this.d[i] = j4;
            k05 k05Var = (k05) this.b.get(i);
            if (!k05Var.f) {
                long j5 = k05Var.b;
                if (j5 >= 0) {
                    j4 = j5;
                }
            }
            i--;
        }
        int i2 = this.c;
        int i3 = 0;
        while (i3 < i2) {
            k05 k05Var2 = (k05) this.b.get(i3);
            long j6 = this.d[i3];
            long[] jArr = this.e;
            long j7 = k05Var2.b;
            long jMin = k05Var2.c;
            if (j7 < j) {
                jMax = -1;
                j2 = Long.MAX_VALUE;
            } else {
                j2 = Long.MAX_VALUE;
                jMax = k05Var2.f ? jMin > j ? jMin : 2000 + j7 : k05Var2.b() ? Math.max(jMin, 1 + j7) : j6 == Long.MAX_VALUE ? j7 + 4000 : j6;
            }
            jArr[i3] = jMax;
            long[] jArr2 = this.f;
            if (j7 < j) {
                jMin = -1;
            } else {
                if (!k05Var2.b()) {
                    j3 = j;
                    jMin = Math.min(j6 == j2 ? j7 + 4000 : j6, Math.max(1600L, k05Var2.a.length() * 95) + j7);
                }
                jArr2[i3] = jMin;
                i3++;
                j = j3;
            }
            j3 = j;
            jArr2[i3] = jMin;
            i3++;
            j = j3;
        }
        long j8 = j;
        ps3 ps3VarN0 = v62.n0(0, this.c);
        ArrayList arrayList = new ArrayList();
        Iterator it = ps3VarN0.iterator();
        while (true) {
            os3 os3Var = (os3) it;
            if (!os3Var.Z) {
                this.g = i81.r1(arrayList);
                return;
            }
            Object next = os3Var.next();
            int iIntValue = ((Number) next).intValue();
            if (!((k05) this.b.get(iIntValue)).f && !rp8.e0(((k05) this.b.get(iIntValue)).a) && ((k05) this.b.get(iIntValue)).b >= j8) {
                arrayList.add(next);
            }
        }
    }

    public final float a(int i, long j) {
        k05 k05Var = (k05) this.b.get(i);
        int length = k05Var.a.length();
        long j2 = k05Var.b;
        if (j2 >= 0 && (j > j2 || k05Var.b())) {
            if (!k05Var.b()) {
                long j3 = this.f[i];
                if (j >= j3) {
                    return length;
                }
                return ((j - j2) / (j3 - j2 >= 1 ? r4 : 1L)) * length;
            }
            List list = k05Var.d;
            int i2 = 0;
            if (j > ((kd6) list.get(0)).c) {
                int size = list.size() - 1;
                while (i2 < size) {
                    int i3 = ((i2 + size) + 1) >>> 1;
                    if (((kd6) list.get(i3)).c <= j) {
                        i2 = i3;
                    } else {
                        size = i3 - 1;
                    }
                }
                kd6 kd6Var = (kd6) list.get(i2);
                long j4 = kd6Var.d;
                int i4 = kd6Var.b;
                if (j >= j4) {
                    return i2 == list.size() + (-1) ? length : i4;
                }
                float f = (j - r8) / (j4 - kd6Var.c >= 1 ? r2 : 1L);
                return ((i4 - r8) * f) + kd6Var.a;
            }
            float f2 = ((kd6) list.get(0)).a;
            if (f2 <= 0.0f) {
                return f2;
            }
        }
        return 0.0f;
    }

    public final boolean b(int i, long j) {
        long j2 = ((k05) this.b.get(i)).b;
        return 0 <= j2 && j2 <= j && j < this.e[i];
    }

    public final int c(long j) {
        int[] iArr = this.g;
        if (iArr.length == 0) {
            return -1;
        }
        int i = 0;
        int i2 = iArr[0];
        List list = this.b;
        if (((k05) list.get(i2)).b > j) {
            return -1;
        }
        int length = iArr.length - 1;
        while (i < length) {
            int i3 = ((i + length) + 1) >>> 1;
            if (((k05) list.get(iArr[i3])).b <= j) {
                i = i3;
            } else {
                length = i3 - 1;
            }
        }
        return iArr[i];
    }

    public final float d(int i, long j) {
        int length = ((k05) this.b.get(i)).a.length();
        if (length == 0) {
            return 0.0f;
        }
        return v62.A(a(i, j) / length, 0.0f, 1.0f);
    }

    public final int e(long j) {
        int[] iArr = this.g;
        if (iArr.length == 0) {
            return -1;
        }
        long j2 = 120 + j;
        int length = iArr.length - 1;
        int i = 0;
        int i2 = iArr[0];
        List list = this.b;
        if (((k05) list.get(i2)).b > j2) {
            return -1;
        }
        while (i < length) {
            int i3 = ((i + length) + 1) >>> 1;
            if (((k05) list.get(iArr[i3])).b <= j2) {
                i = i3;
            } else {
                length = i3 - 1;
            }
        }
        int i4 = iArr[i];
        if (j <= f(i4)) {
            return i4;
        }
        return -1;
    }

    public final long f(int i) {
        k05 k05Var = (k05) this.b.get(i);
        long j = this.d[i];
        if (k05Var.b()) {
            return k05Var.c;
        }
        long j2 = k05Var.b;
        return j == Long.MAX_VALUE ? j2 + 4000 : Math.min(j, Math.max(1600L, k05Var.a.length() * 95) + j2);
    }
}
