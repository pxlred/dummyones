package defpackage;

import ai.onnxruntime.R;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.auvalys.music.feature.lockscreen.LockScreenActivity;
import java.io.File;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jw3 implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ byte a;

    public /* synthetic */ jw3(byte b) {
        this.a = b;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        byte b = this.a;
        activity.getClass();
        switch (b) {
            case 1:
                if (activity.getClass().getName().equals("com.auvalys.music.MainActivity")) {
                    if (bundle == null) {
                        b76.f(activity, activity.getIntent());
                    }
                    td1 td1Var = activity instanceof td1 ? (td1) activity : null;
                    if (td1Var != null) {
                        td1Var.p0.add(new eb7(activity, (byte) 0));
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        byte b = this.a;
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        byte b = this.a;
        activity.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0106  */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onActivityResumed(Activity activity) {
        Window window;
        View decorView;
        Object tg7Var;
        Object tg7Var2;
        Object uk9Var;
        View decorView2;
        Object tg7Var3;
        byte b = this.a;
        activity.getClass();
        switch (b) {
            case 0:
            case 1:
                break;
            case 2:
                if (activity.getClass().getName().equals("com.auvalys.music.MainActivity") && (window = activity.getWindow()) != null && (decorView = window.getDecorView()) != null && decorView.findViewWithTag("auvalys-seal-host") == null) {
                    try {
                        gf1 gf1Var = new gf1(activity);
                        gf1Var.setTag("auvalys-seal-host");
                        bi4 bi4Var = activity instanceof bi4 ? (bi4) activity : null;
                        if (bi4Var != null) {
                            gf1Var.setTag(R.id.view_tree_lifecycle_owner, bi4Var);
                        }
                        qo7 qo7Var = activity instanceof qo7 ? (qo7) activity : null;
                        if (qo7Var != null) {
                            gf1Var.setTag(R.id.view_tree_saved_state_registry_owner, qo7Var);
                        }
                        gf1Var.setContent(mj7.f);
                        activity.addContentView(gf1Var, new ViewGroup.LayoutParams(0, 0));
                        tg7Var = dj9.a;
                    } catch (Throwable th) {
                        tg7Var = new tg7(th);
                    }
                    Throwable thA = ug7.a(tg7Var);
                    if (thA != null) {
                        Log.w("AuvalysSeal", "the notice could not be added", thA);
                        break;
                    }
                }
                break;
            default:
                if (activity.getClass().getName().equals("com.auvalys.music.MainActivity")) {
                    Window window2 = activity.getWindow();
                    byte b2 = 1;
                    if (window2 != null && (decorView2 = window2.getDecorView()) != null && decorView2.findViewWithTag("auvalys-update-host") == null) {
                        try {
                            gf1 gf1Var2 = new gf1(activity);
                            gf1Var2.setTag("auvalys-update-host");
                            bi4 bi4Var2 = activity instanceof bi4 ? (bi4) activity : null;
                            if (bi4Var2 != null) {
                                gf1Var2.setTag(R.id.view_tree_lifecycle_owner, bi4Var2);
                            }
                            qo7 qo7Var2 = activity instanceof qo7 ? (qo7) activity : null;
                            if (qo7Var2 != null) {
                                gf1Var2.setTag(R.id.view_tree_saved_state_registry_owner, qo7Var2);
                            }
                            gf1Var2.setContent(eh9.m);
                            activity.addContentView(gf1Var2, new ViewGroup.LayoutParams(0, 0));
                            td1 td1Var = activity instanceof td1 ? (td1) activity : null;
                            if (td1Var != null) {
                                td1Var.p0.add(new eb7(activity, b2));
                                tg7Var3 = dj9.a;
                            } else {
                                tg7Var3 = null;
                            }
                        } catch (Throwable th2) {
                            tg7Var3 = new tg7(th2);
                        }
                        Throwable thA2 = ug7.a(tg7Var3);
                        if (thA2 != null) {
                            Log.w("AuvalysUpdate", "update alerts could not be added", thA2);
                        }
                    }
                    ek9 ek9Var = ek9.a;
                    zk9 zk9Var = (zk9) ek9.b.getValue();
                    if ((zk9Var instanceof wk9) && ek9.b(activity)) {
                        ek9.a(activity);
                    } else if (zk9Var instanceof yk9) {
                        yk9 yk9Var = (yk9) zk9Var;
                        if (yk9Var.c) {
                            Intent intent = ek9.k;
                            if (intent != null) {
                                ek9.k = null;
                                try {
                                    new xw5(activity).b.cancel(null, 4212);
                                } catch (Throwable unused) {
                                }
                                try {
                                    activity.startActivity(intent);
                                } catch (Throwable unused2) {
                                }
                            } else {
                                int i = ek9.j;
                                if (i >= 0) {
                                    try {
                                        tg7Var2 = Boolean.valueOf(activity.getPackageManager().getPackageInstaller().getSessionInfo(i) != null);
                                    } catch (Throwable th3) {
                                        tg7Var2 = new tg7(th3);
                                    }
                                    Object obj = Boolean.FALSE;
                                    if (tg7Var2 instanceof tg7) {
                                        tg7Var2 = obj;
                                    }
                                    if (!((Boolean) tg7Var2).booleanValue()) {
                                        File fileH = ek9.h(activity);
                                        gd7 gd7Var = qk9.a;
                                        File file = new File(fileH, fo0.p(yk9Var.a.a, "Auvalys-", ".apk"));
                                        sj8 sj8Var = ek9.b;
                                        if (file.isFile()) {
                                            mk9 mk9Var = yk9Var.a;
                                            uk9Var = new uk9(mk9Var, ek9.g(mk9Var, yk9Var.b, true), xr3.X, true);
                                        } else {
                                            uk9Var = tk9.a;
                                        }
                                        sj8Var.getClass();
                                        sj8Var.n(null, uk9Var);
                                    }
                                }
                            }
                        }
                    }
                    wz0.g(activity, activity.getIntent());
                    ek9 ek9Var2 = ek9.a;
                    boolean z = ek9.i;
                    ek9.i = false;
                    if (z) {
                        long j = wz0.g ? 4000L : 1500L;
                        wz0.g = false;
                        new Handler(Looper.getMainLooper()).postDelayed(new xx8((Object) activity, (byte) 5), j);
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        byte b = this.a;
        activity.getClass();
        bundle.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        byte b = this.a;
        activity.getClass();
        switch (b) {
            case 0:
                if (!(activity instanceof LockScreenActivity)) {
                    sw3.z++;
                    try {
                        sw3.u();
                        break;
                    } catch (RuntimeException e) {
                        Log.w("AuvalysIsland", "island failed", e);
                        return;
                    }
                }
                break;
            case 1:
            case 2:
                break;
            default:
                ek9 ek9Var = ek9.a;
                if (ek9.f == 0) {
                    ek9.i = true;
                }
                ek9.f++;
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        byte b = this.a;
        activity.getClass();
        switch (b) {
            case 0:
                if (!(activity instanceof LockScreenActivity)) {
                    int i = sw3.z - 1;
                    int i2 = i >= 0 ? i : 0;
                    sw3.z = i2;
                    if (i2 == 0) {
                        sw3.c.postDelayed(new kg((byte) 10), 300L);
                        break;
                    }
                }
                break;
            case 1:
            case 2:
                break;
            default:
                ek9 ek9Var = ek9.a;
                int i3 = ek9.f - 1;
                ek9.f = i3 >= 0 ? i3 : 0;
                break;
        }
    }
}
