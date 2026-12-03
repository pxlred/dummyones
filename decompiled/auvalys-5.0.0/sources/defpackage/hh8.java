package defpackage;

import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hh8 extends WebChromeClient {
    public final /* synthetic */ a86 a;

    public hh8(a86 a86Var) {
        this.a = a86Var;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        webView.getClass();
        this.a.i(i / 100.0f);
    }
}
