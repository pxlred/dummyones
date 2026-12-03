package defpackage;

import android.app.KeyguardManager;
import com.auvalys.music.feature.lockscreen.LockScreenActivity;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dx4 extends KeyguardManager.KeyguardDismissCallback {
    public final /* synthetic */ LockScreenActivity a;

    public dx4(LockScreenActivity lockScreenActivity) {
        this.a = lockScreenActivity;
    }

    @Override // android.app.KeyguardManager.KeyguardDismissCallback
    public final void onDismissSucceeded() {
        this.a.finish();
    }
}
