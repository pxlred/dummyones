package defpackage;

import android.os.Build;
import android.os.Trace;
import android.util.ArrayMap;
import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class di implements hu0 {
    public final x89 a;
    public final jo0 b;
    public final sn8 c;
    public final im0 d;
    public final hp8 e;

    public di(x89 x89Var, jo0 jo0Var, sn8 sn8Var, im0 im0Var, hp8 hp8Var) {
        x89Var.getClass();
        im0Var.getClass();
        hp8Var.getClass();
        this.a = x89Var;
        this.b = jo0Var;
        this.c = sn8Var;
        this.d = im0Var;
        this.e = hp8Var;
    }

    @Override // defpackage.hu0
    public final gu0 a(yn0 yn0Var, Map map, nu0 nu0Var) throws Exception {
        rk0 rk0VarB;
        nu0Var.getClass();
        jo0 jo0Var = this.b;
        int i = jo0Var.h;
        if (i != 2) {
            qi0.n(u06.n("Unsupported session mode: ", rr5.s0(i), " for Extension CameraGraph"));
            return null;
        }
        Object obj = jo0Var.g.get(up0.a);
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        if (num == null) {
            qi0.p("The CameraPipeKeys.camera2ExtensionMode must be set in the sessionParameters of the CameraGraph.Config when creating an Extension CameraGraph.");
            return null;
        }
        int iIntValue = num.intValue();
        if (this.b.d != null) {
            qi0.p("Reprocessing is not supported for Extensions");
            return null;
        }
        uk0 uk0Var = (uk0) this.d.a(yn0Var.s());
        Set set = (Set) uk0Var.k0.getValue();
        hp8 hp8Var = this.e;
        if (!set.contains(Integer.valueOf(iIntValue))) {
            hp8Var.getClass();
            Log.w("CXCP", yn0Var + " does not support extension mode " + iIntValue + ". Supported extensions are " + set);
        }
        if (this.b.e != null) {
            synchronized (uk0Var.j0) {
                rk0VarB = (rk0) uk0Var.j0.get(Integer.valueOf(iIntValue));
            }
            if (rk0VarB == null) {
                im0 im0Var = uk0Var.Z;
                String str = uk0Var.X;
                str.getClass();
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 31) {
                    throw new Exception(u06.k(i2, "Extension sessions are only supported on Android S or higher. Device SDK is "));
                }
                try {
                    Trace.beginSection(vo0.b(str) + "#awaitExtensionMetadata(" + iIntValue + ")");
                    synchronized (im0Var.f) {
                        ArrayMap arrayMap = (ArrayMap) im0Var.f.get(str);
                        rk0 rk0VarB2 = arrayMap != null ? (rk0) arrayMap.get(Integer.valueOf(iIntValue)) : null;
                        if (rk0VarB2 != null) {
                            rk0VarB = rk0VarB2;
                        } else if (im0Var.f()) {
                            rk0VarB = im0Var.b(iIntValue, str, true);
                        } else {
                            rk0VarB2 = im0Var.b(iIntValue, str, false);
                            ArrayMap arrayMap2 = (ArrayMap) im0Var.f.get(str);
                            if (arrayMap2 == null) {
                                arrayMap2 = new ArrayMap();
                                im0Var.f.put(str, arrayMap2);
                            }
                            arrayMap2.put(Integer.valueOf(iIntValue), rk0VarB2);
                            rk0VarB = rk0VarB2;
                        }
                    }
                    Trace.endSection();
                    synchronized (uk0Var.j0) {
                        uk0Var.j0.put(Integer.valueOf(iIntValue), rk0VarB);
                    }
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
            hp8 hp8Var2 = this.e;
            if (!((Boolean) rk0VarB.h0.getValue()).booleanValue()) {
                hp8Var2.getClass();
                Log.w("CXCP", yn0Var + " does not support Postview streams");
            }
            if (this.b.e.a.size() != 1) {
                qi0.p("Postview streams can only have one OutputStream.config object");
                return null;
            }
        }
        d36 d36VarK = bi1.k(this.b, this.c, map);
        if (d36VarK.a.isEmpty()) {
            Log.w("CXCP", "Failed to create OutputConfigurations for " + this.b);
            nu0Var.a();
            return t.G0;
        }
        if (!d36VarK.b.isEmpty()) {
            qi0.p("Deferred output is not supported for Extensions");
            return null;
        }
        wm2 wm2Var = new wm2(nu0Var);
        ArrayList arrayList = d36VarK.a;
        nu3 nu3Var = new nu3(this.a.a());
        jo0 jo0Var2 = this.b;
        if (yn0Var.h0(new vm2(arrayList, nu3Var, nu0Var, jo0Var2.f, jo0Var2.g, Integer.valueOf(iIntValue), wm2Var, d36VarK.c))) {
            return new fu0(d36VarK.b, d36VarK.d);
        }
        Log.w("CXCP", "Failed to create ExtensionCaptureSession from " + yn0Var + " for " + nu0Var + "!");
        nu0Var.a();
        return t.G0;
    }
}
