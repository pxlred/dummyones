package defpackage;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.os.Trace;
import android.util.ArrayMap;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ki implements tj9 {
    public final TotalCaptureResult X;
    public final li Y;

    public ki(TotalCaptureResult totalCaptureResult, String str, km0 km0Var) {
        Map physicalCameraResults;
        str.getClass();
        km0Var.getClass();
        this.X = totalCaptureResult;
        this.Y = new li(totalCaptureResult, str);
        try {
            Trace.beginSection("physicalCaptureResults");
            int i = Build.VERSION.SDK_INT;
            if (i >= 31) {
                physicalCameraResults = totalCaptureResult.getPhysicalCameraTotalResults();
                physicalCameraResults.getClass();
            } else {
                physicalCameraResults = i >= 28 ? totalCaptureResult.getPhysicalCameraResults() : he2.X;
            }
            if (physicalCameraResults != null && !physicalCameraResults.isEmpty()) {
                ArrayMap arrayMap = new ArrayMap(physicalCameraResults.size());
                for (Map.Entry entry : physicalCameraResults.entrySet()) {
                    String str2 = (String) entry.getKey();
                    vo0.a(str2);
                    arrayMap.put(new vo0(str2), new li((CaptureResult) entry.getValue(), str2));
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    public final li d() {
        return this.Y;
    }

    @Override // defpackage.tj9
    public final Object e(Class cls) {
        if (cls.equals(CaptureResult.class) || cls.equals(TotalCaptureResult.class)) {
            return this.X;
        }
        return null;
    }

    public final String toString() {
        li liVar = this.Y;
        StringBuilder sbQ = wl1.q("FrameInfo(camera: ", vo0.b(liVar.Y), ", frameNumber: ", liVar.X.getFrameNumber());
        sbQ.append(")");
        return sbQ.toString();
    }
}
