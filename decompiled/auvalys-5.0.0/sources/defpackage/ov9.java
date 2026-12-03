package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ov9 implements yn0 {
    public final qf X;
    public final Object Y = new Object();
    public boolean Z;

    public ov9(qf qfVar) {
        this.X = qfVar;
    }

    @Override // defpackage.yn0
    public final void E() {
        this.X.E();
    }

    @Override // defpackage.yn0
    public final boolean K(oy7 oy7Var) {
        boolean zK;
        synchronized (this.Y) {
            try {
                if (this.Z) {
                    Log.w("CXCP", "createCaptureSession failed: Virtual device disconnected");
                    oy7Var.e.a();
                    zK = false;
                } else {
                    zK = this.X.K(oy7Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zK;
    }

    @Override // defpackage.yn0
    public final CaptureRequest.Builder N(int i) {
        CaptureRequest.Builder builderN;
        synchronized (this.Y) {
            try {
                if (this.Z) {
                    Log.w("CXCP", "createCaptureRequest failed: Virtual device disconnected");
                    builderN = null;
                } else {
                    builderN = this.X.N(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return builderN;
    }

    @Override // defpackage.tj9
    public final Object e(Class cls) {
        return this.X.e(cls);
    }

    @Override // defpackage.yn0
    public final boolean f0(List list, ll0 ll0Var) {
        boolean zF0;
        synchronized (this.Y) {
            try {
                if (this.Z) {
                    Log.w("CXCP", "createCaptureSession failed: Virtual device disconnected");
                    zF0 = false;
                } else {
                    zF0 = this.X.f0(list, ll0Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zF0;
    }

    @Override // defpackage.yn0
    public final void g0() {
        this.X.g0();
    }

    @Override // defpackage.yn0
    public final boolean h0(vm2 vm2Var) {
        boolean zH0;
        synchronized (this.Y) {
            try {
                if (this.Z) {
                    Log.w("CXCP", "createExtensionSession failed: Virtual device disconnected");
                    vm2Var.g.a();
                    zH0 = false;
                } else {
                    zH0 = this.X.h0(vm2Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zH0;
    }

    @Override // defpackage.yn0
    public final boolean j(xq3 xq3Var, ArrayList arrayList, nu0 nu0Var) {
        boolean zJ;
        synchronized (this.Y) {
            try {
                if (this.Z) {
                    Log.w("CXCP", "createReprocessableCaptureSessionByConfigurations failed: Virtual device disconnected");
                    nu0Var.a();
                    zJ = false;
                } else {
                    zJ = this.X.j(xq3Var, arrayList, nu0Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zJ;
    }

    @Override // defpackage.yn0
    public final boolean k0(ArrayList arrayList, nu0 nu0Var) {
        boolean zK0;
        synchronized (this.Y) {
            try {
                if (this.Z) {
                    Log.w("CXCP", "createConstrainedHighSpeedCaptureSession failed: Virtual device disconnected");
                    nu0Var.a();
                    zK0 = false;
                } else {
                    zK0 = this.X.k0(arrayList, nu0Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zK0;
    }

    @Override // defpackage.yn0
    public final boolean p(ArrayList arrayList, nu0 nu0Var) {
        boolean zP;
        synchronized (this.Y) {
            try {
                if (this.Z) {
                    Log.w("CXCP", "createCaptureSessionByOutputConfigurations failed: Virtual device disconnected");
                    nu0Var.a();
                    zP = false;
                } else {
                    zP = this.X.p(arrayList, nu0Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zP;
    }

    @Override // defpackage.yn0
    public final String s() {
        return this.X.Z;
    }

    @Override // defpackage.yn0
    public final CaptureRequest.Builder w(TotalCaptureResult totalCaptureResult) {
        CaptureRequest.Builder builderW;
        synchronized (this.Y) {
            try {
                if (this.Z) {
                    Log.w("CXCP", "createReprocessCaptureRequest failed: Virtual device disconnected");
                    builderW = null;
                } else {
                    builderW = this.X.w(totalCaptureResult);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return builderW;
    }

    @Override // defpackage.yn0
    public final void y(int i) {
        this.X.y(i);
    }
}
