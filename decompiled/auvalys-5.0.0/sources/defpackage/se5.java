package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseBooleanArray;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class se5 extends qd5 {
    public static final int A;
    public final aj0 f;
    public final tc5 g;
    public final n85 h;
    public final qe5 i;
    public final fy j;
    public final boolean k;
    public final kf l;
    public final xd5 m;
    public final jf n;
    public final ComponentName o;
    public oe5 p;
    public final boolean q;
    public volatile int r;
    public qe5 s;
    public int t;
    public ke0 u;
    public final Bundle v;
    public fm3 w;
    public fm3 x;
    public fy7 y;
    public jh6 z;

    static {
        A = Build.VERSION.SDK_INT >= 31 ? 33554432 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public se5(tc5 tc5Var, Uri uri, Handler handler, Bundle bundle, boolean z, fm3 fm3Var, fm3 fm3Var2, fy7 fy7Var, jh6 jh6Var, Bundle bundle2) {
        boolean z2;
        ComponentName componentName;
        ComponentName componentNameK;
        PendingIntent foregroundService;
        this.g = tc5Var;
        this.q = z;
        this.w = fm3Var;
        this.x = fm3Var2;
        this.y = fy7Var;
        this.z = jh6Var;
        this.v = new Bundle(bundle2);
        Context context = tc5Var.f;
        this.h = n85.D(context);
        this.i = new qe5(this);
        aj0 aj0Var = new aj0(tc5Var);
        this.f = aj0Var;
        this.r = 300000;
        this.j = new fy(tc5Var.l.getLooper(), aj0Var);
        int i = Build.VERSION.SDK_INT;
        boolean z3 = true;
        byte b = 0;
        if (i < 33) {
            z2 = false;
        } else {
            String str = ao9.a;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                String str2 = Build.MANUFACTURER;
                if (str2.equals("Google") || str2.equals("motorola") || str2.equals("vivo") || str2.equals("Sony") || str2.equals("Nothing") || str2.equals("unknown")) {
                    z2 = true;
                }
            }
        }
        this.k = z2;
        if (!fm3Var2.isEmpty()) {
            N();
        }
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers.size() == 1) {
            ActivityInfo activityInfo = listQueryBroadcastReceivers.get(0).activityInfo;
            componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
        } else {
            if (!listQueryBroadcastReceivers.isEmpty()) {
                w65.g(listQueryBroadcastReceivers.size(), "Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found ");
                throw null;
            }
            componentName = null;
        }
        this.o = componentName;
        if (componentName == null || i < 31) {
            componentNameK = K(context, "androidx.media3.session.MediaLibraryService");
            componentNameK = componentNameK == null ? K(context, "androidx.media3.session.MediaSessionService") : componentNameK;
            if (componentNameK == null || componentNameK.equals(componentName)) {
                z3 = false;
            }
        } else {
            z3 = false;
            componentNameK = componentName;
        }
        Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON", uri);
        if (componentNameK == null) {
            jf jfVar = new jf(this, (byte) 2);
            this.n = jfVar;
            IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
            String scheme = uri.getScheme();
            String str3 = ao9.a;
            intentFilter.addDataScheme(scheme);
            if (i < 33) {
                context.registerReceiver(jfVar, intentFilter);
            } else {
                context.registerReceiver(jfVar, intentFilter, 4);
            }
            intent2.setPackage(context.getPackageName());
            foregroundService = PendingIntent.getBroadcast(context, 0, intent2, A);
            componentNameK = new ComponentName(context, context.getClass());
        } else {
            intent2.setComponent(componentNameK);
            foregroundService = z3 ? PendingIntent.getForegroundService(context, 0, intent2, A) : PendingIntent.getBroadcast(context, 0, intent2, A);
            this.n = null;
        }
        xd5 xd5Var = new xd5(context, TextUtils.join(".", new String[]{"androidx.media3.session.id", tc5Var.i}), i >= 31 ? null : componentNameK, i < 31 ? foregroundService : null, bundle);
        this.m = xd5Var;
        if (i >= 31 && componentName != null) {
            try {
                MediaSession mediaSession = ((sd5) xd5Var.Y).a;
                mediaSession.getClass();
                mediaSession.setMediaButtonBroadcastReceiver(componentName);
            } catch (IllegalArgumentException e) {
                if (!Build.MANUFACTURER.equals("motorola")) {
                    throw e;
                }
                r55.N("MediaSessionLegacyStub", "caught IllegalArgumentException on a motorola device when attempting to set the media button broadcast receiver. See https://github.com/androidx/media/issues/1730 for details.", e);
            }
        }
        PendingIntent pendingIntent = tc5Var.u;
        if (pendingIntent != null) {
            ((sd5) this.m.Y).a.setSessionActivity(pendingIntent);
        }
        this.m.J(this, handler);
        this.l = this.k ? new kf(context, new ie5(this, b)) : null;
    }

    public static fc5 G(String str, Uri uri, String str2, Bundle bundle) {
        tb5 tb5Var = new tb5();
        if (str == null) {
            str = "";
        }
        tb5Var.a = str;
        z44 z44Var = new z44((byte) 3);
        z44Var.Y = uri;
        z44Var.Z = str2;
        z44Var.h0 = bundle;
        tb5Var.m = new cc5(z44Var);
        return tb5Var.a();
    }

    public static ComponentName K(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            return null;
        }
        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
        return new ComponentName(serviceInfo.packageName, serviceInfo.name);
    }

    @Override // defpackage.qd5
    public final void A(int i) {
        I(14, new je5(this, i, (byte) 1), ((sd5) this.m.Y).b(), true);
    }

    @Override // defpackage.qd5
    public final void B() {
        boolean zQ0 = this.g.t.Q0(9);
        xd5 xd5Var = this.m;
        if (zQ0) {
            I(9, new fe5(this, (byte) 9), ((sd5) xd5Var.Y).b(), true);
        } else {
            I(8, new fe5(this, (byte) 10), ((sd5) xd5Var.Y).b(), true);
        }
    }

    @Override // defpackage.qd5
    public final void C() {
        boolean zQ0 = this.g.t.Q0(7);
        xd5 xd5Var = this.m;
        if (zQ0) {
            I(7, new fe5(this, (byte) 3), ((sd5) xd5Var.Y).b(), true);
        } else {
            I(6, new fe5(this, (byte) 4), ((sd5) xd5Var.Y).b(), true);
        }
    }

    @Override // defpackage.qd5
    public final void D(long j) {
        if (j < 0) {
            return;
        }
        I(10, new ge5(this, j, (byte) 0), ((sd5) this.m.Y).b(), true);
    }

    @Override // defpackage.qd5
    public final void E() {
        I(3, new fe5(this, (byte) 8), ((sd5) this.m.Y).b(), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zg6 H(jj6 jj6Var) {
        long j;
        String str;
        int i;
        int iG;
        String message;
        Bundle bundle;
        long j2;
        int i2;
        long j3;
        ke0 ke0Var = this.u;
        Bundle bundle2 = this.v;
        if (ke0Var != null && ke0Var.b) {
            new Bundle((Bundle) ke0Var.d).putAll(bundle2);
            ArrayList arrayList = new ArrayList();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            int i3 = ke0Var.a;
            String str2 = (String) ke0Var.c;
            str2.getClass();
            return new zg6(7, -1L, 0L, 0.0f, 0L, i3, str2, jElapsedRealtime, arrayList, -1L, (Bundle) ke0Var.d);
        }
        vf6 vf6VarU = jj6Var.U();
        int i4 = 1;
        boolean z = jj6Var.Q0(16) && !jj6Var.T0();
        boolean z2 = vf6VarU != null || ao9.V(jj6Var, this.q);
        String str3 = null;
        int i5 = 7;
        if (vf6VarU == null) {
            qm3 qm3Var = lc4.a;
            if (jj6Var.U() == null) {
                int i6 = jj6Var.i();
                if (i6 == 1) {
                    i5 = 0;
                } else if (i6 != 2) {
                    if (i6 == 3) {
                        i5 = z2 ? 2 : 3;
                    } else {
                        if (i6 != 4) {
                            qi0.n(u06.k(i6, "Unrecognized State: "));
                            return null;
                        }
                        i5 = 1;
                    }
                } else if (!z2) {
                    i5 = 6;
                }
            }
        }
        int i7 = i5;
        jh6 jh6VarD = kg5.d(this.z, jj6Var.q());
        long j4 = 128;
        int i8 = 0;
        while (i8 < jh6VarD.a.a.size()) {
            int iB = jh6VarD.a.b(i8);
            if (iB == i4) {
                j3 = z2 ? 516L : 514L;
            } else if (iB == 2) {
                j3 = 16384;
            } else if (iB == 3) {
                j3 = 1;
            } else if (iB != 31) {
                switch (iB) {
                    case 5:
                        j3 = 256;
                        break;
                    case 6:
                    case 7:
                        j3 = 16;
                        break;
                    case 8:
                    case 9:
                        j3 = 32;
                        break;
                    case DictionaryEntry.BASE_FORM /* 10 */:
                        j3 = 4096;
                        break;
                    case DictionaryEntry.READING /* 11 */:
                        j3 = 8;
                        break;
                    case DictionaryEntry.PRONUNCIATION /* 12 */:
                        j3 = 64;
                        break;
                    case 13:
                        j3 = 4194304;
                        break;
                    case 14:
                        j3 = 2621440;
                        break;
                    case 15:
                        j3 = 262144;
                        break;
                    default:
                        j3 = 0;
                        break;
                }
            } else {
                j3 = 240640;
            }
            j4 |= j3;
            i8++;
            i4 = 1;
        }
        if (!this.x.isEmpty() && ib1.b(2, this.w)) {
            j4 &= -17;
        }
        if (!this.x.isEmpty() && ib1.b(3, this.w)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        if (jj6Var.Q0(17)) {
            int iM0 = jj6Var.m0();
            qm3 qm3Var2 = lc4.a;
            j = iM0 == -1 ? -1L : iM0;
        } else {
            j = -1;
        }
        float f = jj6Var.d().a;
        float f2 = (jj6Var.h0() && z) ? f : 0.0f;
        Bundle bundle3 = vf6VarU != null ? new Bundle(vf6VarU.Z) : new Bundle();
        if (vf6VarU == null && ke0Var != null) {
            bundle3.putAll((Bundle) ke0Var.d);
        }
        bundle3.putAll(bundle2);
        bundle3.putFloat("EXO_SPEED", f);
        fc5 fc5VarW0 = jj6Var.W0();
        if (fc5VarW0 != null) {
            String str4 = fc5VarW0.a;
            if (!"".equals(str4)) {
                bundle3.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str4);
            }
        }
        long jK0 = z ? jj6Var.K0() : -1L;
        long jB0 = z ? jj6Var.b0() : -1L;
        ArrayList arrayList2 = new ArrayList();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        int i9 = 0;
        while (i9 < this.w.size()) {
            ib1 ib1Var = (ib1) this.w.get(i9);
            ey7 ey7Var = ib1Var.a;
            Uri uri = ib1Var.e;
            zg6 zg6Var = str3;
            int i10 = ib1Var.c;
            Bundle bundle4 = ib1Var.g;
            int i11 = i9;
            if (ey7Var != null) {
                Bundle bundle5 = ey7Var.c;
                bundle = bundle3;
                String str5 = ey7Var.b;
                j2 = jK0;
                if (ib1Var.i && ey7Var.a == 0) {
                    fy7 fy7Var = this.y;
                    if ((ey7Var != null && fy7Var.a.contains(ey7Var)) || (((i2 = ib1Var.b) != -1 && jh6VarD.a(i2)) || ib1.m(str5))) {
                        boolean z3 = i10 != 0;
                        boolean z4 = uri != null;
                        if (z3 || z4 || !bundle4.isEmpty()) {
                            bundle5 = new Bundle(bundle5);
                        }
                        if (!bundle4.isEmpty()) {
                            bundle5.putAll(bundle4);
                        }
                        if (z3) {
                            bundle5.putInt("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_COMPAT", i10);
                        }
                        if (z4) {
                            uri.getClass();
                            bundle5.putString("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_URI_COMPAT", uri.toString());
                        }
                        CharSequence charSequence = ib1Var.f;
                        int i12 = ib1Var.d;
                        if (TextUtils.isEmpty(str5)) {
                            qi0.n("You must specify an action to build a CustomAction");
                            return zg6Var;
                        }
                        if (TextUtils.isEmpty(charSequence)) {
                            qi0.n("You must specify a name to build a CustomAction");
                            return zg6Var;
                        }
                        if (i12 == 0) {
                            qi0.n("You must specify an icon resource id to build a CustomAction");
                            return zg6Var;
                        }
                        arrayList2.add(new yg6(str5, charSequence, i12, bundle5));
                    }
                }
            } else {
                bundle = bundle3;
                j2 = jK0;
            }
            i9 = i11 + 1;
            str3 = zg6Var;
            bundle3 = bundle;
            jK0 = j2;
        }
        Bundle bundle6 = bundle3;
        String str6 = str3;
        long j6 = jK0;
        if (vf6VarU != null) {
            qm3 qm3Var3 = lc4.a;
            iG = lc4.g(vf6VarU.X);
            message = vf6VarU.getMessage();
        } else {
            if (ke0Var == null) {
                str = str6;
                i = 0;
                return new zg6(i7, j6, jB0, f2, j5, i, str, jElapsedRealtime2, arrayList2, j, bundle6);
            }
            iG = ke0Var.a;
            message = (String) ke0Var.c;
        }
        i = iG;
        str = message;
        return new zg6(i7, j6, jB0, f2, j5, i, str, jElapsedRealtime2, arrayList2, j, bundle6);
    }

    public final void I(final int i, final re5 re5Var, final te5 te5Var, final boolean z) {
        tc5 tc5Var = this.g;
        if (tc5Var.j()) {
            return;
        }
        if (te5Var != null) {
            ao9.P(tc5Var.l, new Runnable() { // from class: le5
                @Override // java.lang.Runnable
                public final void run() {
                    re5 re5Var2 = re5Var;
                    se5 se5Var = this.X;
                    tc5 tc5Var2 = se5Var.g;
                    if (tc5Var2.j()) {
                        return;
                    }
                    boolean zIsActive = ((sd5) se5Var.m.Y).a.isActive();
                    int i2 = i;
                    te5 te5Var2 = te5Var;
                    if (!zIsActive) {
                        StringBuilder sbN = um2.n("Ignore incoming player command before initialization. command=", i2, ", pid=");
                        sbN.append(te5Var2.a.b);
                        r55.p0("MediaSessionLegacyStub", sbN.toString());
                        return;
                    }
                    md5 md5VarM = se5Var.M(te5Var2);
                    if (!se5Var.f.J0(md5VarM, i2)) {
                        if (i2 != 1 || tc5Var2.t.s()) {
                            return;
                        }
                        r55.p0("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                        return;
                    }
                    gg6 gg6Var = tc5Var2.e;
                    tc5Var2.C(md5VarM);
                    gg6Var.getClass();
                    try {
                        re5Var2.a(md5VarM);
                    } catch (RemoteException e) {
                        r55.q0("MediaSessionLegacyStub", "Exception in " + md5VarM, e);
                    }
                    if (z) {
                        new SparseBooleanArray().append(i2, true);
                        tc5Var2.u(md5VarM);
                    }
                }
            });
            return;
        }
        r55.J("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
    }

    public final void J(final ey7 ey7Var, final int i, final re5 re5Var, final te5 te5Var) {
        if (te5Var != null) {
            ao9.P(this.g.l, new Runnable() { // from class: ke5
                @Override // java.lang.Runnable
                public final void run() {
                    re5 re5Var2 = re5Var;
                    se5 se5Var = this.X;
                    if (se5Var.g.j()) {
                        return;
                    }
                    boolean zIsActive = ((sd5) se5Var.m.Y).a.isActive();
                    ey7 ey7Var2 = ey7Var;
                    char c = i;
                    te5 te5Var2 = te5Var;
                    if (!zIsActive) {
                        StringBuilder sb = new StringBuilder("Ignore incoming session command before initialization. command=");
                        sb.append(ey7Var2 == null ? Integer.valueOf(c) : ey7Var2.b);
                        sb.append(", pid=");
                        sb.append(te5Var2.a.b);
                        r55.p0("MediaSessionLegacyStub", sb.toString());
                        return;
                    }
                    md5 md5VarM = se5Var.M(te5Var2);
                    aj0 aj0Var = se5Var.f;
                    if (ey7Var2 != null) {
                        if (!aj0Var.L0(md5VarM, ey7Var2)) {
                            return;
                        }
                    } else if (!aj0Var.K0(md5VarM, c)) {
                        return;
                    }
                    try {
                        re5Var2.a(md5VarM);
                    } catch (RemoteException e) {
                        r55.q0("MediaSessionLegacyStub", "Exception in " + md5VarM, e);
                    }
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object objValueOf = ey7Var;
        if (ey7Var == null) {
            objValueOf = Integer.valueOf(i);
        }
        sb.append(objValueOf);
        r55.J("MediaSessionLegacyStub", sb.toString());
    }

    public final void L(fc5 fc5Var, boolean z, boolean z2) {
        I(31, new ae5(this, fc5Var, z, z2), ((sd5) this.m.Y).b(), false);
    }

    public final md5 M(te5 te5Var) {
        md5 md5VarV0 = this.f.v0(te5Var);
        if (md5VarV0 == null) {
            md5 md5Var = new md5(te5Var, 0, 0, this.h.F(te5Var), new pe5(te5Var), Bundle.EMPTY);
            kd5 kd5VarO = this.g.o(md5Var);
            this.f.M(te5Var, md5Var, kd5VarO.a, kd5VarO.b);
            tc5 tc5Var = this.g;
            if (!tc5Var.A || !tc5.k(md5Var)) {
                tc5Var.e.getClass();
            }
            md5VarV0 = md5Var;
        }
        fy fyVar = this.j;
        long j = this.r;
        fyVar.removeMessages(1001, md5VarV0);
        fyVar.sendMessageDelayed(fyVar.obtainMessage(1001, md5VarV0), j);
        return md5VarV0;
    }

    public final void N() {
        kf kfVar;
        this.w = ib1.i(ib1.f(this.x, this.y, this.z), true, true, 9);
        boolean z = this.k;
        Bundle bundle = this.v;
        if (z && ((kfVar = this.l) == null || !kfVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.w.isEmpty() || ib1.b(2, this.w)) ? false : true);
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
        } else {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !ib1.b(2, this.w));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !ib1.b(3, this.w));
        }
    }

    public final void O() {
        Bundle bundle = this.v;
        boolean z = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false);
        boolean z2 = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
        N();
        if (bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false) == z && bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false) == z2) {
            return;
        }
        ((sd5) this.m.Y).a.setExtras(bundle);
    }

    public final void P(jj6 jj6Var) {
        ao9.P(this.g.l, new he5(this, jj6Var, (byte) 1));
    }

    @Override // defpackage.qd5
    public final void c(pb5 pb5Var) {
        if (pb5Var != null) {
            I(20, new vk2((Object) this, (Object) pb5Var, -1, (byte) 4), ((sd5) this.m.Y).b(), false);
        }
    }

    @Override // defpackage.qd5
    public final void d(pb5 pb5Var, int i) {
        if (pb5Var != null) {
            if (i == -1 || i >= 0) {
                I(20, new vk2((Object) this, (Object) pb5Var, i, (byte) 4), ((sd5) this.m.Y).b(), false);
            }
        }
    }

    @Override // defpackage.qd5
    public final void e(String str, Bundle bundle, ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") && resultReceiver != null) {
            resultReceiver.send(0, this.g.j.b());
        } else {
            ey7 ey7Var = new ey7(str, Bundle.EMPTY);
            J(ey7Var, 0, new iy1(this, ey7Var, bundle, resultReceiver), ((sd5) this.m.Y).b());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0063  */
    @Override // defpackage.qd5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(String str, Bundle bundle) {
        boolean zBooleanValue;
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        ey7 ey7Var = new ey7(str, bundle);
        boolean zM = ib1.m(str);
        xd5 xd5Var = this.m;
        if (!zM) {
            J(ey7Var, 0, new oo1(this, ey7Var, bundle, (byte) 4), ((sd5) xd5Var.Y).b());
            return;
        }
        try {
            ib1 ib1VarC = ib1.c(ey7Var);
            int i = ib1VarC.b;
            Object obj = ib1VarC.j;
            if (!ib1VarC.a()) {
                r55.p0("MediaSessionLegacyStub", "Can't execute predefined custom command: ".concat(str));
                return;
            }
            ey7 ey7Var2 = ib1VarC.a;
            if (ey7Var2 != null) {
                w02.L(ey7Var2.a == 40010);
                obj.getClass();
                J(null, 40010, new fe5(this, (l67) obj), ((sd5) xd5Var.Y).b());
                return;
            }
            jj6 jj6Var = this.g.t;
            if (i == 1) {
                zBooleanValue = obj == null ? !jj6Var.s() : ((Boolean) obj).booleanValue();
            }
            if (zBooleanValue) {
                I(1, new fe5(this, (byte) 6), ((sd5) xd5Var.Y).b(), false);
            } else if (i != 31) {
                I(i, new tc((Object) this, (Object) ib1VarC, (byte) 20), ((sd5) xd5Var.Y).b(), true);
            } else {
                obj.getClass();
                L((fc5) obj, false, false);
            }
        } catch (RuntimeException e) {
            r55.q0("MediaSessionLegacyStub", "Failed to convert predefined custom command: " + ey7Var.b, e);
        }
    }

    @Override // defpackage.qd5
    public final void g() {
        I(12, new fe5(this, (byte) 11), ((sd5) this.m.Y).b(), true);
    }

    @Override // defpackage.qd5
    public final boolean h(Intent intent) {
        te5 te5VarB = ((sd5) this.m.Y).b();
        te5VarB.getClass();
        return this.g.s(new md5(te5VarB, 0, 0, false, null, Bundle.EMPTY), intent);
    }

    @Override // defpackage.qd5
    public final void i() {
        I(1, new fe5(this, (byte) 0), ((sd5) this.m.Y).b(), true);
    }

    @Override // defpackage.qd5
    public final void j() {
        I(1, new fe5(this, (byte) 6), ((sd5) this.m.Y).b(), false);
    }

    @Override // defpackage.qd5
    public final void k(String str, Bundle bundle) {
        L(G(str, null, null, bundle), true, true);
    }

    @Override // defpackage.qd5
    public final void l(String str, Bundle bundle) {
        L(G(null, null, str, bundle), true, true);
    }

    @Override // defpackage.qd5
    public final void m(Uri uri, Bundle bundle) {
        L(G(null, uri, null, bundle), true, true);
    }

    @Override // defpackage.qd5
    public final void o() {
        I(2, new fe5(this, (byte) 7), ((sd5) this.m.Y).b(), true);
    }

    @Override // defpackage.qd5
    public final void p(String str, Bundle bundle) {
        L(G(str, null, null, bundle), true, false);
    }

    @Override // defpackage.qd5
    public final void q(String str, Bundle bundle) {
        L(G(null, null, str, bundle), true, false);
    }

    @Override // defpackage.qd5
    public final void r(Uri uri, Bundle bundle) {
        L(G(null, uri, null, bundle), true, false);
    }

    @Override // defpackage.qd5
    public final void s(pb5 pb5Var) {
        if (pb5Var == null) {
            return;
        }
        I(20, new tc((Object) this, (Object) pb5Var, (byte) 21), ((sd5) this.m.Y).b(), true);
    }

    @Override // defpackage.qd5
    public final void t() {
        I(11, new fe5(this, (byte) 5), ((sd5) this.m.Y).b(), true);
    }

    @Override // defpackage.qd5
    public final void v(long j) {
        I(5, new ge5(this, j, (byte) 1), ((sd5) this.m.Y).b(), true);
    }

    @Override // defpackage.qd5
    public final void w(float f) {
        if (f <= 0.0f) {
            return;
        }
        I(13, new ra5(this, f, (byte) 3), ((sd5) this.m.Y).b(), true);
    }

    @Override // defpackage.qd5
    public final void x(m67 m67Var) {
        y(m67Var);
    }

    @Override // defpackage.qd5
    public final void y(m67 m67Var) {
        l67 l67VarQ = lc4.q(m67Var);
        if (l67VarQ != null) {
            J(null, 40010, new fe5(this, l67VarQ), ((sd5) this.m.Y).b());
            return;
        }
        r55.p0("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + m67Var);
    }

    @Override // defpackage.qd5
    public final void z(int i) {
        I(15, new je5(this, i, (byte) 0), ((sd5) this.m.Y).b(), true);
    }
}
