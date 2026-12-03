package defpackage;

import android.hardware.camera2.CameraExtensionSession;
import android.hardware.camera2.CameraExtensionSession$ExtensionCaptureCallback;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Log;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rf extends CameraExtensionSession$ExtensionCaptureCallback {
    public final /* synthetic */ byte a;
    public final zk0 b;
    public final /* synthetic */ sf c;
    public final Serializable d;

    public rf(sf sfVar, zk0 zk0Var) {
        this.a = (byte) 0;
        this.c = sfVar;
        this.b = zk0Var;
        this.d = new ConcurrentLinkedQueue();
    }

    public final void onCaptureFailed(CameraExtensionSession cameraExtensionSession, CaptureRequest captureRequest) {
        byte b = this.a;
        zk0 zk0Var = this.b;
        Serializable serializable = this.d;
        cameraExtensionSession.getClass();
        captureRequest.getClass();
        switch (b) {
            case 0:
                if (((ConcurrentLinkedQueue) serializable).isEmpty()) {
                    sf sfVar = this.c;
                    long jIncrementAndGet = oy.b.incrementAndGet(sfVar.i0);
                    sfVar.j0.put(cameraExtensionSession, Long.valueOf(jIncrementAndGet));
                    ((ConcurrentLinkedQueue) serializable).add(Long.valueOf(jIncrementAndGet));
                }
                Object objRemove = ((ConcurrentLinkedQueue) serializable).remove();
                objRemove.getClass();
                zk0Var.d(captureRequest, ((Number) objRemove).longValue());
                break;
            default:
                Object obj = ((LinkedHashMap) serializable).get(captureRequest);
                obj.getClass();
                LinkedHashMap linkedHashMap = (LinkedHashMap) serializable;
                if (((List) obj).size() != 1) {
                    Object obj2 = linkedHashMap.get(captureRequest);
                    obj2.getClass();
                    Log.i("CXCP", "onCaptureFailed is not triggered for repeating requests. Request frame numbers: " + ((List) obj2).stream());
                    break;
                } else {
                    Object obj3 = linkedHashMap.get(captureRequest);
                    obj3.getClass();
                    zk0Var.d(captureRequest, ((Number) ((List) obj3).get(0)).longValue());
                    break;
                }
        }
    }

    public final void onCaptureProcessProgressed(CameraExtensionSession cameraExtensionSession, CaptureRequest captureRequest, int i) {
        byte b = this.a;
        zk0 zk0Var = this.b;
        cameraExtensionSession.getClass();
        captureRequest.getClass();
        switch (b) {
            case 0:
                zk0Var.e(captureRequest, i);
                break;
            default:
                zk0Var.e(captureRequest, i);
                break;
        }
    }

    public final void onCaptureProcessStarted(CameraExtensionSession cameraExtensionSession, CaptureRequest captureRequest) {
        byte b = this.a;
        cameraExtensionSession.getClass();
        captureRequest.getClass();
    }

    public void onCaptureResultAvailable(CameraExtensionSession cameraExtensionSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        switch (this.a) {
            case 0:
                cameraExtensionSession.getClass();
                captureRequest.getClass();
                totalCaptureResult.getClass();
                Serializable serializable = this.d;
                if (((ConcurrentLinkedQueue) serializable).isEmpty()) {
                    sf sfVar = this.c;
                    long jIncrementAndGet = oy.b.incrementAndGet(sfVar.i0);
                    sfVar.j0.put(cameraExtensionSession, Long.valueOf(jIncrementAndGet));
                    ((ConcurrentLinkedQueue) serializable).add(Long.valueOf(jIncrementAndGet));
                }
                Object objRemove = ((ConcurrentLinkedQueue) serializable).remove();
                objRemove.getClass();
                this.b.c(captureRequest, totalCaptureResult, ((Number) objRemove).longValue());
                break;
            default:
                super.onCaptureResultAvailable(cameraExtensionSession, captureRequest, totalCaptureResult);
                break;
        }
    }

    public final void onCaptureSequenceAborted(CameraExtensionSession cameraExtensionSession, int i) {
        byte b = this.a;
        zk0 zk0Var = this.b;
        cameraExtensionSession.getClass();
        switch (b) {
            case 0:
                zk0Var.f(i);
                break;
            default:
                zk0Var.f(i);
                break;
        }
    }

    public final void onCaptureSequenceCompleted(CameraExtensionSession cameraExtensionSession, int i) {
        byte b = this.a;
        zk0 zk0Var = this.b;
        sf sfVar = this.c;
        cameraExtensionSession.getClass();
        switch (b) {
            case 0:
                Long l = (Long) sfVar.j0.get(cameraExtensionSession);
                l.getClass();
                zk0Var.g(i, l.longValue());
                break;
            default:
                Long l2 = (Long) sfVar.j0.get(cameraExtensionSession);
                l2.getClass();
                zk0Var.g(i, l2.longValue());
                break;
        }
    }

    public final void onCaptureStarted(CameraExtensionSession cameraExtensionSession, CaptureRequest captureRequest, long j) {
        byte b = this.a;
        Serializable serializable = this.d;
        sf sfVar = this.c;
        cameraExtensionSession.getClass();
        captureRequest.getClass();
        switch (b) {
            case 0:
                long jIncrementAndGet = oy.b.incrementAndGet(sfVar.i0);
                sfVar.j0.put(cameraExtensionSession, Long.valueOf(jIncrementAndGet));
                ((ConcurrentLinkedQueue) serializable).add(Long.valueOf(jIncrementAndGet));
                this.b.h(captureRequest, jIncrementAndGet, j);
                break;
            default:
                long jIncrementAndGet2 = oy.b.incrementAndGet(sfVar.i0);
                sfVar.j0.put(cameraExtensionSession, Long.valueOf(jIncrementAndGet2));
                LinkedHashMap linkedHashMap = (LinkedHashMap) serializable;
                Object arrayList = linkedHashMap.get(captureRequest);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(captureRequest, arrayList);
                }
                ((List) arrayList).add(Long.valueOf(jIncrementAndGet2));
                this.b.h(captureRequest, jIncrementAndGet2, j);
                break;
        }
    }

    public rf(sf sfVar, zk0 zk0Var, LinkedHashMap linkedHashMap) {
        this.a = (byte) 1;
        this.c = sfVar;
        this.b = zk0Var;
        this.d = linkedHashMap;
    }
}
