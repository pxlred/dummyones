package defpackage;

import ai.onnxruntime.R;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.PowerManager;
import android.text.TextUtils;
import android.view.WindowManager;
import androidx.core.graphics.drawable.IconCompat;
import com.auvalys.music.AuvalysApp;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tr implements qn2 {
    public static final tr b = new tr(0);
    public static final tr c = new tr(1);
    public static final tr d = new tr(2);
    public static final tr e = new tr(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ tr(byte b2) {
        this.a = b2;
    }

    public static final q38 f(AuvalysApp auvalysApp, String str, int i, int i2, String str2) {
        q38 q38Var = new q38();
        q38Var.a = auvalysApp;
        q38Var.b = str;
        q38Var.d = auvalysApp.getString(i);
        q38Var.e = IconCompat.a(i2, auvalysApp);
        q38Var.c = new Intent[]{new Intent(str2).setClassName(auvalysApp.getPackageName(), "com.auvalys.music.MainActivity")};
        if (TextUtils.isEmpty(q38Var.d)) {
            qi0.n("Shortcut must have a non-empty label");
            return null;
        }
        Intent[] intentArr = q38Var.c;
        if (intentArr != null && intentArr.length != 0) {
            return q38Var;
        }
        qi0.n("Shortcut must have an intent");
        return null;
    }

    @Override // defpackage.qn2
    public final void b(AuvalysApp auvalysApp, bq bqVar) throws Resources.NotFoundException {
        gi3 gi3Var;
        Context context;
        Object tg7Var;
        Object tg7Var2;
        byte b2 = 2;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = true;
        boolean z12 = false;
        z12 = false;
        switch (this.a) {
            case 0:
                aj0 aj0Var = bqVar.e;
                rr5.Y(bqVar.b, null, null, new nr(auvalysApp, z5 ? 1 : 0, z12 ? (byte) 1 : (byte) 0), 3);
                try {
                    e86 e86Var = di3.a;
                    if (aj0Var.T0(cz4.c) == null) {
                        e42 e42Var = (e42) aj0Var.T0(cz4.a);
                        e42Var.getClass();
                        gi3Var = e42Var == e42.Y ? gi3.Y : gi3.Z;
                    } else {
                        gi3Var = (gi3) aj0Var.T0(cz4.b);
                    }
                    gi3Var.getClass();
                    di3.a.setValue(gi3Var);
                } catch (Throwable unused) {
                }
                rr5.Y(bqVar.b, null, null, new k0((Object) aj0Var, (ek1) (z4 ? 1 : 0), (byte) 10), 3);
                tt3.a = new mr(aj0Var, z12 ? (byte) 1 : (byte) 0);
                rr5.Y(bqVar.b, null, null, new or(aj0Var, z3 ? 1 : 0, z12 ? (byte) 1 : (byte) 0), 3);
                rr5.Y(bqVar.b, null, null, new k0(aj0Var, auvalysApp, z2 ? 1 : 0, (byte) 11), 3);
                rr5.Y(bqVar.b, null, null, new sr(aj0Var, bqVar, z ? 1 : 0, z12 ? (byte) 1 : (byte) 0), 3);
                return;
            case 1:
                fb8 fb8Var = fb8.a;
                fb8.g.add(new m40(b2, z7 ? 1 : 0, z12 ? (byte) 1 : (byte) 0));
                rr5.Y(bqVar.b, null, null, new n6(bqVar, z6 ? 1 : 0, z11 ? 1 : 0), 3);
                Context applicationContext = auvalysApp.getApplicationContext();
                Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
                if (application != null) {
                    application.registerActivityLifecycleCallbacks(new n40(bqVar, z12 ? (byte) 1 : (byte) 0));
                    return;
                }
                return;
            case 2:
                if (sw3.f) {
                    return;
                }
                sw3.f = true;
                Context applicationContext2 = auvalysApp.getApplicationContext();
                applicationContext2.getClass();
                sw3.a = applicationContext2;
                sw3.b = bqVar;
                sw3.e = (WindowManager) applicationContext2.getSystemService(WindowManager.class);
                Context context2 = sw3.a;
                if (context2 == null) {
                    tt3.N0("app");
                    throw null;
                }
                float f = context2.getResources().getDisplayMetrics().density;
                sw3.G = f;
                sw3.j = new zw3(f);
                sw3.r();
                sw3.j();
                Context context3 = sw3.a;
                if (context3 == null) {
                    tt3.N0("app");
                    throw null;
                }
                PowerManager powerManager = (PowerManager) context3.getSystemService(PowerManager.class);
                sw3.Y = powerManager != null && powerManager.isPowerSaveMode();
                rw3 rw3Var = new rw3(powerManager, (byte) 0);
                try {
                    context = sw3.a;
                } catch (Throwable unused2) {
                }
                if (context == null) {
                    tt3.N0("app");
                    throw null;
                }
                st3.D(context, rw3Var, new IntentFilter("android.os.action.POWER_SAVE_MODE_CHANGED"));
                Context context4 = sw3.a;
                if (context4 == null) {
                    tt3.N0("app");
                    throw null;
                }
                Application application2 = context4 instanceof Application ? (Application) context4 : null;
                if (application2 != null) {
                    application2.registerActivityLifecycleCallbacks(sw3.e0);
                }
                Context context5 = sw3.a;
                if (context5 == null) {
                    tt3.N0("app");
                    throw null;
                }
                context5.registerComponentCallbacks(new ow3());
                ov3 ov3Var = new ov3(b2);
                vh6.b.add(ov3Var);
                ov3Var.b(vh6.a);
                rr5.Y(sw3.d, null, null, new b7(b2, z8 ? 1 : 0, (byte) 8), 3);
                return;
            default:
                e86 e86Var2 = hb6.a;
                hb6.d = bqVar;
                Context applicationContext3 = auvalysApp.getApplicationContext();
                try {
                    applicationContext3.getClass();
                    tg7Var = hb6.d(applicationContext3);
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                r12 r12Var = r12.h;
                boolean z13 = tg7Var instanceof tg7;
                Object obj = tg7Var;
                if (z13) {
                    obj = r12Var;
                }
                hb6.b = (r12) obj;
                Object systemService = applicationContext3.getSystemService("power");
                PowerManager powerManager2 = systemService instanceof PowerManager ? (PowerManager) systemService : null;
                e86 e86Var3 = hb6.c;
                if (powerManager2 != null && powerManager2.isPowerSaveMode()) {
                    z12 = true;
                }
                e86Var3.setValue(Boolean.valueOf(z12));
                try {
                    tg7Var2 = (qq5) y06.f0(de2.X, new i6(bqVar, z10 ? 1 : 0, (byte) 23));
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                boolean z14 = tg7Var2 instanceof tg7;
                Object obj2 = tg7Var2;
                if (z14) {
                    obj2 = null;
                }
                qq5 qq5Var = (qq5) obj2;
                if (qq5Var != null) {
                    hb6.c(hb6.b(qq5Var));
                }
                try {
                    st3.D(applicationContext3, new rw3(powerManager2, (byte) 1), new IntentFilter("android.os.action.POWER_SAVE_MODE_CHANGED"));
                } catch (Throwable unused3) {
                }
                rr5.Y(bqVar.b, null, null, new i6(bqVar, z9 ? 1 : 0, (byte) 22), 3);
                return;
        }
    }

    @Override // defpackage.qn2
    public final List d() {
        switch (this.a) {
            case 0:
                e86 e86Var = di3.a;
                hl3 hl3VarF = wl1.f(null, "palette");
                ArrayList arrayList = zy4.b;
                ce1 ce1Var = st3.a;
                pz7 pz7Var = pz7.h0;
                return r55.Z(new xz7("look", pz7Var, R.string.settings_part_look, hl3VarF, 10, null, arrayList, ce1Var, 32), new xz7("look_theme", pz7Var, R.string.look_page_theme, wl1.f(null, "contrast"), 11, l89.b, null, st3.b, 64));
            case 1:
                jk4 jk4VarI = r55.I();
                p50 p50Var = p50.a;
                if (p50.d()) {
                    e86 e86Var2 = di3.a;
                    hl3 hl3VarF2 = wl1.f(null, "cloud");
                    ArrayList arrayList2 = new ArrayList();
                    Integer numValueOf = Integer.valueOf(R.string.account_auvalys_title);
                    arrayList2.add(new oz7(R.string.account_auvalys_sign_in, null, numValueOf));
                    arrayList2.add(new oz7(R.string.account_auvalys_backup_now, null, numValueOf));
                    arrayList2.add(new oz7(R.string.account_auvalys_restore, null, numValueOf));
                    ce1 ce1Var2 = k75.c;
                    pz7 pz7Var2 = pz7.X;
                    jk4VarI.add(new xz7("auvalys_account", pz7Var2, R.string.account_auvalys_title, hl3VarF2, 10, null, arrayList2, ce1Var2, 32));
                    hl3 hl3VarF3 = wl1.f(null, "user");
                    ArrayList arrayList3 = new ArrayList();
                    Integer numValueOf2 = Integer.valueOf(R.string.profile_title);
                    arrayList3.add(new oz7(R.string.profile_change_photo, null, numValueOf2));
                    arrayList3.add(new oz7(R.string.account_auvalys_rename, null, numValueOf2));
                    arrayList3.add(new oz7(R.string.account_username_change, null, numValueOf2));
                    arrayList3.add(new oz7(R.string.profile_share_stats, null, numValueOf2));
                    arrayList3.add(new oz7(R.string.profile_view_public, null, numValueOf2));
                    arrayList3.add(new oz7(R.string.account_auvalys_sign_out, null, numValueOf2));
                    arrayList3.add(new oz7(R.string.account_auvalys_delete, null, numValueOf2));
                    jk4VarI.add(new xz7("auvalys_profile", pz7Var2, R.string.profile_title, hl3VarF3, 11, null, arrayList3, k75.d, 32));
                }
                return r55.A(jk4VarI);
            case 2:
                hl3 hl3Var = ax3.a;
                return r55.Y(new xz7("island", pz7.j0, R.string.settings_part_island, ax3.a, 40, null, s22.m0(new ov3((byte) 3)), r55.d, 32));
            default:
                e86 e86Var3 = di3.a;
                return r55.Y(new xz7("performance", pz7.h0, R.string.perf_title, wl1.f(null, "speed"), 12, null, kb6.b, bi1.d, 32));
        }
    }

    @Override // defpackage.qn2
    public final String getId() {
        switch (this.a) {
            case 0:
                return "appearance";
            case 1:
                return "auvalys_account";
            case 2:
                return "island";
            default:
                return "performance";
        }
    }
}
