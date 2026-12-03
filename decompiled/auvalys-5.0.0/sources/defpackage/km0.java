package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import android.util.ArrayMap;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class km0 implements mi5, tj9 {
    public final hn0 X;
    public final CaptureRequest Y;
    public final Map Z;
    public final Map h0;
    public final Map i0;
    public final ArrayMap j0;
    public final boolean k0;
    public final ef7 l0;
    public final long m0;

    public km0(hn0 hn0Var, CaptureRequest captureRequest, Map map, Map map2, Map map3, ArrayMap arrayMap, boolean z, ef7 ef7Var, long j) {
        hn0Var.getClass();
        captureRequest.getClass();
        map2.getClass();
        map3.getClass();
        this.X = hn0Var;
        this.Y = captureRequest;
        this.Z = map;
        this.h0 = map2;
        this.i0 = map3;
        this.j0 = arrayMap;
        this.k0 = z;
        this.l0 = ef7Var;
        this.m0 = j;
    }

    @Override // defpackage.mi5
    public final Object d(ki5 ki5Var, rx8 rx8Var) {
        ki5Var.getClass();
        Object objF = f(ki5Var);
        return objF == null ? rx8Var : objF;
    }

    @Override // defpackage.tj9
    public final Object e(Class cls) {
        if (cls.equals(CaptureRequest.class)) {
            CaptureRequest captureRequest = this.Y;
            captureRequest.getClass();
            return captureRequest;
        }
        boolean zEquals = cls.equals(CameraCaptureSession.class);
        hn0 hn0Var = this.X;
        if (zEquals) {
            Object objE = hn0Var.e(CameraCaptureSession.class);
            if (objE != null) {
                return objE;
            }
        } else if (cls.equals(pk0.B())) {
            if (Build.VERSION.SDK_INT >= 31) {
                Object objE2 = hn0Var.e(pk0.B());
                if (objE2 != null) {
                    return objE2;
                }
            } else {
                qi0.p("Check failed.");
            }
        }
        return null;
    }

    @Override // defpackage.mi5
    public final Object f(ki5 ki5Var) {
        Map map = this.l0.c;
        ki5Var.getClass();
        Map map2 = this.i0;
        if (map2.containsKey(ki5Var)) {
            return map2.get(ki5Var);
        }
        if (map.containsKey(ki5Var)) {
            return map.get(ki5Var);
        }
        Map map3 = this.h0;
        return map3.containsKey(ki5Var) ? map3.get(ki5Var) : this.Z.get(ki5Var);
    }

    public final ef7 g() {
        return this.l0;
    }

    public final long h() {
        return this.m0;
    }

    public final Map i() {
        return this.j0;
    }
}
