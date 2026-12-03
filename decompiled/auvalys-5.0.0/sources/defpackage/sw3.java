package defpackage;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Choreographer;
import android.view.DisplayCutout;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class sw3 {
    public static String A;
    public static String B;
    public static int C;
    public static int D;
    public static int E;
    public static boolean F;
    public static float G;
    public static float H;
    public static RectF I;
    public static hn1 J;
    public static dw3 K;
    public static dw3 L;
    public static long M;
    public static rc8 N;
    public static t45 O;
    public static yi8 P;
    public static String Q;
    public static int R;
    public static yi8 S;
    public static yi8 T;
    public static final kg U;
    public static final kg V;
    public static long W;
    public static boolean X;
    public static boolean Y;
    public static String Z;
    public static Context a;
    public static String a0;
    public static bq b;
    public static String b0;
    public static final Handler c = new Handler(Looper.getMainLooper());
    public static long c0;
    public static final ck1 d;
    public static long d0;
    public static WindowManager e;
    public static final jw3 e0;
    public static boolean f;
    public static final kw3 f0;
    public static ew3 g;
    public static boolean g0;
    public static uw3 h;
    public static final fw3 h0;
    public static final tw3 i;
    public static boolean i0;
    public static zw3 j;
    public static final kg j0;
    public static my3 k;
    public static Boolean k0;
    public static WindowManager.LayoutParams l;
    public static final ji8 l0;
    public static my3 m;
    public static float m0;
    public static WindowManager.LayoutParams n;
    public static float n0;
    public static boolean o;
    public static boolean o0;
    public static boolean p;
    public static boolean p0;
    public static boolean q;
    public static boolean q0;
    public static boolean r;
    public static int r0;
    public static final ji8 s;
    public static int s0;
    public static final yg9 t;
    public static Float t0;
    public static final ji8 u;
    public static Float u0;
    public static final ji8 v;
    public static int v0;
    public static final ji8 w;
    public static boolean w0;
    public static long x;
    public static final kg x0;
    public static nh6 y;
    public static int z;

    static {
        tr8 tr8VarA = ur8.a();
        px1 px1Var = w32.a;
        d = r55.h(bi1.I(tr8VarA, q55.a.j0));
        g = new ew3();
        i = new tw3();
        byte b2 = 0;
        s = new ji8(0.85f, 200.0f, false);
        t = new yg9();
        u = new ji8(0.92f, 200.0f, true);
        v = new ji8(0.85f, 150.0f, true);
        w = new ji8(0.5f, 700.0f, true);
        G = 1.0f;
        H = Float.NaN;
        O = p45.a;
        R = -1;
        U = new kg((byte) 8);
        V = new kg((byte) 9);
        Z = "";
        a0 = "";
        b0 = "";
        d0 = 240L;
        e0 = new jw3(b2);
        f0 = new kw3(b2);
        h0 = new fw3();
        j0 = new kg((byte) 5);
        l0 = new ji8(0.85f, 150.0f, true);
        v0 = -1;
        x0 = new kg((byte) 6);
    }

    public static void A() {
        nh6 nh6Var = y;
        if (nh6Var == null) {
            return;
        }
        if (nh6Var.s()) {
            nh6Var.e();
            return;
        }
        if (nh6Var.i() == 1) {
            nh6Var.c();
        }
        if (nh6Var.i() == 4) {
            nh6Var.P(0L);
        }
        nh6Var.j();
    }

    public static void a(my3 my3Var, f13 f13Var) {
        by1 by1Var = new by1(new vc7(), f13Var, (byte) 25);
        if (Build.VERSION.SDK_INT >= 29) {
            my3Var.getViewTreeObserver().registerFrameCommitCallback(new hw3(by1Var, (byte) 0));
        } else {
            my3Var.postOnAnimation(new vp2((Object) my3Var, (Object) by1Var, (byte) 7));
        }
        my3Var.invalidate();
        c.postDelayed(new hw3(by1Var, (byte) 1), 250L);
    }

    public static boolean b() {
        Context context = a;
        if (context != null) {
            return (context.getResources().getConfiguration().uiMode & 48) != 16;
        }
        tt3.N0("app");
        throw null;
    }

    public static uw3 c() {
        return new uw3(g, G, C, D, E, F, t0, u0);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(my3 my3Var, MotionEvent motionEvent) {
        zw3 zw3Var;
        uw3 uw3Var = h;
        if (uw3Var != null && (zw3Var = j) != null) {
            RectF rectF = zw3Var.O;
            RectF rectF2 = zw3Var.P;
            if (n != null && q) {
                float rawX = motionEvent.getRawX();
                float rawY = motionEvent.getRawY();
                int actionMasked = motionEvent.getActionMasked();
                ji8 ji8Var = w;
                tw3 tw3Var = i;
                if (actionMasked == 0) {
                    m0 = rawX;
                    n0 = rawY;
                    o0 = false;
                    w0 = false;
                    v0 = -1;
                    v(0);
                    if (!uw3Var.q.contains(rawX - 0.0f, rawY - 0.0f)) {
                        e();
                        return true;
                    }
                    if (tw3Var.D < 0.5f) {
                        if (rectF2.contains(rawX, rawY) && tw3Var.r > 0) {
                            w0 = true;
                            tw3Var.s = Float.valueOf(v62.A((rawX - rectF2.left) / rectF2.width(), 0.0f, 1.0f));
                            c.removeCallbacks(V);
                        } else if (zw3Var.L.contains(rawX, rawY)) {
                            v0 = 0;
                        } else if (zw3Var.M.contains(rawX, rawY)) {
                            v0 = 1;
                        } else if (zw3Var.N.contains(rawX, rawY)) {
                            v0 = 2;
                        } else if (rectF.contains(rawX, rawY)) {
                            v0 = 3;
                        }
                    } else if (rectF.contains(rawX, rawY)) {
                        v0 = 3;
                    }
                    int i2 = v0;
                    if (i2 >= 0) {
                        tw3Var.t = i2;
                        ji8Var.c(1.0f);
                        ji8.a(ji8Var, 0.82f);
                    }
                    i();
                    return true;
                }
                if (actionMasked != 1) {
                    if (actionMasked == 2) {
                        float f2 = rawX - m0;
                        float f3 = rawY - n0;
                        if (!o0 && (Math.abs(f2) > z() || Math.abs(f3) > z())) {
                            o0 = true;
                        }
                        if (w0) {
                            tw3Var.s = Float.valueOf(v62.A((rawX - rectF2.left) / rectF2.width(), 0.0f, 1.0f));
                            i();
                        }
                    } else {
                        if (actionMasked == 3) {
                            tw3Var.s = null;
                            w0 = false;
                            v0 = -1;
                            ji8.a(ji8Var, 1.0f);
                            v(0);
                            return true;
                        }
                        if (actionMasked == 4) {
                            e();
                            return true;
                        }
                    }
                    return true;
                }
                float f4 = rawX - m0;
                float f5 = rawY - n0;
                int i3 = v0;
                v0 = -1;
                if (i3 >= 0) {
                    ji8.a(ji8Var, 1.0f);
                }
                if (w0) {
                    Float f6 = tw3Var.s;
                    if (f6 != null) {
                        float fFloatValue = f6.floatValue();
                        nh6 nh6Var = y;
                        if (nh6Var != null) {
                            nh6Var.P((long) (fFloatValue * tw3Var.r));
                        }
                    }
                    tw3Var.s = null;
                    w0 = false;
                    v(2);
                } else if (o0) {
                    float f7 = -f5;
                    if (f7 <= Math.abs(f4) * 1.2f || f7 < G * 20.0f) {
                        boolean z2 = o0;
                        if (!z2 && i3 == 0) {
                            g(my3Var, 1);
                            nh6 nh6Var2 = y;
                            if (nh6Var2 != null) {
                                if (nh6Var2.i() == 1 || nh6Var2.i() == 4) {
                                    nh6Var2.c();
                                    nh6Var2.j();
                                }
                                if (nh6Var2.K0() > 3000 || !nh6Var2.J()) {
                                    nh6Var2.P(0L);
                                } else {
                                    nh6Var2.B();
                                }
                            }
                            v(2);
                        } else if (!z2 && i3 == 1) {
                            g(my3Var, 1);
                            A();
                            v(2);
                        } else if (z2 || i3 != 2) {
                            ji8 ji8Var2 = v;
                            if (!z2 && i3 == 3) {
                                ji8.a(ji8Var2, ji8Var2.g > 0.5f ? 0.0f : 1.0f);
                                v(2);
                            } else if (!z2 && tw3Var.D > 0.5f) {
                                ji8.a(ji8Var2, 0.0f);
                                v(2);
                            } else if (z2 || !zw3Var.Q.contains(rawX, rawY)) {
                                v(0);
                            } else {
                                m();
                                e();
                            }
                        } else {
                            g(my3Var, 1);
                            nh6 nh6Var3 = y;
                            if (nh6Var3 != null && nh6Var3.f0()) {
                                nh6Var3.c0();
                                if (nh6Var3.i() == 1) {
                                    nh6Var3.c();
                                }
                                nh6Var3.j();
                            }
                            v(2);
                        }
                    } else {
                        e();
                    }
                }
                i();
                return true;
            }
        }
        return false;
    }

    public static void e() {
        if (m == null) {
            return;
        }
        c.removeCallbacks(V);
        y(m, n, false);
        q = false;
        ji8.a(u, 0.0f);
        i.s = null;
        i();
    }

    public static void f() {
        boolean zCanDrawOverlays;
        WindowManager windowManager;
        nh6 nh6Var = y;
        fc5 fc5VarA = nh6Var != null ? nh6Var.a() : null;
        boolean z2 = g.a;
        kg kgVar = U;
        Handler handler = c;
        if (z2 && z == 0 && nh6Var != null && fc5VarA != null && !tt3.o0(A, fc5VarA.a)) {
            Context context = a;
            if (context == null) {
                tt3.N0("app");
                throw null;
            }
            try {
                zCanDrawOverlays = Settings.canDrawOverlays(context);
            } catch (RuntimeException unused) {
                zCanDrawOverlays = false;
            }
            if (zCanDrawOverlays) {
                boolean z3 = nh6Var.i() == 3 || nh6Var.i() == 2;
                boolean zS = nh6Var.s();
                if (!z3 || !zS) {
                    if (!z3 || zS) {
                        if (k != null) {
                            handler.removeCallbacks(kgVar);
                            handler.postDelayed(kgVar, 800L);
                            return;
                        }
                        return;
                    }
                    if (k == null || q) {
                        return;
                    }
                    handler.removeCallbacks(kgVar);
                    handler.postDelayed(kgVar, 1500L);
                    return;
                }
                handler.removeCallbacks(kgVar);
                if ((k == null || p) && (windowManager = e) != null) {
                    uw3 uw3VarC = c();
                    h = uw3VarC;
                    boolean z4 = p;
                    ji8 ji8Var = s;
                    if (z4) {
                        y(k, l, true);
                        ji8Var.c(t.a(SystemClock.uptimeMillis()));
                    }
                    p = false;
                    if (k == null) {
                        Context context2 = a;
                        if (context2 == null) {
                            tt3.N0("app");
                            throw null;
                        }
                        my3 my3Var = new my3(context2, false);
                        WindowManager.LayoutParams layoutParamsN = n(uw3VarC.t, false);
                        try {
                            windowManager.addView(my3Var, layoutParamsN);
                            k = my3Var;
                            l = layoutParamsN;
                            o = false;
                            ji8Var.c(0.0f);
                            int i2 = Build.VERSION.SDK_INT;
                            if (28 <= i2 && i2 < 30) {
                                my3Var.post(new zm2((Object) my3Var, (byte) 4));
                            }
                        } catch (RuntimeException e2) {
                            Log.w("AuvalysIsland", "pill window refused", e2);
                            return;
                        }
                    }
                    ji8.a(ji8Var, 1.0f);
                    i();
                    return;
                }
                return;
            }
        }
        handler.removeCallbacks(kgVar);
        if (k != null) {
            h(z == 0);
        }
    }

    public static void g(my3 my3Var, int i2) {
        if (g.N && my3Var != null) {
            my3Var.performHapticFeedback(i2);
        }
    }

    public static void h(boolean z2) {
        my3 my3Var = k;
        if (my3Var == null) {
            return;
        }
        if (!z2) {
            u();
            return;
        }
        if (q || m != null) {
            e();
            Handler handler = c;
            kg kgVar = U;
            handler.removeCallbacks(kgVar);
            handler.postDelayed(kgVar, 700L);
            return;
        }
        if (p) {
            return;
        }
        p = true;
        y(my3Var, l, false);
        float fD = s.d(SystemClock.uptimeMillis());
        long jUptimeMillis = SystemClock.uptimeMillis();
        yg9 yg9Var = t;
        yg9Var.a = fD;
        yg9Var.b = jUptimeMillis;
        i();
    }

    public static void i() {
        if (i0) {
            c.removeCallbacks(j0);
            i0 = false;
            X = false;
        }
        if (X) {
            return;
        }
        X = true;
        Choreographer.getInstance().postFrameCallback(h0);
    }

    public static void j() throws Resources.NotFoundException {
        int dimensionPixelSize;
        List boundingRects;
        Object next;
        WindowManager windowManager = e;
        if (windowManager == null) {
            return;
        }
        RectF rectF = null;
        if (Build.VERSION.SDK_INT >= 30) {
            WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
            currentWindowMetrics.getClass();
            C = currentWindowMetrics.getBounds().width();
            D = currentWindowMetrics.getBounds().height();
            E = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.statusBars()).top;
            DisplayCutout displayCutout = currentWindowMetrics.getWindowInsets().getDisplayCutout();
            if (displayCutout != null && (boundingRects = displayCutout.getBoundingRects()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : boundingRects) {
                    Rect rect = (Rect) obj;
                    if (rect.top <= E && rect.width() <= C / 2) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        int i2 = ((Rect) next).top;
                        do {
                            Object next2 = it.next();
                            int i3 = ((Rect) next2).top;
                            if (i2 > i3) {
                                next = next2;
                                i2 = i3;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                Rect rect2 = (Rect) next;
                if (rect2 != null) {
                    rectF = new RectF(rect2);
                }
            }
            I = rectF;
        } else {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
            C = displayMetrics.widthPixels;
            D = displayMetrics.heightPixels;
            Context context = a;
            if (context == null) {
                tt3.N0("app");
                throw null;
            }
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                Context context2 = a;
                if (context2 == null) {
                    tt3.N0("app");
                    throw null;
                }
                dimensionPixelSize = context2.getResources().getDimensionPixelSize(identifier);
            } else {
                dimensionPixelSize = (int) (24.0f * G);
            }
            E = dimensionPixelSize;
        }
        F = C > D;
        RectF rectF2 = I;
        H = rectF2 != null ? rectF2.centerX() : Float.NaN;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01cc  */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void k() {
        boolean z2;
        float f2;
        float f3;
        boolean z3;
        ?? r18;
        long j2;
        boolean z4;
        boolean z5;
        ji8 ji8Var;
        ji8 ji8Var2;
        String str;
        boolean z6;
        Handler handler;
        boolean z7;
        ji8 ji8Var3;
        long j3;
        my3 my3Var;
        my3 my3Var2;
        boolean z8;
        boolean z9;
        boolean z10;
        ld6 ld6Var;
        ld6 ld6Var2;
        ld6 ld6Var3;
        my3 my3Var3;
        int iC;
        X = false;
        if (k == null && m == null) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (F || Y) {
            z2 = true;
        } else {
            e86 e86Var = hb6.a;
            if (hb6.a().e) {
                z2 = false;
            }
        }
        tw3 tw3Var = i;
        tw3Var.I = z2;
        tw3Var.e = jUptimeMillis;
        tw3Var.f = !o42.f ? o42.d : ((((jUptimeMillis - o42.e) / 14000.0f) * 360.0f) + o42.d) % 360.0f;
        tw3Var.J = H;
        boolean z11 = p;
        yg9 yg9Var = t;
        ji8 ji8Var4 = s;
        tw3Var.b = z11 ? yg9Var.a(jUptimeMillis) : ji8Var4.d(jUptimeMillis);
        ji8 ji8Var5 = u;
        tw3Var.a = v62.A(ji8Var5.d(jUptimeMillis), 0.0f, 1.02f);
        ji8 ji8Var6 = v;
        tw3Var.D = v62.A(ji8Var6.d(jUptimeMillis), 0.0f, 1.0f);
        ji8 ji8Var7 = w;
        tw3Var.u = ji8Var7.d(jUptimeMillis);
        if (m != null) {
            long j4 = x;
            if (jUptimeMillis >= j4) {
                long j5 = jUptimeMillis - j4;
                f2 = j5 <= 1100 ? j5 / 1100.0f : -1.0f;
            }
        }
        tw3Var.H = f2;
        float f4 = tw3Var.c ? 1.0f : 0.0f;
        float fC = W == 0 ? 16.0f : v62.C(jUptimeMillis - r14, 0L, 100L);
        W = jUptimeMillis;
        float f5 = tw3Var.d;
        float f6 = fC / 450.0f;
        if (f5 < f4) {
            f3 = f6 + f5;
            if (f3 > 1.0f) {
                f3 = 1.0f;
            }
        } else {
            float f7 = f5 - f6;
            f3 = f7 < 0.0f ? 0.0f : f7;
        }
        tw3Var.d = f3;
        dw3 dw3Var = L;
        if (dw3Var == null) {
            dw3Var = K;
            if (dw3Var == null) {
                dw3Var = tw3Var.p;
            }
            r18 = 0;
            j2 = jUptimeMillis;
            z3 = true;
        } else {
            dw3 dw3Var2 = K;
            dw3 dw3Var3 = dw3Var2 == null ? dw3Var : dw3Var2;
            z3 = true;
            r18 = 0;
            j2 = jUptimeMillis;
            float fA = v62.A((j2 - M) / 450.0f, 0.0f, 1.0f);
            if (fA >= 1.0f) {
                K = dw3Var;
                L = null;
            }
            if (fA < 1.0f) {
                int iO = n72.o(fA, dw3Var3.a, dw3Var.a);
                int iO2 = n72.o(fA, dw3Var3.b, dw3Var.b);
                int iO3 = n72.o(fA, dw3Var3.c, dw3Var.c);
                int iO4 = n72.o(fA, dw3Var3.d, dw3Var.d);
                int iO5 = n72.o(fA, dw3Var3.e, dw3Var.e);
                int iO6 = n72.o(fA, dw3Var3.f, dw3Var.f);
                float f8 = dw3Var3.g;
                dw3Var = new dw3(iO, iO2, iO3, iO4, iO5, iO6, wl1.b(dw3Var.g, f8, fA, f8), n72.o(fA, dw3Var3.h, dw3Var.h), n72.o(fA, dw3Var3.i, dw3Var.i), dw3Var.j, dw3Var.k);
            }
        }
        dw3Var.getClass();
        tw3Var.p = dw3Var;
        float fA2 = tw3Var.k == null ? 1.0f : v62.A((j2 - c0) / d0, 0.0f, 1.0f);
        tw3Var.o = fA2;
        if (fA2 >= 1.0f && tw3Var.m != null) {
            tw3Var.m = null;
            tw3Var.n = null;
        }
        nh6 nh6Var = y;
        if (nh6Var != null) {
            tw3Var.q = nh6Var.K0();
            long duration = nh6Var.getDuration();
            Long lValueOf = Long.valueOf(duration);
            if (duration <= 0) {
                lValueOf = null;
            }
            tw3Var.r = lValueOf != null ? lValueOf.longValue() : 0L;
        }
        rc8 rc8Var = N;
        if (rc8Var == null || !rc8Var.b.b()) {
            z4 = r18;
        } else {
            ew3 ew3Var = g;
            if (ew3Var.H && ew3Var.z == ru0.X) {
                z4 = z3;
            }
        }
        tw3Var.E = z4;
        String[] strArr = tw3Var.A;
        if (rc8Var == null || !rc8Var.b.b()) {
            z5 = z2;
            ji8Var = ji8Var4;
            ji8Var2 = ji8Var6;
            str = null;
        } else {
            if (g.H) {
                z5 = z2;
                long j6 = tw3Var.q + rc8Var.e;
                v45 v45Var = rc8Var.c;
                int iE = v45Var.e(j6);
                List list = v45Var.b;
                if (iE < 0 && (iC = v45Var.c(j6)) >= 0 && j6 - v45Var.f(iC) < 3000) {
                    iE = iC;
                }
                tw3Var.C = null;
                String str2 = iE >= 0 ? ((k05) list.get(iE)).a : null;
                if (tt3.o0(str2, tw3Var.w)) {
                    ji8Var = ji8Var4;
                    ji8Var2 = ji8Var6;
                } else {
                    tw3Var.y = tw3Var.w;
                    ji8Var = ji8Var4;
                    ji8Var2 = ji8Var6;
                    tw3Var.z = tw3Var.e;
                    tw3Var.w = str2;
                }
                if (iE >= 0) {
                    tw3Var.x = v45Var.a(iE, j6);
                }
                if (iE < 0) {
                    iE = v45Var.c(j6);
                }
                int i2 = R;
                ji8 ji8Var8 = l0;
                if (iE != i2) {
                    if (i2 >= 0 && iE >= 0) {
                        tw3Var.B = 1.0f;
                        ji8Var8.c(1.0f);
                        ji8.a(ji8Var8, 0.0f);
                    }
                    R = iE;
                }
                tw3Var.B = ji8Var8.d(SystemClock.uptimeMillis());
                int[] iArr = v45Var.g;
                int iP0 = rt.P0(iE, iArr);
                for (int i3 = r18; i3 < 5; i3++) {
                    int i4 = (iP0 + i3) - 2;
                    strArr[i3] = (iP0 < 0 || i4 < 0 || i4 >= iArr.length) ? null : ((k05) list.get(iArr[i4])).a;
                }
                if (iP0 < 0) {
                    Integer numValueOf = iArr.length == 0 ? null : Integer.valueOf(iArr[r18]);
                    k05 k05Var = (k05) i81.M0(numValueOf != null ? numValueOf.intValue() : -1, list);
                    strArr[2] = k05Var != null ? k05Var.a : null;
                }
                z6 = p;
                handler = c;
                if (z6 && j2 - yg9Var.b >= 320) {
                    p = r18;
                    handler.postDelayed(new kg((byte) 7), 80L);
                    tw3Var.b = 0.0f;
                }
                if (m != null || q) {
                    z7 = r18;
                    ji8Var3 = ji8Var2;
                    j3 = j2;
                } else {
                    j3 = j2;
                    if (ji8Var5.b(j3) || tw3Var.a > 0.001f || (my3Var3 = m) == null || g0) {
                        z7 = r18;
                        ji8Var3 = ji8Var2;
                    } else {
                        g0 = z3;
                        my3 my3Var4 = k;
                        o = r18;
                        ji8Var3 = ji8Var2;
                        ji8Var3.c(0.0f);
                        tw3Var.D = 0.0f;
                        if (my3Var4 == null) {
                            try {
                                WindowManager windowManager = e;
                                if (windowManager != null) {
                                    windowManager.removeViewImmediate(my3Var3);
                                }
                            } catch (Throwable unused) {
                            }
                            m = null;
                            g0 = r18;
                            z7 = r18;
                        } else {
                            my3Var4.invalidate();
                            z7 = r18;
                            a(my3Var4, new gw3(my3Var3, z7 ? (byte) 1 : (byte) 0));
                        }
                    }
                }
                if (r && m == null && !ji8Var.b(j3) && !p) {
                    t();
                }
                my3Var = k;
                if (my3Var != null) {
                    my3Var.invalidate();
                }
                my3Var2 = m;
                if (my3Var2 != null) {
                    my3Var2.invalidate();
                }
                z8 = (!ji8Var.b(j3) || p || ji8Var5.b(j3) || ji8Var3.b(j3) || ji8Var7.b(j3) || tw3Var.H >= 0.0f || tw3Var.d != f4 || (L != null && j3 - M < 450) || tw3Var.s != null || j3 - tw3Var.z < 160 || tw3Var.o < 1.0f) ? z3 : z7;
                z9 = tw3Var.c;
                ld6 ld6Var4 = ld6.h0;
                ld6 ld6Var5 = ld6.j0;
                ld6 ld6Var6 = ld6.i0;
                if (!z9) {
                    ew3 ew3Var2 = g;
                    z10 = ((ew3Var2.H && ((ld6Var3 = ew3Var2.u) == ld6Var6 || ld6Var3 == ld6Var5)) || (ld6Var2 = ew3Var2.u) == ld6Var4 || ld6Var2 == ld6.X || ld6Var2 == ld6.Z || (ew3Var2.q && ew3Var2.p == in1.Y) || m != null) ? z3 : z7;
                }
                if (!z8) {
                    i();
                    return;
                }
                if (z10) {
                    ew3 ew3Var3 = g;
                    boolean z12 = ew3Var3.H;
                    boolean z13 = ((z12 && ((ld6Var = ew3Var3.u) == ld6Var6 || ld6Var == ld6Var5)) || (ld6Var = ew3Var3.u) == ld6Var4 || m != null) ? z3 : z7;
                    kg kgVar = j0;
                    long j7 = 33;
                    if (!z5) {
                        if (z13) {
                            i();
                            return;
                        }
                        X = z3;
                        i0 = z3;
                        handler.postDelayed(kgVar, 33L);
                        return;
                    }
                    if (!z12 || (ld6Var != ld6Var6 && ld6Var != ld6Var5)) {
                        j7 = 50;
                    }
                    X = z3;
                    i0 = z3;
                    handler.postDelayed(kgVar, j7);
                    return;
                }
                return;
            }
            z5 = z2;
            ji8Var2 = ji8Var6;
            str = null;
            ji8Var = ji8Var4;
        }
        tw3Var.w = str;
        tw3Var.C = tt3.o0(O, p45.a) ? Z : (rc8Var == null || rc8Var.b.b()) ? b0 : a0;
        for (int i5 = r18; i5 < 5; i5++) {
            strArr[i5] = null;
        }
        z6 = p;
        handler = c;
        if (z6) {
            p = r18;
            handler.postDelayed(new kg((byte) 7), 80L);
            tw3Var.b = 0.0f;
        }
        if (m != null) {
            z7 = r18;
            ji8Var3 = ji8Var2;
            j3 = j2;
        }
        if (r) {
            t();
        }
        my3Var = k;
        if (my3Var != null) {
        }
        my3Var2 = m;
        if (my3Var2 != null) {
        }
        if (ji8Var.b(j3)) {
        }
        z9 = tw3Var.c;
        ld6 ld6Var42 = ld6.h0;
        ld6 ld6Var52 = ld6.j0;
        ld6 ld6Var62 = ld6.i0;
        if (!z9) {
        }
        if (!z8) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [ek1] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public static void l(nh6 nh6Var) {
        wc5 wc5Var;
        CharSequence charSequence;
        wc5 wc5Var2;
        CharSequence charSequence2;
        wc5 wc5Var3;
        Uri uri;
        fc5 fc5VarA = nh6Var.a();
        ?? string = 0;
        string = 0;
        string = 0;
        String str = fc5VarA != null ? fc5VarA.a : null;
        boolean zO0 = tt3.o0(str, B);
        boolean z2 = false;
        tw3 tw3Var = i;
        if (!zO0) {
            B = str;
            String str2 = A;
            if (str2 != null && !str2.equals(str)) {
                A = null;
            }
            tw3Var.G = SystemClock.uptimeMillis() + 3000;
            tw3Var.F = SystemClock.uptimeMillis();
            yi8 yi8Var = S;
            if (yi8Var != null) {
                yi8Var.j(null);
            }
            if (fc5VarA == null || (wc5Var3 = fc5VarA.d) == null || (uri = wc5Var3.n) == null) {
                tw3Var.j = null;
                J = null;
                s(false);
            } else {
                S = rr5.Y(d, null, null, new d7((Object) uri, (ek1) string, (byte) 8), 3);
            }
            w(fc5VarA);
            R = -1;
        }
        String string2 = (fc5VarA == null || (wc5Var2 = fc5VarA.d) == null || (charSequence2 = wc5Var2.a) == null) ? null : charSequence2.toString();
        if (string2 == null) {
            string2 = "";
        }
        if (fc5VarA != null && (wc5Var = fc5VarA.d) != null && (charSequence = wc5Var.b) != null) {
            string = charSequence.toString();
        }
        String str3 = string != 0 ? string : "";
        if (!string2.equals(tw3Var.g) || !str3.equals(tw3Var.h)) {
            tw3Var.g = string2;
            tw3Var.h = str3;
            if (str3.length() != 0) {
                string2 = u06.n(string2, " - ", str3);
            }
            tw3Var.i = string2;
        }
        tw3Var.v = nh6Var.f0();
        if (nh6Var.s() && (nh6Var.i() == 3 || nh6Var.i() == 2)) {
            z2 = true;
        }
        if (z2 != tw3Var.c) {
            tw3Var.c = z2;
            tw3Var.F = SystemClock.uptimeMillis();
            long jUptimeMillis = SystemClock.uptimeMillis();
            boolean z3 = o42.f;
            if (z2 != z3) {
                o42.d = !z3 ? o42.d : ((((jUptimeMillis - o42.e) / 14000.0f) * 360.0f) + o42.d) % 360.0f;
                o42.e = jUptimeMillis;
                o42.f = z2;
            }
        }
        f();
        i();
    }

    public static void m() {
        try {
            Context context = a;
            if (context == null) {
                tt3.N0("app");
                throw null;
            }
            PackageManager packageManager = context.getPackageManager();
            Context context2 = a;
            if (context2 == null) {
                tt3.N0("app");
                throw null;
            }
            Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(context2.getPackageName());
            if (launchIntentForPackage == null) {
                return;
            }
            launchIntentForPackage.addFlags(270532608);
            Context context3 = a;
            if (context3 != null) {
                context3.startActivity(launchIntentForPackage);
            } else {
                tt3.N0("app");
                throw null;
            }
        } catch (RuntimeException e2) {
            Log.w("AuvalysIsland", "could not open the app", e2);
        }
    }

    public static WindowManager.LayoutParams n(RectF rectF, boolean z2) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(((int) rectF.width()) + 1, ((int) rectF.height()) + 1, 2038, z2 ? R.string.date_and_time : 16777992, -3);
        layoutParams.gravity = 8388659;
        layoutParams.x = (int) rectF.left;
        layoutParams.y = (int) rectF.top;
        layoutParams.windowAnimations = 0;
        layoutParams.setTitle(z2 ? "Auvalys island card" : "Auvalys island");
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            layoutParams.layoutInDisplayCutoutMode = 3;
            return layoutParams;
        }
        if (i2 >= 28) {
            layoutParams.layoutInDisplayCutoutMode = 1;
        }
        return layoutParams;
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean o(my3 my3Var, MotionEvent motionEvent) {
        fc5 fc5VarA;
        WindowManager.LayoutParams layoutParams;
        uw3 uw3Var;
        if (p || o) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        kg kgVar = x0;
        Handler handler = c;
        byte b2 = 1;
        if (actionMasked == 0) {
            m0 = motionEvent.getRawX();
            n0 = motionEvent.getRawY();
            SystemClock.uptimeMillis();
            o0 = false;
            p0 = false;
            q0 = false;
            handler.postDelayed(kgVar, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (actionMasked == 1) {
            handler.removeCallbacks(kgVar);
            float rawX = motionEvent.getRawX() - m0;
            float rawY = motionEvent.getRawY() - n0;
            if (q0) {
                x();
            } else if (!p0) {
                str = null;
                String str = null;
                if (o0) {
                    float f2 = -rawY;
                    Context context = a;
                    if (context == null) {
                        tt3.N0("app");
                        throw null;
                    }
                    if (f2 >= context.getResources().getDisplayMetrics().density * 20.0f && Math.abs(rawY) > Math.abs(rawX)) {
                        nh6 nh6Var = y;
                        if (nh6Var != null && (fc5VarA = nh6Var.a()) != null) {
                            str = fc5VarA.a;
                        }
                        A = str;
                        h(true);
                    } else if (!o0) {
                        int iOrdinal = g.L.ordinal();
                        if (iOrdinal == 0) {
                            WindowManager windowManager = e;
                            if (windowManager != null && k != null && !p && m == null) {
                                uw3 uw3VarC = c();
                                h = uw3VarC;
                                Context context2 = a;
                                if (context2 == null) {
                                    tt3.N0("app");
                                    throw null;
                                }
                                my3 my3Var2 = new my3(context2, true);
                                WindowManager.LayoutParams layoutParamsN = n(uw3VarC.s, true);
                                u.c(0.0f);
                                tw3 tw3Var = i;
                                tw3Var.a = 0.0f;
                                tw3Var.D = 0.0f;
                                try {
                                    windowManager.addView(my3Var2, layoutParamsN);
                                    m = my3Var2;
                                    n = layoutParamsN;
                                    q = true;
                                    nh6 nh6Var2 = y;
                                    w(nh6Var2 != null ? nh6Var2.a() : null);
                                    a(my3Var2, new gw3(my3Var2, b2));
                                    g(k, 4);
                                } catch (RuntimeException e2) {
                                    Log.w("AuvalysIsland", "card window refused", e2);
                                }
                            }
                        } else if (iOrdinal == 1) {
                            m();
                        } else {
                            if (iOrdinal != 2) {
                                k91.d();
                                return false;
                            }
                            g(my3Var, 1);
                            A();
                        }
                    }
                }
            }
            q0 = false;
        } else if (actionMasked == 2) {
            float rawX2 = motionEvent.getRawX() - m0;
            float rawY2 = motionEvent.getRawY() - n0;
            if (!o0 && (Math.abs(rawX2) > z() || Math.abs(rawY2) > z())) {
                o0 = true;
                if (!p0) {
                    handler.removeCallbacks(kgVar);
                }
                if (p0 && g.M == gy4.X) {
                    q0 = true;
                    WindowManager.LayoutParams layoutParams2 = l;
                    r0 = layoutParams2 != null ? layoutParams2.x : 0;
                    s0 = layoutParams2 != null ? layoutParams2.y : 0;
                }
            }
            if (q0 && (layoutParams = l) != null && (uw3Var = h) != null) {
                float f3 = uw3Var.g;
                float f4 = uw3Var.f;
                int i2 = (int) (f4 + f3);
                layoutParams.x = v62.B((int) (r0 + rawX2), -i2, Math.max(0, (C - layoutParams.width) + i2));
                layoutParams.y = g.b() ? 0 : v62.B((int) (s0 + rawY2), 0, Math.max(0, D - layoutParams.height));
                t0 = Float.valueOf((uw3Var.c / 2.0f) + layoutParams.x + f4 + f3);
                u0 = Float.valueOf(layoutParams.y + f4);
                h = c();
                try {
                    WindowManager windowManager2 = e;
                    if (windowManager2 != null) {
                        windowManager2.updateViewLayout(my3Var, layoutParams);
                        return true;
                    }
                } catch (Throwable unused) {
                }
            }
        } else if (actionMasked == 3) {
            handler.removeCallbacks(kgVar);
            if (q0) {
                x();
            }
            q0 = false;
            return true;
        }
        return true;
    }

    public static void p() {
        yi8 yi8Var = T;
        ek1 ek1Var = null;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        T = rr5.Y(d, null, null, new d7(i.j, c(), ek1Var, (byte) 9), 3);
    }

    public static void q(View view) {
        DisplayCutout displayCutout;
        Object next;
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null || (displayCutout = rootWindowInsets.getDisplayCutout()) == null) {
            return;
        }
        List boundingRects = displayCutout.getBoundingRects();
        boundingRects.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : boundingRects) {
            Rect rect = (Rect) obj;
            if (rect.width() <= C / 2 && rect.top < D / 4) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int i2 = ((Rect) next).top;
                do {
                    Object next2 = it.next();
                    int i3 = ((Rect) next2).top;
                    if (i2 > i3) {
                        next = next2;
                        i2 = i3;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Rect rect2 = (Rect) next;
        RectF rectF = rect2 != null ? new RectF(rect2) : null;
        I = rectF;
        H = rectF != null ? rectF.centerX() : Float.NaN;
    }

    public static void r() {
        Context context = a;
        if (context == null) {
            tt3.N0("app");
            throw null;
        }
        String string = context.getString(ai.onnxruntime.R.string.island_lyrics_loading);
        string.getClass();
        Z = string;
        Context context2 = a;
        if (context2 == null) {
            tt3.N0("app");
            throw null;
        }
        String string2 = context2.getString(ai.onnxruntime.R.string.island_lyrics_unsynced);
        string2.getClass();
        a0 = string2;
        Context context3 = a;
        if (context3 == null) {
            tt3.N0("app");
            throw null;
        }
        String string3 = context3.getString(ai.onnxruntime.R.string.island_lyrics_none);
        string3.getClass();
        b0 = string3;
    }

    public static void s(boolean z2) {
        Object tg7Var;
        Context context;
        ew3 ew3Var = g;
        hn1 hn1Var = J;
        boolean zB = b();
        try {
            context = a;
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (context == null) {
            tt3.N0("app");
            throw null;
        }
        tg7Var = Integer.valueOf(context.getColor(ai.onnxruntime.R.color.accent));
        if (tg7Var instanceof tg7) {
            tg7Var = -854793;
        }
        int iIntValue = ((Number) tg7Var).intValue();
        dw3 dw3VarW = n72.W(ew3Var, hn1Var, zB, (s55.E(Color.blue(iIntValue)) * 0.0722f) + ((s55.E(Color.green(iIntValue)) * 0.7152f) + (s55.E(Color.red(iIntValue)) * 0.2126f)) >= 0.2f ? iIntValue : -854793, k0);
        tw3 tw3Var = i;
        if (z2 || L == null) {
            K = dw3VarW;
            L = null;
            tw3Var.getClass();
            tw3Var.p = dw3VarW;
            return;
        }
        K = tw3Var.p;
        L = dw3VarW;
        M = SystemClock.uptimeMillis();
        i();
    }

    public static void t() {
        if (k == null) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (u.b(jUptimeMillis) || s.b(jUptimeMillis) || p || m != null) {
            r = true;
            return;
        }
        r = false;
        uw3 uw3VarC = c();
        h = uw3VarC;
        WindowManager windowManager = e;
        if (windowManager == null) {
            return;
        }
        WindowManager.LayoutParams layoutParams = l;
        if (layoutParams != null) {
            RectF rectF = uw3VarC.t;
            layoutParams.x = (int) rectF.left;
            layoutParams.y = (int) rectF.top;
            layoutParams.width = ((int) rectF.width()) + 1;
            layoutParams.height = ((int) rectF.height()) + 1;
            try {
                windowManager.updateViewLayout(k, layoutParams);
            } catch (Throwable unused) {
            }
        }
        my3 my3Var = k;
        if (my3Var != null) {
            my3Var.invalidate();
        }
    }

    public static void u() {
        kg kgVar = U;
        Handler handler = c;
        handler.removeCallbacks(kgVar);
        handler.removeCallbacks(V);
        WindowManager windowManager = e;
        my3 my3Var = m;
        if (my3Var != null && windowManager != null) {
            try {
                windowManager.removeViewImmediate(my3Var);
            } catch (Throwable unused) {
            }
        }
        my3 my3Var2 = k;
        if (my3Var2 != null && windowManager != null) {
            try {
                windowManager.removeViewImmediate(my3Var2);
            } catch (Throwable unused2) {
            }
        }
        m = null;
        k = null;
        g0 = false;
        q = false;
        p = false;
        o = false;
        u.c(0.0f);
        tw3 tw3Var = i;
        tw3Var.a = 0.0f;
        tw3Var.D = 0.0f;
        t0 = null;
        u0 = null;
    }

    public static void v(int i2) {
        Handler handler = c;
        kg kgVar = V;
        handler.removeCallbacks(kgVar);
        if (m == null || i.s != null) {
            return;
        }
        handler.postDelayed(kgVar, (long) ((v62.A(g.K, 2.0f, 15.0f) + i2) * 1000.0f));
    }

    public static void w(fc5 fc5Var) {
        String str;
        ew3 ew3Var;
        boolean z2;
        ld6 ld6Var;
        String str2;
        ld6 ld6Var2;
        byte b2 = 0;
        boolean z3 = true;
        ld6 ld6Var3 = ld6.j0;
        ld6 ld6Var4 = ld6.i0;
        ek1 ek1Var = null;
        if (fc5Var == null || (str2 = fc5Var.a) == null) {
            str = null;
        } else {
            ew3 ew3Var2 = g;
            str = str2 + "|" + (ew3Var2.H && ((ld6Var2 = ew3Var2.u) == ld6Var4 || ld6Var2 == ld6Var3 || m != null));
        }
        if (tt3.o0(str, Q)) {
            return;
        }
        Q = str;
        yi8 yi8Var = P;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        N = null;
        O = p45.a;
        if (fc5Var == null || !(z2 = (ew3Var = g).H)) {
            return;
        }
        if (!z2 || ((ld6Var = ew3Var.u) != ld6Var4 && ld6Var != ld6Var3 && m == null)) {
            z3 = false;
        }
        P = rr5.Y(d, null, null, new mw3(fc5Var, z3, ek1Var, b2), 3);
    }

    public static void x() {
        uw3 uw3Var = h;
        if (uw3Var == null) {
            return;
        }
        float f2 = uw3Var.f;
        if (l == null) {
            return;
        }
        float f3 = r2.x + f2 + uw3Var.g;
        float f4 = C - uw3Var.c;
        if (f4 < 1.0f) {
            f4 = 1.0f;
        }
        xc7 xc7Var = new xc7();
        float fA = v62.A(((f3 - (g.P * uw3Var.b)) / (f4 / 2.0f)) - 1.0f, -1.0f, 1.0f);
        xc7Var.X = fA;
        if (Math.abs(fA) < 0.04f) {
            xc7Var.X = 0.0f;
        }
        rr5.Y(d, null, null, new nw3(xc7Var, v62.A(((r2.y + f2) - E) / G, -60.0f, 700.0f), null), 3);
    }

    public static void y(my3 my3Var, WindowManager.LayoutParams layoutParams, boolean z2) {
        if (my3Var == null || layoutParams == null) {
            return;
        }
        int i2 = layoutParams.flags;
        int i3 = z2 ? i2 & (-17) : i2 | 16;
        if (i3 == i2) {
            return;
        }
        layoutParams.flags = i3;
        try {
            WindowManager windowManager = e;
            if (windowManager != null) {
                windowManager.updateViewLayout(my3Var, layoutParams);
            }
        } catch (Throwable unused) {
        }
    }

    public static float z() {
        if (a != null) {
            return ViewConfiguration.get(r0).getScaledTouchSlop();
        }
        tt3.N0("app");
        throw null;
    }
}
