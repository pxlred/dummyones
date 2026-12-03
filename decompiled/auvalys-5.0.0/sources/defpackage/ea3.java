package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.webkit.CookieManager;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.io.ByteArrayInputStream;
import java.net.ConnectException;
import java.net.UnknownHostException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ea3 extends WebViewClient {
    public final /* synthetic */ eq a;
    public final /* synthetic */ ed1 b;
    public final /* synthetic */ AtomicBoolean c;
    public final /* synthetic */ AtomicBoolean d;

    public ea3(eq eqVar, ed1 ed1Var, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2) {
        this.a = eqVar;
        this.b = ed1Var;
        this.c = atomicBoolean;
        this.d = atomicBoolean2;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        Uri uri;
        webView.getClass();
        if (str == null || (uri = Uri.parse(str)) == null) {
            return;
        }
        boolean zO0 = tt3.o0(uri.getHost(), "accounts.spotify.com");
        ed1 ed1Var = this.b;
        if (zO0) {
            String path = uri.getPath();
            if (path == null) {
                path = "";
            }
            if (rp8.R(path, "login", false)) {
                ed1Var.X(x93.a);
                return;
            }
        }
        if (tt3.o0(uri.getHost(), "open.spotify.com")) {
            this.d.set(true);
            ((Handler) this.a.Y).postDelayed(new vp2((Object) this.c, (Object) ed1Var, (byte) 5), 2500L);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Uri uri;
        webView.getClass();
        if (str == null || (uri = Uri.parse(str)) == null || !tt3.o0(uri.getHost(), "accounts.spotify.com")) {
            return;
        }
        String path = uri.getPath();
        if (path == null) {
            path = "";
        }
        if (rp8.R(path, "login", false)) {
            this.b.X(x93.a);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        webView.getClass();
        webResourceRequest.getClass();
        webResourceError.getClass();
        if (webResourceRequest.isForMainFrame()) {
            this.b.X(z93.a);
        }
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        String string;
        webView.getClass();
        webResourceRequest.getClass();
        Uri url = webResourceRequest.getUrl();
        if (tt3.o0(url.getScheme(), "https") && tt3.o0(url.getHost(), "open.spotify.com") && tt3.o0(url.getPath(), "/api/token")) {
            eq eqVar = this.a;
            ed1 ed1Var = this.b;
            AtomicBoolean atomicBoolean = this.d;
            if (tt3.o0(webResourceRequest.getMethod(), "GET")) {
                try {
                    String string2 = webResourceRequest.getUrl().toString();
                    string2.getClass();
                    r81 r81Var = new r81((byte) 14);
                    r81Var.P(string2);
                    r81Var.t();
                    Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
                    requestHeaders.getClass();
                    for (Map.Entry<String, String> entry : requestHeaders.entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        if (!zp8.G(key, "Cookie") && !zp8.G(key, "Host")) {
                            key.getClass();
                            value.getClass();
                            r81Var.z(key, value);
                        }
                    }
                    ig5 ig5Var = og8.d;
                    r81Var.z("User-Agent", mf0.a("ua.chrome142"));
                    String cookie = CookieManager.getInstance().getCookie(string2);
                    if (cookie != null) {
                        r81Var.z("Cookie", cookie);
                    }
                    kg7 kg7VarE = new e77((sy5) eqVar.Z, r81Var.m(), false).e();
                    try {
                        t77 t77Var = kg7VarE.k0;
                        byte[] bArrJ = t77Var != null ? t77Var.j() : new byte[0];
                        boolean zJ = kg7VarE.j();
                        AtomicBoolean atomicBoolean2 = this.c;
                        if (!zJ || bArrJ.length > 20000) {
                            int i = kg7VarE.h0;
                            if (i == 401 || i == 403) {
                                atomicBoolean2.set(true);
                            }
                        } else {
                            as0 as0VarS = s57.S(new String(bArrJ, cx0.a));
                            if ((as0VarS != null ? (ci8) as0VarS.Y : null) != null && !as0VarS.X) {
                                ci8 ci8Var = (ci8) as0VarS.Y;
                                ci8Var.getClass();
                                ed1Var.X(new aa3(ci8Var));
                            } else if (as0VarS != null && as0VarS.X) {
                                atomicBoolean2.set(true);
                                if (atomicBoolean.get()) {
                                    ((Handler) eqVar.Y).postDelayed(new zm2((Object) ed1Var, (byte) 2), 2500L);
                                }
                            }
                        }
                        String strD = kg7.d(kg7VarE, "Content-Type");
                        if (strD == null || (string = rp8.D0(rp8.w0(strD, ';')).toString()) == null) {
                            string = "application/json";
                        }
                        String str = string;
                        TreeMap treeMapE = kg7VarE.j0.e();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry2 : treeMapE.entrySet()) {
                            String str2 = (String) entry2.getKey();
                            if (!zp8.G(str2, "Content-Type") && !zp8.G(str2, "Content-Length") && !zp8.G(str2, "Set-Cookie")) {
                                linkedHashMap.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(r65.g0(linkedHashMap.size()));
                        for (Object obj : linkedHashMap.entrySet()) {
                            linkedHashMap2.put(((Map.Entry) obj).getKey(), i81.Q0((Iterable) ((Map.Entry) obj).getValue(), ", ", null, null, null, 62));
                        }
                        int i2 = kg7VarE.h0;
                        String str3 = kg7VarE.Z;
                        if (str3.length() == 0) {
                            str3 = "OK";
                        }
                        WebResourceResponse webResourceResponse = new WebResourceResponse(str, "utf-8", i2, str3, linkedHashMap2, new ByteArrayInputStream(bArrJ));
                        kg7VarE.close();
                        return webResourceResponse;
                    } finally {
                    }
                } catch (Exception e) {
                    if ((e instanceof UnknownHostException) || (e instanceof ConnectException)) {
                        ed1Var.X(z93.a);
                    }
                }
            }
        }
        return null;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        webView.getClass();
        webResourceRequest.getClass();
        String host = webResourceRequest.getUrl().getHost();
        if (host == null) {
            host = "";
        }
        if (tt3.o0(webResourceRequest.getUrl().getScheme(), "https")) {
            return (host.equals("spotify.com") || zp8.F(host, ".spotify.com", false)) ? false : true;
        }
        return true;
    }
}
