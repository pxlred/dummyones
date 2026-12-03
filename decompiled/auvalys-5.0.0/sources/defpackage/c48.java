package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c48 extends WebViewClient {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ zq5 b;
    public final /* synthetic */ im1 c;
    public final /* synthetic */ zq5 d;
    public final /* synthetic */ zq5 e;
    public final /* synthetic */ wp7 f;
    public final /* synthetic */ Context g;
    public final /* synthetic */ zq5 h;
    public final /* synthetic */ Object i;

    public c48(zq5 zq5Var, im1 im1Var, zq5 zq5Var2, zq5 zq5Var3, wp7 wp7Var, Context context, zq5 zq5Var4, zq5 zq5Var5) {
        this.b = zq5Var;
        this.c = im1Var;
        this.d = zq5Var2;
        this.e = zq5Var3;
        this.f = wp7Var;
        this.g = context;
        this.h = zq5Var4;
        this.i = zq5Var5;
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        switch (this.a) {
            case 1:
                webView.getClass();
                ih8.b(this.b, this.c, this.d, this.e, this.f, this.g, str);
                break;
            default:
                super.doUpdateVisitedHistory(webView, str, z);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageCommitVisible(WebView webView, String str) {
        switch (this.a) {
            case 1:
                webView.getClass();
                this.h.setValue(Boolean.TRUE);
                break;
            default:
                super.onPageCommitVisible(webView, str);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        switch (this.a) {
            case 0:
                webView.getClass();
                this.d.setValue(Boolean.valueOf(webView.canGoBack()));
                zq5 zq5Var = this.b;
                if (((n48) zq5Var.getValue()) instanceof k48) {
                    zq5Var.setValue(l48.a);
                }
                if (tt3.o0(str != null ? Uri.parse(str).getHost() : null, "music.youtube.com") && !(((n48) zq5Var.getValue()) instanceof g48) && !(((n48) zq5Var.getValue()) instanceof i48)) {
                    bq bqVar = (bq) this.i;
                    zq5 zq5Var2 = this.e;
                    if (!((Boolean) zq5Var2.getValue()).booleanValue()) {
                        zq5Var2.setValue(Boolean.TRUE);
                        zq5Var.setValue(m48.a);
                        Context context = this.g;
                        im1 im1Var = this.c;
                        rr5.Y(im1Var, null, null, new e48(webView, context, bqVar, zq5Var2, zq5Var, im1Var, this.f, this.h, null), 3);
                        break;
                    }
                }
                break;
            default:
                webView.getClass();
                this.h.setValue(Boolean.TRUE);
                ih8.b(this.b, this.c, this.d, this.e, this.f, this.g, str);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        byte b = this.a;
        webView.getClass();
        switch (b) {
            case 0:
                zq5 zq5Var = this.b;
                if (((n48) zq5Var.getValue()) instanceof j48) {
                    zq5Var.setValue(k48.a);
                    break;
                }
                break;
            default:
                ih8.b(this.b, this.c, this.d, this.e, this.f, this.g, str);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        byte b = this.a;
        webView.getClass();
        webResourceRequest.getClass();
        webResourceError.getClass();
        switch (b) {
            case 0:
                if (webResourceRequest.isForMainFrame()) {
                    this.b.setValue(j48.a);
                    break;
                }
                break;
            default:
                if (webResourceRequest.isForMainFrame() && !((Boolean) this.d.getValue()).booleanValue()) {
                    ((zq5) this.i).setValue(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        String host;
        byte b = this.a;
        boolean z = false;
        webView.getClass();
        webResourceRequest.getClass();
        switch (b) {
            case 0:
                String scheme = webResourceRequest.getUrl().getScheme();
                if (scheme != null) {
                    int iHashCode = scheme.hashCode();
                    if (iHashCode != 3213448) {
                        if (iHashCode == 99617003 && scheme.equals("https")) {
                            return false;
                        }
                    } else if (scheme.equals("http")) {
                        return false;
                    }
                }
                return true;
            default:
                Uri url = webResourceRequest.getUrl();
                url.getClass();
                if (tt3.o0(url.getScheme(), "https") && (host = url.getHost()) != null) {
                    String lowerCase = host.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    List<String> list = ih8.a;
                    if (list == null || !list.isEmpty()) {
                        for (String str : list) {
                            if (!lowerCase.equals(str)) {
                                if (zp8.F(lowerCase, "." + str, false)) {
                                }
                            }
                            z = true;
                        }
                    }
                }
                return !z;
        }
    }

    public c48(zq5 zq5Var, zq5 zq5Var2, im1 im1Var, zq5 zq5Var3, Context context, bq bqVar, wp7 wp7Var, zq5 zq5Var4) {
        this.b = zq5Var;
        this.d = zq5Var2;
        this.c = im1Var;
        this.e = zq5Var3;
        this.g = context;
        this.i = bqVar;
        this.f = wp7Var;
        this.h = zq5Var4;
    }
}
