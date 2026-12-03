package defpackage;

import android.app.Activity;
import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.graphics.Insets;
import android.media.ImageReader;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.os.Trace;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import defpackage.zv6;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class fq {
    public static int a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        boolean z;
        int i3;
        List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
        if (supportedPerformancePoints != null && !supportedPerformancePoints.isEmpty()) {
            fv4.l();
            MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint = new MediaCodecInfo.VideoCapabilities.PerformancePoint(i, i2, (int) d);
            int i4 = 0;
            while (true) {
                z = true;
                if (i4 >= supportedPerformancePoints.size()) {
                    i3 = 1;
                    break;
                }
                if (fv4.h(supportedPerformancePoints.get(i4)).covers(performancePoint)) {
                    i3 = 2;
                    break;
                }
                i4++;
            }
            if (i3 == 1 && n62.b == null) {
                int i5 = Build.VERSION.SDK_INT;
                if (i5 < 37) {
                    int iB = b(true);
                    if (i5 < 35 ? !(b(false) != 2 || iB == 1) : iB != 1) {
                    }
                    n62.b = Boolean.valueOf(z);
                    if (!z) {
                    }
                }
                z = false;
                n62.b = Boolean.valueOf(z);
                if (!z) {
                }
            }
            return i3;
        }
        return 0;
    }

    public static int b(boolean z) {
        Iterable iterableE;
        List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints;
        try {
            ix2 ix2Var = new ix2();
            ix2Var.n = tj5.k("video/avc");
            jx2 jx2Var = new jx2(ix2Var);
            String str = jx2Var.o;
            if (str != null) {
                List listE = o95.e(str, z, false);
                String strC = o95.c(jx2Var);
                if (strC == null) {
                    xt2 xt2Var = fm3.Y;
                    iterableE = jd7.i0;
                } else {
                    iterableE = o95.e(strC, z, false);
                }
                cm3 cm3VarJ = fm3.j();
                cm3VarJ.d(listE);
                cm3VarJ.d(iterableE);
                jd7 jd7VarF = cm3VarJ.f();
                for (int i = 0; i < jd7VarF.h0; i++) {
                    MediaCodecInfo.VideoCapabilities videoCapabilities = ((f95) jd7VarF.get(i)).d.getVideoCapabilities();
                    if (videoCapabilities != null && (supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                        fv4.l();
                        MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint = new MediaCodecInfo.VideoCapabilities.PerformancePoint(1280, 720, 60);
                        for (int i2 = 0; i2 < supportedPerformancePoints.size(); i2++) {
                            if (fv4.h(supportedPerformancePoints.get(i2)).covers(performancePoint)) {
                                return 2;
                            }
                        }
                        return 1;
                    }
                }
            }
        } catch (m95 unused) {
        }
        return 0;
    }

    public static ContentCaptureSession c(View view) {
        return view.getContentCaptureSession();
    }

    public static String d(Context context) {
        return context.getOpPackageName();
    }

    public static boolean e() {
        return Trace.isEnabled();
    }

    public static AutofillId f(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j) {
        return contentCaptureSession.newAutofillId(autofillId, j);
    }

    public static ImageReader g(int i, int i2, int i3, int i4, long j) {
        return ImageReader.newInstance(i, i2, i3, i4, j);
    }

    public static ViewStructure h(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j) {
        return contentCaptureSession.newVirtualViewStructure(autofillId, j);
    }

    public static void i(ContentCaptureSession contentCaptureSession, ViewStructure viewStructure) {
        contentCaptureSession.notifyViewAppeared(viewStructure);
    }

    public static void j(ContentCaptureSession contentCaptureSession, AutofillId autofillId) {
        contentCaptureSession.notifyViewDisappeared(autofillId);
    }

    public static void k(ContentCaptureSession contentCaptureSession, AutofillId autofillId, String str) {
        contentCaptureSession.notifyViewTextChanged(autofillId, str);
    }

    public static void l(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long[] jArr) {
        contentCaptureSession.notifyViewsDisappeared(autofillId, jArr);
    }

    public static Insets m(int i, int i2, int i3, int i4) {
        return Insets.of(i, i2, i3, i4);
    }

    public static final void n(Activity activity, zv6.a aVar) {
        activity.registerActivityLifecycleCallbacks(aVar);
    }

    public static void o(Notification.Builder builder) {
        builder.setAllowSystemGeneratedContextualActions(true);
    }

    public static void p(Notification.Builder builder) {
        builder.setBubbleMetadata(null);
    }

    public static void q(Notification.Action.Builder builder) {
        builder.setContextual(false);
    }

    public static void r(int i, String str) {
        Trace.setCounter(str, i);
    }

    public static void s(Service service, int i, Notification notification, int i2) {
        if (i2 == 0 || i2 == -1) {
            service.startForeground(i, notification, i2);
        } else {
            service.startForeground(i, notification, i2 & 255);
        }
    }

    public static void t(Service service, int i, Notification notification, int i2) {
        if (i2 == 0 || i2 == -1) {
            service.startForeground(i, notification, i2);
        } else {
            service.startForeground(i, notification, i2 & 1073745919);
        }
    }
}
