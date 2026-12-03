package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.media.metrics.MediaItemInfo;
import android.util.Size;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class up {
    public static /* synthetic */ OutputConfiguration e(int i, Size size) {
        return new OutputConfiguration(i, size);
    }

    public static /* synthetic */ SessionConfiguration f(int i, List list) {
        return new SessionConfiguration(i, list);
    }

    public static /* synthetic */ MediaItemInfo.Builder j() {
        return new MediaItemInfo.Builder();
    }

    public static /* bridge */ /* synthetic */ MediaItemInfo k(Object obj) {
        return (MediaItemInfo) obj;
    }
}
