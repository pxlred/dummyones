package defpackage;

import android.os.Build;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lo0 {
    public final boolean a;
    public final bz b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    /* JADX WARN: Removed duplicated region for block: B:32:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public lo0(boolean z, bz bzVar, int i, boolean z2, int i2) {
        boolean z3;
        z = (i2 & 2) != 0 ? Build.VERSION.SDK_INT >= 30 : z;
        bzVar = (i2 & 4) != 0 ? new bz(0, mo0.X) : bzVar;
        i = (i2 & 16) != 0 ? 0 : i;
        if ((i2 & 32) != 0) {
            Map map = jm0.c;
            int i3 = Build.VERSION.SDK_INT;
            if (i3 <= 27) {
                z3 = true;
            } else {
                String str = Build.HARDWARE;
                if (!tt3.o0(str, "samsungexynos7870") && (!zp8.G(str, "qcom") || i3 > 31)) {
                    Map map2 = jm0.d;
                    String str2 = Build.BRAND;
                    str2.getClass();
                    Locale locale = Locale.ROOT;
                    String lowerCase = str2.toLowerCase(locale);
                    lowerCase.getClass();
                    Set set = (Set) map2.get(lowerCase);
                    if (set != null) {
                        String str3 = Build.MODEL;
                        str3.getClass();
                        String lowerCase2 = str3.toLowerCase(locale);
                        lowerCase2.getClass();
                        if (set.contains(lowerCase2)) {
                        }
                    }
                    z3 = false;
                }
            }
        }
        z2 = (i2 & 64) != 0 ? false : z2;
        boolean z4 = (i2 & 128) == 0;
        this.a = z;
        this.b = bzVar;
        this.c = i;
        this.d = z3;
        this.e = z2;
        this.f = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof lo0) {
            lo0 lo0Var = (lo0) obj;
            if (this.a == lo0Var.a && this.b == lo0Var.b && this.c == lo0Var.c && this.d == lo0Var.d && this.e == lo0Var.e && this.f == lo0Var.f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + u06.d(u06.d(fo0.d(this.c, (this.b.hashCode() + u06.d(Boolean.hashCode(false) * 31, 31, this.a)) * 961, 31), 31, this.d), 31, this.e);
    }

    public final String toString() {
        return "Flags(configureBlankSessionOnStop=false, abortCapturesOnStop=" + this.a + ", awaitRepeatingRequestBeforeCapture=" + this.b + ", awaitRepeatingRequestOnDisconnect=null, finalizeSessionOnCloseBehavior=" + u06.l("FinalizeSessionOnCloseBehavior(value=", this.c, ")") + ", closeCaptureSessionOnDisconnect=" + this.d + ", closeCameraDeviceOnClose=" + this.e + ", enableRestartDelays=" + this.f + ")";
    }
}
