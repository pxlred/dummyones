package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.media.metrics.LogSessionId;
import android.net.Uri;
import android.opengl.GLES20;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Looper;
import android.os.Trace;
import android.util.Size;
import android.view.Surface;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import android.webkit.WebView;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class eq implements x61, e43, f43, be, sn2, rj0 {
    public static volatile eq i0;
    public static final Object j0 = new Object();
    public static final as3 k0;
    public static final as3 l0;
    public static final eq m0;
    public final /* synthetic */ byte X;
    public Object Y;
    public Object Z;
    public Object h0;

    static {
        long j = -9223372036854775807L;
        k0 = new as3(2, j);
        l0 = new as3(3, j);
        Object obj = null;
        m0 = new eq(obj, obj, obj, (byte) 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public eq(uj3 uj3Var, Size size, CameraCharacteristics cameraCharacteristics, boolean z) {
        byte b;
        int i;
        ni5 ni5Var;
        cj4 cj4Var;
        xt0 xt0Var;
        byte b2;
        cj4 cj4Var2;
        this.X = (byte) 28;
        kl8.h();
        this.Y = uj3Var;
        tr0 tr0Var = (tr0) uj3Var.a(im9.Q, null);
        if (tr0Var == null) {
            df5.r("Implementation is missing option unpacker for ", (String) uj3Var.a(ty8.K, uj3Var.toString()));
            throw null;
        }
        cd9 cd9Var = new cd9((byte) 2);
        tr0Var.a(uj3Var, cd9Var);
        cd9Var.g();
        eq eqVar = new eq((byte) 11, false);
        this.Z = eqVar;
        Executor executor = (Executor) uj3Var.a(mu3.D, nu3.a());
        Objects.requireNonNull(executor);
        h57 h57Var = u12.a;
        as0 as0Var = new as0();
        if (u12.a.b(LowMemoryQuirk.class) != null) {
            new sx7(executor);
        }
        as0Var.Y = h57Var;
        as0Var.X = h57Var.a(IncorrectJpegMetadataQuirk.class);
        ArrayList arrayList = new ArrayList();
        int iIntValue = 256;
        if (((Integer) uj3Var.a(bk3.r, 0)).intValue() != 0) {
            arrayList.add(32);
            arrayList.add(256);
        } else {
            Integer num = (Integer) uj3Var.a(uj3.h0, null);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                Integer num2 = (Integer) uj3Var.a(bk3.q, null);
                if (num2 != null && num2.intValue() == 4101) {
                    iIntValue = 4101;
                } else if (num2 != null && num2.intValue() == 32) {
                    iIntValue = 32;
                }
            }
            arrayList.add(Integer.valueOf(iIntValue));
        }
        int iB = uj3Var.b();
        if (uj3Var.a(uj3.j0, null) != null) {
            df5.b();
            throw null;
        }
        ic2 ic2Var = new ic2();
        ic2 ic2Var2 = new ic2();
        h30 h30Var = new h30(size, iB, arrayList, z, ic2Var, ic2Var2);
        this.h0 = h30Var;
        byte b3 = 1;
        d6.w("CaptureNode does not support recreation yet.", ((h30) eqVar.h0) == null && ((r77) eqVar.Y) == null);
        eqVar.h0 = h30Var;
        zt0 zt0Var = new zt0();
        boolean z2 = arrayList.size() > 1;
        if (z) {
            b = 0;
            i = iB;
            ni5Var = null;
            cj4Var = new cj4(x32.k(size.getWidth(), size.getHeight(), iB, 4, 0L));
            xt0Var = new xt0(eqVar, b3);
        } else {
            if (z2) {
                b2 = 0;
                ni5 ni5Var2 = new ni5(size.getWidth(), size.getHeight(), iB, 4);
                tt3.w0(zt0Var, ni5Var2.Y);
                ni5Var = new ni5(size.getWidth(), size.getHeight(), ((Integer) arrayList.get(1)).intValue(), 4);
                tt3.w0(zt0Var, ni5Var.Y);
                cj4Var2 = ni5Var2;
            } else {
                b2 = 0;
                ni5 ni5Var3 = new ni5(size.getWidth(), size.getHeight(), iB, 4);
                tt3.w0(zt0Var, ni5Var3.Y);
                ni5Var = null;
                cj4Var2 = ni5Var3;
            }
            b = b2;
            xt0Var = new xt0(eqVar, b);
            i = iB;
            cj4Var = cj4Var2;
        }
        Surface surface = cj4Var.getSurface();
        Objects.requireNonNull(surface);
        d6.w("The surface is already set.", h30Var.a == null ? 1 : b);
        h30Var.a = new ul3(surface, size, i);
        eqVar.Y = new r77(cj4Var);
        cj4Var.p(new qi0(eqVar), s55.B());
        if (z2 && ni5Var != null) {
            int iIntValue2 = ((Integer) arrayList.get(1)).intValue();
            Surface surface2 = ni5Var.getSurface();
            d6.w("The secondary surface is already set.", h30Var.b != null ? b : 1);
            h30Var.b = new ul3(surface2, size, iIntValue2);
            eqVar.Z = new r77(ni5Var);
            ni5Var.p(new qi0(eqVar), s55.B());
        }
        ic2Var.b = xt0Var;
        ic2Var2.b = new xt0(eqVar, (byte) 2);
    }

    public static eq D(Context context) {
        if (i0 == null) {
            synchronized (j0) {
                try {
                    if (i0 == null) {
                        i0 = new eq(context, (byte) 0);
                    }
                } finally {
                }
            }
        }
        return i0;
    }

    public static eq q(eq eqVar, yv5 yv5Var, c79 c79Var, ta4 ta4Var, int i) {
        Object obj = yv5Var;
        if ((i & 1) != 0) {
            obj = (x64) eqVar.Y;
        }
        if ((i & 2) != 0) {
            c79Var = (c79) eqVar.Z;
        }
        if ((i & 4) != 0) {
            ta4Var = (ta4) eqVar.h0;
        }
        eqVar.getClass();
        return new eq(obj, (Object) c79Var, (Object) ta4Var, (byte) 2);
    }

    public static nv1 r(yb5 yb5Var) {
        gw1 gw1Var = new gw1();
        Uri uri = yb5Var.b;
        eq2 eq2Var = new eq2(uri == null ? null : uri.toString(), yb5Var.f, gw1Var);
        jj9 jj9VarH = yb5Var.c.entrySet().iterator();
        while (jj9VarH.hasNext()) {
            Map.Entry entry = (Map.Entry) jj9VarH.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            synchronized (((HashMap) eq2Var.h0)) {
                ((HashMap) eq2Var.h0).put(str, str2);
            }
        }
        HashMap map = new HashMap();
        int i = di0.a;
        ww1 ww1Var = new ww1();
        UUID uuid = yb5Var.a;
        uuid.getClass();
        boolean z = yb5Var.d;
        boolean z2 = yb5Var.e;
        int[] iArrZ = i52.Z(yb5Var.g);
        for (int i2 : iArrZ) {
            boolean z3 = true;
            if (i2 != 2 && i2 != 1) {
                z3 = false;
            }
            w02.A(z3);
        }
        nv1 nv1Var = new nv1(uuid, eq2Var, map, z, (int[]) iArrZ.clone(), z2, ww1Var);
        byte[] bArr = yb5Var.h;
        byte[] bArrCopyOf = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        w02.L(nv1Var.m.isEmpty());
        nv1Var.v = bArrCopyOf;
        return nv1Var;
    }

    public static eq w(oq0 oq0Var) {
        eq eqVar = new eq(oq0Var.a);
        String str = oq0Var.b;
        if (str != null) {
            eqVar.Z = str;
        }
        Integer num = oq0Var.c;
        if (num != null) {
            eqVar.h0 = num;
        }
        return eqVar;
    }

    public vw4 A() {
        LocaleList localeList = LocaleList.getDefault();
        synchronized (((jm8) this.h0)) {
            try {
                vw4 vw4Var = (vw4) this.Z;
                if (vw4Var != null && localeList == ((LocaleList) this.Y)) {
                    return vw4Var;
                }
                int size = localeList.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    arrayList.add(new uw4(localeList.get(i)));
                }
                vw4 vw4Var2 = new vw4(arrayList);
                this.Y = localeList;
                this.Z = vw4Var2;
                return vw4Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public long B() {
        aw1 aw1Var = (aw1) this.h0;
        if (aw1Var != null) {
            return aw1Var.h0;
        }
        return -1L;
    }

    public r02 C() {
        return ((lt0) this.h0).X.a;
    }

    public y64 E() {
        return ((lt0) this.h0).X.b;
    }

    public long F() {
        return ((lt0) this.h0).X.d;
    }

    @Override // defpackage.x61
    public y61 G(jx2 jx2Var, LogSessionId logSessionId) {
        y61 y61VarG = ((x61) this.Y).G(jx2Var, logSessionId);
        this.h0 = y61VarG.getName();
        return y61VarG;
    }

    public boolean H(CharSequence charSequence, int i, int i2, lh9 lh9Var) {
        if ((lh9Var.c & 3) == 0) {
            fw1 fw1Var = (fw1) this.h0;
            pi5 pi5VarB = lh9Var.b();
            int iA = pi5VarB.a(8);
            if (iA != 0) {
                ((ByteBuffer) pi5VarB.h0).getShort(iA + pi5VarB.X);
            }
            fw1Var.getClass();
            ThreadLocal threadLocal = fw1.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            boolean zHasGlyph = fw1Var.a.hasGlyph(sb.toString());
            int i3 = lh9Var.c & 4;
            lh9Var.c = zHasGlyph ? i3 | 2 : i3 | 1;
        }
        return (lh9Var.c & 3) == 2;
    }

    public void I(as1 as1Var, Uri uri, Map map, long j, long j2, lz6 lz6Var) throws pj9 {
        dn2 dn2Var;
        aw1 aw1Var = new aw1(as1Var, j, j2);
        this.h0 = aw1Var;
        if (((dn2) this.Z) != null) {
            return;
        }
        dn2[] dn2VarArrH = ((gn2) this.Y).h(uri, map);
        int length = dn2VarArrH.length;
        xt2 xt2Var = fm3.Y;
        dt1.J(length, "expectedSize");
        cm3 cm3Var = new cm3(length);
        boolean z = true;
        byte b = 0;
        if (dn2VarArrH.length == 1) {
            dn2Var = dn2VarArrH[0];
            this.Z = dn2Var;
        } else {
            int length2 = dn2VarArrH.length;
            int i = 0;
            while (true) {
                if (i >= length2) {
                    break;
                }
                dn2 dn2Var2 = dn2VarArrH[i];
                try {
                } catch (EOFException unused) {
                    if (((dn2) this.Z) != null || aw1Var.h0 == j) {
                    }
                } catch (Throwable th) {
                    if (((dn2) this.Z) == null && aw1Var.h0 != j) {
                        z = false;
                    }
                    w02.L(z);
                    aw1Var.j0 = 0;
                    throw th;
                }
                if (dn2Var2.b(aw1Var)) {
                    this.Z = dn2Var2;
                    aw1Var.j0 = 0;
                    break;
                } else {
                    cm3Var.d(dn2Var2.e());
                    boolean z2 = ((dn2) this.Z) != null || aw1Var.h0 == j;
                    w02.L(z2);
                    aw1Var.j0 = 0;
                    i++;
                }
            }
            dn2 dn2Var3 = (dn2) this.Z;
            if (dn2Var3 == null) {
                StringBuilder sb = new StringBuilder("None of the available extractors (");
                ln0 ln0Var = new ln0(", ", (byte) 3);
                Iterator it = x32.T(new xg0(b), fm3.l(dn2VarArrH)).iterator();
                StringBuilder sb2 = new StringBuilder();
                ln0Var.a(sb2, it);
                sb.append(sb2.toString());
                sb.append(") could read the stream.");
                String string = sb.toString();
                uri.getClass();
                throw new pj9(string, cm3Var.f());
            }
            dn2Var = dn2Var3;
        }
        dn2Var.f(lz6Var);
    }

    public boolean J() {
        return ((su4) this.Z) != null;
    }

    public boolean K() {
        return !(((sd8) ((or1) this.Y).Y).isEmpty() && ((sd8) ((or1) this.h0).Y).isEmpty() && ((sd8) ((or1) this.Z).Y).isEmpty());
    }

    public WebView L(ed1 ed1Var, String str) {
        List list = gi8.a;
        WebStorage webStorage = WebStorage.getInstance();
        Iterator it = gi8.a.iterator();
        while (it.hasNext()) {
            try {
                webStorage.deleteOrigin((String) it.next());
            } catch (Throwable unused) {
            }
        }
        str.getClass();
        CookieManager cookieManager = CookieManager.getInstance();
        String str2 = "sp_dc=" + str + "; Domain=.spotify.com; Path=/; Secure; HttpOnly; SameSite=None";
        cookieManager.setCookie("https://open.spotify.com", str2);
        cookieManager.setCookie("https://accounts.spotify.com", str2);
        WebView webView = new WebView(((Context) this.h0).getApplicationContext());
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setBlockNetworkImage(true);
        settings.setLoadsImagesAutomatically(false);
        settings.setMediaPlaybackRequiresUserGesture(true);
        settings.setCacheMode(-1);
        ig5 ig5Var = og8.d;
        settings.setUserAgentString(mf0.a("ua.chrome142"));
        CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true);
        webView.setWebViewClient(new ea3(this, ed1Var, new AtomicBoolean(false), new AtomicBoolean(false)));
        webView.loadUrl("https://open.spotify.com/");
        return webView;
    }

    public Object M(CharSequence charSequence, int i, int i2, int i3, boolean z, wd2 wd2Var) {
        int i4;
        char c;
        yd2 yd2Var = new yd2((si5) ((aj0) this.Z).Z);
        int iCodePointAt = Character.codePointAt(charSequence, i);
        int i5 = 0;
        boolean zI = true;
        int iCharCount = i;
        loop0: while (true) {
            i4 = iCharCount;
            while (iCharCount < i2 && i5 < i3 && zI) {
                si5 si5Var = (si5) yd2Var.c.a.get(iCodePointAt);
                if (yd2Var.a == 2) {
                    if (si5Var != null) {
                        yd2Var.c = si5Var;
                        yd2Var.f++;
                    } else {
                        if (iCodePointAt == 65038) {
                            yd2Var.a();
                        } else if (iCodePointAt != 65039) {
                            si5 si5Var2 = yd2Var.c;
                            if (si5Var2.b != null) {
                                if (yd2Var.f != 1) {
                                    yd2Var.d = si5Var2;
                                    yd2Var.a();
                                } else if (yd2Var.b()) {
                                    yd2Var.d = yd2Var.c;
                                    yd2Var.a();
                                } else {
                                    yd2Var.a();
                                }
                                c = 3;
                            } else {
                                yd2Var.a();
                            }
                        }
                        c = 1;
                    }
                    c = 2;
                } else if (si5Var == null) {
                    yd2Var.a();
                    c = 1;
                } else {
                    yd2Var.a = (byte) 2;
                    yd2Var.c = si5Var;
                    yd2Var.f = 1;
                    c = 2;
                }
                yd2Var.e = iCodePointAt;
                if (c == 1) {
                    iCharCount = Character.charCount(Character.codePointAt(charSequence, i4)) + i4;
                    if (iCharCount < i2) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                    }
                } else if (c == 2) {
                    int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                    if (iCharCount2 < i2) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                    }
                    iCharCount = iCharCount2;
                } else if (c == 3) {
                    if (z || !H(charSequence, i4, iCharCount, yd2Var.d.b)) {
                        zI = wd2Var.I(charSequence, i4, iCharCount, yd2Var.d.b);
                        i5++;
                    }
                }
            }
            break loop0;
        }
        if (yd2Var.a == 2 && yd2Var.c.b != null && ((yd2Var.f > 1 || yd2Var.b()) && i5 < i3 && zI && (z || !H(charSequence, i4, iCharCount, yd2Var.c.b)))) {
            wd2Var.I(charSequence, i4, iCharCount, yd2Var.c.b);
        }
        return wd2Var.r();
    }

    public void N(ae aeVar) {
        wh6 wh6Var = (wh6) ((HashMap) this.Y).remove(aeVar);
        wh6Var.getClass();
        uw1 uw1Var = (uw1) ((vw1) this.h0).p.get(wh6Var);
        if (uw1Var != null) {
            synchronized (uw1Var) {
                uw1Var.d--;
            }
        }
    }

    public void O(it0 it0Var) {
        ((lt0) this.h0).X.c = it0Var;
    }

    public void P(r02 r02Var) {
        ((lt0) this.h0).X.a = r02Var;
    }

    public void Q(y64 y64Var) {
        ((lt0) this.h0).X.b = y64Var;
    }

    public void R(long j) {
        ((lt0) this.h0).X.d = j;
    }

    public String S(js4 js4Var, iq4 iq4Var) {
        if (js4Var == null) {
            this.Y = null;
            this.Z = null;
            this.h0 = null;
            return null;
        }
        String str = js4Var.a;
        if (!tt3.o0(str, (String) this.Y)) {
            this.Z = null;
            this.h0 = null;
            this.Y = str;
        }
        if (iq4Var != null) {
            String str2 = iq4Var.f;
            mt4 mt4Var = iq4Var.a;
            String str3 = mt4Var != null ? mt4Var.a : null;
            if (str2 != null && js4Var.a()) {
                if (!str2.equals(js4Var.d)) {
                    this.h0 = str2;
                } else if (!tt3.o0(str3, (String) this.Z)) {
                    this.h0 = null;
                }
            }
            this.Z = str3;
        }
        if (!js4Var.a()) {
            this.h0 = null;
        }
        String str4 = (String) this.h0;
        if (str4 != null) {
            List list = js4Var.i;
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (tt3.o0(((np4) it.next()).a, str4)) {
                        break;
                    }
                }
                this.h0 = null;
            } else {
                this.h0 = null;
            }
        }
        return (String) this.h0;
    }

    @Override // defpackage.be
    public synchronized void a(ie0 ie0Var) {
        ((vw1) this.h0).c.a(ie0Var);
        while (ie0Var != null) {
            ae aeVar = (ae) ie0Var.Z;
            aeVar.getClass();
            N(aeVar);
            ie0Var = (ie0) ie0Var.h0;
            if (ie0Var == null || ((ae) ie0Var.Z) == null) {
                ie0Var = null;
            }
        }
    }

    @Override // defpackage.sn2
    public boolean b(ly7 ly7Var) {
        xm0 xm0Var = new xm0();
        gb1 gb1Var = new gb1();
        lp0 lp0Var = (lp0) this.Y;
        ln0 ln0Var = new ln0(((uk0) lp0Var).X, (byte) 0);
        lq0 lq0Var = (lq0) this.h0;
        return ((Boolean) y06.f0(de2.X, new kh1(this, new no0(xm0Var, gb1Var, ln0Var, lq0Var, new k6a(), new mt2(lq0Var.a()), lp0Var, null, null).a(0, ly7Var, true, null, he2.X), null, (byte) 12))).booleanValue();
    }

    @Override // defpackage.be
    public synchronized void c(ae aeVar) {
        ((vw1) this.h0).c.c(aeVar);
        N(aeVar);
    }

    @Override // defpackage.x61
    public y61 d(jx2 jx2Var, LogSessionId logSessionId) {
        y61 y61VarD = ((x61) this.Y).d(jx2Var, logSessionId);
        this.Z = y61VarD.getName();
        return y61VarD;
    }

    @Override // defpackage.f43
    public synchronized void e() {
        ((cd9) this.Z).E();
    }

    @Override // defpackage.x61
    public boolean f() {
        return ((x61) this.Y).f();
    }

    @Override // defpackage.be
    public synchronized ae g() {
        ae aeVarG;
        aeVarG = ((vw1) this.h0).c.g();
        ((HashMap) this.Y).put(aeVarG, (wh6) this.Z);
        uw1 uw1Var = (uw1) ((vw1) this.h0).p.get((wh6) this.Z);
        if (uw1Var != null) {
            synchronized (uw1Var) {
                uw1Var.d++;
            }
        }
        return aeVarG;
    }

    @Override // defpackage.be
    public synchronized void h() {
        ((vw1) this.h0).c.h();
    }

    @Override // defpackage.be
    public synchronized int i() {
        return 65536;
    }

    @Override // defpackage.e43
    public synchronized void j() {
        ((cd9) this.Z).j();
    }

    @Override // defpackage.f43
    public synchronized void k(h43 h43Var, long j) {
        ((cd9) this.Z).q(h43Var, j);
    }

    @Override // defpackage.e43
    public void l(h43 h43Var) {
        ((ar9) this.h0).f(new lv0(this, h43Var, (byte) 0), true);
    }

    public void m(p74 p74Var, du3 du3Var) {
        or1 or1Var = (or1) this.Y;
        or1 or1Var2 = (or1) this.Z;
        or1 or1Var3 = (or1) this.h0;
        int iOrdinal = du3Var.ordinal();
        if (iOrdinal == 0) {
            or1Var.a(p74Var);
            or1Var3.a(p74Var);
            return;
        }
        if (iOrdinal == 1) {
            or1Var2.a(p74Var);
            or1Var3.a(p74Var);
            return;
        }
        if (iOrdinal == 2) {
            if (p74Var.l0 != null) {
                or1Var3.a(p74Var);
                return;
            } else {
                or1Var.a(p74Var);
                return;
            }
        }
        if (iOrdinal != 3) {
            k91.d();
        } else if (p74Var.l0 != null) {
            or1Var3.a(p74Var);
        } else {
            or1Var2.a(p74Var);
        }
    }

    public void n() {
        ul3 ul3Var;
        switch (this.X) {
            case 6:
                try {
                    ((ij) this.Z).a.close();
                } catch (Throwable unused) {
                }
                kp2.w0((File) ((aj0) this.Y).X);
                break;
            default:
                kl8.h();
                eq eqVar = (eq) this.Z;
                kl8.h();
                h30 h30Var = (h30) eqVar.h0;
                Objects.requireNonNull(h30Var);
                r77 r77Var = (r77) eqVar.Y;
                Objects.requireNonNull(r77Var);
                r77 r77Var2 = (r77) eqVar.Z;
                ul3 ul3Var2 = h30Var.a;
                Objects.requireNonNull(ul3Var2);
                ul3Var2.a();
                ul3 ul3Var3 = h30Var.a;
                Objects.requireNonNull(ul3Var3);
                r55.c0(ul3Var3.e).a(new yt0(r77Var, (byte) 0), s55.B());
                ul3 ul3Var4 = h30Var.c;
                byte b = 1;
                if (ul3Var4 != null) {
                    ul3Var4.a();
                    r55.c0(h30Var.c.e).a(new yt0(null, b), s55.B());
                }
                if (h30Var.f.size() > 1 && (ul3Var = h30Var.b) != null) {
                    ul3Var.a();
                    r55.c0(h30Var.b.e).a(new yt0(r77Var2, (byte) 2), s55.B());
                    break;
                }
                break;
        }
    }

    @Override // defpackage.rj0
    public Object o(qj0 qj0Var) {
        og ogVar = new og(this, (byte) 2);
        a32 a32VarA = a32.a();
        zf7 zf7Var = qj0Var.c;
        if (zf7Var != null) {
            zf7Var.a(ogVar, a32VarA);
        }
        ((t83) this.h0).X.set(qj0Var);
        return "HandlerScheduledFuture-" + ((Callable) this.Z).toString();
    }

    public boolean p(p74 p74Var) {
        return !(p74Var.l0 == null) && (((sd8) ((or1) this.Y).Y).contains(p74Var) || ((sd8) ((or1) this.Z).Y).contains(p74Var));
    }

    public void s(Bundle bundle) throws ClassNotFoundException {
        HashSet hashSet = (HashSet) this.Z;
        String string = ((Context) this.h0).getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (bq3.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    t((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e) {
                throw new id1(e);
            }
        }
    }

    public Object t(Class cls, HashSet hashSet) {
        Object objB;
        HashMap map = (HashMap) this.Y;
        if (or8.h()) {
            try {
                Trace.beginSection(or8.o(cls.getSimpleName()));
            } finally {
                Trace.endSection();
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (map.containsKey(cls)) {
            objB = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                bq3 bq3Var = (bq3) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listA = bq3Var.a();
                if (!listA.isEmpty()) {
                    for (Class cls2 : listA) {
                        if (!map.containsKey(cls2)) {
                            t(cls2, hashSet);
                        }
                    }
                }
                objB = bq3Var.b((Context) this.h0);
                hashSet.remove(cls);
                map.put(cls, objB);
            } catch (Throwable th) {
                throw new id1(th);
            }
        }
        return objB;
    }

    public void u(jd7 jd7Var, h43 h43Var) throws vq9 {
        go0 go0Var = (go0) this.Y;
        if (((c43) this.Z) == null) {
            try {
                c43 c43Var = new c43((Context) this.h0, R.raw.vertex_shader_transformation_es2, R.raw.fragment_shader_alpha_scale_es2);
                this.Z = c43Var;
                c43Var.d(k75.U());
                ((c43) this.Z).f("uTexTransformationMatrix", k75.w());
            } catch (IOException e) {
                throw new vq9(e);
            }
        }
        int i = h43Var.b;
        int i2 = h43Var.d;
        int i3 = h43Var.c;
        k75.L(i, i3, i2);
        go0Var.k = new d68(i3, i2);
        k75.v();
        c43 c43Var2 = (c43) this.Z;
        c43Var2.getClass();
        c43Var2.i();
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        k75.r();
        for (int i4 = jd7Var.h0 - 1; i4 >= 0; i4--) {
            zu1 zu1Var = (zu1) jd7Var.get(i4);
            c43 c43Var3 = (c43) this.Z;
            c43Var3.getClass();
            h43 h43Var2 = zu1Var.a;
            c43Var3.h(h43Var2.a, 0, "uTexSampler");
            c43Var3.f("uTransformationMatrix", go0Var.f(new d68(h43Var2.c, h43Var2.d), zu1Var.b));
            c43Var3.e("uAlphaScale", 1.0f);
            c43Var3.b();
            GLES20.glDrawArrays(5, 0, 4);
            k75.r();
        }
        GLES20.glDisable(3042);
        k75.r();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object v(String str, fk1 fk1Var) {
        ca3 ca3Var;
        WebView[] webViewArr;
        ed1 ed1Var;
        ba3 ba3Var;
        if (fk1Var instanceof ca3) {
            ca3Var = (ca3) fk1Var;
            int i = ca3Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ca3Var.m0 = i - Integer.MIN_VALUE;
            } else {
                ca3Var = new ca3(this, fk1Var);
            }
        }
        Object objX = ca3Var.k0;
        int i2 = ca3Var.m0;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objX);
            ed1 ed1Var2 = new ed1();
            WebView[] webViewArr2 = new WebView[1];
            px1 px1Var = w32.a;
            q83 q83Var = q55.a;
            l5 l5Var = new l5(webViewArr2, this, str, ed1Var2, (ek1) null);
            ca3Var.h0 = ed1Var2;
            ca3Var.i0 = webViewArr2;
            ca3Var.m0 = 1;
            if (rr5.x0(q83Var, l5Var, ca3Var) != jm1Var) {
                webViewArr = webViewArr2;
                ed1Var = ed1Var2;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ba3 ba3Var2 = ca3Var.j0;
                x32.R(objX);
                return ba3Var2;
            }
            webViewArr = ca3Var.i0;
            x32.R(objX);
            ba3Var = (ba3) objX;
            if (ba3Var == null) {
                ba3Var = y93.a;
            }
            px1 px1Var2 = w32.a;
            q83 q83Var2 = q55.a;
            c7 c7Var = new c7(webViewArr, ek1Var, (byte) 16);
            ca3Var.h0 = null;
            ca3Var.i0 = null;
            ca3Var.j0 = ba3Var;
            ca3Var.m0 = 3;
            return rr5.x0(q83Var2, c7Var, ca3Var) != jm1Var ? jm1Var : ba3Var;
        }
        webViewArr = ca3Var.i0;
        ed1Var = ca3Var.h0;
        x32.R(objX);
        da3 da3Var = new da3(ed1Var, ek1Var, (byte) 0);
        ca3Var.h0 = null;
        ca3Var.i0 = webViewArr;
        ca3Var.m0 = 2;
        objX = c0a.x(20000L, da3Var, ca3Var);
        if (objX != jm1Var) {
            ba3Var = (ba3) objX;
            if (ba3Var == null) {
            }
            px1 px1Var22 = w32.a;
            q83 q83Var22 = q55.a;
            c7 c7Var2 = new c7(webViewArr, ek1Var, (byte) 16);
            ca3Var.h0 = null;
            ca3Var.i0 = null;
            ca3Var.j0 = ba3Var;
            ca3Var.m0 = 3;
            if (rr5.x0(q83Var22, c7Var2, ca3Var) != jm1Var) {
            }
        }
    }

    @Override // defpackage.x61
    public boolean x() {
        return ((x61) this.Y).x();
    }

    @Override // defpackage.e43
    public synchronized void y() {
        ((cd9) this.Z).y();
        ar9 ar9Var = (ar9) this.h0;
        g43 g43Var = (g43) this.Y;
        Objects.requireNonNull(g43Var);
        ar9Var.f(new mv0(g43Var, (byte) 0), true);
    }

    public it0 z() {
        return ((lt0) this.h0).X.c;
    }

    public /* synthetic */ eq(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    public /* synthetic */ eq(Object obj, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
    }

    public eq(byte b) {
        this.X = b;
        byte b2 = 7;
        switch (b) {
            case 4:
                this.Y = new l78(16);
                long[] jArr = jp7.a;
                this.Z = new tq5();
                this.h0 = new jm8(b2);
                break;
            case 19:
                this.Y = new Object();
                break;
            case 21:
                this.Y = new or1((byte) 7);
                this.Z = new or1((byte) 7);
                this.h0 = new or1((byte) 7);
                break;
            case 24:
                this.Y = new tq5();
                break;
            default:
                this.h0 = new jm8(b2);
                break;
        }
    }

    public eq(aj0 aj0Var, ij ijVar) {
        this.X = (byte) 6;
        this.Y = aj0Var;
        this.Z = ijVar;
        this.h0 = new xd5(ijVar);
    }

    public eq(z33 z33Var, g43 g43Var, g43 g43Var2, ar9 ar9Var) {
        this.X = (byte) 14;
        w02.C(g43Var != g43Var2, "Creating a self loop in the chain: %s", g43Var);
        this.Y = g43Var;
        this.Z = new cd9(z33Var, g43Var2, ar9Var);
        this.h0 = ar9Var;
    }

    public eq(View view) {
        this.X = (byte) 29;
        this.Y = view;
        this.Z = q42.I(fc4.Y, new il1(this, (byte) 13));
        this.h0 = new tc7(view);
    }

    public eq(lt0 lt0Var) {
        this.X = (byte) 10;
        this.h0 = lt0Var;
        this.Y = new n85(this, (byte) 21);
    }

    public eq(Context context, byte b) {
        this.X = b;
        switch (b) {
            case 18:
                this.h0 = context;
                this.Y = new go0();
                break;
            default:
                this.h0 = context.getApplicationContext();
                this.Z = new HashSet();
                this.Y = new HashMap();
                break;
        }
    }

    public eq(Context context, sy5 sy5Var) {
        this.X = (byte) 27;
        sy5Var.getClass();
        this.h0 = context;
        this.Y = new Handler(Looper.getMainLooper());
        ry5 ry5VarA = sy5Var.a();
        ry5VarA.h = false;
        ry5VarA.i = false;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        ry5VarA.c(15L, timeUnit);
        ry5VarA.d(30L, timeUnit);
        this.Z = new sy5(ry5VarA);
    }

    public eq(byte[] bArr, tk4 tk4Var) {
        this.X = (byte) 8;
        this.Y = bArr;
        this.Z = null;
        this.h0 = tk4Var;
    }

    public eq(Uri uri, tk4 tk4Var) {
        this.X = (byte) 8;
        this.Y = null;
        this.Z = uri;
        this.h0 = tk4Var;
    }

    public /* synthetic */ eq(byte b, boolean z) {
        this.X = b;
    }

    public eq(wc5 wc5Var, tk4 tk4Var) {
        this.X = (byte) 8;
        this.Y = wc5Var.k;
        this.Z = wc5Var.n;
        this.h0 = tk4Var;
    }

    public eq(aj0 aj0Var, ww1 ww1Var, fw1 fw1Var, Set set) {
        this.X = (byte) 22;
        this.Y = ww1Var;
        this.Z = aj0Var;
        this.h0 = fw1Var;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            M(str, 0, str.length(), 1, true, new ln0((byte) 2, str, false));
        }
    }

    public eq(c00[] c00VarArr, t48 t48Var, rd8 rd8Var) {
        this.X = (byte) 17;
        c00[] c00VarArr2 = new c00[c00VarArr.length + 2];
        this.Y = c00VarArr2;
        System.arraycopy(c00VarArr, 0, c00VarArr2, 0, c00VarArr.length);
        this.Z = t48Var;
        this.h0 = rd8Var;
        c00VarArr2[c00VarArr.length] = t48Var;
        c00VarArr2[c00VarArr.length + 1] = rd8Var;
    }

    public eq(t83 t83Var, Handler handler, Callable callable) {
        this.X = (byte) 26;
        this.h0 = t83Var;
        this.Y = handler;
        this.Z = callable;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public eq(String str) {
        byte b = 1;
        this.X = (byte) 1;
        String strConcat = "ExoPlayer:Loader:".concat(str);
        String str2 = ao9.a;
        this(new ee7(Executors.newSingleThreadExecutor(new pg1(strConcat, b)), new ju1((byte) 28)), b);
    }

    public eq(LinkedHashSet linkedHashSet) {
        this.X = (byte) 9;
        this.Y = new LinkedHashSet(linkedHashSet);
    }

    public eq(w00 w00Var) {
        this.X = (byte) 5;
        this.h0 = w00Var;
        Handler handlerM = ao9.m(null);
        this.Y = handlerM;
        v00 v00Var = new v00(this);
        this.Z = v00Var;
        w00Var.a.registerStreamEventCallback(new u00(handlerM, (byte) 0), v00Var);
    }

    public eq(vw1 vw1Var, wh6 wh6Var) {
        this.X = (byte) 20;
        this.h0 = vw1Var;
        this.Y = new HashMap();
        this.Z = wh6Var;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [cl2, java.lang.Object] */
    public eq(el2 el2Var, Context context) {
        this.X = (byte) 23;
        this.h0 = el2Var;
        this.Y = new WeakReference(context);
        ?? r0 = new IntConsumer() { // from class: cl2
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                el2 el2Var2 = (el2) this.a.h0;
                if (el2Var2.h0) {
                    return;
                }
                el2Var2.o1(1, 19, Integer.valueOf(i));
            }
        };
        this.Z = r0;
        context.registerDeviceIdChangeListener(new dl2(el2Var.v.a(el2Var.t, null), (byte) 0), r0);
    }
}
