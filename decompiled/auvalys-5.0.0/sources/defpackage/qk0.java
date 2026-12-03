package defpackage;

import android.os.Build;
import android.os.Trace;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qk0 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ rk0 Y;

    public /* synthetic */ qk0(rk0 rk0Var, byte b) {
        this.X = b;
        this.Y = rk0Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        Set keys;
        Set setX1;
        Set setX12;
        byte b = this.X;
        boolean z = false;
        le2 le2Var = le2.X;
        rk0 rk0Var = this.Y;
        switch (b) {
            case 0:
                String strConcat = vo0.b(rk0Var.X).concat("#extensionKeys");
                try {
                    try {
                        Trace.beginSection(strConcat);
                        if (Build.VERSION.SDK_INT >= 35) {
                            keys = rk0Var.Z.getKeys(rk0Var.Y);
                            keys.getClass();
                        } else {
                            keys = le2Var;
                        }
                        Trace.endSection();
                        return keys;
                    } catch (Throwable th) {
                        wl1.A("Failed to get ", strConcat, "! Caching {} and ignoring exception.", "CXCP", th);
                        return le2Var;
                    }
                } finally {
                }
            case 1:
                String strConcat2 = vo0.b(rk0Var.X).concat("#availableCaptureRequestKeys");
                try {
                    try {
                        Trace.beginSection(strConcat2);
                        if (Build.VERSION.SDK_INT >= 33) {
                            Set availableCaptureRequestKeys = rk0Var.Z.getAvailableCaptureRequestKeys(rk0Var.Y);
                            availableCaptureRequestKeys.getClass();
                            setX1 = i81.x1(availableCaptureRequestKeys);
                        } else {
                            setX1 = le2Var;
                        }
                        Trace.endSection();
                        return setX1;
                    } finally {
                    }
                } catch (Throwable th2) {
                    wl1.A("Failed to get ", strConcat2, "! Caching {} and ignoring exception.", "CXCP", th2);
                    return le2Var;
                }
            case 2:
                String strConcat3 = vo0.b(rk0Var.X).concat("#availableCaptureResultKeys");
                try {
                    try {
                        Trace.beginSection(strConcat3);
                        if (Build.VERSION.SDK_INT >= 33) {
                            Set availableCaptureResultKeys = rk0Var.Z.getAvailableCaptureResultKeys(rk0Var.Y);
                            availableCaptureResultKeys.getClass();
                            setX12 = i81.x1(availableCaptureResultKeys);
                        } else {
                            setX12 = le2Var;
                        }
                        Trace.endSection();
                        return setX12;
                    } catch (Throwable th3) {
                        wl1.A("Failed to get ", strConcat3, "! Caching {} and ignoring exception.", "CXCP", th3);
                        return le2Var;
                    }
                } finally {
                }
            case 3:
                String strConcat4 = vo0.b(rk0Var.X).concat("#isPostviewSupported");
                try {
                    try {
                        Trace.beginSection(strConcat4);
                        boolean zIsPostviewAvailable = Build.VERSION.SDK_INT >= 34 ? rk0Var.Z.isPostviewAvailable(rk0Var.Y) : false;
                        Trace.endSection();
                        z = zIsPostviewAvailable;
                    } finally {
                    }
                } catch (Throwable th4) {
                    wl1.A("Failed to get ", strConcat4, "! Caching false and ignoring exception.", "CXCP", th4);
                }
                return Boolean.valueOf(z);
            default:
                String strConcat5 = vo0.b(rk0Var.X).concat("#isCaptureProgressSupported");
                try {
                    try {
                        Trace.beginSection(strConcat5);
                        boolean zIsCaptureProcessProgressAvailable = Build.VERSION.SDK_INT >= 34 ? rk0Var.Z.isCaptureProcessProgressAvailable(rk0Var.Y) : false;
                        Trace.endSection();
                        z = zIsCaptureProcessProgressAvailable;
                    } finally {
                    }
                } catch (Throwable th5) {
                    wl1.A("Failed to get ", strConcat5, "! Caching false and ignoring exception.", "CXCP", th5);
                }
                return Boolean.valueOf(z);
        }
    }
}
