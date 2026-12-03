package androidx.camera.camera2.compat.quirk;

import defpackage.d57;
import defpackage.fo0;
import defpackage.mr2;
import defpackage.rt;
import java.util.Locale;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class FlashAvailabilityBufferUnderflowQuirk implements d57 {
    public static final Set a;

    static {
        Locale locale = Locale.US;
        String strR = fo0.r(locale, "sprd", locale);
        String lowerCase = "lemp".toLowerCase(locale);
        lowerCase.getClass();
        mr2 mr2Var = new mr2(strR, lowerCase);
        locale.getClass();
        String lowerCase2 = "sprd".toLowerCase(locale);
        lowerCase2.getClass();
        String lowerCase3 = "DM20C".toLowerCase(locale);
        lowerCase3.getClass();
        a = rt.i1(new mr2[]{mr2Var, new mr2(lowerCase2, lowerCase3)});
    }
}
