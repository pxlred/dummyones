package defpackage;

import java.io.EOFException;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dx9 {
    public final ex9 a;
    public double c;
    public byte[] e;
    public int i;
    public long b = 1000000;
    public long d = -1;
    public long[] f = new long[4096];
    public int[] g = new int[4096];
    public long[] h = new long[4096];

    public dx9(ex9 ex9Var) {
        this.a = ex9Var;
    }

    public final void a(long j, long j2) throws fx9, EOFException {
        ex9 ex9Var = this.a;
        long jD = ex9Var.d();
        long j3 = this.d;
        if (jD != j3 || j3 < 0) {
            return;
        }
        long jA = (short) ((ex9Var.a() << 8) | ex9Var.a());
        if ((ex9Var.a() & 6) != 0) {
            throw new fx9("laced blocks");
        }
        long j4 = j2 - ex9Var.f;
        if (j4 <= 0) {
            return;
        }
        int i = this.i;
        long[] jArr = this.f;
        if (i == jArr.length) {
            this.f = Arrays.copyOf(jArr, i * 2);
            this.g = Arrays.copyOf(this.g, this.i * 2);
            this.h = Arrays.copyOf(this.h, this.i * 2);
        }
        long[] jArr2 = this.f;
        int i2 = this.i;
        jArr2[i2] = ex9Var.f;
        this.g[i2] = (int) j4;
        this.h[i2] = ((j + jA) * this.b) / 1000;
        this.i = i2 + 1;
    }

    public final gx9 b() throws fx9, EOFException {
        long j;
        String str;
        boolean z;
        char c;
        String str2;
        boolean z2;
        char c2;
        double dLongBitsToDouble;
        ex9 ex9Var = this.a;
        long j2 = ex9Var.a;
        if (ex9Var.c() == 440786851) {
            long jD = ex9Var.d();
            long j3 = 0;
            if (jD < 0) {
                throw new fx9("EBML header of unknown size");
            }
            long j4 = ex9Var.f + jD;
            String str3 = "";
            String strG0 = "";
            while (true) {
                boolean z3 = true;
                char c3 = 0;
                if (ex9Var.f < j4) {
                    long jC = ex9Var.c();
                    long j5 = j3;
                    long jD2 = ex9Var.d();
                    if (jD2 < j5) {
                        throw new fx9("unknown size in the EBML header");
                    }
                    if (jC == 17026) {
                        strG0 = rp8.G0(new String(ex9Var.b(jD2), cx0.b), 0);
                    } else {
                        ex9Var.f += jD2;
                    }
                    j3 = j5;
                } else {
                    long j6 = j3;
                    if (tt3.o0(strG0, "webm") || tt3.o0(strG0, "matroska")) {
                        ex9Var.f = j4;
                        if (ex9Var.c() == 408125543) {
                            long jD3 = ex9Var.d();
                            long jMin = jD3 < j6 ? j2 : Math.min(j2, ex9Var.f + jD3);
                            while (ex9Var.f < jMin) {
                                long jC2 = ex9Var.c();
                                long jD4 = ex9Var.d();
                                if (jD4 < j6) {
                                    throw new fx9("element of unknown size");
                                }
                                long j7 = ex9Var.f + jD4;
                                if (jC2 == 357149030) {
                                    while (ex9Var.f < j7) {
                                        long jC3 = ex9Var.c();
                                        long jD5 = ex9Var.d();
                                        long j8 = jMin;
                                        long j9 = ex9Var.f + jD5;
                                        if (jC3 == 2807729) {
                                            long jE = ex9Var.e(jD5);
                                            Long lValueOf = Long.valueOf(jE);
                                            if (jE <= j6) {
                                                lValueOf = null;
                                            }
                                            this.b = lValueOf != null ? lValueOf.longValue() : 1000000L;
                                        } else if (jC3 != 17545) {
                                            continue;
                                        } else {
                                            if (jD5 == 4) {
                                                dLongBitsToDouble = Float.intBitsToFloat((int) ex9Var.e(4L));
                                            } else if (jD5 == 8) {
                                                dLongBitsToDouble = Double.longBitsToDouble(ex9Var.e(8L));
                                            } else {
                                                if (jD5 != j6) {
                                                    throw new fx9(fo0.p(jD5, "float of ", " bytes"));
                                                }
                                                dLongBitsToDouble = 0.0d;
                                            }
                                            this.c = dLongBitsToDouble;
                                        }
                                        ex9Var.f = j9;
                                        jMin = j8;
                                    }
                                    j = jMin;
                                } else {
                                    j = jMin;
                                    if (jC2 == 374648427) {
                                        while (ex9Var.f < j7) {
                                            long jC4 = ex9Var.c();
                                            long jD6 = ex9Var.f + ex9Var.d();
                                            if (jC4 == 174 && this.e == null) {
                                                long jE2 = -1;
                                                String strG02 = str3;
                                                long jE3 = -1;
                                                char c4 = c3;
                                                c2 = c4;
                                                byte[] bArrB = null;
                                                while (ex9Var.f < jD6) {
                                                    long jC5 = ex9Var.c();
                                                    String str4 = str3;
                                                    long j10 = jE2;
                                                    long jD7 = ex9Var.d();
                                                    long j11 = ex9Var.f + jD7;
                                                    if (jC5 == 215) {
                                                        jE3 = ex9Var.e(jD7);
                                                        jE2 = j10;
                                                    } else if (jC5 == 131) {
                                                        jE2 = ex9Var.e(jD7);
                                                    } else {
                                                        if (jC5 == 134) {
                                                            String str5 = new String(ex9Var.b(jD7), cx0.b);
                                                            char[] cArr = new char[1];
                                                            cArr[c2] = c2;
                                                            strG02 = rp8.G0(str5, cArr);
                                                        } else if (jC5 == 25506) {
                                                            bArrB = ex9Var.b(jD7);
                                                        } else if (jC5 == 28032) {
                                                            c4 = 1;
                                                        }
                                                        jE2 = j10;
                                                        ex9Var.f = j11;
                                                        str3 = str4;
                                                    }
                                                    ex9Var.f = j11;
                                                    str3 = str4;
                                                }
                                                str2 = str3;
                                                z2 = true;
                                                if (jE2 == 2 && tt3.o0(strG02, "A_OPUS")) {
                                                    if (c4 != 0) {
                                                        throw new fx9("encoded Opus track");
                                                    }
                                                    this.d = jE3;
                                                    if (bArrB == null) {
                                                        throw new fx9("Opus track without its head");
                                                    }
                                                    this.e = bArrB;
                                                }
                                            } else {
                                                str2 = str3;
                                                z2 = z3;
                                                c2 = c3;
                                            }
                                            ex9Var.f = jD6;
                                            c3 = c2;
                                            z3 = z2;
                                            str3 = str2;
                                        }
                                    } else {
                                        str = str3;
                                        z = z3;
                                        c = c3;
                                        if (jC2 == 524531317) {
                                            long jE4 = j6;
                                            while (ex9Var.f < j7) {
                                                long jC6 = ex9Var.c();
                                                long jD8 = ex9Var.d();
                                                if (jD8 < j6) {
                                                    throw new fx9("element of unknown size in a cluster");
                                                }
                                                long j12 = ex9Var.f + jD8;
                                                if (jC6 == 231) {
                                                    jE4 = ex9Var.e(jD8);
                                                } else if (jC6 == 163) {
                                                    a(jE4, j12);
                                                } else if (jC6 == 160) {
                                                    while (ex9Var.f < j12) {
                                                        long jC7 = ex9Var.c();
                                                        long jD9 = ex9Var.f + ex9Var.d();
                                                        if (jC7 == 161) {
                                                            a(jE4, jD9);
                                                        }
                                                        ex9Var.f = jD9;
                                                    }
                                                }
                                                ex9Var.f = j12;
                                            }
                                        } else {
                                            continue;
                                        }
                                        ex9Var.f = j7;
                                        jMin = j;
                                        c3 = c;
                                        z3 = z;
                                        str3 = str;
                                    }
                                }
                                str = str3;
                                z = z3;
                                c = c3;
                                ex9Var.f = j7;
                                jMin = j;
                                c3 = c;
                                z3 = z;
                                str3 = str;
                            }
                            return c(j2);
                        }
                    }
                }
            }
        }
        return null;
    }

    public final gx9 c(long j) {
        int i;
        byte[] bArr = this.e;
        if (bArr == null) {
            return null;
        }
        while (true) {
            i = this.i;
            if (i <= 0) {
                break;
            }
            if (this.f[i - 1] + this.g[r3] <= j) {
                break;
            }
            this.i = i - 1;
        }
        if (i == 0) {
            return null;
        }
        return new gx9(bArr, (long) ((this.c * this.b) / 1000.0d), Arrays.copyOf(this.f, i), Arrays.copyOf(this.g, this.i), Arrays.copyOf(this.h, this.i));
    }
}
