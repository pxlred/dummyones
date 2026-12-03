package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import java.util.function.Consumer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class af1 implements ScrollCaptureCallback {
    public final qw7 a;
    public final qs3 b;
    public final aq7 c;
    public final rg d;
    public final ck1 e;
    public final xe3 f;

    public af1(qw7 qw7Var, qs3 qs3Var, ck1 ck1Var, aq7 aq7Var, rg rgVar) {
        this.a = qw7Var;
        this.b = qs3Var;
        this.c = aq7Var;
        this.d = rgVar;
        this.e = new ck1(ck1Var.X.f0(f32.Y));
        this.f = new xe3(qs3Var.d - qs3Var.b, new ze1(this, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ScrollCaptureSession scrollCaptureSession, qs3 qs3Var, fk1 fk1Var) {
        ye1 ye1Var;
        int i;
        int i2;
        ScrollCaptureSession scrollCaptureSessionM;
        int i3;
        qs3 qs3Var2;
        int i4;
        int iB;
        int iB2;
        if (fk1Var instanceof ye1) {
            ye1Var = (ye1) fk1Var;
            int i5 = ye1Var.n0;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                ye1Var.n0 = i5 - Integer.MIN_VALUE;
            } else {
                ye1Var = new ye1(this, fk1Var);
            }
        }
        Object obj = ye1Var.l0;
        int i6 = ye1Var.n0;
        xe3 xe3Var = this.f;
        jm1 jm1Var = jm1.X;
        if (i6 == 0) {
            x32.R(obj);
            i = qs3Var.b;
            i2 = qs3Var.d;
            ye1Var.h0 = scrollCaptureSession;
            ye1Var.i0 = qs3Var;
            ye1Var.j0 = i;
            ye1Var.k0 = i2;
            ye1Var.n0 = 1;
            if (i > i2) {
                xe3Var.getClass();
                throw new IllegalArgumentException(("Expected min=" + i + " ≤ max=" + i2).toString());
            }
            int i7 = i2 - i;
            int i8 = xe3Var.a;
            if (i7 > i8) {
                qi0.m(u06.j(i7, i8, "Expected range (", ") to be ≤ viewportSize="));
                return null;
            }
            Object objB = xe3Var.b((((i7 / 2) + i) - (i8 / 2)) - xe3Var.b, ye1Var);
            Object obj2 = dj9.a;
            if (objB != jm1Var) {
                objB = obj2;
            }
            if (objB == jm1Var) {
                obj2 = objB;
            }
            if (obj2 != jm1Var) {
            }
            return jm1Var;
        }
        if (i6 != 1) {
            if (i6 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i3 = ye1Var.k0;
            i4 = ye1Var.j0;
            qs3Var2 = ye1Var.i0;
            scrollCaptureSessionM = pk0.m(ye1Var.h0);
            x32.R(obj);
            iB = v62.B(i4 - k75.m0(xe3Var.b), 0, xe3Var.a);
            iB2 = v62.B(i3 - k75.m0(xe3Var.b), 0, xe3Var.a);
            int i9 = qs3Var2.a;
            int i10 = qs3Var2.c;
            if (iB != iB2) {
                return qs3.e;
            }
            Canvas canvasLockHardwareCanvas = scrollCaptureSessionM.getSurface().lockHardwareCanvas();
            try {
                canvasLockHardwareCanvas.save();
                canvasLockHardwareCanvas.translate(-i9, -iB);
                qs3 qs3Var3 = this.b;
                canvasLockHardwareCanvas.translate(-qs3Var3.a, -qs3Var3.b);
                this.d.getRootView().draw(canvasLockHardwareCanvas);
                scrollCaptureSessionM.getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
                int iM0 = k75.m0(xe3Var.b);
                return new qs3(i9, iB + iM0, i10, iB2 + iM0);
            } catch (Throwable th) {
                scrollCaptureSessionM.getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
                throw th;
            }
        }
        int i11 = ye1Var.k0;
        int i12 = ye1Var.j0;
        qs3 qs3Var4 = ye1Var.i0;
        ScrollCaptureSession scrollCaptureSessionM2 = pk0.m(ye1Var.h0);
        x32.R(obj);
        i = i12;
        qs3Var = qs3Var4;
        i2 = i11;
        scrollCaptureSession = scrollCaptureSessionM2;
        aa1 aa1Var = new aa1((byte) 6);
        ye1Var.h0 = scrollCaptureSession;
        ye1Var.i0 = qs3Var;
        ye1Var.j0 = i;
        ye1Var.k0 = i2;
        ye1Var.n0 = 2;
        zl1 zl1Var = ye1Var.Y;
        zl1Var.getClass();
        if (a52.H(zl1Var).o0(ye1Var, aa1Var) != jm1Var) {
            scrollCaptureSessionM = scrollCaptureSession;
            i3 = i2;
            qs3Var2 = qs3Var;
            i4 = i;
            iB = v62.B(i4 - k75.m0(xe3Var.b), 0, xe3Var.a);
            iB2 = v62.B(i3 - k75.m0(xe3Var.b), 0, xe3Var.a);
            int i92 = qs3Var2.a;
            int i102 = qs3Var2.c;
            if (iB != iB2) {
            }
        }
        return jm1Var;
    }

    public final void onScrollCaptureEnd(Runnable runnable) {
        rr5.Y(this.e, ew5.Y, null, new k0(this, runnable, null, (byte) 29), 2);
    }

    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        yi8 yi8VarY = rr5.Y(this.e, null, null, new yb((Object) this, (Object) scrollCaptureSession, (Object) rect, (Object) consumer, (ek1) null, (byte) 5), 3);
        yi8VarY.n0(new x41((Object) cancellationSignal, (byte) 3));
        cancellationSignal.setOnCancelListener(new bf1(yi8VarY, (byte) 0));
    }

    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(m52.P(this.b));
    }

    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.f.b = 0.0f;
        this.c.a.setValue(Boolean.TRUE);
        runnable.run();
    }
}
