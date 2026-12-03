package defpackage;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import androidx.camera.camera2.compat.quirk.ExcludePhysicalCameraIdQuirk;
import androidx.camera.camera2.compat.quirk.ZslDisablerQuirk;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ap0 implements cp0, tj9 {
    public final sp0 X;
    public final ln0 Y;
    public final sq0 Z;
    public final xm0 h0;
    public final lq0 i0;
    public final ln8 j0;
    public final rt3 k0;
    public final pq0 l0;
    public final Set m0;
    public final sw8 n0;
    public final sw8 o0;
    public final List p0;

    public ap0(sp0 sp0Var, ln0 ln0Var, sq0 sq0Var, sn0 sn0Var, lv5 lv5Var, xm0 xm0Var, vu2 vu2Var, lq0 lq0Var, pe2 pe2Var, ln8 ln8Var, rt3 rt3Var, ya4 ya4Var, pq0 pq0Var) {
        String str;
        ed6 ed6Var;
        sp0Var.getClass();
        ln0Var.getClass();
        sq0Var.getClass();
        sn0Var.getClass();
        lv5Var.getClass();
        xm0Var.getClass();
        vu2Var.getClass();
        lq0Var.getClass();
        pe2Var.getClass();
        ln8Var.getClass();
        rt3Var.getClass();
        ya4Var.getClass();
        pq0Var.getClass();
        this.X = sp0Var;
        this.Y = ln0Var;
        this.Z = sq0Var;
        this.h0 = xm0Var;
        this.i0 = lq0Var;
        this.j0 = ln8Var;
        this.k0 = rt3Var;
        this.l0 = pq0Var;
        new LinkedHashMap();
        lp0 lp0Var = sp0Var.b;
        CameraCharacteristics.Key key = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
        key.getClass();
        uk0 uk0Var = (uk0) lp0Var;
        uk0Var.getClass();
        Object objH = uk0Var.h(key);
        Integer num = (Integer) (objH != null ? objH : -1);
        final byte b = 1;
        if (num.intValue() == 2) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LEGACY";
        } else if (num.intValue() == 4) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_EXTERNAL";
        } else if (num.intValue() == 0) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED";
        } else if (num.intValue() == 1) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_FULL";
        } else if (num.intValue() == 3) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_3";
        } else {
            str = "Unknown value: " + num;
        }
        if (o32.P(4, "CXCP")) {
            Log.i("CXCP", "Device Level: ".concat(str));
        }
        ExcludePhysicalCameraIdQuirk excludePhysicalCameraIdQuirk = (ExcludePhysicalCameraIdQuirk) w12.a().b(ExcludePhysicalCameraIdQuirk.class);
        Set set = (excludePhysicalCameraIdQuirk == null || (set = excludePhysicalCameraIdQuirk.a) == null) ? le2.X : set;
        Set set2 = (Set) uk0Var.m0.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : set2) {
            if (!set.contains(((vo0) obj).a)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        final byte b2 = 0;
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            String str2 = ((vo0) obj2).a;
            lp0 lp0VarG = uk0Var.g(str2);
            if (s55.C(lp0VarG)) {
                ed6Var = new ed6(new sp0(new ln0(str2, (byte) 0), lp0VarG), this.k0, this);
            } else {
                if (o32.P(3, "CXCP")) {
                    fo0.A("Physical camera ", vo0.b(str2), " is filtered out because its capabilities do not contain REQUEST_AVAILABLE_CAPABILITIES_BACKWARD_COMPATIBLE.", "CXCP");
                }
                ed6Var = null;
            }
            if (ed6Var != null) {
                arrayList2.add(ed6Var);
            }
        }
        this.m0 = i81.x1(arrayList2);
        this.n0 = new sw8(new f13(this) { // from class: zo0
            public final /* synthetic */ ap0 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                byte b3 = b2;
                ap0 ap0Var = this.Y;
                switch (b3) {
                    case 0:
                        kp0 kp0Var = lp0.i;
                        lp0 lp0Var2 = ap0Var.X.b;
                        kp0Var.getClass();
                        return Boolean.valueOf(kp0.c(lp0Var2));
                    default:
                        sp0 sp0Var2 = ap0Var.X;
                        sp0Var2.getClass();
                        sk0 sk0Var = new sk0();
                        String str3 = sp0Var2.a.Y;
                        return sk0Var;
                }
            }
        });
        this.o0 = new sw8(new f13(this) { // from class: zo0
            public final /* synthetic */ ap0 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                byte b3 = b;
                ap0 ap0Var = this.Y;
                switch (b3) {
                    case 0:
                        kp0 kp0Var = lp0.i;
                        lp0 lp0Var2 = ap0Var.X.b;
                        kp0Var.getClass();
                        return Boolean.valueOf(kp0.c(lp0Var2));
                    default:
                        sp0 sp0Var2 = ap0Var.X;
                        sp0Var2.getClass();
                        sk0 sk0Var = new sk0();
                        String str3 = sp0Var2.a.Y;
                        return sk0Var;
                }
            }
        });
        this.p0 = r55.E(this.X.b);
    }

    @Override // defpackage.yo0
    public final int A(int i) {
        lp0 lp0Var = this.X.b;
        CameraCharacteristics.Key key = CameraCharacteristics.SENSOR_ORIENTATION;
        key.getClass();
        Object objH = ((uk0) lp0Var).h(key);
        objH.getClass();
        return s38.I0(s38.Y0(i), ((Number) objH).intValue(), 1 == t());
    }

    @Override // defpackage.cp0
    public final Object C() {
        Object objE = ((uk0) this.X.b).e(CameraCharacteristics.class);
        objE.getClass();
        return (CameraCharacteristics) objE;
    }

    @Override // defpackage.cp0
    public final h57 D() {
        return this.i0.a();
    }

    @Override // defpackage.cp0
    public final List F(int i) {
        Size[] sizeArrA = this.j0.a(i);
        return sizeArrA != null ? rt.g1(sizeArrA) : ge2.X;
    }

    @Override // defpackage.cp0
    public final boolean G(ArrayList arrayList) {
        kp0 kp0Var = lp0.i;
        lp0 lp0Var = this.X.b;
        kp0Var.getClass();
        if (kp0.b(lp0Var) && w12.a().b(ZslDisablerQuirk.class) == null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (this.p0.contains((Size) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.yo0
    public final float I() {
        sp0 sp0Var = this.X;
        Float fA = this.k0.a(sp0Var.b);
        if (fA != null) {
            return fA.floatValue();
        }
        if (!o32.P(5, "CXCP")) {
            return 1.0f;
        }
        Log.w("CXCP", "Failed to calculate intrinsic zoom ratio for ".concat(vo0.b(sp0Var.a.Y)));
        return 1.0f;
    }

    @Override // defpackage.cp0
    public final Set J() {
        lp0 lp0Var = this.X.b;
        CameraCharacteristics.Key key = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
        key.getClass();
        int[] iArr = (int[]) ((uk0) lp0Var).h(key);
        return iArr != null ? rt.h1(iArr) : le2.X;
    }

    @Override // defpackage.cp0
    public final Set M() {
        ln8 ln8Var = this.j0;
        tc7 tc7Var = ln8Var.f;
        sw8 sw8Var = ln8Var.e;
        Integer[] numArrU = tc7Var.u();
        if (numArrU == null) {
            numArrU = null;
        } else if (!((Set) sw8Var.getValue()).isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Integer num : numArrU) {
                if (!((Set) sw8Var.getValue()).contains(Integer.valueOf(num.intValue()))) {
                    arrayList.add(num);
                }
            }
            numArrU = (Integer[]) arrayList.toArray(new Integer[0]);
        }
        return numArrU != null ? rt.i1(numArrU) : le2.X;
    }

    @Override // defpackage.cp0
    public final boolean O() {
        kp0 kp0Var = lp0.i;
        lp0 lp0Var = this.X.b;
        kp0Var.getClass();
        return kp0.a(lp0Var);
    }

    @Override // defpackage.cp0
    public final void P(ym0 ym0Var) {
        xm0 xm0Var = this.h0;
        xm0Var.getClass();
        synchronized (xm0Var.X) {
            xm0Var.X.remove(ym0Var);
            xm0Var.Z = q65.n0(xm0Var.X);
        }
    }

    @Override // defpackage.tj9
    public final Object e(Class cls) {
        if (cls.equals(sk0.class)) {
            sk0 sk0Var = (sk0) this.o0.getValue();
            sk0Var.getClass();
            return sk0Var;
        }
        boolean zEquals = cls.equals(sp0.class);
        sp0 sp0Var = this.X;
        if (zEquals) {
            sp0Var.getClass();
            return sp0Var;
        }
        if (!cls.equals(lp0.class)) {
            return ((uk0) sp0Var.b).e(cls);
        }
        lp0 lp0Var = sp0Var.b;
        lp0Var.getClass();
        return lp0Var;
    }

    @Override // defpackage.yo0
    public final int f() {
        return A(0);
    }

    @Override // defpackage.cp0
    public final void g(rs0 rs0Var) {
        this.h0.a(rs0Var, a32.Z);
    }

    @Override // defpackage.cp0
    public final boolean h() {
        lp0 lp0Var = this.X.b;
        CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES;
        key.getClass();
        int[] iArr = (int[]) ((uk0) lp0Var).h(key);
        return iArr != null && rt.t0(1, iArr);
    }

    @Override // defpackage.cp0
    public final String i() {
        return this.Y.Y;
    }

    @Override // defpackage.yo0
    public final Set n() {
        return this.m0;
    }

    @Override // defpackage.cp0
    public final Rect o() {
        lp0 lp0Var = this.X.b;
        CameraCharacteristics.Key key = CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE;
        key.getClass();
        Rect rect = (Rect) ((uk0) lp0Var).h(key);
        if ("robolectric".equals(Build.FINGERPRINT) && rect == null) {
            return new Rect(0, 0, 4000, 3000);
        }
        rect.getClass();
        return rect;
    }

    @Override // defpackage.yo0
    public final bq5 r() {
        return this.Z.d;
    }

    @Override // defpackage.yo0
    public final int t() {
        lp0 lp0Var = this.X.b;
        CameraCharacteristics.Key key = CameraCharacteristics.LENS_FACING;
        key.getClass();
        Object objH = ((uk0) lp0Var).h(key);
        objH.getClass();
        int iIntValue = ((Number) objH).intValue();
        if (iIntValue == 0) {
            return 0;
        }
        int i = 1;
        if (iIntValue != 1) {
            i = 2;
            if (iIntValue != 2) {
                if (!o32.P(5, "CXCP")) {
                    return -1;
                }
                Log.w("CXCP", "Unrecognized lens facing: " + iIntValue + "!");
                return -1;
            }
        }
        return i;
    }

    public final String toString() {
        return "CameraInfoAdapter<" + this.Y + ".cameraId>";
    }

    @Override // defpackage.cp0
    public final void v(ss ssVar, us0 us0Var) {
        pq0 pq0Var = this.l0;
        pq0Var.getClass();
        synchronized (pq0Var.a) {
        }
    }

    @Override // defpackage.yo0
    public final String x() {
        return ((Boolean) this.n0.getValue()).booleanValue() ? "androidx.camera.camera2.legacy" : "androidx.camera.camera2";
    }

    @Override // defpackage.cp0
    public final void z(us0 us0Var) {
        us0Var.getClass();
        pq0 pq0Var = this.l0;
        pq0Var.getClass();
        synchronized (pq0Var.a) {
        }
    }
}
