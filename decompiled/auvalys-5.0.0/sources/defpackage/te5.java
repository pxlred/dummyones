package defpackage;

import android.media.session.MediaSessionManager;
import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class te5 {
    public final ve5 a;

    public te5(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
        String packageName = remoteUserInfo.getPackageName();
        if (packageName == null) {
            w57.e("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(packageName)) {
            qi0.n("packageName should be nonempty");
            throw null;
        }
        this.a = new ue5(remoteUserInfo.getPackageName(), remoteUserInfo.getPid(), remoteUserInfo.getUid());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof te5)) {
            return false;
        }
        return this.a.equals(((te5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public te5(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    this.a = new ue5(str, i, i2);
                    return;
                } else {
                    this.a = new ve5(str, i, i2);
                    return;
                }
            }
            qi0.n("packageName should be nonempty");
            throw null;
        }
        w57.e("package shouldn't be null");
        throw null;
    }
}
