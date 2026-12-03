package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import androidx.media3.session.MediaSessionService;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.feature.playback.tile.RecognizeTileService;
import java.io.File;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class zm2 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ zm2(dt1 dt1Var, Typeface typeface) {
        this.X = (byte) 18;
        this.Y = typeface;
    }

    private final void a() {
        ij3 ij3Var = (ij3) this.Y;
        synchronized (ij3Var.A0) {
            try {
                ij3Var.C0 = null;
                nk3 nk3Var = ij3Var.B0;
                if (nk3Var != null) {
                    ij3Var.B0 = null;
                    ij3Var.e(nk3Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void b() {
        lu1 lu1Var = (lu1) this.Y;
        if (((cs0) lu1Var.i0) != null) {
            Trace.beginSection(or8.o("CX:unbindAll"));
            try {
                kl8.h();
                lu1Var.z(0);
                uh4 uh4Var = (uh4) lu1Var.j0;
                uh4Var.getClass();
                uh4Var.k((HashSet) lu1Var.l0);
                Trace.endSection();
                uh4 uh4Var2 = (uh4) lu1Var.j0;
                uh4Var2.getClass();
                HashSet<t30> hashSet = (HashSet) lu1Var.l0;
                synchronized (uh4Var2.a) {
                    try {
                        for (t30 t30Var : hashSet) {
                            if (uh4Var2.b.containsKey(t30Var)) {
                                uh4Var2.l((ph4) uh4Var2.b.get(t30Var));
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        }
    }

    private final void c() {
        r24 r24Var;
        MediaSessionService mediaSessionService = (MediaSessionService) this.Y;
        int i = MediaSessionService.n0;
        synchronized (mediaSessionService.Y) {
            r24Var = mediaSessionService.l0;
        }
        if (r24Var != null) {
            Log.w("AuvalysPlayback", "foreground start refused; continuing");
        }
    }

    private final void d() {
        Object tg7Var;
        File file = (File) this.Y;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            if (file.exists()) {
                kp2.x0(file, cx0.a, new b81(linkedHashMap, (byte) 2));
            }
            tg7Var = dj9.a;
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        Throwable thA = ug7.a(tg7Var);
        if (thA != null) {
            Log.w("MoodBook", "mood file unreadable", thA);
        }
        LinkedHashMap linkedHashMap2 = wl5.b;
        synchronized (linkedHashMap2) {
            HashMap map = new HashMap(linkedHashMap2);
            linkedHashMap2.clear();
            linkedHashMap2.putAll(linkedHashMap);
            linkedHashMap2.putAll(map);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x005d A[Catch: all -> 0x0021, TryCatch #0 {, blocks: (B:6:0x0017, B:8:0x001b, B:15:0x0027, B:19:0x002d, B:25:0x003a, B:27:0x003e, B:29:0x0044, B:31:0x004e, B:33:0x0058, B:35:0x0069, B:34:0x005d, B:36:0x006b, B:38:0x007f, B:40:0x0087), top: B:48:0x0017 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void e() {
        String strE1;
        TelephonyManager telephonyManager;
        dv5 dv5Var = (dv5) this.Y;
        vu1 vu1Var = (vu1) dv5Var.a.get();
        if (vu1Var != null) {
            int iC = dv5Var.c.c();
            wu1 wu1Var = vu1Var.a;
            synchronized (wu1Var) {
                int i = wu1Var.n;
                if (i == 0 || wu1Var.e) {
                    if (i != iC || wu1Var.o == null) {
                        wu1Var.n = iC;
                        if (iC != 1 && iC != 0 && iC != 8) {
                            if (wu1Var.o == null) {
                                Context context = wu1Var.a;
                                String str = ao9.a;
                                if (context == null || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) {
                                    strE1 = s38.e1(Locale.getDefault().getCountry());
                                    wu1Var.o = strE1;
                                } else {
                                    String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                    if (!TextUtils.isEmpty(networkCountryIso)) {
                                        strE1 = s38.e1(networkCountryIso);
                                    }
                                    wu1Var.o = strE1;
                                }
                            }
                            wu1Var.l = wu1Var.a(iC);
                            wu1Var.d.getClass();
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            wu1Var.b(wu1Var.i, wu1Var.l, wu1Var.g > 0 ? (int) (jElapsedRealtime - wu1Var.h) : 0);
                            wu1Var.h = jElapsedRealtime;
                            wu1Var.i = 0L;
                            wu1Var.k = 0L;
                            wu1Var.j = 0L;
                            l78 l78Var = wu1Var.f;
                            ((ArrayList) l78Var.f).clear();
                            l78Var.b = -1;
                            l78Var.c = 0;
                            l78Var.d = 0;
                        }
                    }
                }
            }
        }
    }

    private final void f() {
        ck7 ck7Var = (ck7) this.Y;
        synchronized (ck7Var.a) {
            try {
                if (!ck7Var.f && !ck7Var.d.isEmpty()) {
                    bk7 bk7Var = ck7Var.c;
                    if (bk7Var == null) {
                        bk7 bk7Var2 = new bk7(ck7Var, ck7Var.b);
                        ck7Var.c = bk7Var2;
                        bk7Var = bk7Var2;
                    }
                    bk7Var.enable();
                }
            } finally {
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object tg7Var;
        int i = 0;
        switch (this.X) {
            case 0:
                an2 an2Var = (an2) this.Y;
                an2Var.X.f(new xm2(an2Var, (byte) 5), true);
                return;
            case 1:
                kw2 kw2Var = (kw2) this.Y;
                synchronized (kw2Var.Z) {
                    try {
                        if (kw2Var.k0 == null) {
                            return;
                        }
                        try {
                            cx2 cx2VarC = kw2Var.c();
                            int i2 = cx2VarC.f;
                            if (i2 == 2) {
                                synchronized (kw2Var.Z) {
                                }
                            }
                            if (i2 != 0) {
                                throw new RuntimeException("fetchFonts result is not OK. (" + i2 + ")");
                            }
                            try {
                                int i3 = kc9.a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                Context context = kw2Var.X;
                                cx2[] cx2VarArr = {cx2VarC};
                                sp8 sp8Var = fh9.a;
                                Trace.beginSection(or8.o("TypefaceCompat.createFromFontInfo"));
                                try {
                                    Typeface typefaceL = fh9.a.l(context, cx2VarArr);
                                    Trace.endSection();
                                    MappedByteBuffer mappedByteBufferJ = aq8.j(kw2Var.X, cx2VarC.a);
                                    if (mappedByteBufferJ == null || typefaceL == null) {
                                        throw new RuntimeException("Unable to open file.");
                                    }
                                    try {
                                        Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                        aj0 aj0Var = new aj0(typefaceL, y12.r0(mappedByteBufferJ));
                                        Trace.endSection();
                                        synchronized (kw2Var.Z) {
                                            try {
                                                v62 v62Var = kw2Var.k0;
                                                if (v62Var != null) {
                                                    v62Var.b0(aj0Var);
                                                }
                                            } finally {
                                            }
                                        }
                                        kw2Var.b();
                                        return;
                                    } finally {
                                        int i4 = kc9.a;
                                    }
                                } finally {
                                    Trace.endSection();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (Throwable th2) {
                            synchronized (kw2Var.Z) {
                                try {
                                    v62 v62Var2 = kw2Var.k0;
                                    if (v62Var2 != null) {
                                        v62Var2.a0(th2);
                                    }
                                    kw2Var.b();
                                    return;
                                } finally {
                                }
                            }
                        }
                    } finally {
                    }
                }
            case 2:
                ((ed1) this.Y).X(x93.a);
                return;
            case 3:
                a();
                return;
            case 4:
                try {
                    sw3.q((my3) this.Y);
                    return;
                } catch (RuntimeException e) {
                    Log.w("AuvalysIsland", "island failed", e);
                    return;
                }
            case 5:
                nh6 nh6Var = (nh6) this.Y;
                try {
                    kw3 kw3Var = sw3.f0;
                    nh6 nh6Var2 = sw3.y;
                    if (nh6Var2 != null) {
                        nh6Var2.p0(kw3Var);
                    }
                    sw3.y = nh6Var;
                    if (nh6Var != null) {
                        nh6Var.x(kw3Var);
                    }
                    if (nh6Var == null) {
                        sw3.u();
                        return;
                    } else {
                        sw3.l(nh6Var);
                        return;
                    }
                } catch (RuntimeException e2) {
                    Log.w("AuvalysIsland", "island failed", e2);
                    return;
                }
            case 6:
                b();
                return;
            case 7:
                c();
                return;
            case 8:
                d();
                return;
            case 9:
                try {
                    ((lp5) this.Y).c.P(k75.S());
                    return;
                } catch (Exception e3) {
                    r55.N("MultiInputVG", "Error releasing GlObjectsProvider", e3);
                    return;
                }
            case DictionaryEntry.BASE_FORM /* 10 */:
                lp5 lp5Var = ((ip5) this.Y).Y;
                lp5Var.e.b(lp5Var.t);
                return;
            case DictionaryEntry.READING /* 11 */:
                e();
                return;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ((hh6) this.Y).u--;
                return;
            case 13:
                th6 th6Var = (th6) this.Y;
                try {
                    tg7Var = (y95) th6Var.c.get();
                } catch (Throwable th3) {
                    tg7Var = new tg7(th3);
                }
                y95 y95Var = (y95) (tg7Var instanceof tg7 ? null : tg7Var);
                if (y95Var == null) {
                    return;
                }
                th6Var.d.setValue(y95Var);
                y95Var.x(th6Var.u);
                th6Var.n(y95Var);
                return;
            case 14:
                ((lv6) this.Y).p();
                return;
            case 15:
                aw6 aw6Var = (aw6) this.Y;
                ei4 ei4Var = aw6Var.j0;
                if (aw6Var.Y == 0) {
                    aw6Var.Z = true;
                    ei4Var.d(nh4.ON_PAUSE);
                }
                if (aw6Var.X == 0 && aw6Var.Z) {
                    ei4Var.d(nh4.ON_STOP);
                    aw6Var.h0 = true;
                    return;
                }
                return;
            case 16:
                ((AtomicBoolean) this.Y).set(false);
                return;
            case 17:
                RecognizeTileService recognizeTileService = (RecognizeTileService) this.Y;
                int i5 = RecognizeTileService.X;
                recognizeTileService.a();
                return;
            case 18:
                throw null;
            case 19:
                ji7.setRippleState$lambda$1((ji7) this.Y);
                return;
            case 20:
                f();
                return;
            case 21:
                zq5 zq5Var = (zq5) this.Y;
                Map map = ps7.a;
                ((f13) zq5Var.getValue()).a();
                return;
            case 22:
                ((jx7) this.Y).j(Bitmap.createBitmap(new int[]{-16777216}, 1, 1, Bitmap.Config.ARGB_8888));
                return;
            case 23:
                ((hx7) this.Y).b();
                return;
            case 24:
                ix7 ix7Var = (ix7) this.Y;
                try {
                    if (ix7Var.d.v) {
                        return;
                    }
                    ix7Var.d.i();
                    ix7Var.c += ix7Var.d.x;
                    ix7Var.d.n.a();
                    jx7 jx7Var = ix7Var.d;
                    jx7Var.l = false;
                    int i6 = jx7Var.m + 1;
                    jx7Var.m = i6;
                    jd7 jd7Var = jx7Var.a;
                    if (i6 == jd7Var.h0) {
                        jx7Var.m = 0;
                        jx7Var.r++;
                    } else {
                        i = i6;
                    }
                    vc2 vc2Var = (vc2) jd7Var.get(i);
                    jx7 jx7Var2 = ix7Var.d;
                    ya4 ya4Var = jx7Var2.c;
                    Looper looperMyLooper = Looper.myLooper();
                    looperMyLooper.getClass();
                    jx7 jx7Var3 = ix7Var.d;
                    jx7Var2.n = ya4Var.C(vc2Var, looperMyLooper, jx7Var3, jx7Var3.d);
                    ix7Var.d.n.start();
                    return;
                } catch (RuntimeException e4) {
                    ix7Var.d.b(gm2.a(e4, 1000));
                    return;
                }
            case 25:
                ((ar5) this.Y).e();
                return;
            case 26:
                uy0 uy0Var = (uy0) this.Y;
                ((i58) uy0Var.Y).d.b(uy0Var.X);
                return;
            case 27:
                View view = (View) this.Y;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                return;
            case 28:
                ra2 ra2Var = (ra2) ((z44) this.Y).h0;
                if (ra2Var != null) {
                    Iterator it = ra2Var.values().iterator();
                    while (it.hasNext()) {
                        ((at8) it.next()).b();
                    }
                    return;
                }
                return;
            default:
                uw8 uw8Var = ((xw8) this.Y).a;
                ViewParent parent = uw8Var.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(uw8Var);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ zm2(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }
}
