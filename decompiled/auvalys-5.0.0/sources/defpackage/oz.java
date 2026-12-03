package defpackage;

import ai.onnxruntime.R;
import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Looper;
import android.provider.MediaStore;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.Window;
import android.view.accessibility.AccessibilityManager;
import android.webkit.CookieManager;
import android.webkit.WebView;
import androidx.core.content.FileProvider;
import com.auvalys.music.feature.about.LookFileProvider;
import java.io.EOFException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class oz {
    public static hl3 A;
    public static hl3 B;
    public static AudioManager a;
    public static final ce1 d;
    public static final ce1 i;
    public static final ce1 l;
    public static final ce1 m;
    public static final ce1 p;
    public static final bf3 z;
    public static final ce1 b = new ce1(1743573694, false, new je1(7));
    public static final ce1 c = new ce1(1528744541, false, new je1(8));
    public static final ce1 e = new ce1(-259464276, false, new wa1(12));
    public static final ce1 f = new ce1(1148792463, false, new je1(29));
    public static final ce1 g = new ce1(-1676990949, false, new ie1(0));
    public static final ce1 h = new ce1(1972460859, false, new ie1(1));
    public static final ce1 j = new ce1(-334585503, false, new wa1(13));
    public static final ce1 k = new ce1(-1387918923, false, new wa1(14));
    public static final ce1 n = new ce1(1998772270, false, new me1(9));
    public static final ce1 o = new ce1(-1284070177, false, new me1(10));
    public static final ln0 q = new ln0((byte) 6, "CLOSED", false);
    public static final int[] r = {0, 1, 3, 7, 14, 30, 50, 100, 365, 1000};
    public static final int[] s = {R.string.you_flame_0, R.string.you_flame_1, R.string.you_flame_2, R.string.you_flame_3, R.string.you_flame_4, R.string.you_flame_5, R.string.you_flame_6, R.string.you_flame_7, R.string.you_flame_8, R.string.you_flame_9};
    public static final o4 t = new o4(Boolean.TRUE, (byte) 1);
    public static final byte[] u = {0, 0, 0, 1};
    public static final float[] v = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    public static final Object w = new Object();
    public static int[] x = new int[10];
    public static final tx7[] y = new tx7[0];

    static {
        byte b2 = 11;
        d = new ce1(159075366, false, new wa1(b2));
        byte b3 = 2;
        i = new ce1(46704474, false, new ie1(b3));
        byte b4 = 3;
        l = new ce1(-1631928495, false, new ie1(b4));
        m = new ce1(619791817, false, new he1(b4));
        p = new ce1(2006214367, false, new me1(b2));
        z = new bf3(b3);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A(String str, boolean z2, boolean z3, hl3 hl3Var, f13 f13Var, lf1 lf1Var, int i2, int i3) {
        int i4;
        boolean z4;
        int i5;
        boolean z5;
        int i6;
        hl3 hl3Var2;
        hl3 hl3Var3;
        zb7 zb7VarU;
        boolean z6;
        hl3 hl3Var4;
        boolean z7;
        boolean z8;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-2089223942);
        if ((i2 & 6) == 0) {
            i4 = (b33Var.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i7 = i3 & 2;
        if (i7 != 0) {
            i4 |= 48;
        } else {
            if ((i2 & 48) == 0) {
                z4 = z2;
                i4 |= b33Var.h(z4) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 == 0) {
                i4 |= 384;
            } else {
                if ((i2 & 384) == 0) {
                    z5 = z3;
                    i4 |= b33Var.h(z5) ? 256 : 128;
                }
                i6 = i3 & 8;
                if (i6 == 0) {
                    if ((i2 & 3072) == 0) {
                        hl3Var2 = hl3Var;
                        i4 |= b33Var.g(hl3Var2) ? 2048 : 1024;
                    }
                    if ((i2 & 24576) == 0) {
                        i4 |= b33Var.i(f13Var) ? 16384 : 8192;
                    }
                    boolean z9 = true;
                    if (b33Var.S(i4 & 1, (i4 & 9363) == 9362)) {
                        b33Var.V();
                        hl3Var3 = hl3Var2;
                    } else {
                        if (i7 != 0) {
                            z4 = true;
                        }
                        if (i5 != 0) {
                            z5 = false;
                        }
                        hl3 hl3Var5 = i6 != 0 ? null : hl3Var2;
                        k76 k76Var = (k76) b33Var.k(i89.a);
                        Object objP = b33Var.P();
                        if (objP == kf1.a) {
                            objP = fo0.h(b33Var);
                        }
                        aq5 aq5Var = (aq5) objP;
                        il5 il5Var = il5.b;
                        ll5 ll5VarH = bi1.h(rr5.B(k02.N(l68.h(l68.f(il5Var, 1.0f), 56.0f), aq5Var, 0.0f, 0.0f, b33Var, 54, 6), hk7.a(50)), z4 ? k76Var.h : p81.c(k76Var.h, 0.45f), z);
                        if (!z4 || z5) {
                            z6 = true;
                            z9 = false;
                        } else {
                            z6 = true;
                        }
                        ll5 ll5VarY = eh9.Y(ll5VarH, aq5Var, null, z9, null, null, f13Var, 24);
                        el7 el7VarA = cl7.a(rw.g, t.t0, b33Var, 54);
                        int iHashCode = Long.hashCode(b33Var.U);
                        sb6 sb6VarM = b33Var.m();
                        ll5 ll5VarB = bi1.B(b33Var, ll5VarY);
                        ff1.l.getClass();
                        b33Var.e0();
                        if (b33Var.T) {
                            b33Var.l(p74.W0);
                        } else {
                            b33Var.n0();
                        }
                        nl8.B(b33Var, t.O0, el7VarA);
                        nl8.B(b33Var, t.N0, sb6VarM);
                        nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                        nl8.y(b33Var);
                        nl8.B(b33Var, t.M0, ll5VarB);
                        if (z5) {
                            b33Var.b0(-1237781978);
                            z8 = z6;
                            r55.b(null, 22.0f, k76Var.j, b33Var, 48, 1);
                            b33Var.q(false);
                            hl3Var4 = hl3Var5;
                        } else {
                            b33Var.b0(-1237698216);
                            if (hl3Var5 != null) {
                                b33Var.b0(-1237672486);
                                hl3 hl3Var6 = hl3Var5;
                                z7 = false;
                                fi3.a(hl3Var6, null, l68.m(il5Var, 22.0f), k76Var.j, b33Var, ((i4 >> 9) & 14) | 432, 0);
                                hl3Var4 = hl3Var6;
                                b33Var = b33Var;
                                d6.j(b33Var, l68.o(il5Var, 10.0f));
                                b33Var.q(false);
                            } else {
                                hl3Var4 = hl3Var5;
                                z7 = false;
                                b33Var.b0(-1237532180);
                                b33Var.q(false);
                            }
                            int i8 = i4 & 14;
                            b33 b33Var2 = b33Var;
                            z8 = true;
                            z69.b(str, null, k76Var.j, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89.a(((dh9) b33Var.k(i89.b)).d, 0L, 0L, ax2.k0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var2, i8, 24960, 110586);
                            b33Var = b33Var2;
                            b33Var.q(z7);
                        }
                        b33Var.q(z8);
                        hl3Var3 = hl3Var4;
                    }
                    boolean z10 = z4;
                    boolean z11 = z5;
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                        zb7VarU.d = new gr2(str, z10, z11, hl3Var3, f13Var, i2, i3);
                        return;
                    }
                    return;
                }
                i4 |= 3072;
                hl3Var2 = hl3Var;
                if ((i2 & 24576) == 0) {
                }
                boolean z92 = true;
                if (b33Var.S(i4 & 1, (i4 & 9363) == 9362)) {
                }
                boolean z102 = z4;
                boolean z112 = z5;
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            z5 = z3;
            i6 = i3 & 8;
            if (i6 == 0) {
            }
            hl3Var2 = hl3Var;
            if ((i2 & 24576) == 0) {
            }
            boolean z922 = true;
            if (b33Var.S(i4 & 1, (i4 & 9363) == 9362)) {
            }
            boolean z1022 = z4;
            boolean z1122 = z5;
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        z4 = z2;
        i5 = i3 & 4;
        if (i5 == 0) {
        }
        z5 = z3;
        i6 = i3 & 8;
        if (i6 == 0) {
        }
        hl3Var2 = hl3Var;
        if ((i2 & 24576) == 0) {
        }
        boolean z9222 = true;
        if (b33Var.S(i4 & 1, (i4 & 9363) == 9362)) {
        }
        boolean z10222 = z4;
        boolean z11222 = z5;
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static t3 A0(j86 j86Var) {
        j86Var.i();
        return new t3(j86Var.e(6), j86Var.e(6), j86Var.e(3) - 1);
    }

    public static final void B(String str, f13 f13Var, lf1 lf1Var, int i2) {
        int i3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1125207867);
        if ((i2 & 6) == 0) {
            i3 = i2 | (b33Var.g(str) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.i(f13Var) ? 32 : 16;
        }
        int i4 = i3;
        if (b33Var.S(i4 & 1, (i4 & 19) != 18)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP;
            ll5 ll5VarY = eh9.Y(rr5.B(k02.N(l68.h(l68.f(il5.b, 1.0f), 52.0f), aq5Var, 0.0f, 0.0f, b33Var, 54, 6), hk7.a(50)), aq5Var, null, false, null, null, f13Var, 28);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarY);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            z69.b(str, null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89.a(((dh9) b33Var.k(i89.b)).d, 0L, 0L, ax2.k0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var, i4 & 14, 24576, 114682);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new qq8((Object) str, (Object) f13Var, i2, (byte) 5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static cs5 B0(j86 j86Var, boolean z2, int i2, cs5 cs5Var) {
        int[] iArr;
        int i3;
        int i4;
        int i5;
        boolean z3;
        boolean zD;
        int iE;
        int i6;
        int[] iArr2 = new int[6];
        if (z2) {
            int iE2 = j86Var.e(2);
            zD = j86Var.d();
            iE = j86Var.e(5);
            i6 = 0;
            for (int i7 = 0; i7 < 32; i7++) {
                if (j86Var.d()) {
                    i6 |= 1 << i7;
                }
            }
            for (int i8 = 0; i8 < 6; i8++) {
                iArr2[i8] = j86Var.e(8);
            }
            i3 = iE2;
        } else {
            if (cs5Var == null) {
                iArr = iArr2;
                i3 = 0;
                i4 = 0;
                i5 = 0;
                z3 = false;
                int iE3 = j86Var.e(8);
                int i9 = 0;
                for (int i10 = 0; i10 < i2; i10++) {
                    if (j86Var.d()) {
                        i9 += 88;
                    }
                    if (j86Var.d()) {
                        i9 += 8;
                    }
                }
                j86Var.j(i9);
                if (i2 > 0) {
                    j86Var.j((8 - i2) * 2);
                }
                return new cs5(i3, i4, i5, iE3, z3, iArr);
            }
            int i11 = cs5Var.a;
            zD = cs5Var.b;
            iE = cs5Var.c;
            i6 = cs5Var.d;
            iArr2 = cs5Var.e;
            i3 = i11;
        }
        iArr = iArr2;
        z3 = zD;
        i4 = iE;
        i5 = i6;
        int iE32 = j86Var.e(8);
        int i92 = 0;
        while (i10 < i2) {
        }
        j86Var.j(i92);
        if (i2 > 0) {
        }
        return new cs5(i3, i4, i5, iE32, z3, iArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x05eb  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x05fc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x03ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void C(wp7 wp7Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        il5 il5Var;
        float f2;
        Object obj;
        do3 do3Var;
        rb2 rb2Var;
        ne1 ne1Var;
        ne1 ne1Var2;
        rb2 rb2Var2;
        bq bqVar;
        Object obj2;
        int i3;
        final zq5 zq5Var;
        zq5 zq5Var2;
        boolean z2;
        final Context context;
        im1 im1Var;
        Object obj3;
        n48 n48Var;
        Context context2;
        boolean z3;
        zq5 zq5Var3;
        Context context3;
        int i4;
        Object obj4;
        im1 im1Var2;
        bq bqVar2;
        g48 g48Var;
        g48 g48Var2;
        final wp7 wp7Var2 = wp7Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1299386970);
        int i5 = i2 | (b33Var2.i(wp7Var2) ? 4 : 2);
        if (b33Var2.S(i5 & 1, (i5 & 3) != 2)) {
            n72.e(0, b33Var2);
            final bq bqVar3 = wp7Var2.a;
            Context context4 = bqVar3.a;
            final boolean zO0 = tt3.o0(wp7Var2.d.get("mode"), "switch");
            Object objP = b33Var2.P();
            k48 k48Var = k48.a;
            Object obj5 = kf1.a;
            if (objP == obj5) {
                objP = n62.N(k48Var);
                b33Var2.k0(objP);
            }
            final zq5 zq5Var4 = (zq5) objP;
            Object objP2 = b33Var2.P();
            if (objP2 == obj5) {
                objP2 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP2);
            }
            final zq5 zq5Var5 = (zq5) objP2;
            Object objP3 = b33Var2.P();
            if (objP3 == obj5) {
                objP3 = n62.N(null);
                b33Var2.k0(objP3);
            }
            zq5 zq5Var6 = (zq5) objP3;
            Object objP4 = b33Var2.P();
            if (objP4 == obj5) {
                objP4 = mj7.s0(b33Var2);
                b33Var2.k0(objP4);
            }
            final im1 im1Var3 = (im1) objP4;
            Object objP5 = b33Var2.P();
            if (objP5 == obj5) {
                objP5 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP5);
            }
            final zq5 zq5Var7 = (zq5) objP5;
            Object objP6 = b33Var2.P();
            if (objP6 == obj5) {
                objP6 = new xq7(zq5Var6, (byte) 13);
                b33Var2.k0(objP6);
            }
            mj7.R(dj9.a, (h13) objP6, b33Var2);
            boolean z4 = ((Boolean) zq5Var5.getValue()).booleanValue() && (((n48) zq5Var4.getValue()) instanceof l48);
            Object objP7 = b33Var2.P();
            if (objP7 == obj5) {
                objP7 = new f37(zq5Var6, (byte) 25);
                b33Var2.k0(objP7);
            }
            sd0.a(z4, (f13) objP7, b33Var2, 48, 0);
            mp2 mp2Var = l68.c;
            rb2 rb2Var3 = i89.a;
            long j2 = ((k76) b33Var2.k(rb2Var3)).a;
            bf3 bf3Var = z;
            ll5 ll5VarH = bi1.h(mp2Var, j2, bf3Var);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarH);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z5 = b33Var2.T;
            do3 do3Var2 = p74.W0;
            if (z5) {
                b33Var2.l(do3Var2);
            } else {
                b33Var2.n0();
            }
            ne1 ne1Var3 = t.O0;
            nl8.B(b33Var2, ne1Var3, ka1VarA);
            ne1 ne1Var4 = t.N0;
            nl8.B(b33Var2, ne1Var4, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var5 = t.P0;
            nl8.B(b33Var2, ne1Var5, numValueOf);
            nl8.y(b33Var2);
            ne1 ne1Var6 = t.M0;
            nl8.B(b33Var2, ne1Var6, ll5VarB);
            zt5 zt5Var = (zt5) b33Var2.k(cu5.a);
            il5 il5Var2 = il5.b;
            ll5 ll5VarF0 = rr5.f0(bi1.O(l68.f(il5Var2, 1.0f), bi1.m), 4.0f);
            mb0 mb0Var = t.t0;
            el7 el7VarA = cl7.a(rw.c, mb0Var, b33Var2, 48);
            int iHashCode2 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM2 = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarF0);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var2);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var3, el7VarA);
            nl8.B(b33Var2, ne1Var4, sb6VarM2);
            fo0.t(iHashCode2, b33Var2, ne1Var5, b33Var2);
            nl8.B(b33Var2, ne1Var6, ll5VarB2);
            yq yqVar = wp7Var2.f;
            boolean zI = b33Var2.i(zt5Var);
            Object objP8 = b33Var2.P();
            byte b2 = 14;
            if (zI || objP8 == obj5) {
                objP8 = new yq(zt5Var, b2);
                b33Var2.k0(objP8);
            }
            rw.d(yqVar, (f13) objP8, null, b33Var2, 0, 4);
            dt1.E(l68.m(il5Var2, 26.0f), b33Var2, 6);
            d6.j(b33Var2, l68.o(il5Var2, 12.0f));
            String strI = un9.i(zO0 ? R.string.account_switch_channel : R.string.account_sign_in_title, b33Var2);
            rb2 rb2Var4 = i89.b;
            z69.b(strI, null, ((k76) b33Var2.k(rb2Var3)).e, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89.a(((dh9) b33Var2.k(rb2Var4)).b, 0L, hk8.h(20), ax2.l0, null, null, null, 0L, null, 0, hk8.h(26), null, 0, 16646137), b33Var2, 0, 24576, 114682);
            b33 b33Var3 = b33Var2;
            b33Var3.q(true);
            if ((((n48) zq5Var4.getValue()) instanceof k48) || (((n48) zq5Var4.getValue()) instanceof m48) || (((n48) zq5Var4.getValue()) instanceof i48)) {
                b33Var3.b0(688073262);
                il5Var = il5Var2;
                f2 = 1.0f;
                dz6.d(l68.h(l68.f(il5Var2, 1.0f), 2.0f), -281474976710656L, 0L, 0, 0.0f, b33Var3, 438);
                b33Var3 = b33Var3;
                b33Var3.q(false);
            } else {
                fo0.C(2.0f, 688219241, b33Var3, b33Var3, il5Var2);
                b33Var3.q(false);
                il5Var = il5Var2;
                f2 = 1.0f;
            }
            ll5 ll5VarH2 = bi1.h(rr5.B(rr5.g0(l68.f(new e84(f2, true), f2), 16.0f, 8.0f), hk7.b(24.0f)), ((k76) b33Var3.k(rb2Var3)).b, bf3Var);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode3 = Long.hashCode(b33Var3.U);
            sb6 sb6VarM3 = b33Var3.m();
            ll5 ll5VarB3 = bi1.B(b33Var3, ll5VarH2);
            b33Var3.e0();
            if (b33Var3.T) {
                b33Var3.l(do3Var2);
            } else {
                b33Var3.n0();
            }
            nl8.B(b33Var3, ne1Var3, b85VarC);
            nl8.B(b33Var3, ne1Var4, sb6VarM3);
            fo0.t(iHashCode3, b33Var3, ne1Var5, b33Var3);
            nl8.B(b33Var3, ne1Var6, ll5VarB3);
            int i6 = i5 & 14;
            boolean zI2 = b33Var3.i(im1Var3) | b33Var3.i(context4) | b33Var3.i(bqVar3) | (i6 == 4 || b33Var3.i(wp7Var2)) | b33Var3.h(zO0);
            Object objP9 = b33Var3.P();
            if (zI2) {
                obj = obj5;
            } else {
                obj = obj5;
                if (objP9 != obj) {
                    rb2Var2 = rb2Var3;
                    ne1Var = ne1Var5;
                    do3Var = do3Var2;
                    context = context4;
                    im1Var = im1Var3;
                    ne1Var2 = ne1Var3;
                    zq5Var2 = zq5Var4;
                    rb2Var = rb2Var4;
                    i3 = 6;
                    bqVar = bqVar3;
                    z2 = zO0;
                    obj3 = objP9;
                    obj2 = obj;
                    zq5Var = zq5Var6;
                }
                im1 im1Var4 = im1Var;
                b33 b33Var4 = b33Var3;
                yd5.a((h13) obj3, mp2Var, null, b33Var4, 48, 4);
                n48Var = (n48) zq5Var2.getValue();
                if (!tt3.o0(n48Var, k48Var)) {
                    b33Var4.b0(-1922058312);
                    k(l6a.f, b33Var4, i3);
                    b33Var4.q(false);
                } else if (tt3.o0(n48Var, j48.a)) {
                    b33Var4.b0(-1922048290);
                    k(rw.Y(-1555311791, new t50(zq5Var2, zq5Var, (byte) 3), b33Var4), b33Var4, i3);
                    b33Var4.q(false);
                } else {
                    if (tt3.o0(n48Var, i48.a) || tt3.o0(n48Var, m48.a)) {
                        context2 = context;
                        z3 = z2;
                        zq5Var3 = zq5Var;
                        b33Var4.b0(-1922015461);
                        k(l6a.g, b33Var4, i3);
                        b33Var4.q(false);
                    } else if (n48Var instanceof h48) {
                        b33Var4.b0(-1922006735);
                        String strI2 = un9.i(R.string.account_login_failed_title, b33Var4);
                        String strJ = un9.j(R.string.account_login_failed, new Object[]{((h48) n48Var).a}, b33Var4);
                        String strI3 = un9.i(R.string.retry, b33Var4);
                        boolean zH = b33Var4.h(z2);
                        Object objP10 = b33Var4.P();
                        if (zH || objP10 == obj2) {
                            objP10 = new xu(z2, (Object) zq5Var2, (Object) zq5Var, (byte) 9);
                            b33Var4.k0(objP10);
                        }
                        List listY = r55.Y(new d22(strI3, false, false, (f13) objP10, 124));
                        Object objP11 = b33Var4.P();
                        if (objP11 == obj2) {
                            objP11 = new su7((byte) 18);
                            b33Var4.k0(objP11);
                        }
                        zq5Var3 = zq5Var;
                        context2 = context;
                        z3 = z2;
                        s22.a(strI2, strJ, listY, (f13) objP11, null, false, null, b33Var4, 199680, 80);
                        b33Var4 = b33Var4;
                        b33Var4.q(false);
                        zq5Var2 = zq5Var2;
                    } else {
                        context2 = context;
                        z3 = z2;
                        zq5Var3 = zq5Var;
                        b33Var4.b0(547960770);
                        b33Var4.q(false);
                    }
                    boolean z6 = true;
                    b33Var4.q(true);
                    if (z3) {
                        wp7Var2 = wp7Var;
                        context3 = context2;
                        i4 = i6;
                        obj4 = obj2;
                        im1Var2 = im1Var4;
                        bqVar2 = bqVar;
                        g48Var = null;
                        b33Var = b33Var4;
                        b33Var.b0(694310462);
                        b33Var.q(false);
                    } else {
                        b33Var4.b0(693704722);
                        il5 il5Var3 = il5Var;
                        ll5 ll5VarG0 = rr5.g0(bi1.O(l68.f(il5Var3, 1.0f), bi1.o), 24.0f, 12.0f);
                        el7 el7VarA2 = cl7.a(rw.g, mb0Var, b33Var4, 54);
                        int iHashCode4 = Long.hashCode(b33Var4.U);
                        sb6 sb6VarM4 = b33Var4.m();
                        ll5 ll5VarB4 = bi1.B(b33Var4, ll5VarG0);
                        b33Var4.e0();
                        if (b33Var4.T) {
                            b33Var4.l(do3Var);
                        } else {
                            b33Var4.n0();
                        }
                        nl8.B(b33Var4, ne1Var2, el7VarA2);
                        nl8.B(b33Var4, ne1Var4, sb6VarM4);
                        fo0.t(iHashCode4, b33Var4, ne1Var, b33Var4);
                        nl8.B(b33Var4, ne1Var6, ll5VarB4);
                        e86 e86Var = di3.a;
                        g48Var = null;
                        rb2 rb2Var5 = rb2Var2;
                        b33 b33Var5 = b33Var4;
                        fi3.a(wl1.f(null, "lock"), null, l68.m(il5Var3, 16.0f), ((k76) b33Var4.k(rb2Var5)).f, b33Var5, 432, 0);
                        String strN = fo0.n(6.0f, R.string.account_reassure, b33Var5, b33Var5, il5Var3);
                        b89 b89VarA = b89.a(((dh9) b33Var5.k(rb2Var)).j, 0L, 0L, ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211);
                        long j3 = ((k76) b33Var5.k(rb2Var5)).f;
                        obj4 = obj2;
                        i4 = i6;
                        wp7Var2 = wp7Var;
                        im1Var2 = im1Var4;
                        context3 = context2;
                        bqVar2 = bqVar;
                        z69.b(strN, null, j3, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89VarA, b33Var5, 0, 0, 131066);
                        b33Var = b33Var5;
                        b33Var.q(true);
                        b33Var.q(false);
                    }
                    b33Var.q(true);
                    n48 n48Var2 = (n48) zq5Var2.getValue();
                    g48Var2 = n48Var2 instanceof g48 ? (g48) n48Var2 : g48Var;
                    if (g48Var2 == null) {
                        b33Var.b0(-491054816);
                        b33Var.q(false);
                    } else {
                        b33Var.b0(-491054815);
                        List list = g48Var2.a;
                        Object objP12 = b33Var.P();
                        if (objP12 == obj4) {
                            objP12 = new f37(zq5Var2, (byte) 26);
                            b33Var.k0(objP12);
                        }
                        f13 f13Var = (f13) objP12;
                        boolean zI3 = b33Var.i(im1Var2) | b33Var.i(bqVar2) | b33Var.i(context3);
                        if (i4 != 4 && !b33Var.i(wp7Var2)) {
                            z6 = false;
                        }
                        boolean zI4 = zI3 | z6 | b33Var.i(g48Var2);
                        Object objP13 = b33Var.P();
                        if (zI4 || objP13 == obj4) {
                            mv3 mv3Var = new mv3(g48Var2, im1Var2, zq5Var2, bqVar2, context3, wp7Var2, zq5Var3, (byte) 6);
                            b33Var.k0(mv3Var);
                            objP13 = mv3Var;
                        }
                        h(list, f13Var, (h13) objP13, b33Var, 48);
                        b33Var.q(false);
                    }
                }
                context2 = context;
                z3 = z2;
                zq5Var3 = zq5Var;
                boolean z62 = true;
                b33Var4.q(true);
                if (z3) {
                }
                b33Var.q(true);
                n48 n48Var22 = (n48) zq5Var2.getValue();
                if (n48Var22 instanceof g48) {
                }
                if (g48Var2 == null) {
                }
            }
            rb2Var2 = rb2Var3;
            ne1Var = ne1Var5;
            do3Var = do3Var2;
            ne1Var2 = ne1Var3;
            obj2 = obj;
            zq5Var = zq5Var6;
            rb2Var = rb2Var4;
            i3 = 6;
            context = context4;
            obj3 = new h13() { // from class: y38
                @Override // defpackage.h13
                public final Object b(Object obj6) {
                    Context context5 = (Context) obj6;
                    context5.getClass();
                    WebView webView = new WebView(context5);
                    webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                    webView.getSettings().setJavaScriptEnabled(true);
                    webView.getSettings().setDomStorageEnabled(true);
                    webView.getSettings().setSupportZoom(true);
                    webView.getSettings().setBuiltInZoomControls(true);
                    webView.getSettings().setDisplayZoomControls(false);
                    CookieManager.getInstance().setAcceptCookie(true);
                    zq5 zq5Var8 = zq5Var4;
                    zq5 zq5Var9 = zq5Var5;
                    im1 im1Var5 = im1Var3;
                    zq5 zq5Var10 = zq5Var7;
                    Context context6 = context;
                    bq bqVar4 = bqVar3;
                    wp7 wp7Var3 = wp7Var2;
                    zq5 zq5Var11 = zq5Var;
                    webView.setWebViewClient(new c48(zq5Var8, zq5Var9, im1Var5, zq5Var10, context6, bqVar4, wp7Var3, zq5Var11));
                    webView.loadUrl(zO0 ? "https://music.youtube.com" : "https://accounts.google.com/ServiceLogin?continue=https://music.youtube.com");
                    zq5Var11.setValue(webView);
                    return webView;
                }
            };
            zq5Var2 = zq5Var4;
            im1Var = im1Var3;
            bqVar = bqVar3;
            z2 = zO0;
            b33Var3.k0(obj3);
            im1 im1Var42 = im1Var;
            b33 b33Var42 = b33Var3;
            yd5.a((h13) obj3, mp2Var, null, b33Var42, 48, 4);
            n48Var = (n48) zq5Var2.getValue();
            if (!tt3.o0(n48Var, k48Var)) {
            }
            context2 = context;
            z3 = z2;
            zq5Var3 = zq5Var;
            boolean z622 = true;
            b33Var42.q(true);
            if (z3) {
            }
            b33Var.q(true);
            n48 n48Var222 = (n48) zq5Var2.getValue();
            if (n48Var222 instanceof g48) {
            }
            if (g48Var2 == null) {
            }
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new wv4(wp7Var2, i2, (byte) 17);
        }
    }

    public static bz C0(byte[] bArr, int i2, int i3) {
        byte b2;
        int i4 = i2 + 2;
        do {
            i3--;
            b2 = bArr[i3];
            if (b2 != 0) {
                break;
            }
        } while (i3 > i4);
        if (b2 == 0 || i3 <= i4) {
            return null;
        }
        j86 j86Var = new j86(bArr, i4, i3 + 1);
        while (j86Var.b(16)) {
            int iE = j86Var.e(8);
            int i5 = 0;
            while (iE == 255) {
                i5 += 255;
                iE = j86Var.e(8);
            }
            int i6 = i5 + iE;
            int iE2 = j86Var.e(8);
            int i7 = 0;
            while (iE2 == 255) {
                i7 += 255;
                iE2 = j86Var.e(8);
            }
            int i8 = i7 + iE2;
            if (i8 == 0 || !j86Var.b(i8)) {
                return null;
            }
            if (i6 == 176) {
                int iF = j86Var.f();
                boolean zD = j86Var.d();
                int iF2 = zD ? j86Var.f() : 0;
                int iF3 = j86Var.f();
                int iF4 = -1;
                for (int i9 = 0; i9 <= iF3; i9++) {
                    iF4 = j86Var.f();
                    j86Var.f();
                    int iE3 = j86Var.e(6);
                    if (iE3 == 63) {
                        return null;
                    }
                    j86Var.e(iE3 == 0 ? Math.max(0, iF - 30) : Math.max(0, (iE3 + iF) - 31));
                    if (zD) {
                        int iE4 = j86Var.e(6);
                        if (iE4 == 63) {
                            return null;
                        }
                        j86Var.e(iE4 == 0 ? Math.max(0, iF2 - 30) : Math.max(0, (iE4 + iF2) - 31));
                    }
                    if (j86Var.d()) {
                        j86Var.j(10);
                    }
                }
                return new bz(iF4);
            }
            j86Var.j(i8 * 8);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [b33, lf1] */
    /* JADX WARN: Type inference failed for: r12v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r15v0, types: [aj0, java.lang.Object] */
    public static final void D(final wp7 wp7Var, final fh4 fh4Var, final ya4 ya4Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        wp7 wp7Var2;
        String str;
        zh0 zh0Var;
        Object obj;
        int i3;
        wb4 wb4Var;
        pj8 pj8Var;
        ?? r0 = (b33) lf1Var;
        r0.c0(-1300023745);
        int i4 = i2 | (r0.i(wp7Var) ? 4 : 2) | (r0.i(fh4Var) ? 32 : 16) | (r0.g(ya4Var) ? 256 : 128);
        if (r0.S(i4 & 1, (i4 & 147) != 146)) {
            bq bqVar = wp7Var.a;
            final Context context = (Context) r0.k(ch.b);
            Object objP = r0.P();
            zh0 zh0Var2 = kf1.a;
            if (objP == zh0Var2) {
                objP = mj7.s0(r0);
                r0.k0(objP);
            }
            final im1 im1Var = (im1) objP;
            final ?? r15 = bqVar.e;
            zq5 zq5VarN = m52.n(fh4Var.k, r0);
            final pj8 pj8VarV1 = r15.v1(ce4.j, r0, 0);
            final pj8 pj8VarV12 = r15.v1(ce4.h, r0, 0);
            final pj8 pj8VarV13 = r15.v1(ce4.i, r0, 0);
            final pj8 pj8VarO0 = o42.o0(bqVar, r0);
            final float fD0 = ((r02) r0.k(jg1.i)).D0(56.0f);
            int iOrdinal = ((zb8) pj8VarV1.getValue()).ordinal();
            if (iOrdinal == 0) {
                str = "liked";
            } else if (iOrdinal == 1) {
                str = "library";
            } else if (iOrdinal == 2) {
                str = "uploads";
            } else {
                if (iOrdinal != 3) {
                    k91.d();
                    return;
                }
                str = null;
            }
            G(str, r0, 0);
            final hg4 hg4Var = (hg4) zq5VarN.getValue();
            ge2 ge2Var = hg4Var != null ? hg4Var.a : null;
            if (ge2Var == null) {
                ge2Var = ge2.X;
            }
            final ge2 ge2Var2 = ge2Var;
            boolean zG = r0.g(ge2Var2);
            Object objP2 = r0.P();
            if (zG || objP2 == zh0Var2) {
                zh0Var = zh0Var2;
                ArrayList arrayList = new ArrayList(j81.r0(ge2Var2, 10));
                for (Iterator it = ge2Var2.iterator(); it.hasNext(); it = it) {
                    arrayList.add(n72.d0((xb8) it.next()));
                }
                r0.k0(arrayList);
                obj = arrayList;
            } else {
                zh0Var = zh0Var2;
                obj = objP2;
            }
            final List list = (List) obj;
            final String strI = un9.i(R.string.library_all_songs, r0);
            final wb4 wb4Var2 = fh4Var.f;
            mp2 mp2Var = l68.c;
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(r0.U);
            sb6 sb6VarM = r0.m();
            ll5 ll5VarB = bi1.B(r0, mp2Var);
            ff1.l.getClass();
            r0.e0();
            if (r0.T) {
                r0.l(p74.W0);
            } else {
                r0.n0();
            }
            nl8.B(r0, t.O0, b85VarC);
            nl8.B(r0, t.N0, sb6VarM);
            nl8.B(r0, t.P0, Integer.valueOf(iHashCode));
            nl8.y(r0);
            nl8.B(r0, t.M0, ll5VarB);
            z46 z46VarJ = rr5.j(0.0f, sp8.y(r0), 0.0f, wp7Var.h.a(), 5);
            boolean zG2 = ((i4 & 896) == 256) | r0.g(wb4Var2) | r0.d(fD0) | r0.g(pj8VarV1) | r0.i(r15) | ((i4 & 112) == 32 || r0.i(fh4Var)) | r0.i(ge2Var2) | r0.g(pj8VarV12) | r0.g(pj8VarV13) | r0.i(hg4Var) | ((i4 & 14) == 4 || r0.i(wp7Var)) | r0.g(pj8VarO0) | r0.i(context) | r0.i(im1Var) | r0.i(list) | r0.g(strI);
            Object objP3 = r0.P();
            if (zG2 || objP3 == zh0Var) {
                i3 = i4;
                objP3 = new h13() { // from class: af4
                    @Override // defpackage.h13
                    public final Object b(Object obj2) {
                        lb4 lb4Var = (lb4) obj2;
                        lb4Var.getClass();
                        byte b2 = 1;
                        lb4.b0(lb4Var, "head", new ce1(2039297412, true, new pe4(ya4Var, wb4Var2, fD0, b2)), 2);
                        aj0 aj0Var = r15;
                        pj8 pj8Var2 = pj8VarV1;
                        lb4.b0(lb4Var, "chips", new ce1(2101384301, true, new qe4(aj0Var, pj8Var2, b2)), 2);
                        fh4 fh4Var2 = fh4Var;
                        List list2 = ge2Var2;
                        lb4.b0(lb4Var, "header", new ce1(-74532020, true, new mu(fh4Var2, list2, aj0Var, pj8VarV13, pj8VarV12)), 2);
                        hg4 hg4Var2 = hg4Var;
                        if (hg4Var2 != null && list2.isEmpty() && hg4Var2.b.length() > 0) {
                            lb4.b0(lb4Var, "empty", yd5.k, 2);
                        }
                        lb4Var.c0(list2.size(), new yf4(new o84((byte) 5), list2, (byte) 0), new b9(list2, (byte) 20), new ce1(2039820996, true, new zf4(list2, wp7Var, context, im1Var, list, strI, pj8Var2, pj8VarO0)));
                        return dj9.a;
                    }
                };
                wb4Var = wb4Var2;
                pj8Var = pj8VarV1;
                wp7Var2 = wp7Var;
                b33Var = r0;
                b33Var.k0(objP3);
            } else {
                i3 = i4;
                wb4Var = wb4Var2;
                pj8Var = pj8VarV1;
                wp7Var2 = wp7Var;
                b33Var = r0;
            }
            e32.b(mp2Var, wb4Var, z46VarJ, false, null, null, null, false, null, (h13) objP3, b33Var, 6, 504);
            if (((zb8) pj8Var.getValue()) == zb8.Z) {
                b33Var.b0(2055073651);
                tt3.l0(pe0.a, wp7Var2, ((Boolean) gf8.K(wb4Var, b33Var, 0).getValue()).booleanValue(), b33Var, ((i3 << 3) & 112) | 70);
                b33Var.q(false);
            } else {
                b33Var.b0(2055187049);
                b33Var.q(false);
            }
            b33Var.q(true);
        } else {
            b33Var = r0;
            wp7Var2 = wp7Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new re4(wp7Var2, fh4Var, ya4Var, i2, (byte) 4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static fs5 D0(byte[] bArr, int i2, int i3, aj0 aj0Var) {
        int i4;
        int iF;
        int i5;
        int i6;
        int i7;
        int iF2;
        int i8;
        int i9;
        int iF3;
        int i10;
        int iMax;
        int i11;
        int i12;
        int i13;
        int i14;
        int iJ;
        int i15;
        ds5 ds5Var;
        int i16;
        int i17;
        int i18;
        int i19;
        int iF4;
        ya4 ya4Var;
        t3 t3VarA0 = A0(new j86(bArr, i2, i3));
        j86 j86Var = new j86(bArr, i2 + 2, i3);
        int i20 = 4;
        j86Var.j(4);
        int iE = j86Var.e(3);
        int i21 = t3VarA0.b;
        boolean z2 = i21 != 0 && iE == 7;
        if (aj0Var != null) {
            fm3 fm3Var = (fm3) aj0Var.X;
            i4 = !fm3Var.isEmpty() ? ((bs5) fm3Var.get(Math.min(i21, fm3Var.size() - 1))).a : 0;
        }
        cs5 cs5VarB0 = null;
        if (!z2) {
            j86Var.i();
            cs5VarB0 = B0(j86Var, true, iE, null);
        } else if (aj0Var != null) {
            ds5 ds5Var2 = (ds5) aj0Var.Y;
            int[] iArr = ds5Var2.b;
            fm3 fm3Var2 = ds5Var2.a;
            int i22 = iArr[i4];
            if (fm3Var2.size() > i22) {
                cs5VarB0 = (cs5) fm3Var2.get(i22);
            }
        }
        j86Var.f();
        if (z2) {
            int iE2 = j86Var.d() ? j86Var.e(8) : -1;
            if (aj0Var == null || (ya4Var = (ya4) aj0Var.Z) == null) {
                iF2 = 0;
                i9 = 0;
                iF3 = 0;
                iF = 0;
                i7 = 0;
                i8 = 0;
                i10 = 0;
            } else {
                fm3 fm3Var3 = (fm3) ya4Var.X;
                if (iE2 == -1) {
                    iE2 = ((int[]) ya4Var.Y)[i4];
                }
                if (iE2 != -1 && fm3Var3.size() > iE2) {
                    es5 es5Var = (es5) fm3Var3.get(iE2);
                    iF = es5Var.a;
                    i7 = es5Var.d;
                    i9 = es5Var.e;
                    iF2 = es5Var.b;
                    iF3 = es5Var.c;
                    i8 = i9;
                    i10 = i7;
                }
            }
        } else {
            iF = j86Var.f();
            if (iF == 3) {
                j86Var.i();
            }
            int iF5 = j86Var.f();
            int iF6 = j86Var.f();
            if (j86Var.d()) {
                int iF7 = j86Var.f();
                int iF8 = j86Var.f();
                int iF9 = j86Var.f();
                int iF10 = j86Var.f();
                i6 = iF5 - ((iF7 + iF8) * ((iF == 1 || iF == 2) ? 2 : 1));
                i5 = iF6 - ((iF9 + iF10) * (iF == 1 ? 2 : 1));
            } else {
                i5 = iF6;
                i6 = iF5;
            }
            i7 = i6;
            iF2 = j86Var.f();
            i8 = iF6;
            i9 = i5;
            iF3 = j86Var.f();
            i10 = iF5;
        }
        int iF11 = j86Var.f();
        if (z2) {
            iMax = -1;
        } else {
            iMax = -1;
            for (int i23 = j86Var.d() ? 0 : iE; i23 <= iE; i23++) {
                j86Var.f();
                iMax = Math.max(j86Var.f(), iMax);
                j86Var.f();
            }
        }
        j86Var.f();
        j86Var.f();
        j86Var.f();
        j86Var.f();
        j86Var.f();
        j86Var.f();
        if (j86Var.d()) {
            boolean zD = z2 ? j86Var.d() : false;
            int i24 = 6;
            if (zD) {
                j86Var.j(6);
            } else if (j86Var.d()) {
                int i25 = 0;
                while (i25 < i20) {
                    int i26 = 0;
                    while (i26 < i24) {
                        if (j86Var.d()) {
                            int iMin = Math.min(64, 1 << ((i25 << 1) + 4));
                            if (i25 > 1) {
                                j86Var.g();
                            }
                            for (int i27 = 0; i27 < iMin; i27++) {
                                j86Var.g();
                            }
                        } else {
                            j86Var.f();
                        }
                        i26 += i25 == 3 ? 3 : 1;
                        i24 = 6;
                    }
                    i25++;
                    i20 = 4;
                    i24 = 6;
                }
            }
        }
        j86Var.j(2);
        if (j86Var.d()) {
            j86Var.j(8);
            j86Var.f();
            j86Var.f();
            j86Var.i();
        }
        int iF12 = j86Var.f();
        int i28 = 0;
        int[] iArr2 = new int[0];
        int[] iArrCopyOf = new int[0];
        int i29 = i4;
        int i30 = -1;
        int i31 = -1;
        while (i28 < iF12) {
            if (i28 == 0 || !j86Var.d()) {
                i16 = iF12;
                i17 = i28;
                i18 = iMax;
                i19 = iF2;
                iF4 = j86Var.f();
                int iF13 = j86Var.f();
                int[] iArr3 = new int[iF4];
                int i32 = 0;
                while (i32 < iF4) {
                    iArr3[i32] = (i32 > 0 ? iArr3[i32 - 1] : 0) - (j86Var.f() + 1);
                    j86Var.i();
                    i32++;
                }
                int[] iArr4 = new int[iF13];
                int i33 = 0;
                while (i33 < iF13) {
                    iArr4[i33] = j86Var.f() + 1 + (i33 > 0 ? iArr4[i33 - 1] : 0);
                    j86Var.i();
                    i33++;
                }
                iArr2 = iArr3;
                iArrCopyOf = iArr4;
                i30 = iF13;
            } else {
                i16 = iF12;
                int i34 = i31 + i30;
                int iF14 = (1 - ((j86Var.d() ? 1 : 0) * 2)) * (j86Var.f() + 1);
                i17 = i28;
                int i35 = i34 + 1;
                i18 = iMax;
                boolean[] zArr = new boolean[i35];
                for (int i36 = 0; i36 <= i34; i36++) {
                    if (j86Var.d()) {
                        zArr[i36] = true;
                    } else {
                        zArr[i36] = j86Var.d();
                    }
                }
                int[] iArr5 = new int[i35];
                int[] iArr6 = new int[i35];
                int i37 = 0;
                for (int i38 = i30 - 1; i38 >= 0; i38--) {
                    int i39 = iArrCopyOf[i38] + iF14;
                    if (i39 < 0 && zArr[i31 + i38]) {
                        iArr5[i37] = i39;
                        i37++;
                    }
                }
                if (iF14 < 0 && zArr[i34]) {
                    iArr5[i37] = iF14;
                    i37++;
                }
                iF4 = i37;
                i19 = iF2;
                for (int i40 = 0; i40 < i31; i40++) {
                    int i41 = iArr2[i40] + iF14;
                    if (i41 < 0 && zArr[i40]) {
                        iArr5[iF4] = i41;
                        iF4++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr5, iF4);
                int i42 = 0;
                for (int i43 = i31 - 1; i43 >= 0; i43--) {
                    int i44 = iArr2[i43] + iF14;
                    if (i44 > 0 && zArr[i43]) {
                        iArr6[i42] = i44;
                        i42++;
                    }
                }
                if (iF14 > 0 && zArr[i34]) {
                    iArr6[i42] = iF14;
                    i42++;
                }
                int i45 = i42;
                for (int i46 = 0; i46 < i30; i46++) {
                    int i47 = iArrCopyOf[i46] + iF14;
                    if (i47 > 0 && zArr[i31 + i46]) {
                        iArr6[i45] = i47;
                        i45++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr6, i45);
                iArr2 = iArrCopyOf2;
                i30 = i45;
            }
            i31 = iF4;
            i28 = i17 + 1;
            iF12 = i16;
            iMax = i18;
            iF2 = i19;
        }
        int i48 = iMax;
        int i49 = iF2;
        if (j86Var.d()) {
            int iF15 = j86Var.f();
            for (int i50 = 0; i50 < iF15; i50++) {
                j86Var.j(iF11 + 5);
            }
        }
        j86Var.j(2);
        float f2 = 1.0f;
        if (j86Var.d()) {
            if (j86Var.d()) {
                int iE3 = j86Var.e(8);
                if (iE3 == 255) {
                    int iE4 = j86Var.e(16);
                    int iE5 = j86Var.e(16);
                    if (iE4 != 0 && iE5 != 0) {
                        f2 = iE4 / iE5;
                    }
                } else if (iE3 < 17) {
                    f2 = v[iE3];
                } else {
                    wl1.z("Unexpected aspect_ratio_idc value: ", iE3, "NalUnitUtil");
                }
            }
            if (j86Var.d()) {
                j86Var.i();
            }
            if (j86Var.d()) {
                j86Var.j(3);
                i15 = j86Var.d() ? 1 : 2;
                if (j86Var.d()) {
                    int iE6 = j86Var.e(8);
                    int iE7 = j86Var.e(8);
                    j86Var.j(8);
                    i14 = v81.i(iE6);
                    iJ = v81.j(iE7);
                } else {
                    i14 = -1;
                    iJ = -1;
                }
            } else if (aj0Var == null || (ds5Var = (ds5) aj0Var.h0) == null) {
                i14 = -1;
                iJ = -1;
                i15 = -1;
            } else {
                fm3 fm3Var4 = ds5Var.a;
                int i51 = ds5Var.b[i29];
                if (fm3Var4.size() > i51) {
                    gs5 gs5Var = (gs5) fm3Var4.get(i51);
                    int i52 = gs5Var.a;
                    int i53 = gs5Var.b;
                    iJ = gs5Var.c;
                    i14 = i52;
                    i15 = i53;
                }
            }
            if (j86Var.d()) {
                j86Var.f();
                j86Var.f();
            }
            j86Var.i();
            if (j86Var.d()) {
                i9 *= 2;
            }
            i11 = i14;
            i13 = iJ;
            i12 = i15;
        } else {
            i11 = -1;
            i12 = -1;
            i13 = -1;
        }
        return new fs5(iE, cs5VarB0, iF, i49, iF3, i7, i9, i10, i8, f2, i48, i11, i12, i13);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r3v1, types: [b33, java.lang.Object, lf1] */
    /* JADX WARN: Type inference failed for: r5v8, types: [ce1] */
    /* JADX WARN: Type inference failed for: r6v9, types: [ce1] */
    public static final void E(f13 f13Var, ce1 ce1Var, ce1 ce1Var2, lf1 lf1Var, int i2) {
        int i3;
        ce1 ce1Var3;
        ce1 ce1Var4;
        int i4;
        ma1 ma1Var;
        ne1 ne1Var;
        ne1 ne1Var2;
        ne1 ne1Var3;
        ?? r1;
        float f2;
        f13 f13Var2 = f13Var;
        ce1 ce1Var5 = ce1Var;
        ?? r3 = (b33) lf1Var;
        r3.c0(2122226993);
        if ((i2 & 6) == 0) {
            i3 = (r3.i(f13Var2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= r3.i(ce1Var5) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= r3.i(ce1Var2) ? 256 : 128;
        }
        int i5 = i3;
        if (r3.S(i5 & 1, (i5 & 147) != 146)) {
            ll5 ll5VarO = bi1.O(bi1.O(bi1.O(l68.c, bi1.m), bi1.o), bi1.n);
            vs vsVar = rw.e;
            lb0 lb0Var = t.v0;
            ka1 ka1VarA = ia1.a(vsVar, lb0Var, r3, 0);
            int iHashCode = Long.hashCode(r3.U);
            sb6 sb6VarM = r3.m();
            ll5 ll5VarB = bi1.B(r3, ll5VarO);
            ff1.l.getClass();
            r3.e0();
            boolean z2 = r3.T;
            do3 do3Var = p74.W0;
            if (z2) {
                r3.l(do3Var);
            } else {
                r3.n0();
            }
            ne1 ne1Var4 = t.O0;
            nl8.B(r3, ne1Var4, ka1VarA);
            ne1 ne1Var5 = t.N0;
            nl8.B(r3, ne1Var5, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var6 = t.P0;
            nl8.B(r3, ne1Var6, numValueOf);
            nl8.y(r3);
            ne1 ne1Var7 = t.M0;
            nl8.B(r3, ne1Var7, ll5VarB);
            ma1 ma1Var2 = ma1.b;
            il5 il5Var = il5.b;
            ll5 ll5VarJ0 = rr5.j0(l68.h(l68.f(il5Var, 1.0f), 52.0f), 6.0f, 0.0f, 0.0f, 0.0f, 14);
            b85 b85VarC = de0.c(t.m0, false);
            int iHashCode2 = Long.hashCode(r3.U);
            sb6 sb6VarM2 = r3.m();
            ll5 ll5VarB2 = bi1.B(r3, ll5VarJ0);
            r3.e0();
            if (r3.T) {
                r3.l(do3Var);
            } else {
                r3.n0();
            }
            nl8.B(r3, ne1Var4, b85VarC);
            nl8.B(r3, ne1Var5, sb6VarM2);
            fo0.t(iHashCode2, r3, ne1Var6, r3);
            nl8.B(r3, ne1Var7, ll5VarB2);
            if (f13Var != null) {
                r3.b0(-1984079801);
                int i6 = i5 & 14;
                ne1Var3 = ne1Var6;
                ne1Var = ne1Var5;
                i4 = i5;
                ma1Var = ma1Var2;
                ne1Var2 = ne1Var7;
                f2 = 1.0f;
                f13Var2 = f13Var;
                rw.d(f13Var2, null, null, r3, i6, 6);
                r1 = 0;
            } else {
                i4 = i5;
                ma1Var = ma1Var2;
                f13Var2 = f13Var;
                ne1Var = ne1Var5;
                ne1Var2 = ne1Var7;
                ne1Var3 = ne1Var6;
                r1 = 0;
                f2 = 1.0f;
                r3.b0(-1376914387);
            }
            r3.q(r1);
            r3.q(true);
            ll5 ll5VarH0 = rr5.h0(st3.N(l68.f(ma1Var.a(il5Var, f2, true), f2), st3.E(r3), r1, 14), 28.0f, 0.0f, 2);
            int i7 = (i4 << 3) & 7168;
            ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, r3, r1);
            ne1 ne1Var8 = ne1Var3;
            int iHashCode3 = Long.hashCode(r3.U);
            sb6 sb6VarM3 = r3.m();
            ll5 ll5VarB3 = bi1.B(r3, ll5VarH0);
            r3.e0();
            if (r3.T) {
                r3.l(do3Var);
            } else {
                r3.n0();
            }
            nl8.B(r3, ne1Var4, ka1VarA2);
            nl8.B(r3, ne1Var, sb6VarM3);
            fo0.t(iHashCode3, r3, ne1Var8, r3);
            nl8.B(r3, ne1Var2, ll5VarB3);
            ?? r5 = ce1Var2;
            r5.d(ma1Var, r3, Integer.valueOf(((i7 >> 6) & 112) | 6));
            r3.q(true);
            ll5 ll5VarH02 = rr5.h0(l68.f(il5Var, 1.0f), 28.0f, 0.0f, 2);
            ka1 ka1VarA3 = ia1.a(vsVar, lb0Var, r3, 0);
            int iHashCode4 = Long.hashCode(r3.U);
            sb6 sb6VarM4 = r3.m();
            ll5 ll5VarB4 = bi1.B(r3, ll5VarH02);
            r3.e0();
            if (r3.T) {
                r3.l(do3Var);
            } else {
                r3.n0();
            }
            nl8.B(r3, ne1Var4, ka1VarA3);
            nl8.B(r3, ne1Var, sb6VarM4);
            fo0.t(iHashCode4, r3, ne1Var8, r3);
            nl8.B(r3, ne1Var2, ll5VarB4);
            ?? r6 = ce1Var;
            r6.d(ma1Var, r3, Integer.valueOf(6 | (i4 & 112)));
            d6.j(r3, l68.h(il5Var, 16.0f));
            r3.q(true);
            r3.q(true);
            ce1Var3 = r5;
            ce1Var4 = r6;
        } else {
            ce1Var3 = ce1Var2;
            r3.V();
            ce1Var4 = ce1Var5;
        }
        zb7 zb7VarU = r3.u();
        if (zb7VarU != null) {
            zb7VarU.d = new q99(f13Var2, ce1Var4, ce1Var3, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static aj0 E0(byte[] bArr, int i2, int i3) {
        int[] iArr;
        int[] iArr2;
        ds5 ds5Var;
        int iE;
        int iE2;
        int iE3;
        jd7 jd7Var;
        boolean[][] zArr;
        int i4;
        boolean[][] zArr2;
        int[] iArr3;
        int[] iArr4;
        int i5;
        int i6;
        boolean zD;
        int i7;
        int i8;
        int i9;
        boolean zD2;
        int i10;
        int iF;
        boolean z2;
        boolean z3;
        j86 j86Var = new j86(bArr, i2, i3);
        A0(j86Var);
        j86Var.j(4);
        boolean zD3 = j86Var.d();
        boolean zD4 = j86Var.d();
        int iE4 = j86Var.e(6);
        int i11 = iE4 + 1;
        int iE5 = j86Var.e(3);
        j86Var.j(17);
        cs5 cs5VarB0 = B0(j86Var, true, iE5, null);
        for (int i12 = j86Var.d() ? 0 : iE5; i12 <= iE5; i12++) {
            j86Var.f();
            j86Var.f();
            j86Var.f();
        }
        int iE6 = j86Var.e(6);
        int iF2 = j86Var.f() + 1;
        int i13 = 6;
        ds5 ds5Var2 = new ds5(fm3.n(cs5VarB0), new int[1], (byte) 0);
        boolean z4 = i11 >= 2 && iF2 >= 2;
        boolean z5 = zD3 && zD4;
        int i14 = iE6 + 1;
        boolean z6 = i14 >= i11;
        if (!z4 || !z5 || !z6) {
            return new aj0((jd7) null, ds5Var2, (ya4) null, (ds5) null);
        }
        Class cls = Integer.TYPE;
        int[][] iArr5 = (int[][]) Array.newInstance((Class<?>) cls, iF2, i14);
        int i15 = 1;
        int[] iArr6 = new int[iF2];
        int[] iArr7 = new int[iF2];
        iArr5[0][0] = 0;
        iArr6[0] = 1;
        iArr7[0] = 0;
        for (int i16 = 1; i16 < iF2; i16++) {
            int i17 = 0;
            for (int i18 = 0; i18 <= iE6; i18++) {
                if (j86Var.d()) {
                    iArr5[i16][i17] = i18;
                    iArr7[i16] = i18;
                    i17++;
                }
                iArr6[i16] = i17;
            }
        }
        if (j86Var.d()) {
            j86Var.j(64);
            if (j86Var.d()) {
                j86Var.f();
            }
            int iF3 = j86Var.f();
            int i19 = 0;
            while (i19 < iF3) {
                j86Var.f();
                if (i19 == 0 || j86Var.d()) {
                    boolean zD5 = j86Var.d();
                    boolean zD6 = j86Var.d();
                    z3 = zD5;
                    z2 = zD6;
                    if (zD5 || zD6) {
                        zD = j86Var.d();
                        if (zD) {
                            j86Var.j(19);
                        }
                        j86Var.j(8);
                        if (zD) {
                            j86Var.j(4);
                        }
                        j86Var.j(15);
                        i8 = zD5;
                        i7 = zD6;
                    }
                    i9 = 0;
                    while (i9 <= iE5) {
                        boolean zD7 = j86Var.d();
                        if (!zD7) {
                            zD7 = j86Var.d();
                        }
                        if (zD7) {
                            j86Var.f();
                            zD2 = false;
                        } else {
                            zD2 = j86Var.d();
                        }
                        if (zD2) {
                            i10 = i19;
                            iF = 0;
                        } else {
                            i10 = i19;
                            iF = j86Var.f();
                        }
                        int[][] iArr8 = iArr5;
                        int i20 = i8 + i7;
                        int[] iArr9 = iArr7;
                        int i21 = 0;
                        while (i21 < i20) {
                            int i22 = i20;
                            for (int i23 = 0; i23 <= iF; i23++) {
                                j86Var.f();
                                j86Var.f();
                                if (zD) {
                                    j86Var.f();
                                    j86Var.f();
                                }
                                j86Var.i();
                            }
                            i21++;
                            i20 = i22;
                        }
                        i9++;
                        i19 = i10;
                        iArr5 = iArr8;
                        iArr7 = iArr9;
                    }
                    i19++;
                } else {
                    z3 = false;
                    z2 = false;
                }
                zD = false;
                i8 = z3;
                i7 = z2;
                i9 = 0;
                while (i9 <= iE5) {
                }
                i19++;
            }
        }
        int[][] iArr10 = iArr5;
        int[] iArr11 = iArr7;
        if (!j86Var.d()) {
            return new aj0((jd7) null, ds5Var2, (ya4) null, (ds5) null);
        }
        int i24 = j86Var.d;
        if (i24 > 0) {
            j86Var.j(8 - i24);
        }
        cs5 cs5VarB02 = B0(j86Var, false, iE5, cs5VarB0);
        boolean zD8 = j86Var.d();
        boolean[] zArr3 = new boolean[16];
        int i25 = 0;
        for (int i26 = 0; i26 < 16; i26++) {
            boolean zD9 = j86Var.d();
            zArr3[i26] = zD9;
            if (zD9) {
                i25++;
            }
        }
        if (i25 == 0 || !zArr3[1]) {
            return new aj0((jd7) null, ds5Var2, (ya4) null, (ds5) null);
        }
        int[] iArr12 = new int[i25];
        for (int i27 = 0; i27 < i25 - (zD8 ? 1 : 0); i27++) {
            iArr12[i27] = j86Var.e(3);
        }
        int[] iArr13 = new int[i25 + 1];
        if (zD8) {
            int i28 = 1;
            while (i28 < i25) {
                int[] iArr14 = iArr13;
                for (int i29 = 0; i29 < i28; i29++) {
                    iArr14[i28] = iArr12[i29] + 1 + iArr14[i28];
                }
                i28++;
                iArr13 = iArr14;
            }
            iArr = iArr13;
            iArr[i25] = 6;
        } else {
            iArr = iArr13;
        }
        int[][] iArr15 = (int[][]) Array.newInstance((Class<?>) cls, i11, i25);
        int[] iArr16 = new int[i11];
        iArr16[0] = 0;
        boolean zD10 = j86Var.d();
        int i30 = 1;
        while (i30 < i11) {
            if (zD10) {
                i6 = i30;
                iArr16[i6] = j86Var.e(i13);
            } else {
                i6 = i30;
                iArr16[i6] = i6;
            }
            if (zD8) {
                for (int i31 = 0; i31 < i25; i31++) {
                    iArr15[i6][i31] = (iArr16[i6] & ((1 << iArr[r31]) - 1)) >> iArr[i31];
                }
            } else {
                int i32 = 0;
                while (i32 < i25) {
                    int i33 = i32;
                    iArr15[i6][i33] = j86Var.e(iArr12[i32] + 1);
                    i32 = i33 + 1;
                }
            }
            i30 = i6 + 1;
            i13 = 6;
        }
        int[] iArr17 = new int[i14];
        int i34 = 1;
        int i35 = 0;
        while (i35 < i11) {
            iArr17[iArr16[i35]] = -1;
            int[] iArr18 = iArr17;
            int i36 = 0;
            int i37 = 0;
            while (i36 < 16) {
                if (zArr3[i36]) {
                    if (i36 == i15) {
                        iArr18[iArr16[i35]] = iArr15[i35][i37];
                    }
                    i37++;
                }
                i36++;
                i15 = 1;
            }
            if (i35 > 0) {
                int i38 = 0;
                while (true) {
                    if (i38 >= i35) {
                        i34++;
                        break;
                    }
                    int i39 = i38;
                    if (iArr18[iArr16[i35]] == iArr18[iArr16[i38]]) {
                        break;
                    }
                    i38 = i39 + 1;
                }
            }
            i35++;
            iArr17 = iArr18;
            i15 = 1;
        }
        int[] iArr19 = iArr17;
        int iE7 = j86Var.e(4);
        if (i34 < 2 || iE7 == 0) {
            return new aj0((jd7) null, ds5Var2, (ya4) null, (ds5) null);
        }
        int[] iArr20 = new int[i34];
        for (int i40 = 0; i40 < i34; i40++) {
            iArr20[i40] = j86Var.e(iE7);
        }
        int[] iArr21 = new int[i14];
        for (int i41 = 0; i41 < i11; i41++) {
            iArr21[Math.min(iArr16[i41], iE6)] = i41;
        }
        cm3 cm3VarJ = fm3.j();
        int i42 = 0;
        while (i42 <= iE6) {
            int[] iArr22 = iArr21;
            int i43 = i34;
            int iMin = Math.min(iArr19[i42], i43 - 1);
            cm3VarJ.c(new bs5(iArr22[i42], iMin >= 0 ? iArr20[iMin] : -1));
            i42++;
            iArr21 = iArr22;
            iArr16 = iArr16;
            i34 = i43;
        }
        int[] iArr23 = iArr16;
        jd7 jd7VarF = cm3VarJ.f();
        if (((bs5) jd7VarF.get(0)).b == -1) {
            return new aj0((jd7) null, ds5Var2, (ya4) null, (ds5) null);
        }
        int i44 = 1;
        while (true) {
            if (i44 > iE6) {
                i44 = -1;
                break;
            }
            if (((bs5) jd7VarF.get(i44)).b != -1) {
                break;
            }
            i44++;
        }
        if (i44 == -1) {
            return new aj0((jd7) null, ds5Var2, (ya4) null, (ds5) null);
        }
        Class cls2 = Boolean.TYPE;
        boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) cls2, i11, i11);
        boolean[][] zArr5 = (boolean[][]) Array.newInstance((Class<?>) cls2, i11, i11);
        for (int i45 = 1; i45 < i11; i45++) {
            for (int i46 = 0; i46 < i45; i46++) {
                boolean[] zArr6 = zArr4[i45];
                boolean[] zArr7 = zArr5[i45];
                boolean zD11 = j86Var.d();
                zArr7[i46] = zD11;
                zArr6[i46] = zD11;
            }
        }
        for (int i47 = 1; i47 < i11; i47++) {
            int i48 = 0;
            while (i48 < iE4) {
                boolean[][] zArr8 = zArr4;
                int i49 = 0;
                while (true) {
                    if (i49 < i47) {
                        boolean[] zArr9 = zArr5[i47];
                        if (zArr9[i49] && zArr5[i49][i48]) {
                            zArr9[i48] = true;
                            break;
                        }
                        i49++;
                    }
                }
                i48++;
                zArr4 = zArr8;
            }
        }
        boolean[][] zArr10 = zArr4;
        int[] iArr24 = new int[i14];
        for (int i50 = 0; i50 < i11; i50++) {
            int i51 = 0;
            for (int i52 = 0; i52 < i50; i52++) {
                i51 += zArr10[i50][i52] ? 1 : 0;
            }
            iArr24[iArr23[i50]] = i51;
        }
        int i53 = 0;
        for (int i54 = 0; i54 < i11; i54++) {
            if (iArr24[iArr23[i54]] == 0) {
                i53++;
            }
        }
        if (i53 > 1) {
            return new aj0((jd7) null, ds5Var2, (ya4) null, (ds5) null);
        }
        int[] iArr25 = new int[i11];
        int[] iArr26 = new int[iF2];
        if (j86Var.d()) {
            iArr2 = iArr24;
            int i55 = 0;
            while (i55 < i11) {
                int i56 = i55;
                iArr25[i56] = j86Var.e(3);
                i55 = i56 + 1;
            }
        } else {
            iArr2 = iArr24;
            Arrays.fill(iArr25, 0, i11, iE5);
        }
        int i57 = 0;
        while (i57 < iF2) {
            int i58 = i57;
            boolean[][] zArr11 = zArr5;
            int[] iArr27 = iArr25;
            int iMax = 0;
            for (int i59 = 0; i59 < iArr6[i58]; i59++) {
                iMax = Math.max(iMax, iArr27[((bs5) jd7VarF.get(iArr10[i58][i59])).a]);
            }
            iArr26[i58] = iMax + 1;
            i57 = i58 + 1;
            zArr5 = zArr11;
            iArr25 = iArr27;
        }
        boolean[][] zArr12 = zArr5;
        if (j86Var.d()) {
            int i60 = 0;
            while (i60 < iE4) {
                int i61 = i60 + 1;
                int i62 = i61;
                while (i62 < i11) {
                    if (zArr10[i62][i60]) {
                        i5 = iE4;
                        j86Var.j(3);
                    } else {
                        i5 = iE4;
                    }
                    i62++;
                    iE4 = i5;
                }
                i60 = i61;
            }
        }
        j86Var.i();
        int iF4 = j86Var.f() + 1;
        cm3 cm3VarJ2 = fm3.j();
        cm3VarJ2.c(cs5VarB0);
        if (iF4 > 1) {
            cm3VarJ2.c(cs5VarB02);
            for (int i63 = 2; i63 < iF4; i63++) {
                cs5VarB02 = B0(j86Var, j86Var.d(), iE5, cs5VarB02);
                cm3VarJ2.c(cs5VarB02);
            }
        }
        jd7 jd7VarF2 = cm3VarJ2.f();
        int iF5 = j86Var.f() + iF2;
        if (iF5 > iF2) {
            return new aj0((jd7) null, ds5Var2, (ya4) null, (ds5) null);
        }
        int iE8 = j86Var.e(2);
        boolean[][] zArr13 = (boolean[][]) Array.newInstance((Class<?>) cls2, iF5, i14);
        int[] iArr28 = new int[iF5];
        int i64 = 0;
        int[] iArr29 = new int[iF5];
        int i65 = 0;
        while (i65 < iF2) {
            iArr28[i65] = i64;
            iArr29[i65] = iArr11[i65];
            if (iE8 == 0) {
                i4 = i65;
                zArr2 = zArr13;
                iArr3 = iArr28;
                iArr4 = iArr26;
                Arrays.fill(zArr13[i4], i64, iArr6[i4], true);
                iArr3[i4] = iArr6[i4];
            } else {
                i4 = i65;
                zArr2 = zArr13;
                iArr3 = iArr28;
                iArr4 = iArr26;
                if (iE8 == 1) {
                    int i66 = iArr11[i4];
                    for (int i67 = 0; i67 < iArr6[i4]; i67++) {
                        zArr2[i4][i67] = iArr10[i4][i67] == i66;
                    }
                    iArr3[i4] = 1;
                } else {
                    i64 = 0;
                    zArr2[0][0] = true;
                    iArr3[0] = 1;
                    i65 = i4 + 1;
                    zArr13 = zArr2;
                    iArr28 = iArr3;
                    iArr26 = iArr4;
                }
            }
            i64 = 0;
            i65 = i4 + 1;
            zArr13 = zArr2;
            iArr28 = iArr3;
            iArr26 = iArr4;
        }
        boolean[][] zArr14 = zArr13;
        int[] iArr30 = iArr28;
        int[] iArr31 = iArr26;
        int[] iArr32 = new int[i14];
        int i68 = 2;
        int[] iArr33 = new int[2];
        iArr33[1] = i14;
        iArr33[i64] = iF5;
        boolean[][] zArr15 = (boolean[][]) Array.newInstance((Class<?>) cls2, iArr33);
        int i69 = 1;
        int i70 = 0;
        while (i69 < iF5) {
            if (iE8 == i68) {
                for (int i71 = 0; i71 < iArr6[i69]; i71++) {
                    zArr14[i69][i71] = j86Var.d();
                    int i72 = iArr30[i69];
                    boolean z7 = zArr14[i69][i71];
                    iArr30[i69] = i72 + (z7 ? 1 : 0);
                    if (z7) {
                        iArr29[i69] = iArr10[i69][i71];
                    }
                }
            }
            if (i70 == 0 && iArr10[i69][0] == 0 && zArr14[i69][0]) {
                for (int i73 = 1; i73 < iArr6[i69]; i73++) {
                    if (iArr10[i69][i73] == i44 && zArr14[i69][i44]) {
                        i70 = i69;
                    }
                }
            }
            int i74 = 0;
            while (i74 < iArr6[i69]) {
                if (iF4 > 1) {
                    zArr15[i69][i74] = zArr14[i69][i74];
                    jd7Var = jd7VarF2;
                    zArr = zArr15;
                    RoundingMode roundingMode = RoundingMode.CEILING;
                    int iC = g52.c(iF4);
                    if (!zArr[i69][i74]) {
                        int i75 = ((bs5) jd7VarF.get(iArr10[i69][i74])).a;
                        int i76 = 0;
                        while (true) {
                            if (i76 >= i74) {
                                break;
                            }
                            int i77 = i76;
                            if (zArr12[i75][((bs5) jd7VarF.get(iArr10[i69][i77])).a]) {
                                zArr[i69][i74] = true;
                                break;
                            }
                            i76 = i77 + 1;
                        }
                    }
                    if (zArr[i69][i74]) {
                        if (i70 <= 0 || i69 != i70) {
                            j86Var.j(iC);
                        } else {
                            iArr32[i74] = j86Var.e(iC);
                        }
                    }
                } else {
                    jd7Var = jd7VarF2;
                    zArr = zArr15;
                }
                i74++;
                jd7VarF2 = jd7Var;
                zArr15 = zArr;
            }
            jd7 jd7Var2 = jd7VarF2;
            boolean[][] zArr16 = zArr15;
            if (iArr30[i69] == 1 && iArr2[iArr29[i69]] > 0) {
                j86Var.i();
            }
            i69++;
            jd7VarF2 = jd7Var2;
            zArr15 = zArr16;
            i68 = 2;
        }
        jd7 jd7Var3 = jd7VarF2;
        boolean[][] zArr17 = zArr15;
        if (i70 == 0) {
            return new aj0((jd7) null, ds5Var2, (ya4) null, (ds5) null);
        }
        int iF6 = j86Var.f();
        int i78 = iF6 + 1;
        dt1.J(i78, "expectedSize");
        dt1.J(i78, "initialCapacity");
        int[] iArr34 = new int[i11];
        Object[] objArrCopyOf = new Object[i78];
        int i79 = 0;
        int i80 = 0;
        boolean z8 = false;
        while (i79 < i78) {
            int i81 = i79;
            int iE9 = j86Var.e(16);
            int iE10 = j86Var.e(16);
            boolean z9 = z8;
            if (j86Var.d()) {
                iE = j86Var.e(2);
                if (iE == 3) {
                    j86Var.i();
                }
                iE2 = j86Var.e(4);
                iE3 = j86Var.e(4);
            } else {
                iE = 0;
                iE2 = 0;
                iE3 = 0;
            }
            if (j86Var.d()) {
                int iF7 = j86Var.f();
                int iF8 = j86Var.f();
                int iF9 = j86Var.f();
                int iF10 = j86Var.f();
                iE9 -= (iF7 + iF8) * ((iE == 1 || iE == 2) ? 2 : 1);
                iE10 -= (iF9 + iF10) * (iE == 1 ? 2 : 1);
            }
            es5 es5Var = new es5(iE, iE2, iE3, iE9, iE10);
            int iB = yl3.b(objArrCopyOf.length, i80 + 1);
            if (iB > objArrCopyOf.length || z9) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iB);
                z8 = false;
            } else {
                z8 = z9;
            }
            objArrCopyOf[i80] = es5Var;
            i80++;
            i79 = i81 + 1;
        }
        if (i78 <= 1 || !j86Var.d()) {
            for (int i82 = 1; i82 < i11; i82++) {
                iArr34[i82] = Math.min(i82, iF6);
            }
        } else {
            RoundingMode roundingMode2 = RoundingMode.CEILING;
            int iC2 = g52.c(i78);
            for (int i83 = 1; i83 < i11; i83++) {
                iArr34[i83] = j86Var.e(iC2);
            }
        }
        jd7 jd7VarI = fm3.i(i80, objArrCopyOf);
        ya4 ya4Var = new ya4();
        ya4Var.X = fm3.k(jd7VarI);
        ya4Var.Y = iArr34;
        j86Var.j(2);
        for (int i84 = 1; i84 < i11; i84++) {
            if (iArr2[iArr23[i84]] == 0) {
                j86Var.i();
            }
        }
        for (int i85 = 1; i85 < iF5; i85++) {
            boolean zD12 = j86Var.d();
            int i86 = 0;
            while (i86 < iArr31[i85]) {
                if ((i86 <= 0 || !zD12) ? i86 == 0 : j86Var.d()) {
                    for (int i87 = 0; i87 < iArr6[i85]; i87++) {
                        if (zArr17[i85][i87]) {
                            j86Var.f();
                        }
                    }
                    j86Var.f();
                    j86Var.f();
                }
                i86++;
            }
        }
        int iF11 = j86Var.f() + 2;
        if (j86Var.d()) {
            j86Var.j(iF11);
        } else {
            for (int i88 = 1; i88 < i11; i88++) {
                for (int i89 = 0; i89 < i88; i89++) {
                    if (zArr10[i88][i89]) {
                        j86Var.j(iF11);
                    }
                }
            }
        }
        int iF12 = j86Var.f();
        for (int i90 = 1; i90 <= iF12; i90++) {
            j86Var.j(8);
        }
        if (j86Var.d()) {
            int i91 = j86Var.d;
            if (i91 > 0) {
                j86Var.j(8 - i91);
            }
            if (!j86Var.d() ? j86Var.d() : true) {
                j86Var.i();
            }
            boolean zD13 = j86Var.d();
            boolean zD14 = j86Var.d();
            if (zD13 || zD14) {
                for (int i92 = 0; i92 < iF2; i92++) {
                    for (int i93 = 0; i93 < iArr31[i92]; i93++) {
                        boolean zD15 = zD13 ? j86Var.d() : false;
                        boolean zD16 = zD14 ? j86Var.d() : false;
                        if (zD15) {
                            j86Var.j(32);
                        }
                        if (zD16) {
                            j86Var.j(18);
                        }
                    }
                }
            }
            boolean zD17 = j86Var.d();
            int iE11 = zD17 ? j86Var.e(4) + 1 : i11;
            dt1.J(iE11, "expectedSize");
            dt1.J(iE11, "initialCapacity");
            int[] iArr35 = new int[i11];
            Object[] objArrCopyOf2 = new Object[iE11];
            int i94 = 0;
            int i95 = 0;
            boolean z10 = false;
            while (i94 < iE11) {
                j86Var.j(3);
                int i96 = j86Var.d() ? 1 : 2;
                int i97 = v81.i(j86Var.e(8));
                boolean z11 = zD17;
                int iJ = v81.j(j86Var.e(8));
                j86Var.j(8);
                gs5 gs5Var = new gs5(i97, i96, iJ);
                int iB2 = yl3.b(objArrCopyOf2.length, i95 + 1);
                if (iB2 > objArrCopyOf2.length || z10) {
                    objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, iB2);
                    z10 = false;
                }
                objArrCopyOf2[i95] = gs5Var;
                i94++;
                i95++;
                zD17 = z11;
            }
            if (zD17 && iE11 > 1) {
                for (int i98 = 0; i98 < i11; i98++) {
                    iArr35[i98] = j86Var.e(4);
                }
            }
            ds5Var = new ds5(fm3.i(i95, objArrCopyOf2), iArr35, (byte) 1);
        } else {
            ds5Var = null;
        }
        return new aj0(jd7VarF, new ds5(jd7Var3, iArr32, (byte) 0), ya4Var, ds5Var);
    }

    public static final void F(f13 f13Var, lf1 lf1Var, int i2) {
        f13 f13Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1238122841);
        byte b2 = 0;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            Context context = (Context) b33Var.k(ch.b);
            k76 k76Var = (k76) b33Var.k(i89.a);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                Activity activityF0 = eh9.f0(context);
                objP = activityF0 != null ? activityF0.getWindow() : null;
                b33Var.k0(objP);
            }
            Window window = (Window) objP;
            boolean zI = b33Var.i(window);
            Object objP2 = b33Var.P();
            if (zI || objP2 == zh0Var) {
                objP2 = new v(window, b2);
                b33Var.k0(objP2);
            }
            mj7.R(window, (h13) objP2, b33Var);
            f13Var2 = f13Var;
            n62.j(un9.i(R.string.look_support_title, b33Var), null, ge2.X, f13Var2, null, false, false, rw.Y(1230899142, new w(k76Var, context, b2), b33Var), b33Var, 12586416, 112);
        } else {
            f13Var2 = f13Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new x(f13Var2, i2, b2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x022d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x018c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static is5 F0(byte[] bArr, int i2, int i3) {
        int iF;
        int iF2;
        int i4;
        boolean z2;
        int i5;
        int i6;
        int i7;
        int i8;
        int iF3;
        boolean z3;
        boolean zD;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        float f2;
        int i15;
        int i16;
        int iJ;
        boolean zD2;
        boolean zD3;
        int i17;
        j86 j86Var = new j86(bArr, i2 + 1, i3);
        int iE = j86Var.e(8);
        int iE2 = j86Var.e(8);
        int iE3 = j86Var.e(8);
        int iF4 = j86Var.f();
        if (iE == 100 || iE == 110 || iE == 122 || iE == 244 || iE == 44 || iE == 83 || iE == 86 || iE == 118 || iE == 128 || iE == 138) {
            iF = j86Var.f();
            boolean zD4 = iF == 3 ? j86Var.d() : false;
            int iF5 = j86Var.f();
            iF2 = j86Var.f();
            j86Var.i();
            if (j86Var.d()) {
                int i18 = iF != 3 ? 8 : 12;
                i4 = 16;
                int i19 = 0;
                while (i19 < i18) {
                    if (j86Var.d()) {
                        int i20 = i19 < 6 ? 16 : 64;
                        int iG = 8;
                        int i21 = 8;
                        for (int i22 = 0; i22 < i20; i22++) {
                            if (iG != 0) {
                                iG = ((j86Var.g() + i21) + 256) % 256;
                            }
                            if (iG != 0) {
                                i21 = iG;
                            }
                        }
                    }
                    i19++;
                }
            } else {
                i4 = 16;
            }
            z2 = zD4;
            i5 = iF5;
        } else {
            iF = 1;
            i4 = 16;
            i5 = 0;
            z2 = false;
            iF2 = 0;
        }
        int iF6 = j86Var.f() + 4;
        int iF7 = j86Var.f();
        if (iF7 == 0) {
            iF3 = j86Var.f() + 4;
            i6 = iE;
            i7 = iF7;
            i8 = iF2;
        } else {
            if (iF7 == 1) {
                boolean zD5 = j86Var.d();
                j86Var.g();
                j86Var.g();
                i6 = iE;
                long jF = j86Var.f();
                i7 = iF7;
                for (int i23 = 0; i23 < jF; i23++) {
                    j86Var.f();
                }
                i8 = iF2;
                z3 = zD5;
                iF3 = 0;
                j86Var.f();
                j86Var.i();
                int iF8 = j86Var.f() + 1;
                int iF9 = j86Var.f() + 1;
                zD = j86Var.d();
                int i24 = 2 - (zD ? 1 : 0);
                int i25 = iF9 * i24;
                if (!zD) {
                    j86Var.i();
                }
                j86Var.i();
                int i26 = iF8 * 16;
                int i27 = i25 * 16;
                if (j86Var.d()) {
                    int iF10 = j86Var.f();
                    int iF11 = j86Var.f();
                    int iF12 = j86Var.f();
                    int iF13 = j86Var.f();
                    if (iF == 0) {
                        i17 = 1;
                    } else {
                        i17 = iF == 3 ? 1 : 2;
                        i24 *= iF == 1 ? 2 : 1;
                    }
                    i26 -= (iF10 + iF11) * i17;
                    i27 -= (iF12 + iF13) * i24;
                }
                int i28 = i27;
                int i29 = i26;
                int i30 = i6;
                int iF14 = ((i30 != 44 || i30 == 86 || i30 == 100 || i30 == 110 || i30 == 122 || i30 == 244) && (iE2 & 16) != 0) ? 0 : i4;
                int i31 = -1;
                float f3 = 1.0f;
                if (j86Var.d()) {
                    i9 = iF6;
                    i10 = i8;
                    i11 = iF14;
                    i12 = -1;
                    i13 = -1;
                    i14 = iF3;
                    f2 = 1.0f;
                    i15 = -1;
                } else if (j86Var.d()) {
                    int iE4 = j86Var.e(8);
                    if (iE4 == 255) {
                        int i32 = i4;
                        int iE5 = j86Var.e(i32);
                        int iE6 = j86Var.e(i32);
                        if (iE5 != 0 && iE6 != 0) {
                            f3 = iE5 / iE6;
                        }
                    } else if (iE4 < 17) {
                        f3 = v[iE4];
                    } else {
                        i9 = iF6;
                        wl1.z("Unexpected aspect_ratio_idc value: ", iE4, "NalUnitUtil");
                        if (j86Var.d()) {
                        }
                        if (j86Var.d()) {
                        }
                        if (j86Var.d()) {
                        }
                        if (j86Var.d()) {
                        }
                        zD2 = j86Var.d();
                        if (zD2) {
                        }
                        zD3 = j86Var.d();
                        if (zD3) {
                        }
                        if (zD2) {
                            j86Var.i();
                            j86Var.i();
                            if (j86Var.d()) {
                            }
                            int i33 = i31;
                            i14 = iF3;
                            f2 = f3;
                            i15 = i33;
                            i12 = i16;
                            i13 = iJ;
                            i10 = i8;
                            i11 = iF14;
                        }
                    }
                    i9 = iF6;
                    if (j86Var.d()) {
                    }
                    if (j86Var.d()) {
                    }
                    if (j86Var.d()) {
                    }
                    if (j86Var.d()) {
                    }
                    zD2 = j86Var.d();
                    if (zD2) {
                    }
                    zD3 = j86Var.d();
                    if (zD3) {
                    }
                    if (zD2) {
                    }
                } else {
                    i9 = iF6;
                    if (j86Var.d()) {
                        j86Var.i();
                    }
                    if (j86Var.d()) {
                        j86Var.j(3);
                        i16 = j86Var.d() ? 1 : 2;
                        if (j86Var.d()) {
                            int iE7 = j86Var.e(8);
                            int iE8 = j86Var.e(8);
                            j86Var.j(8);
                            i31 = v81.i(iE7);
                            iJ = v81.j(iE8);
                        } else {
                            iJ = -1;
                        }
                    } else {
                        i16 = -1;
                        iJ = -1;
                    }
                    if (j86Var.d()) {
                        j86Var.f();
                        j86Var.f();
                    }
                    if (j86Var.d()) {
                        j86Var.j(65);
                    }
                    zD2 = j86Var.d();
                    if (zD2) {
                        O0(j86Var);
                    }
                    zD3 = j86Var.d();
                    if (zD3) {
                        O0(j86Var);
                    }
                    if (zD2 || zD3) {
                        j86Var.i();
                    }
                    j86Var.i();
                    if (j86Var.d()) {
                        j86Var.i();
                        j86Var.f();
                        j86Var.f();
                        j86Var.f();
                        j86Var.f();
                        iF14 = j86Var.f();
                        j86Var.f();
                    }
                    int i332 = i31;
                    i14 = iF3;
                    f2 = f3;
                    i15 = i332;
                    i12 = i16;
                    i13 = iJ;
                    i10 = i8;
                    i11 = iF14;
                }
                return new is5(i30, iE2, iE3, iF4, i29, i28, f2, i5, i10, z2, zD, i9, i7, i14, z3, i15, i12, i13, i11);
            }
            i6 = iE;
            i7 = iF7;
            i8 = iF2;
            iF3 = 0;
        }
        z3 = false;
        j86Var.f();
        j86Var.i();
        int iF82 = j86Var.f() + 1;
        int iF92 = j86Var.f() + 1;
        zD = j86Var.d();
        int i242 = 2 - (zD ? 1 : 0);
        int i252 = iF92 * i242;
        if (!zD) {
        }
        j86Var.i();
        int i262 = iF82 * 16;
        int i272 = i252 * 16;
        if (j86Var.d()) {
        }
        int i282 = i272;
        int i292 = i262;
        int i302 = i6;
        if (i302 != 44) {
        }
        int i312 = -1;
        float f32 = 1.0f;
        if (j86Var.d()) {
        }
        return new is5(i302, iE2, iE3, iF4, i292, i282, f2, i5, i10, z2, zD, i9, i7, i14, z3, i15, i12, i13, i11);
    }

    public static final void G(String str, lf1 lf1Var, int i2) {
        int i3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-2130815218);
        byte b2 = 2;
        if ((i2 & 6) == 0) {
            i3 = (b33Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            boolean z2 = (i3 & 14) == 4;
            Object objP = b33Var.P();
            if (z2 || objP == kf1.a) {
                objP = new xn(str, null, b2);
                b33Var.k0(objP);
            }
            mj7.W(b33Var, (v13) objP, str);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kf4(str, i2);
        }
    }

    public static final nj6 G0(fk6 fk6Var) {
        String str = fk6Var.a;
        String str2 = fk6Var.b;
        String str3 = fk6Var.d;
        return new nj6(str, str2, (fv) null, str3 != null ? r55.Y(new e99(str3, 544, 544)) : ge2.X, (String) null, false, (Integer) null, 112);
    }

    public static final void H(final fh4 fh4Var, final String str, final Object obj, final List list, final x13 x13Var, final boolean z2, final h13 h13Var, final f13 f13Var, Boolean bool, f13 f13Var2, lf1 lf1Var, final int i2, final int i3) {
        Boolean bool2;
        int i4;
        f13 f13Var3;
        int i5;
        final f13 f13Var4;
        f13 f13Var5;
        int i6;
        Boolean bool3;
        boolean z3;
        boolean z4;
        f13 f13Var6;
        Boolean bool4;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1298432425);
        int i7 = i2 | (b33Var.i(fh4Var) ? 4 : 2);
        if ((i2 & 48) == 0) {
            i7 |= b33Var.g(str) ? 32 : 16;
        }
        int i8 = i7 | (b33Var.g(obj) ? 256 : 128) | (b33Var.g(list) ? 2048 : 1024) | (b33Var.i(x13Var) ? 16384 : 8192) | (b33Var.h(z2) ? 131072 : 65536) | (b33Var.i(h13Var) ? 1048576 : 524288) | (b33Var.i(f13Var) ? 8388608 : 4194304);
        int i9 = i3 & 256;
        if (i9 != 0) {
            i4 = i8 | 100663296;
            bool2 = bool;
        } else {
            bool2 = bool;
            i4 = i8 | (b33Var.g(bool2) ? 67108864 : 33554432);
        }
        int i10 = i3 & 512;
        if (i10 != 0) {
            i5 = i4 | 805306368;
            f13Var3 = f13Var2;
        } else {
            f13Var3 = f13Var2;
            i5 = i4 | (b33Var.i(f13Var3) ? 536870912 : 268435456);
        }
        int i11 = i5;
        final byte b2 = 0;
        if (b33Var.S(i11 & 1, (i11 & 306783379) != 306783378)) {
            Boolean bool5 = i9 != 0 ? null : bool2;
            zh0 zh0Var = kf1.a;
            if (i10 != 0) {
                Object objP = b33Var.P();
                if (objP == zh0Var) {
                    objP = new bd4((byte) 10);
                    b33Var.k0(objP);
                }
                f13Var5 = (f13) objP;
            } else {
                f13Var5 = f13Var3;
            }
            zq5 zq5VarN = m52.n(fh4Var.d, b33Var);
            if (((Boolean) fh4Var.c.getValue()).booleanValue()) {
                b33Var.b0(1125257654);
                String str2 = (String) zq5VarN.getValue();
                int i12 = i11 & 14;
                boolean z5 = i12 == 4 || b33Var.i(fh4Var);
                Object objP2 = b33Var.P();
                if (z5 || objP2 == zh0Var) {
                    objP2 = new g94(fh4Var, (byte) 7);
                    b33Var.k0(objP2);
                }
                h13 h13Var2 = (h13) objP2;
                String strI = un9.i(R.string.library_search_hint, b33Var);
                boolean z6 = i12 == 4 || b33Var.i(fh4Var);
                Object objP3 = b33Var.P();
                if (z6 || objP3 == zh0Var) {
                    objP3 = new f13() { // from class: we4
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b3 = b2;
                            dj9 dj9Var = dj9.a;
                            fh4 fh4Var2 = fh4Var;
                            switch (b3) {
                                case 0:
                                    fh4Var2.c.setValue(Boolean.FALSE);
                                    sj8 sj8Var = fh4Var2.d;
                                    sj8Var.getClass();
                                    sj8Var.n(null, "");
                                    break;
                                default:
                                    fh4Var2.c.setValue(Boolean.TRUE);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    b33Var.k0(objP3);
                }
                o42.s(str2, h13Var2, strI, (f13) objP3, null, b33Var, 0);
                b33Var = b33Var;
                b33Var.q(false);
                bool4 = bool5;
                f13Var6 = f13Var5;
            } else {
                b33Var.b0(1125483799);
                il5 il5Var = il5.b;
                ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var, 1.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
                ff1.l.getClass();
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(p74.W0);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, t.O0, el7VarA);
                nl8.B(b33Var, t.N0, sb6VarM);
                nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                nl8.y(b33Var);
                nl8.B(b33Var, t.M0, ll5VarB);
                int i13 = i11 >> 6;
                int i14 = i11 >> 3;
                Boolean bool6 = bool5;
                o42.F(obj, list, x13Var, z2, true, h13Var, f13Var, false, null, b33Var, (i13 & 7168) | (i13 & 14) | 24576 | (i13 & 112) | (i13 & 896) | (i14 & 458752) | (i14 & 3670016), 384);
                b33Var = b33Var;
                d6.j(b33Var, new e84(1.0f, true));
                if (str == null || str.length() == 0) {
                    i6 = 4;
                    bool3 = bool6;
                    z3 = false;
                    b33Var.b0(-2087139823);
                } else {
                    b33Var.b0(-2087212859);
                    bool3 = bool6;
                    i6 = 4;
                    z69.b(str, null, ((k76) b33Var.k(i89.a)).f, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var.k(i89.b)).i, b33Var, i14 & 14, 24576, 114682);
                    b33Var = b33Var;
                    z3 = false;
                }
                b33Var.q(z3);
                boolean z7 = ((i11 & 14) == i6 || b33Var.i(fh4Var)) ? true : z3;
                Object objP4 = b33Var.P();
                if (z7 || objP4 == zh0Var) {
                    z4 = true;
                    final char c2 = 1 == true ? 1 : 0;
                    objP4 = new f13() { // from class: we4
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b3 = c2;
                            dj9 dj9Var = dj9.a;
                            fh4 fh4Var2 = fh4Var;
                            switch (b3) {
                                case 0:
                                    fh4Var2.c.setValue(Boolean.FALSE);
                                    sj8 sj8Var = fh4Var2.d;
                                    sj8Var.getClass();
                                    sj8Var.n(null, "");
                                    break;
                                default:
                                    fh4Var2.c.setValue(Boolean.TRUE);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    b33Var.k0(objP4);
                } else {
                    z4 = true;
                }
                ah.f((f13) objP4, l68.m(rr5.j0(il5Var, 8.0f, 0.0f, bool3 == null ? 8.0f : 0.0f, 0.0f, 10), 40.0f), false, null, null, null, yd5.g, b33Var, 1572864, 60);
                if (bool3 != null) {
                    b33Var.b0(-2086790577);
                    bool4 = bool3;
                    f13Var6 = f13Var5;
                    ah.f(f13Var6, l68.m(rr5.j0(il5Var, 0.0f, 0.0f, 8.0f, 0.0f, 11), 40.0f), false, null, null, null, rw.Y(856848033, new w0(bool4, (byte) 19), b33Var), b33Var, ((i11 >> 27) & 14) | 1572912, 60);
                    b33Var.q(z3);
                } else {
                    f13Var6 = f13Var5;
                    bool4 = bool3;
                    b33Var.b0(-2086450383);
                    b33Var.q(z3);
                }
                b33Var.q(z4);
                b33Var.q(z3);
            }
            f13Var4 = f13Var6;
            bool2 = bool4;
        } else {
            b33Var.V();
            f13Var4 = f13Var3;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final Boolean bool7 = bool2;
            zb7VarU.d = new v13() { // from class: xe4
                @Override // defpackage.v13
                public final Object l(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    oz.H(fh4Var, str, obj, list, x13Var, z2, h13Var, f13Var, bool7, f13Var4, (lf1) obj2, o42.t0(i2 | 1), i3);
                    return dj9.a;
                }
            };
        }
    }

    public static final Bitmap H0(Context context) {
        Resources resources = context.getResources();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = false;
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resources, R.drawable.qris, options);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1200, 1200, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        float fMin = Math.min(1120.0f / bitmapDecodeResource.getWidth(), 1120.0f / bitmapDecodeResource.getHeight());
        Matrix matrix = new Matrix();
        matrix.setScale(fMin, fMin);
        matrix.postTranslate(wl1.C(bitmapDecodeResource.getWidth(), fMin, 1200.0f, 2.0f), wl1.C(bitmapDecodeResource.getHeight(), fMin, 1200.0f, 2.0f));
        Paint paint = new Paint();
        paint.setFilterBitmap(false);
        canvas.drawBitmap(bitmapDecodeResource, matrix, paint);
        return bitmapCreateBitmap;
    }

    public static final void I(o09 o09Var, lf1 lf1Var, int i2) {
        o09 o09Var2;
        b33 b33Var;
        o09 o09Var3;
        int i3;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-96417918);
        int i4 = (b33Var2.i(o09Var) ? 4 : 2) | i2;
        byte b2 = 0;
        if (b33Var2.S(i4 & 1, (i4 & 3) != 2)) {
            j09 j09Var = (j09) o09Var.e.getValue();
            if (tt3.o0(j09Var, i09.a)) {
                b33Var2.b0(947023166);
                b33Var2.q(false);
                o09Var2 = o09Var;
            } else {
                boolean zO0 = tt3.o0(j09Var, g09.a);
                zh0 zh0Var = kf1.a;
                if (zO0) {
                    b33Var2.b0(1831669414);
                    boolean zA = o09Var.a();
                    String str = (String) o09Var.g.getValue();
                    int i5 = i4 & 14;
                    boolean z2 = i5 == 4 || b33Var2.i(o09Var);
                    Object objP = b33Var2.P();
                    if (z2 || objP == zh0Var) {
                        i3 = i5;
                        w14 w14Var = new w14(1, o09Var, o09.class, "submitCode", "submitCode(Lcom/auvalys/music/feature/live/JoinCodes$Typed;)V", 0, (byte) 5);
                        b33Var2.k0(w14Var);
                        objP = w14Var;
                    } else {
                        i3 = i5;
                    }
                    h13 h13Var = (h13) ((h23) objP);
                    boolean z3 = i3 == 4 || b33Var2.i(o09Var);
                    Object objP2 = b33Var2.P();
                    if (z3 || objP2 == zh0Var) {
                        objP2 = new p29(o09Var, b2);
                        b33Var2.k0(objP2);
                    }
                    f13 f13Var = (f13) objP2;
                    boolean z4 = i3 == 4 || b33Var2.i(o09Var);
                    Object objP3 = b33Var2.P();
                    if (z4 || objP3 == zh0Var) {
                        objP3 = new ir6(0, o09Var, o09.class, "dismiss", "dismiss()V", 0, (byte) 20);
                        o09Var2 = o09Var;
                        b33Var2.k0(objP3);
                    } else {
                        o09Var2 = o09Var;
                    }
                    y32.d(zA, str, h13Var, f13Var, (f13) ((h23) objP3), b33Var2, 0);
                    b33Var2.q(false);
                } else {
                    if (!(j09Var instanceof h09)) {
                        throw yf9.c(b33Var2, 1831663093, false);
                    }
                    b33Var2.b0(1831674774);
                    v09 v09Var = ((h09) j09Var).b;
                    boolean zA2 = o09Var.a();
                    int i6 = i4 & 14;
                    boolean z5 = i6 == 4 || b33Var2.i(o09Var);
                    Object objP4 = b33Var2.P();
                    if (z5 || objP4 == zh0Var) {
                        o09Var3 = o09Var;
                        ir6 ir6Var = new ir6(0, o09Var3, o09.class, "confirm", "confirm()V", 0, (byte) 21);
                        b33Var2.k0(ir6Var);
                        objP4 = ir6Var;
                    } else {
                        o09Var3 = o09Var;
                    }
                    f13 f13Var2 = (f13) ((h23) objP4);
                    boolean z6 = i6 == 4 || b33Var2.i(o09Var3);
                    Object objP5 = b33Var2.P();
                    if (z6 || objP5 == zh0Var) {
                        ir6 ir6Var2 = new ir6(0, o09Var3, o09.class, "dismiss", "dismiss()V", 0, (byte) 22);
                        o09Var2 = o09Var3;
                        b33Var2.k0(ir6Var2);
                        objP5 = ir6Var2;
                    } else {
                        o09Var2 = o09Var3;
                    }
                    b33Var = b33Var2;
                    l80.c(v09Var, zA2, f13Var2, (f13) ((h23) objP5), b33Var, 0);
                    b33Var.q(false);
                }
            }
            b33Var = b33Var2;
        } else {
            o09Var2 = o09Var;
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gk5(o09Var2, i2, (byte) 22);
        }
    }

    public static bv5 I0(a77 a77Var) throws NumberFormatException, EOFException {
        int i2 = Integer.parseInt(a77Var.D(Long.MAX_VALUE));
        long j2 = Long.parseLong(a77Var.D(Long.MAX_VALUE));
        long j3 = Long.parseLong(a77Var.D(Long.MAX_VALUE));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i3 = Integer.parseInt(a77Var.D(Long.MAX_VALUE));
        for (int i4 = 0; i4 < i3; i4++) {
            String strD = a77Var.D(Long.MAX_VALUE);
            int iB0 = rp8.b0(strD, ':', 0, 6);
            if (iB0 == -1) {
                qi0.m("Unexpected header: ".concat(strD));
                return null;
            }
            String string = rp8.D0(strD.substring(0, iB0)).toString();
            String strSubstring = strD.substring(iB0 + 1);
            String lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Object arrayList = linkedHashMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(lowerCase, arrayList);
            }
            ((List) arrayList).add(strSubstring);
        }
        return new bv5(i2, j2, j3, new zu5(q65.n0(linkedHashMap)), null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x03bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void J(final wp7 wp7Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        l0 l0Var;
        o09 o09Var;
        zq5 zq5Var;
        zq5 zq5Var2;
        zq5 zq5Var3;
        zq5 zq5Var4;
        im1 im1Var;
        boolean z2;
        dj9 dj9Var;
        ne1 ne1Var;
        zq5 zq5Var5;
        k76 k76Var;
        String str;
        Object obj;
        zq5 zq5Var6;
        wp7 wp7Var2 = wp7Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1161934367);
        int i3 = i2 | (b33Var2.i(wp7Var2) ? 4 : 2);
        if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
            final bq bqVar = wp7Var2.a;
            zf2 zf2Var = wp7Var2.g;
            Context context = (Context) b33Var2.k(ch.b);
            final k76 k76Var2 = (k76) b33Var2.k(i89.a);
            Object objP = b33Var2.P();
            Object obj2 = kf1.a;
            if (objP == obj2) {
                objP = mj7.s0(b33Var2);
                b33Var2.k0(objP);
            }
            im1 im1Var2 = (im1) objP;
            l0 l0Var2 = wp7Var2.e;
            boolean zI = b33Var2.i(bqVar) | b33Var2.g(l0Var2);
            Object objP2 = b33Var2.P();
            if (zI || objP2 == obj2) {
                objP2 = new rm8((Object) bqVar, (Object) l0Var2, (byte) 9);
                b33Var2.k0(objP2);
            }
            o09 o09Var2 = (o09) zf2Var.a((h13) objP2, "temu.flow");
            zq5 zq5VarN = m52.n(n29.c, b33Var2);
            zq5 zq5VarN2 = m52.n(n29.e, b33Var2);
            zq5 zq5VarN3 = m52.n(fb8.d, b33Var2);
            final wb4 wb4VarA = yb4.a(0, 3, b33Var2);
            float fA = ((r02) b33Var2.k(jg1.i)).a();
            Object objP3 = b33Var2.P();
            if (objP3 == obj2) {
                objP3 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP3);
            }
            zq5 zq5Var7 = (zq5) objP3;
            Object objP4 = b33Var2.P();
            if (objP4 == obj2) {
                objP4 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP4);
            }
            zq5 zq5Var8 = (zq5) objP4;
            Object objP5 = b33Var2.P();
            if (objP5 == obj2) {
                objP5 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP5);
            }
            zq5 zq5Var9 = (zq5) objP5;
            boolean zI2 = b33Var2.i(context) | b33Var2.i(bqVar);
            Object objP6 = b33Var2.P();
            ek1 ek1Var = null;
            if (zI2 || objP6 == obj2) {
                l0Var = l0Var2;
                objP6 = new z62(context, bqVar, ek1Var, (byte) 1);
                b33Var2.k0(objP6);
            } else {
                l0Var = l0Var2;
            }
            dj9 dj9Var2 = dj9.a;
            mj7.W(b33Var2, (v13) objP6, dj9Var2);
            Object objP7 = b33Var2.P();
            if (objP7 == obj2) {
                objP7 = new mu8((byte) 22);
                b33Var2.k0(objP7);
            }
            Object obj3 = (g06) zf2Var.a((h13) objP7, "temu.joinOnce");
            boolean zI3 = ((i3 & 14) == 4 || b33Var2.i(wp7Var2)) | b33Var2.i(obj3) | b33Var2.i(o09Var2);
            Object objP8 = b33Var2.P();
            if (zI3 || objP8 == obj2) {
                o09Var = o09Var2;
                zq5Var = zq5VarN;
                zq5Var2 = zq5VarN2;
                zq5Var3 = zq5VarN3;
                zq5Var4 = zq5Var8;
                im1Var = im1Var2;
                z2 = true;
                dj9Var = dj9Var2;
                Object ht6Var = new ht6(wp7Var2, obj3, o09Var, null, (byte) 20);
                b33Var2.k0(ht6Var);
                objP8 = ht6Var;
            } else {
                o09Var = o09Var2;
                zq5Var = zq5VarN;
                zq5Var2 = zq5VarN2;
                zq5Var3 = zq5VarN3;
                zq5Var4 = zq5Var8;
                im1Var = im1Var2;
                z2 = true;
                dj9Var = dj9Var2;
            }
            mj7.W(b33Var2, (v13) objP8, dj9Var);
            mp2 mp2Var = l68.c;
            ll5 ll5VarH = bi1.h(mp2Var, k76Var2.a, z);
            b85 b85VarC = de0.c(t.j0, false);
            final o09 o09Var3 = o09Var;
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarH);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z3 = b33Var2.T;
            zq5 zq5Var10 = zq5Var3;
            f13 f13Var = p74.W0;
            if (z3) {
                b33Var2.l(f13Var);
            } else {
                b33Var2.n0();
            }
            ne1 ne1Var2 = t.O0;
            nl8.B(b33Var2, ne1Var2, b85VarC);
            ne1 ne1Var3 = t.N0;
            nl8.B(b33Var2, ne1Var3, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var4 = t.P0;
            nl8.B(b33Var2, ne1Var4, numValueOf);
            nl8.y(b33Var2);
            ne1 ne1Var5 = t.M0;
            nl8.B(b33Var2, ne1Var5, ll5VarB);
            b17 b17VarQ = k02.Q(b33Var2);
            final float fY = sp8.y(b33Var2);
            boolean zBooleanValue = ((Boolean) zq5Var9.getValue()).booleanValue();
            boolean zI4 = b33Var2.i(im1Var) | b33Var2.i(bqVar) | b33Var2.i(context);
            Object objP9 = b33Var2.P();
            if (zI4 || objP9 == obj2) {
                ne1Var = ne1Var5;
                zq5Var5 = zq5Var9;
                objP9 = new xs4(im1Var, zq5Var5, bqVar, context);
                b33Var2.k0(objP9);
            } else {
                ne1Var = ne1Var5;
                zq5Var5 = zq5Var9;
            }
            f13 f13Var2 = (f13) objP9;
            ce1 ce1VarY = rw.Y(-1804127774, new cc8(b17VarQ, fY, zq5Var5, (byte) 2), b33Var2);
            final zq5 zq5Var11 = zq5Var;
            final l0 l0Var3 = l0Var;
            ne1 ne1Var6 = ne1Var;
            final im1 im1Var3 = im1Var;
            final zq5 zq5Var12 = zq5Var2;
            x13 x13Var = new x13() { // from class: q29
                @Override // defpackage.x13
                public final Object d(Object obj4, Object obj5, Object obj6) {
                    lf1 lf1Var2 = (lf1) obj5;
                    int iIntValue = ((Integer) obj6).intValue();
                    ((oe0) obj4).getClass();
                    b33 b33Var3 = (b33) lf1Var2;
                    if (b33Var3.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                        z46 z46VarJ = rr5.j(0.0f, fY + 8.0f + 0.0f, 0.0f, wp7Var.h.a() + 24.0f + 0.0f, 5);
                        mp2 mp2Var2 = l68.c;
                        o09 o09Var4 = o09Var3;
                        boolean zI5 = b33Var3.i(o09Var4);
                        pj8 pj8Var = zq5Var11;
                        boolean zG = zI5 | b33Var3.g(pj8Var);
                        k76 k76Var3 = k76Var2;
                        boolean zG2 = zG | b33Var3.g(k76Var3);
                        im1 im1Var4 = im1Var3;
                        boolean zI6 = zG2 | b33Var3.i(im1Var4);
                        bq bqVar2 = bqVar;
                        boolean zI7 = zI6 | b33Var3.i(bqVar2);
                        pj8 pj8Var2 = zq5Var12;
                        boolean zG3 = zI7 | b33Var3.g(pj8Var2);
                        l0 l0Var4 = l0Var3;
                        boolean zG4 = zG3 | b33Var3.g(l0Var4);
                        Object objP10 = b33Var3.P();
                        if (zG4 || objP10 == kf1.a) {
                            mv3 mv3Var = new mv3(o09Var4, pj8Var, k76Var3, im1Var4, bqVar2, l0Var4, pj8Var2, (byte) 7);
                            b33Var3.k0(mv3Var);
                            objP10 = mv3Var;
                        }
                        e32.b(mp2Var2, wb4VarA, z46VarJ, false, null, null, null, false, null, (h13) objP10, b33Var3, 6, 504);
                    } else {
                        b33Var3.V();
                    }
                    return dj9.a;
                }
            };
            wp7Var2 = wp7Var;
            boolean z4 = z2;
            k02.g(zBooleanValue, f13Var2, mp2Var, b17VarQ, null, ce1VarY, false, 0.0f, rw.Y(1573935935, x13Var, b33Var2), b33Var2, 100860288, 208);
            b33Var = b33Var2;
            if (o09Var3.a() && tt3.o0((j09) o09Var3.e.getValue(), i09.a)) {
                b33Var.b0(840540505);
                b85 b85VarC2 = de0.c(t.n0, false);
                k76Var = k76Var2;
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, mp2Var);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(f13Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var2, b85VarC2);
                nl8.B(b33Var, ne1Var3, sb6VarM2);
                fo0.t(iHashCode2, b33Var, ne1Var4, b33Var);
                nl8.B(b33Var, ne1Var6, ll5VarB2);
                str = null;
                r55.g(null, b33Var, 0);
                b33Var.q(z4);
                b33Var.q(false);
            } else {
                k76Var = k76Var2;
                str = null;
                b33Var.b0(840646215);
                b33Var.q(false);
            }
            boolean zG = b33Var.g(wb4VarA) | b33Var.d(fA);
            Object objP10 = b33Var.P();
            if (zG) {
                obj = obj2;
            } else {
                obj = obj2;
                if (objP10 == obj) {
                }
                zq5Var6 = zq5Var4;
                sp8.e(un9.i(R.string.temu_title, b33Var), wp7Var2.f, (f13) objP10, null, null, null, false, false, null, rw.Y(1838431462, new zk8(zq5Var10, k76Var, zq5Var7, zq5Var4), b33Var), b33Var, 6, 6, 504);
                b33Var.q(z4);
                I(o09Var3, b33Var, 8);
                if (((Boolean) zq5Var6.getValue()).booleanValue()) {
                    b33Var.b0(-2038447007);
                    b33Var.q(false);
                } else {
                    b33Var.b0(-2039162952);
                    hb8 hb8Var = (hb8) zq5Var10.getValue();
                    String str2 = hb8Var != null ? hb8Var.b : str;
                    if (str2 == null) {
                        str2 = "";
                    }
                    String str3 = str2;
                    String strI = un9.i(R.string.temu_settings_rename, b33Var);
                    String strI2 = un9.i(R.string.social_name_hint, b33Var);
                    boolean zI5 = b33Var.i(bqVar) | b33Var.i(context);
                    Object objP11 = b33Var.P();
                    if (zI5 || objP11 == obj) {
                        objP11 = new y80(bqVar, context);
                        b33Var.k0(objP11);
                    }
                    h13 h13Var = (h13) objP11;
                    Object objP12 = b33Var.P();
                    if (objP12 == obj) {
                        objP12 = new xm8(zq5Var6, (byte) 14);
                        b33Var.k0(objP12);
                    }
                    f13 f13Var3 = (f13) objP12;
                    Object objP13 = b33Var.P();
                    if (objP13 == obj) {
                        objP13 = new mu8((byte) 20);
                        b33Var.k0(objP13);
                    }
                    s22.g(strI, str3, h13Var, f13Var3, null, strI2, false, 0, null, null, null, (h13) objP13, null, b33Var, 3072, 3072, 24496);
                    b33Var.q(false);
                }
            }
            objP10 = new lb3(wb4VarA, fA, (byte) 7);
            b33Var.k0(objP10);
            zq5Var6 = zq5Var4;
            sp8.e(un9.i(R.string.temu_title, b33Var), wp7Var2.f, (f13) objP10, null, null, null, false, false, null, rw.Y(1838431462, new zk8(zq5Var10, k76Var, zq5Var7, zq5Var4), b33Var), b33Var, 6, 6, 504);
            b33Var.q(z4);
            I(o09Var3, b33Var, 8);
            if (((Boolean) zq5Var6.getValue()).booleanValue()) {
            }
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new o19(wp7Var2, i2, (byte) 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object J0(bq bqVar, fk1 fk1Var) {
        f48 f48Var;
        Object tg7Var;
        if (fk1Var instanceof f48) {
            f48Var = (f48) fk1Var;
            int i2 = f48Var.j0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                f48Var.j0 = i2 - Integer.MIN_VALUE;
            } else {
                f48Var = new f48(fk1Var);
            }
        }
        Object objX0 = f48Var.i0;
        int i3 = f48Var.j0;
        boolean z2 = false;
        try {
            if (i3 == 0) {
                x32.R(objX0);
                px1 px1Var = w32.a;
                mw1 mw1Var = mw1.Z;
                d48 d48Var = new d48(bqVar, z2 ? 1 : 0, (byte) 2);
                f48Var.h0 = bqVar;
                f48Var.j0 = 1;
                objX0 = rr5.x0(mw1Var, d48Var, f48Var);
                jm1 jm1Var = jm1.X;
                if (objX0 == jm1Var) {
                    return jm1Var;
                }
            } else {
                if (i3 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                bqVar = f48Var.h0;
                x32.R(objX0);
            }
            tg7Var = (g7) objX0;
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        boolean z3 = tg7Var instanceof tg7;
        Object obj = tg7Var;
        if (z3) {
            obj = null;
        }
        g7 g7Var = (g7) obj;
        if (g7Var != null) {
            p34 p34Var = k5a.a;
            Context context = bqVar.a;
            String str = g7Var.a;
            String str2 = g7Var.b;
            String str3 = g7Var.c;
            ArrayList arrayList = g7Var.d;
            p34 p34Var2 = xk1.a;
            e99 e99VarJ0 = o42.j0(120, arrayList);
            String strQ0 = e99VarJ0 != null ? o42.q0(e99VarJ0, 240) : null;
            context.getClass();
            j5a j5aVar = (j5a) k5a.b.getValue();
            if (j5aVar != null) {
                if (str2 == null) {
                    str2 = j5aVar.f;
                }
                String str4 = str2;
                if (str3 == null) {
                    str3 = j5aVar.g;
                }
                String str5 = str3;
                if (strQ0 == null) {
                    strQ0 = j5aVar.h;
                }
                String str6 = j5aVar.a;
                String str7 = j5aVar.b;
                String str8 = j5aVar.c;
                int i4 = j5aVar.d;
                str6.getClass();
                k5a.d(context, bqVar, new j5a(i4, str6, str7, str8, str, str4, str5, strQ0));
            }
        }
        return dj9.a;
    }

    public static final void K(s09 s09Var, Integer num, f13 f13Var, lf1 lf1Var, int i2) {
        String strH;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1424918693);
        int i3 = i2 | (b33Var.i(s09Var) ? 4 : 2) | (b33Var.g(num) ? 32 : 16) | (b33Var.i(f13Var) ? 256 : 128);
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP;
            List list = s09Var.e;
            if (list.size() < 2) {
                strH = um2.h(b33Var, -747696334, R.string.temu_waiting_friends, b33Var, false);
            } else if (num != null) {
                b33Var.b0(-747693937);
                strH = un9.j(R.string.temu_match, new Object[]{num}, b33Var);
                b33Var.q(false);
            } else {
                b33Var.b0(-747691879);
                strH = un9.h(R.plurals.temu_n_members, list.size(), new Object[]{Integer.valueOf(list.size())}, b33Var);
                b33Var.q(false);
            }
            String str = strH;
            il5 il5Var = il5.b;
            ll5 ll5VarG0 = rr5.g0(t32.P(bi1.h(rr5.B(l68.j(l68.f(rr5.g0(il5Var, 20.0f, 5.0f), 1.0f), 72.0f, 0.0f, 2), hk7.b(16.0f)), k76Var.b, z), aq5Var, Float.valueOf(0.985f), false, null, f13Var, b33Var, ((i3 << 12) & 3670016) | 432, 28), 16.0f, 14.0f);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarG0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z2 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z2) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, el7VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            r09 r09Var = s09.Companion;
            sp8.d(s09Var, 0.0f, b33Var, (i3 & 14) | 8);
            d6.j(b33Var, l68.o(il5Var, 14.0f));
            e84 e84Var = new e84(1.0f, true);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, e84Var);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, ka1VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            String strU0 = u0(s09Var, b33Var);
            rb2 rb2Var = i89.b;
            z69.b(strU0, null, k76Var.e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(rb2Var)).c, b33Var, 0, 24960, 110586);
            d6.j(b33Var, l68.h(il5Var, 2.0f));
            z69.b(str, null, k76Var.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(rb2Var)).e, b33Var, 0, 24960, 110586);
            fo0.w(b33Var, true, il5Var, 8.0f, b33Var);
            e86 e86Var = di3.a;
            fi3.a(wl1.f(null, "chevron_right"), null, l68.m(il5Var, 20.0f), k76Var.g, b33Var, 432, 0);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new oc8((byte) 9, i2, s09Var, num, f13Var);
        }
    }

    public static final zk4 K0(int i2, int i3, lf1 lf1Var) {
        byte b2 = 0;
        boolean z2 = (i3 & 4) != 0;
        b33 b33Var = (b33) lf1Var;
        Object systemService = ((Context) b33Var.k(ch.b)).getSystemService("accessibility");
        systemService.getClass();
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        boolean z3 = ((((i2 & 896) ^ 384) > 256 && b33Var.h(z2)) || (i2 & 384) == 256) | ((((i2 & 14) ^ 6) > 4 && b33Var.h(true)) || (i2 & 6) == 4) | ((((i2 & 112) ^ 48) > 32 && b33Var.h(true)) || (i2 & 48) == 32);
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (z3 || objP == zh0Var) {
            objP = new zk4(true, true, z2);
            b33Var.k0(objP);
        }
        zk4 zk4Var = (zk4) objP;
        bi4 bi4Var = (bi4) b33Var.k(mv4.a);
        boolean zG = b33Var.g(zk4Var) | b33Var.i(accessibilityManager);
        Object objP2 = b33Var.P();
        if (zG || objP2 == zh0Var) {
            objP2 = new y(zk4Var, accessibilityManager, (byte) 3);
            b33Var.k0(objP2);
        }
        h13 h13Var = (h13) objP2;
        boolean zG2 = b33Var.g(zk4Var) | b33Var.i(accessibilityManager);
        Object objP3 = b33Var.P();
        if (zG2 || objP3 == zh0Var) {
            objP3 = new r4(zk4Var, accessibilityManager, b2);
            b33Var.k0(objP3);
        }
        s(bi4Var, h13Var, (f13) objP3, b33Var, 0);
        return zk4Var;
    }

    public static final void L(wp7 wp7Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1750359379);
        byte b2 = 2;
        int i3 = (b33Var.i(wp7Var) ? 4 : 2) | i2;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            if (tt3.o0(sg0.m0(wp7Var.f, b33Var), Boolean.TRUE)) {
                b33Var.b0(1531819420);
                J(wp7Var, b33Var, (i3 & 14) | 8);
            } else {
                b33Var.b0(1531820130);
                m(wp7Var, un9.i(R.string.temu_title, b33Var), b33Var, (i3 & 14) | 8);
            }
            b33Var.q(false);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new o19(wp7Var, i2, b2);
        }
    }

    public static final z23 L0(lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.Y(206, pf1.e);
        if (b33Var.T) {
            r78.y(b33Var.J);
        }
        Object objH = b33Var.H();
        he7 uh7Var = objH instanceof he7 ? (he7) objH : null;
        if (uh7Var == null) {
            uh7Var = new uh7(new y23(new z23(b33Var, b33Var.U, b33Var.q, b33Var.D, b33Var.h.x0)), -1);
            b33Var.l0(uh7Var);
        }
        ge7 ge7VarA = uh7Var.a();
        ge7VarA.getClass();
        z23 z23Var = ((y23) ge7VarA).X;
        z23Var.f.setValue(b33Var.m());
        b33Var.q(false);
        return z23Var;
    }

    public static final void M(wp7 wp7Var, lf1 lf1Var, int i2) {
        s09 s09Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(210410430);
        byte b2 = 4;
        int i3 = (b33Var.i(wp7Var) ? 4 : 2) | i2;
        boolean z2 = true;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            bq bqVar = wp7Var.a;
            boolean zI = b33Var.i(bqVar);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            String strU0 = null;
            boolean z3 = false;
            Object obj = objP;
            if (zI || objP == zh0Var) {
                d48 d48Var = new d48(bqVar, z3 ? 1 : 0, (byte) 9);
                b33Var.k0(d48Var);
                obj = d48Var;
            }
            mj7.W(b33Var, (v13) obj, dj9.a);
            List list = ((x19) m52.n(n29.c, b33Var).getValue()).a;
            if (list == null || (s09Var = (s09) i81.L0(list)) == null || s09Var.e.isEmpty()) {
                s09Var = null;
            }
            String strI = un9.i(R.string.temu_title, b33Var);
            hl3 hl3Var = (hl3) a19.b.getValue();
            if (s09Var == null) {
                b33Var.b0(1980176174);
            } else {
                b33Var.b0(1980176175);
                r09 r09Var = s09.Companion;
                strU0 = u0(s09Var, b33Var);
            }
            b33Var.q(false);
            if ((i3 & 14) != 4 && !b33Var.i(wp7Var)) {
                z2 = false;
            }
            boolean zI2 = b33Var.i(bqVar) | z2;
            Object objP2 = b33Var.P();
            Object obj2 = objP2;
            if (zI2 || objP2 == zh0Var) {
                w78 w78Var = new w78(wp7Var, bqVar, (byte) 11);
                b33Var.k0(w78Var);
                obj2 = w78Var;
            }
            n62.g(strI, hl3Var, strU0, 0L, false, false, (f13) obj2, b33Var, 0, 504);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new o19(wp7Var, i2, b2);
        }
    }

    public static final boolean M0(Context context) throws IOException {
        OutputStream outputStreamOpenOutputStream;
        if (Build.VERSION.SDK_INT < 29) {
            return false;
        }
        Bitmap bitmapH0 = H0(context);
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", "auvalys_qris.png");
        contentValues.put("mime_type", "image/png");
        contentValues.put("relative_path", Environment.DIRECTORY_PICTURES + "/Auvalys");
        Uri uriInsert = context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        if (uriInsert == null || (outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uriInsert)) == null) {
            return false;
        }
        try {
            boolean zCompress = bitmapH0.compress(Bitmap.CompressFormat.PNG, 100, outputStreamOpenOutputStream);
            outputStreamOpenOutputStream.close();
            return zCompress;
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0404  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void N(wp7 wp7Var, lf1 lf1Var, int i2) {
        wp7 wp7Var2;
        zq5 zq5Var;
        zq5 zq5Var2;
        zq5 zq5Var3;
        zq5 zq5Var4;
        zq5 zq5Var5;
        wp7 wp7Var3;
        boolean z2;
        Object objP;
        boolean z3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1146080376);
        int i3 = i2 | (b33Var.i(wp7Var) ? 4 : 2);
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            n72.e(0, b33Var);
            final bq bqVar = wp7Var.a;
            final j5a j5aVar = (j5a) k5a.b.getValue();
            Object objP2 = b33Var.P();
            Object obj = kf1.a;
            if (objP2 == obj) {
                String str = j5aVar != null ? j5aVar.a : null;
                if (str == null) {
                    str = "";
                }
                objP2 = n62.N(str);
                b33Var.k0(objP2);
            }
            zq5 zq5Var6 = (zq5) objP2;
            Object objP3 = b33Var.P();
            if (objP3 == obj) {
                String str2 = j5aVar != null ? j5aVar.b : null;
                if (str2 == null) {
                    str2 = "";
                }
                objP3 = n62.N(str2);
                b33Var.k0(objP3);
            }
            zq5 zq5Var7 = (zq5) objP3;
            Object objP4 = b33Var.P();
            if (objP4 == obj) {
                String str3 = j5aVar != null ? j5aVar.c : null;
                if (str3 == null) {
                    str3 = "";
                }
                objP4 = n62.N(str3);
                b33Var.k0(objP4);
            }
            zq5 zq5Var8 = (zq5) objP4;
            Object objP5 = b33Var.P();
            if (objP5 == obj) {
                objP5 = n62.N(String.valueOf(j5aVar != null ? j5aVar.d : 0));
                b33Var.k0(objP5);
            }
            zq5 zq5Var9 = (zq5) objP5;
            Object objP6 = b33Var.P();
            if (objP6 == obj) {
                String str4 = j5aVar != null ? j5aVar.e : null;
                if (str4 == null) {
                    str4 = "";
                }
                objP6 = n62.N(str4);
                b33Var.k0(objP6);
            }
            zq5 zq5Var10 = (zq5) objP6;
            Object objP7 = b33Var.P();
            if (objP7 == obj) {
                String str5 = j5aVar != null ? j5aVar.f : null;
                if (str5 == null) {
                    str5 = "";
                }
                objP7 = n62.N(str5);
                b33Var.k0(objP7);
            }
            final zq5 zq5Var11 = (zq5) objP7;
            Object objP8 = b33Var.P();
            if (objP8 == obj) {
                String str6 = j5aVar != null ? j5aVar.g : null;
                objP8 = n62.N(str6 != null ? str6 : "");
                b33Var.k0(objP8);
            }
            final zq5 zq5Var12 = (zq5) objP8;
            ll5 ll5VarH = bi1.h(l68.c, ((k76) b33Var.k(i89.a)).a, z);
            vs vsVar = rw.e;
            lb0 lb0Var = t.v0;
            ka1 ka1VarA = ia1.a(vsVar, lb0Var, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
            ff1.l.getClass();
            b33Var.e0();
            boolean z4 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z4) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            r55.n(un9.i(R.string.account_token_login, b33Var), wp7Var.f, false, null, null, b33Var, 0);
            ll5 ll5VarF0 = rr5.f0(st3.N(new e84(1.0f, true), st3.E(b33Var), false, 14), 16.0f);
            byte b2 = 6;
            ka1 ka1VarA2 = ia1.a(new ys(10.0f, true, new qi0(b2)), lb0Var, b33Var, 6);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarF0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, ka1VarA2);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            String str7 = (String) zq5Var6.getValue();
            il5 il5Var = il5.b;
            ll5 ll5VarF = l68.f(il5Var, 1.0f);
            Object objP9 = b33Var.P();
            if (objP9 == obj) {
                zq5Var = zq5Var6;
                objP9 = new xq7(zq5Var, b2);
                b33Var.k0(objP9);
            } else {
                zq5Var = zq5Var6;
            }
            boolean z5 = false;
            f72.i(str7, (h13) objP9, ll5VarF, false, null, l6a.h, null, null, null, null, false, 0, 3, null, null, b33Var, 1573296, 805306368, 7864248);
            String str8 = (String) zq5Var7.getValue();
            ll5 ll5VarF2 = l68.f(il5Var, 1.0f);
            Object objP10 = b33Var.P();
            if (objP10 == obj) {
                zq5Var2 = zq5Var7;
                objP10 = new xq7(zq5Var2, (byte) 7);
                b33Var.k0(objP10);
            } else {
                zq5Var2 = zq5Var7;
            }
            final zq5 zq5Var13 = zq5Var2;
            f72.i(str8, (h13) objP10, ll5VarF2, false, null, l6a.i, null, null, null, null, true, 0, 0, null, null, b33Var, 1573296, 12582912, 8257464);
            String str9 = (String) zq5Var8.getValue();
            ll5 ll5VarF3 = l68.f(il5Var, 1.0f);
            Object objP11 = b33Var.P();
            if (objP11 == obj) {
                zq5Var3 = zq5Var8;
                objP11 = new xq7(zq5Var3, (byte) 8);
                b33Var.k0(objP11);
            } else {
                zq5Var3 = zq5Var8;
            }
            final zq5 zq5Var14 = zq5Var3;
            f72.i(str9, (h13) objP11, ll5VarF3, false, null, l6a.j, null, null, null, null, true, 0, 0, null, null, b33Var, 1573296, 12582912, 8257464);
            String str10 = (String) zq5Var9.getValue();
            ll5 ll5VarF4 = l68.f(il5Var, 1.0f);
            Object objP12 = b33Var.P();
            if (objP12 == obj) {
                zq5Var4 = zq5Var9;
                objP12 = new xq7(zq5Var4, (byte) 9);
                b33Var.k0(objP12);
            } else {
                zq5Var4 = zq5Var9;
            }
            final zq5 zq5Var15 = zq5Var4;
            f72.i(str10, (h13) objP12, ll5VarF4, false, null, l6a.k, null, null, null, null, true, 0, 0, null, null, b33Var, 1573296, 12582912, 8257464);
            String str11 = (String) zq5Var10.getValue();
            ll5 ll5VarF5 = l68.f(il5Var, 1.0f);
            Object objP13 = b33Var.P();
            if (objP13 == obj) {
                zq5Var5 = zq5Var10;
                objP13 = new xq7(zq5Var5, (byte) 10);
                b33Var.k0(objP13);
            } else {
                zq5Var5 = zq5Var10;
            }
            final zq5 zq5Var16 = zq5Var5;
            f72.i(str11, (h13) objP13, ll5VarF5, false, null, l6a.l, null, null, null, null, true, 0, 0, null, null, b33Var, 1573296, 12582912, 8257464);
            String str12 = (String) zq5Var11.getValue();
            ll5 ll5VarF6 = l68.f(il5Var, 1.0f);
            Object objP14 = b33Var.P();
            if (objP14 == obj) {
                objP14 = new xq7(zq5Var11, (byte) 11);
                b33Var.k0(objP14);
            }
            f72.i(str12, (h13) objP14, ll5VarF6, false, null, l6a.m, null, null, null, null, true, 0, 0, null, null, b33Var, 1573296, 12582912, 8257464);
            String str13 = (String) zq5Var12.getValue();
            ll5 ll5VarF7 = l68.f(il5Var, 1.0f);
            Object objP15 = b33Var.P();
            if (objP15 == obj) {
                objP15 = new xq7(zq5Var12, (byte) 12);
                b33Var.k0(objP15);
            }
            f72.i(str13, (h13) objP15, ll5VarF7, false, null, l6a.n, null, null, null, null, true, 0, 0, null, null, b33Var, 1573296, 12582912, 8257464);
            String strK = wl1.k(8.0f, R.string.explore_set_save, b33Var, b33Var, il5Var);
            boolean zI = b33Var.i(bqVar) | b33Var.i(j5aVar);
            if ((i3 & 14) != 4) {
                wp7Var3 = wp7Var;
                if (b33Var.i(wp7Var3)) {
                }
                z2 = zI | z5;
                objP = b33Var.P();
                if (!z2 || objP == obj) {
                    final zq5 zq5Var17 = zq5Var;
                    final wp7 wp7Var4 = wp7Var3;
                    z3 = true;
                    f13 f13Var = new f13() { // from class: a48
                        @Override // defpackage.f13
                        public final Object a() {
                            zq5 zq5Var18 = zq5Var17;
                            boolean zR = rp8.R((String) zq5Var18.getValue(), "SAPISID", false);
                            bq bqVar2 = bqVar;
                            dj9 dj9Var = dj9.a;
                            if (!zR) {
                                x32.P(bqVar2.a, R.string.account_token_needs_sapisid, new Object[0]);
                                return dj9Var;
                            }
                            p34 p34Var = k5a.a;
                            Context context = bqVar2.a;
                            String string = rp8.D0((String) zq5Var18.getValue()).toString();
                            String string2 = rp8.D0((String) zq5Var13.getValue()).toString();
                            String str14 = string2.length() == 0 ? null : string2;
                            String string3 = rp8.D0((String) zq5Var14.getValue()).toString();
                            String str15 = string3.length() == 0 ? null : string3;
                            Integer numP = zp8.P((String) zq5Var15.getValue());
                            int iIntValue = numP != null ? numP.intValue() : 0;
                            String string4 = rp8.D0((String) zq5Var16.getValue()).toString();
                            String str16 = string4.length() == 0 ? null : string4;
                            String string5 = rp8.D0((String) zq5Var11.getValue()).toString();
                            String str17 = string5.length() == 0 ? null : string5;
                            String string6 = rp8.D0((String) zq5Var12.getValue()).toString();
                            String str18 = string6.length() == 0 ? null : string6;
                            j5a j5aVar2 = j5aVar;
                            k5a.d(context, bqVar2, new j5a(iIntValue, string, str14, str15, str16, str17, str18, j5aVar2 != null ? j5aVar2.h : null));
                            rr5.Y(bqVar2.b, null, null, new d48(bqVar2, null, (byte) 1), 3);
                            g8 g8Var = g8.a;
                            g8.a(bqVar2, true);
                            wp7Var4.f.a();
                            return dj9Var;
                        }
                    };
                    wp7Var2 = wp7Var4;
                    b33Var.k0(f13Var);
                    objP = f13Var;
                } else {
                    z3 = true;
                    wp7Var2 = wp7Var3;
                }
                b33Var = b33Var;
                nc1.f(strK, null, false, (f13) objP, b33Var, 0, 6);
                d6.j(b33Var, l68.m(il5Var, wp7Var2.h.a()));
                b33Var.q(z3);
                b33Var.q(z3);
            } else {
                wp7Var3 = wp7Var;
            }
            z5 = true;
            z2 = zI | z5;
            objP = b33Var.P();
            if (z2) {
                final zq5 zq5Var172 = zq5Var;
                final wp7 wp7Var42 = wp7Var3;
                z3 = true;
                f13 f13Var2 = new f13() { // from class: a48
                    @Override // defpackage.f13
                    public final Object a() {
                        zq5 zq5Var18 = zq5Var172;
                        boolean zR = rp8.R((String) zq5Var18.getValue(), "SAPISID", false);
                        bq bqVar2 = bqVar;
                        dj9 dj9Var = dj9.a;
                        if (!zR) {
                            x32.P(bqVar2.a, R.string.account_token_needs_sapisid, new Object[0]);
                            return dj9Var;
                        }
                        p34 p34Var = k5a.a;
                        Context context = bqVar2.a;
                        String string = rp8.D0((String) zq5Var18.getValue()).toString();
                        String string2 = rp8.D0((String) zq5Var13.getValue()).toString();
                        String str14 = string2.length() == 0 ? null : string2;
                        String string3 = rp8.D0((String) zq5Var14.getValue()).toString();
                        String str15 = string3.length() == 0 ? null : string3;
                        Integer numP = zp8.P((String) zq5Var15.getValue());
                        int iIntValue = numP != null ? numP.intValue() : 0;
                        String string4 = rp8.D0((String) zq5Var16.getValue()).toString();
                        String str16 = string4.length() == 0 ? null : string4;
                        String string5 = rp8.D0((String) zq5Var11.getValue()).toString();
                        String str17 = string5.length() == 0 ? null : string5;
                        String string6 = rp8.D0((String) zq5Var12.getValue()).toString();
                        String str18 = string6.length() == 0 ? null : string6;
                        j5a j5aVar2 = j5aVar;
                        k5a.d(context, bqVar2, new j5a(iIntValue, string, str14, str15, str16, str17, str18, j5aVar2 != null ? j5aVar2.h : null));
                        rr5.Y(bqVar2.b, null, null, new d48(bqVar2, null, (byte) 1), 3);
                        g8 g8Var = g8.a;
                        g8.a(bqVar2, true);
                        wp7Var42.f.a();
                        return dj9Var;
                    }
                };
                wp7Var2 = wp7Var42;
                b33Var.k0(f13Var2);
                objP = f13Var2;
                b33Var = b33Var;
                nc1.f(strK, null, false, (f13) objP, b33Var, 0, 6);
                d6.j(b33Var, l68.m(il5Var, wp7Var2.h.a()));
                b33Var.q(z3);
                b33Var.q(z3);
            }
        } else {
            wp7Var2 = wp7Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new wv4(wp7Var2, i2, (byte) 18);
        }
    }

    public static final void N0(Context context) throws IOException {
        File file = new File(context.getCacheDir(), "shared");
        file.mkdirs();
        File file2 = new File(file, "auvalys_qris.png");
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            H0(context).compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.close();
            int i2 = LookFileProvider.l0;
            Intent intentAddFlags = new Intent("android.intent.action.SEND").setType("image/png").putExtra("android.intent.extra.STREAM", FileProvider.c(context, i52.j(context), file2)).addFlags(1);
            intentAddFlags.getClass();
            context.startActivity(Intent.createChooser(intentAddFlags, null).addFlags(268435456));
        } finally {
        }
    }

    public static final void O(wp7 wp7Var, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1949970624);
        int i3 = (b33Var.i(wp7Var) ? 4 : 2) | i2 | (b33Var.i(f13Var) ? 32 : 16) | (b33Var.i(f13Var2) ? 256 : 128);
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = mj7.s0(b33Var);
                b33Var.k0(objP);
            }
            ln9 ln9VarO = c0a.o(wp7Var.a, b33Var);
            E(f13Var, rw.Y(2059944711, new z38((Object) ln9VarO, objP, (Object) f13Var2, (byte) 9), b33Var), rw.Y(-1761503642, new z38(k76Var, ln9VarO, false, m52.n(b8.d, b33Var), (byte) 10), b33Var), b33Var, ((i3 >> 3) & 14) | 432);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new oc8((byte) 13, i2, wp7Var, f13Var, f13Var2);
        }
    }

    public static void O0(j86 j86Var) {
        int iF = j86Var.f() + 1;
        j86Var.j(8);
        for (int i2 = 0; i2 < iF; i2++) {
            j86Var.f();
            j86Var.f();
            j86Var.i();
        }
        j86Var.j(20);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void P(final wp7 wp7Var, final f13 f13Var, lf1 lf1Var, int i2) {
        int i3;
        b33 b33Var;
        f13 f13Var2;
        wp7 wp7Var2;
        byte b2;
        Object objA;
        Object sx9Var;
        zq5 zq5Var;
        int i4;
        Object obj;
        zq5 zq5Var2;
        int i5;
        List list;
        Object obj2;
        zq5 zq5Var3;
        zq5 zq5Var4;
        boolean z2;
        Object z35Var;
        Boolean bool;
        boolean zI;
        Object objP;
        Object objP2;
        Object objP3;
        Object obj3;
        Object objP4;
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1854946616);
        int i6 = i2 | (b33Var2.i(wp7Var) ? 4 : 2) | (b33Var2.i(f13Var) ? 32 : 16);
        byte b3 = 0;
        if (b33Var2.S(i6 & 1, (i6 & 19) != 18)) {
            k76 k76Var = (k76) b33Var2.k(i89.a);
            bq bqVar = wp7Var.a;
            Object objP5 = b33Var2.P();
            Object obj4 = kf1.a;
            if (objP5 == obj4) {
                objP5 = rr5.a(0.0f);
                b33Var2.k0(objP5);
            }
            um umVar = (um) objP5;
            Object objP6 = b33Var2.P();
            if (objP6 == obj4) {
                objP6 = mj7.s0(b33Var2);
                b33Var2.k0(objP6);
            }
            im1 im1Var = (im1) objP6;
            Object[] objArr = new Object[0];
            Object objP7 = b33Var2.P();
            byte b4 = 27;
            if (objP7 == obj4) {
                objP7 = new f79(b4);
                b33Var2.k0(objP7);
            }
            zq5 zq5Var5 = (zq5) f72.T(objArr, (f13) objP7, b33Var2, 48);
            Object[] objArr2 = new Object[0];
            Object objP8 = b33Var2.P();
            if (objP8 == obj4) {
                objP8 = new f79((byte) 28);
                b33Var2.k0(objP8);
            }
            zq5 zq5Var6 = (zq5) f72.T(objArr2, (f13) objP8, b33Var2, 48);
            Object[] objArr3 = new Object[0];
            Object objP9 = b33Var2.P();
            if (objP9 == obj4) {
                objP9 = new f79((byte) 29);
                b33Var2.k0(objP9);
            }
            zq5 zq5Var7 = (zq5) f72.T(objArr3, (f13) objP9, b33Var2, 48);
            Object[] objArr4 = new Object[0];
            Object objP10 = b33Var2.P();
            if (objP10 == obj4) {
                objP10 = new rx9(b3);
                b33Var2.k0(objP10);
            }
            zq5 zq5Var8 = (zq5) f72.T(objArr4, (f13) objP10, b33Var2, 48);
            Object objP11 = b33Var2.P();
            if (objP11 == obj4) {
                objP11 = n62.N(Boolean.TRUE);
                b33Var2.k0(objP11);
            }
            zq5 zq5Var9 = (zq5) objP11;
            Object objP12 = b33Var2.P();
            if (objP12 == obj4) {
                objP12 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP12);
            }
            zq5 zq5Var10 = (zq5) objP12;
            Object objP13 = b33Var2.P();
            if (objP13 == obj4) {
                objP13 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP13);
            }
            zq5 zq5Var11 = (zq5) objP13;
            boolean zBooleanValue = ((Boolean) zq5Var6.getValue()).booleanValue();
            boolean zH = b33Var2.h(((Boolean) zq5Var7.getValue()).booleanValue()) | b33Var2.h(zBooleanValue) | b33Var2.h(((Boolean) zq5Var8.getValue()).booleanValue());
            Object objP14 = b33Var2.P();
            if (zH || objP14 == obj4) {
                if (((Boolean) zq5Var8.getValue()).booleanValue()) {
                    jk4 jk4VarI = r55.I();
                    if (((Boolean) zq5Var6.getValue()).booleanValue()) {
                        jk4VarI.add(kn7.Y);
                    }
                    if (((Boolean) zq5Var7.getValue()).booleanValue()) {
                        jk4VarI.add(kn7.Z);
                    }
                    objA = r55.A(jk4VarI);
                } else {
                    objA = ge2.X;
                }
                objP14 = objA;
                b33Var2.k0(objP14);
            }
            List list2 = (List) objP14;
            boolean zI2 = b33Var2.i(umVar);
            Object objP15 = b33Var2.P();
            if (zI2 || objP15 == obj4) {
                objP15 = new j47(umVar, null, (byte) 9);
                b33Var2.k0(objP15);
            }
            dj9 dj9Var = dj9.a;
            mj7.W(b33Var2, (v13) objP15, dj9Var);
            boolean zI3 = b33Var2.i(bqVar);
            Object objP16 = b33Var2.P();
            if (zI3 || objP16 == obj4) {
                objP16 = new t40(bqVar, (byte) 8);
                b33Var2.k0(objP16);
            }
            mj7.R(dj9Var, (h13) objP16, b33Var2);
            boolean z3 = ((kn7) zq5Var5.getValue()) != kn7.X;
            int i7 = i6 & 112;
            boolean zI4 = (i7 == 32) | b33Var2.i(list2) | b33Var2.g(zq5Var5) | b33Var2.i(im1Var) | b33Var2.i(umVar);
            Object objP17 = b33Var2.P();
            if (zI4 || objP17 == obj4) {
                zq5Var = zq5Var5;
                i4 = i7;
                obj = obj4;
                zq5Var2 = zq5Var8;
                i5 = 0;
                sx9Var = new sx9(list2, zq5Var, f13Var, im1Var, zq5Var11, umVar, zq5Var9, (byte) 0);
                list = list2;
                b33Var2.k0(sx9Var);
            } else {
                i4 = i7;
                obj = obj4;
                list = list2;
                i5 = 0;
                sx9Var = objP17;
                zq5Var = zq5Var5;
                zq5Var2 = zq5Var8;
            }
            sd0.a(z3, (f13) sx9Var, b33Var2, i5, i5);
            boolean zO0 = tt3.o0(sg0.l0(b33Var2), Boolean.TRUE);
            Boolean boolValueOf = Boolean.valueOf(zO0);
            boolean zH2 = (i4 == 32) | b33Var2.h(zO0) | b33Var2.g(zq5Var2) | b33Var2.i(im1Var) | b33Var2.i(bqVar) | b33Var2.g(zq5Var6) | b33Var2.g(zq5Var7) | b33Var2.i(umVar) | b33Var2.g(zq5Var);
            Object objP18 = b33Var2.P();
            if (zH2) {
                obj2 = obj;
            } else {
                obj2 = obj;
                if (objP18 != obj2) {
                    z2 = zO0;
                    bool = boolValueOf;
                    z35Var = objP18;
                    zq5Var3 = zq5Var11;
                    zq5Var4 = zq5Var10;
                }
                mj7.W(b33Var2, (v13) z35Var, bool);
                mp2 mp2Var = l68.c;
                zI = b33Var2.i(umVar);
                objP = b33Var2.P();
                if (!zI || objP == obj2) {
                    objP = new cc1(umVar, (byte) 23);
                    b33Var2.k0(objP);
                }
                ll5 ll5VarH = bi1.h(yd5.C(mp2Var, (h13) objP), k76Var.a, z);
                objP2 = b33Var2.P();
                if (objP2 == obj2) {
                    objP2 = fo0.h(b33Var2);
                }
                aq5 aq5Var = (aq5) objP2;
                objP3 = b33Var2.P();
                if (objP3 != obj2) {
                    objP3 = new rx9((byte) 1);
                    b33Var2.k0(objP3);
                }
                ll5 ll5VarY = eh9.Y(ll5VarH, aq5Var, null, false, null, null, (f13) objP3, 28);
                b85 b85VarC = de0.c(t.j0, false);
                obj3 = obj2;
                int iHashCode = Long.hashCode(b33Var2.U);
                sb6 sb6VarM = b33Var2.m();
                ll5 ll5VarB = bi1.B(b33Var2, ll5VarY);
                ff1.l.getClass();
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.n0();
                } else {
                    b33Var2.l(p74.W0);
                }
                nl8.B(b33Var2, t.O0, b85VarC);
                nl8.B(b33Var2, t.N0, sb6VarM);
                nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
                nl8.y(b33Var2);
                nl8.B(b33Var2, t.M0, ll5VarB);
                kn7 kn7Var = (kn7) zq5Var.getValue();
                objP4 = b33Var2.P();
                if (objP4 == obj3) {
                    objP4 = new xq7(zq5Var9, (byte) 27);
                    b33Var2.k0(objP4);
                }
                h13 h13Var = (h13) objP4;
                final zq5 zq5Var12 = zq5Var;
                final zq5 zq5Var13 = zq5Var4;
                final um umVar2 = umVar;
                final zq5 zq5Var14 = zq5Var9;
                final List list3 = list;
                b2 = 1;
                b33Var = b33Var2;
                final zq5 zq5Var15 = zq5Var2;
                final boolean z4 = z2;
                final im1 im1Var2 = im1Var;
                final zq5 zq5Var16 = zq5Var3;
                i3 = i2;
                y13 y13Var = new y13() { // from class: tx9
                    @Override // defpackage.y13
                    public final Object j(Object obj5, Object obj6, Object obj7, Object obj8) {
                        zq5 zq5Var17;
                        Object obj9;
                        zh0 zh0Var;
                        zq5 zq5Var18;
                        final kn7 kn7Var2 = (kn7) obj6;
                        lf1 lf1Var2 = (lf1) obj7;
                        int iIntValue = ((Integer) obj8).intValue();
                        ((in) obj5).getClass();
                        kn7Var2.getClass();
                        if ((iIntValue & 48) == 0) {
                            iIntValue |= ((b33) lf1Var2).e(kn7Var2.ordinal()) ? 32 : 16;
                        }
                        b33 b33Var3 = (b33) lf1Var2;
                        if (b33Var3.S(iIntValue & 1, (iIntValue & 145) != 144)) {
                            int iOrdinal = kn7Var2.ordinal();
                            final im1 im1Var3 = im1Var2;
                            final um umVar3 = umVar2;
                            final f13 f13Var3 = f13Var;
                            final zq5 zq5Var19 = zq5Var12;
                            int i8 = iIntValue;
                            final List list4 = list3;
                            final wp7 wp7Var3 = wp7Var;
                            final zq5 zq5Var20 = zq5Var16;
                            final zq5 zq5Var21 = zq5Var14;
                            zh0 zh0Var2 = kf1.a;
                            if (iOrdinal == 0) {
                                b33Var3.b0(2101442541);
                                boolean zBooleanValue2 = ((Boolean) zq5Var13.getValue()).booleanValue();
                                boolean z5 = z4;
                                if (!zBooleanValue2 && !((Boolean) zq5Var20.getValue()).booleanValue() && (!z5 || ((Boolean) zq5Var15.getValue()).booleanValue())) {
                                    z = false;
                                }
                                boolean zI5 = b33Var3.i(im1Var3) | b33Var3.i(umVar3) | b33Var3.g(f13Var3) | b33Var3.g(zq5Var19) | b33Var3.i(list4);
                                Object objP19 = b33Var3.P();
                                if (zI5 || objP19 == zh0Var2) {
                                    sx9 sx9Var2 = new sx9(list4, zq5Var19, f13Var3, im1Var3, zq5Var20, umVar3, zq5Var21, (byte) 1);
                                    f13Var3 = f13Var3;
                                    zq5Var17 = zq5Var20;
                                    b33Var3.k0(sx9Var2);
                                    objP19 = sx9Var2;
                                } else {
                                    zq5Var17 = zq5Var20;
                                }
                                f13 f13Var4 = (f13) objP19;
                                boolean zI6 = b33Var3.i(im1Var3) | b33Var3.i(umVar3) | b33Var3.g(f13Var3);
                                Object objP20 = b33Var3.P();
                                if (zI6 || objP20 == zh0Var2) {
                                    objP20 = new ea7(umVar3, im1Var3, f13Var3, zq5Var17);
                                    b33Var3.k0(objP20);
                                }
                                f13 f13Var5 = (f13) objP20;
                                boolean zI7 = b33Var3.i(im1Var3) | b33Var3.i(umVar3) | b33Var3.g(f13Var3) | b33Var3.i(wp7Var3);
                                Object objP21 = b33Var3.P();
                                if (zI7 || objP21 == zh0Var2) {
                                    final byte b5 = 0;
                                    final zq5 zq5Var22 = zq5Var17;
                                    f13 f13Var6 = new f13() { // from class: ux9
                                        @Override // defpackage.f13
                                        public final Object a() {
                                            byte b6 = b5;
                                            dj9 dj9Var2 = dj9.a;
                                            um umVar4 = umVar3;
                                            zq5 zq5Var23 = zq5Var22;
                                            im1 im1Var4 = im1Var3;
                                            final wp7 wp7Var4 = wp7Var3;
                                            final f13 f13Var7 = f13Var3;
                                            switch (b6) {
                                                case 0:
                                                    final byte b7 = 0;
                                                    oz.Q(umVar4, im1Var4, new f13() { // from class: qx9
                                                        @Override // defpackage.f13
                                                        public final Object a() {
                                                            l0 l0Var;
                                                            byte b8 = b7;
                                                            dj9 dj9Var3 = dj9.a;
                                                            wp7 wp7Var5 = wp7Var4;
                                                            f13 f13Var8 = f13Var7;
                                                            switch (b8) {
                                                                case 0:
                                                                    f13Var8.a();
                                                                    l0Var = wp7Var5.e;
                                                                    break;
                                                                default:
                                                                    f13Var8.a();
                                                                    l0Var = wp7Var5.e;
                                                                    break;
                                                            }
                                                            um2.t("account.signin", l0Var);
                                                            return dj9Var3;
                                                        }
                                                    }, zq5Var23);
                                                    break;
                                                default:
                                                    final byte b8 = 1;
                                                    oz.Q(umVar4, im1Var4, new f13() { // from class: qx9
                                                        @Override // defpackage.f13
                                                        public final Object a() {
                                                            l0 l0Var;
                                                            byte b82 = b8;
                                                            dj9 dj9Var3 = dj9.a;
                                                            wp7 wp7Var5 = wp7Var4;
                                                            f13 f13Var8 = f13Var7;
                                                            switch (b82) {
                                                                case 0:
                                                                    f13Var8.a();
                                                                    l0Var = wp7Var5.e;
                                                                    break;
                                                                default:
                                                                    f13Var8.a();
                                                                    l0Var = wp7Var5.e;
                                                                    break;
                                                            }
                                                            um2.t("account.signin", l0Var);
                                                            return dj9Var3;
                                                        }
                                                    }, zq5Var23);
                                                    break;
                                            }
                                            return dj9Var2;
                                        }
                                    };
                                    b33Var3.k0(f13Var6);
                                    objP21 = f13Var6;
                                }
                                oz.n(z5, z, f13Var4, f13Var5, (f13) objP21, b33Var3, 0);
                                b33Var3.q(false);
                            } else if (iOrdinal == 1) {
                                b33Var3.b0(2101455044);
                                boolean zI8 = b33Var3.i(list4) | ((i8 & 112) == 32) | b33Var3.i(im1Var3) | b33Var3.i(umVar3) | b33Var3.g(f13Var3) | b33Var3.g(zq5Var19);
                                Object objP22 = b33Var3.P();
                                if (zI8 || objP22 == zh0Var2) {
                                    final byte b6 = 0;
                                    f13 f13Var7 = new f13() { // from class: vx9
                                        @Override // defpackage.f13
                                        public final Object a() {
                                            kn7 kn7Var3;
                                            kn7 kn7Var4;
                                            byte b7 = b6;
                                            dj9 dj9Var2 = dj9.a;
                                            kn7 kn7Var5 = null;
                                            kn7 kn7Var6 = kn7.X;
                                            kn7 kn7Var7 = kn7Var2;
                                            List list5 = list4;
                                            switch (b7) {
                                                case 0:
                                                    list5.getClass();
                                                    if (kn7Var7 != kn7Var6) {
                                                        int iIndexOf = list5.indexOf(kn7Var7);
                                                        if (iIndexOf > 0) {
                                                            kn7Var5 = (kn7) list5.get(iIndexOf - 1);
                                                            kn7Var3 = kn7Var5;
                                                        } else {
                                                            kn7Var3 = kn7Var6;
                                                        }
                                                    } else {
                                                        kn7Var3 = kn7Var5;
                                                    }
                                                    if (kn7Var3 != null) {
                                                        oz.R(f13Var3, im1Var3, zq5Var20, umVar3, zq5Var19, zq5Var21, kn7Var3);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    list5.getClass();
                                                    if (kn7Var7 != kn7Var6) {
                                                        int iIndexOf2 = list5.indexOf(kn7Var7);
                                                        if (iIndexOf2 > 0) {
                                                            kn7Var5 = (kn7) list5.get(iIndexOf2 - 1);
                                                            kn7Var4 = kn7Var5;
                                                        } else {
                                                            kn7Var4 = kn7Var6;
                                                        }
                                                    } else {
                                                        kn7Var4 = kn7Var5;
                                                    }
                                                    if (kn7Var4 != null) {
                                                        oz.R(f13Var3, im1Var3, zq5Var20, umVar3, zq5Var19, zq5Var21, kn7Var4);
                                                        break;
                                                    }
                                                    break;
                                            }
                                            return dj9Var2;
                                        }
                                    };
                                    b33Var3.k0(f13Var7);
                                    objP22 = f13Var7;
                                }
                                f13 f13Var8 = (f13) objP22;
                                boolean zI9 = b33Var3.i(im1Var3) | b33Var3.i(umVar3) | b33Var3.g(f13Var3) | b33Var3.g(zq5Var19) | b33Var3.i(list4);
                                Object objP23 = b33Var3.P();
                                if (zI9 || objP23 == zh0Var2) {
                                    sx9 sx9Var3 = new sx9(list4, zq5Var19, f13Var3, im1Var3, zq5Var20, umVar3, zq5Var21, (byte) 2);
                                    b33Var3.k0(sx9Var3);
                                    objP23 = sx9Var3;
                                }
                                oz.O(wp7Var3, f13Var8, (f13) objP23, b33Var3, 8);
                                b33Var3.q(false);
                            } else {
                                if (iOrdinal != 2) {
                                    throw yf9.c(b33Var3, 2101440904, false);
                                }
                                b33Var3.b0(2101460110);
                                boolean zI10 = b33Var3.i(list4) | ((i8 & 112) == 32) | b33Var3.i(im1Var3) | b33Var3.i(umVar3) | b33Var3.g(f13Var3) | b33Var3.g(zq5Var19);
                                Object objP24 = b33Var3.P();
                                if (zI10 || objP24 == zh0Var2) {
                                    final byte b7 = 1;
                                    zh0Var = zh0Var2;
                                    obj9 = new f13() { // from class: vx9
                                        @Override // defpackage.f13
                                        public final Object a() {
                                            kn7 kn7Var3;
                                            kn7 kn7Var4;
                                            byte b72 = b7;
                                            dj9 dj9Var2 = dj9.a;
                                            kn7 kn7Var5 = null;
                                            kn7 kn7Var6 = kn7.X;
                                            kn7 kn7Var7 = kn7Var2;
                                            List list5 = list4;
                                            switch (b72) {
                                                case 0:
                                                    list5.getClass();
                                                    if (kn7Var7 != kn7Var6) {
                                                        int iIndexOf = list5.indexOf(kn7Var7);
                                                        if (iIndexOf > 0) {
                                                            kn7Var5 = (kn7) list5.get(iIndexOf - 1);
                                                            kn7Var3 = kn7Var5;
                                                        } else {
                                                            kn7Var3 = kn7Var6;
                                                        }
                                                    } else {
                                                        kn7Var3 = kn7Var5;
                                                    }
                                                    if (kn7Var3 != null) {
                                                        oz.R(f13Var3, im1Var3, zq5Var20, umVar3, zq5Var19, zq5Var21, kn7Var3);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    list5.getClass();
                                                    if (kn7Var7 != kn7Var6) {
                                                        int iIndexOf2 = list5.indexOf(kn7Var7);
                                                        if (iIndexOf2 > 0) {
                                                            kn7Var5 = (kn7) list5.get(iIndexOf2 - 1);
                                                            kn7Var4 = kn7Var5;
                                                        } else {
                                                            kn7Var4 = kn7Var6;
                                                        }
                                                    } else {
                                                        kn7Var4 = kn7Var5;
                                                    }
                                                    if (kn7Var4 != null) {
                                                        oz.R(f13Var3, im1Var3, zq5Var20, umVar3, zq5Var19, zq5Var21, kn7Var4);
                                                        break;
                                                    }
                                                    break;
                                            }
                                            return dj9Var2;
                                        }
                                    };
                                    zq5Var18 = zq5Var21;
                                    b33Var3.k0(obj9);
                                } else {
                                    obj9 = objP24;
                                    zq5Var18 = zq5Var21;
                                    zh0Var = zh0Var2;
                                }
                                f13 f13Var9 = (f13) obj9;
                                boolean zI11 = b33Var3.i(im1Var3) | b33Var3.i(umVar3) | b33Var3.g(f13Var3) | b33Var3.i(wp7Var3);
                                Object objP25 = b33Var3.P();
                                if (zI11 || objP25 == zh0Var) {
                                    final byte b8 = 1;
                                    f13 f13Var10 = new f13() { // from class: ux9
                                        @Override // defpackage.f13
                                        public final Object a() {
                                            byte b62 = b8;
                                            dj9 dj9Var2 = dj9.a;
                                            um umVar4 = umVar3;
                                            zq5 zq5Var23 = zq5Var20;
                                            im1 im1Var4 = im1Var3;
                                            final wp7 wp7Var4 = wp7Var3;
                                            final f13 f13Var72 = f13Var3;
                                            switch (b62) {
                                                case 0:
                                                    final byte b72 = 0;
                                                    oz.Q(umVar4, im1Var4, new f13() { // from class: qx9
                                                        @Override // defpackage.f13
                                                        public final Object a() {
                                                            l0 l0Var;
                                                            byte b82 = b72;
                                                            dj9 dj9Var3 = dj9.a;
                                                            wp7 wp7Var5 = wp7Var4;
                                                            f13 f13Var82 = f13Var72;
                                                            switch (b82) {
                                                                case 0:
                                                                    f13Var82.a();
                                                                    l0Var = wp7Var5.e;
                                                                    break;
                                                                default:
                                                                    f13Var82.a();
                                                                    l0Var = wp7Var5.e;
                                                                    break;
                                                            }
                                                            um2.t("account.signin", l0Var);
                                                            return dj9Var3;
                                                        }
                                                    }, zq5Var23);
                                                    break;
                                                default:
                                                    final byte b82 = 1;
                                                    oz.Q(umVar4, im1Var4, new f13() { // from class: qx9
                                                        @Override // defpackage.f13
                                                        public final Object a() {
                                                            l0 l0Var;
                                                            byte b822 = b82;
                                                            dj9 dj9Var3 = dj9.a;
                                                            wp7 wp7Var5 = wp7Var4;
                                                            f13 f13Var82 = f13Var72;
                                                            switch (b822) {
                                                                case 0:
                                                                    f13Var82.a();
                                                                    l0Var = wp7Var5.e;
                                                                    break;
                                                                default:
                                                                    f13Var82.a();
                                                                    l0Var = wp7Var5.e;
                                                                    break;
                                                            }
                                                            um2.t("account.signin", l0Var);
                                                            return dj9Var3;
                                                        }
                                                    }, zq5Var23);
                                                    break;
                                            }
                                            return dj9Var2;
                                        }
                                    };
                                    zq5Var20 = zq5Var20;
                                    b33Var3.k0(f13Var10);
                                    objP25 = f13Var10;
                                }
                                f13 f13Var11 = (f13) objP25;
                                boolean zI12 = b33Var3.i(im1Var3) | b33Var3.i(umVar3) | b33Var3.g(f13Var3) | b33Var3.g(zq5Var19) | b33Var3.i(list4);
                                Object objP26 = b33Var3.P();
                                if (zI12 || objP26 == zh0Var) {
                                    sx9 sx9Var4 = new sx9(list4, zq5Var19, f13Var3, im1Var3, zq5Var20, umVar3, zq5Var18, (byte) 3);
                                    b33Var3.k0(sx9Var4);
                                    objP26 = sx9Var4;
                                }
                                oz.T(f13Var9, f13Var11, (f13) objP26, b33Var3, 0);
                                b33Var3.q(false);
                            }
                        } else {
                            b33Var3.V();
                        }
                        return dj9.a;
                    }
                };
                f13Var2 = f13Var;
                wp7Var2 = wp7Var;
                y76.b(kn7Var, mp2Var, h13Var, null, "welcomeStep", null, rw.Y(1847994727, y13Var, b33Var), b33Var, 1597872, 40);
                b33Var.q(true);
            }
            z2 = zO0;
            bool = boolValueOf;
            zq5 zq5Var17 = zq5Var;
            zq5Var3 = zq5Var11;
            z35Var = new z35(z2, zq5Var2, im1Var, zq5Var10, bqVar, zq5Var6, zq5Var7, f13Var, zq5Var3, umVar, zq5Var17, zq5Var9, null);
            zq5Var4 = zq5Var10;
            umVar = umVar;
            zq5Var = zq5Var17;
            zq5Var9 = zq5Var9;
            im1Var = im1Var;
            b33Var2.k0(z35Var);
            mj7.W(b33Var2, (v13) z35Var, bool);
            mp2 mp2Var2 = l68.c;
            zI = b33Var2.i(umVar);
            objP = b33Var2.P();
            if (!zI) {
                objP = new cc1(umVar, (byte) 23);
                b33Var2.k0(objP);
                ll5 ll5VarH2 = bi1.h(yd5.C(mp2Var2, (h13) objP), k76Var.a, z);
                objP2 = b33Var2.P();
                if (objP2 == obj2) {
                }
                aq5 aq5Var2 = (aq5) objP2;
                objP3 = b33Var2.P();
                if (objP3 != obj2) {
                }
                ll5 ll5VarY2 = eh9.Y(ll5VarH2, aq5Var2, null, false, null, null, (f13) objP3, 28);
                b85 b85VarC2 = de0.c(t.j0, false);
                obj3 = obj2;
                int iHashCode2 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM2 = b33Var2.m();
                ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarY2);
                ff1.l.getClass();
                b33Var2.e0();
                if (b33Var2.T) {
                }
                nl8.B(b33Var2, t.O0, b85VarC2);
                nl8.B(b33Var2, t.N0, sb6VarM2);
                nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode2));
                nl8.y(b33Var2);
                nl8.B(b33Var2, t.M0, ll5VarB2);
                kn7 kn7Var2 = (kn7) zq5Var.getValue();
                objP4 = b33Var2.P();
                if (objP4 == obj3) {
                }
                h13 h13Var2 = (h13) objP4;
                final zq5 zq5Var122 = zq5Var;
                final zq5 zq5Var132 = zq5Var4;
                final um umVar22 = umVar;
                final zq5 zq5Var142 = zq5Var9;
                final List list32 = list;
                b2 = 1;
                b33Var = b33Var2;
                final zq5 zq5Var152 = zq5Var2;
                final boolean z42 = z2;
                final im1 im1Var22 = im1Var;
                final zq5 zq5Var162 = zq5Var3;
                i3 = i2;
                y13 y13Var2 = new y13() { // from class: tx9
                    @Override // defpackage.y13
                    public final Object j(Object obj5, Object obj6, Object obj7, Object obj8) {
                        zq5 zq5Var172;
                        Object obj9;
                        zh0 zh0Var;
                        zq5 zq5Var18;
                        final kn7 kn7Var22 = (kn7) obj6;
                        lf1 lf1Var2 = (lf1) obj7;
                        int iIntValue = ((Integer) obj8).intValue();
                        ((in) obj5).getClass();
                        kn7Var22.getClass();
                        if ((iIntValue & 48) == 0) {
                            iIntValue |= ((b33) lf1Var2).e(kn7Var22.ordinal()) ? 32 : 16;
                        }
                        b33 b33Var3 = (b33) lf1Var2;
                        if (b33Var3.S(iIntValue & 1, (iIntValue & 145) != 144)) {
                            int iOrdinal = kn7Var22.ordinal();
                            final im1 im1Var3 = im1Var22;
                            final um umVar3 = umVar22;
                            final f13 f13Var3 = f13Var;
                            final zq5 zq5Var19 = zq5Var122;
                            int i8 = iIntValue;
                            final List list4 = list32;
                            final wp7 wp7Var3 = wp7Var;
                            final zq5 zq5Var20 = zq5Var162;
                            final zq5 zq5Var21 = zq5Var142;
                            zh0 zh0Var2 = kf1.a;
                            if (iOrdinal == 0) {
                                b33Var3.b0(2101442541);
                                boolean zBooleanValue2 = ((Boolean) zq5Var132.getValue()).booleanValue();
                                boolean z5 = z42;
                                if (!zBooleanValue2 && !((Boolean) zq5Var20.getValue()).booleanValue() && (!z5 || ((Boolean) zq5Var152.getValue()).booleanValue())) {
                                    z = false;
                                }
                                boolean zI5 = b33Var3.i(im1Var3) | b33Var3.i(umVar3) | b33Var3.g(f13Var3) | b33Var3.g(zq5Var19) | b33Var3.i(list4);
                                Object objP19 = b33Var3.P();
                                if (zI5 || objP19 == zh0Var2) {
                                    sx9 sx9Var2 = new sx9(list4, zq5Var19, f13Var3, im1Var3, zq5Var20, umVar3, zq5Var21, (byte) 1);
                                    f13Var3 = f13Var3;
                                    zq5Var172 = zq5Var20;
                                    b33Var3.k0(sx9Var2);
                                    objP19 = sx9Var2;
                                } else {
                                    zq5Var172 = zq5Var20;
                                }
                                f13 f13Var4 = (f13) objP19;
                                boolean zI6 = b33Var3.i(im1Var3) | b33Var3.i(umVar3) | b33Var3.g(f13Var3);
                                Object objP20 = b33Var3.P();
                                if (zI6 || objP20 == zh0Var2) {
                                    objP20 = new ea7(umVar3, im1Var3, f13Var3, zq5Var172);
                                    b33Var3.k0(objP20);
                                }
                                f13 f13Var5 = (f13) objP20;
                                boolean zI7 = b33Var3.i(im1Var3) | b33Var3.i(umVar3) | b33Var3.g(f13Var3) | b33Var3.i(wp7Var3);
                                Object objP21 = b33Var3.P();
                                if (zI7 || objP21 == zh0Var2) {
                                    final byte b5 = 0;
                                    final zq5 zq5Var22 = zq5Var172;
                                    f13 f13Var6 = new f13() { // from class: ux9
                                        @Override // defpackage.f13
                                        public final Object a() {
                                            byte b62 = b5;
                                            dj9 dj9Var2 = dj9.a;
                                            um umVar4 = umVar3;
                                            zq5 zq5Var23 = zq5Var22;
                                            im1 im1Var4 = im1Var3;
                                            final wp7 wp7Var4 = wp7Var3;
                                            final f13 f13Var72 = f13Var3;
                                            switch (b62) {
                                                case 0:
                                                    final byte b72 = 0;
                                                    oz.Q(umVar4, im1Var4, new f13() { // from class: qx9
                                                        @Override // defpackage.f13
                                                        public final Object a() {
                                                            l0 l0Var;
                                                            byte b822 = b72;
                                                            dj9 dj9Var3 = dj9.a;
                                                            wp7 wp7Var5 = wp7Var4;
                                                            f13 f13Var82 = f13Var72;
                                                            switch (b822) {
                                                                case 0:
                                                                    f13Var82.a();
                                                                    l0Var = wp7Var5.e;
                                                                    break;
                                                                default:
                                                                    f13Var82.a();
                                                                    l0Var = wp7Var5.e;
                                                                    break;
                                                            }
                                                            um2.t("account.signin", l0Var);
                                                            return dj9Var3;
                                                        }
                                                    }, zq5Var23);
                                                    break;
                                                default:
                                                    final byte b82 = 1;
                                                    oz.Q(umVar4, im1Var4, new f13() { // from class: qx9
                                                        @Override // defpackage.f13
                                                        public final Object a() {
                                                            l0 l0Var;
                                                            byte b822 = b82;
                                                            dj9 dj9Var3 = dj9.a;
                                                            wp7 wp7Var5 = wp7Var4;
                                                            f13 f13Var82 = f13Var72;
                                                            switch (b822) {
                                                                case 0:
                                                                    f13Var82.a();
                                                                    l0Var = wp7Var5.e;
                                                                    break;
                                                                default:
                                                                    f13Var82.a();
                                                                    l0Var = wp7Var5.e;
                                                                    break;
                                                            }
                                                            um2.t("account.signin", l0Var);
                                                            return dj9Var3;
                                                        }
                                                    }, zq5Var23);
                                                    break;
                                            }
                                            return dj9Var2;
                                        }
                                    };
                                    b33Var3.k0(f13Var6);
                                    objP21 = f13Var6;
                                }
                                oz.n(z5, z, f13Var4, f13Var5, (f13) objP21, b33Var3, 0);
                                b33Var3.q(false);
                            } else if (iOrdinal == 1) {
                                b33Var3.b0(2101455044);
                                boolean zI8 = b33Var3.i(list4) | ((i8 & 112) == 32) | b33Var3.i(im1Var3) | b33Var3.i(umVar3) | b33Var3.g(f13Var3) | b33Var3.g(zq5Var19);
                                Object objP22 = b33Var3.P();
                                if (zI8 || objP22 == zh0Var2) {
                                    final byte b6 = 0;
                                    f13 f13Var7 = new f13() { // from class: vx9
                                        @Override // defpackage.f13
                                        public final Object a() {
                                            kn7 kn7Var3;
                                            kn7 kn7Var4;
                                            byte b72 = b6;
                                            dj9 dj9Var2 = dj9.a;
                                            kn7 kn7Var5 = null;
                                            kn7 kn7Var6 = kn7.X;
                                            kn7 kn7Var7 = kn7Var22;
                                            List list5 = list4;
                                            switch (b72) {
                                                case 0:
                                                    list5.getClass();
                                                    if (kn7Var7 != kn7Var6) {
                                                        int iIndexOf = list5.indexOf(kn7Var7);
                                                        if (iIndexOf > 0) {
                                                            kn7Var5 = (kn7) list5.get(iIndexOf - 1);
                                                            kn7Var3 = kn7Var5;
                                                        } else {
                                                            kn7Var3 = kn7Var6;
                                                        }
                                                    } else {
                                                        kn7Var3 = kn7Var5;
                                                    }
                                                    if (kn7Var3 != null) {
                                                        oz.R(f13Var3, im1Var3, zq5Var20, umVar3, zq5Var19, zq5Var21, kn7Var3);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    list5.getClass();
                                                    if (kn7Var7 != kn7Var6) {
                                                        int iIndexOf2 = list5.indexOf(kn7Var7);
                                                        if (iIndexOf2 > 0) {
                                                            kn7Var5 = (kn7) list5.get(iIndexOf2 - 1);
                                                            kn7Var4 = kn7Var5;
                                                        } else {
                                                            kn7Var4 = kn7Var6;
                                                        }
                                                    } else {
                                                        kn7Var4 = kn7Var5;
                                                    }
                                                    if (kn7Var4 != null) {
                                                        oz.R(f13Var3, im1Var3, zq5Var20, umVar3, zq5Var19, zq5Var21, kn7Var4);
                                                        break;
                                                    }
                                                    break;
                                            }
                                            return dj9Var2;
                                        }
                                    };
                                    b33Var3.k0(f13Var7);
                                    objP22 = f13Var7;
                                }
                                f13 f13Var8 = (f13) objP22;
                                boolean zI9 = b33Var3.i(im1Var3) | b33Var3.i(umVar3) | b33Var3.g(f13Var3) | b33Var3.g(zq5Var19) | b33Var3.i(list4);
                                Object objP23 = b33Var3.P();
                                if (zI9 || objP23 == zh0Var2) {
                                    sx9 sx9Var3 = new sx9(list4, zq5Var19, f13Var3, im1Var3, zq5Var20, umVar3, zq5Var21, (byte) 2);
                                    b33Var3.k0(sx9Var3);
                                    objP23 = sx9Var3;
                                }
                                oz.O(wp7Var3, f13Var8, (f13) objP23, b33Var3, 8);
                                b33Var3.q(false);
                            } else {
                                if (iOrdinal != 2) {
                                    throw yf9.c(b33Var3, 2101440904, false);
                                }
                                b33Var3.b0(2101460110);
                                boolean zI10 = b33Var3.i(list4) | ((i8 & 112) == 32) | b33Var3.i(im1Var3) | b33Var3.i(umVar3) | b33Var3.g(f13Var3) | b33Var3.g(zq5Var19);
                                Object objP24 = b33Var3.P();
                                if (zI10 || objP24 == zh0Var2) {
                                    final byte b7 = 1;
                                    zh0Var = zh0Var2;
                                    obj9 = new f13() { // from class: vx9
                                        @Override // defpackage.f13
                                        public final Object a() {
                                            kn7 kn7Var3;
                                            kn7 kn7Var4;
                                            byte b72 = b7;
                                            dj9 dj9Var2 = dj9.a;
                                            kn7 kn7Var5 = null;
                                            kn7 kn7Var6 = kn7.X;
                                            kn7 kn7Var7 = kn7Var22;
                                            List list5 = list4;
                                            switch (b72) {
                                                case 0:
                                                    list5.getClass();
                                                    if (kn7Var7 != kn7Var6) {
                                                        int iIndexOf = list5.indexOf(kn7Var7);
                                                        if (iIndexOf > 0) {
                                                            kn7Var5 = (kn7) list5.get(iIndexOf - 1);
                                                            kn7Var3 = kn7Var5;
                                                        } else {
                                                            kn7Var3 = kn7Var6;
                                                        }
                                                    } else {
                                                        kn7Var3 = kn7Var5;
                                                    }
                                                    if (kn7Var3 != null) {
                                                        oz.R(f13Var3, im1Var3, zq5Var20, umVar3, zq5Var19, zq5Var21, kn7Var3);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    list5.getClass();
                                                    if (kn7Var7 != kn7Var6) {
                                                        int iIndexOf2 = list5.indexOf(kn7Var7);
                                                        if (iIndexOf2 > 0) {
                                                            kn7Var5 = (kn7) list5.get(iIndexOf2 - 1);
                                                            kn7Var4 = kn7Var5;
                                                        } else {
                                                            kn7Var4 = kn7Var6;
                                                        }
                                                    } else {
                                                        kn7Var4 = kn7Var5;
                                                    }
                                                    if (kn7Var4 != null) {
                                                        oz.R(f13Var3, im1Var3, zq5Var20, umVar3, zq5Var19, zq5Var21, kn7Var4);
                                                        break;
                                                    }
                                                    break;
                                            }
                                            return dj9Var2;
                                        }
                                    };
                                    zq5Var18 = zq5Var21;
                                    b33Var3.k0(obj9);
                                } else {
                                    obj9 = objP24;
                                    zq5Var18 = zq5Var21;
                                    zh0Var = zh0Var2;
                                }
                                f13 f13Var9 = (f13) obj9;
                                boolean zI11 = b33Var3.i(im1Var3) | b33Var3.i(umVar3) | b33Var3.g(f13Var3) | b33Var3.i(wp7Var3);
                                Object objP25 = b33Var3.P();
                                if (zI11 || objP25 == zh0Var) {
                                    final byte b8 = 1;
                                    f13 f13Var10 = new f13() { // from class: ux9
                                        @Override // defpackage.f13
                                        public final Object a() {
                                            byte b62 = b8;
                                            dj9 dj9Var2 = dj9.a;
                                            um umVar4 = umVar3;
                                            zq5 zq5Var23 = zq5Var20;
                                            im1 im1Var4 = im1Var3;
                                            final wp7 wp7Var4 = wp7Var3;
                                            final f13 f13Var72 = f13Var3;
                                            switch (b62) {
                                                case 0:
                                                    final byte b72 = 0;
                                                    oz.Q(umVar4, im1Var4, new f13() { // from class: qx9
                                                        @Override // defpackage.f13
                                                        public final Object a() {
                                                            l0 l0Var;
                                                            byte b822 = b72;
                                                            dj9 dj9Var3 = dj9.a;
                                                            wp7 wp7Var5 = wp7Var4;
                                                            f13 f13Var82 = f13Var72;
                                                            switch (b822) {
                                                                case 0:
                                                                    f13Var82.a();
                                                                    l0Var = wp7Var5.e;
                                                                    break;
                                                                default:
                                                                    f13Var82.a();
                                                                    l0Var = wp7Var5.e;
                                                                    break;
                                                            }
                                                            um2.t("account.signin", l0Var);
                                                            return dj9Var3;
                                                        }
                                                    }, zq5Var23);
                                                    break;
                                                default:
                                                    final byte b82 = 1;
                                                    oz.Q(umVar4, im1Var4, new f13() { // from class: qx9
                                                        @Override // defpackage.f13
                                                        public final Object a() {
                                                            l0 l0Var;
                                                            byte b822 = b82;
                                                            dj9 dj9Var3 = dj9.a;
                                                            wp7 wp7Var5 = wp7Var4;
                                                            f13 f13Var82 = f13Var72;
                                                            switch (b822) {
                                                                case 0:
                                                                    f13Var82.a();
                                                                    l0Var = wp7Var5.e;
                                                                    break;
                                                                default:
                                                                    f13Var82.a();
                                                                    l0Var = wp7Var5.e;
                                                                    break;
                                                            }
                                                            um2.t("account.signin", l0Var);
                                                            return dj9Var3;
                                                        }
                                                    }, zq5Var23);
                                                    break;
                                            }
                                            return dj9Var2;
                                        }
                                    };
                                    zq5Var20 = zq5Var20;
                                    b33Var3.k0(f13Var10);
                                    objP25 = f13Var10;
                                }
                                f13 f13Var11 = (f13) objP25;
                                boolean zI12 = b33Var3.i(im1Var3) | b33Var3.i(umVar3) | b33Var3.g(f13Var3) | b33Var3.g(zq5Var19) | b33Var3.i(list4);
                                Object objP26 = b33Var3.P();
                                if (zI12 || objP26 == zh0Var) {
                                    sx9 sx9Var4 = new sx9(list4, zq5Var19, f13Var3, im1Var3, zq5Var20, umVar3, zq5Var18, (byte) 3);
                                    b33Var3.k0(sx9Var4);
                                    objP26 = sx9Var4;
                                }
                                oz.T(f13Var9, f13Var11, (f13) objP26, b33Var3, 0);
                                b33Var3.q(false);
                            }
                        } else {
                            b33Var3.V();
                        }
                        return dj9.a;
                    }
                };
                f13Var2 = f13Var;
                wp7Var2 = wp7Var;
                y76.b(kn7Var2, mp2Var2, h13Var2, null, "welcomeStep", null, rw.Y(1847994727, y13Var2, b33Var), b33Var, 1597872, 40);
                b33Var.q(true);
            }
        } else {
            i3 = i2;
            b33Var = b33Var2;
            f13Var2 = f13Var;
            wp7Var2 = wp7Var;
            b2 = 1;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new qk8(wp7Var2, f13Var2, i3, b2);
        }
    }

    public static final String P0(jd8 jd8Var, b33 b33Var) {
        int i2;
        int iOrdinal = jd8Var.ordinal();
        if (iOrdinal == 0) {
            i2 = R.string.library_sort_added;
        } else if (iOrdinal == 1) {
            i2 = R.string.library_sort_name;
        } else if (iOrdinal == 2) {
            i2 = R.string.library_sort_artist;
        } else {
            if (iOrdinal != 3) {
                k91.d();
                return null;
            }
            i2 = R.string.library_sort_play_time;
        }
        return un9.i(i2, b33Var);
    }

    public static final void Q(um umVar, im1 im1Var, f13 f13Var, zq5 zq5Var) {
        if (((Boolean) zq5Var.getValue()).booleanValue()) {
            return;
        }
        zq5Var.setValue(Boolean.TRUE);
        rr5.Y(im1Var, null, null, new jo1(umVar, f13Var, null, (byte) 2), 3);
    }

    public static int Q0(int i2, byte[] bArr) {
        int i3;
        synchronized (w) {
            int i4 = 0;
            int i5 = 0;
            while (i4 < i2) {
                while (true) {
                    if (i4 >= i2 - 2) {
                        i4 = i2;
                        break;
                    }
                    try {
                        if (bArr[i4] == 0 && bArr[i4 + 1] == 0 && bArr[i4 + 2] == 3) {
                            break;
                        }
                        i4++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i4 < i2) {
                    int[] iArrCopyOf = x;
                    if (iArrCopyOf.length <= i5) {
                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length * 2);
                        x = iArrCopyOf;
                    }
                    iArrCopyOf[i5] = i4;
                    i4 += 3;
                    i5++;
                }
            }
            i3 = i2 - i5;
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 0; i8 < i5; i8++) {
                int i9 = x[i8] - i7;
                System.arraycopy(bArr, i7, bArr, i6, i9);
                int i10 = i6 + i9;
                int i11 = i10 + 1;
                bArr[i10] = 0;
                i6 = i10 + 2;
                bArr[i11] = 0;
                i7 += i9 + 3;
            }
            System.arraycopy(bArr, i7, bArr, i6, i3 - i6);
        }
        return i3;
    }

    public static final void R(f13 f13Var, im1 im1Var, zq5 zq5Var, um umVar, zq5 zq5Var2, zq5 zq5Var3, kn7 kn7Var) {
        if (kn7Var == null) {
            Q(umVar, im1Var, f13Var, zq5Var);
        } else {
            zq5Var3.setValue(Boolean.valueOf(kn7Var.ordinal() > ((kn7) zq5Var2.getValue()).ordinal()));
            zq5Var2.setValue(kn7Var);
        }
    }

    public static void R0(bv5 bv5Var, z67 z67Var) {
        z67Var.l(bv5Var.a);
        z67Var.writeByte(10);
        z67Var.l(bv5Var.b);
        z67Var.writeByte(10);
        z67Var.l(bv5Var.c);
        z67Var.writeByte(10);
        Set<Map.Entry> setEntrySet = bv5Var.d.a.entrySet();
        Iterator it = setEntrySet.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((List) ((Map.Entry) it.next()).getValue()).size();
        }
        z67Var.l(size);
        z67Var.writeByte(10);
        for (Map.Entry entry : setEntrySet) {
            for (String str : (List) entry.getValue()) {
                z67Var.Q((String) entry.getKey());
                z67Var.Q(":");
                z67Var.Q(str);
                z67Var.writeByte(10);
            }
        }
    }

    public static final void S(List list, zq5 zq5Var, f13 f13Var, im1 im1Var, zq5 zq5Var2, um umVar, zq5 zq5Var3) {
        zq5 zq5Var4;
        f13 f13Var2;
        im1 im1Var2;
        um umVar2;
        zq5 zq5Var5;
        kn7 kn7Var;
        zq5 zq5Var6;
        Object objM0;
        kn7 kn7Var2 = (kn7) zq5Var.getValue();
        list.getClass();
        kn7Var2.getClass();
        if (kn7Var2 == kn7.X) {
            objM0 = i81.L0(list);
        } else {
            int iIndexOf = list.indexOf(kn7Var2);
            Integer numValueOf = Integer.valueOf(iIndexOf);
            if (iIndexOf < 0) {
                numValueOf = null;
            }
            if (numValueOf == null) {
                zq5Var4 = zq5Var;
                f13Var2 = f13Var;
                im1Var2 = im1Var;
                umVar2 = umVar;
                zq5Var5 = zq5Var3;
                kn7Var = null;
                zq5Var6 = zq5Var2;
                R(f13Var2, im1Var2, zq5Var6, umVar2, zq5Var4, zq5Var5, kn7Var);
            }
            objM0 = i81.M0(numValueOf.intValue() + 1, list);
        }
        kn7Var = (kn7) objM0;
        zq5Var4 = zq5Var;
        f13Var2 = f13Var;
        im1Var2 = im1Var;
        zq5Var6 = zq5Var2;
        umVar2 = umVar;
        zq5Var5 = zq5Var3;
        R(f13Var2, im1Var2, zq5Var6, umVar2, zq5Var4, zq5Var5, kn7Var);
    }

    public static final void T(f13 f13Var, f13 f13Var2, f13 f13Var3, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-98951487);
        int i3 = (b33Var.i(f13Var) ? 4 : 2) | i2 | (b33Var.i(f13Var2) ? 32 : 16) | (b33Var.i(f13Var3) ? 256 : 128);
        byte b2 = 1;
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            E(f13Var, rw.Y(-1143039910, new zs4(f13Var2, f13Var3, b2), b33Var), rw.Y(1248467291, new vm3((k76) b33Var.k(i89.a), (byte) 9), b33Var), b33Var, (i3 & 14) | 432);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new oc8((byte) 12, i2, f13Var, f13Var2, f13Var3);
        }
    }

    public static final void U(p4 p4Var, qw7 qw7Var) {
        lw7 lw7Var = qw7Var.d;
        tq5 tq5Var = lw7Var.X;
        Object objG = lw7Var.X.g(tw7.A);
        if (objG == null) {
            objG = null;
        }
        zi7 zi7Var = (zi7) objG;
        if (l80.H(qw7Var)) {
            if (zi7Var != null && zi7Var.a == 8) {
                return;
            }
            Object objG2 = tq5Var.g(kw7.y);
            if (objG2 == null) {
                objG2 = null;
            }
            u3 u3Var = (u3) objG2;
            if (u3Var != null) {
                p4Var.a(new j4(null, android.R.id.accessibilityActionPageUp, u3Var.a, null));
            }
            Object objG3 = tq5Var.g(kw7.A);
            if (objG3 == null) {
                objG3 = null;
            }
            u3 u3Var2 = (u3) objG3;
            if (u3Var2 != null) {
                p4Var.a(new j4(null, android.R.id.accessibilityActionPageDown, u3Var2.a, null));
            }
            Object objG4 = tq5Var.g(kw7.z);
            if (objG4 == null) {
                objG4 = null;
            }
            u3 u3Var3 = (u3) objG4;
            if (u3Var3 != null) {
                p4Var.a(new j4(null, android.R.id.accessibilityActionPageLeft, u3Var3.a, null));
            }
            Object objG5 = tq5Var.g(kw7.B);
            if (objG5 == null) {
                objG5 = null;
            }
            u3 u3Var4 = (u3) objG5;
            if (u3Var4 != null) {
                p4Var.a(new j4(null, android.R.id.accessibilityActionPageRight, u3Var4.a, null));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.List] */
    public static final bc V(ec ecVar) {
        String str = ecVar.a;
        String str2 = ecVar.b;
        Integer num = ecVar.e;
        String str3 = ecVar.d;
        ge2 ge2Var = ge2.X;
        return new bc(str, str2, ge2Var, num, str3 != null ? r55.Y(new e99(str3, 544, 544)) : ge2Var, null, 224);
    }

    public static final yt W(cu cuVar) {
        String str = cuVar.a;
        String str2 = cuVar.b;
        String str3 = cuVar.c;
        return new yt(str, str2, str3 != null ? r55.Y(new e99(str3, 544, 544)) : ge2.X, (String) null, false, 24);
    }

    public static final ll5 X(ll5 ll5Var, float f2, boolean z2) {
        return ll5Var.c(new sw(f2, z2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object Y(Collection collection, fk1 fk1Var) {
        if (collection.isEmpty()) {
            return ge2.X;
        }
        pz1[] pz1VarArr = (pz1[]) collection.toArray(new pz1[0]);
        o70 o70Var = new o70(pz1VarArr);
        dt0 dt0Var = new dt0(1, a52.N(fk1Var));
        dt0Var.q();
        int length = pz1VarArr.length;
        m70[] m70VarArr = new m70[length];
        for (int i2 = 0; i2 < length; i2++) {
            pz1 pz1Var = pz1VarArr[i2];
            ((g24) pz1Var).start();
            m70 m70Var = new m70(o70Var, dt0Var);
            m70Var.j0 = y12.j0(pz1Var, true, m70Var);
            m70VarArr[i2] = m70Var;
        }
        n70 n70Var = new n70(m70VarArr);
        for (int i3 = 0; i3 < length; i3++) {
            m70 m70Var2 = m70VarArr[i3];
            m70Var2.getClass();
            vt.a.putObjectVolatile(m70Var2, m70.l0, n70Var);
        }
        if (dt0Var.p() instanceof mw5) {
            dt0Var.t(n70Var);
        } else {
            n70Var.a();
        }
        return dt0Var.o();
    }

    public static void Z(f92 f92Var, float f2) {
        if (Build.VERSION.SDK_INT < 31 || f2 <= 0.0f) {
            return;
        }
        if (f92Var.j0 != null && f2 > f92Var.i0) {
            f92Var.i0 = f2;
        }
        f92Var.j0 = new gd0(f92Var.j0, f2, f2, 0);
    }

    public static final void a(final wp7 wp7Var, final ec ecVar, boolean z2, lf1 lf1Var, int i2) {
        String strH;
        wc5 wc5Var;
        Bundle bundle;
        th6 th6Var = wp7Var.b;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1370700493);
        int i3 = (b33Var.i(wp7Var) ? 4 : 2) | i2 | (b33Var.g(ecVar) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i3 |= b33Var.h(z2) ? 256 : 128;
        }
        final byte b2 = 0;
        final byte b3 = 1;
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            Context context = (Context) b33Var.k(ch.b);
            fc5 fc5VarC = th6Var.c();
            String string = (fc5VarC == null || (wc5Var = fc5VarC.d) == null || (bundle = wc5Var.J) == null) ? null : bundle.getString("album_id");
            String str = ecVar.a;
            int i4 = ecVar.f;
            boolean zO0 = tt3.o0(string, str);
            ce1 ce1VarY = rw.Y(-1745710961, new x13() { // from class: ke4
                @Override // defpackage.x13
                public final Object d(Object obj, Object obj2, Object obj3) {
                    byte b4 = b2;
                    dj9 dj9Var = dj9.a;
                    ec ecVar2 = ecVar;
                    switch (b4) {
                        case 0:
                            lf1 lf1Var2 = (lf1) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            ((fl7) obj).getClass();
                            b33 b33Var2 = (b33) lf1Var2;
                            if (!b33Var2.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                b33Var2.V();
                                break;
                            } else {
                                boolean z3 = ecVar2.j;
                                boolean z4 = ecVar2.i;
                                x42 x42Var = ecVar2.m;
                                gf8.z(z3, z4, false, x42Var == x42.Y, x42Var == x42.h0, b33Var2, 0, 36);
                                break;
                            }
                        case 1:
                            ll5 ll5Var = (ll5) obj;
                            lf1 lf1Var3 = (lf1) obj2;
                            int iIntValue2 = ((Integer) obj3).intValue();
                            ll5Var.getClass();
                            if ((iIntValue2 & 6) == 0) {
                                iIntValue2 |= ((b33) lf1Var3).g(ll5Var) ? 4 : 2;
                            }
                            b33 b33Var3 = (b33) lf1Var3;
                            if (!b33Var3.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                b33Var3.V();
                                break;
                            } else {
                                o42.g(ecVar2.d, ll5Var, hk7.b(12.0f), ecVar2.a, false, b33Var3, (iIntValue2 << 3) & 112, 16);
                                break;
                            }
                        default:
                            ll5 ll5Var2 = (ll5) obj;
                            lf1 lf1Var4 = (lf1) obj2;
                            int iIntValue3 = ((Integer) obj3).intValue();
                            ll5Var2.getClass();
                            if ((iIntValue3 & 6) == 0) {
                                iIntValue3 |= ((b33) lf1Var4).g(ll5Var2) ? 4 : 2;
                            }
                            b33 b33Var4 = (b33) lf1Var4;
                            if (!b33Var4.S(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                b33Var4.V();
                                break;
                            } else {
                                o42.g(ecVar2.d, ll5Var2, hk7.b(8.0f), ecVar2.a, false, b33Var4, (iIntValue3 << 3) & 112, 16);
                                break;
                            }
                    }
                    return dj9Var;
                }
            }, b33Var);
            zh0 zh0Var = kf1.a;
            if (z2) {
                b33Var.b0(-2010236347);
                int i5 = i3;
                String str2 = ecVar.b;
                String str3 = ecVar.c;
                ce1 ce1VarY2 = rw.Y(122714420, new x13() { // from class: ke4
                    @Override // defpackage.x13
                    public final Object d(Object obj, Object obj2, Object obj3) {
                        byte b4 = b3;
                        dj9 dj9Var = dj9.a;
                        ec ecVar2 = ecVar;
                        switch (b4) {
                            case 0:
                                lf1 lf1Var2 = (lf1) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                ((fl7) obj).getClass();
                                b33 b33Var2 = (b33) lf1Var2;
                                if (!b33Var2.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    b33Var2.V();
                                    break;
                                } else {
                                    boolean z3 = ecVar2.j;
                                    boolean z4 = ecVar2.i;
                                    x42 x42Var = ecVar2.m;
                                    gf8.z(z3, z4, false, x42Var == x42.Y, x42Var == x42.h0, b33Var2, 0, 36);
                                    break;
                                }
                            case 1:
                                ll5 ll5Var = (ll5) obj;
                                lf1 lf1Var3 = (lf1) obj2;
                                int iIntValue2 = ((Integer) obj3).intValue();
                                ll5Var.getClass();
                                if ((iIntValue2 & 6) == 0) {
                                    iIntValue2 |= ((b33) lf1Var3).g(ll5Var) ? 4 : 2;
                                }
                                b33 b33Var3 = (b33) lf1Var3;
                                if (!b33Var3.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                    b33Var3.V();
                                    break;
                                } else {
                                    o42.g(ecVar2.d, ll5Var, hk7.b(12.0f), ecVar2.a, false, b33Var3, (iIntValue2 << 3) & 112, 16);
                                    break;
                                }
                            default:
                                ll5 ll5Var2 = (ll5) obj;
                                lf1 lf1Var4 = (lf1) obj2;
                                int iIntValue3 = ((Integer) obj3).intValue();
                                ll5Var2.getClass();
                                if ((iIntValue3 & 6) == 0) {
                                    iIntValue3 |= ((b33) lf1Var4).g(ll5Var2) ? 4 : 2;
                                }
                                b33 b33Var4 = (b33) lf1Var4;
                                if (!b33Var4.S(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                    b33Var4.V();
                                    break;
                                } else {
                                    o42.g(ecVar2.d, ll5Var2, hk7.b(8.0f), ecVar2.a, false, b33Var4, (iIntValue3 << 3) & 112, 16);
                                    break;
                                }
                        }
                        return dj9Var;
                    }
                }, b33Var);
                ce1 ce1VarY3 = rw.Y(-530079386, new rb1(zO0, wp7Var, context, ecVar), b33Var);
                int i6 = i5 & 112;
                boolean z3 = ((i5 & 14) == 4 || b33Var.i(wp7Var)) | (i6 == 32);
                Object objP = b33Var.P();
                if (z3 || objP == zh0Var) {
                    objP = new f13() { // from class: le4
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b4 = b2;
                            dj9 dj9Var = dj9.a;
                            ec ecVar2 = ecVar;
                            wp7 wp7Var2 = wp7Var;
                            switch (b4) {
                                case 0:
                                    oz.w0(wp7Var2, ecVar2.a);
                                    break;
                                default:
                                    oz.w0(wp7Var2, ecVar2.a);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    b33Var.k0(objP);
                }
                f13 f13Var = (f13) objP;
                boolean z4 = i6 == 32;
                Object objP2 = b33Var.P();
                if (z4 || objP2 == zh0Var) {
                    objP2 = new f13() { // from class: me4
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b4 = b2;
                            ec ecVar2 = ecVar;
                            switch (b4) {
                                case 0:
                                    bc bcVarV = oz.V(ecVar2);
                                    u02.G0 = new g76(bcVarV, new bh5(null, null, null, false, null, 63));
                                    b14.c(bcVarV);
                                    break;
                                case 1:
                                    bc bcVarV2 = oz.V(ecVar2);
                                    u02.G0 = new g76(bcVarV2, new bh5(null, null, null, false, null, 63));
                                    b14.c(bcVarV2);
                                    break;
                                default:
                                    bc bcVarV3 = oz.V(ecVar2);
                                    u02.G0 = new g76(bcVarV3, new bh5(null, null, null, false, null, 63));
                                    b14.c(bcVarV3);
                                    break;
                            }
                            return dj9.a;
                        }
                    };
                    b33Var.k0(objP2);
                }
                o42.o(str2, str3, ce1VarY2, null, ce1VarY, ce1VarY3, f13Var, (f13) objP2, b33Var, 1769856, 24);
                b33Var.q(false);
            } else {
                int i7 = i3;
                b33Var.b0(-2009549635);
                String str4 = ecVar.c;
                if (rp8.e0(str4)) {
                    str4 = null;
                }
                if (i4 > 0) {
                    b33Var.b0(-1311747858);
                    strH = un9.h(R.plurals.library_n_songs, i4, new Object[]{Integer.valueOf(i4)}, b33Var);
                    b33Var.q(false);
                } else {
                    b33Var.b0(-2009409392);
                    b33Var.q(false);
                    strH = null;
                }
                Integer num = ecVar.e;
                String strQ0 = i81.Q0(rt.J0(new String[]{str4, strH, num != null ? String.valueOf(num.intValue()) : null}), " • ", null, null, null, 62);
                String str5 = ecVar.b;
                final byte b4 = 2;
                ce1 ce1VarY4 = rw.Y(445429636, new x13() { // from class: ke4
                    @Override // defpackage.x13
                    public final Object d(Object obj, Object obj2, Object obj3) {
                        byte b42 = b4;
                        dj9 dj9Var = dj9.a;
                        ec ecVar2 = ecVar;
                        switch (b42) {
                            case 0:
                                lf1 lf1Var2 = (lf1) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                ((fl7) obj).getClass();
                                b33 b33Var2 = (b33) lf1Var2;
                                if (!b33Var2.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    b33Var2.V();
                                    break;
                                } else {
                                    boolean z32 = ecVar2.j;
                                    boolean z42 = ecVar2.i;
                                    x42 x42Var = ecVar2.m;
                                    gf8.z(z32, z42, false, x42Var == x42.Y, x42Var == x42.h0, b33Var2, 0, 36);
                                    break;
                                }
                            case 1:
                                ll5 ll5Var = (ll5) obj;
                                lf1 lf1Var3 = (lf1) obj2;
                                int iIntValue2 = ((Integer) obj3).intValue();
                                ll5Var.getClass();
                                if ((iIntValue2 & 6) == 0) {
                                    iIntValue2 |= ((b33) lf1Var3).g(ll5Var) ? 4 : 2;
                                }
                                b33 b33Var3 = (b33) lf1Var3;
                                if (!b33Var3.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                    b33Var3.V();
                                    break;
                                } else {
                                    o42.g(ecVar2.d, ll5Var, hk7.b(12.0f), ecVar2.a, false, b33Var3, (iIntValue2 << 3) & 112, 16);
                                    break;
                                }
                            default:
                                ll5 ll5Var2 = (ll5) obj;
                                lf1 lf1Var4 = (lf1) obj2;
                                int iIntValue3 = ((Integer) obj3).intValue();
                                ll5Var2.getClass();
                                if ((iIntValue3 & 6) == 0) {
                                    iIntValue3 |= ((b33) lf1Var4).g(ll5Var2) ? 4 : 2;
                                }
                                b33 b33Var4 = (b33) lf1Var4;
                                if (!b33Var4.S(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                    b33Var4.V();
                                    break;
                                } else {
                                    o42.g(ecVar2.d, ll5Var2, hk7.b(8.0f), ecVar2.a, false, b33Var4, (iIntValue3 << 3) & 112, 16);
                                    break;
                                }
                        }
                        return dj9Var;
                    }
                }, b33Var);
                boolean zE = th6Var.e();
                int i8 = i7 & 112;
                boolean z5 = ((i7 & 14) == 4 || b33Var.i(wp7Var)) | (i8 == 32);
                Object objP3 = b33Var.P();
                if (z5 || objP3 == zh0Var) {
                    final byte b5 = 1;
                    objP3 = new f13() { // from class: le4
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b42 = b5;
                            dj9 dj9Var = dj9.a;
                            ec ecVar2 = ecVar;
                            wp7 wp7Var2 = wp7Var;
                            switch (b42) {
                                case 0:
                                    oz.w0(wp7Var2, ecVar2.a);
                                    break;
                                default:
                                    oz.w0(wp7Var2, ecVar2.a);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    b33Var.k0(objP3);
                }
                f13 f13Var2 = (f13) objP3;
                boolean z6 = i8 == 32;
                Object objP4 = b33Var.P();
                if (z6 || objP4 == zh0Var) {
                    final byte b6 = 1;
                    objP4 = new f13() { // from class: me4
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b42 = b6;
                            ec ecVar2 = ecVar;
                            switch (b42) {
                                case 0:
                                    bc bcVarV = oz.V(ecVar2);
                                    u02.G0 = new g76(bcVarV, new bh5(null, null, null, false, null, 63));
                                    b14.c(bcVarV);
                                    break;
                                case 1:
                                    bc bcVarV2 = oz.V(ecVar2);
                                    u02.G0 = new g76(bcVarV2, new bh5(null, null, null, false, null, 63));
                                    b14.c(bcVarV2);
                                    break;
                                default:
                                    bc bcVarV3 = oz.V(ecVar2);
                                    u02.G0 = new g76(bcVarV3, new bh5(null, null, null, false, null, 63));
                                    b14.c(bcVarV3);
                                    break;
                            }
                            return dj9.a;
                        }
                    };
                    b33Var.k0(objP4);
                }
                f13 f13Var3 = (f13) objP4;
                boolean z7 = i8 == 32;
                Object objP5 = b33Var.P();
                if (z7 || objP5 == zh0Var) {
                    final byte b7 = 2;
                    objP5 = new f13() { // from class: me4
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b42 = b7;
                            ec ecVar2 = ecVar;
                            switch (b42) {
                                case 0:
                                    bc bcVarV = oz.V(ecVar2);
                                    u02.G0 = new g76(bcVarV, new bh5(null, null, null, false, null, 63));
                                    b14.c(bcVarV);
                                    break;
                                case 1:
                                    bc bcVarV2 = oz.V(ecVar2);
                                    u02.G0 = new g76(bcVarV2, new bh5(null, null, null, false, null, 63));
                                    b14.c(bcVarV2);
                                    break;
                                default:
                                    bc bcVarV3 = oz.V(ecVar2);
                                    u02.G0 = new g76(bcVarV3, new bh5(null, null, null, false, null, 63));
                                    b14.c(bcVarV3);
                                    break;
                            }
                            return dj9.a;
                        }
                    };
                    b33Var.k0(objP5);
                }
                o42.r(str5, strQ0, ce1VarY4, null, ce1VarY, zO0, zE, f13Var2, f13Var3, (f13) objP5, b33Var, 24960, 8);
                b33Var = b33Var;
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new oe4(wp7Var, ecVar, z2, i2, (byte) 0);
        }
    }

    public static final Set a0(tx7 tx7Var) {
        tx7Var.getClass();
        if (tx7Var instanceof dj0) {
            return ((dj0) tx7Var).b();
        }
        HashSet hashSet = new HashSet(tx7Var.f());
        int iF = tx7Var.f();
        for (int i2 = 0; i2 < iF; i2++) {
            hashSet.add(tx7Var.g(i2));
        }
        return hashSet;
    }

    public static final void b(wp7 wp7Var, fh4 fh4Var, ya4 ya4Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        int i3;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-330381443);
        int i4 = i2 | (b33Var2.i(wp7Var) ? 4 : 2) | (b33Var2.i(fh4Var) ? 32 : 16) | (b33Var2.g(ya4Var) ? 256 : 128);
        if (b33Var2.S(i4 & 1, (i4 & 147) != 146)) {
            aj0 aj0Var = wp7Var.a.e;
            zq5 zq5VarN = m52.n(fh4Var.l, b33Var2);
            pj8 pj8VarV1 = aj0Var.v1(ce4.m, b33Var2, 0);
            pj8 pj8VarV12 = aj0Var.v1(ce4.k, b33Var2, 0);
            pj8 pj8VarV13 = aj0Var.v1(ce4.l, b33Var2, 0);
            pj8 pj8VarV14 = aj0Var.v1(ce4.d, b33Var2, 0);
            G(((fc) pj8VarV1.getValue()) == fc.X ? "albums" : null, b33Var2, 0);
            cg4 cg4Var = (cg4) zq5VarN.getValue();
            int size = cg4Var != null ? cg4Var.a.size() : 0;
            k94 k94VarA = fh4Var.a(dd4.h0);
            boolean zBooleanValue = ((Boolean) pj8VarV14.getValue()).booleanValue();
            int i5 = i4 & 14;
            boolean zG = b33Var2.g(pj8VarV1) | b33Var2.i(aj0Var) | ((i4 & 112) == 32 || b33Var2.i(fh4Var)) | b33Var2.e(size) | b33Var2.g(pj8VarV12) | b33Var2.g(pj8VarV13) | b33Var2.g(pj8VarV14) | b33Var2.i(cg4Var) | (i5 == 4 || b33Var2.i(wp7Var));
            Object objP = b33Var2.P();
            if (zG || objP == kf1.a) {
                i3 = i5;
                Object te4Var = new te4(cg4Var, size, aj0Var, pj8VarV1, fh4Var, pj8VarV13, pj8VarV14, pj8VarV12, wp7Var, (byte) 0);
                b33Var2.k0(te4Var);
                objP = te4Var;
            } else {
                i3 = i5;
            }
            b33Var = b33Var2;
            o(wp7Var, k94VarA, zBooleanValue, ya4Var, false, null, (h13) objP, b33Var, 8 | i3 | ((i4 << 3) & 7168), 48);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new re4(wp7Var, fh4Var, ya4Var, i2, (byte) 1);
        }
    }

    public static final void b0(TextureView textureView, int i2, int i3) {
        if (i2 <= 0 || i3 <= 0 || textureView.getWidth() <= 0 || textureView.getHeight() <= 0) {
            return;
        }
        float f2 = i2;
        float f3 = i3;
        float fMax = Math.max(textureView.getWidth() / f2, textureView.getHeight() / f3);
        Matrix matrix = new Matrix();
        matrix.setScale((f2 * fMax) / textureView.getWidth(), (f3 * fMax) / textureView.getHeight(), textureView.getWidth() / 2.0f, textureView.getHeight() / 2.0f);
        textureView.setTransform(matrix);
    }

    public static final void c(final wp7 wp7Var, final fh4 fh4Var, ya4 ya4Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        String str;
        Object obj;
        k94 k94Var;
        int i3;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(975179772);
        int i4 = i2 | (b33Var2.i(wp7Var) ? 4 : 2) | (b33Var2.i(fh4Var) ? 32 : 16) | (b33Var2.g(ya4Var) ? 256 : 128);
        if (b33Var2.S(i4 & 1, (i4 & 147) != 146)) {
            bq bqVar = wp7Var.a;
            final Context context = (Context) b33Var2.k(ch.b);
            Object objP = b33Var2.P();
            Object obj2 = kf1.a;
            if (objP == obj2) {
                objP = mj7.s0(b33Var2);
                b33Var2.k0(objP);
            }
            final im1 im1Var = (im1) objP;
            final aj0 aj0Var = bqVar.e;
            zq5 zq5VarN = m52.n(fh4Var.i, b33Var2);
            final pj8 pj8VarV1 = aj0Var.v1(ce4.b, b33Var2, 0);
            final pj8 pj8VarV12 = aj0Var.v1(ce4.c, b33Var2, 0);
            final pj8 pj8VarV13 = aj0Var.v1(ce4.d, b33Var2, 0);
            final pj8 pj8VarO0 = o42.o0(bqVar, b33Var2);
            String strI = un9.i(R.string.library_searched_songs, b33Var2);
            G("all", b33Var2, 6);
            final dg4 dg4Var = (dg4) zq5VarN.getValue();
            final int size = (dg4Var != null ? dg4Var.a.size() : 0) + (dg4Var != null ? dg4Var.b.size() : 0) + (dg4Var != null ? dg4Var.c.size() : 0);
            boolean zG = b33Var2.g(dg4Var != null ? dg4Var.c : null);
            Object objP2 = b33Var2.P();
            if (zG || objP2 == obj2) {
                List list = dg4Var != null ? dg4Var.c : null;
                if (list == null) {
                    list = ge2.X;
                }
                str = strI;
                ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(n72.d0((xb8) it.next()));
                }
                b33Var2.k0(arrayList);
                objP2 = arrayList;
            } else {
                str = strI;
            }
            final List list2 = (List) objP2;
            k94 k94VarA = fh4Var.a(dd4.X);
            boolean zBooleanValue = ((Boolean) pj8VarV13.getValue()).booleanValue();
            Object objP3 = b33Var2.P();
            if (objP3 == obj2) {
                obj = obj2;
                k94Var = k94VarA;
                byte b2 = 1;
                objP3 = new ur1(b2, null, b2);
                b33Var2.k0(objP3);
            } else {
                obj = obj2;
                k94Var = k94VarA;
            }
            h13 h13Var = (h13) objP3;
            int i5 = i4 & 14;
            final String str2 = str;
            boolean zG2 = ((i4 & 112) == 32 || b33Var2.i(fh4Var)) | b33Var2.g(pj8VarV1) | b33Var2.g(pj8VarV12) | b33Var2.i(aj0Var) | b33Var2.g(pj8VarV13) | b33Var2.i(dg4Var) | b33Var2.e(size) | (i5 == 4 || b33Var2.i(wp7Var)) | b33Var2.g(pj8VarO0) | b33Var2.i(context) | b33Var2.i(im1Var) | b33Var2.i(list2) | b33Var2.g(str2);
            Object objP4 = b33Var2.P();
            if (zG2 || objP4 == obj) {
                i3 = i5;
                objP4 = new h13() { // from class: ye4
                    /* JADX WARN: Type inference failed for: r3v7, types: [hf4] */
                    @Override // defpackage.h13
                    public final Object b(Object obj3) {
                        p84 p84Var = (p84) obj3;
                        p84Var.getClass();
                        fh4 fh4Var2 = fh4Var;
                        aj0 aj0Var2 = aj0Var;
                        pj8 pj8Var = pj8VarV12;
                        pj8 pj8Var2 = pj8VarV13;
                        final byte b3 = 1;
                        oz.k0(p84Var, "header", new ce1(1588934027, true, new nq((Object) fh4Var2, (Object) aj0Var2, (Object) pj8Var, (Object) pj8Var2, (Object) pj8VarV1, (byte) 5)));
                        final dg4 dg4Var2 = dg4Var;
                        dj9 dj9Var = dj9.a;
                        if (dg4Var2 == null) {
                            return dj9Var;
                        }
                        List list3 = dg4Var2.b;
                        final byte b4 = 0;
                        boolean z2 = dg4Var2.d.length() > 0;
                        final boolean z3 = ((Boolean) pj8Var2.getValue()).booleanValue() && !z2;
                        if (z2 && size == 0) {
                            oz.k0(p84Var, "none", yd5.h);
                        }
                        int size2 = dg4Var2.a.size();
                        final byte b5 = 2;
                        h13 h13Var2 = new h13() { // from class: hf4
                            @Override // defpackage.h13
                            public final Object b(Object obj4) {
                                byte b6 = b5;
                                dg4 dg4Var3 = dg4Var2;
                                int iIntValue = ((Integer) obj4).intValue();
                                switch (b6) {
                                    case 0:
                                        return ((zc4) dg4Var3.b.get(iIntValue)).getKey();
                                    case 1:
                                        return dg4Var3.b.get(iIntValue) instanceof ec ? "album" : "artist";
                                    case 2:
                                        return ((gk6) dg4Var3.a.get(iIntValue)).getKey();
                                    default:
                                        return u06.m("s:", ((xb8) dg4Var3.c.get(iIntValue)).a);
                                }
                            }
                        };
                        final byte b6 = 3;
                        ap1 ap1Var = new ap1(b6, z3);
                        ff4 ff4Var = new ff4((byte) 2);
                        final wp7 wp7Var2 = wp7Var;
                        p84Var.b0(size2, h13Var2, ap1Var, ff4Var, new ce1(55828721, true, new y13() { // from class: if4
                            @Override // defpackage.y13
                            public final Object j(Object obj4, Object obj5, Object obj6, Object obj7) {
                                int iIntValue = ((Integer) obj5).intValue();
                                lf1 lf1Var2 = (lf1) obj6;
                                int iIntValue2 = ((Integer) obj7).intValue();
                                ((s84) obj4).getClass();
                                if ((iIntValue2 & 48) == 0) {
                                    iIntValue2 |= ((b33) lf1Var2).e(iIntValue) ? 32 : 16;
                                }
                                b33 b33Var3 = (b33) lf1Var2;
                                if (b33Var3.S(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                                    oz.u(wp7Var2, (gk6) dg4Var2.a.get(iIntValue), z3, b33Var3, 8);
                                } else {
                                    b33Var3.V();
                                }
                                return dj9.a;
                            }
                        }));
                        oz.k0(p84Var, "collections", new ce1(-1152435646, true, new cy1(wp7Var2, dg4Var2, (byte) 25)));
                        if (!z2) {
                            p84.c0(p84Var, list3.size(), new h13() { // from class: hf4
                                @Override // defpackage.h13
                                public final Object b(Object obj4) {
                                    byte b62 = b4;
                                    dg4 dg4Var3 = dg4Var2;
                                    int iIntValue = ((Integer) obj4).intValue();
                                    switch (b62) {
                                        case 0:
                                            return ((zc4) dg4Var3.b.get(iIntValue)).getKey();
                                        case 1:
                                            return dg4Var3.b.get(iIntValue) instanceof ec ? "album" : "artist";
                                        case 2:
                                            return ((gk6) dg4Var3.a.get(iIntValue)).getKey();
                                        default:
                                            return u06.m("s:", ((xb8) dg4Var3.c.get(iIntValue)).a);
                                    }
                                }
                            }, new h13() { // from class: hf4
                                @Override // defpackage.h13
                                public final Object b(Object obj4) {
                                    byte b62 = b3;
                                    dg4 dg4Var3 = dg4Var2;
                                    int iIntValue = ((Integer) obj4).intValue();
                                    switch (b62) {
                                        case 0:
                                            return ((zc4) dg4Var3.b.get(iIntValue)).getKey();
                                        case 1:
                                            return dg4Var3.b.get(iIntValue) instanceof ec ? "album" : "artist";
                                        case 2:
                                            return ((gk6) dg4Var3.a.get(iIntValue)).getKey();
                                        default:
                                            return u06.m("s:", ((xb8) dg4Var3.c.get(iIntValue)).a);
                                    }
                                }
                            }, new ce1(-796233395, true, new df4(dg4Var2, wp7Var2, pj8Var2)), 4);
                            return dj9Var;
                        }
                        byte b7 = 2;
                        p84Var.b0(dg4Var2.c.size(), new h13() { // from class: hf4
                            @Override // defpackage.h13
                            public final Object b(Object obj4) {
                                byte b62 = b6;
                                dg4 dg4Var3 = dg4Var2;
                                int iIntValue = ((Integer) obj4).intValue();
                                switch (b62) {
                                    case 0:
                                        return ((zc4) dg4Var3.b.get(iIntValue)).getKey();
                                    case 1:
                                        return dg4Var3.b.get(iIntValue) instanceof ec ? "album" : "artist";
                                    case 2:
                                        return ((gk6) dg4Var3.a.get(iIntValue)).getKey();
                                    default:
                                        return u06.m("s:", ((xb8) dg4Var3.c.get(iIntValue)).a);
                                }
                            }
                        }, new o84((byte) 8), new ff4((byte) 3), new ce1(1840170564, true, new jf4(dg4Var2, wp7Var2, context, im1Var, list2, str2, pj8VarO0)));
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj4 : list3) {
                            if (obj4 instanceof cu) {
                                arrayList2.add(obj4);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj5 : list3) {
                            if (obj5 instanceof ec) {
                                arrayList3.add(obj5);
                            }
                        }
                        p84Var.b0(arrayList2.size(), new sh(arrayList2, (byte) 6), new o84((byte) 6), new ff4((byte) 0), new ce1(-1620742405, true, new bm2(wp7Var2, arrayList2, b3)));
                        p84Var.b0(arrayList3.size(), new sh(arrayList3, (byte) 7), new o84((byte) 7), new ff4((byte) 1), new ce1(-821167876, true, new bm2(wp7Var2, arrayList3, b7)));
                        return dj9Var;
                    }
                };
                b33Var2.k0(objP4);
            } else {
                i3 = i5;
            }
            b33Var = b33Var2;
            o(wp7Var, k94Var, zBooleanValue, ya4Var, true, h13Var, (h13) objP4, b33Var, 24584 | i3 | ((i4 << 3) & 7168), 0);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new re4(wp7Var, fh4Var, ya4Var, i2, (byte) 2);
        }
    }

    public static void c0(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static final void d(aj0 aj0Var, lf1 lf1Var, int i2) {
        aj0 aj0Var2;
        aj0Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1347654091);
        int i3 = (b33Var.g(aj0Var) ? 4 : 2) | i2;
        boolean z2 = false;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            e86 e86Var = hb6.a;
            boolean z3 = hb6.a().d;
            ig8 ig8Var = k.e;
            if (ig8Var == null) {
                qi0.p("Spotify not started");
                return;
            }
            y67 y67Var = ig8Var.a.e;
            zq5 zq5VarM = m52.m(y67Var, y67Var.getValue(), b33Var, 0, 0);
            du6 du6Var = st0.a;
            Integer numValueOf = !((Boolean) zq5VarM.getValue()).booleanValue() ? Integer.valueOf(R.string.canvas_spotify_hint) : null;
            e86 e86Var2 = di3.a;
            hl3 hl3VarF = wl1.f(null, "gradient");
            if (((Boolean) zq5VarM.getValue()).booleanValue() && z3) {
                z2 = true;
            }
            aj0Var2 = aj0Var;
            am7.m(aj0Var2, du6Var, R.string.canvas_spotify, numValueOf, hl3VarF, z2, false, null, false, null, b33Var, (i3 & 14) | 196608, 8064);
        } else {
            aj0Var2 = aj0Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new pt0(aj0Var2, i2);
        }
    }

    public static final tx7[] d0(List list) {
        tx7[] tx7VarArr;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        return (list == null || (tx7VarArr = (tx7[]) list.toArray(new tx7[0])) == null) ? y : tx7VarArr;
    }

    public static ro e(float f2, float f3, int i2) {
        if ((i2 & 2) != 0) {
            f3 = 0.0f;
        }
        return new ro(mj7.n, Float.valueOf(f2), new so(f3), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public static final boolean e0(qc7 qc7Var, float f2, float f3) {
        float f4 = qc7Var.a;
        if (f2 > qc7Var.c || f4 > f2) {
            return false;
        }
        return f3 <= qc7Var.d && qc7Var.b <= f3;
    }

    public static final void f(final wp7 wp7Var, final cu cuVar, boolean z2, lf1 lf1Var, int i2) {
        String strH;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(2065956515);
        final byte b2 = 2;
        int i3 = (b33Var.i(wp7Var) ? 4 : 2) | i2 | (b33Var.g(cuVar) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i3 |= b33Var.h(z2) ? 256 : 128;
        }
        final byte b3 = 0;
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            if (cuVar.d > 0) {
                b33Var.b0(1109323620);
                int i4 = cuVar.d;
                strH = un9.h(R.plurals.library_n_songs, i4, new Object[]{Integer.valueOf(i4)}, b33Var);
                b33Var.q(false);
            } else {
                b33Var.b0(29362394);
                b33Var.q(false);
                strH = null;
            }
            ce1 ce1VarY = rw.Y(786754533, new x13() { // from class: of4
                @Override // defpackage.x13
                public final Object d(Object obj, Object obj2, Object obj3) {
                    byte b4 = b3;
                    dj9 dj9Var = dj9.a;
                    cu cuVar2 = cuVar;
                    switch (b4) {
                        case 0:
                            lf1 lf1Var2 = (lf1) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            ((fl7) obj).getClass();
                            b33 b33Var2 = (b33) lf1Var2;
                            if (!b33Var2.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                b33Var2.V();
                                break;
                            } else {
                                if (cuVar2.f) {
                                    b33Var2.b0(156862791);
                                    e86 e86Var = di3.a;
                                    gf8.I(di3.a("heart_filled", new qy(null, (byte) 0)), b33Var2, 0);
                                } else {
                                    b33Var2.b0(567811901);
                                }
                                b33Var2.q(false);
                                break;
                            }
                        case 1:
                            ll5 ll5Var = (ll5) obj;
                            lf1 lf1Var3 = (lf1) obj2;
                            int iIntValue2 = ((Integer) obj3).intValue();
                            ll5Var.getClass();
                            if ((iIntValue2 & 6) == 0) {
                                iIntValue2 |= ((b33) lf1Var3).g(ll5Var) ? 4 : 2;
                            }
                            b33 b33Var3 = (b33) lf1Var3;
                            if (!b33Var3.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                b33Var3.V();
                                break;
                            } else {
                                o42.g(cuVar2.c, ll5Var, hk7.b(12.0f), cuVar2.a, false, b33Var3, (iIntValue2 << 3) & 112, 16);
                                break;
                            }
                        default:
                            ll5 ll5Var2 = (ll5) obj;
                            lf1 lf1Var4 = (lf1) obj2;
                            int iIntValue3 = ((Integer) obj3).intValue();
                            ll5Var2.getClass();
                            if ((iIntValue3 & 6) == 0) {
                                iIntValue3 |= ((b33) lf1Var4).g(ll5Var2) ? 4 : 2;
                            }
                            b33 b33Var4 = (b33) lf1Var4;
                            if (!b33Var4.S(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                b33Var4.V();
                                break;
                            } else {
                                o42.g(cuVar2.c, ll5Var2, hk7.b(8.0f), cuVar2.a, false, b33Var4, (iIntValue3 << 3) & 112, 16);
                                break;
                            }
                    }
                    return dj9Var;
                }
            }, b33Var);
            zh0 zh0Var = kf1.a;
            if (z2) {
                b33Var.b0(29496005);
                String str = cuVar.b;
                ce1 ce1VarY2 = rw.Y(1047215946, new x13() { // from class: of4
                    @Override // defpackage.x13
                    public final Object d(Object obj, Object obj2, Object obj3) {
                        byte b4 = b;
                        dj9 dj9Var = dj9.a;
                        cu cuVar2 = cuVar;
                        switch (b4) {
                            case 0:
                                lf1 lf1Var2 = (lf1) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                ((fl7) obj).getClass();
                                b33 b33Var2 = (b33) lf1Var2;
                                if (!b33Var2.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    b33Var2.V();
                                    break;
                                } else {
                                    if (cuVar2.f) {
                                        b33Var2.b0(156862791);
                                        e86 e86Var = di3.a;
                                        gf8.I(di3.a("heart_filled", new qy(null, (byte) 0)), b33Var2, 0);
                                    } else {
                                        b33Var2.b0(567811901);
                                    }
                                    b33Var2.q(false);
                                    break;
                                }
                            case 1:
                                ll5 ll5Var = (ll5) obj;
                                lf1 lf1Var3 = (lf1) obj2;
                                int iIntValue2 = ((Integer) obj3).intValue();
                                ll5Var.getClass();
                                if ((iIntValue2 & 6) == 0) {
                                    iIntValue2 |= ((b33) lf1Var3).g(ll5Var) ? 4 : 2;
                                }
                                b33 b33Var3 = (b33) lf1Var3;
                                if (!b33Var3.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                    b33Var3.V();
                                    break;
                                } else {
                                    o42.g(cuVar2.c, ll5Var, hk7.b(12.0f), cuVar2.a, false, b33Var3, (iIntValue2 << 3) & 112, 16);
                                    break;
                                }
                            default:
                                ll5 ll5Var2 = (ll5) obj;
                                lf1 lf1Var4 = (lf1) obj2;
                                int iIntValue3 = ((Integer) obj3).intValue();
                                ll5Var2.getClass();
                                if ((iIntValue3 & 6) == 0) {
                                    iIntValue3 |= ((b33) lf1Var4).g(ll5Var2) ? 4 : 2;
                                }
                                b33 b33Var4 = (b33) lf1Var4;
                                if (!b33Var4.S(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                    b33Var4.V();
                                    break;
                                } else {
                                    o42.g(cuVar2.c, ll5Var2, hk7.b(8.0f), cuVar2.a, false, b33Var4, (iIntValue3 << 3) & 112, 16);
                                    break;
                                }
                        }
                        return dj9Var;
                    }
                }, b33Var);
                boolean z3 = (i3 & 14) == 4 || b33Var.i(wp7Var);
                int i5 = i3 & 112;
                boolean z4 = z3 | (i5 == 32);
                Object objP = b33Var.P();
                if (z4 || objP == zh0Var) {
                    objP = new f13() { // from class: pf4
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b4 = b3;
                            dj9 dj9Var = dj9.a;
                            cu cuVar2 = cuVar;
                            wp7 wp7Var2 = wp7Var;
                            switch (b4) {
                                case 0:
                                    oz.x0(wp7Var2, cuVar2.a);
                                    break;
                                default:
                                    oz.x0(wp7Var2, cuVar2.a);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    b33Var.k0(objP);
                }
                f13 f13Var = (f13) objP;
                b = i5 != 32 ? (byte) 0 : (byte) 1;
                Object objP2 = b33Var.P();
                if (b != 0 || objP2 == zh0Var) {
                    objP2 = new f13() { // from class: qf4
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b4 = b3;
                            cu cuVar2 = cuVar;
                            switch (b4) {
                                case 0:
                                    yt ytVarW = oz.W(cuVar2);
                                    u02.G0 = new g76(ytVarW, new bh5(null, null, null, false, null, 63));
                                    b14.c(ytVarW);
                                    break;
                                case 1:
                                    yt ytVarW2 = oz.W(cuVar2);
                                    u02.G0 = new g76(ytVarW2, new bh5(null, null, null, false, null, 63));
                                    b14.c(ytVarW2);
                                    break;
                                default:
                                    yt ytVarW3 = oz.W(cuVar2);
                                    u02.G0 = new g76(ytVarW3, new bh5(null, null, null, false, null, 63));
                                    b14.c(ytVarW3);
                                    break;
                            }
                            return dj9.a;
                        }
                    };
                    b33Var.k0(objP2);
                }
                o42.o(str, strH, ce1VarY2, null, ce1VarY, null, f13Var, (f13) objP2, b33Var, 196992, 88);
                b33Var.q(false);
            } else {
                b33Var.b0(29719515);
                String str2 = cuVar.b;
                ce1 ce1VarY3 = rw.Y(1938893210, new x13() { // from class: of4
                    @Override // defpackage.x13
                    public final Object d(Object obj, Object obj2, Object obj3) {
                        byte b4 = b2;
                        dj9 dj9Var = dj9.a;
                        cu cuVar2 = cuVar;
                        switch (b4) {
                            case 0:
                                lf1 lf1Var2 = (lf1) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                ((fl7) obj).getClass();
                                b33 b33Var2 = (b33) lf1Var2;
                                if (!b33Var2.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    b33Var2.V();
                                    break;
                                } else {
                                    if (cuVar2.f) {
                                        b33Var2.b0(156862791);
                                        e86 e86Var = di3.a;
                                        gf8.I(di3.a("heart_filled", new qy(null, (byte) 0)), b33Var2, 0);
                                    } else {
                                        b33Var2.b0(567811901);
                                    }
                                    b33Var2.q(false);
                                    break;
                                }
                            case 1:
                                ll5 ll5Var = (ll5) obj;
                                lf1 lf1Var3 = (lf1) obj2;
                                int iIntValue2 = ((Integer) obj3).intValue();
                                ll5Var.getClass();
                                if ((iIntValue2 & 6) == 0) {
                                    iIntValue2 |= ((b33) lf1Var3).g(ll5Var) ? 4 : 2;
                                }
                                b33 b33Var3 = (b33) lf1Var3;
                                if (!b33Var3.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                    b33Var3.V();
                                    break;
                                } else {
                                    o42.g(cuVar2.c, ll5Var, hk7.b(12.0f), cuVar2.a, false, b33Var3, (iIntValue2 << 3) & 112, 16);
                                    break;
                                }
                            default:
                                ll5 ll5Var2 = (ll5) obj;
                                lf1 lf1Var4 = (lf1) obj2;
                                int iIntValue3 = ((Integer) obj3).intValue();
                                ll5Var2.getClass();
                                if ((iIntValue3 & 6) == 0) {
                                    iIntValue3 |= ((b33) lf1Var4).g(ll5Var2) ? 4 : 2;
                                }
                                b33 b33Var4 = (b33) lf1Var4;
                                if (!b33Var4.S(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                    b33Var4.V();
                                    break;
                                } else {
                                    o42.g(cuVar2.c, ll5Var2, hk7.b(8.0f), cuVar2.a, false, b33Var4, (iIntValue3 << 3) & 112, 16);
                                    break;
                                }
                        }
                        return dj9Var;
                    }
                }, b33Var);
                boolean z5 = (i3 & 14) == 4 || b33Var.i(wp7Var);
                int i6 = i3 & 112;
                boolean z6 = z5 | (i6 == 32);
                Object objP3 = b33Var.P();
                if (z6 || objP3 == zh0Var) {
                    objP3 = new f13() { // from class: pf4
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b4 = b;
                            dj9 dj9Var = dj9.a;
                            cu cuVar2 = cuVar;
                            wp7 wp7Var2 = wp7Var;
                            switch (b4) {
                                case 0:
                                    oz.x0(wp7Var2, cuVar2.a);
                                    break;
                                default:
                                    oz.x0(wp7Var2, cuVar2.a);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    b33Var.k0(objP3);
                }
                f13 f13Var2 = (f13) objP3;
                boolean z7 = i6 == 32;
                Object objP4 = b33Var.P();
                if (z7 || objP4 == zh0Var) {
                    objP4 = new f13() { // from class: qf4
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b4 = b;
                            cu cuVar2 = cuVar;
                            switch (b4) {
                                case 0:
                                    yt ytVarW = oz.W(cuVar2);
                                    u02.G0 = new g76(ytVarW, new bh5(null, null, null, false, null, 63));
                                    b14.c(ytVarW);
                                    break;
                                case 1:
                                    yt ytVarW2 = oz.W(cuVar2);
                                    u02.G0 = new g76(ytVarW2, new bh5(null, null, null, false, null, 63));
                                    b14.c(ytVarW2);
                                    break;
                                default:
                                    yt ytVarW3 = oz.W(cuVar2);
                                    u02.G0 = new g76(ytVarW3, new bh5(null, null, null, false, null, 63));
                                    b14.c(ytVarW3);
                                    break;
                            }
                            return dj9.a;
                        }
                    };
                    b33Var.k0(objP4);
                }
                f13 f13Var3 = (f13) objP4;
                b = i6 != 32 ? (byte) 0 : (byte) 1;
                Object objP5 = b33Var.P();
                if (b != 0 || objP5 == zh0Var) {
                    final byte b4 = 2;
                    objP5 = new f13() { // from class: qf4
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b42 = b4;
                            cu cuVar2 = cuVar;
                            switch (b42) {
                                case 0:
                                    yt ytVarW = oz.W(cuVar2);
                                    u02.G0 = new g76(ytVarW, new bh5(null, null, null, false, null, 63));
                                    b14.c(ytVarW);
                                    break;
                                case 1:
                                    yt ytVarW2 = oz.W(cuVar2);
                                    u02.G0 = new g76(ytVarW2, new bh5(null, null, null, false, null, 63));
                                    b14.c(ytVarW2);
                                    break;
                                default:
                                    yt ytVarW3 = oz.W(cuVar2);
                                    u02.G0 = new g76(ytVarW3, new bh5(null, null, null, false, null, 63));
                                    b14.c(ytVarW3);
                                    break;
                            }
                            return dj9.a;
                        }
                    };
                    b33Var.k0(objP5);
                }
                o42.r(str2, strH, ce1VarY3, null, ce1VarY, false, false, f13Var2, f13Var3, (f13) objP5, b33Var, 24960, 104);
                b33Var = b33Var;
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new oe4(wp7Var, cuVar, z2, i2, (byte) 1);
        }
    }

    public static ro f0(ro roVar, float f2, float f3, int i2) {
        if ((i2 & 1) != 0) {
            f2 = ((Number) roVar.Y.getValue()).floatValue();
        }
        if ((i2 & 2) != 0) {
            f3 = ((so) roVar.Z).a;
        }
        return new ro(roVar.X, Float.valueOf(f2), new so(f3), roVar.h0, roVar.i0, roVar.j0);
    }

    public static final void g(wp7 wp7Var, fh4 fh4Var, ya4 ya4Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        int i3;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1987561329);
        int i4 = i2 | (b33Var2.i(wp7Var) ? 4 : 2) | (b33Var2.i(fh4Var) ? 32 : 16) | (b33Var2.g(ya4Var) ? 256 : 128);
        if (b33Var2.S(i4 & 1, (i4 & 147) != 146)) {
            aj0 aj0Var = wp7Var.a.e;
            zq5 zq5VarN = m52.n(fh4Var.m, b33Var2);
            pj8 pj8VarV1 = aj0Var.v1(ce4.q, b33Var2, 0);
            pj8 pj8VarV12 = aj0Var.v1(ce4.o, b33Var2, 0);
            pj8 pj8VarV13 = aj0Var.v1(ce4.p, b33Var2, 0);
            pj8 pj8VarV14 = aj0Var.v1(ce4.r, b33Var2, 0);
            G(((eu) pj8VarV1.getValue()) == eu.X ? "artists" : null, b33Var2, 0);
            eg4 eg4Var = (eg4) zq5VarN.getValue();
            int size = eg4Var != null ? eg4Var.a.size() : 0;
            k94 k94VarA = fh4Var.a(dd4.i0);
            boolean zBooleanValue = ((Boolean) pj8VarV14.getValue()).booleanValue();
            int i5 = i4 & 14;
            boolean zG = b33Var2.g(pj8VarV1) | b33Var2.i(aj0Var) | ((i4 & 112) == 32 || b33Var2.i(fh4Var)) | b33Var2.e(size) | b33Var2.g(pj8VarV12) | b33Var2.g(pj8VarV13) | b33Var2.g(pj8VarV14) | b33Var2.i(eg4Var) | (i5 == 4 || b33Var2.i(wp7Var));
            Object objP = b33Var2.P();
            if (zG || objP == kf1.a) {
                i3 = i5;
                Object te4Var = new te4(eg4Var, size, aj0Var, pj8VarV1, fh4Var, pj8VarV13, pj8VarV14, pj8VarV12, wp7Var, (byte) 1);
                b33Var2.k0(te4Var);
                objP = te4Var;
            } else {
                i3 = i5;
            }
            b33Var = b33Var2;
            o(wp7Var, k94VarA, zBooleanValue, ya4Var, false, null, (h13) objP, b33Var, 8 | i3 | ((i4 << 3) & 7168), 48);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new re4(wp7Var, fh4Var, ya4Var, i2, (byte) 5);
        }
    }

    public static ro g0(ro roVar, Object obj, int i2) {
        if ((i2 & 1) != 0) {
            obj = roVar.Y.getValue();
        }
        return new ro(roVar.X, obj, l80.E(roVar.Z), roVar.h0, (i2 & 8) != 0 ? roVar.i0 : Long.MIN_VALUE, roVar.j0);
    }

    public static final void h(List list, f13 f13Var, h13 h13Var, lf1 lf1Var, int i2) {
        Object next;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1459481018);
        int i3 = i2 | (b33Var.g(list) ? 4 : 2) | (b33Var.i(h13Var) ? 256 : 128);
        byte b2 = 0;
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (((t5) next).e) {
                            break;
                        }
                    }
                }
                t5 t5Var = (t5) next;
                if (t5Var == null) {
                    t5Var = (t5) i81.J0(list);
                }
                objP = n62.N(t5Var);
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            k76 k76Var = (k76) b33Var.k(i89.a);
            String strI = un9.i(R.string.account_choose_channel, b33Var);
            String strI2 = un9.i(R.string.account_choose_channel_text, b33Var);
            String strI3 = un9.i(R.string.account_continue, b33Var);
            boolean z2 = ((t5) zq5Var.getValue()).e || ((t5) zq5Var.getValue()).i != null;
            boolean z3 = (i3 & 896) == 256;
            Object objP2 = b33Var.P();
            if (z3 || objP2 == zh0Var) {
                objP2 = new ub(h13Var, zq5Var, (byte) 8);
                b33Var.k0(objP2);
            }
            s22.a(strI, strI2, r55.Y(new d22(strI3, false, z2, (f13) objP2, 108)), f13Var, null, false, rw.Y(1881566099, new z38(list, k76Var, zq5Var, b2), b33Var), b33Var, 1772544, 16);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new hx4((byte) 25, i2, (Object) list, (Object) f13Var, (Object) h13Var);
        }
    }

    public static int h0(int i2, int i3, String str, boolean z2) {
        while (i2 < i3) {
            char cCharAt = str.charAt(i2);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || cCharAt == ':'))) == (!z2)) {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    public static final void i(List list, Object obj, x13 x13Var, h13 h13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1950180883);
        int i3 = (b33Var.g(list) ? 4 : 2) | i2 | (b33Var.g(obj) ? 32 : 16) | (b33Var.i(x13Var) ? 256 : 128) | (b33Var.i(h13Var) ? 2048 : 1024);
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            gf8.C(rr5.h0(il5.b, 0.0f, 8.0f, 1), rw.Y(-1265218542, new la4((Object) list, (Object) x13Var, obj, (Object) h13Var, (byte) 15), b33Var), b33Var, 54, 0);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gh4((byte) 19, i2, list, obj, x13Var, h13Var);
        }
    }

    public static int i0(byte[] bArr, int i2, int i3, boolean[] zArr) {
        int i4 = i3 - i2;
        w02.L(i4 >= 0);
        if (i4 == 0) {
            return i3;
        }
        if (zArr[0]) {
            c0(zArr);
            return i2 - 3;
        }
        if (i4 > 1 && zArr[1] && bArr[i2] == 1) {
            c0(zArr);
            return i2 - 2;
        }
        if (i4 > 2 && zArr[2] && bArr[i2] == 0 && bArr[i2 + 1] == 1) {
            c0(zArr);
            return i2 - 1;
        }
        int i5 = i3 - 1;
        int i6 = i2 + 2;
        while (i6 < i5) {
            byte b2 = bArr[i6];
            if ((b2 & 254) == 0) {
                int i7 = i6 - 2;
                if (bArr[i7] == 0 && bArr[i6 - 1] == 0 && b2 == 1) {
                    c0(zArr);
                    return i7;
                }
                i6 -= 2;
            }
            i6 += 3;
        }
        zArr[0] = i4 <= 2 ? !(i4 != 2 ? !(zArr[1] && bArr[i5] == 1) : !(zArr[2] && bArr[i3 + (-2)] == 0 && bArr[i5] == 1)) : bArr[i3 + (-3)] == 0 && bArr[i3 + (-2)] == 0 && bArr[i5] == 1;
        zArr[1] = i4 <= 1 ? zArr[2] && bArr[i5] == 0 : bArr[i3 + (-2)] == 0 && bArr[i5] == 0;
        zArr[2] = bArr[i5] == 0;
        return i3;
    }

    public static final void j(wp7 wp7Var, String str, lf1 lf1Var, int i2) {
        byte b2;
        byte b3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-2075164738);
        int i3 = (b33Var.i(wp7Var) ? 4 : 2) | i2 | (b33Var.g(str) ? 32 : 16);
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            pj8 pj8VarV1 = wp7Var.a.e.v1(ce4.B, b33Var, 0);
            hl3 hl3VarK = l80.K(null, "heart_filled");
            String strI = un9.i(R.string.library_liked_songs, b33Var);
            Map mapSingletonMap = Collections.singletonMap("kind", "liked");
            mapSingletonMap.getClass();
            hg9 hg9Var = new hg9(hl3VarK, strI, new kk7("auto_playlist", mapSingletonMap));
            hl3 hl3VarQ = ym8.q();
            e86 e86Var = di3.a;
            hl3 hl3VarD = um2.d(hl3VarQ, "offline");
            String strI2 = un9.i(R.string.library_downloaded_songs, b33Var);
            Map mapSingletonMap2 = Collections.singletonMap("kind", "downloaded");
            mapSingletonMap2.getClass();
            hg9 hg9Var2 = new hg9(hl3VarD, strI2, new kk7("auto_playlist", mapSingletonMap2));
            hg9 hg9Var3 = new hg9(um2.d(l6a.u(), "cached"), un9.i(R.string.library_cached_songs, b33Var), new kk7("cached"));
            hg9 hg9Var4 = new hg9(l80.K(null, "storage"), un9.i(R.string.library_on_device, b33Var), new kk7("local"));
            hg9 hg9Var5 = new hg9(l80.K(null, "trending_up"), un9.j(R.string.library_my_top, new Object[]{Integer.valueOf(v62.B(((Number) pj8VarV1.getValue()).intValue(), 1, 100))}, b33Var), new kk7("my_top"));
            hl3 hl3VarK2 = l80.K(null, "upload");
            String strI3 = un9.i(R.string.library_uploaded_songs, b33Var);
            Map mapSingletonMap3 = Collections.singletonMap("kind", "uploaded");
            mapSingletonMap3.getClass();
            ArrayList arrayListJ0 = rt.J0(new hg9[]{hg9Var, hg9Var2, hg9Var3, hg9Var4, hg9Var5, new hg9(hl3VarK2, strI3, new kk7("auto_playlist", mapSingletonMap3))});
            Collator collator = j39.a;
            String strA = j39.a(rp8.D0(str).toString());
            if (strA.length() != 0) {
                ArrayList arrayList = new ArrayList();
                int size = arrayListJ0.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayListJ0.get(i4);
                    i4++;
                    Collator collator2 = j39.a;
                    if (j39.b((String) ((hg9) obj).Y, strA)) {
                        arrayList.add(obj);
                    }
                }
                arrayListJ0 = arrayList;
            }
            il5 il5Var = il5.b;
            ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 8.0f, 0.0f, 4.0f, 5);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
            ff1.l.getClass();
            do3 do3Var = p74.W0;
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, ka1VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            ArrayList arrayList2 = arrayListJ0;
            b2 = 0;
            z69.b(un9.i(R.string.library_collections, b33Var), rr5.g0(il5Var, 20.0f, 8.0f), ((k76) b33Var.k(i89.a)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).b, b33Var, 48, 0, 131064);
            b33Var = b33Var;
            if (strA.length() == 0) {
                b33Var.b0(744650325);
                ce1 ce1Var = m52.d;
                if (ce1Var == null) {
                    b33Var.b0(1609323596);
                } else {
                    b33Var.b0(744650325);
                    ce1Var.d(wp7Var, b33Var, Integer.valueOf((i3 & 14) | 8));
                }
                b33Var.q(false);
            } else {
                b33Var.b0(1609336090);
            }
            b33Var.q(false);
            b33Var.b0(744651292);
            int size2 = arrayList2.size();
            int i5 = 0;
            while (i5 < size2) {
                ArrayList arrayList3 = arrayList2;
                int i6 = i5 + 1;
                hg9 hg9Var6 = (hg9) arrayList3.get(i5);
                hl3 hl3Var = (hl3) hg9Var6.X;
                String str2 = (String) hg9Var6.Y;
                kk7 kk7Var = (kk7) hg9Var6.Z;
                boolean zI = b33Var.i(kk7Var) | ((i3 & 14) == 4 || b33Var.i(wp7Var));
                Object objP = b33Var.P();
                if (zI || objP == kf1.a) {
                    b3 = 2;
                    objP = new ra4(wp7Var, kk7Var, b3);
                    b33Var.k0(objP);
                } else {
                    b3 = 2;
                }
                o42.f(0, 12, 0L, b33Var, (f13) objP, hl3Var, str2, false);
                arrayList2 = arrayList3;
                i5 = i6;
            }
            b33Var.q(false);
            b33Var.q(true);
        } else {
            b2 = 0;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new se4(wp7Var, str, i2, b2);
        }
    }

    public static final Object j0(qt7 qt7Var, long j2, v13 v13Var) {
        while (true) {
            qt7 qt7Var2 = qt7Var;
            while (true) {
                if (qt7Var2.h0 >= j2 && !qt7Var2.d()) {
                    return qt7Var2;
                }
                Object objectVolatile = vt.a.getObjectVolatile(qt7Var2, sg1.X);
                ln0 ln0Var = q;
                if (objectVolatile == ln0Var) {
                    return ln0Var;
                }
                qt7Var = (qt7) ((sg1) objectVolatile);
                if (qt7Var != null) {
                    break;
                }
                qt7 qt7Var3 = (qt7) v13Var.l(Long.valueOf(qt7Var2.h0 + 1), qt7Var2);
                while (true) {
                    Unsafe unsafe = vt.a;
                    long j3 = sg1.X;
                    if (unsafe.compareAndSwapObject(qt7Var2, j3, (Object) null, qt7Var3)) {
                        if (qt7Var2.d()) {
                            qt7Var2.e();
                        }
                        qt7Var2 = qt7Var3;
                    } else if (unsafe.getObjectVolatile(qt7Var2, j3) != null) {
                        break;
                    }
                }
            }
        }
    }

    public static final void k(ce1 ce1Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1534728534);
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            ll5 ll5VarF0 = rr5.f0(bi1.h(l68.c, ((k76) b33Var.k(i89.a)).b, z), 24.0f);
            ka1 ka1VarA = ia1.a(rw.g, t.w0, b33Var, 54);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarF0);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, ka1VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            um2.p(6, ce1Var, b33Var, true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new xh2(ce1Var, i2, (byte) 10);
        }
    }

    public static final void k0(p84 p84Var, String str, ce1 ce1Var) {
        p84.a0(p84Var, str, new ff4((byte) 4), new ce1(-1898455214, true, new ib3(ce1Var, (byte) 3)), 4);
    }

    public static final void l(int i2, lf1 lf1Var) {
        byte b2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-786659886);
        if (b33Var.S(i2 & 1, i2 != 0)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            il5 il5Var = il5.b;
            ll5 ll5VarH = bi1.h(rr5.B(l68.h(l68.f(rr5.h0(il5Var, 16.0f, 0.0f, 2), 1.0f), 380.0f), hk7.b(12.0f)), -72057594037927936L, z);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
            ff1.l.getClass();
            b33Var.e0();
            boolean z2 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z2) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            mp2 mp2Var = l68.c;
            r(mp2Var, b33Var, 48);
            g76 g76Var = new g76(Float.valueOf(0.0f), new p81(0L));
            g76 g76Var2 = new g76(Float.valueOf(0.38f), new p81(0L));
            Float fValueOf = Float.valueOf(0.72f);
            long j2 = k76Var.a;
            de0.a(bi1.g(mp2Var, n69.G(new g76[]{g76Var, g76Var2, new g76(fValueOf, new p81(p81.c(j2, 0.85f))), new g76(Float.valueOf(0.92f), new p81(j2)), new g76(Float.valueOf(1.0f), new p81(j2))}, 0.0f, 0.0f, 14)), b33Var, 0);
            nb0 nb0Var = t.p0;
            pe0 pe0Var = pe0.a;
            ll5 ll5VarF0 = rr5.f0(pe0Var.a(il5Var, nb0Var), 16.0f);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarF0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, ka1VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            rb2 rb2Var = i89.b;
            z69.b("DAPZ.DEV", null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var.k(rb2Var)).a, 0L, hk8.h(28), ax2.l0, null, null, null, 0L, null, 0, hk8.h(34), null, 0, 16646137), b33Var, 6, 0, 131066);
            z69.b(un9.i(R.string.look_developer, b33Var), null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var.k(rb2Var)).e, 0L, hk8.h(13), ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777209), b33Var, 0, 0, 131066);
            b33Var = b33Var;
            b2 = 1;
            b33Var.q(true);
            d76 d76VarI0 = o42.i0(R.drawable.dapz_avatar, b33Var);
            ll5 ll5VarM = l68.m(rr5.f0(pe0Var.a(il5Var, t.r0), 16.0f), 104.0f);
            fk7 fk7Var = hk7.a;
            o32.c(d76VarI0, null, bi1.j(rr5.B(ll5VarM, fk7Var), 3.0f, j2, fk7Var), null, kj1.a, 0.0f, b33Var, 24632, 104);
            b33Var.q(true);
        } else {
            b2 = 1;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new n(i2, b2);
        }
    }

    public static synchronized AudioManager l0(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                a = null;
            }
            AudioManager audioManager = a;
            if (audioManager != null) {
                return audioManager;
            }
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null && looperMyLooper != Looper.getMainLooper()) {
                ug1 ug1Var = new ug1();
                l80.L().execute(new fb((Object) applicationContext, (Object) ug1Var, (byte) 5));
                ug1Var.b();
                AudioManager audioManager2 = a;
                audioManager2.getClass();
                return audioManager2;
            }
            AudioManager audioManager3 = (AudioManager) applicationContext.getSystemService("audio");
            a = audioManager3;
            audioManager3.getClass();
            return audioManager3;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static final void m(wp7 wp7Var, String str, lf1 lf1Var, int i2) {
        byte b2;
        str.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(122657919);
        int i3 = (b33Var.i(wp7Var) ? 4 : 2) | i2 | (b33Var.g(str) ? 32 : 16);
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            ll5 ll5VarH = bi1.h(l68.c, ((k76) b33Var.k(i89.a)).a, z);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            yq yqVar = wp7Var.f;
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new zg8((byte) 24);
                b33Var.k0(objP);
            }
            b2 = 1;
            sp8.e(str, yqVar, (f13) objP, null, null, null, false, false, null, rr5.u, b33Var, 3078 | (i3 & 112), 6, 504);
            b33Var.q(true);
        } else {
            b2 = 1;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new se4(wp7Var, str, i2, b2);
        }
    }

    public static final hl3 m0() {
        hl3 hl3Var = B;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.CloudOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(24.0f, 15.0f);
        w86VarD.e(0.0f, -2.64f, -2.05f, -4.78f, -4.65f, -4.96f);
        w86VarD.d(18.67f, 6.59f, 15.64f, 4.0f, 12.0f, 4.0f);
        w86VarD.e(-1.33f, 0.0f, -2.57f, 0.36f, -3.65f, 0.97f);
        w86VarD.i(1.49f, 1.49f);
        w86VarD.d(10.51f, 6.17f, 11.23f, 6.0f, 12.0f, 6.0f);
        w86VarD.e(3.04f, 0.0f, 5.5f, 2.46f, 5.5f, 5.5f);
        w86VarD.n(0.5f);
        w86VarD.f(19.0f);
        w86VarD.e(1.66f, 0.0f, 3.0f, 1.34f, 3.0f, 3.0f);
        w86VarD.e(0.0f, 0.99f, -0.48f, 1.85f, -1.21f, 2.4f);
        w86VarD.i(1.41f, 1.41f);
        w86VarD.e(1.09f, -0.92f, 1.8f, -2.27f, 1.8f, -3.81f);
        w86VarD.c();
        w86VarD.j(3.71f, 4.56f);
        w86VarD.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        w86VarD.i(2.06f, 2.06f);
        w86VarD.g(-0.42f);
        w86VarD.e(-3.28f, 0.35f, -5.76f, 3.34f, -5.29f, 6.79f);
        w86VarD.d(0.46f, 17.84f, 3.19f, 20.0f, 6.22f, 20.0f);
        w86VarD.g(11.51f);
        w86VarD.i(1.29f, 1.29f);
        w86VarD.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        w86VarD.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        w86VarD.h(5.12f, 4.56f);
        w86VarD.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        w86VarD.c();
        w86VarD.j(6.0f, 18.0f);
        w86VarD.e(-2.21f, 0.0f, -4.0f, -1.79f, -4.0f, -4.0f);
        w86VarD.l(1.79f, -4.0f, 4.0f, -4.0f);
        w86VarD.g(1.73f);
        w86VarD.i(8.0f, 8.0f);
        w86VarD.f(6.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        B = hl3VarD;
        return hl3VarD;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x04cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void n(boolean z2, boolean z3, f13 f13Var, f13 f13Var2, f13 f13Var3, lf1 lf1Var, int i2) {
        long j2;
        boolean z4;
        boolean z5;
        il5 il5Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1653683562);
        int i3 = i2 | (b33Var.h(z2) ? 4 : 2) | (b33Var.h(z3) ? 32 : 16) | (b33Var.i(f13Var) ? 256 : 128) | (b33Var.i(f13Var2) ? 2048 : 1024) | (b33Var.i(f13Var3) ? 16384 : 8192);
        if (b33Var.S(i3 & 1, (i3 & 9363) != 9362)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = rr5.a(0.0f);
                b33Var.k0(objP);
            }
            um umVar = (um) objP;
            up3 up3VarL = k02.l(k02.P("wave", b33Var, 0), 0.0f, 1.0f, rw.J(rw.h0(3200, 0, ec2.c, 2), null, 0L, 6), "phase", b33Var, 29112, 0);
            boolean zI = b33Var.i(umVar);
            Object objP2 = b33Var.P();
            if (zI || objP2 == obj) {
                objP2 = new j47(umVar, null, (byte) 7);
                b33Var.k0(objP2);
            }
            dj9 dj9Var = dj9.a;
            mj7.W(b33Var, (v13) objP2, dj9Var);
            p50 p50Var = p50.a;
            boolean z6 = p50.d() && !((Boolean) m52.n(p50.f, b33Var).getValue()).booleanValue();
            Object objP3 = b33Var.P();
            if (objP3 == obj) {
                objP3 = rr5.a(0.0f);
                b33Var.k0(objP3);
            }
            um umVar2 = (um) objP3;
            boolean zI2 = b33Var.i(umVar2);
            Object objP4 = b33Var.P();
            if (zI2 || objP4 == obj) {
                objP4 = new j47(umVar2, null, (byte) 8);
                b33Var.k0(objP4);
            }
            mj7.W(b33Var, (v13) objP4, dj9Var);
            ll5 ll5VarH0 = rr5.h0(bi1.O(bi1.O(l68.c, bi1.m), bi1.o), 28.0f, 0.0f, 2);
            ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH0);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, ka1VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            if (1.0f <= 0.0d) {
                eq3.a("invalid weight; must be greater than zero");
            }
            d6.j(b33Var, new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
            boolean zH = b33Var.h(k76Var.n);
            Object objP5 = b33Var.P();
            if (zH || objP5 == obj) {
                if (k76Var.n) {
                    List list = s50.a;
                    j2 = -4294967296L;
                } else {
                    List list2 = s50.a;
                    j2 = -64710545671979008L;
                }
                objP5 = new q50(j2, j2);
                b33Var.k0(objP5);
            }
            q50 q50Var = (q50) objP5;
            Object objP6 = b33Var.P();
            if (objP6 == obj) {
                objP6 = new float[3];
                b33Var.k0(objP6);
            }
            float[] fArr = (float[]) objP6;
            il5 il5Var2 = il5.b;
            ll5 ll5VarM = l68.m(il5Var2, 112.0f);
            boolean zI3 = b33Var.i(umVar) | b33Var.g(up3VarL) | b33Var.i(fArr) | b33Var.i(q50Var);
            Object objP7 = b33Var.P();
            if (zI3 || objP7 == obj) {
                objP7 = new wx9(umVar, up3VarL, fArr, q50Var, (byte) 0);
                b33Var.k0(objP7);
            }
            l80.a(ll5VarM, (h13) objP7, b33Var, 6);
            String strK = wl1.k(36.0f, R.string.start_welcome_headline, b33Var, b33Var, il5Var2);
            long jH = hk8.h(34);
            long jH2 = hk8.h(40);
            ax2 ax2Var = ax2.l0;
            long j3 = k76Var.e;
            boolean zI4 = b33Var.i(umVar2);
            Object objP8 = b33Var.P();
            if (zI4 || objP8 == obj) {
                objP8 = new cc1(umVar2, (byte) 24);
                b33Var.k0(objP8);
            }
            z69.b(strK, yd5.C(il5Var2, (h13) objP8), j3, jH, ax2Var, 0L, new k39(3), jH2, 0, false, 0, 0, null, b33Var, 1597440, 48, 258984);
            b33Var = b33Var;
            if (1.3f <= 0.0d) {
                eq3.a("invalid weight; must be greater than zero");
            }
            d6.j(b33Var, new e84(1.3f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.3f, true));
            if (!z2 || z3) {
                z4 = false;
                if (z6 || z2) {
                    b33Var.b0(-1703897899);
                    Object objP9 = b33Var.P();
                    if (objP9 == obj) {
                        objP9 = new rx9((byte) 2);
                        b33Var.k0(objP9);
                    }
                    z5 = true;
                    y06.h(null, 56.0f, f50.X, z3, (f13) objP9, b33Var, ((i3 << 6) & 7168) | 25008, 1);
                    b33Var = b33Var;
                    b33Var.q(false);
                    if (z2) {
                        il5Var = il5Var2;
                        fo0.C(8.0f, -1280947478, b33Var, b33Var, il5Var);
                        B(un9.i(R.string.start_welcome_skip, b33Var), f13Var2, b33Var, (i3 >> 6) & 112);
                        b33Var.q(z4);
                    } else {
                        il5Var = il5Var2;
                        b33Var.b0(-1280812938);
                        b33Var.q(z4);
                    }
                    u06.x(il5Var, 12.0f, b33Var, z5);
                } else {
                    b33Var.b0(-1703893851);
                    String strI = un9.i(R.string.start_welcome_sign_in, b33Var);
                    hl3 hl3VarD = t32.c;
                    if (hl3VarD == null) {
                        gl3 gl3Var = new gl3("AutoMirrored.Rounded.Login", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                        nb8 nb8Var = new nb8(-72057594037927936L);
                        w86 w86VarG = u06.g(10.3f, 7.7f, 10.3f, 7.7f);
                        w86VarG.e(-0.39f, 0.39f, -0.39f, 1.01f, 0.0f, 1.4f);
                        w86VarG.i(1.9f, 1.9f);
                        w86VarG.f(3.0f);
                        w86VarG.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                        w86VarG.n(0.0f);
                        w86VarG.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                        w86VarG.g(9.2f);
                        w86VarG.i(-1.9f, 1.9f);
                        w86VarG.e(-0.39f, 0.39f, -0.39f, 1.01f, 0.0f, 1.4f);
                        w86VarG.i(0.0f, 0.0f);
                        w86VarG.e(0.39f, 0.39f, 1.01f, 0.39f, 1.4f, 0.0f);
                        w86VarG.i(3.59f, -3.59f);
                        w86VarG.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
                        w86VarG.h(11.7f, 7.7f);
                        w86VarG.d(11.31f, 7.31f, 10.69f, 7.31f, 10.3f, 7.7f);
                        um2.x(w86VarG, 20.0f, 19.0f, -7.0f);
                        w86VarG.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                        w86VarG.n(0.0f);
                        w86VarG.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                        w86VarG.g(7.0f);
                        w86VarG.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        w86VarG.m(5.0f);
                        w86VarG.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        w86VarG.g(-7.0f);
                        w86VarG.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                        w86VarG.n(0.0f);
                        w86VarG.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                        w86VarG.g(7.0f);
                        w86VarG.m(19.0f);
                        w86VarG.c();
                        gl3.c(gl3Var, w86VarG.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
                        hl3VarD = gl3Var.d();
                        t32.c = hl3VarD;
                    }
                    A(strI, false, false, hl3VarD, f13Var3, b33Var, i3 & 57344, 6);
                    b33Var.q(false);
                }
            } else {
                b33Var.b0(-1703901728);
                A(un9.i(R.string.account_auvalys_continue, b33Var), false, false, null, f13Var, b33Var, (i3 << 6) & 57344, 14);
                z4 = false;
                b33Var.q(false);
            }
            z5 = true;
            if (z2) {
            }
            u06.x(il5Var, 12.0f, b33Var, z5);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new uq(z2, z3, f13Var, f13Var2, f13Var3, i2);
        }
    }

    public static k76 n0(lf1 lf1Var) {
        return (k76) ((b33) lf1Var).k(i89.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void o(final wp7 wp7Var, final k94 k94Var, final boolean z2, final ya4 ya4Var, boolean z3, h13 h13Var, final h13 h13Var2, lf1 lf1Var, int i2, int i3) {
        boolean z4;
        int i4;
        int i5;
        int i6;
        int i7;
        b33 b33Var;
        h13 h13Var3;
        zb7 zb7VarU;
        h13 h13Var4;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1355867303);
        int i8 = (b33Var2.i(wp7Var) ? 4 : 2) | i2 | (b33Var2.g(k94Var) ? 32 : 16) | (b33Var2.h(z2) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i8 |= b33Var2.g(ya4Var) ? 2048 : 1024;
        }
        int i9 = i3 & 16;
        if (i9 == 0) {
            if ((i2 & 24576) == 0) {
                z4 = z3;
                i8 |= b33Var2.h(z4) ? 16384 : 8192;
            }
            i4 = i3 & 32;
            if (i4 == 0) {
                i5 = i8 | 196608;
            } else {
                i5 = i8 | (b33Var2.g(h13Var) ? 131072 : 65536);
            }
            i6 = (!b33Var2.i(h13Var2) ? 1048576 : 524288) | i5;
            i7 = 599187 & i6;
            byte b2 = 0;
            if (b33Var2.S(i6 & 1, i7 == 599186)) {
                b33Var = b33Var2;
                b33Var.V();
                h13Var3 = h13Var;
            } else {
                final boolean z5 = i9 != 0 ? false : z4;
                h13 h13Var5 = i4 != 0 ? null : h13Var;
                Object objP = b33Var2.P();
                Object obj = kf1.a;
                if (objP == obj) {
                    objP = mj7.s0(b33Var2);
                    b33Var2.k0(objP);
                }
                im1 im1Var = (im1) objP;
                float f2 = wp7Var.a.e.v1(ce4.t, b33Var2, 0).getValue() == j73.X ? 152.0f : 104.0f;
                final float fD0 = ((r02) b33Var2.k(jg1.i)).D0(56.0f);
                final float f3 = f2;
                ce1 ce1VarY = rw.Y(-873821451, new v13() { // from class: lf4
                    @Override // defpackage.v13
                    public final Object l(Object obj2, Object obj3) {
                        lf1 lf1Var2 = (lf1) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        b33 b33Var3 = (b33) lf1Var2;
                        if (b33Var3.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                            h73 f73Var = z2 ? new f73(f3) : new g73(1);
                            z46 z46VarJ = rr5.j(0.0f, sp8.y(b33Var3), 0.0f, wp7Var.h.a() + (z5 ? 88.0f : 0.0f) + 0.0f, 5);
                            mp2 mp2Var = l68.c;
                            ya4 ya4Var2 = ya4Var;
                            boolean zG = b33Var3.g(ya4Var2);
                            k94 k94Var2 = k94Var;
                            boolean zG2 = zG | b33Var3.g(k94Var2);
                            float f4 = fD0;
                            boolean zD = zG2 | b33Var3.d(f4);
                            h13 h13Var6 = h13Var2;
                            boolean zG3 = b33Var3.g(h13Var6) | zD;
                            Object objP2 = b33Var3.P();
                            if (zG3 || objP2 == kf1.a) {
                                je4 je4Var = new je4(h13Var6, (Object) ya4Var2, (Object) k94Var2, f4, (byte) 0);
                                b33Var3.k0(je4Var);
                                objP2 = je4Var;
                            }
                            o32.f(f73Var, mp2Var, k94Var2, z46VarJ, null, null, null, false, null, null, (h13) objP2, b33Var3, 48, 2032);
                        } else {
                            b33Var3.V();
                        }
                        return dj9.a;
                    }
                }, b33Var2);
                if (h13Var5 == null) {
                    b33Var2.b0(1525543251);
                    ce1VarY.l(b33Var2, 6);
                    b33Var2.q(false);
                    b33Var = b33Var2;
                    h13Var4 = h13Var5;
                } else {
                    b33Var2.b0(1525579738);
                    Object objP2 = b33Var2.P();
                    if (objP2 == obj) {
                        objP2 = n62.N(Boolean.FALSE);
                        b33Var2.k0(objP2);
                    }
                    zq5 zq5Var = (zq5) objP2;
                    boolean zBooleanValue = ((Boolean) zq5Var.getValue()).booleanValue();
                    boolean zI = b33Var2.i(im1Var) | ((i6 & 458752) == 131072);
                    Object objP3 = b33Var2.P();
                    if (zI || objP3 == obj) {
                        objP3 = new mf4(im1Var, zq5Var, h13Var5, b2);
                        b33Var2.k0(objP3);
                    }
                    h13Var4 = h13Var5;
                    k02.g(zBooleanValue, (f13) objP3, null, null, null, null, false, 0.0f, rw.Y(-1093324967, new ib3(ce1VarY, (byte) 2), b33Var2), b33Var2, 100663296, 252);
                    b33Var = b33Var2;
                    b33Var.q(false);
                }
                h13Var3 = h13Var4;
                z4 = z5;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new nf4(wp7Var, k94Var, z2, ya4Var, z4, h13Var3, h13Var2, i2, i3);
                return;
            }
            return;
        }
        i8 |= 24576;
        z4 = z3;
        i4 = i3 & 32;
        if (i4 == 0) {
        }
        i6 = (!b33Var2.i(h13Var2) ? 1048576 : 524288) | i5;
        i7 = 599187 & i6;
        byte b22 = 0;
        if (b33Var2.S(i6 & 1, i7 == 599186)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final long o0(lf1 lf1Var) {
        return ((b33) lf1Var).U;
    }

    public static final void p(ya4 ya4Var, f13 f13Var, lf1 lf1Var, int i2) {
        int i3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1076825034);
        int i4 = (b33Var.g(ya4Var) ? 4 : 2) | i2 | (b33Var.i(f13Var) ? 32 : 16);
        if (b33Var.S(i4 & 1, (i4 & 19) != 18)) {
            il5 il5Var = il5.b;
            ll5 ll5VarF = l68.f(il5Var, 1.0f);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarF);
            ff1.l.getClass();
            b33Var.e0();
            boolean z2 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z2) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            sp8.a(i4 & 112, b33Var, f13Var, null, un9.i(R.string.library_title, b33Var));
            ll5 ll5VarH0 = rr5.h0(st3.G(l68.f(il5Var, 1.0f), st3.E(b33Var), true, false), 20.0f, 0.0f, 2);
            el7 el7VarA = cl7.a(new ys(22.0f, true, new qi0((byte) 6)), t.s0, b33Var, 6);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarH0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, el7VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            b33Var.b0(269772682);
            dg2 dg2Var = dd4.l0;
            dg2Var.getClass();
            u1 u1Var = new u1(dg2Var, (byte) 0);
            while (u1Var.hasNext()) {
                dd4 dd4Var = (dd4) u1Var.next();
                int iOrdinal = dd4Var.ordinal();
                byte b2 = 3;
                if (iOrdinal == 0) {
                    i3 = R.string.library_tab_all;
                } else if (iOrdinal == 1) {
                    i3 = R.string.library_tab_playlists;
                } else if (iOrdinal == 2) {
                    i3 = R.string.library_tab_songs;
                } else if (iOrdinal == 3) {
                    i3 = R.string.library_tab_albums;
                } else if (iOrdinal == 4) {
                    i3 = R.string.library_tab_artists;
                } else {
                    if (iOrdinal != 5) {
                        k91.d();
                        return;
                    }
                    i3 = R.string.library_tab_podcasts;
                }
                String strI = un9.i(i3, b33Var);
                boolean z3 = dd4Var == ((dd4) ya4Var.X);
                boolean zE = ((i4 & 14) == 4) | b33Var.e(dd4Var.ordinal());
                Object objP = b33Var.P();
                if (zE || objP == kf1.a) {
                    objP = new ra4(ya4Var, dd4Var, b2);
                    b33Var.k0(objP);
                }
                o42.G(strI, z3, (f13) objP, b33Var, 0);
            }
            u06.w(b33Var, false, true, true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new cy1(ya4Var, f13Var, i2, (byte) 24);
        }
    }

    public static String p0(List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            byte[] bArr = (byte[]) list.get(i2);
            int length = bArr.length;
            if (length > 3) {
                boolean[] zArr = new boolean[3];
                cm3 cm3VarJ = fm3.j();
                int i3 = 0;
                while (i3 < bArr.length) {
                    int iI0 = i0(bArr, i3, bArr.length, zArr);
                    if (iI0 != bArr.length) {
                        cm3VarJ.c(Integer.valueOf(iI0));
                    }
                    i3 = iI0 + 3;
                }
                jd7 jd7VarF = cm3VarJ.f();
                for (int i4 = 0; i4 < jd7VarF.h0; i4++) {
                    if (((Integer) jd7VarF.get(i4)).intValue() + 3 < length) {
                        j86 j86Var = new j86(bArr, ((Integer) jd7VarF.get(i4)).intValue() + 3, length);
                        t3 t3VarA0 = A0(j86Var);
                        if (t3VarA0.a == 33 && t3VarA0.b == 0) {
                            j86Var.j(4);
                            int iE = j86Var.e(3);
                            j86Var.i();
                            cs5 cs5VarB0 = B0(j86Var, true, iE, null);
                            return a71.a(cs5VarB0.a, cs5VarB0.c, cs5VarB0.d, cs5VarB0.f, cs5VarB0.b, cs5VarB0.e);
                        }
                    }
                }
            }
        }
        return null;
    }

    public static final void q(final wp7 wp7Var, lf1 lf1Var, int i2) {
        wp7 wp7Var2;
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-460147876);
        byte b2 = 2;
        int i3 = i2 | (b33Var2.i(wp7Var) ? 4 : 2);
        if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
            bq bqVar = wp7Var.a;
            zf2 zf2Var = wp7Var.g;
            boolean zI = b33Var2.i(bqVar);
            Object objP = b33Var2.P();
            byte b3 = 3;
            Object obj = kf1.a;
            if (zI || objP == obj) {
                objP = new t40(bqVar, b3);
                b33Var2.k0(objP);
            }
            final fh4 fh4Var = (fh4) zf2Var.a((h13) objP, "library");
            Object objP2 = b33Var2.P();
            if (objP2 == obj) {
                dd4 dd4Var = n62.a;
                if (dd4Var == null) {
                    dd4Var = (dd4) bqVar.e.T0(ce4.a);
                    n62.a = dd4Var;
                }
                objP2 = n62.N(dd4Var);
                b33Var2.k0(objP2);
            }
            final zq5 zq5Var = (zq5) objP2;
            Object objP3 = b33Var2.P();
            if (objP3 == obj) {
                objP3 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP3);
            }
            final zq5 zq5Var2 = (zq5) objP3;
            final float fD0 = ((r02) b33Var2.k(jg1.i)).D0(56.0f);
            boolean zI2 = b33Var2.i(bqVar);
            Object objP4 = b33Var2.P();
            ek1 ek1Var = null;
            if (zI2 || objP4 == obj) {
                objP4 = new wd3(bqVar, ek1Var, b3);
                b33Var2.k0(objP4);
            }
            mj7.W(b33Var2, (v13) objP4, dj9.a);
            dd4 dd4Var2 = (dd4) zq5Var.getValue();
            boolean zI3 = b33Var2.i(fh4Var);
            Object objP5 = b33Var2.P();
            if (zI3 || objP5 == obj) {
                objP5 = new kh1(fh4Var, zq5Var, ek1Var, (byte) 24);
                b33Var2.k0(objP5);
            }
            mj7.W(b33Var2, (v13) objP5, dd4Var2);
            boolean zI4 = b33Var2.i(fh4Var);
            Object objP6 = b33Var2.P();
            if (zI4 || objP6 == obj) {
                objP6 = new ra4(fh4Var, zq5Var, (byte) 5);
                b33Var2.k0(objP6);
            }
            final f13 f13Var = (f13) objP6;
            dd4 dd4Var3 = (dd4) zq5Var.getValue();
            boolean zI5 = b33Var2.i(fh4Var);
            Object objP7 = b33Var2.P();
            if (zI5 || objP7 == obj) {
                objP7 = new ac4(fh4Var, zq5Var, b2);
                b33Var2.k0(objP7);
            }
            h13 h13Var = (h13) objP7;
            dd4Var3.getClass();
            h13Var.getClass();
            final ya4 ya4Var = new ya4();
            ya4Var.X = dd4Var3;
            ya4Var.Y = h13Var;
            final q64 q64VarT = sp8.t(b33Var2);
            th6 th6Var = wp7Var.b;
            v13 v13Var = new v13() { // from class: gf4
                @Override // defpackage.v13
                public final Object l(Object obj2, Object obj3) {
                    lf1 lf1Var2 = (lf1) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    b33 b33Var3 = (b33) lf1Var2;
                    if (b33Var3.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                        mp2 mp2Var = l68.c;
                        nb0 nb0Var = t.j0;
                        b85 b85VarC = de0.c(nb0Var, false);
                        int iHashCode = Long.hashCode(b33Var3.U);
                        sb6 sb6VarM = b33Var3.m();
                        ll5 ll5VarB = bi1.B(b33Var3, mp2Var);
                        ff1.l.getClass();
                        b33Var3.e0();
                        boolean z2 = b33Var3.T;
                        do3 do3Var = p74.W0;
                        if (z2) {
                            b33Var3.l(do3Var);
                        } else {
                            b33Var3.n0();
                        }
                        ne1 ne1Var = t.O0;
                        nl8.B(b33Var3, ne1Var, b85VarC);
                        ne1 ne1Var2 = t.N0;
                        nl8.B(b33Var3, ne1Var2, sb6VarM);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        ne1 ne1Var3 = t.P0;
                        nl8.B(b33Var3, ne1Var3, numValueOf);
                        nl8.y(b33Var3);
                        ne1 ne1Var4 = t.M0;
                        nl8.B(b33Var3, ne1Var4, ll5VarB);
                        q64 q64Var = q64VarT;
                        ll5 ll5VarG = il5.b;
                        if (q64Var != null) {
                            ll5VarG = yd5.G(ll5VarG, q64Var);
                        }
                        ll5 ll5VarC = mp2Var.c(ll5VarG);
                        b85 b85VarC2 = de0.c(nb0Var, false);
                        int iHashCode2 = Long.hashCode(b33Var3.U);
                        sb6 sb6VarM2 = b33Var3.m();
                        ll5 ll5VarB2 = bi1.B(b33Var3, ll5VarC);
                        b33Var3.e0();
                        if (b33Var3.T) {
                            b33Var3.l(do3Var);
                        } else {
                            b33Var3.n0();
                        }
                        nl8.B(b33Var3, ne1Var, b85VarC2);
                        nl8.B(b33Var3, ne1Var2, sb6VarM2);
                        fo0.t(iHashCode2, b33Var3, ne1Var3, b33Var3);
                        nl8.B(b33Var3, ne1Var4, ll5VarB2);
                        zq5 zq5Var3 = zq5Var;
                        int iOrdinal = ((dd4) zq5Var3.getValue()).ordinal();
                        byte b4 = 5;
                        wp7 wp7Var3 = wp7Var;
                        fh4 fh4Var2 = fh4Var;
                        ya4 ya4Var2 = ya4Var;
                        if (iOrdinal == 0) {
                            b33Var3.b0(398859449);
                            oz.c(wp7Var3, fh4Var2, ya4Var2, b33Var3, 72);
                            b33Var3.q(false);
                        } else if (iOrdinal == 1) {
                            b33Var3.b0(398861599);
                            oz.w(wp7Var3, fh4Var2, ya4Var2, b33Var3, 72);
                            b33Var3.q(false);
                        } else if (iOrdinal == 2) {
                            b33Var3.b0(398863803);
                            oz.D(wp7Var3, fh4Var2, ya4Var2, b33Var3, 72);
                            b33Var3.q(false);
                        } else if (iOrdinal == 3) {
                            b33Var3.b0(398865916);
                            oz.b(wp7Var3, fh4Var2, ya4Var2, b33Var3, 72);
                            b33Var3.q(false);
                        } else if (iOrdinal == 4) {
                            b33Var3.b0(398868093);
                            oz.g(wp7Var3, fh4Var2, ya4Var2, b33Var3, 72);
                            b33Var3.q(false);
                        } else {
                            if (iOrdinal != 5) {
                                throw yf9.c(b33Var3, 398858355, false);
                            }
                            b33Var3.b0(398870334);
                            oz.z(wp7Var3, fh4Var2, ya4Var2, b33Var3, 72);
                            b33Var3.q(false);
                        }
                        b33Var3.q(true);
                        String strI = un9.i(R.string.library_title, b33Var3);
                        f13 f13Var2 = f13Var;
                        boolean zG = b33Var3.g(f13Var2);
                        float f2 = fD0;
                        boolean zD = zG | b33Var3.d(f2);
                        Object objP8 = b33Var3.P();
                        zh0 zh0Var = kf1.a;
                        if (zD || objP8 == zh0Var) {
                            objP8 = new dw(f13Var2, f2, (byte) 2);
                            b33Var3.k0(objP8);
                        }
                        f13 f13Var3 = (f13) objP8;
                        boolean zG2 = b33Var3.g(f13Var2);
                        Object objP9 = b33Var3.P();
                        if (zG2 || objP9 == zh0Var) {
                            objP9 = new u50(f13Var2, (byte) 4);
                            b33Var3.k0(objP9);
                        }
                        sp8.f(strI, f13Var3, (f13) objP9, q64Var, b33Var3, 6);
                        if (((dd4) zq5Var3.getValue()) == dd4.X || ((dd4) zq5Var3.getValue()) == dd4.Y) {
                            b33Var3.b0(1489397439);
                            gf8.h(pe0.a, true, wp7Var3.h.a(), null, rw.Y(1929709272, new o71(zq5Var2, b4), b33Var3), b33Var3, 24630, 4);
                            b33Var3 = b33Var3;
                            b33Var3.q(false);
                        } else {
                            b33Var3.b0(1489714569);
                            b33Var3.q(false);
                        }
                        b33Var3.q(true);
                    } else {
                        b33Var3.V();
                    }
                    return dj9.a;
                }
            };
            wp7Var2 = wp7Var;
            bl7.a(bqVar, th6Var, rw.Y(136060083, v13Var, b33Var2), b33Var2, 456);
            if (((Boolean) zq5Var2.getValue()).booleanValue()) {
                b33Var2.b0(1273246475);
                Object objP8 = b33Var2.P();
                if (objP8 == obj) {
                    objP8 = new ay3(zq5Var2, (byte) 13);
                    b33Var2.k0(objP8);
                }
                f13 f13Var2 = (f13) objP8;
                boolean z2 = (i3 & 14) == 4 || b33Var2.i(wp7Var2);
                Object objP9 = b33Var2.P();
                if (z2 || objP9 == obj) {
                    objP9 = new hw(wp7Var2, (byte) 3);
                    b33Var2.k0(objP9);
                }
                b33Var = b33Var2;
                v62.e(bqVar, null, false, f13Var2, (h13) objP9, b33Var, 3080, 6);
                b33Var.q(false);
            } else {
                b33Var = b33Var2;
                b33Var.b0(1273395430);
                b33Var.q(false);
            }
        } else {
            wp7Var2 = wp7Var;
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new h(wp7Var2, i2, (byte) 22);
        }
    }

    public static String q0(jx2 jx2Var) {
        String str = jx2Var.o;
        String str2 = jx2Var.k;
        if (Objects.equals(str, "video/dolby-vision") && str2 != null) {
            if (str2.startsWith("dva1") || str2.startsWith("dvav")) {
                return "video/avc";
            }
            if (str2.startsWith("dvh1") || str2.startsWith("dvhe")) {
                return "video/hevc";
            }
        }
        return jx2Var.o;
    }

    public static final void r(ll5 ll5Var, lf1 lf1Var, int i2) {
        ll5 ll5Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(2039306497);
        int i3 = (b33Var.e(R.raw.dev_banner) ? 4 : 2) | i2;
        byte b2 = 0;
        byte b3 = 1;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) b33Var.k(ch.b);
            ei4 ei4VarG = ((bi4) b33Var.k(mv4.a)).g();
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new MediaPlayer[1];
                b33Var.k0(objP);
            }
            MediaPlayer[] mediaPlayerArr = (MediaPlayer[]) objP;
            boolean zI = b33Var.i(mediaPlayerArr) | b33Var.i(ei4VarG);
            Object objP2 = b33Var.P();
            if (zI || objP2 == zh0Var) {
                objP2 = new y(ei4VarG, mediaPlayerArr, b2);
                b33Var.k0(objP2);
            }
            mj7.R(ei4VarG, (h13) objP2, b33Var);
            boolean zI2 = ((i3 & 14) == 4) | b33Var.i(context) | b33Var.i(mediaPlayerArr);
            Object objP3 = b33Var.P();
            if (zI2 || objP3 == zh0Var) {
                objP3 = new y(context, mediaPlayerArr, b3);
                b33Var.k0(objP3);
            }
            ll5Var2 = ll5Var;
            yd5.a((h13) objP3, ll5Var2, null, b33Var, 48, 4);
        } else {
            ll5Var2 = ll5Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new z(ll5Var2, i2, b2);
        }
    }

    public static boolean r0(byte[] bArr, int i2, jx2 jx2Var) {
        int i3;
        if (Objects.equals(jx2Var.o, "video/avc")) {
            byte b2 = bArr[4];
            if (((b2 & 96) >> 5) == 0 && ((i3 = b2 & 31) == 1 || i3 == 9 || i3 == 14)) {
                return false;
            }
        } else if (Objects.equals(jx2Var.o, "video/hevc")) {
            t3 t3VarA0 = A0(new j86(bArr, 4, i2 + 4));
            int i4 = t3VarA0.a;
            if (i4 == 35) {
                return false;
            }
            if (i4 <= 14 && i4 % 2 == 0 && t3VarA0.c == jx2Var.F - 1) {
                return false;
            }
        }
        return true;
    }

    public static final void s(bi4 bi4Var, h13 h13Var, f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1868327245);
        int i3 = (b33Var.i(bi4Var) ? 4 : 2) | i2 | (b33Var.i(h13Var) ? 32 : 16) | (b33Var.i(f13Var) ? 256 : 128);
        byte b2 = 0;
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            boolean zI = ((i3 & 112) == 32) | b33Var.i(bi4Var) | ((i3 & 896) == 256);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                objP = new s4(bi4Var, h13Var, f13Var, b2);
                b33Var.k0(objP);
            }
            mj7.R(bi4Var, (h13) objP, b33Var);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new t4((byte) 0, i2, (Object) bi4Var, (Object) h13Var, (Object) f13Var);
        }
    }

    public static final boolean s0(long j2, int i2, int i3) {
        int iJ = qi1.j(j2);
        if (i2 > qi1.h(j2) || iJ > i2) {
            return false;
        }
        return i3 <= qi1.g(j2) && qi1.i(j2) <= i3;
    }

    public static final void t(String str, lf1 lf1Var, int i2) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(860443245);
        int i3 = i2 | (b33Var2.g(str) ? 4 : 2);
        if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
            b33Var = b33Var2;
            z69.b(str, rr5.g0(l68.f(il5.b, 1.0f), 20.0f, 48.0f), ((k76) b33Var2.k(i89.a)).f, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var2.k(i89.b)).e, b33Var, (i3 & 14) | 48, 0, 130040);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new s01((byte) 10, i2, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object t0(Collection collection, ek1 ek1Var) {
        s70 s70Var;
        Iterator it;
        int i2;
        if (ek1Var instanceof s70) {
            s70Var = (s70) ek1Var;
            int i3 = s70Var.k0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                s70Var.k0 = i3 - Integer.MIN_VALUE;
            } else {
                s70Var = new s70(ek1Var);
            }
        }
        Object obj = s70Var.j0;
        int i4 = s70Var.k0;
        if (i4 == 0) {
            x32.R(obj);
            it = collection.iterator();
            i2 = 0;
        } else {
            if (i4 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = s70Var.i0;
            it = s70Var.h0;
            x32.R(obj);
        }
        while (it.hasNext()) {
            t14 t14Var = (t14) it.next();
            s70Var.h0 = it;
            s70Var.i0 = i2;
            s70Var.k0 = 1;
            Object objX0 = t14Var.x0(s70Var);
            jm1 jm1Var = jm1.X;
            if (objX0 == jm1Var) {
                return jm1Var;
            }
        }
        return dj9.a;
    }

    public static final void u(final wp7 wp7Var, final gk6 gk6Var, boolean z2, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-2037701821);
        final byte b2 = 2;
        int i3 = i2 | (b33Var.i(wp7Var) ? 4 : 2) | (b33Var.g(gk6Var) ? 32 : 16) | (b33Var.h(z2) ? 256 : 128);
        final byte b3 = 0;
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            int i4 = gk6Var.b;
            fk6 fk6Var = gk6Var.a;
            String strH = un9.h(R.plurals.library_n_songs, i4, new Object[]{Integer.valueOf(i4)}, b33Var);
            zh0 zh0Var = kf1.a;
            if (z2) {
                b33Var.b0(-107008627);
                String str = fk6Var.b;
                ce1 ce1VarY = rw.Y(-580667286, new x13() { // from class: ee4
                    @Override // defpackage.x13
                    public final Object d(Object obj, Object obj2, Object obj3) {
                        byte b4 = b3;
                        dj9 dj9Var = dj9.a;
                        gk6 gk6Var2 = gk6Var;
                        switch (b4) {
                            case 0:
                                ll5 ll5Var = (ll5) obj;
                                lf1 lf1Var2 = (lf1) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                ll5Var.getClass();
                                if ((iIntValue & 6) == 0) {
                                    iIntValue |= ((b33) lf1Var2).g(ll5Var) ? 4 : 2;
                                }
                                b33 b33Var2 = (b33) lf1Var2;
                                if (!b33Var2.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                                    b33Var2.V();
                                    break;
                                } else {
                                    oz.v(wp7Var, gk6Var2.a, ll5Var, 12.0f, b33Var2, 3080 | ((iIntValue << 6) & 896));
                                    break;
                                }
                            default:
                                ll5 ll5Var2 = (ll5) obj;
                                lf1 lf1Var3 = (lf1) obj2;
                                int iIntValue2 = ((Integer) obj3).intValue();
                                ll5Var2.getClass();
                                if ((iIntValue2 & 6) == 0) {
                                    iIntValue2 |= ((b33) lf1Var3).g(ll5Var2) ? 4 : 2;
                                }
                                b33 b33Var3 = (b33) lf1Var3;
                                if (!b33Var3.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                    b33Var3.V();
                                    break;
                                } else {
                                    oz.v(wp7Var, gk6Var2.a, ll5Var2, 8.0f, b33Var3, 3080 | ((iIntValue2 << 6) & 896));
                                    break;
                                }
                        }
                        return dj9Var;
                    }
                }, b33Var);
                boolean z3 = (i3 & 14) == 4 || b33Var.i(wp7Var);
                int i5 = i3 & 112;
                boolean z4 = z3 | (i5 == 32);
                Object objP = b33Var.P();
                if (z4 || objP == zh0Var) {
                    objP = new f13() { // from class: fe4
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b4 = b3;
                            dj9 dj9Var = dj9.a;
                            gk6 gk6Var2 = gk6Var;
                            wp7 wp7Var2 = wp7Var;
                            switch (b4) {
                                case 0:
                                    oz.y0(wp7Var2, gk6Var2);
                                    break;
                                default:
                                    oz.y0(wp7Var2, gk6Var2);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    b33Var.k0(objP);
                }
                f13 f13Var = (f13) objP;
                b = i5 != 32 ? (byte) 0 : (byte) 1;
                Object objP2 = b33Var.P();
                if (b != 0 || objP2 == zh0Var) {
                    objP2 = new f13() { // from class: ge4
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b4 = b3;
                            gk6 gk6Var2 = gk6Var;
                            switch (b4) {
                                case 0:
                                    nj6 nj6VarG0 = oz.G0(gk6Var2.a);
                                    u02.G0 = new g76(nj6VarG0, new bh5(null, null, null, false, null, 63));
                                    b14.c(nj6VarG0);
                                    break;
                                case 1:
                                    nj6 nj6VarG02 = oz.G0(gk6Var2.a);
                                    u02.G0 = new g76(nj6VarG02, new bh5(null, null, null, false, null, 63));
                                    b14.c(nj6VarG02);
                                    break;
                                default:
                                    nj6 nj6VarG03 = oz.G0(gk6Var2.a);
                                    u02.G0 = new g76(nj6VarG03, new bh5(null, null, null, false, null, 63));
                                    b14.c(nj6VarG03);
                                    break;
                            }
                            return dj9.a;
                        }
                    };
                    b33Var.k0(objP2);
                }
                o42.o(str, strH, ce1VarY, null, null, null, f13Var, (f13) objP2, b33Var, 384, 120);
                b33Var.q(false);
            } else {
                b33Var.b0(-106824673);
                String str2 = fk6Var.b;
                ce1 ce1VarY2 = rw.Y(-571737414, new x13() { // from class: ee4
                    @Override // defpackage.x13
                    public final Object d(Object obj, Object obj2, Object obj3) {
                        byte b4 = b;
                        dj9 dj9Var = dj9.a;
                        gk6 gk6Var2 = gk6Var;
                        switch (b4) {
                            case 0:
                                ll5 ll5Var = (ll5) obj;
                                lf1 lf1Var2 = (lf1) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                ll5Var.getClass();
                                if ((iIntValue & 6) == 0) {
                                    iIntValue |= ((b33) lf1Var2).g(ll5Var) ? 4 : 2;
                                }
                                b33 b33Var2 = (b33) lf1Var2;
                                if (!b33Var2.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                                    b33Var2.V();
                                    break;
                                } else {
                                    oz.v(wp7Var, gk6Var2.a, ll5Var, 12.0f, b33Var2, 3080 | ((iIntValue << 6) & 896));
                                    break;
                                }
                            default:
                                ll5 ll5Var2 = (ll5) obj;
                                lf1 lf1Var3 = (lf1) obj2;
                                int iIntValue2 = ((Integer) obj3).intValue();
                                ll5Var2.getClass();
                                if ((iIntValue2 & 6) == 0) {
                                    iIntValue2 |= ((b33) lf1Var3).g(ll5Var2) ? 4 : 2;
                                }
                                b33 b33Var3 = (b33) lf1Var3;
                                if (!b33Var3.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                    b33Var3.V();
                                    break;
                                } else {
                                    oz.v(wp7Var, gk6Var2.a, ll5Var2, 8.0f, b33Var3, 3080 | ((iIntValue2 << 6) & 896));
                                    break;
                                }
                        }
                        return dj9Var;
                    }
                }, b33Var);
                boolean z5 = (i3 & 14) == 4 || b33Var.i(wp7Var);
                int i6 = i3 & 112;
                boolean z6 = z5 | (i6 == 32);
                Object objP3 = b33Var.P();
                if (z6 || objP3 == zh0Var) {
                    objP3 = new f13() { // from class: fe4
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b4 = b;
                            dj9 dj9Var = dj9.a;
                            gk6 gk6Var2 = gk6Var;
                            wp7 wp7Var2 = wp7Var;
                            switch (b4) {
                                case 0:
                                    oz.y0(wp7Var2, gk6Var2);
                                    break;
                                default:
                                    oz.y0(wp7Var2, gk6Var2);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    b33Var.k0(objP3);
                }
                f13 f13Var2 = (f13) objP3;
                boolean z7 = i6 == 32;
                Object objP4 = b33Var.P();
                if (z7 || objP4 == zh0Var) {
                    objP4 = new f13() { // from class: ge4
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b4 = b;
                            gk6 gk6Var2 = gk6Var;
                            switch (b4) {
                                case 0:
                                    nj6 nj6VarG0 = oz.G0(gk6Var2.a);
                                    u02.G0 = new g76(nj6VarG0, new bh5(null, null, null, false, null, 63));
                                    b14.c(nj6VarG0);
                                    break;
                                case 1:
                                    nj6 nj6VarG02 = oz.G0(gk6Var2.a);
                                    u02.G0 = new g76(nj6VarG02, new bh5(null, null, null, false, null, 63));
                                    b14.c(nj6VarG02);
                                    break;
                                default:
                                    nj6 nj6VarG03 = oz.G0(gk6Var2.a);
                                    u02.G0 = new g76(nj6VarG03, new bh5(null, null, null, false, null, 63));
                                    b14.c(nj6VarG03);
                                    break;
                            }
                            return dj9.a;
                        }
                    };
                    b33Var.k0(objP4);
                }
                f13 f13Var3 = (f13) objP4;
                b = i6 != 32 ? (byte) 0 : (byte) 1;
                Object objP5 = b33Var.P();
                if (b != 0 || objP5 == zh0Var) {
                    objP5 = new f13() { // from class: ge4
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b4 = b2;
                            gk6 gk6Var2 = gk6Var;
                            switch (b4) {
                                case 0:
                                    nj6 nj6VarG0 = oz.G0(gk6Var2.a);
                                    u02.G0 = new g76(nj6VarG0, new bh5(null, null, null, false, null, 63));
                                    b14.c(nj6VarG0);
                                    break;
                                case 1:
                                    nj6 nj6VarG02 = oz.G0(gk6Var2.a);
                                    u02.G0 = new g76(nj6VarG02, new bh5(null, null, null, false, null, 63));
                                    b14.c(nj6VarG02);
                                    break;
                                default:
                                    nj6 nj6VarG03 = oz.G0(gk6Var2.a);
                                    u02.G0 = new g76(nj6VarG03, new bh5(null, null, null, false, null, 63));
                                    b14.c(nj6VarG03);
                                    break;
                            }
                            return dj9.a;
                        }
                    };
                    b33Var.k0(objP5);
                }
                o42.r(str2, strH, ce1VarY2, null, null, false, false, f13Var2, f13Var3, (f13) objP5, b33Var, 384, 120);
                b33Var = b33Var;
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new je((Object) wp7Var, (Object) gk6Var, z2, i2, (byte) 5);
        }
    }

    public static final String u0(s09 s09Var, lf1 lf1Var) {
        List listA = s09Var.a();
        ArrayList arrayList = new ArrayList(j81.r0(listA, 10));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            String str = ((h19) it.next()).b;
            if (rp8.e0(str)) {
                str = "?";
            }
            arrayList.add(str);
        }
        String strI = un9.i(R.string.temu_names_two, lf1Var);
        String strI2 = un9.i(R.string.temu_names_more, lf1Var);
        b33 b33Var = (b33) lf1Var;
        boolean zG = b33Var.g(strI);
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (zG || objP == zh0Var) {
            objP = new s01(strI, (byte) 25);
            b33Var.k0(objP);
        }
        v13 v13Var = (v13) objP;
        boolean zG2 = b33Var.g(strI2);
        Object objP2 = b33Var.P();
        if (zG2 || objP2 == zh0Var) {
            objP2 = new gc1(strI2, (byte) 9);
            b33Var.k0(objP2);
        }
        x13 x13Var = (x13) objP2;
        v13Var.getClass();
        x13Var.getClass();
        int size = arrayList.size();
        return size != 0 ? size != 1 ? size != 2 ? (String) x13Var.d(arrayList.get(0), arrayList.get(1), Integer.valueOf(arrayList.size() - 2)) : (String) v13Var.l(arrayList.get(0), arrayList.get(1)) : (String) arrayList.get(0) : "";
    }

    public static final void v(wp7 wp7Var, fk6 fk6Var, ll5 ll5Var, float f2, lf1 lf1Var, int i2) {
        int i3;
        ll5 ll5Var2;
        float f3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1231558326);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? b33Var.g(wp7Var) : b33Var.i(wp7Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? b33Var.g(fk6Var) : b33Var.i(fk6Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.g(ll5Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var.d(f2) ? 2048 : 1024;
        }
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            String str = fk6Var.d;
            String str2 = fk6Var.a;
            if (str != null) {
                b33Var.b0(1743597135);
                ll5Var2 = ll5Var;
                o42.g(fk6Var.d, ll5Var2, hk7.b(f2), fk6Var.a, false, b33Var, (i3 >> 3) & 112, 16);
                b33Var.q(false);
                f3 = f2;
            } else {
                b33Var.b0(1743699125);
                boolean zG = b33Var.g(str2);
                Object objP = b33Var.P();
                if (zG || objP == kf1.a) {
                    objP = wp7Var.a.a().w().c(str2);
                    b33Var.k0(objP);
                }
                ll5Var2 = ll5Var;
                o42.v((List) m52.m((js2) objP, ge2.X, b33Var, 48, 6).getValue(), ll5Var2, hk7.b(f2), fk6Var.a, null, f2, b33Var, ((i3 >> 3) & 112) | ((i3 << 6) & 458752), 16);
                f3 = f2;
                b33Var = b33Var;
                b33Var.q(false);
            }
        } else {
            ll5Var2 = ll5Var;
            f3 = f2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ue4(wp7Var, fk6Var, ll5Var2, f3, i2);
        }
    }

    public static int v0(jx2 jx2Var) {
        String strQ0 = q0(jx2Var);
        if (Objects.equals(strQ0, "video/avc")) {
            return 1;
        }
        return (Objects.equals(strQ0, "video/hevc") || Objects.equals(strQ0, "video/vvc")) ? 2 : 0;
    }

    public static final void w(wp7 wp7Var, fh4 fh4Var, ya4 ya4Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        int i3;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1359781436);
        int i4 = i2 | (b33Var2.i(wp7Var) ? 4 : 2) | (b33Var2.i(fh4Var) ? 32 : 16) | (b33Var2.g(ya4Var) ? 256 : 128);
        if (b33Var2.S(i4 & 1, (i4 & 147) != 146)) {
            aj0 aj0Var = wp7Var.a.e;
            zq5 zq5VarN = m52.n(fh4Var.j, b33Var2);
            pj8 pj8VarV1 = aj0Var.v1(ce4.e, b33Var2, 0);
            pj8 pj8VarV12 = aj0Var.v1(ce4.f, b33Var2, 0);
            pj8 pj8VarV13 = aj0Var.v1(ce4.g, b33Var2, 0);
            G("playlists", b33Var2, 6);
            fg4 fg4Var = (fg4) zq5VarN.getValue();
            int size = fg4Var != null ? fg4Var.a.size() : 0;
            k94 k94VarA = fh4Var.a(dd4.Y);
            boolean zBooleanValue = ((Boolean) pj8VarV13.getValue()).booleanValue();
            int i5 = i4 & 14;
            boolean zE = ((i4 & 112) == 32 || b33Var2.i(fh4Var)) | b33Var2.e(size) | b33Var2.g(pj8VarV1) | b33Var2.g(pj8VarV12) | b33Var2.i(aj0Var) | b33Var2.g(pj8VarV13) | b33Var2.i(fg4Var) | (i5 == 4 || b33Var2.i(wp7Var));
            Object objP = b33Var2.P();
            if (zE || objP == kf1.a) {
                i3 = i5;
                Object ne4Var = new ne4(fg4Var, size, fh4Var, aj0Var, pj8VarV12, pj8VarV13, pj8VarV1, wp7Var);
                b33Var2.k0(ne4Var);
                objP = ne4Var;
            } else {
                i3 = i5;
            }
            b33Var = b33Var2;
            o(wp7Var, k94VarA, zBooleanValue, ya4Var, true, null, (h13) objP, b33Var, 24584 | i3 | ((i4 << 3) & 7168), 32);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new re4(wp7Var, fh4Var, ya4Var, i2, (byte) 0);
        }
    }

    public static final void w0(wp7 wp7Var, String str) {
        Object ik7Var;
        l0 l0Var = wp7Var.e;
        if (str == null || !zp8.N(str, "local:", false)) {
            ik7Var = new ik7(str);
        } else {
            Map mapSingletonMap = Collections.singletonMap("id", str);
            mapSingletonMap.getClass();
            ik7Var = new kk7("local_album", mapSingletonMap);
        }
        l0Var.b(ik7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v7 */
    public static final void x(final String str, final String str2, final String str3, final float f2, final f13 f13Var, f13 f13Var2, lf1 lf1Var, final int i2, final int i3) {
        f13 f13Var3;
        int i4;
        f13 f13Var4;
        b33 b33Var;
        ne1 ne1Var;
        float f3;
        ?? r12;
        f13 f13Var5;
        rb2 rb2Var;
        il5 il5Var;
        b33 b33Var2;
        f13 f13Var6;
        b33 b33Var3;
        b33 b33Var4 = (b33) lf1Var;
        b33Var4.c0(2017970170);
        int i5 = (b33Var4.g(str) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i5 |= b33Var4.g(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= b33Var4.g(str3) ? 256 : 128;
        }
        int i6 = i5 | (b33Var4.i(f13Var) ? 16384 : 8192);
        int i7 = i3 & 32;
        if (i7 != 0) {
            i4 = i6 | 196608;
            f13Var3 = f13Var2;
        } else {
            f13Var3 = f13Var2;
            i4 = i6 | (b33Var4.i(f13Var3) ? 131072 : 65536);
        }
        int i8 = i4;
        if (b33Var4.S(i8 & 1, (i8 & 74899) != 74898)) {
            f13 f13Var7 = i7 != 0 ? null : f13Var3;
            Object objP = b33Var4.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var4);
            }
            aq5 aq5Var = (aq5) objP;
            il5 il5Var2 = il5.b;
            ll5 ll5VarI0 = rr5.i0(t32.P(l68.f(il5Var2, 1.0f), aq5Var, Float.valueOf(0.985f), false, f13Var7, f13Var, b33Var4, (i8 & 458752) | 438 | ((i8 << 6) & 3670016), 12), 20.0f, f2, f13Var7 != null ? 6.0f : 20.0f, f2);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var4, 48);
            int iHashCode = Long.hashCode(b33Var4.U);
            sb6 sb6VarM = b33Var4.m();
            ll5 ll5VarB = bi1.B(b33Var4, ll5VarI0);
            ff1.l.getClass();
            b33Var4.e0();
            boolean z2 = b33Var4.T;
            do3 do3Var = p74.W0;
            if (z2) {
                b33Var4.l(do3Var);
            } else {
                b33Var4.n0();
            }
            ne1 ne1Var2 = t.O0;
            nl8.B(b33Var4, ne1Var2, el7VarA);
            ne1 ne1Var3 = t.N0;
            nl8.B(b33Var4, ne1Var3, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var4 = t.P0;
            nl8.B(b33Var4, ne1Var4, numValueOf);
            nl8.y(b33Var4);
            ne1 ne1Var5 = t.M0;
            nl8.B(b33Var4, ne1Var5, ll5VarB);
            ll5 ll5VarB2 = rr5.B(l68.m(il5Var2, 56.0f), hk7.b(12.0f));
            rb2 rb2Var2 = i89.a;
            ll5 ll5VarH = bi1.h(ll5VarB2, ((k76) b33Var4.k(rb2Var2)).c, z);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode2 = Long.hashCode(b33Var4.U);
            sb6 sb6VarM2 = b33Var4.m();
            ll5 ll5VarB3 = bi1.B(b33Var4, ll5VarH);
            b33Var4.e0();
            if (b33Var4.T) {
                b33Var4.l(do3Var);
            } else {
                b33Var4.n0();
            }
            nl8.B(b33Var4, ne1Var2, b85VarC);
            nl8.B(b33Var4, ne1Var3, sb6VarM2);
            fo0.t(iHashCode2, b33Var4, ne1Var4, b33Var4);
            nl8.B(b33Var4, ne1Var5, ll5VarB3);
            if (str3 != null) {
                b33Var4.b0(2031268812);
                ne1Var = ne1Var5;
                f3 = 12.0f;
                r12 = 0;
                f13Var5 = f13Var7;
                rb2Var = rb2Var2;
                b33 b33Var5 = b33Var4;
                il5Var = il5Var2;
                o42.g(str3, pe0.a.b(), hk7.b(12.0f), null, false, b33Var5, (i8 >> 6) & 14, 24);
                b33Var2 = b33Var5;
            } else {
                ne1Var = ne1Var5;
                f3 = 12.0f;
                r12 = 0;
                b33 b33Var6 = b33Var4;
                f13Var5 = f13Var7;
                rb2Var = rb2Var2;
                il5Var = il5Var2;
                b33Var6.b0(-1455097743);
                hl3 hl3Var = tq1.n;
                e86 e86Var = di3.a;
                fi3.a(wl1.f(hl3Var, "queue"), null, l68.m(il5Var, 28.0f), ((k76) b33Var6.k(rb2Var)).f, b33Var6, 432, 0);
                b33Var2 = b33Var6;
            }
            b33Var2.q(r12);
            b33Var2.q(true);
            d6.j(b33Var2, l68.o(il5Var, f3));
            e84 e84Var = new e84(1.0f, true);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, r12);
            int iHashCode3 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM3 = b33Var2.m();
            ll5 ll5VarB4 = bi1.B(b33Var2, e84Var);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var2, ka1VarA);
            nl8.B(b33Var2, ne1Var3, sb6VarM3);
            fo0.t(iHashCode3, b33Var2, ne1Var4, b33Var2);
            nl8.B(b33Var2, ne1Var, ll5VarB4);
            rb2 rb2Var3 = i89.b;
            boolean z3 = r12;
            f13 f13Var8 = f13Var5;
            z69.b(str, null, ((k76) b33Var2.k(rb2Var)).e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var2.k(rb2Var3)).d, b33Var2, i8 & 14, 24960, 110586);
            if (str2 == null || str2.length() == 0) {
                f13Var6 = f13Var8;
                b33Var2.b0(-461441650);
                b33Var3 = b33Var2;
            } else {
                b33Var2.b0(-461576190);
                b33 b33Var7 = b33Var2;
                f13Var6 = f13Var8;
                z69.b(str2, null, ((k76) b33Var2.k(rb2Var)).f, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var2.k(rb2Var3)).e, b33Var7, (i8 >> 3) & 14, 24960, 110586);
                b33Var3 = b33Var7;
                z3 = false;
            }
            b33Var3.q(z3);
            b33Var3.q(true);
            f13Var4 = f13Var6;
            if (f13Var4 != null) {
                b33Var3.b0(-872759949);
                gf8.s((i8 >> 15) & 14, b33Var3, f13Var4, z3);
            } else {
                b33Var3.b0(-1285734460);
            }
            b33Var3.q(z3);
            b33Var3.q(true);
            b33Var = b33Var3;
        } else {
            b33Var4.V();
            f13Var4 = f13Var3;
            b33Var = b33Var4;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final f13 f13Var9 = f13Var4;
            zb7VarU.d = new v13() { // from class: ve4
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    oz.x(str, str2, str3, f2, f13Var, f13Var9, (lf1) obj, o42.t0(i2 | 1), i3);
                    return dj9.a;
                }
            };
        }
    }

    public static final void x0(wp7 wp7Var, String str) {
        Object jk7Var;
        l0 l0Var = wp7Var.e;
        if (str == null || !zp8.N(str, "local:", false)) {
            jk7Var = new jk7(str);
        } else {
            Map mapSingletonMap = Collections.singletonMap("id", str);
            mapSingletonMap.getClass();
            jk7Var = new kk7("local_artist", mapSingletonMap);
        }
        l0Var.b(jk7Var);
    }

    public static final void y(wp7 wp7Var, wm6 wm6Var, f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        String str = wm6Var.a;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(702070076);
        int i3 = (b33Var2.i(wp7Var) ? 4 : 2) | i2 | (b33Var2.g(wm6Var) ? 32 : 16);
        if (b33Var2.S(i3 & 1, (i3 & 147) != 146)) {
            bq bqVar = wp7Var.a;
            Context context = (Context) b33Var2.k(ch.b);
            boolean zG = b33Var2.g(str);
            Object objP = b33Var2.P();
            if (zG || objP == kf1.a) {
                bqVar.getClass();
                str.getClass();
                md6 md6VarV = bqVar.a().v();
                String strConcat = "playlist:".concat(str);
                md6VarV.getClass();
                objP = t32.r(md6VarV.a, new String[]{"speed_dial_pin"}, new y05(strConcat, (byte) 23));
                b33Var2.k0(objP);
            }
            zq5 zq5VarM = m52.m((js2) objP, Boolean.FALSE, b33Var2, 48, 6);
            ce1 ce1VarY = rw.Y(-1015416120, new w0(wm6Var, (byte) 21), b33Var2);
            ce1 ce1VarY2 = rw.Y(-141022887, new ie4(bqVar, wm6Var, context, f13Var, zq5VarM, (byte) 1), b33Var2);
            b33Var = b33Var2;
            kz7.q(f13Var, ce1VarY, ce1VarY2, b33Var, 438, 0);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new t4((byte) 23, i2, (Object) wp7Var, (Object) wm6Var, (Object) f13Var);
        }
    }

    public static final void y0(wp7 wp7Var, gk6 gk6Var) {
        kk7 kk7Var;
        l0 l0Var = wp7Var.e;
        fk6 fk6Var = gk6Var.a;
        int i2 = gk6Var.b;
        String str = fk6Var.e;
        if (fk6Var.f || i2 != 0 || str == null) {
            Map mapSingletonMap = Collections.singletonMap("id", fk6Var.a);
            mapSingletonMap.getClass();
            kk7Var = new kk7("playlist", mapSingletonMap);
        } else {
            Map mapSingletonMap2 = Collections.singletonMap("id", str);
            mapSingletonMap2.getClass();
            kk7Var = new kk7("online_playlist", mapSingletonMap2);
        }
        l0Var.b(kk7Var);
    }

    public static final void z(final wp7 wp7Var, fh4 fh4Var, final ya4 ya4Var, lf1 lf1Var, int i2) {
        wp7 wp7Var2;
        b33 b33Var;
        boolean z2;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(346861522);
        int i3 = i2 | (b33Var2.i(wp7Var) ? 4 : 2) | (b33Var2.i(fh4Var) ? 32 : 16) | (b33Var2.g(ya4Var) ? 256 : 128);
        if (b33Var2.S(i3 & 1, (i3 & 147) != 146)) {
            bq bqVar = wp7Var.a;
            final Context context = (Context) b33Var2.k(ch.b);
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = mj7.s0(b33Var2);
                b33Var2.k0(objP);
            }
            final im1 im1Var = (im1) objP;
            final aj0 aj0Var = bqVar.e;
            zq5 zq5VarN = m52.n(fh4Var.n, b33Var2);
            final pj8 pj8VarV1 = aj0Var.v1(ce4.s, b33Var2, 0);
            final pj8 pj8VarV12 = aj0Var.v1(ce4.h, b33Var2, 0);
            final pj8 pj8VarV13 = aj0Var.v1(ce4.i, b33Var2, 0);
            final pj8 pj8VarO0 = o42.o0(bqVar, b33Var2);
            Object objP2 = b33Var2.P();
            v2a v2aVar = null;
            if (objP2 == zh0Var) {
                objP2 = n62.N(null);
                b33Var2.k0(objP2);
            }
            final zq5 zq5Var = (zq5) objP2;
            Object objP3 = b33Var2.P();
            if (objP3 == zh0Var) {
                objP3 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP3);
            }
            zq5 zq5Var2 = (zq5) objP3;
            final String strI = un9.i(R.string.library_downloaded_episodes, b33Var2);
            final float fD0 = ((r02) b33Var2.k(jg1.i)).D0(56.0f);
            G("podcasts", b33Var2, 6);
            final gg4 gg4Var = (gg4) zq5VarN.getValue();
            v2a v2aVar2 = sd0.s;
            if (v2aVar2 != null && v2aVar2.d()) {
                v2aVar = v2aVar2;
            }
            final boolean z3 = v2aVar != null;
            final wb4 wb4Var = fh4Var.g;
            boolean zBooleanValue = ((Boolean) zq5Var2.getValue()).booleanValue();
            boolean zI = b33Var2.i(im1Var);
            Object objP4 = b33Var2.P();
            if (zI || objP4 == zh0Var) {
                objP4 = new ra4(im1Var, zq5Var2, (byte) 4);
                b33Var2.k0(objP4);
            }
            f13 f13Var = (f13) objP4;
            x13 x13Var = new x13() { // from class: ze4
                @Override // defpackage.x13
                public final Object d(Object obj, Object obj2, Object obj3) {
                    final wb4 wb4Var2;
                    lf1 lf1Var2 = (lf1) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((oe0) obj).getClass();
                    b33 b33Var3 = (b33) lf1Var2;
                    if (b33Var3.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                        float fY = sp8.y(b33Var3);
                        final wp7 wp7Var3 = wp7Var;
                        z46 z46VarJ = rr5.j(0.0f, fY, 0.0f, wp7Var3.h.a(), 5);
                        mp2 mp2Var = l68.c;
                        final ya4 ya4Var2 = ya4Var;
                        boolean zG = b33Var3.g(ya4Var2);
                        wb4 wb4Var3 = wb4Var;
                        boolean zG2 = zG | b33Var3.g(wb4Var3);
                        final float f2 = fD0;
                        boolean zD = zG2 | b33Var3.d(f2);
                        final pj8 pj8Var = pj8VarV1;
                        boolean zG3 = zD | b33Var3.g(pj8Var);
                        final aj0 aj0Var2 = aj0Var;
                        boolean zI2 = zG3 | b33Var3.i(aj0Var2);
                        final gg4 gg4Var2 = gg4Var;
                        boolean zI3 = zI2 | b33Var3.i(gg4Var2) | b33Var3.i(wp7Var3);
                        final boolean z4 = z3;
                        boolean zH = zI3 | b33Var3.h(z4);
                        final pj8 pj8Var2 = pj8VarV12;
                        boolean zG4 = zH | b33Var3.g(pj8Var2);
                        final pj8 pj8Var3 = pj8VarV13;
                        boolean zG5 = zG4 | b33Var3.g(pj8Var3);
                        final pj8 pj8Var4 = pj8VarO0;
                        boolean zG6 = zG5 | b33Var3.g(pj8Var4);
                        final Context context2 = context;
                        boolean zI4 = zG6 | b33Var3.i(context2);
                        final im1 im1Var2 = im1Var;
                        boolean zI5 = zI4 | b33Var3.i(im1Var2);
                        final String str = strI;
                        boolean zG7 = zI5 | b33Var3.g(str);
                        Object objP5 = b33Var3.P();
                        if (zG7 || objP5 == kf1.a) {
                            final zq5 zq5Var3 = zq5Var;
                            wb4Var2 = wb4Var3;
                            h13 h13Var = new h13() { // from class: ef4
                                @Override // defpackage.h13
                                public final Object b(Object obj4) {
                                    lb4 lb4Var = (lb4) obj4;
                                    lb4Var.getClass();
                                    byte b2 = 0;
                                    byte b3 = 2;
                                    lb4.b0(lb4Var, "head", new ce1(1462337465, true, new pe4(ya4Var2, wb4Var2, f2, b2)), 2);
                                    aj0 aj0Var3 = aj0Var2;
                                    pj8 pj8Var5 = pj8Var;
                                    lb4.b0(lb4Var, "chips", new ce1(1593568418, true, new qe4(aj0Var3, pj8Var5, b2)), 2);
                                    gg4 gg4Var3 = gg4Var2;
                                    dj9 dj9Var = dj9.a;
                                    if (gg4Var3 == null) {
                                        return dj9Var;
                                    }
                                    List list = gg4Var3.b;
                                    int iOrdinal = ((ym6) pj8Var5.getValue()).ordinal();
                                    byte b4 = 4;
                                    wp7 wp7Var4 = wp7Var3;
                                    if (iOrdinal == 0) {
                                        lb4.b0(lb4Var, "new", new ce1(-76261183, true, new k8(wp7Var4, b3)), 2);
                                        lb4.b0(lb4Var, "later", new ce1(876982314, true, new ge(gg4Var3, wp7Var4, z4, b4)), 2);
                                        List list2 = gg4Var3.a;
                                        lb4Var.c0(list2.size(), new z8(new ad4((byte) 27), list2, (byte) 27), new b9(list2, (byte) 17), new ce1(802480018, true, new lr6(list2, wp7Var4, zq5Var3, b3)));
                                        return dj9Var;
                                    }
                                    if (iOrdinal == 1) {
                                        lb4.b0(lb4Var, "count", new ce1(269020472, true, new yf0(gg4Var3, (byte) 11)), 2);
                                        if (list.isEmpty()) {
                                            lb4.b0(lb4Var, "nochannels", yd5.l, 2);
                                        }
                                        lb4Var.c0(list.size(), new z8(new ad4((byte) 28), list, (byte) 28), new b9(list, (byte) 18), new ce1(802480018, true, new c9((byte) 3, wp7Var4, list)));
                                        return dj9Var;
                                    }
                                    if (iOrdinal != 2) {
                                        k91.d();
                                        return null;
                                    }
                                    List list3 = gg4Var3.c;
                                    ArrayList arrayList = new ArrayList(j81.r0(list3, 10));
                                    Iterator it = list3.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(n72.d0((xb8) it.next()));
                                    }
                                    lb4.b0(lb4Var, "count", new ce1(917247929, true, new cw(aj0Var3, pj8Var3, list3, pj8Var2, (byte) 1)), 2);
                                    if (list3.isEmpty()) {
                                        lb4.b0(lb4Var, "noeps", yd5.m, 2);
                                    }
                                    o84 o84Var = new o84((byte) 4);
                                    lb4Var.c0(list3.size(), new z8(o84Var, list3, (byte) 29), new b9(list3, (byte) 19), new ce1(2039820996, true, new wf4(list3, wp7Var4, context2, im1Var2, arrayList, str, pj8Var4, (byte) 0)));
                                    return dj9Var;
                                }
                            };
                            b33Var3.k0(h13Var);
                            objP5 = h13Var;
                        } else {
                            wb4Var2 = wb4Var3;
                        }
                        e32.b(mp2Var, wb4Var2, z46VarJ, false, null, null, null, false, null, (h13) objP5, b33Var3, 6, 504);
                    } else {
                        b33Var3.V();
                    }
                    return dj9.a;
                }
            };
            wp7Var2 = wp7Var;
            b33Var = b33Var2;
            k02.g(zBooleanValue, f13Var, null, null, null, null, false, 0.0f, rw.Y(1593833774, x13Var, b33Var), b33Var, 100663296, 252);
            wm6 wm6Var = (wm6) zq5Var.getValue();
            if (wm6Var == null) {
                b33Var.b0(-334357674);
                z2 = false;
            } else {
                z2 = false;
                b33Var.b0(-334357673);
                Object objP5 = b33Var.P();
                if (objP5 == zh0Var) {
                    objP5 = new ay3(zq5Var, (byte) 12);
                    b33Var.k0(objP5);
                }
                y(wp7Var2, wm6Var, (f13) objP5, b33Var, (i3 & 14) | 392);
            }
            b33Var.q(z2);
        } else {
            wp7Var2 = wp7Var;
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new re4(wp7Var2, fh4Var, ya4Var, i2, (byte) 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long z0(int i2, String str) throws NumberFormatException {
        int iH0 = h0(0, i2, str, false);
        Matcher matcher = yk1.m.matcher(str);
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int iC0 = -1;
        int i6 = -1;
        int i7 = -1;
        while (iH0 < i2) {
            int iH02 = h0(iH0 + 1, i2, str, true);
            matcher.region(iH0, iH02);
            if (i4 == -1 && matcher.usePattern(yk1.m).matches()) {
                String strGroup = matcher.group(1);
                strGroup.getClass();
                i4 = Integer.parseInt(strGroup);
                String strGroup2 = matcher.group(2);
                strGroup2.getClass();
                i6 = Integer.parseInt(strGroup2);
                String strGroup3 = matcher.group(3);
                strGroup3.getClass();
                i7 = Integer.parseInt(strGroup3);
            } else if (i5 == -1 && matcher.usePattern(yk1.l).matches()) {
                String strGroup4 = matcher.group(1);
                strGroup4.getClass();
                i5 = Integer.parseInt(strGroup4);
            } else if (iC0 == -1) {
                Pattern pattern = yk1.k;
                if (matcher.usePattern(pattern).matches()) {
                    String strGroup5 = matcher.group(1);
                    strGroup5.getClass();
                    Locale locale = Locale.US;
                    String strR = fo0.r(locale, strGroup5, locale);
                    String strPattern = pattern.pattern();
                    strPattern.getClass();
                    iC0 = rp8.c0(strPattern, strR, 0, false, 6) / 4;
                } else if (i3 == -1 && matcher.usePattern(yk1.j).matches()) {
                    String strGroup6 = matcher.group(1);
                    strGroup6.getClass();
                    i3 = Integer.parseInt(strGroup6);
                }
            }
            iH0 = h0(iH02 + 1, i2, str, false);
        }
        if (70 <= i3 && i3 < 100) {
            i3 += 1900;
        }
        if (i3 >= 0 && i3 < 70) {
            i3 += 2000;
        }
        if (i3 < 1601) {
            qi0.n("Failed requirement.");
            return 0L;
        }
        if (iC0 == -1) {
            qi0.n("Failed requirement.");
            return 0L;
        }
        if (1 > i5 || i5 >= 32) {
            qi0.n("Failed requirement.");
            return 0L;
        }
        if (i4 < 0 || i4 >= 24) {
            qi0.n("Failed requirement.");
            return 0L;
        }
        if (i6 < 0 || i6 >= 60) {
            qi0.n("Failed requirement.");
            return 0L;
        }
        if (i7 < 0 || i7 >= 60) {
            qi0.n("Failed requirement.");
            return 0L;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(zn9.e);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i3);
        gregorianCalendar.set(2, iC0 - 1);
        gregorianCalendar.set(5, i5);
        gregorianCalendar.set(11, i4);
        gregorianCalendar.set(12, i6);
        gregorianCalendar.set(13, i7);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }
}
