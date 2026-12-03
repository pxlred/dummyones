package defpackage;

import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xu implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ xu(int i, ca9 ca9Var, f13 f13Var) {
        this.X = (byte) 10;
        this.Y = i;
        this.Z = ca9Var;
        this.h0 = f13Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        Object objX1;
        switch (this.X) {
            case 0:
                uv uvVar = (uv) this.Z;
                boolean z = this.Y;
                String str = (String) this.h0;
                boolean z2 = !z;
                uvVar.i.setValue(Boolean.valueOf(z2));
                e86 e86Var = uvVar.e;
                iv ivVar = (iv) e86Var.getValue();
                e86Var.setValue(ivVar != null ? iv.a(ivVar, null, z2, 447) : null);
                iv ivVar2 = (iv) e86Var.getValue();
                ck1 ck1Var = uvVar.b.b;
                px1 px1Var = w32.a;
                rr5.Y(ck1Var, mw1.Z, null, new tv(ivVar2, uvVar, str, z2, null), 2);
                return dj9.a;
            case 1:
                return Float.valueOf(this.Y ? sp8.v((wb4) this.Z) : sp8.u((k94) this.h0));
            case 2:
                boolean z3 = this.Y;
                ya4 ya4Var = (ya4) this.Z;
                String str2 = (String) this.h0;
                if (z3) {
                    xb5 xb5Var = (xb5) ya4Var.X;
                    synchronized (((jm8) xb5Var.f)) {
                    }
                }
                return dj9.a;
            case 3:
                ((u15) this.Z).l = !this.Y && ((ri9) this.h0) == null;
                return dj9.a;
            case 4:
                boolean z4 = this.Y;
                m24 m24Var = (m24) this.Z;
                h13 h13Var = (h13) this.h0;
                if (!z4 && m24Var != null) {
                    h13Var.b(m24Var);
                }
                return dj9.a;
            case 5:
                bq bqVar = (bq) this.Z;
                rr5.Y(bqVar.b, null, null, new ll6((String) this.h0, bqVar, this.Y, null, (byte) 0), 3);
                return dj9.a;
            case 6:
                h13 h13Var2 = (h13) this.Z;
                boolean z5 = this.Y;
                List list = (List) this.h0;
                if (z5) {
                    objX1 = le2.X;
                } else {
                    ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(((s27) it.next()).a));
                    }
                    objX1 = i81.x1(arrayList);
                }
                h13Var2.b(objX1);
                return dj9.a;
            case 7:
                z83 z83Var = (z83) this.Z;
                boolean z6 = this.Y;
                f13 f13Var = (f13) this.h0;
                ((de6) z83Var).a(z6 ? 22 : 21);
                f13Var.a();
                return dj9.a;
            case 8:
                boolean z7 = this.Y;
                wp7 wp7Var = (wp7) this.Z;
                ArrayList arrayList2 = (ArrayList) this.h0;
                th6 th6Var = wp7Var.b;
                if (z7) {
                    th6Var.u();
                } else {
                    th6.j(th6Var, arrayList2, 0, 4);
                }
                return dj9.a;
            case 9:
                boolean z8 = this.Y;
                zq5 zq5Var = (zq5) this.Z;
                zq5 zq5Var2 = (zq5) this.h0;
                zq5Var.setValue(k48.a);
                WebView webView = (WebView) zq5Var2.getValue();
                if (webView != null) {
                    webView.loadUrl(z8 ? "https://music.youtube.com" : "https://accounts.google.com/ServiceLogin?continue=https://music.youtube.com");
                }
                return dj9.a;
            default:
                boolean z9 = this.Y;
                ca9 ca9Var = (ca9) this.Z;
                f13 f13Var2 = (f13) this.h0;
                if (z9 != ca9Var.j()) {
                    ca9Var.g(z9 ? 1 : 0);
                }
                f13Var2.a();
                return dj9.a;
        }
    }

    public /* synthetic */ xu(bq bqVar, String str, boolean z) {
        this.X = (byte) 5;
        this.Z = bqVar;
        this.h0 = str;
        this.Y = z;
    }

    public /* synthetic */ xu(Object obj, boolean z, Object obj2, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = z;
        this.h0 = obj2;
    }

    public /* synthetic */ xu(boolean z, Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = z;
        this.Z = obj;
        this.h0 = obj2;
    }
}
