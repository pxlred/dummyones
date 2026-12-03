package com.auvalys.music.feature.update;

import ai.onnxruntime.R;
import android.app.Notification;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import defpackage.as0;
import defpackage.ek9;
import defpackage.jl8;
import defpackage.mk9;
import defpackage.sj8;
import defpackage.sw5;
import defpackage.tk9;
import defpackage.tt3;
import defpackage.uk9;
import defpackage.vl5;
import defpackage.xr3;
import defpackage.xw5;
import defpackage.yk9;
import defpackage.zk9;
import defpackage.zp8;
import java.io.File;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class UpdateInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        as0 as0Var;
        File[] fileArrListFiles;
        context.getClass();
        intent.getClass();
        if (tt3.o0(intent.getAction(), "com.auvalys.music.action.UPDATE_INSTALL_STATUS")) {
            ek9 ek9Var = ek9.a;
            Object uk9Var = tk9.a;
            Context applicationContext = context.getApplicationContext();
            int intExtra = intent.getIntExtra("android.content.pm.extra.STATUS", 1);
            if (intExtra == -1) {
                Intent intent2 = (Intent) (Build.VERSION.SDK_INT >= 33 ? intent.getParcelableExtra("android.intent.extra.INTENT", Intent.class) : intent.getParcelableExtra("android.intent.extra.INTENT"));
                if (intent2 == null) {
                    return;
                }
                intent2.addFlags(268435456);
                if (ek9.f > 0) {
                    new Handler(Looper.getMainLooper()).post(new vl5(applicationContext, intent2, (byte) 19));
                    return;
                }
                ek9.k = intent2;
                applicationContext.getClass();
                sw5 sw5VarC = jl8.c(applicationContext);
                sw5VarC.e = sw5.c(applicationContext.getString(R.string.update_ready));
                sw5VarC.f = sw5.c(applicationContext.getString(R.string.update_ready_text));
                sw5VarC.g = jl8.k(3, applicationContext);
                sw5VarC.d(16, true);
                Notification notificationB = sw5VarC.b();
                notificationB.getClass();
                jl8.n(applicationContext, 4212, notificationB);
                return;
            }
            if (intExtra == 0) {
                sj8 sj8Var = ek9.b;
                sj8Var.getClass();
                sj8Var.n(null, uk9Var);
                return;
            }
            switch (intExtra) {
                case -1:
                case 0:
                    as0Var = null;
                    break;
                case 1:
                default:
                    as0Var = new as0((Object) xr3.l0, false);
                    break;
                case 2:
                    as0Var = new as0((Object) xr3.Y, true);
                    break;
                case 3:
                    as0Var = new as0((Object) xr3.X, true);
                    break;
                case 4:
                    as0Var = new as0((Object) xr3.h0, false);
                    break;
                case 5:
                    as0Var = new as0((Object) xr3.i0, false);
                    break;
                case 6:
                    as0Var = new as0((Object) xr3.Z, true);
                    break;
                case 7:
                    as0Var = new as0((Object) xr3.j0, false);
                    break;
                case 8:
                    as0Var = new as0((Object) xr3.k0, true);
                    break;
            }
            if (as0Var == null) {
                return;
            }
            applicationContext.getClass();
            SharedPreferences sharedPreferences = applicationContext.getApplicationContext().getSharedPreferences("update_state", 0);
            sharedPreferences.getClass();
            sharedPreferences.edit().remove("pending_code").remove("session_id").commit();
            zk9 zk9Var = (zk9) ek9.b.getValue();
            if (!as0Var.X && (fileArrListFiles = ek9.h(applicationContext).listFiles()) != null) {
                for (File file : fileArrListFiles) {
                    String name = file.getName();
                    name.getClass();
                    if (zp8.N(name, "Auvalys-", false)) {
                        file.delete();
                    }
                }
            }
            ek9.j = -1;
            ek9.k = null;
            try {
                new xw5(applicationContext).b.cancel(null, 4212);
            } catch (Throwable unused) {
            }
            sj8 sj8Var2 = ek9.b;
            if (zk9Var instanceof yk9) {
                yk9 yk9Var = (yk9) zk9Var;
                mk9 mk9Var = yk9Var.a;
                uk9Var = new uk9(mk9Var, ek9.g(mk9Var, yk9Var.b, true), (xr3) as0Var.Y, as0Var.X);
            } else if (zk9Var instanceof uk9) {
                uk9 uk9Var2 = (uk9) zk9Var;
                mk9 mk9Var2 = uk9Var2.a;
                uk9Var = new uk9(mk9Var2, ek9.g(mk9Var2, uk9Var2.b, true), (xr3) as0Var.Y, as0Var.X);
            }
            sj8Var2.getClass();
            sj8Var2.n(null, uk9Var);
        }
    }
}
