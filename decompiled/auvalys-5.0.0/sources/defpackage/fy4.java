package defpackage;

import android.R;
import android.app.Activity;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fy4 {
    public static final fy4 a = new fy4();
    public static final p34 b = o32.e(new wr4((byte) 20));

    public static zx4 a(Activity activity, uh8 uh8Var) {
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
        float f = activity.getResources().getDisplayMetrics().density;
        FrameLayout frameLayout = new FrameLayout(activity);
        WebView webView = new WebView(activity);
        zx4 zx4Var = new zx4(webView, frameLayout);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setLoadsImagesAutomatically(false);
        settings.setBlockNetworkImage(true);
        settings.setMediaPlaybackRequiresUserGesture(true);
        ig5 ig5Var = og8.d;
        settings.setUserAgentString(mf0.a("ua.chrome142"));
        webView.setFocusable(false);
        webView.setFocusableInTouchMode(false);
        webView.setImportantForAccessibility(4);
        webView.setWebViewClient(new by4(zx4Var));
        frameLayout.setAlpha(0.01f);
        int i = (int) (900.0f * f);
        int i2 = (int) (700.0f * f);
        frameLayout.addView(webView, new FrameLayout.LayoutParams(i, i2));
        viewGroup.addView(frameLayout, 0, new FrameLayout.LayoutParams(i, i2));
        String strM = u06.m("https://open.spotify.com/playlist/", uh8Var.b);
        Map<String, String> mapSingletonMap = Collections.singletonMap("Accept-Language", "en-US,en;q=0.8");
        mapSingletonMap.getClass();
        webView.loadUrl(strM, mapSingletonMap);
        return zx4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0143 A[LOOP:0: B:49:0x013d->B:51:0x0143, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0184 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Activity activity, uh8 uh8Var, cy1 cy1Var, fk1 fk1Var) throws Throwable {
        dy4 dy4Var;
        HashMap map;
        ad7 ad7Var;
        ad7 ad7Var2;
        cy1 cy1Var2;
        ad7 ad7Var3;
        zx4 zx4Var;
        HashMap map2;
        ad7 ad7Var4;
        Object objX;
        ad7 ad7Var5;
        zx4 zx4Var2;
        Throwable th;
        q83 q83Var;
        hr hrVar;
        q83 q83Var2;
        hr hrVar2;
        HashMap map3;
        ad7 ad7Var6;
        if (fk1Var instanceof dy4) {
            dy4Var = (dy4) fk1Var;
            int i = dy4Var.p0;
            if ((i & Integer.MIN_VALUE) != 0) {
                dy4Var.p0 = i - Integer.MIN_VALUE;
            } else {
                dy4Var = new dy4(this, fk1Var);
            }
        }
        Object obj = dy4Var.n0;
        int i2 = dy4Var.p0;
        byte b2 = 10;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            map = new HashMap();
            ad7 ad7Var7 = new ad7();
            ad7Var = new ad7();
            px1 px1Var = w32.a;
            q83 q83Var3 = q55.a;
            as asVar = new as(activity, uh8Var, ek1Var, (byte) 19);
            dy4Var.h0 = cy1Var;
            dy4Var.i0 = map;
            dy4Var.j0 = ad7Var7;
            dy4Var.k0 = ad7Var;
            dy4Var.p0 = 1;
            Object objX0 = rr5.x0(q83Var3, asVar, dy4Var);
            if (objX0 != jm1Var) {
                ad7Var2 = ad7Var7;
                cy1Var2 = cy1Var;
                obj = objX0;
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Throwable th2 = dy4Var.m0;
                    x32.R(obj);
                    throw th2;
                }
                ad7Var6 = dy4Var.k0;
                ad7Var5 = dy4Var.j0;
                map3 = dy4Var.i0;
                x32.R(obj);
                Collection collectionValues = map3.values();
                collectionValues.getClass();
                List<ay4> listK1 = i81.k1(collectionValues, new d12((byte) 28));
                ArrayList arrayList = new ArrayList(j81.r0(listK1, 10));
                for (ay4 ay4Var : listK1) {
                    arrayList.add(new ow9(ay4Var.b, ay4Var.c, ay4Var.d, null));
                }
                return new py4((Integer) ad7Var5.X, (String) ad7Var6.X, arrayList);
            }
            zx4Var2 = dy4Var.l0;
            ad7 ad7Var8 = dy4Var.k0;
            ad7 ad7Var9 = dy4Var.j0;
            map2 = dy4Var.i0;
            try {
                x32.R(obj);
                zx4Var = zx4Var2;
                ad7Var3 = ad7Var8;
                ad7Var5 = ad7Var9;
                if (((Boolean) obj) == null && ad7Var3.X == null) {
                    ad7Var3.X = "Timed out after 75 s (" + map2.size() + " songs read).";
                }
                px1 px1Var2 = w32.a;
                q83Var2 = q55.a;
                hrVar2 = new hr(zx4Var, ek1Var, b2);
                dy4Var.h0 = null;
                dy4Var.i0 = map2;
                dy4Var.j0 = ad7Var5;
                dy4Var.k0 = ad7Var3;
                dy4Var.l0 = null;
                dy4Var.p0 = 3;
                if (rr5.x0(q83Var2, hrVar2, dy4Var) != jm1Var) {
                    map3 = map2;
                    ad7Var6 = ad7Var3;
                    Collection collectionValues2 = map3.values();
                    collectionValues2.getClass();
                    List<ay4> listK12 = i81.k1(collectionValues2, new d12((byte) 28));
                    ArrayList arrayList2 = new ArrayList(j81.r0(listK12, 10));
                    while (r0.hasNext()) {
                    }
                    return new py4((Integer) ad7Var5.X, (String) ad7Var6.X, arrayList2);
                }
            } catch (Throwable th3) {
                th = th3;
                px1 px1Var3 = w32.a;
                q83Var = q55.a;
                hrVar = new hr(zx4Var2, ek1Var, b2);
                dy4Var.h0 = null;
                dy4Var.i0 = null;
                dy4Var.j0 = null;
                dy4Var.k0 = null;
                dy4Var.l0 = null;
                dy4Var.m0 = th;
                dy4Var.p0 = 4;
                if (rr5.x0(q83Var, hrVar, dy4Var) != jm1Var) {
                }
            }
            return jm1Var;
        }
        ad7Var = dy4Var.k0;
        ad7 ad7Var10 = dy4Var.j0;
        map = dy4Var.i0;
        cy1 cy1Var3 = dy4Var.h0;
        x32.R(obj);
        ad7Var2 = ad7Var10;
        cy1Var2 = cy1Var3;
        ad7Var3 = ad7Var;
        HashMap map4 = map;
        zx4Var = (zx4) obj;
        if (zx4Var == null) {
            return null;
        }
        try {
            ey4 ey4Var = new ey4(zx4Var, ad7Var3, cy1Var2, map4, ad7Var2, null);
            map2 = map4;
            ad7Var4 = ad7Var2;
            dy4Var.h0 = null;
            dy4Var.i0 = map2;
            dy4Var.j0 = ad7Var4;
            dy4Var.k0 = ad7Var3;
            dy4Var.l0 = zx4Var;
            dy4Var.p0 = 2;
            objX = c0a.x(75000L, ey4Var, dy4Var);
        } catch (Throwable th4) {
            th = th4;
            zx4Var2 = zx4Var;
            px1 px1Var32 = w32.a;
            q83Var = q55.a;
            hrVar = new hr(zx4Var2, ek1Var, b2);
            dy4Var.h0 = null;
            dy4Var.i0 = null;
            dy4Var.j0 = null;
            dy4Var.k0 = null;
            dy4Var.l0 = null;
            dy4Var.m0 = th;
            dy4Var.p0 = 4;
            if (rr5.x0(q83Var, hrVar, dy4Var) != jm1Var) {
                return jm1Var;
            }
            throw th;
        }
        if (objX == jm1Var) {
            return jm1Var;
        }
        ad7Var5 = ad7Var4;
        obj = objX;
        if (((Boolean) obj) == null) {
            ad7Var3.X = "Timed out after 75 s (" + map2.size() + " songs read).";
        }
        px1 px1Var22 = w32.a;
        q83Var2 = q55.a;
        hrVar2 = new hr(zx4Var, ek1Var, b2);
        dy4Var.h0 = null;
        dy4Var.i0 = map2;
        dy4Var.j0 = ad7Var5;
        dy4Var.k0 = ad7Var3;
        dy4Var.l0 = null;
        dy4Var.p0 = 3;
        if (rr5.x0(q83Var2, hrVar2, dy4Var) != jm1Var) {
        }
        return jm1Var;
    }
}
