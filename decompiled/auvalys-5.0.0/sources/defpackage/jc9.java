package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import android.util.Log;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jc9 implements ol9 {
    public final oj8 X;
    public ul9 Y;
    public final boolean Z;
    public ic9 h0;
    public final bq5 i0;
    public final boolean j0;
    public final int k0;
    public final bq5 l0;
    public ed1 m0;
    public ed1 n0;

    public jc9(sp0 sp0Var, oj8 oj8Var, rm9 rm9Var) {
        sp0Var.getClass();
        oj8Var.getClass();
        rm9Var.getClass();
        this.X = oj8Var;
        this.Z = f72.K(sp0Var);
        boolean z = false;
        this.i0 = new bq5(0);
        kp0 kp0Var = lp0.i;
        lp0 lp0Var = sp0Var.b;
        kp0Var.getClass();
        lp0Var.getClass();
        int i = Build.VERSION.SDK_INT;
        int iIntValue = 1;
        if (i >= 35) {
            CameraCharacteristics.Key key = CameraCharacteristics.FLASH_TORCH_STRENGTH_MAX_LEVEL;
            key.getClass();
            Integer num = (Integer) ((uk0) lp0Var).h(key);
            if (num != null && num.intValue() > 1) {
                z = true;
            }
        }
        this.j0 = z;
        if (i >= 35) {
            CameraCharacteristics.Key key2 = CameraCharacteristics.FLASH_TORCH_STRENGTH_DEFAULT_LEVEL;
            key2.getClass();
            Integer num2 = (Integer) ((uk0) lp0Var).h(key2);
            if (num2 != null) {
                iIntValue = num2.intValue();
            }
        }
        this.k0 = iIntValue;
        if (i >= 35) {
            CameraCharacteristics.Key key3 = CameraCharacteristics.FLASH_TORCH_STRENGTH_MAX_LEVEL;
            key3.getClass();
        }
        this.l0 = new bq5(Integer.valueOf(iIntValue));
    }

    public final ed1 a(int i, boolean z, boolean z2) {
        int i2;
        t14 t14VarD;
        byte b = 3;
        if (o32.P(3, "CXCP")) {
            Log.d("CXCP", "TorchControl#setTorchAsync: torch mode = ".concat("TorchMode(value=" + i + ")"));
        }
        ed1 ed1Var = new ed1();
        if (!z2 && !this.Z) {
            ed1Var.q0(new IllegalStateException("No flash unit"));
            return ed1Var;
        }
        ul9 ul9Var = this.Y;
        if (ul9Var == null) {
            wl1.u(ed1Var, "Camera is not active.");
            return ed1Var;
        }
        c(i);
        ed1 ed1Var2 = this.m0;
        if (z) {
            if (ed1Var2 != null) {
                wl1.u(ed1Var2, "There is a new enableTorch being set");
            }
            this.m0 = null;
        } else if (ed1Var2 != null) {
            sg0.h0(ed1Var, ed1Var2);
        }
        this.m0 = ed1Var;
        oj8 oj8Var = this.X;
        Integer num = i == 0 ? null : 1;
        synchronized (oj8Var.h0) {
            oj8Var.o0 = num;
        }
        oj8Var.f();
        List list = wa.b;
        wa waVarJ = rr5.J(this.X.e());
        if (waVarJ != null) {
            i2 = waVarJ.a;
        } else {
            if (o32.P(5, "CXCP")) {
                Log.w("CXCP", "TorchControl#setTorchAsync: Failed to convert ae mode of value " + this.X.e() + " with AeMode.fromIntOrNull, fallback to AeMode.ON");
            }
            i2 = 1;
        }
        if (i == 0) {
            t14VarD = ul9Var.d(i2);
        } else {
            if (i == 1) {
                Integer num2 = (Integer) this.l0.c();
                if (num2 != null) {
                    d(num2.intValue());
                }
            } else {
                d(this.k0);
            }
            t14VarD = ul9Var.a();
        }
        ((g24) t14VarD).n0(new nl0(ed1Var, b));
        return ed1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    @Override // defpackage.ol9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ul9 ul9Var) {
        int i;
        this.Y = ul9Var;
        if (this.h0 != null) {
            Integer num = (Integer) this.i0.c();
            if (num == null) {
                i = 0;
            } else {
                i = 1;
                if (num.intValue() != 1) {
                }
            }
            a(i, false, false);
        }
    }

    public final void c(int i) {
        this.h0 = new ic9(i);
        int i2 = i != 1 ? 0 : 1;
        boolean zP = kl8.p();
        bq5 bq5Var = this.i0;
        if (zP) {
            bq5Var.i(Integer.valueOf(i2));
        } else {
            bq5Var.g(Integer.valueOf(i2));
        }
    }

    public final void d(int i) {
        t14 t14VarH;
        ed1 ed1Var = new ed1();
        if (Build.VERSION.SDK_INT < 35 || !this.j0) {
            ed1Var.q0(new UnsupportedOperationException("Configuring torch strength is not supported on the device."));
            return;
        }
        ed1 ed1Var2 = this.n0;
        if (ed1Var2 != null) {
            if (ed1Var2 != null) {
                wl1.u(ed1Var2, "There is a new torch strength being set");
            }
            this.n0 = null;
        }
        this.n0 = ed1Var;
        ed1Var.n0(new gs7((Object) this, (byte) 23));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(CaptureRequest.FLASH_STRENGTH_LEVEL, Integer.valueOf(i));
        ul9 ul9Var = this.Y;
        if (ul9Var == null || (t14VarH = ul9Var.h(linkedHashMap, sl9.b)) == null) {
            wl1.u(ed1Var, "Camera is not active.");
        } else {
            ((g24) t14VarH).n0(new nl0(ed1Var, (byte) 4));
        }
    }

    @Override // defpackage.ol9
    public final void reset() {
        ed1 ed1Var = this.m0;
        if (ed1Var != null) {
            wl1.u(ed1Var, "There is a new enableTorch being set");
        }
        this.m0 = null;
        ed1 ed1Var2 = this.n0;
        if (ed1Var2 != null) {
            wl1.u(ed1Var2, "There is a new torch strength being set");
        }
        this.n0 = null;
        if (this.h0 != null) {
            c(0);
            a(0, true, false);
            this.h0 = null;
        }
    }
}
