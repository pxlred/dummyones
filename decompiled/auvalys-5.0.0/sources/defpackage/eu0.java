package defpackage;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Log;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class eu0 implements en0, tj9 {
    public final km0 X;
    public final ki Y;

    public eu0(km0 km0Var, ki kiVar) {
        km0Var.getClass();
        this.X = km0Var;
        this.Y = kiVar;
    }

    @Override // defpackage.en0
    public final rx8 d() {
        ki5 ki5Var = vx8.a;
        rx8 rx8Var = rx8.b;
        rx8Var.getClass();
        return (rx8) this.X.d(ki5Var, rx8Var);
    }

    @Override // defpackage.tj9
    public final Object e(Class cls) {
        boolean zEquals = cls.equals(ki.class);
        ki kiVar = this.Y;
        return zEquals ? kiVar : kiVar.e(cls);
    }

    @Override // defpackage.en0
    public final int f() {
        li liVarD = this.Y.d();
        CaptureResult.Key key = CaptureResult.FLASH_STATE;
        key.getClass();
        liVarD.getClass();
        CaptureResult captureResult = liVarD.X;
        Integer num = (Integer) captureResult.get(key);
        int i = 2;
        if ((num == null || num.intValue() != 0) && (num == null || num.intValue() != 1)) {
            if (num != null && num.intValue() == 2) {
                return 3;
            }
            i = 4;
            if ((num == null || num.intValue() != 3) && (num == null || num.intValue() != 4)) {
                if (num != null && o32.P(3, "CXCP")) {
                    Log.d("CXCP", "Unknown flash state (" + num + ") for " + ny2.a(captureResult.getFrameNumber()) + "!");
                }
                return 1;
            }
        }
        return i;
    }

    @Override // defpackage.en0
    public final long g() {
        li liVarD = this.Y.d();
        CaptureResult.Key key = CaptureResult.SENSOR_TIMESTAMP;
        key.getClass();
        liVarD.getClass();
        Object obj = liVarD.X.get(key);
        return ((Number) (obj != null ? obj : -1L)).longValue();
    }

    @Override // defpackage.en0
    public final dn0 h() {
        li liVarD = this.Y.d();
        CaptureResult.Key key = CaptureResult.CONTROL_AWB_STATE;
        key.getClass();
        liVarD.getClass();
        CaptureResult captureResult = liVarD.X;
        Integer num = (Integer) captureResult.get(key);
        if (num != null && num.intValue() == 0) {
            return dn0.Y;
        }
        if (num != null && num.intValue() == 1) {
            return dn0.Z;
        }
        if (num != null && num.intValue() == 2) {
            return dn0.h0;
        }
        if (num != null && num.intValue() == 3) {
            return dn0.i0;
        }
        dn0 dn0Var = dn0.X;
        if (num != null && o32.P(3, "CXCP")) {
            Log.d("CXCP", "Unknown AWB state (" + num + ") for " + ny2.a(captureResult.getFrameNumber()) + "!");
        }
        return dn0Var;
    }

    @Override // defpackage.en0
    public final bn0 i() {
        li liVarD = this.Y.d();
        CaptureResult.Key key = CaptureResult.CONTROL_AE_STATE;
        key.getClass();
        liVarD.getClass();
        CaptureResult captureResult = liVarD.X;
        Integer num = (Integer) captureResult.get(key);
        if (num != null && num.intValue() == 0) {
            return bn0.Y;
        }
        if ((num != null && num.intValue() == 1) || (num != null && num.intValue() == 5)) {
            return bn0.Z;
        }
        if (num != null && num.intValue() == 4) {
            return bn0.h0;
        }
        if (num != null && num.intValue() == 2) {
            return bn0.i0;
        }
        if (num != null && num.intValue() == 3) {
            return bn0.j0;
        }
        bn0 bn0Var = bn0.X;
        if (num != null && o32.P(3, "CXCP")) {
            Log.d("CXCP", "Unknown AE state (" + num + ") for " + ny2.a(captureResult.getFrameNumber()) + "!");
        }
        return bn0Var;
    }

    @Override // defpackage.en0
    public final CaptureResult m() {
        Object objE = e(TotalCaptureResult.class);
        if (objE != null) {
            return (CaptureResult) objE;
        }
        k91.e("Failed to unwrap ", this, " as TotalCaptureResult");
        return null;
    }

    @Override // defpackage.en0
    public final cn0 n() {
        li liVarD = this.Y.d();
        CaptureResult.Key key = CaptureResult.CONTROL_AF_STATE;
        key.getClass();
        liVarD.getClass();
        CaptureResult captureResult = liVarD.X;
        Integer num = (Integer) captureResult.get(key);
        if (num != null && num.intValue() == 0) {
            return cn0.Y;
        }
        if ((num != null && num.intValue() == 3) || (num != null && num.intValue() == 1)) {
            return cn0.Z;
        }
        if (num != null && num.intValue() == 4) {
            return cn0.j0;
        }
        if (num != null && num.intValue() == 5) {
            return cn0.k0;
        }
        if (num != null && num.intValue() == 2) {
            return cn0.h0;
        }
        if (num != null && num.intValue() == 6) {
            return cn0.i0;
        }
        cn0 cn0Var = cn0.X;
        if (num != null && o32.P(3, "CXCP")) {
            Log.d("CXCP", "Unknown AF state (" + num + ") for " + ny2.a(captureResult.getFrameNumber()) + "!");
        }
        return cn0Var;
    }
}
