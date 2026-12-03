package androidx.media3.session;

import ai.onnxruntime.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Pair;
import defpackage.ao9;
import defpackage.bi4;
import defpackage.du1;
import defpackage.ed5;
import defpackage.ei4;
import defpackage.ev5;
import defpackage.i0;
import defpackage.jc5;
import defpackage.jh3;
import defpackage.k02;
import defpackage.kt;
import defpackage.md5;
import defpackage.nh4;
import defpackage.nt;
import defpackage.oc5;
import defpackage.ot;
import defpackage.qm0;
import defpackage.r24;
import defpackage.r55;
import defpackage.sd5;
import defpackage.sg0;
import defpackage.sw5;
import defpackage.tc5;
import defpackage.te5;
import defpackage.tj0;
import defpackage.uy7;
import defpackage.vp2;
import defpackage.w02;
import defpackage.wd5;
import defpackage.we5;
import defpackage.xa5;
import defpackage.xe5;
import defpackage.y95;
import defpackage.ye5;
import defpackage.yw1;
import defpackage.z22;
import defpackage.z44;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class MediaSessionService extends Service implements bi4 {
    public static final /* synthetic */ int n0 = 0;
    public ye5 h0;
    public ed5 i0;
    public du1 j0;
    public r24 l0;
    public boolean m0;
    public final z44 X = new z44(this);
    public final Object Y = new Object();
    public final Handler Z = new Handler(Looper.getMainLooper());
    public final ot k0 = new ot();

    public static md5 c(Intent intent) {
        ComponentName component = intent.getComponent();
        String packageName = component != null ? component.getPackageName() : "androidx.media3.session.MediaSessionService";
        Bundle bundle = new Bundle();
        bundle.putString("androidx.media3.session.hint.controller_info_type", "android.intent.action.MEDIA_BUTTON");
        Bundle extras = intent.getExtras();
        if (extras != null) {
            bundle.putBundle("androidx.media3.session.hint.intent_extras", extras);
        }
        Uri data = intent.getData();
        if (data != null) {
            uy7 uy7Var = tc5.J;
            List<String> pathSegments = data.getPathSegments();
            bundle.putString("androidx.media3.session.hint.session_id", (Objects.equals(data.getScheme(), "androidx") && Objects.equals(data.getAuthority(), "media3.session") && !pathSegments.isEmpty()) ? pathSegments.get(0) : "");
        }
        return new md5(new te5(packageName, -1, -1), 1010001300, 9, false, null, bundle);
    }

    public final void a(jc5 jc5Var) {
        jc5 jc5Var2;
        byte b;
        boolean z = true;
        w02.z("session is already released", !jc5Var.a.j());
        synchronized (this.Y) {
            jc5Var2 = (jc5) this.k0.get(jc5Var.a.i);
            b = 0;
            if (jc5Var2 != null && jc5Var2 != jc5Var) {
                z = false;
            }
            w02.z("Session ID should be unique", z);
            this.k0.put(jc5Var.a.i, jc5Var);
        }
        if (jc5Var2 == null) {
            ao9.P(this.Z, new we5(this, jc5Var, b));
        }
    }

    public final ed5 d(yw1 yw1Var) {
        ed5 ed5Var = this.i0;
        if (ed5Var == null) {
            if (yw1Var == null) {
                w02.F("Accessing service context before onCreate()", getBaseContext());
                ev5 ev5Var = new ev5(getApplicationContext(), (byte) 2);
                w02.L(!ev5Var.Y);
                yw1 yw1Var2 = new yw1(ev5Var);
                ev5Var.Y = true;
                yw1Var = yw1Var2;
            }
            du1 du1Var = this.j0;
            if (du1Var == null) {
                du1Var = new du1(this);
                this.j0 = du1Var;
            }
            ed5Var = new ed5(this, yw1Var, du1Var);
            this.i0 = ed5Var;
        }
        return ed5Var;
    }

    public final ArrayList e() {
        ArrayList arrayList;
        synchronized (this.Y) {
            arrayList = new ArrayList(this.k0.values());
        }
        return arrayList;
    }

    @Override // defpackage.bi4
    public final ei4 g() {
        return (ei4) this.X.Y;
    }

    public final boolean h(jc5 jc5Var) {
        boolean zContainsKey;
        synchronized (this.Y) {
            zContainsKey = this.k0.containsKey(jc5Var.a.i);
        }
        return zContainsKey;
    }

    public final IBinder i(Intent intent) {
        intent.getClass();
        z44 z44Var = this.X;
        z44Var.getClass();
        z44Var.L(nh4.ON_START);
        return null;
    }

    public final void j() {
        z44 z44Var = this.X;
        z44Var.getClass();
        z44Var.L(nh4.ON_CREATE);
        super.onCreate();
    }

    public final void k() {
        z44 z44Var = this.X;
        z44Var.getClass();
        z44Var.L(nh4.ON_STOP);
        z44Var.L(nh4.ON_DESTROY);
        super.onDestroy();
    }

    public abstract jc5 l(md5 md5Var);

    public final void m(jc5 jc5Var, boolean z) {
        tj0 tj0VarT = sg0.T(new xa5(d(null), jc5Var, d(null).c(z)));
        xe5 xe5Var = new xe5(this, (byte) 0);
        i0 i0Var = new i0();
        i0Var.l0 = tj0VarT;
        i0Var.m0 = RuntimeException.class;
        i0Var.n0 = xe5Var;
        tj0VarT.a(i0Var, z22.X);
    }

    public final void n() {
        d(null).a();
        ArrayList arrayListE = e();
        for (int i = 0; i < arrayListE.size(); i++) {
            ((jc5) arrayListE.get(i)).a().V(false);
        }
        stopSelf();
    }

    public final void o(jc5 jc5Var) {
        synchronized (this.Y) {
            w02.z("session not found", this.k0.containsKey(jc5Var.a.i));
            this.k0.remove(jc5Var.a.i);
        }
        ao9.P(this.Z, new we5(this, jc5Var, (byte) 1));
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        jc5 jc5VarL;
        oc5 oc5Var;
        String str = ao9.a;
        i(intent);
        String action = intent.getAction();
        if (action == null) {
            return null;
        }
        if (action.equals("androidx.media3.session.MediaSessionService")) {
            ye5 ye5Var = this.h0;
            ye5Var.getClass();
            return ye5Var;
        }
        if (!action.equals("android.media.browse.MediaBrowserService") || (jc5VarL = l(new md5(new te5("android.media.session.MediaController", -1, -1), 0, 0, false, null, Bundle.EMPTY))) == null) {
            return null;
        }
        a(jc5VarL);
        tc5 tc5Var = jc5VarL.a;
        synchronized (tc5Var.a) {
            try {
                oc5Var = tc5Var.x;
                if (oc5Var == null) {
                    wd5 wd5Var = ((sd5) tc5Var.h.m.Y).c;
                    oc5 oc5Var2 = new oc5(tc5Var);
                    oc5Var2.b(wd5Var);
                    tc5Var.x = oc5Var2;
                    oc5Var = oc5Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return oc5Var.onBind(new Intent("android.media.browse.MediaBrowserService"));
    }

    @Override // android.app.Service
    public void onCreate() {
        j();
        this.h0 = new ye5(this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        k();
        ed5 ed5Var = this.i0;
        if (ed5Var != null) {
            ed5Var.a();
        }
        ye5 ye5Var = this.h0;
        if (ye5Var != null) {
            ye5Var.g.clear();
            ye5Var.h.removeCallbacksAndMessages(null);
            Set set = ye5Var.i;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                k02.q((jh3) it.next());
            }
            set.clear();
            this.h0 = null;
        }
    }

    @Override // android.app.Service
    public final void onStart(Intent intent, int i) {
        z44 z44Var = this.X;
        z44Var.getClass();
        z44Var.L(nh4.ON_START);
        super.onStart(intent, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007b A[PHI: r3
      0x007b: PHI (r3v2 jc5) = (r3v1 jc5), (r3v5 jc5) binds: [B:29:0x0064, B:36:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0111  */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int onStartCommand(Intent intent, int i, int i2) {
        jc5 jc5VarL;
        boolean zEquals;
        super.onStartCommand(intent, i, i2);
        if (intent != null) {
            if (this.j0 == null) {
                this.j0 = new du1(this);
            }
            Uri data = intent.getData();
            if ("android.intent.action.MEDIA_BUTTON".equals(intent.getAction()) || "androidx.media3.session.CUSTOM_NOTIFICATION_ACTION".equals(intent.getAction())) {
                if (data != null) {
                    synchronized (this.Y) {
                        try {
                            Iterator it = ((nt) this.k0.values()).iterator();
                            do {
                                kt ktVar = (kt) it;
                                if (!ktVar.hasNext()) {
                                    jc5VarL = null;
                                    break;
                                }
                                jc5VarL = (jc5) ktVar.next();
                            } while (!Objects.equals(jc5VarL.a.b, data));
                        } finally {
                        }
                    }
                    if (jc5VarL != null) {
                        jc5 jc5Var = jc5VarL;
                        if ("android.intent.action.MEDIA_BUTTON".equals(intent.getAction())) {
                            Bundle extras = intent.getExtras();
                            Object obj = extras != null ? extras.get("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION") : null;
                            String str = obj instanceof String ? (String) obj : null;
                            if (str != null) {
                                Bundle extras2 = intent.getExtras();
                                Object obj2 = extras2 != null ? extras2.get("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION_EXTRAS") : null;
                                Bundle bundle = obj2 instanceof Bundle ? (Bundle) obj2 : Bundle.EMPTY;
                                ed5 ed5VarD = d(null);
                                y95 y95VarB = ed5VarD.b(jc5Var);
                                if (y95VarB != null) {
                                    ao9.P(new Handler(jc5Var.a().S0()), new qm0(ed5VarD, jc5Var, str, bundle, y95VarB));
                                }
                            } else if (!this.m0) {
                                p();
                                return 1;
                            }
                        } else {
                            tc5 tc5Var = jc5Var.a;
                            tc5Var.l.post(new vp2((Object) tc5Var, (Object) intent, (byte) 23));
                        }
                        if (!this.m0 && intent.hasExtra("androidx.media3.session.intent.uid")) {
                            zEquals = Objects.equals(d(null).k0, intent.getStringExtra("androidx.media3.session.intent.uid"));
                            this.m0 = zEquals;
                            if (!zEquals) {
                                r55.p0("MSessionService", "Terminating service that was started by a stale start intent");
                                p();
                            }
                        }
                    } else {
                        jc5VarL = l(c(intent));
                        if (jc5VarL != null) {
                            a(jc5VarL);
                            jc5 jc5Var2 = jc5VarL;
                            if ("android.intent.action.MEDIA_BUTTON".equals(intent.getAction())) {
                            }
                            if (!this.m0) {
                                zEquals = Objects.equals(d(null).k0, intent.getStringExtra("androidx.media3.session.intent.uid"));
                                this.m0 = zEquals;
                                if (!zEquals) {
                                }
                            }
                        } else if (!this.m0) {
                            p();
                            return 1;
                        }
                    }
                } else {
                    jc5VarL = null;
                    if (jc5VarL != null) {
                    }
                }
            } else if (!this.m0) {
            }
        }
        return 1;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        if (d(null).p0) {
            ArrayList arrayListE = e();
            for (int i = 0; i < arrayListE.size(); i++) {
                if (((jc5) arrayListE.get(i)).a().h0()) {
                    return;
                }
            }
        }
        n();
    }

    public final void p() {
        ed5 ed5VarD = d(null);
        yw1 yw1Var = ed5VarD.m0;
        String str = yw1Var.b;
        String string = yw1Var.a.getString(yw1Var.c);
        NotificationManager notificationManager = ed5VarD.Z;
        String str2 = ao9.a;
        if (notificationManager.getNotificationChannel(str) == null) {
            NotificationChannel notificationChannel = new NotificationChannel(str, string, 2);
            if (Build.VERSION.SDK_INT <= 27) {
                notificationChannel.setShowBadge(false);
            }
            notificationManager.createNotificationChannel(notificationChannel);
        }
        sw5 sw5Var = new sw5(this, str);
        if (Build.VERSION.SDK_INT >= 31) {
            sw5Var.t = (byte) 2;
        }
        sw5Var.d(8, true);
        sw5Var.u.icon = R.drawable.media3_notification_small_icon;
        sw5Var.r = -1;
        sw5Var.d(2, false);
        Pair pair = new Pair(20938, sw5Var.b());
        ao9.U(this, ((Integer) pair.first).intValue(), (Notification) pair.second);
        d(null).a();
        stopForeground(1);
        stopSelf();
    }
}
