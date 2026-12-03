package defpackage;

import android.os.Build;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class zy2 implements tr5 {
    public static final String X;

    static {
        StringBuilder sb = new StringBuilder("android.media:");
        int i = Build.VERSION.SDK_INT;
        sb.append(i);
        X = sb.toString();
        cm3 cm3Var = new cm3(4);
        String[] strArr = {"video/avc", "video/3gpp", "video/mp4v-es"};
        m52.l(3, strArr);
        cm3Var.e(3);
        System.arraycopy(strArr, 0, cm3Var.a, cm3Var.b, 3);
        cm3Var.b += 3;
        cm3Var.c("video/hevc");
        if (i >= 33) {
            cm3Var.c("video/dolby-vision");
        }
        if (i >= 34) {
            cm3Var.c("video/av01");
        }
        if (i >= 36) {
            cm3Var.c("video/apv");
        }
        cm3Var.f();
        Object[] objArr = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb"};
        m52.l(3, objArr);
        fm3.i(3, objArr);
    }
}
