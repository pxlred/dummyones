package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Trace;
import android.util.ArrayMap;
import android.util.Log;
import android.view.Surface;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zk0 extends CameraCaptureSession.CaptureCallback {
    public final String a;
    public final boolean b;
    public final ArrayList c;
    public final ArrayList d;
    public final ArrayList e;
    public final or1 f;
    public final ArrayMap g;
    public final ArrayMap h;
    public final sn8 i;
    public final hp8 j;
    public final long k;
    public final ed1 l;
    public volatile Integer m;

    public zk0(String str, boolean z, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, or1 or1Var, ArrayMap arrayMap, ArrayMap arrayMap2, sn8 sn8Var, hp8 hp8Var) {
        str.getClass();
        hp8Var.getClass();
        this.a = str;
        this.b = z;
        this.c = arrayList;
        this.d = arrayList2;
        this.e = arrayList3;
        this.f = or1Var;
        this.g = arrayMap;
        this.h = arrayMap2;
        this.i = sn8Var;
        this.j = hp8Var;
        oy oyVar = cl0.b;
        oyVar.getClass();
        this.k = oy.b.incrementAndGet(oyVar);
        this.l = new ed1();
        if (arrayList.size() == arrayList2.size()) {
            return;
        }
        qi0.p("CaptureRequestList and CaptureMetadataList must have a 1:1 mapping.");
        throw null;
    }

    public final int a() {
        int iIntValue;
        if (this.m != null) {
            Integer num = this.m;
            if (num != null) {
                return num.intValue();
            }
            k91.e("SequenceNumber has not been set for ", this, "!");
            return 0;
        }
        synchronized (this) {
            Integer num2 = this.m;
            if (num2 == null) {
                throw new IllegalStateException(("SequenceNumber has not been set for " + this + "!").toString());
            }
            iIntValue = num2.intValue();
        }
        return iIntValue;
    }

    public final void b(km0 km0Var, long j, nf7 nf7Var) {
        this.f.l(this);
        Trace.beginSection("InvokeInternalListeners");
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((cf7) arrayList.get(i)).p(km0Var, j, nf7Var);
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size2 = km0Var.g().d.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((cf7) km0Var.g().d.get(i2)).p(km0Var, j, nf7Var);
        }
        Trace.endSection();
    }

    public final void c(CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult, long j) {
        Trace.beginSection("onCaptureCompleted");
        Trace.beginSection("onCaptureSequenceComplete");
        this.f.l(this);
        Trace.endSection();
        km0 km0VarI = i(captureRequest);
        ki kiVar = new ki(totalCaptureResult, this.a, km0VarI);
        Trace.beginSection("onTotalCaptureResult");
        Trace.beginSection("InvokeInternalListeners");
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((cf7) arrayList.get(i)).E(km0VarI, j, kiVar);
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size2 = km0VarI.g().d.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((cf7) km0VarI.g().d.get(i2)).E(km0VarI, j, kiVar);
        }
        Trace.endSection();
        Trace.endSection();
        Trace.beginSection("onComplete");
        Trace.beginSection("InvokeInternalListeners");
        int size3 = arrayList.size();
        for (int i3 = 0; i3 < size3; i3++) {
            ((cf7) arrayList.get(i3)).l(km0VarI, j, kiVar);
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size4 = km0VarI.g().d.size();
        for (int i4 = 0; i4 < size4; i4++) {
            ((cf7) km0VarI.g().d.get(i4)).l(km0VarI, j, kiVar);
        }
        Trace.endSection();
        Trace.endSection();
        Trace.endSection();
    }

    public final void d(CaptureRequest captureRequest, long j) {
        Trace.beginSection("onCaptureFailed");
        this.l.X(dj9.a);
        km0 km0VarI = i(captureRequest);
        b(km0VarI, j, new rm2(km0VarI, j));
        Trace.endSection();
    }

    public final void e(CaptureRequest captureRequest, int i) {
        Trace.beginSection("onCaptureProcessProgressed");
        km0 km0VarI = i(captureRequest);
        Trace.beginSection("InvokeInternalListeners");
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((cf7) arrayList.get(i2)).H(km0VarI, i);
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size2 = km0VarI.g().d.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ((cf7) km0VarI.g().d.get(i3)).H(km0VarI, i);
        }
        Trace.endSection();
        Trace.endSection();
    }

    public final void f(int i) {
        Trace.beginSection("onCaptureSequenceAborted");
        this.l.X(dj9.a);
        this.f.l(this);
        if (a() != i) {
            String strL = wl1.l("onCaptureSequenceAborted was invoked on ", a(), ", but expected ", i, "!");
            this.j.getClass();
            Log.w("CXCP", strL);
        }
        Trace.beginSection("InvokeInternalListeners");
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            km0 km0Var = (km0) arrayList.get(i2);
            ArrayList arrayList2 = this.e;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ((cf7) arrayList2.get(i3)).d(km0Var);
            }
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size3 = arrayList.size();
        for (int i4 = 0; i4 < size3; i4++) {
            km0 km0Var2 = (km0) arrayList.get(i4);
            int size4 = km0Var2.g().d.size();
            for (int i5 = 0; i5 < size4; i5++) {
                ((cf7) km0Var2.g().d.get(i5)).d(km0Var2);
            }
        }
        Trace.endSection();
        Trace.endSection();
    }

    public final void g(int i, long j) {
        Trace.beginSection("onCaptureSequenceCompleted");
        this.l.X(dj9.a);
        this.f.l(this);
        if (a() != i) {
            String strL = wl1.l("onCaptureSequenceCompleted was invoked on ", a(), ", but expected ", i, "!");
            this.j.getClass();
            Log.w("CXCP", strL);
        }
        Trace.beginSection("InvokeInternalListeners");
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            km0 km0Var = (km0) arrayList.get(i2);
            ArrayList arrayList2 = this.e;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ((cf7) arrayList2.get(i3)).j(km0Var, j);
            }
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size3 = arrayList.size();
        for (int i4 = 0; i4 < size3; i4++) {
            km0 km0Var2 = (km0) arrayList.get(i4);
            int size4 = km0Var2.g().d.size();
            for (int i5 = 0; i5 < size4; i5++) {
                ((cf7) km0Var2.g().d.get(i5)).j(km0Var2, j);
            }
        }
        Trace.endSection();
        Trace.endSection();
    }

    public final void h(CaptureRequest captureRequest, long j, long j2) {
        Trace.beginSection("onCaptureStarted");
        this.l.X(dj9.a);
        km0 km0VarI = i(captureRequest);
        Trace.beginSection("InvokeInternalListeners");
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((cf7) arrayList.get(i)).y(km0VarI, j, j2);
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size2 = km0VarI.g().d.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((cf7) km0VarI.g().d.get(i2)).y(km0VarI, j, j2);
        }
        Trace.endSection();
        Trace.endSection();
    }

    public final km0 i(CaptureRequest captureRequest) {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (arrayList.get(i) == captureRequest) {
                return (km0) this.d.get(i);
            }
        }
        df5.s("Failed to find CaptureRequest ", captureRequest, " in ", arrayList);
        return null;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureBufferLost(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j) {
        rn8 rn8Var;
        Object obj;
        cameraCaptureSession.getClass();
        captureRequest.getClass();
        surface.getClass();
        Trace.beginSection("onCaptureBufferLost");
        tn8 tn8Var = (tn8) this.g.get(surface);
        ArrayMap arrayMap = this.h;
        if (tn8Var == null) {
            h36 h36Var = (h36) arrayMap.get(surface);
            tn8 tn8Var2 = null;
            if (h36Var != null) {
                int i = h36Var.a;
                ArrayList arrayList = this.i.m0;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        obj = null;
                        break;
                    }
                    obj = arrayList.get(i2);
                    i2++;
                    if (((rn8) obj).a == i) {
                        break;
                    }
                }
                rn8Var = (rn8) obj;
            } else {
                rn8Var = null;
            }
            if (rn8Var != null) {
                ir0 ir0Var = rn8Var.k;
                if (ir0Var == null) {
                    tt3.N0("stream");
                    throw null;
                }
                tn8Var2 = new tn8(ir0Var.a);
            }
            tn8Var = tn8Var2;
        }
        h36 h36Var2 = (h36) arrayMap.get(surface);
        if (tn8Var == null) {
            qi0.o("Unable to find the streamId for ", surface, " on ", ny2.a(j));
            return;
        }
        if (h36Var2 == null) {
            qi0.o("Unable to find the outputId for ", surface, " on ", ny2.a(j));
            return;
        }
        km0 km0VarI = i(captureRequest);
        Trace.beginSection("InvokeInternalListeners");
        ArrayList arrayList2 = this.e;
        int size2 = arrayList2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ((cf7) arrayList2.get(i3)).getClass();
            km0VarI.getClass();
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size3 = km0VarI.g().d.size();
        for (int i4 = 0; i4 < size3; i4++) {
            ((cf7) km0VarI.g().d.get(i4)).getClass();
        }
        Trace.endSection();
        Trace.beginSection("InvokeInternalListeners");
        int size4 = arrayList2.size();
        for (int i5 = 0; i5 < size4; i5++) {
            ((cf7) arrayList2.get(i5)).N(km0VarI, j, tn8Var.a, h36Var2.a);
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size5 = km0VarI.g().d.size();
        for (int i6 = 0; i6 < size5; i6++) {
            ((cf7) km0VarI.g().d.get(i6)).N(km0VarI, j, tn8Var.a, h36Var2.a);
        }
        Trace.endSection();
        Trace.endSection();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        cameraCaptureSession.getClass();
        captureRequest.getClass();
        totalCaptureResult.getClass();
        c(captureRequest, totalCaptureResult, totalCaptureResult.getFrameNumber());
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        cameraCaptureSession.getClass();
        captureRequest.getClass();
        captureFailure.getClass();
        Trace.beginSection("onCaptureFailed");
        this.l.X(dj9.a);
        km0 km0VarI = i(captureRequest);
        b(km0VarI, captureFailure.getFrameNumber(), new yf(km0VarI, captureFailure));
        Trace.endSection();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
        cameraCaptureSession.getClass();
        captureRequest.getClass();
        captureResult.getClass();
        Trace.beginSection("onCaptureProgressed");
        long frameNumber = captureResult.getFrameNumber();
        li liVar = new li(captureResult, this.a);
        km0 km0VarI = i(captureRequest);
        Trace.beginSection("InvokeInternalListeners");
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((cf7) arrayList.get(i)).B(km0VarI, frameNumber, liVar);
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size2 = km0VarI.g().d.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((cf7) km0VarI.g().d.get(i2)).B(km0VarI, frameNumber, liVar);
        }
        Trace.endSection();
        Trace.endSection();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i) {
        cameraCaptureSession.getClass();
        f(i);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i, long j) {
        cameraCaptureSession.getClass();
        g(i, j);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2) {
        cameraCaptureSession.getClass();
        captureRequest.getClass();
        h(captureRequest, j2, j);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onReadoutStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2) {
        cameraCaptureSession.getClass();
        captureRequest.getClass();
        Trace.beginSection("onReadoutStarted");
        km0 km0VarI = i(captureRequest);
        Trace.beginSection("InvokeInternalListeners");
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((cf7) arrayList.get(i)).w(km0VarI, j2, j);
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size2 = km0VarI.g().d.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((cf7) km0VarI.g().d.get(i2)).w(km0VarI, j2, j);
        }
        Trace.endSection();
        Trace.endSection();
    }

    public final String toString() {
        return um2.i("Camera2CaptureSequence-", this.k);
    }
}
