package defpackage;

import android.content.Context;
import android.graphics.RenderNode;
import android.media.MediaCodecInfo;
import android.media.session.MediaSession;
import android.os.Bundle;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class fv4 {
    public static /* synthetic */ RenderNode g() {
        return new RenderNode("AndroidEdgeEffectOverscrollEffect");
    }

    public static /* bridge */ /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint h(Object obj) {
        return (MediaCodecInfo.VideoCapabilities.PerformancePoint) obj;
    }

    public static /* synthetic */ MediaSession i(Context context, Bundle bundle, String str) {
        return new MediaSession(context, str, bundle);
    }

    public static /* synthetic */ void l() {
    }
}
