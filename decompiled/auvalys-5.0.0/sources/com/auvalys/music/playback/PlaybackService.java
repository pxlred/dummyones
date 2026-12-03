package com.auvalys.music.playback;

import ai.onnxruntime.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.media.AudioDeviceInfo;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.provider.Settings;
import android.util.Log;
import android.util.TypedValue;
import android.view.Display;
import android.view.WindowManager;
import androidx.media3.session.MediaLibraryService;
import com.auvalys.music.MainActivity;
import defpackage.ad7;
import defpackage.ad8;
import defpackage.aj0;
import defpackage.ao9;
import defpackage.ap8;
import defpackage.aw9;
import defpackage.ba4;
import defpackage.bi1;
import defpackage.bm3;
import defpackage.bq;
import defpackage.bv1;
import defpackage.cg6;
import defpackage.cj4;
import defpackage.ck1;
import defpackage.cx1;
import defpackage.d78;
import defpackage.dg6;
import defpackage.dj9;
import defpackage.dq1;
import defpackage.ds1;
import defpackage.du6;
import defpackage.eg6;
import defpackage.ek1;
import defpackage.el2;
import defpackage.eo2;
import defpackage.ev5;
import defpackage.ey7;
import defpackage.fc5;
import defpackage.fg2;
import defpackage.fg6;
import defpackage.fm3;
import defpackage.fv5;
import defpackage.g76;
import defpackage.gb;
import defpackage.ge2;
import defpackage.gg6;
import defpackage.gw1;
import defpackage.h27;
import defpackage.hb1;
import defpackage.hg6;
import defpackage.hr7;
import defpackage.i71;
import defpackage.i81;
import defpackage.ib1;
import defpackage.ic5;
import defpackage.ik2;
import defpackage.ir3;
import defpackage.j27;
import defpackage.jc5;
import defpackage.jd1;
import defpackage.ji6;
import defpackage.jj6;
import defpackage.jx8;
import defpackage.k12;
import defpackage.k75;
import defpackage.ka4;
import defpackage.kc0;
import defpackage.kh1;
import defpackage.kh2;
import defpackage.kk1;
import defpackage.ks5;
import defpackage.ku1;
import defpackage.l36;
import defpackage.lg6;
import defpackage.md5;
import defpackage.mf6;
import defpackage.mu2;
import defpackage.mw1;
import defpackage.my5;
import defpackage.n0;
import defpackage.n72;
import defpackage.n81;
import defpackage.nh6;
import defpackage.nj3;
import defpackage.no8;
import defpackage.nv5;
import defpackage.o50;
import defpackage.oo8;
import defpackage.or;
import defpackage.os3;
import defpackage.pc8;
import defpackage.pf2;
import defpackage.ps3;
import defpackage.px1;
import defpackage.q55;
import defpackage.qb8;
import defpackage.qc8;
import defpackage.qg6;
import defpackage.qi6;
import defpackage.r17;
import defpackage.r24;
import defpackage.r27;
import defpackage.r55;
import defpackage.rg6;
import defpackage.rp8;
import defpackage.rr5;
import defpackage.rt;
import defpackage.s22;
import defpackage.sj8;
import defpackage.sw5;
import defpackage.t47;
import defpackage.tc5;
import defpackage.td8;
import defpackage.te5;
import defpackage.tg7;
import defpackage.tr8;
import defpackage.tt3;
import defpackage.ty;
import defpackage.ty5;
import defpackage.u02;
import defpackage.ug7;
import defpackage.uk5;
import defpackage.ur8;
import defpackage.ux8;
import defpackage.v62;
import defpackage.vd8;
import defpackage.vp2;
import defpackage.vs4;
import defpackage.w02;
import defpackage.w32;
import defpackage.wc5;
import defpackage.wl5;
import defpackage.wm9;
import defpackage.x36;
import defpackage.xd8;
import defpackage.xf6;
import defpackage.y57;
import defpackage.y76;
import defpackage.yd8;
import defpackage.yf6;
import defpackage.yi8;
import defpackage.yq3;
import defpackage.yr1;
import defpackage.ys5;
import defpackage.yw1;
import defpackage.yy;
import defpackage.zm2;
import defpackage.zp8;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class PlaybackService extends MediaLibraryService {
    public static final /* synthetic */ int T0 = 0;
    public aw9 A0;
    public j27 B0;
    public xf6 C0;
    public mu2 D0;
    public jx8 E0;
    public x36 F0;
    public x36 G0;
    public dq1 H0;
    public fg2 I0;
    public r17 J0;
    public boolean K0;
    public yi8 L0;
    public yi8 M0;
    public yi8 N0;
    public boolean O0;
    public boolean P0;
    public boolean Q0;
    public final hg6 R0;
    public final gg6 S0;
    public final ck1 o0;
    public el2 p0;
    public fg6 q0;
    public jc5 r0;
    public boolean s0;
    public final ArrayList t0;
    public mf6 u0;
    public yr1 v0;
    public l36 w0;
    public ad8 x0;
    public g76 y0;
    public final rg6 z0;

    public PlaybackService() {
        tr8 tr8VarA = ur8.a();
        px1 px1Var = w32.a;
        this.o0 = r55.h(bi1.I(tr8VarA, q55.a.j0));
        this.s0 = true;
        this.t0 = eo2.c();
        this.w0 = l36.X;
        this.z0 = new rg6(this);
        this.R0 = new hg6(this);
        this.S0 = new gg6(this);
    }

    public static final ib1 u(PlaybackService playbackService, int i, int i2, int i3, String str, boolean z) {
        hb1 hb1Var = new hb1(i);
        hb1Var.d = i2;
        hb1Var.f = playbackService.getString(i3);
        ey7 ey7Var = new ey7(str, Bundle.EMPTY);
        w02.z("playerCommands is already set. Only one of sessionCommand and playerCommand should be set.", hb1Var.c == -1);
        hb1Var.b = ey7Var;
        hb1Var.j = null;
        hb1Var.h = z;
        hb1Var.i = new bm3(Arrays.copyOf(new int[]{6}, 1));
        return hb1Var.a();
    }

    public static void y(PlaybackService playbackService, int i) {
        String str;
        boolean z = (i & 1) == 0;
        boolean z2 = (i & 2) == 0;
        ck1 ck1Var = playbackService.o0;
        ek1 ek1Var = null;
        if (z) {
            yi8 yi8Var = playbackService.L0;
            if (yi8Var != null) {
                yi8Var.j(null);
            }
            el2 el2Var = playbackService.p0;
            if (el2Var == null) {
                tt3.N0("exo");
                throw null;
            }
            fc5 fc5VarA = el2Var.a();
            if (fc5VarA != null && (str = fc5VarA.a) != null) {
                playbackService.L0 = rr5.Y(ck1Var, null, null, new vs4(playbackService, str, ek1Var, (byte) 16), 3);
            }
        }
        yi8 yi8Var2 = playbackService.M0;
        if (yi8Var2 != null) {
            yi8Var2.j(null);
        }
        playbackService.M0 = rr5.Y(ck1Var, null, null, new pf2(z2, z, playbackService, ek1Var, (byte) 1), 3);
    }

    public static kk1 z(jc5 jc5Var, md5 md5Var) {
        te5 te5Var = md5Var.a;
        boolean z = te5Var.a.c == Process.myUid();
        tc5 tc5Var = jc5Var.a;
        boolean zI = tc5Var.i(md5Var);
        tc5Var.getClass();
        return z ? kk1.X : zI ? kk1.Y : ((te5Var.a.a.equals("com.android.car.media") || te5Var.a.a.equals("com.android.car.carlauncher")) || te5Var.a.a.equals("com.google.android.projection.gearhead")) ? kk1.Z : kk1.h0;
    }

    public final void A(float f) {
        aw9 aw9Var = this.A0;
        ek1 ek1Var = null;
        if (aw9Var == null) {
            tt3.N0("mixer");
            throw null;
        }
        aw9Var.b = v62.A(f, 0.0f, 1.0f);
        aw9Var.a.a();
        sj8 sj8Var = yf6.i;
        aw9 aw9Var2 = this.A0;
        if (aw9Var2 == null) {
            tt3.N0("mixer");
            throw null;
        }
        Float fValueOf = Float.valueOf(aw9Var2.b);
        sj8Var.getClass();
        sj8Var.n(null, fValueOf);
        yi8 yi8Var = this.N0;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        this.N0 = rr5.Y(this.o0, null, null, new qg6(this, ek1Var, (byte) 1), 3);
    }

    public final boolean B() {
        aj0 aj0Var = y76.D(this).e;
        du6 du6Var = xd8.a;
        return aj0Var.T0(xd8.a) == yd8.k0;
    }

    public final cg6 C() {
        aj0 aj0Var = y76.D(this).e;
        du6 du6Var = xd8.a;
        yd8 yd8Var = (yd8) aj0Var.T0(xd8.a);
        if (yd8Var == yd8.k0) {
            return new cg6(v62.A(((Number) aj0Var.T0(xd8.b)).floatValue(), 0.25f, 2.0f), (float) Math.pow(2.0d, v62.B(((Number) aj0Var.T0(xd8.c)).intValue(), -12, 12) / 12.0d));
        }
        float f = yd8Var.X;
        return new cg6(f, f);
    }

    @Override // androidx.media3.session.MediaLibraryService, androidx.media3.session.MediaSessionService
    public final jc5 l(md5 md5Var) {
        return this.r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0439  */
    /* JADX WARN: Type inference failed for: r6v20, types: [double[]] */
    /* JADX WARN: Type inference failed for: r6v5, types: [tg7] */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // androidx.media3.session.MediaSessionService, android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate() {
        kc0 ds1Var;
        AudioManager audioManager;
        ?? tg7Var;
        int iNextInt;
        double d;
        super.onCreate();
        bq bqVarD = y76.D(this);
        fv5.a.c(this);
        kh2.e(this, bqVarD);
        vd8.b(bqVarD);
        byte b = 8;
        if (wl5.c == null) {
            File file = new File(getFilesDir(), "song_mood.tsv");
            wl5.c = file;
            wl5.a.execute(new zm2(file, b));
        }
        byte b2 = 2;
        ek1 ek1Var = null;
        if (uk5.e == null) {
            File file2 = new File(getFilesDir(), "mix_graph.tsv");
            uk5.e = file2;
            ck1 ck1Var = bqVarD.b;
            px1 px1Var = w32.a;
            rr5.Y(ck1Var, mw1.Z, null, new o50(this, file2, bqVarD, (ek1) null), 2);
        }
        r24 r24Var = new r24((byte) 27);
        synchronized (this.Y) {
            this.l0 = r24Var;
        }
        ev5 ev5Var = new ev5(this, (byte) 2);
        ev5Var.i0 = "playback";
        ev5Var.X = R.string.playback_channel_name;
        byte b3 = 1;
        w02.L(!ev5Var.Y);
        yw1 yw1Var = new yw1(ev5Var);
        ev5Var.Y = true;
        yw1Var.f = R.drawable.ic_notification;
        ao9.P(this.Z, new vp2((Object) this, (Object) yw1Var, (byte) 24));
        this.I0 = new fg2(this);
        eg6 eg6Var = new eg6(this, b2);
        aw9 aw9Var = new aw9(eg6Var);
        this.A0 = aw9Var;
        aw9Var.b = v62.A(1.0f, 0.0f, 1.0f);
        eg6Var.a();
        sj8 sj8Var = yf6.i;
        aw9 aw9Var2 = this.A0;
        if (aw9Var2 == null) {
            tt3.N0("mixer");
            throw null;
        }
        Float fValueOf = Float.valueOf(aw9Var2.b);
        sj8Var.getClass();
        sj8Var.n(null, fValueOf);
        this.s0 = B();
        this.p0 = s(true);
        j27 j27Var = new j27(this, bqVarD, this.o0, new eg6(this, (byte) 4));
        this.B0 = j27Var;
        this.C0 = new xf6(this, bqVarD, this.o0, new eg6(this, (byte) 5), j27Var);
        aj0 aj0Var = bqVarD.e;
        ck1 ck1Var2 = this.o0;
        byte b4 = 6;
        eg6 eg6Var2 = new eg6(this, b4);
        aw9 aw9Var3 = this.A0;
        if (aw9Var3 == null) {
            tt3.N0("mixer");
            throw null;
        }
        this.D0 = new mu2(this, aj0Var, ck1Var2, eg6Var2, aw9Var3);
        aj0 aj0Var2 = bqVarD.e;
        eg6 eg6Var3 = new eg6(this, (byte) 7);
        aw9 aw9Var4 = this.A0;
        if (aw9Var4 == null) {
            tt3.N0("mixer");
            throw null;
        }
        this.E0 = new jx8(this, aj0Var2, eg6Var3, aw9Var4);
        this.F0 = new x36(this, bqVarD.e, new eg6(this, b), new eg6(this, (byte) 9));
        aj0 aj0Var3 = bqVarD.e;
        ck1 ck1Var3 = this.o0;
        byte b5 = 10;
        eg6 eg6Var4 = new eg6(this, b5);
        aw9 aw9Var5 = this.A0;
        if (aw9Var5 == null) {
            tt3.N0("mixer");
            throw null;
        }
        this.G0 = new x36(aj0Var3, ck1Var3, eg6Var4, aw9Var5);
        aj0 aj0Var4 = bqVarD.e;
        ck1 ck1Var4 = this.o0;
        eg6 eg6Var5 = new eg6(this, (byte) 0);
        eg6 eg6Var6 = new eg6(this, b3);
        aw9 aw9Var6 = this.A0;
        if (aw9Var6 == null) {
            tt3.N0("mixer");
            throw null;
        }
        this.H0 = new dq1(aj0Var4, ck1Var4, eg6Var5, eg6Var6, aw9Var6, new eg6(this, (byte) 3));
        this.Q0 = true;
        this.J0 = new r17(this, bqVarD, this.o0);
        el2 el2Var = this.p0;
        if (el2Var == null) {
            tt3.N0("exo");
            throw null;
        }
        r(el2Var);
        el2 el2Var2 = this.p0;
        if (el2Var2 == null) {
            tt3.N0("exo");
            throw null;
        }
        this.q0 = new fg6(this, el2Var2);
        PendingIntent activity = PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) MainActivity.class).addFlags(536870912), 201326592);
        fg6 fg6Var = this.q0;
        if (fg6Var == null) {
            tt3.N0("sessionPlayer");
            throw null;
        }
        ic5 ic5Var = new ic5(this, fg6Var, this.S0);
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            w02.A(activity.isActivity());
        }
        activity.getClass();
        ic5Var.e = activity;
        ic5Var.h = new yq3(new i71(this), b);
        ic5Var.k = fm3.k(t());
        w02.L(!ic5Var.o);
        ic5Var.o = true;
        Context context = ic5Var.a;
        Object obj = jc5.b;
        int iIntValue = ((Integer) tc5.K.get()).intValue();
        if (i < 27) {
            iIntValue = Math.max(iIntValue, (int) TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()));
        }
        kc0 kc0Var = ic5Var.h;
        if (kc0Var == null) {
            ev5 ev5Var2 = new ev5(context, (byte) 1);
            ev5Var2.X = iIntValue;
            ev5Var2.Y = true;
            ds1Var = new ds1(ev5Var2);
            ic5Var.h = ds1Var;
        } else {
            kc0 jd1Var = new jd1(kc0Var, iIntValue, b5);
            ic5Var.h = jd1Var;
            ds1Var = jd1Var;
        }
        if (i == 29) {
            AtomicReference atomicReference = ic5.p;
            bm3 bm3Var = (bm3) atomicReference.get();
            if (bm3Var == null) {
                Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                int i2 = point2.y;
                int i3 = point2.x;
                Point point3 = new Point(i2 - (i3 - point.x), i3 - (i2 - point.y));
                bm3Var = new bm3(new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)});
                atomicReference.set(bm3Var);
            }
            kc0 ka4Var = new ka4(ds1Var, bm3Var, (byte) 18);
            ic5Var.h = ka4Var;
            ds1Var = ka4Var;
        }
        ic5Var.h = new yq3(ds1Var, b);
        this.r0 = new jc5(ic5Var.a, ic5Var.c, ic5Var.b, ic5Var.e, ic5Var.j, ic5Var.k, ic5Var.l, ic5Var.d, ic5Var.f, ic5Var.g, ic5Var.h, ic5Var.i, ic5Var.m, ic5Var.n);
        sj8 sj8Var2 = yf6.u;
        Boolean bool = Boolean.TRUE;
        sj8Var2.getClass();
        sj8Var2.n(null, bool);
        yf6.z = new cj4(this);
        aj0 aj0Var5 = y76.D(this).e;
        ck1 ck1Var5 = this.o0;
        rr5.Y(ck1Var5, null, null, new lg6(aj0Var5, this, ek1Var, (byte) 0), 3);
        byte b6 = 1;
        rr5.Y(ck1Var5, null, null, new lg6(aj0Var5, this, ek1Var, b6), 3);
        rr5.Y(ck1Var5, null, null, new lg6(aj0Var5, this, ek1Var, (byte) 2), 3);
        rr5.Y(ck1Var5, null, null, new lg6(aj0Var5, this, ek1Var, (byte) 3), 3);
        rr5.Y(ck1Var5, null, null, new or(aj0Var5, ek1Var, b6), 3);
        ad7 ad7Var = new ad7();
        ad7Var.X = y76.D(this).g.d();
        rr5.Y(ck1Var5, null, null, new ys5(aj0Var5, this, ad7Var, ek1Var, (byte) 7), 3);
        rr5.Y(ck1Var5, null, null, new lg6(aj0Var5, this, ek1Var, (byte) 4), 3);
        rr5.Y(ck1Var5, null, null, new vs4(this, ad7Var, ek1Var, (byte) 15), 3);
        rr5.Y(ck1Var5, null, null, new qg6(this, ek1Var, (byte) 0), 3);
        j27 j27Var2 = this.B0;
        if (j27Var2 == null) {
            tt3.N0("queue");
            throw null;
        }
        if (((Boolean) j27Var2.e.T0(dg6.o)).booleanValue()) {
            File file3 = (File) j27Var2.f.X;
            long jCurrentTimeMillis = System.currentTimeMillis();
            File[] fileArrListFiles = file3.listFiles();
            if (fileArrListFiles != null) {
                for (File file4 : fileArrListFiles) {
                    String name = file4.getName();
                    name.getClass();
                    if (zp8.F(name, ".tmp", false) && jCurrentTimeMillis - file4.lastModified() > 60000) {
                        file4.delete();
                    }
                }
            }
            j27Var2.o = rr5.Y(j27Var2.c, null, null, new h27(j27Var2, ek1Var, (byte) 0), 3);
        }
        jx8 jx8Var = this.E0;
        if (jx8Var == null) {
            tt3.N0("systemVolume");
            throw null;
        }
        int i4 = jx8Var.g;
        if (Build.VERSION.SDK_INT >= 28 && (audioManager = jx8Var.e) != null) {
            int i5 = i4 + 1;
            try {
                tg7Var = new double[i5];
                for (int i6 = 0; i6 < i5; i6++) {
                    tg7Var[i6] = audioManager.getStreamVolumeDb(jx8Var.f, i6, 2);
                }
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            double[] dArr = tg7Var;
            if (dArr instanceof tg7) {
                dArr = null;
            }
            double[] dArr2 = dArr;
            if (dArr2 != null) {
                Iterable ps3Var = new ps3(1, i4, 1);
                if ((ps3Var instanceof Collection) && ((Collection) ps3Var).isEmpty()) {
                    d = dArr2[i4];
                    if (d > dArr2[1]) {
                    }
                } else {
                    Iterator it = ps3Var.iterator();
                    do {
                        os3 os3Var = (os3) it;
                        if (os3Var.Z) {
                            iNextInt = os3Var.nextInt();
                            if (Math.abs(dArr2[iNextInt]) <= Double.MAX_VALUE) {
                            }
                        } else {
                            d = dArr2[i4];
                            if (d > dArr2[1]) {
                                double[] dArr3 = new double[i5];
                                for (int i7 = 0; i7 < i5; i7++) {
                                    dArr3[i7] = dArr2[i7] - d;
                                }
                                jx8Var.h = dArr3;
                            }
                        }
                    } while (dArr2[iNextInt] >= dArr2[iNextInt - 1] - 0.01d);
                }
            }
        }
        try {
            jx8Var.a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, jx8Var.k);
        } catch (Throwable unused) {
        }
        jx8Var.b(jx8Var.a() / i4, false);
        x36 x36Var = this.F0;
        if (x36Var == null) {
            tt3.N0("outputs");
            throw null;
        }
        try {
            AudioManager audioManager2 = (AudioManager) x36Var.e;
            if (audioManager2 != null) {
                audioManager2.registerAudioDeviceCallback((yy) x36Var.f, new Handler(Looper.getMainLooper()));
            }
        } catch (Throwable unused2) {
        }
        x36Var.b();
        dq1 dq1Var = this.H0;
        if (dq1Var == null) {
            tt3.N0("crossfader");
            throw null;
        }
        yi8 yi8Var = dq1Var.i;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        dq1Var.i = rr5.Y(dq1Var.b, null, null, new kh1(dq1Var, ek1Var, b4), 3);
        rr5.Y(this.o0, null, null, new nj3(this, null), 3);
    }

    @Override // androidx.media3.session.MediaSessionService, android.app.Service
    public final void onDestroy() {
        r17 r17Var;
        mu2 mu2Var;
        x36 x36Var;
        jx8 jx8Var;
        dq1 dq1Var;
        fg2 fg2Var;
        j27 j27Var;
        try {
            j27Var = this.B0;
        } catch (Throwable unused) {
        }
        if (j27Var == null) {
            tt3.N0("queue");
            throw null;
        }
        j27Var.p(true);
        try {
            fg2Var = this.I0;
        } catch (Throwable unused2) {
        }
        if (fg2Var == null) {
            tt3.N0("episodes");
            throw null;
        }
        el2 el2Var = this.p0;
        if (el2Var == null) {
            tt3.N0("exo");
            throw null;
        }
        fc5 fc5VarA = el2Var.a();
        el2 el2Var2 = this.p0;
        if (el2Var2 == null) {
            tt3.N0("exo");
            throw null;
        }
        long jK0 = el2Var2.K0();
        mf6 mf6Var = this.u0;
        fg2Var.d(fc5VarA, jK0, mf6Var != null ? mf6Var.c() : 0L);
        mf6 mf6Var2 = this.u0;
        if (mf6Var2 != null) {
            mf6Var2.b();
        }
        ArrayList arrayList = this.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            try {
                ((qi6) obj).a();
            } catch (Throwable unused3) {
            }
        }
        sj8 sj8Var = yf6.a;
        yf6.z = null;
        try {
            dq1Var = this.H0;
        } catch (Throwable unused4) {
        }
        if (dq1Var == null) {
            tt3.N0("crossfader");
            throw null;
        }
        yi8 yi8Var = dq1Var.i;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        dq1Var.b();
        el2 el2Var3 = dq1Var.h;
        if (el2Var3 != null) {
            el2Var3.i1();
        }
        dq1Var.h = null;
        try {
            jx8Var = this.E0;
        } catch (Throwable unused5) {
        }
        if (jx8Var == null) {
            tt3.N0("systemVolume");
            throw null;
        }
        jx8Var.a.getContentResolver().unregisterContentObserver(jx8Var.k);
        try {
            x36Var = this.F0;
        } catch (Throwable unused6) {
        }
        if (x36Var == null) {
            tt3.N0("outputs");
            throw null;
        }
        AudioManager audioManager = (AudioManager) x36Var.e;
        if (audioManager != null) {
            audioManager.unregisterAudioDeviceCallback((yy) x36Var.f);
        }
        try {
            mu2Var = this.D0;
        } catch (Throwable unused7) {
        }
        if (mu2Var == null) {
            tt3.N0("focus");
            throw null;
        }
        mu2Var.b = false;
        mu2Var.c();
        if (mu2Var.a) {
            try {
                AudioManager audioManager2 = (AudioManager) mu2Var.g;
                if (audioManager2 != null) {
                    audioManager2.abandonAudioFocusRequest((AudioFocusRequest) mu2Var.j);
                }
            } catch (Throwable unused8) {
            }
        }
        mu2Var.a = false;
        sj8 sj8Var2 = yf6.u;
        Boolean bool = Boolean.FALSE;
        sj8Var2.getClass();
        sj8Var2.n(null, bool);
        try {
            r17Var = this.J0;
        } catch (Throwable unused9) {
        }
        if (r17Var == null) {
            tt3.N0("quality");
            throw null;
        }
        r17Var.d++;
        r17Var.e = null;
        yf6.o.m(null);
        r55.B(this.o0, null);
        jc5 jc5Var = this.r0;
        if (jc5Var != null) {
            try {
                synchronized (jc5.b) {
                    jc5.c.remove(jc5Var.a.i);
                }
                jc5Var.a.A();
            } catch (Exception unused10) {
            }
        }
        this.r0 = null;
        el2 el2Var4 = this.p0;
        if (el2Var4 == null) {
            tt3.N0("exo");
            throw null;
        }
        el2Var4.i1();
        super.onDestroy();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a3  */
    @Override // androidx.media3.session.MediaSessionService, android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int onStartCommand(Intent intent, int i, int i2) {
        Object tg7Var;
        String stringExtra;
        if (tt3.o0(intent != null ? intent.getAction() : null, "com.auvalys.music.action.PLAY_ALARM")) {
            try {
                NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
                if (notificationManager.getNotificationChannel("playback") == null) {
                    notificationManager.createNotificationChannel(new NotificationChannel("playback", getString(R.string.playback_channel_name), 2));
                }
                sw5 sw5Var = new sw5(this, "playback");
                sw5Var.u.icon = R.drawable.ic_notification;
                sw5Var.e = sw5.c(getString(R.string.app_name));
                sw5Var.f = sw5.c(getString(R.string.playback_alarm_starting));
                sw5Var.d(2, true);
                sw5Var.v = true;
                Notification notificationB = sw5Var.b();
                notificationB.getClass();
                if (Build.VERSION.SDK_INT >= 29) {
                    startForeground(4711, notificationB, 2);
                } else {
                    startForeground(4711, notificationB);
                }
                this.P0 = true;
                tg7Var = dj9.a;
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            Throwable thA = ug7.a(tg7Var);
            if (thA != null) {
                Log.w("AuvalysPlayback", "fallback foreground refused", thA);
            }
            if (intent == null) {
                stringExtra = null;
                if (stringExtra != null) {
                    boolean booleanExtra = false;
                    if (intent != null) {
                        try {
                            try {
                                booleanExtra = intent.getBooleanExtra("random", false);
                            } catch (Exception unused) {
                                s22.y(intent);
                            }
                        } catch (Exception unused2) {
                        }
                    }
                    rr5.Y(this.o0, null, null, new ba4(this, booleanExtra, stringExtra, null), 3);
                }
            } else {
                try {
                    try {
                        stringExtra = intent.getStringExtra("playlist_id");
                    } catch (Exception unused3) {
                        intent.replaceExtras((Bundle) null).getClass();
                    }
                } catch (Exception unused4) {
                }
                if (stringExtra != null) {
                }
            }
        } else {
            try {
                super.onStartCommand(intent, i, i2);
                return 1;
            } catch (Exception e) {
                Log.w("AuvalysPlayback", "start command failed", e);
                el2 el2Var = this.p0;
                if (el2Var == null) {
                    tt3.N0("exo");
                    throw null;
                }
                if (el2Var.O0() == 0) {
                    stopSelf();
                }
            }
        }
        return 2;
    }

    @Override // androidx.media3.session.MediaSessionService, android.app.Service
    public final void onTaskRemoved(Intent intent) {
        aj0 aj0Var = y76.D(this).e;
        du6 du6Var = dg6.a;
        if (((Boolean) aj0Var.T0(dg6.B)).booleanValue()) {
            j27 j27Var = this.B0;
            if (j27Var == null) {
                tt3.N0("queue");
                throw null;
            }
            j27Var.p(true);
            n();
            return;
        }
        el2 el2Var = this.p0;
        if (el2Var == null) {
            tt3.N0("exo");
            throw null;
        }
        if (el2Var.s()) {
            el2 el2Var2 = this.p0;
            if (el2Var2 == null) {
                tt3.N0("exo");
                throw null;
            }
            if (el2Var2.O0() != 0) {
                return;
            }
        }
        stopSelf();
    }

    @Override // androidx.media3.session.MediaLibraryService
    /* renamed from: q */
    public final jc5 l(md5 md5Var) {
        return this.r0;
    }

    public final void r(el2 el2Var) {
        el2Var.x(this.R0);
        ku1 ku1Var = el2Var.s;
        rg6 rg6Var = this.z0;
        rg6Var.getClass();
        ku1Var.getClass();
        ku1Var.j0.a(rg6Var);
        this.u0 = new mf6(el2Var, y76.D(this), this.o0);
        ArrayList arrayList = this.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            try {
                ((qi6) obj).c(this, y76.D(this), el2Var);
            } catch (Throwable unused) {
            }
        }
        sj8 sj8Var = yf6.r;
        el2Var.B1();
        Integer num = (Integer) el2Var.C.c();
        num.getClass();
        sj8Var.getClass();
        sj8Var.n(null, num);
    }

    public final el2 s(boolean z) {
        Object tg7Var;
        Object tg7Var2;
        List list = ge2.X;
        td8 td8Var = new td8();
        k12 k12Var = new k12((byte) 1);
        if (z) {
            ArrayList arrayList = this.t0;
            List arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                qi6 qi6Var = (qi6) arrayList.get(i);
                try {
                    y76.D(this);
                    qi6Var.getClass();
                    tg7Var2 = list;
                } catch (Throwable th) {
                    tg7Var2 = new tg7(th);
                }
                if (tg7Var2 instanceof tg7) {
                    tg7Var2 = list;
                }
                n81.v0(arrayList2, (Iterable) tg7Var2);
                i = i2;
            }
            list = arrayList2;
        }
        yr1 yr1Var = this.v0;
        if (yr1Var == null) {
            bq bqVarD = y76.D(this);
            Context applicationContext = getApplicationContext();
            gw1 gw1Var = new gw1(new ty5(bqVarD.c));
            qb8 qb8Var = qb8.a;
            applicationContext.getClass();
            Context applicationContext2 = applicationContext.getApplicationContext();
            applicationContext2.getClass();
            qb8.i(applicationContext2);
            Object bv1Var = new bv1(new bv1(applicationContext2, gw1Var), new nv5(applicationContext, bqVarD, (byte) 4));
            ArrayList arrayList3 = this.t0;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                int i4 = i3 + 1;
                try {
                    tg7Var = ((qi6) arrayList3.get(i3)).b(this, y76.D(this), (yr1) bv1Var);
                } catch (Throwable th2) {
                    tg7Var = new tg7(th2);
                }
                if (!(tg7Var instanceof tg7)) {
                    bv1Var = tg7Var;
                }
                i3 = i4;
            }
            yr1Var = (yr1) bv1Var;
            this.v0 = yr1Var;
        }
        cx1 cx1Var = new cx1(yr1Var);
        cx1Var.g(new qc8(y76.D(this).g));
        ux8 ux8Var = new ux8(cx1Var, k12Var);
        l36 l36Var = (l36) y76.D(this).e.T0(dg6.I);
        ad8 ad8Var = new ad8(this, td8Var, list, k12Var, this.s0, l36Var);
        ik2 ik2Var = new ik2(this, ad8Var);
        ik2Var.c(ux8Var);
        ik2Var.b(new pc8());
        ty tyVar = new ty(2, 0, 1, 1, 0, false, true);
        w02.L(!ik2Var.D);
        ik2Var.k = tyVar;
        w02.L(!ik2Var.D);
        ik2Var.n = z;
        int i5 = z ? 2 : 0;
        w02.L(!ik2Var.D);
        ik2Var.l = i5;
        ik2Var.m = true;
        w02.L(!ik2Var.D);
        ik2Var.s = (short) 5000;
        w02.L(!ik2Var.D);
        ik2Var.t = (short) 5000;
        w02.L(!ik2Var.D);
        ik2Var.C = false;
        el2 el2VarA = ik2Var.a();
        el2VarA.r1(new t47(new int[0], y57.X));
        el2VarA.b(C());
        AudioDeviceInfo audioDeviceInfo = k75.B;
        if (audioDeviceInfo != null) {
            try {
                el2VarA.B1();
                el2VarA.o1(1, 12, audioDeviceInfo);
            } catch (Throwable unused) {
            }
        }
        if (z) {
            this.w0 = l36Var;
            this.x0 = ad8Var;
            this.y0 = null;
            el2VarA.s1(((Boolean) y76.D(this).e.T0(xd8.g)).booleanValue());
            aw9 aw9Var = this.A0;
            if (aw9Var == null) {
                tt3.N0("mixer");
                throw null;
            }
            el2VarA.f(aw9Var.b * aw9Var.c * aw9Var.d * aw9Var.e);
        }
        return el2VarA;
    }

    public final List t() {
        Object tg7Var;
        Object tg7Var2;
        Object tg7Var3;
        el2 el2Var;
        el2 el2Var2;
        el2 el2Var3;
        try {
            el2Var3 = this.p0;
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (el2Var3 == null) {
            tt3.N0("exo");
            throw null;
        }
        tg7Var = Boolean.valueOf(el2Var3.a() != null);
        Object obj = Boolean.FALSE;
        if (tg7Var instanceof tg7) {
            tg7Var = obj;
        }
        boolean zBooleanValue = ((Boolean) tg7Var).booleanValue();
        try {
            el2Var2 = this.p0;
        } catch (Throwable th2) {
            tg7Var2 = new tg7(th2);
        }
        if (el2Var2 == null) {
            tt3.N0("exo");
            throw null;
        }
        el2Var2.B1();
        tg7Var2 = Boolean.valueOf(el2Var2.I);
        Object obj2 = Boolean.FALSE;
        if (tg7Var2 instanceof tg7) {
            tg7Var2 = obj2;
        }
        boolean zBooleanValue2 = ((Boolean) tg7Var2).booleanValue();
        try {
            el2Var = this.p0;
        } catch (Throwable th3) {
            tg7Var3 = new tg7(th3);
        }
        if (el2Var == null) {
            tt3.N0("exo");
            throw null;
        }
        el2Var.B1();
        tg7Var3 = Integer.valueOf(el2Var.H);
        if (tg7Var3 instanceof tg7) {
            tg7Var3 = 0;
        }
        int iIntValue = ((Number) tg7Var3).intValue();
        ib1 ib1VarU = u(this, zBooleanValue2 ? 57411 : 1040452, zBooleanValue2 ? R.drawable.playback_ic_shuffle_on : R.drawable.playback_ic_shuffle, zBooleanValue2 ? R.string.playback_button_shuffle_off : R.string.playback_button_shuffle_on, "auvalys.TOGGLE_SHUFFLE", true);
        boolean z = this.K0;
        return r55.Z(ib1VarU, u(this, z ? 1042557 : 59517, z ? R.drawable.playback_ic_heart_filled : R.drawable.playback_ic_heart, z ? R.string.playback_button_unlike : R.string.playback_button_like, "auvalys.TOGGLE_LIKE", zBooleanValue), u(this, iIntValue != 1 ? iIntValue != 2 ? 1040448 : 57408 : 57409, iIntValue != 1 ? iIntValue != 2 ? R.drawable.playback_ic_repeat_off : R.drawable.playback_ic_repeat : R.drawable.playback_ic_repeat_one, iIntValue != 1 ? iIntValue != 2 ? R.string.playback_button_repeat_off : R.string.playback_button_repeat_all : R.string.playback_button_repeat_one, "auvalys.CYCLE_REPEAT", true), u(this, 58654, R.drawable.playback_ic_radio, R.string.playback_button_radio, "auvalys.RADIO_CURRENT", zBooleanValue));
    }

    public final void v() {
        List listS0;
        String string;
        String strA;
        String string2;
        HashSet hashSet = new HashSet();
        el2 el2Var = this.p0;
        ek1 ek1Var = null;
        if (el2Var == null) {
            tt3.N0("exo");
            throw null;
        }
        Integer numValueOf = Integer.valueOf(el2Var.m0());
        el2 el2Var2 = this.p0;
        if (el2Var2 == null) {
            tt3.N0("exo");
            throw null;
        }
        Iterator it = r55.Z(numValueOf, Integer.valueOf(el2Var2.b1())).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (iIntValue != -1 && iIntValue >= 0) {
                el2 el2Var3 = this.p0;
                if (el2Var3 == null) {
                    tt3.N0("exo");
                    throw null;
                }
                if (iIntValue >= el2Var3.O0()) {
                    continue;
                } else {
                    el2 el2Var4 = this.p0;
                    if (el2Var4 == null) {
                        tt3.N0("exo");
                        throw null;
                    }
                    fc5 fc5VarM0 = el2Var4.M0(iIntValue);
                    fc5VarM0.getClass();
                    String str = fc5VarM0.a;
                    hashSet.add(str);
                    wc5 wc5Var = fc5VarM0.d;
                    wc5Var.getClass();
                    Bundle bundle = wc5Var.J;
                    if (bundle == null || (string2 = bundle.getString("artist_names")) == null) {
                        CharSequence charSequence = wc5Var.b;
                        listS0 = (charSequence == null || (string = charSequence.toString()) == null) ? null : rp8.s0(string, new String[]{", "}, 6);
                        if (listS0 == null) {
                            listS0 = ge2.X;
                        }
                    } else {
                        listS0 = rp8.r0(string2, new char[]{31});
                    }
                    ap8 ap8Var = y76.D(this).g;
                    str.getClass();
                    CharSequence charSequence2 = wc5Var.a;
                    String string3 = charSequence2 != null ? charSequence2.toString() : null;
                    if (string3 == null) {
                        string3 = "";
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listS0) {
                        if (!rp8.e0((String) obj)) {
                            arrayList.add(obj);
                        }
                    }
                    Integer numA = n72.A(fc5VarM0);
                    ap8Var.getClass();
                    ConcurrentHashMap concurrentHashMap = ap8Var.h;
                    if (concurrentHashMap.size() > 2000) {
                        concurrentHashMap.clear();
                    }
                    concurrentHashMap.put(str, new oo8(numA, string3, arrayList));
                    if (!rp8.e0(string3) && ap8Var.j.get(str) == null && !ap8Var.n.containsKey(str) && !ap8Var.k(str) && ((Boolean) ap8Var.c.T0(dg6.K)).booleanValue() && (strA = hr7.a.a()) != null) {
                        rr5.Y(ap8Var.i, null, null, new ji6((Object) ap8Var, (Object) str, (Object) strA, ek1Var, (byte) 14), 3);
                    }
                }
            }
        }
        ap8 ap8Var2 = y76.D(this).g;
        ap8Var2.getClass();
        ConcurrentHashMap concurrentHashMap2 = ap8Var2.f;
        for (Map.Entry entry : concurrentHashMap2.entrySet()) {
            String str2 = (String) entry.getKey();
            no8 no8Var = (no8) entry.getValue();
            if (!hashSet.contains(str2) && no8Var.a.d()) {
                no8Var.a.j(null);
                concurrentHashMap2.remove(str2, no8Var);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final Bundle w(String str, Bundle bundle) {
        String str2;
        String string;
        int size;
        double d;
        boolean z;
        wm9 wm9Var = wm9.i0;
        ks5 ks5Var = ks5.Z;
        Collection collection = ge2.X;
        long j = bundle.getLong("ticket", 0L);
        boolean z2 = false;
        switch (str.hashCode()) {
            case -1932014701:
                if (str.equals("auvalys.SLEEP_START")) {
                    x36 x36Var = this.G0;
                    if (x36Var != null) {
                        x36Var.c(bundle.getInt("minutes", ((Number) y76.D(this).e.T0(dg6.n)).intValue()));
                        return null;
                    }
                    tt3.N0("sleep");
                    throw null;
                }
                return null;
            case -1908592204:
                if (str.equals("auvalys.ACCEPT_SUGGESTION")) {
                    j27 j27Var = this.B0;
                    if (j27Var != null) {
                        j27Var.a(bundle.getInt("index", -1), bundle.getBoolean("next"));
                        return null;
                    }
                    tt3.N0("queue");
                    throw null;
                }
                return null;
            case -1872627222:
                if (str.equals("auvalys.MOVE_PLAY_ORDER")) {
                    j27 j27Var2 = this.B0;
                    if (j27Var2 != null) {
                        j27Var2.g(bundle.getInt("from"), bundle.getInt("to"));
                        return null;
                    }
                    tt3.N0("queue");
                    throw null;
                }
                return null;
            case -1530823393:
                if (str.equals("auvalys.APP_VOLUME")) {
                    aw9 aw9Var = this.A0;
                    if (aw9Var != null) {
                        A(bundle.getFloat("value", aw9Var.b));
                        return null;
                    }
                    tt3.N0("mixer");
                    throw null;
                }
                return null;
            case -1336881737:
                if (str.equals("auvalys.STOP_CLEAR")) {
                    dq1 dq1Var = this.H0;
                    if (dq1Var == null) {
                        tt3.N0("crossfader");
                        throw null;
                    }
                    dq1Var.b();
                    j27 j27Var3 = this.B0;
                    if (j27Var3 == null) {
                        tt3.N0("queue");
                        throw null;
                    }
                    j27Var3.h();
                    el2 el2Var = (el2) j27Var3.d.a();
                    el2Var.stop();
                    el2Var.t();
                    sj8 sj8Var = yf6.g;
                    sj8Var.getClass();
                    sj8Var.n(null, collection);
                    j27Var3.k = null;
                    j27Var3.r();
                    return null;
                }
                return null;
            case -1204390146:
                if (str.equals("auvalys.RADIO_ITEM")) {
                    Object objRemove = yf6.v.remove(Long.valueOf(j));
                    if (objRemove == null) {
                        objRemove = null;
                    }
                    fc5 fc5Var = (fc5) objRemove;
                    if (fc5Var != null) {
                        yf6.x.i(wm9Var);
                        j27 j27Var4 = this.B0;
                        if (j27Var4 != null) {
                            j27Var4.t(fc5Var);
                            return null;
                        }
                        tt3.N0("queue");
                        throw null;
                    }
                }
                return null;
            case -964266035:
                if (str.equals("auvalys.SET_QUEUE")) {
                    Object objRemove2 = yf6.v.remove(Long.valueOf(j));
                    if (objRemove2 == null) {
                        objRemove2 = null;
                    }
                    r27 r27Var = (r27) objRemove2;
                    if (r27Var != null) {
                        yf6.x.i(wm9Var);
                        xf6 xf6Var = this.C0;
                        if (xf6Var == null) {
                            tt3.N0("guard");
                            throw null;
                        }
                        xf6Var.d();
                        dq1 dq1Var2 = this.H0;
                        if (dq1Var2 == null) {
                            tt3.N0("crossfader");
                            throw null;
                        }
                        dq1Var2.b();
                        j27 j27Var5 = this.B0;
                        if (j27Var5 != null) {
                            j27Var5.s(r27Var);
                            return null;
                        }
                        tt3.N0("queue");
                        throw null;
                    }
                }
                return null;
            case -930320523:
                if (str.equals("auvalys.TOGGLE_SHUFFLE")) {
                    el2 el2Var2 = this.p0;
                    if (el2Var2 == null) {
                        tt3.N0("exo");
                        throw null;
                    }
                    el2Var2.B1();
                    el2Var2.u(!el2Var2.I);
                    return null;
                }
                return null;
            case -826145925:
                if (str.equals("auvalys.CYCLE_REPEAT")) {
                    el2 el2Var3 = this.p0;
                    if (el2Var3 == null) {
                        tt3.N0("exo");
                        throw null;
                    }
                    el2Var3.B1();
                    int i = el2Var3.H;
                    el2Var3.n0(i != 0 ? i != 2 ? 0 : 1 : 2);
                    return null;
                }
                return null;
            case -819250802:
                if (str.equals("auvalys.RADIO_CURRENT")) {
                    el2 el2Var4 = this.p0;
                    if (el2Var4 == null) {
                        tt3.N0("exo");
                        throw null;
                    }
                    fc5 fc5VarA = el2Var4.a();
                    if (fc5VarA != null) {
                        sj8 sj8Var2 = yf6.a;
                        yf6.x.i(wm9Var);
                        j27 j27Var6 = this.B0;
                        if (j27Var6 != null) {
                            j27Var6.t(fc5VarA);
                            return null;
                        }
                        tt3.N0("queue");
                        throw null;
                    }
                }
                return null;
            case -772731871:
                if (str.equals("auvalys.RETRY")) {
                    xf6 xf6Var2 = this.C0;
                    if (xf6Var2 == null) {
                        tt3.N0("guard");
                        throw null;
                    }
                    xf6Var2.f();
                    el2 el2Var5 = (el2) xf6Var2.d.a();
                    fc5 fc5VarA2 = el2Var5.a();
                    if (fc5VarA2 != null && (str2 = fc5VarA2.a) != null) {
                        ap8 ap8Var = xf6Var2.b.g;
                        Set set = ap8.p;
                        ap8Var.g(str2, false);
                    }
                    el2Var5.c();
                    el2Var5.V(true);
                    return null;
                }
                return null;
            case -635473526:
                if (str.equals("auvalys.SLEEP_END_OF_SONG")) {
                    x36 x36Var2 = this.G0;
                    if (x36Var2 != null) {
                        x36Var2.d(false);
                        return null;
                    }
                    tt3.N0("sleep");
                    throw null;
                }
                return null;
            case -238154423:
                if (str.equals("auvalys.SLEEP_CANCEL")) {
                    x36 x36Var3 = this.G0;
                    if (x36Var3 == null) {
                        tt3.N0("sleep");
                        throw null;
                    }
                    yi8 yi8Var = (yi8) x36Var3.f;
                    if (yi8Var != null) {
                        yi8Var.j(null);
                    }
                    sj8 sj8Var3 = yf6.a;
                    d78 d78Var = d78.a;
                    sj8Var3.getClass();
                    sj8Var3.n(null, d78Var);
                    x36Var3.a = false;
                    ((aw9) x36Var3.e).a(1.0f);
                    try {
                        ((el2) ((eg6) x36Var3.d).a()).q1(false);
                    } catch (Throwable unused) {
                    }
                }
                return null;
            case -141381509:
                if (str.equals("auvalys.TOGGLE_LIKE")) {
                    el2 el2Var6 = this.p0;
                    if (el2Var6 == null) {
                        tt3.N0("exo");
                        throw null;
                    }
                    fc5 fc5VarA3 = el2Var6.a();
                    if (fc5VarA3 != null) {
                        rr5.Y(this.o0, null, null, new n0(this, fc5VarA3, null), 3);
                        return null;
                    }
                }
                return null;
            case -134013833:
                if (str.equals("auvalys.START_RADIO") && (string = bundle.getString("video_id")) != null) {
                    el2 el2Var7 = this.p0;
                    if (el2Var7 == null) {
                        tt3.N0("exo");
                        throw null;
                    }
                    fc5 fc5VarA4 = el2Var7.a();
                    boolean zO0 = tt3.o0(fc5VarA4 != null ? fc5VarA4.a : null, string);
                    j27 j27Var7 = this.B0;
                    if (zO0) {
                        if (j27Var7 != null) {
                            j27Var7.t(fc5VarA4);
                            return null;
                        }
                        tt3.N0("queue");
                        throw null;
                    }
                    if (j27Var7 == null) {
                        tt3.N0("queue");
                        throw null;
                    }
                    if (!zp8.N(string, "local:", false)) {
                        fc5 fc5VarA5 = ((el2) j27Var7.d.a()).a();
                        if (tt3.o0(fc5VarA5 != null ? fc5VarA5.a : null, string)) {
                            j27Var7.u(string, false, false);
                            return null;
                        }
                    }
                }
                return null;
            case 146323256:
                if (str.equals("auvalys.CLEAR_QUEUE")) {
                    j27 j27Var8 = this.B0;
                    if (j27Var8 == null) {
                        tt3.N0("queue");
                        throw null;
                    }
                    el2 el2Var8 = (el2) j27Var8.d.a();
                    int iM0 = el2Var8.m0();
                    if (iM0 >= 0) {
                        int i2 = iM0 + 1;
                        if (i2 < el2Var8.O0()) {
                            el2Var8.Q(i2, el2Var8.O0());
                        }
                        if (iM0 > 0) {
                            el2Var8.Q(0, iM0);
                        }
                        j27Var8.h();
                        sj8 sj8Var4 = yf6.g;
                        sj8Var4.getClass();
                        sj8Var4.n(null, collection);
                        j27Var8.r();
                        return null;
                    }
                }
                return null;
            case 210602003:
                if (str.equals("auvalys.REMOVE_MANY")) {
                    j27 j27Var9 = this.B0;
                    if (j27Var9 == null) {
                        tt3.N0("queue");
                        throw null;
                    }
                    int[] intArray = bundle.getIntArray("index");
                    Collection collectionF1 = intArray != null ? rt.f1(intArray) : null;
                    if (collectionF1 != null) {
                        collection = collectionF1;
                    }
                    el2 el2Var9 = (el2) j27Var9.d.a();
                    int iM02 = el2Var9.m0();
                    List listS1 = i81.s1(i81.w1(collection));
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listS1) {
                        int iIntValue = ((Number) obj).intValue();
                        if (iIntValue >= 0 && iIntValue < el2Var9.O0() && iIntValue != iM02) {
                            arrayList.add(obj);
                        }
                    }
                    List listK1 = i81.k1(arrayList, ks5Var);
                    Iterator it = listK1.iterator();
                    while (it.hasNext()) {
                        el2Var9.O(((Number) it.next()).intValue());
                    }
                    if (!listK1.isEmpty()) {
                        j27Var9.r();
                    }
                    int size2 = listK1.size();
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("count", size2);
                    return bundle2;
                }
                return null;
            case 474061592:
                if (str.equals("auvalys.UNDO_REMOVE")) {
                    j27 j27Var10 = this.B0;
                    if (j27Var10 == null) {
                        tt3.N0("queue");
                        throw null;
                    }
                    my5 my5Var = j27Var10.l;
                    if (my5Var != null) {
                        j27Var10.l = null;
                        j27Var10.w();
                        el2 el2Var10 = (el2) j27Var10.d.a();
                        int iB = v62.B(my5Var.Y, 0, el2Var10.O0());
                        int i3 = my5Var.Z;
                        if (i3 < 0) {
                            i3 = 0;
                        }
                        u02.s0 = new ir3(i3);
                        try {
                            el2Var10.Z(iB, fm3.n((fc5) my5Var.h0));
                            u02.s0 = null;
                            j27Var10.r();
                            return null;
                        } catch (Throwable th) {
                            u02.s0 = null;
                            throw th;
                        }
                    }
                }
                return null;
            case 620723079:
                if (str.equals("auvalys.REMOVE_PLAYED")) {
                    Bundle bundle3 = new Bundle();
                    j27 j27Var11 = this.B0;
                    if (j27Var11 == null) {
                        tt3.N0("queue");
                        throw null;
                    }
                    el2 el2Var11 = (el2) j27Var11.d.a();
                    List listL = j27Var11.l();
                    int iIndexOf = listL.indexOf(Integer.valueOf(el2Var11.m0()));
                    if (iIndexOf <= 0) {
                        size = 0;
                    } else {
                        List listK12 = i81.k1(i81.m1(listL, iIndexOf), ks5Var);
                        Iterator it2 = listK12.iterator();
                        while (it2.hasNext()) {
                            el2Var11.O(((Number) it2.next()).intValue());
                        }
                        j27Var11.r();
                        size = listK12.size();
                    }
                    bundle3.putInt("count", size);
                    return bundle3;
                }
                return null;
            case 1458523447:
                if (str.equals("auvalys.TOGGLE_LIBRARY")) {
                    el2 el2Var12 = this.p0;
                    if (el2Var12 == null) {
                        tt3.N0("exo");
                        throw null;
                    }
                    fc5 fc5VarA6 = el2Var12.a();
                    if (fc5VarA6 != null) {
                        ck1 ck1Var = this.o0;
                        px1 px1Var = w32.a;
                        rr5.Y(ck1Var, mw1.Z, null, new gb((Object) this, (Object) fc5VarA6, (ek1) (z2 ? 1 : 0), (byte) 19), 2);
                        return null;
                    }
                }
                return null;
            case 1499129030:
                if (str.equals("auvalys.SKIP")) {
                    sj8 sj8Var5 = yf6.a;
                    yf6.x.i(wm9.h0);
                    xf6 xf6Var3 = this.C0;
                    if (xf6Var3 == null) {
                        tt3.N0("guard");
                        throw null;
                    }
                    xf6Var3.d();
                    el2 el2Var13 = this.p0;
                    if (el2Var13 == null) {
                        tt3.N0("exo");
                        throw null;
                    }
                    if (el2Var13.f0()) {
                        el2 el2Var14 = this.p0;
                        if (el2Var14 == null) {
                            tt3.N0("exo");
                            throw null;
                        }
                        el2Var14.c0();
                        el2 el2Var15 = this.p0;
                        if (el2Var15 == null) {
                            tt3.N0("exo");
                            throw null;
                        }
                        el2Var15.c();
                        el2 el2Var16 = this.p0;
                        if (el2Var16 != null) {
                            el2Var16.V(true);
                            return null;
                        }
                        tt3.N0("exo");
                        throw null;
                    }
                }
                return null;
            case 1629038531:
                if (str.equals("auvalys.SYSTEM_VOLUME")) {
                    jx8 jx8Var = this.E0;
                    if (jx8Var == null) {
                        tt3.N0("systemVolume");
                        throw null;
                    }
                    float f = bundle.getFloat("value", 0.0f);
                    aw9 aw9Var2 = jx8Var.d;
                    int i4 = jx8Var.g;
                    float fA = v62.A(f, 0.0f, 1.0f);
                    if (fA <= 5.0E-4f) {
                        jx8Var.i = 0;
                        try {
                            AudioManager audioManager = jx8Var.e;
                            if (audioManager != null) {
                                audioManager.setStreamVolume(jx8Var.f, 0, 0);
                            }
                        } catch (Throwable unused2) {
                        }
                        aw9Var2.b(0.0f);
                        jx8Var.b(0.0f, true);
                    } else {
                        float f2 = i4;
                        double d2 = fA * f2;
                        int iB2 = v62.B((int) Math.ceil(d2), 1, i4);
                        if (d2 < 1.0d) {
                            d = jx8Var.h[1] - ((1.0d - d2) * 30.0d);
                        } else {
                            int iB3 = v62.B((int) Math.floor(d2), 1, i4);
                            int iB4 = v62.B((int) Math.ceil(d2), 1, i4);
                            double[] dArr = jx8Var.h;
                            if (iB3 == iB4) {
                                d = dArr[iB3];
                            } else {
                                double d3 = dArr[iB3];
                                d = ((d2 - iB3) * (dArr[iB4] - d3)) + d3;
                            }
                        }
                        jx8Var.i = iB2;
                        try {
                            AudioManager audioManager2 = jx8Var.e;
                            if (audioManager2 != null) {
                                audioManager2.setStreamVolume(jx8Var.f, iB2, 0);
                            }
                        } catch (Throwable unused3) {
                        }
                        int iA = jx8Var.a();
                        if (iA != iB2) {
                            aw9Var2.b(1.0f);
                            jx8Var.b(iA / f2, iA == 0);
                        } else {
                            aw9Var2.b(v62.A((float) Math.pow(10.0d, (d - jx8Var.h[iB2]) / 20.0d), 0.0f, 1.0f));
                            jx8Var.b(fA, false);
                        }
                    }
                }
                return null;
            case 1814873888:
                if (str.equals("auvalys.RELOAD")) {
                    el2 el2Var17 = this.p0;
                    if (el2Var17 == null) {
                        tt3.N0("exo");
                        throw null;
                    }
                    fc5 fc5VarA7 = el2Var17.a();
                    if (fc5VarA7 != null) {
                        xf6 xf6Var4 = this.C0;
                        if (xf6Var4 == null) {
                            tt3.N0("guard");
                            throw null;
                        }
                        String str3 = fc5VarA7.a;
                        str3.getClass();
                        xf6Var4.e(str3);
                        return null;
                    }
                }
                return null;
            case 1814904331:
                if (str.equals("auvalys.REMOVE")) {
                    int i5 = bundle.getInt("index", -1);
                    el2 el2Var18 = this.p0;
                    if (el2Var18 == null) {
                        tt3.N0("exo");
                        throw null;
                    }
                    if (i5 == el2Var18.m0()) {
                        dq1 dq1Var3 = this.H0;
                        if (dq1Var3 == null) {
                            tt3.N0("crossfader");
                            throw null;
                        }
                        dq1Var3.b();
                    }
                    Bundle bundle4 = new Bundle();
                    j27 j27Var12 = this.B0;
                    if (j27Var12 == null) {
                        tt3.N0("queue");
                        throw null;
                    }
                    el2 el2Var19 = (el2) j27Var12.d.a();
                    if (i5 < 0 || i5 >= el2Var19.O0()) {
                        z = false;
                    } else {
                        List listL2 = j27Var12.l();
                        fc5 fc5VarM0 = el2Var19.M0(i5);
                        fc5VarM0.getClass();
                        j27Var12.l = new my5(fc5VarM0, i5, listL2.indexOf(Integer.valueOf(i5)));
                        el2Var19.O(i5);
                        j27Var12.r();
                        z = true;
                    }
                    bundle4.putBoolean("value", z);
                    return bundle4;
                }
                return null;
            case 2036332865:
                if (str.equals("auvalys.ENQUEUE")) {
                    Object objRemove3 = yf6.v.remove(Long.valueOf(j));
                    if (objRemove3 == null) {
                        objRemove3 = null;
                    }
                    List list = (List) objRemove3;
                    if (list != null) {
                        j27 j27Var13 = this.B0;
                        if (j27Var13 != null) {
                            j27Var13.d(list, bundle.getBoolean("next"));
                            return null;
                        }
                        tt3.N0("queue");
                        throw null;
                    }
                }
                return null;
            case 2114962212:
                if (str.equals("auvalys.PLAY_NEXT_FROM_QUEUE")) {
                    j27 j27Var14 = this.B0;
                    if (j27Var14 == null) {
                        tt3.N0("queue");
                        throw null;
                    }
                    int i6 = bundle.getInt("index", -1);
                    el2 el2Var20 = (el2) j27Var14.d.a();
                    int iM03 = el2Var20.m0();
                    if (i6 != iM03 && i6 >= 0 && i6 < el2Var20.O0()) {
                        ArrayList arrayList2 = new ArrayList(j27Var14.l());
                        int iIndexOf2 = arrayList2.indexOf(Integer.valueOf(i6));
                        int iIndexOf3 = arrayList2.indexOf(Integer.valueOf(iM03));
                        if (iIndexOf2 >= 0 && iIndexOf3 >= 0) {
                            if (iIndexOf2 > iIndexOf3) {
                                iIndexOf3++;
                            }
                            j27Var14.g(iIndexOf2, iIndexOf3);
                            return null;
                        }
                    }
                }
                return null;
            default:
                return null;
        }
    }

    public final void x() {
        el2 el2Var = this.p0;
        if (el2Var == null) {
            tt3.N0("exo");
            throw null;
        }
        int iO0 = el2Var.O0();
        ArrayList arrayList = new ArrayList(iO0);
        boolean z = false;
        for (int i = 0; i < iO0; i++) {
            arrayList.add(el2Var.M0(i));
        }
        int iM0 = el2Var.m0();
        long jK0 = el2Var.K0();
        boolean zS = el2Var.s();
        el2Var.B1();
        int i2 = el2Var.H;
        el2Var.B1();
        boolean z2 = el2Var.I;
        j27 j27Var = this.B0;
        if (j27Var == null) {
            tt3.N0("queue");
            throw null;
        }
        List listL = j27Var.l();
        el2Var.B1();
        wc5 wc5Var = el2Var.R;
        wc5Var.getClass();
        dq1 dq1Var = this.H0;
        if (dq1Var == null) {
            tt3.N0("crossfader");
            throw null;
        }
        dq1Var.b();
        mf6 mf6Var = this.u0;
        if (mf6Var != null) {
            mf6Var.b();
        }
        ArrayList arrayList2 = this.t0;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            try {
                ((qi6) obj).a();
            } catch (Throwable unused) {
            }
        }
        el2Var.p0(this.R0);
        el2Var.B1();
        ku1 ku1Var = el2Var.s;
        rg6 rg6Var = this.z0;
        rg6Var.getClass();
        ku1Var.j0.f(rg6Var);
        this.s0 = B();
        el2 el2VarS = s(true);
        this.p0 = el2VarS;
        if (!arrayList.isEmpty()) {
            if (iM0 < 0) {
                iM0 = 0;
            }
            if (jK0 < 0) {
                jK0 = 0;
            }
            el2VarS.T(arrayList, iM0, jK0);
            el2VarS.k0(wc5Var);
            el2VarS.n0(i2);
            el2VarS.u(z2);
            if (listL.size() == arrayList.size()) {
                el2VarS.r1(new t47(i81.r1(listL), y57.X));
            }
            el2VarS.c();
        }
        r(el2VarS);
        fg6 fg6Var = new fg6(this, el2VarS);
        this.q0 = fg6Var;
        jc5 jc5Var = this.r0;
        if (jc5Var != null) {
            nh6 nh6Var = fg6Var.a;
            w02.A(nh6Var.N0());
            w02.A(nh6Var.S0() == jc5Var.a().S0());
            w02.L(nh6Var.S0() == Looper.myLooper());
            tc5 tc5Var = jc5Var.a;
            jj6 jj6Var = tc5Var.t;
            if (fg6Var != jj6Var.a) {
                tc5Var.E(jj6Var, new jj6(fg6Var));
            }
        }
        if (zS && !arrayList.isEmpty()) {
            z = true;
        }
        el2VarS.V(z);
        el2Var.i1();
    }
}
