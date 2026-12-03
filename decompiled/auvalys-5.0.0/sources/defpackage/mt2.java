package defpackage;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.compat.quirk.CaptureIntentPreviewQuirk;
import androidx.camera.camera2.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mt2 implements zz8 {
    public final boolean X;
    public final boolean Y;

    public mt2(h57 h57Var) {
        h57Var.getClass();
        ArrayList arrayListC = h57Var.c(CaptureIntentPreviewQuirk.class);
        int size = arrayListC.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            Object obj = arrayListC.get(i);
            i++;
            if (((CaptureIntentPreviewQuirk) obj).a()) {
                z = true;
                break;
            }
        }
        this.X = z;
        this.Y = h57Var.a(ImageCaptureFailedForVideoSnapshotQuirk.class);
    }

    @Override // defpackage.zz8
    public Map a(tf7 tf7Var) {
        if (tf7Var != null && tf7Var.a == 3 && this.X) {
            Map mapSingletonMap = Collections.singletonMap(CaptureRequest.CONTROL_CAPTURE_INTENT, 1);
            mapSingletonMap.getClass();
            return mapSingletonMap;
        }
        if (tf7Var == null || tf7Var.a != 4 || !this.Y) {
            return he2.X;
        }
        Map mapSingletonMap2 = Collections.singletonMap(CaptureRequest.CONTROL_CAPTURE_INTENT, 2);
        mapSingletonMap2.getClass();
        return mapSingletonMap2;
    }

    public mt2(boolean z, boolean z2) {
        this.X = z;
        this.Y = z2;
    }
}
