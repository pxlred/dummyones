package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class tr0 {
    public static final tr0 a = new tr0();

    public void a(uj3 uj3Var, cd9 cd9Var) {
        int i;
        Object objD;
        ut0 ut0Var = (ut0) uj3Var.a(im9.O, null);
        k26 k26Var = k26.Z;
        k26Var.getClass();
        i30 i30Var = ut0.f;
        HashSet hashSet = new HashSet();
        mq5 mq5VarV = mq5.v();
        ArrayList arrayList = new ArrayList();
        br5 br5VarA = br5.a();
        ArrayList arrayList2 = new ArrayList(hashSet);
        k26 k26VarM = k26.m(mq5VarV);
        ArrayList arrayList3 = new ArrayList(arrayList);
        rx8 rx8Var = rx8.b;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = br5VarA.a;
        for (String str : arrayMap2.keySet()) {
            arrayMap.put(str, arrayMap2.get(str));
        }
        new ut0(arrayList2, k26VarM, -1, arrayList3, new rx8(arrayMap));
        if (ut0Var != null) {
            int i2 = ut0Var.c;
            cd9Var.d(ut0Var.d);
            k26 k26Var2 = ut0Var.b;
            ((br5) cd9Var.j0).a.putAll((Map) ut0Var.e.a);
            List listUnmodifiableList = Collections.unmodifiableList(ut0Var.a);
            listUnmodifiableList.getClass();
            Iterator it = listUnmodifiableList.iterator();
            while (it.hasNext()) {
                ((HashSet) cd9Var.Z).add((oz1) it.next());
            }
            i = i2;
            k26Var = k26Var2;
        } else {
            i = -1;
        }
        cd9Var.h0 = mq5.w(k26Var);
        byte b = 22;
        hm0 hm0Var = new hm0(uj3Var, b);
        cd9Var.Y = hm0Var.L(i);
        gm0 gm0Var = new gm0((byte) 2);
        uj3Var.h(new tc((Object) gm0Var, (Object) uj3Var, (byte) 2));
        cd9Var.f(new n85(k26.m(gm0Var.Y), b));
        CameraCaptureSession.CaptureCallback captureCallbackM = hm0.M(hm0Var);
        if (captureCallbackM != null) {
            cd9Var.e(new rr0(captureCallbackM));
        }
        CameraCaptureSession.CaptureCallback captureCallbackN = hm0.N(hm0Var);
        if (captureCallbackN != null) {
            cd9Var.e(new rr0(captureCallbackN));
        }
        for (i30 i30Var2 : uj3Var.c()) {
            if (zp8.N(i30Var2.a, "camera2.stillCapture.option.", false) && (objD = uj3Var.d(i30Var2)) != null) {
                ((mq5) cd9Var.h0).y(i30Var2, objD);
            }
        }
        i30 i30Var3 = hm0.w0;
        if (uj3Var.g(i30Var3)) {
            Object objD2 = uj3Var.d(i30Var3);
            objD2.getClass();
            ((mq5) cd9Var.h0).y(i30Var3, objD2);
        }
    }
}
