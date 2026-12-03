package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class an2 extends g89 {
    public static final int[] A0 = {2, 3, 6, 7, 8, 9, 11, 14};
    public static final int[] B0 = {1920, 1088};
    public static final long C0;
    public final z33 h0;
    public tx1 i0;
    public final int j0;
    public final Surface k0;
    public final SurfaceTexture l0;
    public final float[] m0;
    public final ConcurrentLinkedQueue n0;
    public final ScheduledExecutorService o0;
    public final boolean p0;
    public int q0;
    public int r0;
    public boolean s0;
    public my2 t0;
    public my2 u0;
    public boolean v0;
    public ScheduledFuture w0;
    public CountDownLatch x0;
    public volatile boolean y0;
    public volatile RuntimeException z0;

    static {
        C0 = ao9.G() ? 20000L : 500L;
    }

    public an2(z33 z33Var, final ar9 ar9Var, boolean z, boolean z2) throws vq9 {
        super(ar9Var);
        this.h0 = z33Var;
        this.v0 = z;
        this.p0 = z2;
        try {
            int iN = k75.N();
            k75.p(36197, iN, 9729);
            this.j0 = iN;
            SurfaceTexture surfaceTexture = new SurfaceTexture(iN);
            this.l0 = surfaceTexture;
            this.m0 = new float[16];
            this.n0 = new ConcurrentLinkedQueue();
            this.o0 = Executors.newSingleThreadScheduledExecutor(new pg1("ExtTexMgr:Timer", (byte) 2));
            surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: ym2
                @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                    ar9Var.f(new xm2(this.X, (byte) 3), false);
                }
            });
            this.k0 = new Surface(surfaceTexture);
        } catch (k43 e) {
            throw new vq9(e);
        }
    }

    public static float p(float f, int i) {
        int i2 = i;
        for (int i3 = 2; i3 <= 256; i3 *= 2) {
            int i4 = (((i + i3) - 1) / i3) * i3;
            if (s(f, i4, i) < s(f, i2, i)) {
                i2 = i4;
            }
        }
        for (int i5 = 0; i5 < 2; i5++) {
            int i6 = B0[i5];
            if (i6 >= i && s(f, i6, i) < s(f, i2, i)) {
                i2 = i6;
            }
        }
        return s(f, i2, i) > 1.0E-9f ? f : i / i2;
    }

    public static float s(float f, int i, int i2) {
        float fAbs = 1.0f;
        for (int i3 = 0; i3 <= 2; i3++) {
            float f2 = ((i2 - i3) / i) - f;
            if (Math.abs(f2) < fAbs) {
                fAbs = Math.abs(f2);
            }
        }
        return fAbs;
    }

    @Override // defpackage.g89
    public final void a() {
        this.y0 = true;
    }

    @Override // defpackage.g89
    public final void b() {
        this.q0 = 0;
        this.t0 = null;
        this.n0.clear();
        this.u0 = null;
        super.b();
    }

    @Override // defpackage.g89
    public final Surface c() {
        return this.k0;
    }

    @Override // defpackage.g89
    public final int d() {
        return this.n0.size();
    }

    @Override // defpackage.g89
    public final void g(my2 my2Var) {
        this.u0 = my2Var;
        if (!this.v0) {
            this.n0.add(my2Var);
        }
        this.X.f(new xm2(this, (byte) 1), true);
    }

    @Override // defpackage.g89
    public final void h() {
        this.l0.release();
        this.k0.release();
        this.o0.shutdownNow();
    }

    @Override // defpackage.g89
    public final void i() {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.x0 = countDownLatch;
        this.X.f(new xm2(this, (byte) 2), true);
        try {
            if (!countDownLatch.await(C0, TimeUnit.MILLISECONDS)) {
                r55.p0("ExtTexMgr", "Timeout reached while waiting for latch to be unblocked.");
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            r55.p0("ExtTexMgr", "Interrupted when waiting for MediaCodec frames to arrive.");
        }
        this.x0 = null;
        if (this.z0 != null) {
            throw this.z0;
        }
    }

    @Override // defpackage.e43
    public final void j() {
        this.X.f(new lv0(this, this.i0, (byte) 2), true);
    }

    @Override // defpackage.g89
    public final void k(my2 my2Var, boolean z) {
        this.v0 = z;
        if (z) {
            this.u0 = my2Var;
            jx2 jx2Var = my2Var.a;
            this.l0.setDefaultBufferSize(jx2Var.v, jx2Var.w);
        }
    }

    @Override // defpackage.e43
    public final void l(h43 h43Var) {
        this.X.f(new xm2(this, (byte) 4), true);
    }

    @Override // defpackage.g89
    public final void n(tx1 tx1Var) {
        this.q0 = 0;
        this.i0 = tx1Var;
    }

    @Override // defpackage.g89
    public final void o() {
        this.X.f(new xm2(this, (byte) 0), true);
    }

    public final void q() {
        if (this.q0 == 0 || this.r0 == 0 || this.t0 != null) {
            return;
        }
        this.l0.updateTexImage();
        this.r0--;
        my2 my2Var = (my2) this.n0.element();
        this.t0 = my2Var;
        this.q0--;
        this.l0.getTransformMatrix(this.m0);
        long timestamp = (this.l0.getTimestamp() / 1000) + my2Var.b;
        if (this.p0) {
            float[] fArr = this.m0;
            jx2 jx2Var = my2Var.a;
            int i = jx2Var.v;
            int i2 = jx2Var.w;
            int i3 = fArr.length != 16 ? 1 : 0;
            int[] iArr = A0;
            for (int i4 = 0; i4 < 8; i4++) {
                i3 |= Math.abs(fArr[iArr[i4]]) > 1.0E-9f ? 1 : 0;
            }
            int i5 = i3 | (Math.abs(fArr[10] - 1.0f) > 1.0E-9f ? 1 : 0) | (Math.abs(fArr[15] - 1.0f) > 1.0E-9f ? 1 : 0);
            char c = '\r';
            char c2 = '\f';
            char c3 = 4;
            if (Math.abs(fArr[0]) > 1.0E-9f && Math.abs(fArr[5]) > 1.0E-9f) {
                i = (Math.abs(fArr[4]) <= 1.0E-9f ? 0 : 1) | i5 | (Math.abs(fArr[1]) > 1.0E-9f ? 1 : 0);
                c2 = '\r';
                c = '\f';
                c3 = 5;
            } else if (Math.abs(fArr[1]) <= 1.0E-9f || Math.abs(fArr[4]) <= 1.0E-9f) {
                i = -1;
                c = 65535;
                c2 = 65535;
                c3 = 65535;
            } else {
                i = 1;
                i = i5 | (Math.abs(fArr[0]) > 1.0E-9f ? 1 : 0) | (Math.abs(fArr[5]) > 1.0E-9f ? 1 : 0);
            }
            if (i != 0) {
                LinkedHashMap linkedHashMap = et1.a;
                synchronized (et1.class) {
                }
            } else {
                float f = fArr[i];
                float f2 = fArr[c];
                if (Math.abs(f) + 1.0E-9f < 1.0f) {
                    float fCopySign = Math.copySign(p(Math.abs(f), i), f);
                    float fB = wl1.b(f, fCopySign, 0.5f, f2);
                    LinkedHashMap linkedHashMap2 = et1.a;
                    synchronized (et1.class) {
                    }
                    fArr[i] = fCopySign;
                    fArr[c] = fB;
                }
                float f3 = fArr[c3];
                float f4 = fArr[c2];
                if (Math.abs(f3) + 1.0E-9f < 1.0f) {
                    float fCopySign2 = Math.copySign(p(Math.abs(f3), i2), f3);
                    float fB2 = wl1.b(f3, fCopySign2, 0.5f, f4);
                    LinkedHashMap linkedHashMap3 = et1.a;
                    synchronized (et1.class) {
                    }
                    fArr[c3] = fCopySign2;
                    fArr[c2] = fB2;
                }
            }
        }
        tx1 tx1Var = this.i0;
        tx1Var.getClass();
        tx1Var.h.f("uTexTransformationMatrix", this.m0);
        tx1 tx1Var2 = this.i0;
        tx1Var2.getClass();
        z33 z33Var = this.h0;
        int i6 = this.j0;
        jx2 jx2Var2 = my2Var.a;
        tx1Var2.d(z33Var, new h43(i6, -1, jx2Var2.v, jx2Var2.w), timestamp);
        ((my2) this.n0.remove()).getClass();
        et1.a();
    }

    public final void r() {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        while (true) {
            int i = this.r0;
            concurrentLinkedQueue = this.n0;
            if (i <= 0) {
                break;
            }
            this.r0 = i - 1;
            this.l0.updateTexImage();
            concurrentLinkedQueue.remove();
        }
        if (this.x0 == null || !concurrentLinkedQueue.isEmpty()) {
            return;
        }
        this.x0.countDown();
    }
}
