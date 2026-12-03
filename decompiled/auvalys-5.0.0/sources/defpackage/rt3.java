package defpackage;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.util.Log;
import android.util.Size;
import android.util.SizeF;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rt3 {
    public final zn0 a;

    public rt3(zn0 zn0Var) {
        zn0Var.getClass();
        this.a = zn0Var;
    }

    public static int b(float f, float f2) {
        d6.q("Focal length should be positive.", f > 0.0f);
        d6.q("Sensor length should be positive.", f2 > 0.0f);
        int degrees = (int) Math.toDegrees(Math.atan(f2 / (2.0f * f)) * 2.0d);
        d6.s(degrees, 0, 360, "The provided focal length and sensor length result in an invalid view angle degrees.");
        return degrees;
    }

    public static float d(lp0 lp0Var) {
        CameraCharacteristics.Key key = CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS;
        key.getClass();
        Object objH = ((uk0) lp0Var).h(key);
        d6.v("The focal lengths can not be empty.", objH);
        float[] fArr = (float[]) objH;
        d6.w("The focal lengths can not be empty.", !(fArr.length == 0));
        return fArr[0];
    }

    public static float e(lp0 lp0Var) {
        CameraCharacteristics.Key key = CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE;
        key.getClass();
        uk0 uk0Var = (uk0) lp0Var;
        Object objH = uk0Var.h(key);
        d6.v("The sensor size can't be null.", objH);
        SizeF sizeF = (SizeF) objH;
        CameraCharacteristics.Key key2 = CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE;
        key2.getClass();
        Object objH2 = uk0Var.h(key2);
        d6.v("The sensor orientation can't be null.", objH2);
        CameraCharacteristics.Key key3 = CameraCharacteristics.SENSOR_INFO_PIXEL_ARRAY_SIZE;
        key3.getClass();
        Object objH3 = uk0Var.h(key3);
        d6.v("The active array size can't be null.", objH3);
        Size size = (Size) objH3;
        CameraCharacteristics.Key key4 = CameraCharacteristics.SENSOR_ORIENTATION;
        key4.getClass();
        Object objH4 = uk0Var.h(key4);
        d6.v("The pixel array size can't be null.", objH4);
        int iIntValue = ((Number) objH4).intValue();
        Size sizeF2 = rd9.f((Rect) objH2);
        if (rd9.c(iIntValue)) {
            SizeF sizeF3 = new SizeF(sizeF.getHeight(), sizeF.getWidth());
            Size size2 = new Size(sizeF2.getHeight(), sizeF2.getWidth());
            size = new Size(size.getHeight(), size.getWidth());
            sizeF2 = size2;
            sizeF = sizeF3;
        }
        return (sizeF.getWidth() * sizeF2.getWidth()) / size.getWidth();
    }

    public final Float a(lp0 lp0Var) {
        lp0Var.getClass();
        try {
            try {
                return Float.valueOf(k75.m0((c(lp0Var) / b(d(lp0Var), e(lp0Var))) * 100.0f) / 100.0f);
            } catch (Exception e) {
                throw new IllegalStateException("Failed to get a valid view angle", e);
            }
        } catch (Exception e2) {
            Log.e("CXCP", "Failed to get the intrinsic zoom ratio", e2);
            return null;
        }
    }

    public final int c(lp0 lp0Var) {
        zn0 zn0Var = this.a;
        try {
            ArrayList arrayListA = zn0Var.a();
            d6.v("Failed to get available camera IDs", arrayListA);
            int size = arrayListA.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListA.get(i);
                i++;
                String str = ((vo0) obj).a;
                lp0 lp0VarB = zn0Var.b(str);
                vo0.b(str);
                CameraCharacteristics.Key key = CameraCharacteristics.LENS_FACING;
                key.getClass();
                Object objH = ((uk0) lp0VarB).h(key);
                d6.v("Failed to get CameraCharacteristics.LENS_FACING for " + vo0.b(str), objH);
                int iIntValue = ((Number) objH).intValue();
                uk0 uk0Var = (uk0) lp0Var;
                Object objH2 = uk0Var.h(key);
                d6.v("Failed to get the required LENS_FACING for " + vo0.b(uk0Var.X), objH2);
                if (iIntValue == ((Number) objH2).intValue()) {
                    return b(d(lp0VarB), e(lp0VarB));
                }
            }
            throw new IllegalStateException("Could not find the default camera for " + vo0.b(((uk0) lp0Var).X));
        } catch (Exception e) {
            throw new IllegalStateException("Failed to get a valid view angle", e);
        }
    }
}
