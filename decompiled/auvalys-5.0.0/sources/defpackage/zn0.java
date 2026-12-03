package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zn0 {
    public final pm0 a;

    public zn0(pm0 pm0Var) {
        pm0Var.getClass();
        this.a = pm0Var;
    }

    public final ArrayList a() {
        ArrayList arrayListE;
        kl0 kl0Var = d().b;
        synchronized (kl0Var.g) {
            arrayListE = kl0Var.h;
        }
        if (arrayListE == null) {
            arrayListE = kl0Var.e();
        }
        if (arrayListE == null) {
            Log.w("CXCP", "Failed to load cameraIds from ".concat(om0.a("CXCP-Camera2")));
        }
        return arrayListE;
    }

    public final lp0 b(String str) {
        str.getClass();
        return d().c.a(str);
    }

    public final Set c() {
        kl0 kl0Var = d().b;
        if (Build.VERSION.SDK_INT < 30) {
            kl0Var.getClass();
            return le2.X;
        }
        synchronized (kl0Var.g) {
        }
        CameraManager cameraManager = (CameraManager) kl0Var.a.get();
        try {
            cameraManager.getClass();
            Set concurrentCameraIds = cameraManager.getConcurrentCameraIds();
            concurrentCameraIds.getClass();
            Log.d("CXCP", "Loaded ConcurrentCameraIdsSet " + concurrentCameraIds);
            Set<Set> set = concurrentCameraIds;
            ArrayList arrayList = new ArrayList(j81.r0(set, 10));
            for (Set<String> set2 : set) {
                ArrayList arrayList2 = new ArrayList(j81.r0(set2, 10));
                for (String str : set2) {
                    vo0.a(str);
                    arrayList2.add(new vo0(str));
                }
                arrayList.add(i81.x1(arrayList2));
            }
            return i81.x1(arrayList);
        } catch (CameraAccessException e) {
            Log.w("CXCP", "Failed to query CameraManager#getConcurrentStreamingCameraIds", e);
            return null;
        }
    }

    public final bk0 d() {
        pm0 pm0Var = this.a;
        try {
            Trace.beginSection("getCameraBackend");
            pm0Var.d.getClass();
            bk0 bk0VarA = pm0Var.a("CXCP-Camera2");
            if (bk0VarA != null) {
                return bk0VarA;
            }
            throw new IllegalStateException("Failed to load CameraBackend ".concat(om0.a("CXCP-Camera2")).toString());
        } finally {
            Trace.endSection();
        }
    }
}
