package androidx.camera.camera2.compat.quirk;

import android.util.Range;
import android.util.Size;
import defpackage.d57;
import defpackage.g76;
import defpackage.q65;
import defpackage.qs8;
import defpackage.r65;
import defpackage.w02;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ExtraCroppingQuirk implements d57 {
    public static final LinkedHashMap a;

    static {
        g76[] g76VarArr = {new g76("SM-T580", null), new g76("SM-J710MN", new Range(21, 26)), new g76("SM-A320FL", null), new g76("SM-G570M", null), new g76("SM-G610F", null), new g76("SM-G610M", new Range(21, 26))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(r65.g0(6));
        q65.k0(linkedHashMap, g76VarArr);
        a = linkedHashMap;
    }

    public static Size b(qs8 qs8Var) {
        if (!w02.n0()) {
            return null;
        }
        int iOrdinal = qs8Var.ordinal();
        if (iOrdinal == 0) {
            return new Size(1920, 1080);
        }
        if (iOrdinal == 1) {
            return new Size(1280, 720);
        }
        if (iOrdinal != 2) {
            return null;
        }
        return new Size(3264, 1836);
    }
}
