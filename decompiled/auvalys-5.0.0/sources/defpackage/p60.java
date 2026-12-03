package defpackage;

import android.webkit.WebView;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p60 implements j42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zq5 b;

    public /* synthetic */ p60(zq5 zq5Var, byte b) {
        this.a = b;
        this.b = zq5Var;
    }

    @Override // defpackage.j42
    public final void a() {
        byte b = this.a;
        zq5 zq5Var = this.b;
        switch (b) {
            case 0:
                d70 d70Var = (d70) zq5Var.getValue();
                if (d70Var != null && d70Var.b.decrementAndGet() == 0) {
                    d70Var.a.recycle();
                    break;
                }
                break;
            case 1:
                ((f13) zq5Var.getValue()).a();
                break;
            default:
                WebView webView = (WebView) zq5Var.getValue();
                if (webView != null) {
                    webView.destroy();
                    break;
                }
                break;
        }
    }
}
