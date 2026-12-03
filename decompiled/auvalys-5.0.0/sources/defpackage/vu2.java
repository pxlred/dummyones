package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vu2 implements ol9, mm9 {
    public final sp0 X;
    public final oj8 Y;
    public ul9 Z;
    public ed1 h0;
    public pz1 i0;

    public vu2(sp0 sp0Var, ui5 ui5Var, oj8 oj8Var, rm9 rm9Var, c6a c6aVar) {
        Object next;
        sp0Var.getClass();
        oj8Var.getClass();
        rm9Var.getClass();
        this.X = sp0Var;
        this.Y = oj8Var;
        lp0 lp0Var = sp0Var.b;
        CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_MAX_REGIONS_AF;
        key.getClass();
        uk0 uk0Var = (uk0) lp0Var;
        uk0Var.getClass();
        Object objH = uk0Var.h(key);
        CameraCharacteristics.Key key2 = CameraCharacteristics.CONTROL_MAX_REGIONS_AE;
        key2.getClass();
        Object objH2 = uk0Var.h(key2);
        CameraCharacteristics.Key key3 = CameraCharacteristics.CONTROL_MAX_REGIONS_AWB;
        key3.getClass();
        Object objH3 = uk0Var.h(key3);
        CameraCharacteristics.Key key4 = CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES;
        key4.getClass();
        int[] iArr = (int[]) uk0Var.h(key4);
        if (iArr != null) {
            ArrayList arrayList = new ArrayList(iArr.length);
            for (int i : iArr) {
                List list = wa.b;
                arrayList.add(rr5.J(i));
            }
        }
        lp0 lp0Var2 = this.X.b;
        CameraCharacteristics.Key key5 = CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES;
        key5.getClass();
        int[] iArr2 = (int[]) ((uk0) lp0Var2).h(key5);
        if (iArr2 != null) {
            ArrayList arrayList2 = new ArrayList(iArr2.length);
            for (int i2 : iArr2) {
                Iterator it = xa.b.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((xa) next).a == i2) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                arrayList2.add((xa) next);
            }
        }
    }

    @Override // defpackage.mm9
    public final void a(LinkedHashSet linkedHashSet) {
        Size sizeC;
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            jl9 jl9Var = (jl9) it.next();
            if ((jl9Var instanceof lv6) && (sizeC = ((lv6) jl9Var).c()) != null) {
                new Rational(sizeC.getWidth(), sizeC.getHeight());
            }
        }
    }

    @Override // defpackage.ol9
    public final void b(ul9 ul9Var) {
        this.Z = ul9Var;
    }

    @Override // defpackage.ol9
    public final void reset() {
        ed1 ed1Var = new ed1();
        ul9 ul9Var = this.Z;
        if (ul9Var == null) {
            wl1.u(ed1Var, "Camera is not active.");
            return;
        }
        t14 t14Var = this.i0;
        if (t14Var != null) {
            ((g24) t14Var).j(null);
        }
        this.i0 = null;
        ed1 ed1Var2 = this.h0;
        if (ed1Var2 != null) {
            wl1.u(ed1Var2, "Cancelled by another cancelFocusAndMetering()");
        }
        this.h0 = ed1Var;
        oj8 oj8Var = this.Y;
        synchronized (oj8Var.h0) {
            oj8Var.q0 = null;
        }
        oj8Var.f();
        ((g24) ul9Var.i()).n0(new nl0(ed1Var, (byte) 2));
    }
}
