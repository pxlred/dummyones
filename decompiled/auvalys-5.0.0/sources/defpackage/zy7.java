package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zy7 {
    public static final String b;
    public static final String c;
    public final yy7 a;

    static {
        gc5.a("media3.session");
        String str = ao9.a;
        b = Integer.toString(0, 36);
        c = Integer.toString(1, 36);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zy7(Context context, ComponentName componentName) {
        int i;
        int i2;
        int i3;
        w02.F("context must not be null", context);
        PackageManager packageManager = context.getPackageManager();
        try {
            i = packageManager.getApplicationInfo(componentName.getPackageName(), 0).uid;
        } catch (PackageManager.NameNotFoundException unused) {
            i = -1;
        }
        int i4 = i;
        if (a(packageManager, "androidx.media3.session.MediaLibraryService", componentName)) {
            i3 = 2;
        } else {
            if (!a(packageManager, "androidx.media3.session.MediaSessionService", componentName)) {
                if (!a(packageManager, "android.media.browse.MediaBrowserService", componentName)) {
                    throw new IllegalArgumentException("Failed to resolve SessionToken for " + componentName + ". Manifest doesn't declare one of either MediaSessionService, MediaLibraryService, MediaBrowserService or MediaBrowserServiceCompat. Use service's full name.");
                }
                i2 = 101;
                if (i2 == 101) {
                    this.a = new az7(i4, i2, 1000000, 0, componentName.getPackageName(), componentName.getClassName(), componentName, null, Bundle.EMPTY, null);
                    return;
                } else {
                    this.a = new bz7(componentName, i4);
                    return;
                }
            }
            i3 = 1;
        }
        i2 = i3;
        if (i2 == 101) {
        }
    }

    public static boolean a(PackageManager packageManager, String str, ComponentName componentName) {
        ServiceInfo serviceInfo;
        Intent intent = new Intent(str);
        intent.setPackage(componentName.getPackageName());
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 128);
        if (listQueryIntentServices != null) {
            for (int i = 0; i < listQueryIntentServices.size(); i++) {
                ResolveInfo resolveInfo = listQueryIntentServices.get(i);
                if (resolveInfo != null && (serviceInfo = resolveInfo.serviceInfo) != null && TextUtils.equals(serviceInfo.name, componentName.getClassName())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        yy7 yy7Var = this.a;
        boolean z = yy7Var instanceof az7;
        String str = b;
        if (z) {
            bundle.putInt(str, 0);
        } else {
            bundle.putInt(str, 1);
        }
        bundle.putBundle(c, yy7Var.h());
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zy7) {
            return this.a.equals(((zy7) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }

    public zy7(int i, int i2, int i3, String str, ph3 ph3Var, Bundle bundle, MediaSession.Token token) {
        str.getClass();
        IBinder iBinderAsBinder = ph3Var.asBinder();
        bundle.getClass();
        this.a = new az7(i, 0, i2, i3, str, "", null, iBinderAsBinder, bundle, token);
    }
}
