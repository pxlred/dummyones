package defpackage;

import android.hardware.camera2.CaptureResult;
import android.os.Build;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lv5 implements cf7, ol9 {
    public ul9 X;
    public final boolean Y;
    public final AtomicInteger Z;
    public final kv5 h0;

    public lv5(lp0 lp0Var, gb1 gb1Var) {
        gb1Var.getClass();
        this.Y = lp0Var != null && Build.VERSION.SDK_INT >= 36 && ((Set) ((uk0) lp0Var).l0.getValue()).contains(CaptureResult.EXTENSION_NIGHT_MODE_INDICATOR);
        this.Z = new AtomicInteger(0);
        this.h0 = new kv5(this, gb1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e A[PHI: r3
      0x002e: PHI (r3v1 int) = (r3v0 int), (r3v2 int) binds: [B:11:0x0028, B:13:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.cf7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(km0 km0Var, long j, ki kiVar) {
        if (Build.VERSION.SDK_INT < 36 || this.X == null) {
            return;
        }
        li liVar = kiVar.Y;
        CaptureResult.Key key = CaptureResult.EXTENSION_NIGHT_MODE_INDICATOR;
        key.getClass();
        liVar.getClass();
        Integer num = (Integer) liVar.X.get(key);
        if (num != null) {
            int iIntValue = num.intValue();
            int i = 0;
            if (iIntValue != 0) {
                int i2 = 1;
                if (iIntValue != 1) {
                    i2 = 2;
                    if (iIntValue == 2) {
                        i = i2;
                    }
                }
            }
            a(i);
        }
    }

    public final void a(int i) {
        if (this.Z.getAndSet(i) != i) {
            boolean zP = kl8.p();
            kv5 kv5Var = this.h0;
            if (zP) {
                kv5Var.i(Integer.valueOf(i));
            } else {
                kv5Var.g(Integer.valueOf(i));
            }
        }
    }

    @Override // defpackage.ol9
    public final void b(ul9 ul9Var) {
        this.X = ul9Var;
        if (ul9Var == null) {
            a(0);
        }
    }

    @Override // defpackage.ol9
    public final void reset() {
        a(0);
    }
}
