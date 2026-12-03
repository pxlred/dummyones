package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.os.Trace;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class dc7 implements h13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;

    public /* synthetic */ dc7(zq5 zq5Var, a86 a86Var, im1 im1Var, zq5 zq5Var2, zq5 zq5Var3, wp7 wp7Var, Context context, zq5 zq5Var4, zq5 zq5Var5) {
        this.Y = zq5Var;
        this.Z = a86Var;
        this.h0 = im1Var;
        this.i0 = zq5Var2;
        this.j0 = zq5Var3;
        this.k0 = wp7Var;
        this.l0 = context;
        this.m0 = zq5Var4;
        this.n0 = zq5Var5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x016e  */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17, types: [int] */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19, types: [int] */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.Collection, java.util.List] */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        boolean z;
        dj9 dj9Var;
        long j;
        fc7 fc7Var;
        long j2;
        boolean z2;
        Object tg7Var;
        boolean z3 = false;
        switch (this.X) {
            case 0:
                dj9 dj9Var2 = dj9.a;
                fc7 fc7Var2 = (fc7) this.Y;
                uq5 uq5Var = (uq5) this.Z;
                uq5 uq5Var2 = (uq5) this.h0;
                List list = (List) this.k0;
                List list2 = (List) this.l0;
                uq5 uq5Var3 = (uq5) this.i0;
                ?? r7 = (List) this.m0;
                uq5 uq5Var4 = (uq5) this.j0;
                Set set = (Set) this.n0;
                long jLongValue = ((Long) obj).longValue();
                sj8 sj8Var = fc7.z;
                synchronized (fc7Var2.c) {
                    z = fc7Var2.z();
                }
                if (z) {
                    Trace.beginSection("Recomposer:animation");
                    try {
                        ((r81) fc7Var2.a.Z).s(new y5(jLongValue, (byte) 3));
                        synchronized (g98.c) {
                            uq5 uq5Var5 = g98.j.h;
                            if (uq5Var5 != null) {
                                z2 = uq5Var5.h();
                            }
                        }
                        if (z2) {
                            g98.c();
                        }
                    } finally {
                    }
                }
                Trace.beginSection("Recomposer:recompose");
                try {
                    fc7Var2.K();
                    synchronized (fc7Var2.c) {
                        try {
                            dr5 dr5Var = fc7Var2.i;
                            Object[] objArr = dr5Var.X;
                            int i = dr5Var.Z;
                            for (int i2 = 0; i2 < i; i2++) {
                                list.add((fg1) objArr[i2]);
                            }
                            fc7Var2.i.g();
                        } finally {
                        }
                    }
                    uq5Var.b();
                    while (true) {
                        if (list.isEmpty() && list2.isEmpty()) {
                            z88 z88VarH = g98.h();
                            z88 lf9Var = z88VarH instanceof yq5 ? new lf9((yq5) z88VarH, null, null, true, false) : new mf9(z88VarH, null, true, z3);
                            try {
                                z88 z88VarJ = lf9Var.j();
                                try {
                                    if (!r7.isEmpty()) {
                                        try {
                                            int size = r7.size();
                                            for (?? r12 = z3; r12 < size; r12++) {
                                                uq5Var4.a((fg1) r7.get(r12));
                                            }
                                            int size2 = r7.size();
                                            for (?? r122 = z3; r122 < size2; r122++) {
                                                ((fg1) r7.get(r122)).d();
                                            }
                                        } catch (Throwable th) {
                                            try {
                                                fc7Var2.J(th, null);
                                                ec7.s(fc7Var2, list, list2, r7, uq5Var3, uq5Var4, uq5Var, uq5Var2);
                                                lf9Var.c();
                                                Trace.endSection();
                                                return dj9Var2;
                                            } finally {
                                            }
                                        }
                                    }
                                    if (uq5Var3.h()) {
                                        try {
                                            uq5Var4.j(uq5Var3);
                                            Object[] objArr2 = uq5Var3.b;
                                            j = 128;
                                            long[] jArr = uq5Var3.a;
                                            int length = jArr.length - 2;
                                            if (length >= 0) {
                                                fc7Var = fc7Var2;
                                                int i3 = 0;
                                                j2 = 255;
                                                while (true) {
                                                    try {
                                                        long j3 = jArr[i3];
                                                        Object[] objArr3 = objArr2;
                                                        dj9Var = dj9Var2;
                                                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                                                            for (int i5 = 0; i5 < i4; i5++) {
                                                                if ((j3 & 255) < 128) {
                                                                    try {
                                                                        ((fg1) objArr3[(i3 << 3) + i5]).f();
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                        fc7Var2 = fc7Var;
                                                                        try {
                                                                            fc7Var2.J(th, null);
                                                                            ec7.s(fc7Var2, list, list2, r7, uq5Var3, uq5Var4, uq5Var, uq5Var2);
                                                                            lf9Var.c();
                                                                            return dj9Var;
                                                                        } finally {
                                                                        }
                                                                    }
                                                                }
                                                                j3 >>= 8;
                                                            }
                                                            if (i4 == 8) {
                                                                if (i3 != length) {
                                                                    i3++;
                                                                    dj9Var2 = dj9Var;
                                                                    objArr2 = objArr3;
                                                                }
                                                            }
                                                        }
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        dj9Var = dj9Var2;
                                                    }
                                                }
                                            } else {
                                                dj9Var = dj9Var2;
                                                fc7Var = fc7Var2;
                                                j2 = 255;
                                            }
                                            fc7Var2 = fc7Var;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            dj9Var = dj9Var2;
                                        }
                                    } else {
                                        dj9Var = dj9Var2;
                                        j = 128;
                                        j2 = 255;
                                    }
                                    if (uq5Var4.h()) {
                                        try {
                                            Object[] objArr4 = uq5Var4.b;
                                            long[] jArr2 = uq5Var4.a;
                                            int length2 = jArr2.length - 2;
                                            if (length2 >= 0) {
                                                int i6 = 0;
                                                while (true) {
                                                    long j4 = jArr2[i6];
                                                    Object[] objArr5 = objArr4;
                                                    long[] jArr3 = jArr2;
                                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i7 = 8 - ((~(i6 - length2)) >>> 31);
                                                        for (int i8 = 0; i8 < i7; i8++) {
                                                            if ((j4 & j2) < j) {
                                                                ((fg1) objArr5[(i6 << 3) + i8]).g();
                                                            }
                                                            j4 >>= 8;
                                                        }
                                                        if (i7 == 8) {
                                                        }
                                                    }
                                                    if (i6 != length2) {
                                                        i6++;
                                                        objArr4 = objArr5;
                                                        jArr2 = jArr3;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th5) {
                                            try {
                                                fc7Var2.J(th5, null);
                                                ec7.s(fc7Var2, list, list2, r7, uq5Var3, uq5Var4, uq5Var, uq5Var2);
                                                uq5Var4.b();
                                                z88.q(z88VarJ);
                                                lf9Var.c();
                                                return dj9Var;
                                            } finally {
                                            }
                                        }
                                    }
                                    lf9Var.c();
                                    synchronized (fc7Var2.c) {
                                        if (fc7Var2.y() != null) {
                                            pf1.a("unexpected to get continuation here");
                                        }
                                    }
                                    g98.h().m();
                                    uq5Var2.b();
                                    uq5Var.b();
                                    fc7Var2.q = null;
                                } finally {
                                    z88.q(z88VarJ);
                                }
                            } catch (Throwable th6) {
                                lf9Var.c();
                                throw th6;
                            }
                        } else {
                            dj9Var = dj9Var2;
                            try {
                                int size3 = list.size();
                                for (int i9 = 0; i9 < size3; i9++) {
                                    fg1 fg1Var = (fg1) list.get(i9);
                                    fg1 fg1VarI = fc7Var2.I(fg1Var, uq5Var);
                                    if (fg1VarI != null) {
                                        r7.add(fg1VarI);
                                    }
                                    uq5Var2.a(fg1Var);
                                }
                                list.clear();
                                if (uq5Var.h() || fc7Var2.i.Z != 0) {
                                    synchronized (fc7Var2.c) {
                                        try {
                                            List listD = fc7Var2.D();
                                            int size4 = listD.size();
                                            for (int i10 = 0; i10 < size4; i10++) {
                                                fg1 fg1Var2 = (fg1) listD.get(i10);
                                                if (!uq5Var2.c(fg1Var2) && fg1Var2.v(set)) {
                                                    list.add(fg1Var2);
                                                }
                                            }
                                            dr5 dr5Var2 = fc7Var2.i;
                                            int i11 = dr5Var2.Z;
                                            int i12 = 0;
                                            int i13 = 0;
                                            while (true) {
                                                Object[] objArr6 = dr5Var2.X;
                                                if (i12 < i11) {
                                                    fg1 fg1Var3 = (fg1) objArr6[i12];
                                                    if (!uq5Var2.c(fg1Var3) && !list.contains(fg1Var3)) {
                                                        list.add(fg1Var3);
                                                        i13++;
                                                    } else if (i13 > 0) {
                                                        Object[] objArr7 = dr5Var2.X;
                                                        objArr7[i12 - i13] = objArr7[i12];
                                                    }
                                                    i12++;
                                                } else {
                                                    int i14 = i11 - i13;
                                                    Arrays.fill(objArr6, i14, i11, (Object) null);
                                                    dr5Var2.Z = i14;
                                                }
                                            }
                                        } finally {
                                        }
                                    }
                                }
                                if (list.isEmpty()) {
                                    try {
                                        ec7.t(list2, fc7Var2);
                                        while (!list2.isEmpty()) {
                                            List listH = fc7Var2.H(list2, uq5Var);
                                            uq5Var3.getClass();
                                            Iterator it = listH.iterator();
                                            while (it.hasNext()) {
                                                uq5Var3.k(it.next());
                                            }
                                            ec7.t(list2, fc7Var2);
                                        }
                                    } catch (Throwable th7) {
                                        fc7Var2.J(th7, null);
                                        ec7.s(fc7Var2, list, list2, r7, uq5Var3, uq5Var4, uq5Var, uq5Var2);
                                    }
                                }
                                dj9Var2 = dj9Var;
                                z3 = false;
                            } catch (Throwable th8) {
                                try {
                                    fc7Var2.J(th8, null);
                                    ec7.s(fc7Var2, list, list2, r7, uq5Var3, uq5Var4, uq5Var, uq5Var2);
                                    list.clear();
                                } finally {
                                }
                            }
                        }
                        return dj9Var;
                    }
                } finally {
                }
            default:
                zq5 zq5Var = (zq5) this.Y;
                a86 a86Var = (a86) this.Z;
                im1 im1Var = (im1) this.h0;
                zq5 zq5Var2 = (zq5) this.i0;
                zq5 zq5Var3 = (zq5) this.j0;
                wp7 wp7Var = (wp7) this.k0;
                Context context = (Context) this.l0;
                zq5 zq5Var4 = (zq5) this.m0;
                zq5 zq5Var5 = (zq5) this.n0;
                Context context2 = (Context) obj;
                context2.getClass();
                WebView webView = new WebView(context2);
                webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                webView.setBackgroundColor(Color.rgb(18, 18, 18));
                WebSettings settings = webView.getSettings();
                settings.setJavaScriptEnabled(true);
                settings.setDomStorageEnabled(true);
                settings.setAllowFileAccess(false);
                settings.setAllowContentAccess(false);
                String strC = hr7.a.c("ua.chrome124m");
                if (strC == null) {
                    strC = "Mozilla/5.0 (Linux; Android)";
                }
                try {
                    tg7Var = WebSettings.getDefaultUserAgent(context2);
                } catch (Throwable th9) {
                    tg7Var = new tg7(th9);
                }
                String str = (String) (tg7Var instanceof tg7 ? null : tg7Var);
                if (str != null && rp8.R(str, "Chrome/", false)) {
                    String strL = zp8.L(str, "; wv)", ")");
                    Pattern patternCompile = Pattern.compile(" Version/[0-9.]+");
                    patternCompile.getClass();
                    String strReplaceAll = patternCompile.matcher(strL).replaceAll("");
                    strReplaceAll.getClass();
                    Pattern patternCompile2 = Pattern.compile("; Build/[^;)]+");
                    patternCompile2.getClass();
                    String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll("");
                    strReplaceAll2.getClass();
                    Pattern patternCompile3 = Pattern.compile(" Build/[^;)]+");
                    patternCompile3.getClass();
                    strC = patternCompile3.matcher(strReplaceAll2).replaceAll("");
                    strC.getClass();
                }
                settings.setUserAgentString(strC);
                CookieManager.getInstance().setAcceptCookie(true);
                CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true);
                webView.setWebChromeClient(new hh8(a86Var));
                webView.setWebViewClient(new c48(zq5Var, im1Var, zq5Var2, zq5Var3, wp7Var, context, zq5Var4, zq5Var5));
                zq5Var.setValue(webView);
                webView.loadUrl("https://accounts.spotify.com/login?continue=https%3A%2F%2Fopen.spotify.com%2F");
                return webView;
        }
    }

    public /* synthetic */ dc7(fc7 fc7Var, uq5 uq5Var, uq5 uq5Var2, List list, List list2, uq5 uq5Var3, List list3, uq5 uq5Var4, Set set) {
        this.Y = fc7Var;
        this.Z = uq5Var;
        this.h0 = uq5Var2;
        this.k0 = list;
        this.l0 = list2;
        this.i0 = uq5Var3;
        this.m0 = list3;
        this.j0 = uq5Var4;
        this.n0 = set;
    }
}
