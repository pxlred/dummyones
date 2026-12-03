package defpackage;

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ta2 implements Comparable {
    public static final ww1 Y = new ww1();
    public static final long Z = o32.B(4611686018427387903L);
    public static final long h0 = o32.B(-4611686018427387903L);
    public static final long i0 = 9223372036854759646L;
    public final long X;

    public /* synthetic */ ta2(long j) {
        this.X = j;
    }

    public static final long a(long j, long j2) {
        long j3 = j2 / 1000000;
        long jO = o32.o(j, j3);
        if (-4611686018426L > jO || jO >= 4611686018427L) {
            return o32.B(jO);
        }
        return o32.C((jO * 1000000) + (j2 - (j3 * 1000000)));
    }

    public static final void b(StringBuilder sb, int i, int i2, int i3, String str, boolean z) {
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String strK0 = rp8.k0(String.valueOf(i2), i3, '0');
            int i4 = -1;
            int length = strK0.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (strK0.charAt(length) != '0') {
                        i4 = length;
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        length = i5;
                    }
                }
            }
            int i6 = i4 + 1;
            if (z || i6 >= 3) {
                sb.append((CharSequence) strK0, 0, ((i4 + 3) / 3) * 3);
            } else {
                sb.append((CharSequence) strK0, 0, i6);
            }
        }
        sb.append(str);
    }

    public static int c(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 < 0 || (((int) j3) & 1) == 0) {
            return tt3.t0(j, j2);
        }
        int i = (((int) j) & 1) - (((int) j2) & 1);
        return j < 0 ? -i : i;
    }

    public static final long d(long j) {
        return ((((int) j) & 1) != 1 || f(j)) ? j(j, xa2.MILLISECONDS) : j >> 1;
    }

    public static final int e(long j) {
        if (f(j)) {
            return 0;
        }
        return (int) ((((int) j) & 1) == 1 ? ((j >> 1) % 1000) * 1000000 : (j >> 1) % 1000000000);
    }

    public static final boolean f(long j) {
        return j == Z || j == h0;
    }

    public static final long g(long j, long j2) {
        int i = ((int) j) & 1;
        if (i != (((int) j2) & 1)) {
            return i == 1 ? a(j >> 1, j2 >> 1) : a(j2 >> 1, j >> 1);
        }
        if (i == 0) {
            long j3 = (j >> 1) + (j2 >> 1);
            return (-4611686018426999999L > j3 || j3 >= 4611686018427000000L) ? o32.B(j3 / 1000000) : o32.C(j3);
        }
        long jO = o32.o(j >> 1, j2 >> 1);
        if (jO != 9223372036854759646L) {
            return (jO == 4611686018427387903L || jO == -4611686018427387903L) ? o32.B(jO) : (-4611686018426L > jO || jO >= 4611686018427L) ? o32.B(v62.C(jO, -4611686018427387903L, 4611686018427387903L)) : o32.C(jO * 1000000);
        }
        qi0.n("Summing infinite durations of different signs yields an undefined result.");
        return 0L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a1, code lost:
    
        if ((java.lang.Integer.signum(r20) * java.lang.Long.signum(r6)) > 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c1, code lost:
    
        if ((java.lang.Integer.signum(r20) * java.lang.Long.signum(r6)) > 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c5, code lost:
    
        return defpackage.ta2.Z;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c8, code lost:
    
        return defpackage.ta2.h0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long h(int i, long j) {
        if (f(j)) {
            if (i != 0) {
                return i > 0 ? j : l(j);
            }
            qi0.n("Multiplying infinite duration by zero yields an undefined result.");
            return 0L;
        }
        if (i == 0) {
            return 0L;
        }
        long j2 = j >> 1;
        long j3 = i;
        long j4 = j2 * j3;
        if ((((int) j) & 1) == 0) {
            if (-2147483647L <= j2 && j2 < 2147483648L) {
                return o32.C(j4);
            }
            if (j4 / j3 == j2) {
                return (-4611686018426999999L > j4 || j4 >= 4611686018427000000L) ? o32.B(j4 / 1000000) : o32.C(j4);
            }
            long j5 = j2 / 1000000;
            long j6 = j5 * j3;
            long j7 = (((j2 - (j5 * 1000000)) * j3) / 1000000) + j6;
            if (j6 / j3 == j5 && (j7 ^ j6) >= 0) {
                return o32.B(v62.D(j7, new oy4(-4611686018427387903L, 4611686018427387903L)));
            }
        } else if (j4 / j3 == j2) {
            return o32.B(v62.D(j4, new oy4(-4611686018427387903L, 4611686018427387903L)));
        }
    }

    public static final double i(long j) {
        if (j == Z) {
            return Double.POSITIVE_INFINITY;
        }
        if (j == h0) {
            return Double.NEGATIVE_INFINITY;
        }
        double d = j >> 1;
        TimeUnit timeUnit = ((((int) j) & 1) == 0 ? xa2.NANOSECONDS : xa2.MILLISECONDS).X;
        long jConvert = TimeUnit.MILLISECONDS.convert(1L, timeUnit);
        return jConvert > 0 ? d * jConvert : d / timeUnit.convert(1L, r10);
    }

    public static final long j(long j, xa2 xa2Var) {
        if (j == Z) {
            return Long.MAX_VALUE;
        }
        if (j == h0) {
            return Long.MIN_VALUE;
        }
        return xa2Var.X.convert(j >> 1, ((((int) j) & 1) == 0 ? xa2.NANOSECONDS : xa2.MILLISECONDS).X);
    }

    public static String k(long j) {
        if (j == 0) {
            return "0s";
        }
        if (j == Z) {
            return "Infinity";
        }
        if (j == h0) {
            return "-Infinity";
        }
        int i = 0;
        boolean z = j < 0;
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('-');
        }
        if (j < 0) {
            j = l(j);
        }
        long j2 = j(j, xa2.DAYS);
        int iJ = f(j) ? 0 : (int) (j(j, xa2.HOURS) % 24);
        int iJ2 = f(j) ? 0 : (int) (j(j, xa2.MINUTES) % 60);
        int iJ3 = f(j) ? 0 : (int) (j(j, xa2.SECONDS) % 60);
        int iE = e(j);
        boolean z2 = j2 != 0;
        boolean z3 = iJ != 0;
        boolean z4 = iJ2 != 0;
        boolean z5 = (iJ3 == 0 && iE == 0) ? false : true;
        if (z2) {
            sb.append(j2);
            sb.append('d');
            i = 1;
        }
        if (z3 || (z2 && (z4 || z5))) {
            int i2 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iJ);
            sb.append('h');
            i = i2;
        }
        if (z4 || (z5 && (z3 || z2))) {
            int i3 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iJ2);
            sb.append('m');
            i = i3;
        }
        if (z5) {
            int i4 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            if (iJ3 != 0 || z2 || z3 || z4) {
                b(sb, iJ3, iE, 9, "s", false);
            } else if (iE >= 1000000) {
                b(sb, iE / 1000000, iE % 1000000, 6, "ms", false);
            } else if (iE >= 1000) {
                b(sb, iE / 1000, iE % 1000, 3, "us", false);
            } else {
                sb.append(iE);
                sb.append("ns");
            }
            i = i4;
        }
        if (z && i > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }

    public static final long l(long j) {
        long j2 = ((-(j >> 1)) << 1) + (((int) j) & 1);
        int i = va2.a;
        return j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return c(this.X, ((ta2) obj).X);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ta2) {
            return this.X == ((ta2) obj).X;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.X);
    }

    public final String toString() {
        return k(this.X);
    }
}
