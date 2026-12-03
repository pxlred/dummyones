package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sm extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sm(Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.j0 = obj;
        this.k0 = obj2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.k0;
        Object obj3 = this.j0;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                new sm((um) obj3, obj2, ek1Var, (byte) 0).q(dj9Var);
                break;
            case 1:
                new sm((CameraDevice) obj3, (vc7) obj2, ek1Var, (byte) 1).q(dj9Var);
                break;
            case 2:
                new sm((nu0) obj3, (iu0) obj2, ek1Var, (byte) 2).q(dj9Var);
                break;
            default:
                new sm((nu0) obj3, (cd9) obj2, ek1Var, (byte) 3).q(dj9Var);
                break;
        }
        return dj9Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.k0;
        Object obj3 = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                um umVar = (um) obj3;
                umVar.d();
                Object objC = umVar.c(obj2);
                umVar.d.Y.setValue(objC);
                umVar.f.setValue(objC);
                return dj9Var;
            case 1:
                xa2 xa2Var = xa2.NANOSECONDS;
                x32.R(obj);
                CameraDevice cameraDevice = (CameraDevice) obj3;
                if (cameraDevice != null) {
                    Log.i("CXCP", "Closing Camera " + cameraDevice.getId());
                    String strN = u06.n("CXCP#CameraDevice-", cameraDevice.getId(), "#close");
                    long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    try {
                        Trace.beginSection(strN);
                        try {
                            cameraDevice.close();
                        } catch (NullPointerException e) {
                            Log.w("CXCP", "NPE encountered during CameraDevice.close()", e);
                        }
                    } finally {
                        Trace.endSection();
                        long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
                        ww1 ww1Var = ta2.Y;
                        fo0.A(strN, " - ", String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos2, jElapsedRealtimeNanos, xa2Var)}, 1)), "CXCP");
                    }
                }
                ((vc7) obj2).X = true;
                return dj9Var;
            case 2:
                x32.R(obj);
                nu0 nu0Var = (nu0) obj3;
                iu0 iu0Var = (iu0) obj2;
                try {
                    Trace.beginSection(nu0Var + " CameraCaptureSessionWrapper#close");
                    Log.d("CXCP", "Closing capture session for " + nu0Var);
                    wl1.y(iu0Var.a);
                    return dj9Var;
                } finally {
                }
            default:
                x32.R(obj);
                nu0 nu0Var2 = (nu0) obj3;
                cd9 cd9Var = (cd9) obj2;
                try {
                    Trace.beginSection(nu0Var2 + " stopRepeating");
                    cd9Var.F();
                    Trace.endSection();
                    try {
                        Trace.beginSection(nu0Var2 + " abortCaptures");
                        cd9Var.a();
                        return dj9Var;
                    } finally {
                    }
                } finally {
                }
        }
    }
}
