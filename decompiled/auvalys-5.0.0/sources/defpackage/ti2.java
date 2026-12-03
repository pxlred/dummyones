package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.util.Range;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ti2 implements ol9 {
    public final vi2 X;
    public wi2 Y;
    public ul9 Z;

    public ti2(vi2 vi2Var) {
        vi2Var.getClass();
        this.X = vi2Var;
        this.Y = new wi2(vi2Var.d, 0, vi2Var.c, vi2Var.e);
    }

    public final ed1 a(boolean z) {
        vi2 vi2Var = this.X;
        boolean z2 = vi2Var.d;
        Range range = vi2Var.c;
        if (!z2) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("ExposureCompensation is not supported");
            ed1 ed1Var = new ed1();
            ed1Var.q0(illegalArgumentException);
            return ed1Var;
        }
        if (!range.contains((Range) 0)) {
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("Requested ExposureCompensation 0 is not within valid range [" + range.getUpper() + " .. " + range.getLower() + "]");
            ed1 ed1Var2 = new ed1();
            ed1Var2.q0(illegalArgumentException2);
            return ed1Var2;
        }
        ul9 ul9Var = this.Z;
        if (ul9Var == null) {
            m00 m00Var = new m00("Camera is not active.");
            ed1 ed1Var3 = vi2Var.f;
            if (ed1Var3 != null) {
                ed1Var3.q0(m00Var);
            }
            ed1 ed1Var4 = new ed1();
            ed1Var4.q0(m00Var);
            return ed1Var4;
        }
        wi2 wi2Var = this.Y;
        this.Y = new wi2(wi2Var.a, 0, wi2Var.c, wi2Var.d);
        gb1 gb1Var = vi2Var.b;
        ed1 ed1Var5 = new ed1();
        ed1 ed1Var6 = vi2Var.f;
        if (ed1Var6 != null) {
            if (z) {
                wl1.u(ed1Var6, "Cancelled by another setExposureCompensationIndex()");
            } else {
                sg0.h0(ed1Var5, ed1Var6);
            }
        }
        vi2Var.f = ed1Var5;
        ui2 ui2Var = vi2Var.g;
        if (ui2Var != null) {
            gb1Var.b(ui2Var);
            vi2Var.g = null;
        }
        Map mapSingletonMap = Collections.singletonMap(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, 0);
        mapSingletonMap.getClass();
        ul9Var.h(mapSingletonMap, sl9.b);
        ui2 ui2Var2 = new ui2(ed1Var5);
        gb1Var.a(ui2Var2, vi2Var.a.d);
        ed1Var5.n0(new p70(vi2Var, ui2Var2, (byte) 28));
        vi2Var.g = ui2Var2;
        return ed1Var5;
    }

    @Override // defpackage.ol9
    public final void b(ul9 ul9Var) {
        this.Z = ul9Var;
        a(false);
    }

    @Override // defpackage.ol9
    public final void reset() {
        wi2 wi2Var = this.Y;
        this.Y = new wi2(wi2Var.a, 0, wi2Var.c, wi2Var.d);
        a(true);
    }
}
