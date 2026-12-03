package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.Build;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vf extends CameraDevice.StateCallback {
    public final String a;
    public final lp0 b;
    public final int c;
    public final long d;
    public final hx8 e;
    public final fm0 f;
    public final ml0 g;
    public final jm0 h;
    public final mm0 i;
    public final x89 j;
    public final f00 k;
    public final CameraDevice.StateCallback l;
    public final xd5 m;
    public final int n;
    public final Object o;
    public boolean p;
    public tf q;
    public boolean r;
    public final CountDownLatch s;
    public final long t;
    public ua9 u;
    public final sj8 v;

    public vf(String str, lp0 lp0Var, int i, long j, hx8 hx8Var, fm0 fm0Var, ml0 ml0Var, jm0 jm0Var, mm0 mm0Var, x89 x89Var, f00 f00Var, CameraDevice.StateCallback stateCallback, xd5 xd5Var) {
        str.getClass();
        lp0Var.getClass();
        hx8Var.getClass();
        fm0Var.getClass();
        ml0Var.getClass();
        jm0Var.getClass();
        mm0Var.getClass();
        x89Var.getClass();
        f00Var.getClass();
        this.a = str;
        this.b = lp0Var;
        this.c = i;
        this.d = j;
        this.e = hx8Var;
        this.f = fm0Var;
        this.g = ml0Var;
        this.h = jm0Var;
        this.i = mm0Var;
        this.j = x89Var;
        this.k = f00Var;
        this.l = stateCallback;
        this.m = xd5Var;
        my myVar = tv9.b;
        myVar.getClass();
        this.n = my.b.incrementAndGet(myVar);
        this.o = new Object();
        this.s = new CountDownLatch(1);
        this.v = k75.k(br0.a);
        Log.i("CXCP", "Opening ".concat(vo0.b(str)));
        this.t = i != 1 ? SystemClock.elapsedRealtimeNanos() : j;
    }

    public static boolean f(jm0 jm0Var, String str, ao0 ao0Var) {
        jm0Var.getClass();
        str.getClass();
        jm0Var.b.getClass();
        if (Build.VERSION.SDK_INT >= 29) {
            return false;
        }
        kp0 kp0Var = lp0.i;
        lp0 lp0VarA = jm0Var.a.a(str);
        kp0Var.getClass();
        return kp0.c(lp0VarA) && ao0Var == null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fk1 fk1Var) {
        uf ufVar;
        if (fk1Var instanceof uf) {
            ufVar = (uf) fk1Var;
            int i = ufVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ufVar.j0 = i - Integer.MIN_VALUE;
            } else {
                ufVar = new uf(this, fk1Var);
            }
        }
        Object obj = ufVar.h0;
        int i2 = ufVar.j0;
        ek1 ek1Var = null;
        byte b = 1;
        if (i2 == 0) {
            x32.R(obj);
            i9 i9Var = new i9(2, ek1Var, b);
            ufVar.j0 = 1;
            Object objV = y12.V(this.v, i9Var, ufVar);
            jm1 jm1Var = jm1.X;
            if (objV == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }

    public final void b() {
        qq0 qq0Var = (qq0) this.v.getValue();
        yn0 yn0Var = qq0Var instanceof vq0 ? ((vq0) qq0Var).a : null;
        c(yn0Var != null ? (CameraDevice) yn0Var.e(CameraDevice.class) : null, new tf(y31.X, null, null, 14));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(CameraDevice cameraDevice, tf tfVar) {
        vf vfVar;
        qq0 qq0Var = (qq0) this.v.getValue();
        yn0 yn0Var = qq0Var instanceof vq0 ? ((vq0) qq0Var).a : null;
        synchronized (this.o) {
            if (this.q == null) {
                this.q = tfVar;
                if (this.p) {
                    tfVar = null;
                }
            }
        }
        if (tfVar != null) {
            ao0 ao0Var = tfVar.c;
            if (ao0Var != null && tfVar.a != y31.j0) {
                this.f.a(ao0Var.a, this.a, false);
            }
            this.v.n(null, new uq0(tfVar.c));
            if (tfVar.a != y31.Z) {
                jm0 jm0Var = this.h;
                String str = this.a;
                boolean z = f(jm0Var, str, tfVar.c) && jm0Var.a(str);
                if (z) {
                    synchronized (this.o) {
                        this.r = true;
                    }
                }
                vfVar = this;
                this.g.a(yn0Var, cameraDevice, vfVar, this.k, z, f(this.h, this.a, tfVar.c));
            } else {
                vfVar = this;
            }
            vfVar.v.n(null, vfVar.d(tfVar));
        }
    }

    public final tq0 d(tf tfVar) {
        ta2 ta2Var;
        ta2 ta2Var2;
        ta2 ta2Var3;
        this.e.getClass();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        ua9 ua9Var = this.u;
        long j = tfVar.b;
        xa2 xa2Var = xa2.NANOSECONDS;
        if (ua9Var != null) {
            long j2 = ua9Var.a;
            ww1 ww1Var = ta2.Y;
            ta2Var = new ta2(o32.c0(j2 - this.d, xa2Var));
        } else {
            ta2Var = null;
        }
        if (ua9Var != null) {
            long j3 = ua9Var.a;
            ww1 ww1Var2 = ta2.Y;
            ta2Var2 = new ta2(o32.c0(j3 - this.t, xa2Var));
        } else {
            ta2Var2 = null;
        }
        if (ua9Var == null) {
            ta2Var3 = null;
        } else {
            long j4 = ua9Var.a;
            ww1 ww1Var3 = ta2.Y;
            ta2Var3 = new ta2(o32.c0(j - j4, xa2Var));
        }
        ww1 ww1Var4 = ta2.Y;
        long jC0 = o32.c0(jElapsedRealtimeNanos - j, xa2Var);
        y31 y31Var = tfVar.a;
        int i = this.c - 1;
        ao0 ao0Var = tfVar.c;
        return new tq0(this.a, y31Var, Integer.valueOf(i), ta2Var, tfVar.d, ta2Var2, ta2Var3, new ta2(jC0), ao0Var);
    }

    public final void e(CameraDevice cameraDevice) {
        Trace.beginSection(vo0.b(this.a).concat("#onFinalized"));
        Log.d("CXCP", this + ": onFinalized");
        c(cameraDevice, new tf(y31.Z, null, null, 14));
        CameraDevice.StateCallback stateCallback = this.l;
        if (stateCallback != null) {
            stateCallback.onClosed(cameraDevice);
        }
        String id = cameraDevice.getId();
        id.getClass();
        vo0.a(id);
        this.i.a(id);
        Trace.endSection();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        cameraDevice.getClass();
        if (!tt3.o0(cameraDevice.getId(), this.a)) {
            qi0.p("Check failed.");
            return;
        }
        Log.d("CXCP", vo0.b(this.a).concat(": onClosed"));
        this.s.countDown();
        synchronized (this.o) {
            if (!this.r) {
                e(cameraDevice);
                return;
            }
            Log.i("CXCP", this + "#onClosed: Delaying finalizing.");
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        cameraDevice.getClass();
        String id = cameraDevice.getId();
        String str = this.a;
        if (!tt3.o0(id, str)) {
            qi0.p("Check failed.");
            return;
        }
        Trace.beginSection(vo0.b(str).concat("#onDisconnected"));
        Log.d("CXCP", vo0.b(str).concat(": onDisconnected"));
        this.s.countDown();
        c(cameraDevice, new tf(y31.h0, new ao0(6), null, 10));
        CameraDevice.StateCallback stateCallback = this.l;
        if (stateCallback != null) {
            stateCallback.onDisconnected(cameraDevice);
        }
        Trace.endSection();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        cameraDevice.getClass();
        String id = cameraDevice.getId();
        String str = this.a;
        if (!tt3.o0(id, str)) {
            qi0.p("Check failed.");
            return;
        }
        Trace.beginSection(vo0.b(str) + "#onError-" + i);
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    i2 = 4;
                    if (i != 4) {
                        i2 = 5;
                        if (i != 5) {
                            qi0.n(u06.k(i, "Unexpected StateCallback error code: "));
                            return;
                        }
                    }
                }
            }
        }
        fo0.A(vo0.b(str), ": onError ", ao0.a(i2), "CXCP");
        this.s.countDown();
        c(cameraDevice, new tf(y31.i0, new ao0(i2), null, 10));
        CameraDevice.StateCallback stateCallback = this.l;
        if (stateCallback != null) {
            stateCallback.onError(cameraDevice, i);
        }
        Trace.endSection();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        String string;
        tf tfVar;
        tf tfVar2;
        cameraDevice.getClass();
        if (!tt3.o0(cameraDevice.getId(), this.a)) {
            qi0.p("Check failed.");
            return;
        }
        this.e.getClass();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        this.u = new ua9(jElapsedRealtimeNanos);
        Trace.beginSection(vo0.b(this.a).concat("#onOpened"));
        long j = this.t;
        ww1 ww1Var = ta2.Y;
        xa2 xa2Var = xa2.NANOSECONDS;
        long jC0 = o32.c0(jElapsedRealtimeNanos - j, xa2Var);
        long jC02 = o32.c0(jElapsedRealtimeNanos - this.d, xa2Var);
        int i = this.c;
        String str = this.a;
        ek1 ek1Var = null;
        if (i == 1) {
            string = um2.k("Opened ", vo0.b(str), " in ", String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{Double.valueOf(ta2.i(jC0))}, 1)));
        } else {
            String strB = vo0.b(str);
            String str2 = String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{Double.valueOf(ta2.i(jC0))}, 1));
            String str3 = String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{Double.valueOf(ta2.i(jC02))}, 1));
            int i2 = this.c;
            StringBuilder sbO = um2.o("Opened ", strB, " in ", str2, " (");
            sbO.append(str3);
            sbO.append(" total) after ");
            sbO.append(i2);
            sbO.append(" attempts.");
            string = sbO.toString();
        }
        Log.i("CXCP", string);
        synchronized (this.o) {
            tfVar = this.q;
            if (tfVar == null) {
                this.p = true;
            }
        }
        CameraDevice.StateCallback stateCallback = this.l;
        if (stateCallback != null) {
            stateCallback.onOpened(cameraDevice);
        }
        if (tfVar != null) {
            ml0 ml0Var = this.g;
            f00 f00Var = this.k;
            jm0 jm0Var = this.h;
            String str4 = this.a;
            ml0Var.a(null, cameraDevice, this, f00Var, f(jm0Var, str4, tfVar.c) && jm0Var.a(str4), f(this.h, this.a, tfVar.c));
            return;
        }
        qf qfVar = new qf(this.b, cameraDevice, this.a, this.f, this.m, this.j);
        f00 f00Var2 = this.k;
        f00Var2.getClass();
        if (Build.VERSION.SDK_INT >= 30) {
            synchronized (f00Var2.c) {
                f00Var2.e.add(qfVar);
                g00 g00VarA = f00Var2.a();
                if (g00VarA != null) {
                    n85 n85Var = f00Var2.b;
                    ck1 ck1Var = f00Var2.a;
                    c7 c7Var = new c7((Object) qfVar, (Object) g00VarA, ek1Var, (byte) 3);
                    n85Var.getClass();
                    ck1Var.getClass();
                    rr5.Y(ck1Var, null, lm1.h0, new o50((Object) n85Var, (Object) c7Var, ek1Var, (byte) 9), 1);
                }
            }
        }
        this.v.n(null, new vq0(qfVar));
        synchronized (this.o) {
            this.p = false;
            tfVar2 = this.q;
        }
        if (tfVar2 != null) {
            this.v.n(null, new uq0(tfVar2.c));
            ml0 ml0Var2 = this.g;
            f00 f00Var3 = this.k;
            jm0 jm0Var2 = this.h;
            String str5 = this.a;
            ml0Var2.a(qfVar, cameraDevice, this, f00Var3, f(jm0Var2, str5, tfVar2.c) && jm0Var2.a(str5), f(this.h, this.a, tfVar2.c));
            this.v.n(null, d(tfVar2));
        }
        Trace.endSection();
    }

    public final String toString() {
        return u06.k(this.n, "CameraState-");
    }
}
