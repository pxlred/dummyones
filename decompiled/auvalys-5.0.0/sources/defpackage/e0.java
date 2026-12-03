package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.TextureView;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e0 implements j42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public e0(k42 k42Var, Context context, v43 v43Var) {
        this.a = (byte) 8;
        this.b = context;
        this.c = v43Var;
    }

    @Override // defpackage.j42
    public final void a() throws Exception {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Window window = (Window) obj2;
                if (window != null) {
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    Float f = (Float) obj;
                    attributes.screenBrightness = f != null ? f.floatValue() : -1.0f;
                    window.setAttributes(attributes);
                    break;
                }
                break;
            case 1:
                ((ei4) obj2).f((xm) obj);
                break;
            case 2:
                b31 b31Var = (b31) obj2;
                b31Var.i = null;
                b31Var.j = null;
                TextureView textureView = (TextureView) obj;
                y21 y21Var = b31Var.m;
                y21 y21Var2 = b31Var.l;
                Handler handler = b31Var.b;
                el2 el2Var = b31Var.c;
                if (el2Var != null) {
                    el2Var.V(false);
                    if (b31Var.f == textureView) {
                        el2Var.B1();
                        if (textureView == el2Var.W) {
                            el2Var.B1();
                            el2Var.k1();
                            el2Var.u1(null);
                            el2Var.h1(0, 0);
                        }
                        b31Var.f = null;
                    }
                    handler.removeCallbacks(y21Var2);
                    handler.removeCallbacks(y21Var);
                    handler.postDelayed(y21Var2, 8000L);
                    handler.postDelayed(y21Var, 90000L);
                    break;
                }
                break;
            case 3:
                Activity activity = (Activity) obj2;
                td1 td1Var = activity instanceof td1 ? (td1) activity : null;
                if (td1Var != null) {
                    td1Var.p0.remove((sq) obj);
                    break;
                }
                break;
            case 4:
                ((b80) obj2).b((pe1) obj);
                break;
            case 5:
                xq2 xq2Var = (xq2) obj;
                boolean[] zArr = (boolean[]) obj2;
                if (zArr[0]) {
                    xq2Var.b.i(xq2Var.b.h() - 1);
                }
                zArr[0] = false;
                break;
            case 6:
                ej6 ej6Var = (ej6) obj2;
                if (ej6Var.l == ((by1) obj)) {
                    ej6Var.l = null;
                    break;
                }
                break;
            case 7:
                ((ei4) obj2).f((n43) obj);
                break;
            case 8:
                try {
                    ((Context) obj2).unregisterReceiver((v43) obj);
                    break;
                } catch (Throwable unused) {
                    return;
                }
            case 9:
                ((wp3) obj2).a.j((up3) obj);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((bc4) obj2).Z.k(obj);
                break;
            case DictionaryEntry.READING /* 11 */:
                ((bi4) obj2).g().f((xm) obj);
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                u45 u45Var = (u45) obj2;
                if (u45Var.h == ((p05) obj)) {
                    u45Var.h = null;
                    break;
                }
                break;
            case 13:
                ((b80) obj2).b((we1) obj);
                break;
            case 14:
                ((ei4) obj2).f((u) obj);
                break;
            case 15:
                iq2 iq2Var = (iq2) obj2;
                obj.getClass();
                if (iq2Var.a == obj) {
                    iq2Var.a = null;
                    iq2Var.b.setValue(Boolean.FALSE);
                    break;
                }
                break;
            case 16:
                ((bi4) obj2).g().f((u) obj);
                break;
            case 17:
                jw7 jw7Var = (jw7) obj2;
                if (jw7Var.b == ((pv7) obj)) {
                    jw7Var.b = null;
                    jw7Var.a.setValue(null);
                    break;
                }
                break;
            case 18:
                zq5 zq5Var = (zq5) obj2;
                gv6 gv6Var = (gv6) zq5Var.getValue();
                if (gv6Var != null) {
                    fv6 fv6Var = new fv6(gv6Var);
                    aq5 aq5Var = (aq5) obj;
                    if (aq5Var != null) {
                        aq5Var.b(fv6Var);
                    }
                    zq5Var.setValue(null);
                    break;
                }
                break;
            case 19:
                ((g79) obj2).c.remove((h13) obj);
                break;
            case 20:
                ((oe9) obj2).k.remove((oe9) obj);
                break;
            case 21:
                oe9 oe9Var = (oe9) obj2;
                ge9 ge9Var = (ge9) ((he9) obj).b.getValue();
                if (ge9Var != null) {
                    oe9Var.j.remove(ge9Var.X);
                    break;
                }
                break;
            case 22:
                ((ne9) obj2).j.remove((le9) obj);
                break;
            case 23:
                ((ei4) obj2).f((xm) obj);
                break;
            case 24:
                el2 el2Var2 = (el2) obj2;
                el2Var2.p0((qs9) obj);
                el2Var2.i1();
                break;
            case 25:
                el2 el2Var3 = (el2) obj2;
                TextureView textureView2 = (TextureView) obj;
                el2Var3.B1();
                if (textureView2 == el2Var3.W) {
                    el2Var3.B1();
                    el2Var3.k1();
                    el2Var3.u1(null);
                    el2Var3.h1(0, 0);
                    break;
                }
                break;
            default:
                f0a f0aVar = (f0a) obj2;
                View view = (View) obj;
                int i = f0aVar.t - 1;
                f0aVar.t = i;
                if (i == 0) {
                    int i2 = au9.a;
                    vt9.b(view, null);
                    hz9.a(view, null);
                    view.removeOnAttachStateChangeListener(f0aVar.u);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ e0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
