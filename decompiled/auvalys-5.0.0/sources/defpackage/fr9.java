package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fr9 {
    public final u95 a;
    public final lr9 b;
    public final short c;
    public boolean d;
    public long g;
    public boolean j;
    public boolean m;
    public boolean n;
    public int e = 0;
    public long f = -9223372036854775807L;
    public long h = -9223372036854775807L;
    public long i = -9223372036854775807L;
    public float k = 1.0f;
    public zw8 l = zw8.a;

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    public fr9(Context context, u95 u95Var, long j) {
        this.a = u95Var;
        this.c = (int) j;
        this.b = new lr9(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02ac A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0178 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(long j, long j2, long j3, long j4, boolean z, boolean z2, ge0 ge0Var) {
        long j5;
        long j6;
        long j7;
        int i;
        int i2;
        boolean z3;
        int i3;
        int i4;
        long j8;
        long j9;
        long j10;
        long j11;
        long j12;
        long j13;
        boolean z4;
        float f;
        float f2;
        long j14;
        ge0Var.a = -9223372036854775807L;
        ge0Var.b = -9223372036854775807L;
        if (this.d && this.f == -9223372036854775807L) {
            this.f = j2;
        }
        if (this.h != j) {
            lr9 lr9Var = this.b;
            j5 = -9223372036854775807L;
            long j15 = lr9Var.n;
            if (j15 != -1) {
                lr9Var.q = j15;
                lr9Var.r = lr9Var.o;
                lr9Var.s = lr9Var.p;
                lr9Var.k = lr9Var.l;
            }
            lr9Var.m++;
            mq2 mq2Var = lr9Var.a;
            j6 = 1000;
            long j16 = j * 1000;
            mq2Var.a.b(j16);
            if (mq2Var.a.a()) {
                mq2Var.c = false;
                j7 = 0;
            } else {
                j7 = 0;
                if (mq2Var.d != -9223372036854775807L) {
                    if (mq2Var.c) {
                        lq2 lq2Var = mq2Var.b;
                        long j17 = lq2Var.d;
                        if (j17 == 0 ? false : lq2Var.g[(int) ((j17 - 1) % 15)]) {
                            mq2Var.b.c();
                            mq2Var.b.b(mq2Var.d);
                        }
                        mq2Var.c = true;
                        mq2Var.b.b(j16);
                    }
                }
            }
            if (mq2Var.c && mq2Var.b.a()) {
                lq2 lq2Var2 = mq2Var.a;
                mq2Var.a = mq2Var.b;
                mq2Var.b = lq2Var2;
                mq2Var.c = false;
            }
            mq2Var.d = j16;
            mq2Var.e = mq2Var.a.a() ? 0 : mq2Var.e + 1;
            lr9Var.c();
            this.h = j;
        } else {
            j5 = -9223372036854775807L;
            j6 = 1000;
            j7 = 0;
        }
        long jL = (long) ((j - j2) / this.k);
        if (this.d) {
            this.l.getClass();
            jL -= ao9.L(SystemClock.elapsedRealtime()) - j3;
        }
        ge0Var.a = jL;
        if (!z || z2) {
            if (this.m) {
                if (this.i == j5 || this.j) {
                    int i5 = this.e;
                    if (i5 != 0) {
                        if (i5 == 1) {
                            i = 3;
                            i2 = 5;
                        } else if (i5 == 2) {
                            i = 3;
                            i2 = 5;
                            if (j2 >= j4) {
                            }
                        } else {
                            if (i5 != 3) {
                                w57.m();
                                return 0;
                            }
                            this.l.getClass();
                            i = 3;
                            i2 = 5;
                            long jL2 = ao9.L(SystemClock.elapsedRealtime()) - this.g;
                            if (this.d) {
                                long j18 = this.f;
                                if (j18 == j5 || j18 == j2 || jL >= -30000 || jL2 <= 100000) {
                                }
                            }
                        }
                        z3 = true;
                    } else {
                        i = 3;
                        i2 = 5;
                        z3 = this.d;
                    }
                    if (!z3) {
                        return 0;
                    }
                    if (this.d && j2 != this.f) {
                        this.l.getClass();
                        long jNanoTime = System.nanoTime();
                        lr9 lr9Var2 = this.b;
                        long j19 = (ge0Var.a * j6) + jNanoTime;
                        if (lr9Var2.q != -1) {
                            if (lr9Var2.a.a.a()) {
                                mq2 mq2Var2 = lr9Var2.a;
                                if (mq2Var2.a.a()) {
                                    lq2 lq2Var3 = mq2Var2.a;
                                    i4 = 2;
                                    long j20 = lq2Var3.e;
                                    i3 = 1;
                                    j14 = j20 == j7 ? j7 : lq2Var3.f / j20;
                                } else {
                                    i3 = 1;
                                    i4 = 2;
                                    j14 = j5;
                                }
                                j8 = -30000;
                                f = (lr9Var2.m - lr9Var2.q) * j14;
                                f2 = lr9Var2.i;
                            } else {
                                i3 = 1;
                                i4 = 2;
                                j8 = -30000;
                                f = (j - lr9Var2.s) * j6;
                                f2 = lr9Var2.i;
                            }
                            long j21 = lr9Var2.r + ((long) (f / f2));
                            if (Math.abs(j19 - j21) <= 20000000) {
                                j19 = j21;
                            } else {
                                lr9Var2.b();
                            }
                        } else {
                            i3 = 1;
                            i4 = 2;
                            j8 = -30000;
                        }
                        lr9Var2.n = lr9Var2.m;
                        lr9Var2.o = j19;
                        lr9Var2.p = j;
                        ir9 ir9Var = lr9Var2.c;
                        if (ir9Var == null) {
                            j11 = jNanoTime;
                            ge0Var.b = j19;
                            j13 = (j19 - j11) / j6;
                            ge0Var.a = j13;
                            z4 = (this.i != j5 || this.j) ? 0 : i3;
                            if (!this.a.P0(j13, j2, z2, z4)) {
                                return 4;
                            }
                            long j22 = ge0Var.a;
                            if (j22 < j8 && !z2) {
                                return z4 != 0 ? i : i4;
                            }
                            if (j22 <= 50000) {
                                return i3;
                            }
                        } else {
                            long j23 = ir9Var.Z;
                            long j24 = lr9Var2.c.h0;
                            if (j23 != j5 && j24 != j5) {
                                long j25 = (((j19 - j23) / j24) * j24) + j23;
                                if (j19 <= j25) {
                                    j9 = j25 - j24;
                                } else {
                                    j25 += j24;
                                    j9 = j25;
                                }
                                long j26 = j25 - j19;
                                long j27 = j19 - j9;
                                long jAbs = Math.abs(j26 - j27);
                                if (jAbs < j24 / 2) {
                                    j10 = j9;
                                    j12 = j24 / 4;
                                    if (jAbs < j12) {
                                        j11 = jNanoTime;
                                        long j28 = lr9Var2.k;
                                        if (j28 != j7) {
                                            lr9Var2.l = j28;
                                            j12 = j28;
                                        } else {
                                            if (j26 < j27) {
                                                j12 = -j12;
                                            }
                                            lr9Var2.l = j12;
                                        }
                                    } else {
                                        j11 = jNanoTime;
                                        j12 = j7;
                                        lr9Var2.l = j12;
                                    }
                                } else {
                                    j10 = j9;
                                    j11 = jNanoTime;
                                    j12 = lr9Var2.k;
                                    lr9Var2.l = j12;
                                }
                                if (j26 + j12 >= j27) {
                                    j25 = j10;
                                }
                                j19 = j25 - ((j24 * 80) / 100);
                            }
                            ge0Var.b = j19;
                            j13 = (j19 - j11) / j6;
                            ge0Var.a = j13;
                            if (this.i != j5) {
                                if (!this.a.P0(j13, j2, z2, z4)) {
                                }
                            }
                        }
                    }
                    return i2;
                }
                i = 3;
                i2 = 5;
                z3 = false;
                if (!z3) {
                }
            } else {
                if (this.a.P0(jL, j2, z2, true)) {
                    return 4;
                }
                if (!this.d || ge0Var.a >= 30000) {
                    this.n = true;
                    return 5;
                }
            }
        }
        return 3;
    }

    public final boolean b(boolean z) {
        if (z && (this.e == 3 || (this.n && !this.m))) {
            this.i = -9223372036854775807L;
            return true;
        }
        if (this.i == -9223372036854775807L) {
            return false;
        }
        this.l.getClass();
        if (SystemClock.elapsedRealtime() < this.i) {
            return true;
        }
        this.i = -9223372036854775807L;
        return false;
    }

    public final void c(boolean z) {
        long jElapsedRealtime;
        this.j = z;
        long j = this.c;
        if (j > 0) {
            this.l.getClass();
            jElapsedRealtime = SystemClock.elapsedRealtime() + j;
        } else {
            jElapsedRealtime = -9223372036854775807L;
        }
        this.i = jElapsedRealtime;
    }

    public final void d() {
        this.d = true;
        this.l.getClass();
        this.g = ao9.L(SystemClock.elapsedRealtime());
        lr9 lr9Var = this.b;
        lr9Var.d = true;
        lr9Var.b();
        DisplayManager displayManager = (DisplayManager) lr9Var.b.getSystemService("display");
        ir9 kr9Var = null;
        if (displayManager != null) {
            try {
                Choreographer choreographer = Choreographer.getInstance();
                kr9Var = Build.VERSION.SDK_INT >= 33 ? new kr9(choreographer, displayManager) : new jr9(choreographer, displayManager);
            } catch (RuntimeException e) {
                r55.q0("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
            }
        }
        lr9Var.c = kr9Var;
        if (kr9Var != null) {
            kr9Var.a();
        }
        lr9Var.d(false);
    }

    public final void e(int i) {
        if (i == 0) {
            this.e = 1;
        } else if (i == 1) {
            this.e = 0;
        } else {
            if (i != 2) {
                w57.m();
                return;
            }
            this.e = Math.min(this.e, 2);
        }
        this.b.b();
    }

    public final void f(float f) {
        lr9 lr9Var = this.b;
        lr9Var.f = f;
        mq2 mq2Var = lr9Var.a;
        mq2Var.a.c();
        mq2Var.b.c();
        mq2Var.c = false;
        mq2Var.d = -9223372036854775807L;
        mq2Var.e = 0;
        lr9Var.c();
    }

    public final void g(Surface surface) {
        this.m = surface != null;
        this.n = false;
        lr9 lr9Var = this.b;
        if (lr9Var.e != surface) {
            lr9Var.a();
            lr9Var.e = surface;
            lr9Var.d(true);
        }
        this.e = Math.min(this.e, 1);
    }

    public final void h(float f) {
        w02.A(f > 0.0f);
        if (f == this.k) {
            return;
        }
        this.k = f;
        lr9 lr9Var = this.b;
        lr9Var.i = f;
        lr9Var.d(false);
    }
}
