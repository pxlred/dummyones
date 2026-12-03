package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d98 implements Iterable, o44 {
    public static final d98 i0 = new d98(0, 0, 0, null);
    public final long X;
    public final long Y;
    public final long Z;
    public final long[] h0;

    public d98(long j, long j2, long j3, long[] jArr) {
        this.X = j;
        this.Y = j2;
        this.Z = j3;
        this.h0 = jArr;
    }

    public final d98 a(d98 d98Var) {
        long[] jArr;
        d98 d98VarB = this;
        d98 d98Var2 = i0;
        if (d98Var == d98Var2) {
            return d98VarB;
        }
        if (d98VarB == d98Var2) {
            return d98Var2;
        }
        long j = d98Var.Z;
        long j2 = d98Var.Z;
        long[] jArr2 = d98Var.h0;
        long j3 = d98Var.Y;
        long j4 = d98Var.X;
        long j5 = d98VarB.Z;
        if (j == j5 && jArr2 == (jArr = d98VarB.h0)) {
            return new d98(d98VarB.X & (~j4), d98VarB.Y & (~j3), j5, jArr);
        }
        if (jArr2 != null) {
            for (long j6 : jArr2) {
                d98VarB = d98VarB.b(j6);
            }
        }
        if (j3 != 0) {
            for (int i = 0; i < 64; i++) {
                if (((1 << i) & j3) != 0) {
                    d98VarB = d98VarB.b(i + j2);
                }
            }
        }
        if (j4 != 0) {
            for (int i2 = 0; i2 < 64; i2++) {
                if (((1 << i2) & j4) != 0) {
                    d98VarB = d98VarB.b(i2 + j2 + 64);
                }
            }
        }
        return d98VarB;
    }

    public final d98 b(long j) {
        long[] jArr;
        int iN;
        long[] jArr2;
        long j2 = j - this.Z;
        if (tt3.t0(j2, 0L) >= 0 && tt3.t0(j2, 64L) < 0) {
            long j3 = 1 << ((int) j2);
            long j4 = this.Y;
            if ((j4 & j3) != 0) {
                return new d98(this.X, j4 & (~j3), this.Z, this.h0);
            }
        } else if (tt3.t0(j2, 64L) >= 0 && tt3.t0(j2, 128L) < 0) {
            long j5 = 1 << (((int) j2) - 64);
            long j6 = this.X;
            if ((j6 & j5) != 0) {
                return new d98(j6 & (~j5), this.Y, this.Z, this.h0);
            }
        } else if (tt3.t0(j2, 0L) < 0 && (jArr = this.h0) != null && (iN = q42.n(jArr, j)) >= 0) {
            int length = jArr.length;
            int i = length - 1;
            if (i == 0) {
                jArr2 = null;
            } else {
                long[] jArr3 = new long[i];
                if (iN > 0) {
                    rt.z0(jArr, jArr3, 0, 0, iN);
                }
                if (iN < i) {
                    rt.z0(jArr, jArr3, iN, iN + 1, length);
                }
                jArr2 = jArr3;
            }
            return new d98(this.X, this.Y, this.Z, jArr2);
        }
        return this;
    }

    public final boolean c(long j) {
        long[] jArr;
        long j2 = j - this.Z;
        return (tt3.t0(j2, 0L) < 0 || tt3.t0(j2, 64L) >= 0) ? (tt3.t0(j2, 64L) < 0 || tt3.t0(j2, 128L) >= 0) ? tt3.t0(j2, 0L) <= 0 && (jArr = this.h0) != null && q42.n(jArr, j) >= 0 : ((1 << (((int) j2) + (-64))) & this.X) != 0 : ((1 << ((int) j2)) & this.Y) != 0;
    }

    public final d98 e(d98 d98Var) {
        d98 d98VarF;
        long[] jArr;
        d98 d98VarF2 = this;
        d98 d98Var2 = i0;
        if (d98Var == d98Var2) {
            return d98VarF2;
        }
        if (d98VarF2 == d98Var2) {
            return d98Var;
        }
        long j = d98Var.Z;
        long j2 = d98Var.Z;
        long[] jArr2 = d98Var.h0;
        long j3 = d98Var.Y;
        long j4 = d98Var.X;
        long j5 = d98VarF2.Z;
        long j6 = d98VarF2.Y;
        long j7 = d98VarF2.X;
        if (j == j5 && jArr2 == (jArr = d98VarF2.h0)) {
            return new d98(j7 | j4, j6 | j3, j5, jArr);
        }
        int i = 0;
        long[] jArr3 = d98VarF2.h0;
        if (jArr3 != null) {
            if (jArr2 != null) {
                for (long j8 : jArr2) {
                    d98VarF2 = d98VarF2.f(j8);
                }
            }
            if (j3 != 0) {
                for (int i2 = 0; i2 < 64; i2++) {
                    if (((1 << i2) & j3) != 0) {
                        d98VarF2 = d98VarF2.f(i2 + j2);
                    }
                }
            }
            if (j4 != 0) {
                while (i < 64) {
                    if (((1 << i) & j4) != 0) {
                        d98VarF2 = d98VarF2.f(i + j2 + 64);
                    }
                    i++;
                }
            }
            return d98VarF2;
        }
        if (jArr3 != null) {
            d98VarF = d98Var;
            for (long j9 : jArr3) {
                d98VarF = d98VarF.f(j9);
            }
        } else {
            d98VarF = d98Var;
        }
        long j10 = d98VarF2.Z;
        if (j6 != 0) {
            for (int i3 = 0; i3 < 64; i3++) {
                if (((1 << i3) & j6) != 0) {
                    d98VarF = d98VarF.f(i3 + j10);
                }
            }
        }
        if (j7 != 0) {
            while (i < 64) {
                if (((1 << i) & j7) != 0) {
                    d98VarF = d98VarF.f(i + j10 + 64);
                }
                i++;
            }
        }
        return d98VarF;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final d98 f(long j) {
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        int i;
        long j4;
        long j5 = this.Z;
        long j6 = j - j5;
        long j7 = 0;
        int iT0 = tt3.t0(j6, 0L);
        long j8 = this.Y;
        if (iT0 < 0 || tt3.t0(j6, 64L) >= 0) {
            int iT02 = tt3.t0(j6, 64L);
            long j9 = this.X;
            int i2 = 64;
            if (iT02 < 0 || tt3.t0(j6, 128L) >= 0) {
                int iT03 = tt3.t0(j6, 128L);
                long[] jArr3 = this.h0;
                if (iT03 < 0) {
                    if (jArr3 == null) {
                        return new d98(this.X, this.Y, this.Z, new long[]{j});
                    }
                    int iN = q42.n(jArr3, j);
                    if (iN < 0) {
                        int i3 = -(iN + 1);
                        int length = jArr3.length;
                        long[] jArr4 = new long[length + 1];
                        rt.z0(jArr3, jArr4, 0, 0, i3);
                        rt.z0(jArr3, jArr4, i3 + 1, i3, length);
                        jArr4[i3] = j;
                        return new d98(this.X, this.Y, this.Z, jArr4);
                    }
                } else if (!c(j)) {
                    long j10 = ((j + 1) / 64) * 64;
                    if (tt3.t0(j10, 0L) < 0) {
                        j10 = 9223372036854775680L;
                    }
                    long j11 = j9;
                    tc7 tc7Var = null;
                    while (true) {
                        if (tt3.t0(j5, j10) >= 0) {
                            j2 = j5;
                            j3 = j8;
                            break;
                        }
                        if (j8 != j7) {
                            if (tc7Var == null) {
                                tc7Var = new tc7(jArr3);
                            }
                            int i4 = 0;
                            i = i2;
                            while (i4 < i) {
                                if ((j8 & (1 << i4)) != j7) {
                                    j4 = j7;
                                    ((dq5) tc7Var.Y).a(i4 + j5);
                                } else {
                                    j4 = j7;
                                }
                                i4++;
                                j7 = j4;
                            }
                        } else {
                            i = i2;
                        }
                        long j12 = j7;
                        if (j11 == j12) {
                            j2 = j10;
                            j3 = j12;
                            break;
                        }
                        j5 += 64;
                        j7 = j12;
                        j8 = j11;
                        i2 = i;
                        j11 = j7;
                    }
                    if (tc7Var == null) {
                        jArr = jArr3;
                    } else {
                        dq5 dq5Var = (dq5) tc7Var.Y;
                        int i5 = dq5Var.b;
                        if (i5 == 0) {
                            jArr2 = null;
                        } else {
                            long[] jArr5 = new long[i5];
                            long[] jArr6 = dq5Var.a;
                            for (int i6 = 0; i6 < i5; i6++) {
                                jArr5[i6] = jArr6[i6];
                            }
                            jArr2 = jArr5;
                        }
                        if (jArr2 != null) {
                            jArr = jArr2;
                        }
                    }
                    return new d98(j11, j3, j2, jArr).f(j);
                }
            } else {
                long j13 = 1 << (((int) j6) - 64);
                if ((j9 & j13) == 0) {
                    return new d98(j9 | j13, this.Y, this.Z, this.h0);
                }
            }
        } else {
            long j14 = 1 << ((int) j6);
            if ((j8 & j14) == 0) {
                return new d98(this.X, j8 | j14, this.Z, this.h0);
            }
        }
        return this;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return m52.H(new c98(this, null));
    }

    public final String toString() {
        String string = super.toString();
        ArrayList arrayList = new ArrayList(j81.r0(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).longValue()));
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            i++;
            if (i > 1) {
                sb.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb.append(((Character) obj).charValue());
            } else {
                sb.append((CharSequence) obj.toString());
            }
        }
        sb.append((CharSequence) "");
        return string + " [" + sb.toString() + "]";
    }
}
