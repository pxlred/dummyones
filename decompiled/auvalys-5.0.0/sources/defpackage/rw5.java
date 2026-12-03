package defpackage;

import android.app.PendingIntent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rw5 {
    public final Bundle a;
    public IconCompat b;
    public final boolean c;
    public final boolean d;
    public final int e;
    public final CharSequence f;
    public final PendingIntent g;

    /* JADX WARN: Removed duplicated region for block: B:23:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public rw5(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
        Bundle bundle = new Bundle();
        this.d = true;
        this.b = iconCompat;
        if (iconCompat != null) {
            int iIntValue = iconCompat.a;
            if (iIntValue == -1) {
                Object obj = iconCompat.b;
                if (Build.VERSION.SDK_INT >= 28) {
                    iIntValue = tj1.l(obj);
                } else {
                    try {
                        iIntValue = ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
                    } catch (IllegalAccessException e) {
                        Log.e("IconCompat", "Unable to get icon type " + obj, e);
                        iIntValue = -1;
                        if (iIntValue == 2) {
                        }
                        this.f = sw5.c(charSequence);
                        this.g = pendingIntent;
                        this.a = bundle;
                        this.c = true;
                        this.d = true;
                    } catch (NoSuchMethodException e2) {
                        Log.e("IconCompat", "Unable to get icon type " + obj, e2);
                        iIntValue = -1;
                        if (iIntValue == 2) {
                        }
                        this.f = sw5.c(charSequence);
                        this.g = pendingIntent;
                        this.a = bundle;
                        this.c = true;
                        this.d = true;
                    } catch (InvocationTargetException e3) {
                        Log.e("IconCompat", "Unable to get icon type " + obj, e3);
                        iIntValue = -1;
                        if (iIntValue == 2) {
                        }
                        this.f = sw5.c(charSequence);
                        this.g = pendingIntent;
                        this.a = bundle;
                        this.c = true;
                        this.d = true;
                    }
                }
            }
            if (iIntValue == 2) {
                this.e = iconCompat.c();
            }
        }
        this.f = sw5.c(charSequence);
        this.g = pendingIntent;
        this.a = bundle;
        this.c = true;
        this.d = true;
    }
}
