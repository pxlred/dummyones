package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.compat.quirk.PreviewPixelHDRnetQuirk;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hy7 extends gy7 {
    public static hy7 d(im9 im9Var, Size size) {
        if (((ur0) im9Var.a(im9.P, null)) == null) {
            df5.r("Implementation is missing option unpacker for ", (String) im9Var.a(ty8.K, im9Var.toString()));
            return null;
        }
        hy7 hy7Var = new hy7();
        size.getClass();
        ly7 ly7Var = (ly7) im9Var.a(im9.N, null);
        k26 k26Var = k26.Z;
        k26Var.getClass();
        int i = ly7.a().g.c;
        ArrayList arrayList = hy7Var.d;
        ArrayList arrayList2 = hy7Var.c;
        cd9 cd9Var = hy7Var.b;
        if (ly7Var != null) {
            ut0 ut0Var = ly7Var.g;
            i = ut0Var.c;
            for (CameraDevice.StateCallback stateCallback : ly7Var.c) {
                if (!arrayList2.contains(stateCallback)) {
                    arrayList2.add(stateCallback);
                }
            }
            for (CameraCaptureSession.StateCallback stateCallback2 : ly7Var.d) {
                if (!arrayList.contains(stateCallback2)) {
                    arrayList.add(stateCallback2);
                }
            }
            cd9Var.d(ut0Var.d);
            k26Var = ut0Var.b;
        }
        cd9Var.h0 = mq5.w(k26Var);
        byte b = 22;
        byte b2 = 2;
        if (im9Var instanceof mv6) {
            Rational rational = nv6.a;
            if (((PreviewPixelHDRnetQuirk) w12.a().b(PreviewPixelHDRnetQuirk.class)) != null && !tt3.o0(nv6.a, new Rational(size.getWidth(), size.getHeight()))) {
                mq5 mq5VarV = mq5.v();
                CaptureRequest.Key key = CaptureRequest.TONEMAP_MODE;
                key.getClass();
                mq5VarV.y(st3.o(key), 2);
                cd9Var.f(new hm0(k26.m(mq5VarV), b));
            }
        }
        hm0 hm0Var = new hm0(im9Var, b);
        cd9Var.Y = hm0Var.L(i);
        CameraDevice.StateCallback stateCallback3 = (CameraDevice.StateCallback) im9Var.a(hm0.m0, null);
        if (stateCallback3 != null && !arrayList2.contains(stateCallback3)) {
            arrayList2.add(stateCallback3);
        }
        CameraCaptureSession.StateCallback stateCallback4 = (CameraCaptureSession.StateCallback) im9Var.a(hm0.n0, null);
        if (stateCallback4 != null && !arrayList.contains(stateCallback4)) {
            arrayList.add(stateCallback4);
        }
        CameraCaptureSession.CaptureCallback captureCallbackM = hm0.M(hm0Var);
        if (captureCallbackM != null) {
            rr0 rr0Var = new rr0(captureCallbackM);
            cd9Var.e(rr0Var);
            ArrayList arrayList3 = hy7Var.e;
            if (!arrayList3.contains(rr0Var)) {
                arrayList3.add(rr0Var);
            }
        }
        CameraCaptureSession.CaptureCallback captureCallbackN = hm0.N(hm0Var);
        if (captureCallbackN != null) {
            cd9Var.e(new rr0(captureCallbackN));
        }
        int iS = im9Var.s();
        if (iS != 0 && iS != 0) {
            ((mq5) cd9Var.h0).y(im9.c0, Integer.valueOf(iS));
        }
        int iP = im9Var.p();
        if (iP != 0 && iP != 0) {
            ((mq5) cd9Var.h0).y(im9.d0, Integer.valueOf(iP));
        }
        mq5 mq5VarV2 = mq5.v();
        i30 i30Var = hm0.s0;
        String str = (String) im9Var.a(i30Var, null);
        if (str != null) {
            mq5VarV2.y(i30Var, str);
        }
        i30 i30Var2 = hm0.q0;
        Long l = (Long) im9Var.a(i30Var2, null);
        if (l != null) {
            mq5VarV2.y(i30Var2, Long.valueOf(l.longValue()));
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            i30 i30Var3 = hm0.A0;
            Set set = (Set) im9Var.a(i30Var3, null);
            if (set != null) {
                mq5VarV2.y(i30Var3, set);
            }
        }
        if (i2 >= 34) {
            i30 i30Var4 = hm0.x0;
            Integer num = (Integer) im9Var.a(i30Var4, null);
            if (num != null) {
                mq5VarV2.y(i30Var4, Integer.valueOf(num.intValue()));
            }
        }
        cd9Var.f(mq5VarV2);
        gm0 gm0Var = new gm0((byte) 2);
        im9Var.h(new tc(gm0Var, im9Var, b2));
        cd9Var.f(new n85(k26.m(gm0Var.Y), b));
        return hy7Var;
    }

    public final void a(wg1 wg1Var) {
        this.b.f(wg1Var);
    }

    public final void b(oz1 oz1Var, sb2 sb2Var, String str, int i) {
        w30 w30VarA = x30.a(oz1Var);
        w30VarA.c = str;
        if (sb2Var == null) {
            w57.e("Null dynamicRange");
            return;
        }
        w30VarA.f = sb2Var;
        w30VarA.d = Integer.valueOf(i);
        this.a.add(w30VarA.b());
        ((HashSet) this.b.Z).add(oz1Var);
    }

    public final ly7 c() {
        return new ly7(new ArrayList(this.a), new ArrayList(this.c), new ArrayList(this.d), new ArrayList(this.e), this.b.g(), this.f, this.g, this.h, this.i);
    }
}
