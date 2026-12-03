package defpackage;

import android.graphics.Bitmap;
import android.os.Trace;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uk3 extends ha0 {
    public boolean A0;
    public tk3 B0;
    public long C0;
    public long D0;
    public byte E0;
    public int F0;
    public jx2 G0;
    public hc0 H0;
    public ut1 I0;
    public hl2 J0;
    public Bitmap K0;
    public boolean L0;
    public s41 M0;
    public s41 N0;
    public int O0;
    public boolean P0;
    public final ii w0;
    public final ut1 x0;
    public final ArrayDeque y0;
    public boolean z0;

    public uk3(ii iiVar) {
        super(4);
        this.w0 = iiVar;
        this.x0 = new ut1(0);
        this.B0 = tk3.c;
        this.y0 = new ArrayDeque();
        this.D0 = -9223372036854775807L;
        this.C0 = -9223372036854775807L;
        this.E0 = (byte) 0;
        this.F0 = 1;
    }

    @Override // defpackage.ha0
    public final int D(jx2 jx2Var) {
        return ii.l(jx2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean G(long j) throws InterruptedException, hk2 {
        boolean z;
        s41 s41Var;
        boolean z2;
        int i;
        hl2 hl2Var;
        Bitmap bitmapCreateBitmap;
        Bitmap bitmap = this.K0;
        if ((bitmap == null || this.M0 != null) && (this.F0 != 0 || this.l0 == 2)) {
            ArrayDeque arrayDeque = this.y0;
            if (bitmap == null) {
                this.H0.getClass();
                gc0 gc0Var = (gc0) this.H0.d();
                if (gc0Var != null) {
                    if (!gc0Var.c(4)) {
                        w02.F("Non-EOS buffer came back from the decoder without bitmap.", gc0Var.i0);
                        this.K0 = gc0Var.i0;
                        gc0Var.e();
                        if (this.L0 && this.K0 != null && this.M0 != null) {
                            this.G0.getClass();
                            jx2 jx2Var = this.G0;
                            int i2 = jx2Var.N;
                            int i3 = jx2Var.O;
                            z = ((i2 == 1 && i3 == 1) || i2 == -1 || i3 == -1) ? false : true;
                            s41Var = this.M0;
                            if (((Bitmap) s41Var.c) == null) {
                                if (z) {
                                    int i4 = s41Var.a;
                                    this.K0.getClass();
                                    int width = this.K0.getWidth();
                                    jx2 jx2Var2 = this.G0;
                                    jx2Var2.getClass();
                                    int i5 = width / jx2Var2.N;
                                    int height = this.K0.getHeight();
                                    jx2 jx2Var3 = this.G0;
                                    jx2Var3.getClass();
                                    int i6 = height / jx2Var3.O;
                                    int i7 = this.G0.N;
                                    bitmapCreateBitmap = Bitmap.createBitmap(this.K0, (i4 % i7) * i5, (i4 / i7) * i6, i5, i6);
                                } else {
                                    bitmapCreateBitmap = this.K0;
                                    bitmapCreateBitmap.getClass();
                                }
                                s41Var.c = bitmapCreateBitmap;
                            }
                            ((Bitmap) this.M0.c).getClass();
                            long j2 = this.M0.b - j;
                            z2 = this.l0 == 2;
                            i = this.F0;
                            if (i != 0) {
                                if (i == 1) {
                                    z2 = true;
                                } else {
                                    if (i != 3) {
                                        w57.m();
                                        return false;
                                    }
                                    z2 = false;
                                }
                            }
                            if (!z2 || j2 < 30000) {
                                hl2Var = this.J0;
                                if (hl2Var != null) {
                                    long j3 = this.B0.b;
                                    this.G0.getClass();
                                    ol2 ol2Var = hl2Var.a;
                                    if (ol2Var.J0) {
                                        ol2Var.l0.a(37).b();
                                    }
                                }
                                long j4 = this.B0.b;
                                s41 s41Var2 = this.M0;
                                s41Var2.getClass();
                                long j5 = s41Var2.b;
                                this.C0 = j5;
                                while (!arrayDeque.isEmpty() && j5 >= ((tk3) arrayDeque.peek()).a) {
                                    this.B0 = (tk3) arrayDeque.removeFirst();
                                }
                                this.F0 = 3;
                                if (z) {
                                    s41 s41Var3 = this.M0;
                                    s41Var3.getClass();
                                    int i8 = s41Var3.a;
                                    jx2 jx2Var4 = this.G0;
                                    jx2Var4.getClass();
                                    int i9 = jx2Var4.O;
                                    jx2 jx2Var5 = this.G0;
                                    jx2Var5.getClass();
                                    if (i8 == (i9 * jx2Var5.N) - 1) {
                                        this.K0 = null;
                                    }
                                }
                                this.M0 = this.N0;
                                this.N0 = null;
                                return true;
                            }
                        }
                    } else {
                        if (this.E0 == 3) {
                            J();
                            this.G0.getClass();
                            I();
                            return false;
                        }
                        gc0Var.e();
                        if (arrayDeque.isEmpty()) {
                            this.A0 = true;
                            return false;
                        }
                    }
                }
            } else if (this.L0) {
                this.G0.getClass();
                jx2 jx2Var6 = this.G0;
                int i22 = jx2Var6.N;
                int i32 = jx2Var6.O;
                if (i22 == 1) {
                    s41Var = this.M0;
                    if (((Bitmap) s41Var.c) == null) {
                    }
                    ((Bitmap) this.M0.c).getClass();
                    long j22 = this.M0.b - j;
                    if (this.l0 == 2) {
                    }
                    i = this.F0;
                    if (i != 0) {
                    }
                    if (!z2) {
                    }
                    hl2Var = this.J0;
                    if (hl2Var != null) {
                    }
                    long j42 = this.B0.b;
                    s41 s41Var22 = this.M0;
                    s41Var22.getClass();
                    long j52 = s41Var22.b;
                    this.C0 = j52;
                    while (!arrayDeque.isEmpty()) {
                    }
                    this.F0 = 3;
                    if (z) {
                    }
                    this.M0 = this.N0;
                    this.N0 = null;
                    return true;
                }
                s41Var = this.M0;
                if (((Bitmap) s41Var.c) == null) {
                }
                ((Bitmap) this.M0.c).getClass();
                long j222 = this.M0.b - j;
                if (this.l0 == 2) {
                }
                i = this.F0;
                if (i != 0) {
                }
                if (!z2) {
                }
                hl2Var = this.J0;
                if (hl2Var != null) {
                }
                long j422 = this.B0.b;
                s41 s41Var222 = this.M0;
                s41Var222.getClass();
                long j522 = s41Var222.b;
                this.C0 = j522;
                while (!arrayDeque.isEmpty()) {
                    this.B0 = (tk3) arrayDeque.removeFirst();
                }
                this.F0 = 3;
                if (z) {
                }
                this.M0 = this.N0;
                this.N0 = null;
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0030 A[PHI: r3
      0x0030: PHI (r3v3 ut1) = (r3v2 ut1), (r3v13 ut1) binds: [B:15:0x0021, B:17:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean H(long j) {
        boolean z;
        jx2 jx2Var;
        int i;
        if (!this.L0 || this.M0 == null) {
            yq3 yq3Var = this.Z;
            yq3Var.O();
            hc0 hc0Var = this.H0;
            if (hc0Var != null && this.E0 != 3 && !this.z0) {
                ut1 ut1Var = this.I0;
                if (ut1Var == null) {
                    ut1Var = (ut1) hc0Var.e();
                    this.I0 = ut1Var;
                    if (ut1Var != null) {
                        ut1 ut1Var2 = ut1Var;
                        if (this.E0 == 2) {
                            ut1Var2.Y = 4;
                            hc0 hc0Var2 = this.H0;
                            hc0Var2.getClass();
                            hc0Var2.f(this.I0);
                            this.I0 = null;
                            this.E0 = (byte) 3;
                            return false;
                        }
                        int iY = y(yq3Var, ut1Var, 0);
                        if (iY == -5) {
                            jx2 jx2Var2 = (jx2) yq3Var.Z;
                            jx2Var2.getClass();
                            this.G0 = jx2Var2;
                            this.P0 = true;
                            this.E0 = (byte) 2;
                            return true;
                        }
                        if (iY == -4) {
                            this.I0.h();
                            ByteBuffer byteBuffer = this.I0.i0;
                            if (byteBuffer == null || byteBuffer.remaining() <= 0) {
                                ut1 ut1Var3 = this.I0;
                                ut1Var3.getClass();
                                z = ut1Var3.c(4);
                            }
                            if (z) {
                                ut1 ut1Var4 = this.I0;
                                ut1Var4.getClass();
                                ut1Var4.Z = this.G0;
                                hc0 hc0Var3 = this.H0;
                                hc0Var3.getClass();
                                ut1 ut1Var5 = this.I0;
                                ut1Var5.getClass();
                                hc0Var3.f(ut1Var5);
                                this.O0 = 0;
                            }
                            ut1 ut1Var6 = this.I0;
                            ut1Var6.getClass();
                            if (ut1Var6.c(4)) {
                                this.L0 = true;
                            } else {
                                int i2 = this.O0;
                                long j2 = ut1Var6.k0;
                                s41 s41Var = new s41();
                                s41Var.a = i2;
                                s41Var.b = j2;
                                this.N0 = s41Var;
                                this.O0 = i2 + 1;
                                if (this.L0) {
                                    this.M0 = this.N0;
                                    this.N0 = null;
                                } else {
                                    boolean z2 = j2 - 30000 <= j && j <= 30000 + j2;
                                    s41 s41Var2 = this.M0;
                                    boolean z3 = s41Var2 != null && s41Var2.b <= j && j < j2;
                                    jx2 jx2Var3 = this.G0;
                                    jx2Var3.getClass();
                                    this.L0 = z2 || z3 || (jx2Var3.N == -1 || (i = (jx2Var = this.G0).O) == -1 || i2 == (i * jx2Var.N) - 1);
                                    if (!z3 || z2) {
                                    }
                                }
                            }
                            ut1 ut1Var7 = this.I0;
                            ut1Var7.getClass();
                            if (ut1Var7.c(4)) {
                                this.z0 = true;
                                this.I0 = null;
                                return false;
                            }
                            long j3 = this.D0;
                            ut1 ut1Var8 = this.I0;
                            ut1Var8.getClass();
                            this.D0 = Math.max(j3, ut1Var8.k0);
                            if (z) {
                                this.I0 = null;
                            } else {
                                ut1 ut1Var9 = this.I0;
                                ut1Var9.getClass();
                                ut1Var9.d();
                            }
                            return !this.L0;
                        }
                        if (iY != -3) {
                            w57.m();
                            return false;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void I() throws InterruptedException, hk2 {
        if (this.P0) {
            jx2 jx2Var = this.G0;
            jx2Var.getClass();
            int iL = ii.l(jx2Var);
            if (iL != ha0.c(4, 0, 0, 0) && iL != ha0.c(3, 0, 0, 0)) {
                throw e(new wj3("Provided decoder factory can't create decoder for format."), this.G0, false, 4005);
            }
            hc0 hc0Var = this.H0;
            if (hc0Var != null) {
                hc0Var.a();
            }
            this.H0 = new hc0(this.w0.X);
            this.P0 = false;
        }
    }

    public final void J() throws InterruptedException {
        this.I0 = null;
        this.E0 = (byte) 0;
        this.D0 = -9223372036854775807L;
        hc0 hc0Var = this.H0;
        if (hc0Var != null) {
            hc0Var.a();
            this.H0 = null;
        }
    }

    @Override // defpackage.ha0, defpackage.mi6
    public final void a(int i, Object obj) {
        if (i == 15 || i != 23) {
            return;
        }
        this.J0 = (hl2) obj;
    }

    @Override // defpackage.ha0
    public final String i() {
        return "ImageRenderer";
    }

    @Override // defpackage.ha0
    public final boolean k() {
        return this.A0;
    }

    @Override // defpackage.ha0
    public final boolean m() {
        int i = this.F0;
        if (i != 3) {
            return i == 0 && this.L0;
        }
        return true;
    }

    @Override // defpackage.ha0
    public final void n() throws InterruptedException {
        this.G0 = null;
        this.B0 = tk3.c;
        this.y0.clear();
        J();
    }

    @Override // defpackage.ha0
    public final void p(boolean z, boolean z2) {
        this.F0 = z2 ? 1 : 0;
    }

    @Override // defpackage.ha0
    public final void q(long j, boolean z, boolean z2) {
        this.F0 = Math.min(this.F0, 1);
        this.A0 = false;
        this.z0 = false;
        this.K0 = null;
        this.M0 = null;
        this.N0 = null;
        this.L0 = false;
        this.I0 = null;
        hc0 hc0Var = this.H0;
        if (hc0Var != null) {
            hc0Var.flush();
        }
        this.y0.clear();
    }

    @Override // defpackage.ha0
    public final void r() throws InterruptedException {
        J();
    }

    @Override // defpackage.ha0
    public final void t() throws InterruptedException {
        J();
        this.F0 = Math.min(this.F0, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if (r2 >= r6) goto L15;
     */
    @Override // defpackage.ha0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(jx2[] jx2VarArr, long j, long j2, tf5 tf5Var) {
        if (this.B0.b != -9223372036854775807L) {
            ArrayDeque arrayDeque = this.y0;
            if (arrayDeque.isEmpty()) {
                long j3 = this.D0;
                if (j3 != -9223372036854775807L) {
                    long j4 = this.C0;
                    if (j4 != -9223372036854775807L) {
                    }
                }
            }
            arrayDeque.add(new tk3(this.D0, j2));
            return;
        }
        this.B0 = new tk3(-9223372036854775807L, j2);
    }

    @Override // defpackage.ha0
    public final void z(long j, long j2) throws InterruptedException, hk2 {
        if (this.A0) {
            return;
        }
        if (this.G0 == null) {
            yq3 yq3Var = this.Z;
            yq3Var.O();
            ut1 ut1Var = this.x0;
            ut1Var.d();
            int iY = y(yq3Var, ut1Var, 2);
            if (iY != -5) {
                if (iY == -4) {
                    w02.L(ut1Var.c(4));
                    this.z0 = true;
                    this.A0 = true;
                    return;
                }
                return;
            }
            jx2 jx2Var = (jx2) yq3Var.Z;
            jx2Var.getClass();
            this.G0 = jx2Var;
            this.P0 = true;
        }
        if (this.H0 == null) {
            I();
        }
        try {
            Trace.beginSection("drainAndFeedDecoder");
            while (G(j)) {
            }
            while (H(j)) {
            }
            Trace.endSection();
        } catch (wj3 e) {
            throw e(e, null, false, 4003);
        }
    }
}
