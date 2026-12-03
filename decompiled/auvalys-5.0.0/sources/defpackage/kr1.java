package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.util.Log;
import android.util.Range;
import androidx.camera.camera2.compat.quirk.CaptureIntentPreviewQuirk;
import androidx.camera.camera2.compat.quirk.ControlZoomRatioRangeAssertionErrorQuirk;
import androidx.camera.camera2.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kr1 {
    public final b07 A;
    public final b07 B;
    public final b07 C;
    public final or1 D = new or1((byte) 6, (boolean) (0 == true ? 1 : 0));
    public final b07 E;
    public final b07 F;
    public final b07 G;
    public final b07 H;
    public final b07 I;
    public final b07 J;
    public final b07 K;
    public final b07 L;
    public final ln0 a;
    public final ya4 b;
    public final ir1 c;
    public final jr1 d;
    public final b07 e;
    public final b07 f;
    public final b07 g;
    public final b07 h;
    public final b07 i;
    public final b07 j;
    public final b07 k;
    public final b07 l;
    public final b07 m;
    public final b07 n;
    public final b07 o;
    public final b07 p;
    public final b07 q;
    public final b07 r;
    public final b07 s;
    public final b07 t;
    public final b07 u;
    public final b07 v;
    public final b07 w;
    public final b07 x;
    public final b07 y;
    public final b07 z;

    /* JADX WARN: Multi-variable type inference failed */
    public kr1(ir1 ir1Var, ln0 ln0Var, ya4 ya4Var) {
        this.c = ir1Var;
        this.a = ln0Var;
        this.b = ya4Var;
        this.d = new jr1(ir1Var, this, 2, (byte) 0);
        this.e = fo0.j(ir1Var, this, 5);
        this.f = fo0.j(ir1Var, this, 4);
        this.g = fo0.j(ir1Var, this, 3);
        this.h = fo0.j(ir1Var, this, 10);
        this.i = fo0.j(ir1Var, this, 9);
        this.j = fo0.j(ir1Var, this, 8);
        this.k = fo0.j(ir1Var, this, 11);
        this.l = fo0.j(ir1Var, this, 7);
        this.m = fo0.j(ir1Var, this, 12);
        this.n = fo0.j(ir1Var, this, 6);
        this.o = fo0.j(ir1Var, this, 14);
        this.p = fo0.j(ir1Var, this, 13);
        this.q = fo0.j(ir1Var, this, 16);
        this.r = fo0.j(ir1Var, this, 15);
        this.s = fo0.j(ir1Var, this, 17);
        this.t = fo0.j(ir1Var, this, 18);
        this.u = fo0.j(ir1Var, this, 19);
        this.v = fo0.j(ir1Var, this, 20);
        this.w = fo0.j(ir1Var, this, 22);
        this.x = fo0.j(ir1Var, this, 23);
        this.y = fo0.j(ir1Var, this, 21);
        this.z = fo0.j(ir1Var, this, 25);
        this.A = fo0.j(ir1Var, this, 24);
        this.B = fo0.j(ir1Var, this, 27);
        this.C = fo0.j(ir1Var, this, 26);
        this.E = fo0.j(ir1Var, this, 29);
        this.F = fo0.j(ir1Var, this, 31);
        this.G = fo0.j(ir1Var, this, 30);
        this.H = fo0.j(ir1Var, this, 28);
        this.I = fo0.j(ir1Var, this, 32);
        this.J = fo0.j(ir1Var, this, 33);
        this.K = fo0.j(ir1Var, this, 1);
        this.L = fo0.j(ir1Var, this, 34);
        or1.r(this.D, d52.a(new jr1(ir1Var, this, 0 == true ? 1 : 0, 0 == true ? 1 : 0)));
    }

    public final zz8 a() {
        lq0 lq0Var = (lq0) this.j.get();
        lq0Var.getClass();
        h57 h57VarA = lq0Var.a();
        h57VarA.getClass();
        ArrayList arrayListC = h57VarA.c(CaptureIntentPreviewQuirk.class);
        int size = arrayListC.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayListC.get(i);
                i++;
                if (((CaptureIntentPreviewQuirk) obj).a()) {
                    break;
                }
            } else if (!h57VarA.a(ImageCaptureFailedForVideoSnapshotQuirk.class)) {
                return js5.m0;
            }
        }
        return new mt2(h57VarA);
    }

    public final c6a b() {
        Range range;
        Float f;
        sp0 sp0Var = (sp0) this.f.get();
        sp0Var.getClass();
        lp0 lp0Var = sp0Var.b;
        if ("robolectric".equals(Build.FINGERPRINT)) {
            List<CameraCharacteristics.Key> list = ov5.X;
            if (list == null || !list.isEmpty()) {
                for (CameraCharacteristics.Key key : list) {
                    if (o32.P(5, "CXCP")) {
                        Log.w("CXCP", "Failed to read " + key + " for zoom features.");
                    }
                    key.getClass();
                    if (((uk0) lp0Var).h(key) == null) {
                        return new ov5();
                    }
                }
            }
        } else if (Build.VERSION.SDK_INT >= 30) {
            Float fValueOf = Float.valueOf(1.0f);
            lp0Var.getClass();
            byte b = 3;
            try {
                CameraCharacteristics.Key key2 = CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE;
                key2.getClass();
                Range range2 = (Range) ((uk0) lp0Var).h(key2);
                if (range2 == null) {
                    if (o32.P(5, "CXCP")) {
                        Log.w("CXCP", "Failed to read CONTROL_ZOOM_RATIO_RANGE for " + vo0.b(((uk0) lp0Var).X) + "!");
                    }
                    range = new Range(fValueOf, fValueOf);
                } else {
                    Object lower = range2.getLower();
                    lower.getClass();
                    float fFloatValue = ((Number) lower).floatValue();
                    if (Math.abs(fFloatValue) >= Math.ulp(Math.abs(fFloatValue)) * 2.0d && ((Number) range2.getLower()).floatValue() >= 0.0f) {
                        f = (Float) range2.getLower();
                    } else {
                        if (o32.P(5, "CXCP")) {
                            Log.w("CXCP", "Invalid lower zoom range detected: " + range2.getLower());
                        }
                        f = fValueOf;
                    }
                    Object upper = range2.getUpper();
                    upper.getClass();
                    float fFloatValue2 = ((Number) upper).floatValue();
                    if (Math.abs(fFloatValue2) >= Math.ulp(Math.abs(fFloatValue2)) * 2.0d && ((Number) range2.getUpper()).floatValue() >= 0.0f) {
                        fValueOf = (Float) range2.getUpper();
                    } else if (o32.P(5, "CXCP")) {
                        Log.w("CXCP", "Invalid upper zoom range detected: " + range2.getUpper());
                    }
                    range = new Range(f, fValueOf);
                }
            } catch (AssertionError e) {
                if (w12.a().b(ControlZoomRatioRangeAssertionErrorQuirk.class) != null) {
                    if (o32.P(3, "CXCP")) {
                        String str = Build.MANUFACTURER;
                        String str2 = Build.MODEL;
                        int i = Build.VERSION.SDK_INT;
                        StringBuilder sbO = um2.o("Device is known to throw an exception while retrieving the value for CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE. CONTROL_ZOOM_RATIO_RANGE is not supported. [Manufacturer: ", str, ", Model: ", str2, ", API Level: ");
                        sbO.append(i);
                        sbO.append("].");
                        Log.d("CXCP", sbO.toString());
                    }
                } else if (o32.P(6, "CXCP")) {
                    String str3 = Build.MANUFACTURER;
                    String str4 = Build.MODEL;
                    int i2 = Build.VERSION.SDK_INT;
                    StringBuilder sbO2 = um2.o("Exception thrown while retrieving the value for CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE on devices not known to throw exceptions during this operation. Please file an issue at https://issuetracker.google.com/issues/new?component=618491&template=1257717 with this error message [Manufacturer: ", str3, ", Model: ", str4, ", API Level: ");
                    sbO2.append(i2);
                    sbO2.append("]. CONTROL_ZOOM_RATIO_RANGE is not available.");
                    Log.e("CXCP", sbO2.toString(), e);
                }
                if (o32.P(5, "CXCP")) {
                    Log.w("CXCP", "AssertionError: failed to get CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE", e);
                }
                range = null;
            }
            if (range != null) {
                return new yq3(sp0Var, range, b);
            }
        }
        return new yq3(sp0Var);
    }
}
