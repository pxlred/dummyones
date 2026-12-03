package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.util.Log;
import com.auvalys.music.feature.lockscreen.LockScreenActivity;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class mx4 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ mx4(yq3 yq3Var, boolean z) {
        this.X = (byte) 2;
        this.Z = yq3Var;
        this.Y = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LockScreenActivity lockScreenActivity;
        LockScreenActivity lockScreenActivity2;
        byte b = this.X;
        byte b2 = 0;
        boolean z = this.Y;
        Object obj = this.Z;
        switch (b) {
            case 0:
                Context context = (Context) obj;
                if (!z) {
                    nx4 nx4Var = e32.d;
                    if (nx4Var != null) {
                        e32.d = null;
                        try {
                            context.unregisterReceiver(nx4Var);
                        } catch (Throwable unused) {
                        }
                        WeakReference weakReference = e32.e;
                        if (weakReference != null && (lockScreenActivity = (LockScreenActivity) weakReference.get()) != null && !lockScreenActivity.isFinishing()) {
                            lockScreenActivity.finish();
                        }
                        e32.e = null;
                        break;
                    }
                } else if (e32.d == null) {
                    nx4 nx4Var2 = new nx4(context, b2);
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.SCREEN_OFF");
                    intentFilter.addAction("android.intent.action.SCREEN_ON");
                    intentFilter.addAction("android.intent.action.USER_PRESENT");
                    try {
                        st3.D(context, nx4Var2, intentFilter);
                        e32.d = nx4Var2;
                        break;
                    } catch (RuntimeException e) {
                        Log.w("AuvalysLock", "receiver failed", e);
                        return;
                    }
                }
                break;
            case 1:
                Context context2 = (Context) obj;
                if (!z) {
                    nx4 nx4Var3 = e32.d;
                    if (nx4Var3 != null) {
                        e32.d = null;
                        try {
                            context2.unregisterReceiver(nx4Var3);
                        } catch (Throwable unused2) {
                        }
                        WeakReference weakReference2 = e32.e;
                        if (weakReference2 != null && (lockScreenActivity2 = (LockScreenActivity) weakReference2.get()) != null && !lockScreenActivity2.isFinishing()) {
                            lockScreenActivity2.finish();
                        }
                        e32.e = null;
                        break;
                    }
                } else if (e32.d == null) {
                    nx4 nx4Var4 = new nx4(context2, b2);
                    IntentFilter intentFilter2 = new IntentFilter();
                    intentFilter2.addAction("android.intent.action.SCREEN_OFF");
                    intentFilter2.addAction("android.intent.action.SCREEN_ON");
                    intentFilter2.addAction("android.intent.action.USER_PRESENT");
                    try {
                        st3.D(context2, nx4Var4, intentFilter2);
                        e32.d = nx4Var4;
                        break;
                    } catch (RuntimeException e2) {
                        Log.w("AuvalysLock", "receiver failed", e2);
                        return;
                    }
                }
                break;
            default:
                yk2 yk2Var = (yk2) ((yq3) obj).Z;
                String str = ao9.a;
                el2 el2Var = yk2Var.a;
                if (el2Var.c0 != z) {
                    el2Var.c0 = z;
                    el2Var.m.g(23, new pk2((byte) 2, z));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ mx4(boolean z, Context context, byte b) {
        this.X = b;
        this.Y = z;
        this.Z = context;
    }
}
