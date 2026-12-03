package defpackage;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.util.Log;
import com.auvalys.music.feature.lockscreen.LockScreenActivity;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nx4 extends BroadcastReceiver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ nx4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        KeyguardManager keyguardManager;
        LockScreenActivity lockScreenActivity;
        LockScreenActivity lockScreenActivity2;
        byte b = this.a;
        Context context2 = this.b;
        context.getClass();
        intent.getClass();
        switch (b) {
            case 0:
                try {
                    String action = intent.getAction();
                    if (action != null) {
                        int iHashCode = action.hashCode();
                        if (iHashCode == -2128145023) {
                            if (!action.equals("android.intent.action.SCREEN_OFF")) {
                                break;
                            } else {
                                e32.F(context2);
                                break;
                            }
                        } else if (iHashCode == -1454123155) {
                            if (action.equals("android.intent.action.SCREEN_ON") && (keyguardManager = (KeyguardManager) context2.getSystemService(KeyguardManager.class)) != null && !keyguardManager.isKeyguardLocked()) {
                                WeakReference weakReference = e32.e;
                                if (weakReference != null && (lockScreenActivity = (LockScreenActivity) weakReference.get()) != null && !lockScreenActivity.isFinishing()) {
                                    lockScreenActivity.finish();
                                }
                                e32.e = null;
                                break;
                            }
                        } else if (iHashCode == 823795052 && action.equals("android.intent.action.USER_PRESENT")) {
                            WeakReference weakReference2 = e32.e;
                            if (weakReference2 != null && (lockScreenActivity2 = (LockScreenActivity) weakReference2.get()) != null && !lockScreenActivity2.isFinishing()) {
                                lockScreenActivity2.finish();
                            }
                            e32.e = null;
                            break;
                        }
                    }
                } catch (RuntimeException e) {
                    Log.w("AuvalysLock", "lock screen event failed", e);
                    return;
                }
                break;
            default:
                Handler handler = fy9.a;
                boolean zO0 = tt3.o0(intent.getAction(), "android.intent.action.SCREEN_ON");
                fy9.g = zO0;
                if (zO0) {
                    fy9.e();
                    Handler handler2 = vy9.a;
                    context2.getClass();
                    vy9.c(context2);
                }
                fy9.f();
                break;
        }
    }
}
