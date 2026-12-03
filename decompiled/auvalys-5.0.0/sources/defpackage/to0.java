package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.util.Log;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class to0 implements vn0, AutoCloseable {
    public final pr5 X;
    public final g63 Y;
    public final jk1 Z;
    public final ro0 h0;
    public final so0 i0;
    public final int j0;

    public to0(pr5 pr5Var, g63 g63Var, jk1 jk1Var, ro0 ro0Var, so0 so0Var) {
        pr5Var.getClass();
        g63Var.getClass();
        jk1Var.getClass();
        ro0Var.getClass();
        so0Var.getClass();
        this.X = pr5Var;
        this.Y = g63Var;
        this.Z = jk1Var;
        this.h0 = ro0Var;
        this.i0 = so0Var;
        my myVar = uo0.a;
        myVar.getClass();
        this.j0 = my.b.incrementAndGet(myVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ed1 l(to0 to0Var, long j, int i) {
        Map map;
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = (i & 1) != 0 ? null : bool;
        Boolean bool3 = (i & 4) != 0 ? null : bool;
        long j2 = (i & 32) != 0 ? 3000000000L : j;
        if (to0Var.X.a()) {
            k91.e("Cannot call unlock3A on ", to0Var, " after close.");
            return null;
        }
        jk1 jk1Var = to0Var.Z;
        Long l = new Long(j2);
        ed1 ed1Var = jk1.g;
        g63 g63Var = jk1Var.a;
        kp0 kp0Var = lp0.i;
        lp0 lp0Var = jk1Var.b;
        kp0Var.getClass();
        lp0Var.getClass();
        CameraCharacteristics.Key key = CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE;
        key.getClass();
        uk0 uk0Var = (uk0) lp0Var;
        Float f = (Float) uk0Var.h(key);
        boolean zO = false;
        byte b = 4;
        boolean z = true;
        if (f == null) {
            CameraCharacteristics.Key key2 = CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES;
            key2.getClass();
            int[] iArr = (int[]) uk0Var.h(key2);
            if (iArr == null || (!rt.t0(1, iArr) && !rt.t0(2, iArr) && !rt.t0(4, iArr) && !rt.t0(3, iArr))) {
            }
        } else if (f.floatValue() <= 0.0f) {
            z = false;
        }
        Boolean bool4 = !z ? null : bool;
        if (!tt3.o0(bool2, bool) && !tt3.o0(bool4, bool) && !tt3.o0(bool3, bool)) {
            return jk1.k;
        }
        if (g63Var.b.l() == null) {
            return ed1Var;
        }
        if (tt3.o0(bool4, bool)) {
            Log.d("CXCP", "unlock3A - sending a request to unlock af first.");
            Map map2 = jk1.f;
            map2.getClass();
            e63 e63Var = g63Var.b;
            if (e63Var.l() != null) {
                zO = e63Var.l0.O(new w53(map2));
            } else {
                qi0.p("Cannot submit parameters without an active repeating request!");
            }
            if (!zO) {
                Log.d("CXCP", "unlock3A - failed to send a request to unlock af first.");
                return ed1Var;
            }
            o63.c(jk1Var.c, null, null, null, null, null, null, null, null, Boolean.FALSE, null, 1535);
        }
        boolean zO0 = tt3.o0(bool2, bool);
        boolean zO02 = tt3.o0(bool4, bool);
        boolean zO03 = tt3.o0(bool3, bool);
        if (zO0 || zO02 || zO03) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (zO0) {
                linkedHashMap.put(CaptureResult.CONTROL_AE_STATE, jk1.h);
            }
            if (zO02) {
                linkedHashMap.put(CaptureResult.CONTROL_AF_STATE, jk1.i);
            }
            if (zO03) {
                linkedHashMap.put(CaptureResult.CONTROL_AWB_STATE, jk1.j);
            }
            map = linkedHashMap;
        } else {
            map = he2.X;
        }
        wg7 wg7Var = new wg7(new y41(map, b), 60, l);
        yk4 yk4Var = jk1Var.d;
        yk4Var.getClass();
        yk4Var.X.add(wg7Var);
        Boolean bool5 = tt3.o0(bool2, bool) ? Boolean.FALSE : null;
        Boolean bool6 = tt3.o0(bool3, bool) ? Boolean.FALSE : null;
        if (bool5 != null || bool6 != null) {
            Log.d("CXCP", "unlock3A - updating graph state, aeLock=" + bool5 + ", awbLock=" + bool6);
            o63.c(jk1Var.c, null, null, null, null, null, null, null, bool5, null, bool6, 767);
        }
        g63Var.e(jk1Var.c.b());
        return wg7Var.h0;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.h0.a) {
        }
        synchronized (this.i0.a) {
        }
        this.X.b();
    }

    public final ed1 j() {
        wa waVar = null;
        if (this.X.a()) {
            k91.e("Cannot call setTorchOn on ", this, " after close.");
            return null;
        }
        jk1 jk1Var = this.Z;
        jk1Var.getClass();
        kp0 kp0Var = lp0.i;
        lp0 lp0Var = jk1Var.b;
        kp0Var.getClass();
        lp0Var.getClass();
        CameraCharacteristics.Key key = CameraCharacteristics.FLASH_INFO_AVAILABLE;
        key.getClass();
        uk0 uk0Var = (uk0) lp0Var;
        Boolean bool = (Boolean) uk0Var.h(key);
        if (!(bool != null ? bool.booleanValue() : false)) {
            Log.w("CXCP", "setTorchOn - " + vo0.b(uk0Var.X) + " does not have a flash unit, ignoring.");
            return jk1.g;
        }
        wa waVar2 = jk1Var.c.a().a;
        List list = wa.b;
        int i = 1;
        if ((waVar2 == null || waVar2.a != 1) && (waVar2 == null || waVar2.a != 0)) {
            waVar = new wa(i);
        }
        return jk1Var.a(waVar, null, null, new pr2(2), null, null, null);
    }

    public final String toString() {
        return u06.k(this.j0, "CameraGraph.Session-");
    }
}
