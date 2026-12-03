package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gl0 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ String j0;
    public final /* synthetic */ kl0 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gl0(String str, kl0 kl0Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = str;
        this.k0 = kl0Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((gl0) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        kl0 kl0Var = this.k0;
        String str = this.j0;
        switch (b) {
            case 0:
                return new gl0(str, kl0Var, ek1Var, (byte) 0);
            default:
                return new gl0(str, kl0Var, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws Exception {
        int i;
        Boolean boolValueOf;
        int i2;
        CameraDevice.CameraDeviceSetup cameraDeviceSetup;
        int i3;
        byte b = this.i0;
        kl0 kl0Var = this.k0;
        String str = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                Log.d("CXCP", "Initializing CameraDeviceSetupCompat for ".concat(vo0.b(str)));
                fm0 fm0Var = kl0Var.d;
                try {
                    xn0 xn0Var = (xn0) kl0Var.m.getValue();
                    xn0Var.getClass();
                    ArrayList arrayList = new ArrayList();
                    ok0 ok0Var = xn0Var.a;
                    if (ok0Var != null) {
                        arrayList.add(new za(ok0Var.a, str));
                    }
                    ok0 ok0Var2 = xn0Var.b;
                    if (ok0Var2 != null) {
                        try {
                            arrayList.add(new za(ok0Var2.a, str));
                        } catch (UnsupportedOperationException unused) {
                        }
                    }
                    return new za(arrayList);
                } catch (Exception e) {
                    if (e instanceof CameraAccessException) {
                        Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                        CameraAccessException cameraAccessException = (CameraAccessException) e;
                        int reason = cameraAccessException.getReason();
                        if (reason == 1) {
                            i = 3;
                        } else if (reason == 2) {
                            i = 6;
                        } else if (reason == 3) {
                            i = 0;
                        } else if (reason == 4) {
                            i = 1;
                        } else if (reason != 5) {
                            Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                            i = 11;
                        } else {
                            i = 2;
                        }
                        fm0Var.a(i, str, true);
                    } else if ((e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                        fm0Var.a(9, str, false);
                    } else {
                        if (!(e instanceof IllegalStateException)) {
                            throw e;
                        }
                        Log.d("CXCP", "Failed to execute call: Camera may be closed");
                    }
                    return null;
                }
            default:
                x32.R(obj);
                a07 a07Var = kl0Var.a;
                fm0 fm0Var2 = kl0Var.d;
                try {
                    boolValueOf = Boolean.valueOf(((CameraManager) a07Var.get()).isCameraDeviceSetupSupported(str));
                } catch (Exception e2) {
                    if (e2 instanceof CameraAccessException) {
                        Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e2.getMessage());
                        CameraAccessException cameraAccessException2 = (CameraAccessException) e2;
                        int reason2 = cameraAccessException2.getReason();
                        if (reason2 == 1) {
                            i2 = 3;
                        } else if (reason2 == 2) {
                            i2 = 6;
                        } else if (reason2 == 3) {
                            i2 = 0;
                        } else if (reason2 == 4) {
                            i2 = 1;
                        } else if (reason2 != 5) {
                            Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException2);
                            i2 = 11;
                        } else {
                            i2 = 2;
                        }
                        fm0Var2.a(i2, str, true);
                    } else if ((e2 instanceof IllegalArgumentException) || (e2 instanceof SecurityException) || (e2 instanceof UnsupportedOperationException) || (e2 instanceof NullPointerException)) {
                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e2.getMessage());
                        fm0Var2.a(9, str, false);
                    } else {
                        if (!(e2 instanceof IllegalStateException)) {
                            throw e2;
                        }
                        Log.d("CXCP", "Failed to execute call: Camera may be closed");
                    }
                    boolValueOf = null;
                }
                if (tt3.o0(boolValueOf, Boolean.TRUE)) {
                    Log.d("CXCP", "Initializing CameraDeviceSetup for ".concat(vo0.b(str)));
                    try {
                        cameraDeviceSetup = ((CameraManager) a07Var.get()).getCameraDeviceSetup(str);
                    } catch (Exception e3) {
                        if (e3 instanceof CameraAccessException) {
                            Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e3.getMessage());
                            CameraAccessException cameraAccessException3 = (CameraAccessException) e3;
                            int reason3 = cameraAccessException3.getReason();
                            if (reason3 == 1) {
                                i3 = 3;
                            } else if (reason3 == 2) {
                                i3 = 6;
                            } else if (reason3 == 3) {
                                i3 = 0;
                            } else if (reason3 == 4) {
                                i3 = 1;
                            } else if (reason3 != 5) {
                                Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException3);
                                i3 = 11;
                            } else {
                                i3 = 2;
                            }
                            fm0Var2.a(i3, str, true);
                        } else if ((e3 instanceof IllegalArgumentException) || (e3 instanceof SecurityException) || (e3 instanceof UnsupportedOperationException) || (e3 instanceof NullPointerException)) {
                            Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e3.getMessage());
                            fm0Var2.a(9, str, false);
                        } else {
                            if (!(e3 instanceof IllegalStateException)) {
                                throw e3;
                            }
                            Log.d("CXCP", "Failed to execute call: Camera may be closed");
                        }
                        cameraDeviceSetup = null;
                    }
                    if (cameraDeviceSetup != null) {
                        return new em0(cameraDeviceSetup, str, fm0Var2);
                    }
                }
                return null;
        }
    }
}
