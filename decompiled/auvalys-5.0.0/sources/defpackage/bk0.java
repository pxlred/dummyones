package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import android.util.Log;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bk0 {
    public final x89 a;
    public final kl0 b;
    public final im0 c;
    public final dm0 d;
    public final or1 e;
    public final Object f;
    public final LinkedHashSet g;

    public bk0(x89 x89Var, kl0 kl0Var, im0 im0Var, dm0 dm0Var, or1 or1Var, Context context) {
        x89Var.getClass();
        kl0Var.getClass();
        im0Var.getClass();
        dm0Var.getClass();
        this.a = x89Var;
        this.b = kl0Var;
        this.c = im0Var;
        this.d = dm0Var;
        this.e = or1Var;
        this.f = new Object();
        this.g = new LinkedHashSet();
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(jo0 jo0Var, fk1 fk1Var) {
        ak0 ak0Var;
        SessionConfiguration sessionConfigurationF;
        jo0 jo0Var2;
        za zaVar;
        OutputConfiguration outputConfiguration;
        em0 em0Var;
        CaptureRequest.Builder builderCreateCaptureRequest;
        int i;
        jo0 jo0Var3 = jo0Var;
        if (fk1Var instanceof ak0) {
            ak0Var = (ak0) fk1Var;
            int i2 = ak0Var.m0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ak0Var.m0 = i2 - Integer.MIN_VALUE;
            } else {
                ak0Var = new ak0(this, fk1Var);
            }
        }
        Object objA = ak0Var.k0;
        int i3 = ak0Var.m0;
        kl0 kl0Var = this.b;
        jm1 jm1Var = jm1.X;
        if (i3 == 0) {
            x32.R(objA);
            if (Build.VERSION.SDK_INT < 35) {
                return new xg1(0);
            }
            String str = jo0Var3.a;
            ak0Var.h0 = jo0Var3;
            ak0Var.m0 = 1;
            objA = kl0Var.a(str, ak0Var);
            if (objA != jm1Var) {
            }
            return jm1Var;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            SessionConfiguration sessionConfigurationG = v60.g(ak0Var.j0);
            zaVar = ak0Var.i0;
            jo0Var2 = ak0Var.h0;
            x32.R(objA);
            sessionConfigurationF = sessionConfigurationG;
            em0Var = (em0) objA;
            if (em0Var == null) {
                int i4 = jo0Var2.f;
                String str2 = em0Var.b;
                fm0 fm0Var = em0Var.c;
                try {
                    builderCreateCaptureRequest = em0Var.a.createCaptureRequest(i4);
                } catch (Exception e) {
                    if (e instanceof CameraAccessException) {
                        Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                        CameraAccessException cameraAccessException = (CameraAccessException) e;
                        int reason = cameraAccessException.getReason();
                        boolean z = true;
                        if (reason != 1) {
                            if (reason == 2) {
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
                            z = true;
                        } else {
                            i = 3;
                        }
                        fm0Var.a(i, str2, z);
                    } else if ((e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                        fm0Var.a(9, str2, false);
                    } else {
                        if (!(e instanceof IllegalStateException)) {
                            throw e;
                        }
                        Log.d("CXCP", "Failed to execute call: Camera may be closed");
                    }
                }
            } else {
                builderCreateCaptureRequest = null;
            }
            if (builderCreateCaptureRequest != null) {
                for (Map.Entry entry : jo0Var2.g.entrySet()) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    CaptureRequest.Key key2 = key instanceof CaptureRequest.Key ? (CaptureRequest.Key) key : null;
                    if (key2 != null) {
                        builderCreateCaptureRequest.set(key2, value);
                    }
                }
                CaptureRequest captureRequestBuild = builderCreateCaptureRequest.build();
                captureRequestBuild.getClass();
                sessionConfigurationF.getClass();
                sessionConfigurationF.setSessionParameters(captureRequestBuild);
            }
            Integer num = zaVar == null ? new Integer(zaVar.a(sessionConfigurationF).a) : null;
            return num == null ? new xg1(num.intValue()) : new xg1(0);
        }
        jo0Var3 = ak0Var.h0;
        x32.R(objA);
        za zaVar2 = (za) objA;
        int i5 = jo0Var3.h;
        String str3 = jo0Var3.a;
        if (i5 == 0) {
            i5 = 0;
        } else if (i5 == 1) {
            i5 = 1;
        } else if (i5 == 2) {
            Log.i("CXCP", "Unsupported session mode: ".concat(rr5.s0(i5)));
            return new xg1(0);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = jo0Var3.b.iterator();
        while (it.hasNext()) {
            for (q36 q36Var : ((hr0) it.next()).a) {
                int i6 = q36Var.b;
                String str4 = q36Var.c;
                jj jjVarM = n69.m(null, Integer.valueOf(i6), js5.t0, q36Var.d, q36Var.e, q36Var.f, q36Var.g, q36Var.i, q36Var.a, false, 0, !(str4 == null ? false : str4.equals(str3)) ? str4 : null, 1536);
                if (jjVarM != null && (outputConfiguration = (OutputConfiguration) jjVarM.e(OutputConfiguration.class)) != null) {
                    linkedHashSet.add(outputConfiguration);
                }
            }
        }
        sessionConfigurationF = up.f(i5, i81.s1(linkedHashSet));
        ak0Var.h0 = jo0Var3;
        ak0Var.i0 = zaVar2;
        ak0Var.j0 = sessionConfigurationF;
        ak0Var.m0 = 2;
        Object objB = kl0Var.b(str3, ak0Var);
        if (objB != jm1Var) {
            jo0Var2 = jo0Var3;
            zaVar = zaVar2;
            objA = objB;
            em0Var = (em0) objA;
            if (em0Var == null) {
            }
            if (builderCreateCaptureRequest != null) {
            }
            if (zaVar == null) {
            }
            if (num == null) {
            }
        }
        return jm1Var;
    }
}
