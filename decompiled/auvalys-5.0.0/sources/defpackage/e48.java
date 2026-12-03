package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.webkit.CookieManager;
import android.webkit.WebView;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e48 extends vt8 implements v13 {
    public String i0;
    public pu0 j0;
    public int k0;
    public byte l0;
    public /* synthetic */ Object m0;
    public final /* synthetic */ WebView n0;
    public final /* synthetic */ Context o0;
    public final /* synthetic */ bq p0;
    public final /* synthetic */ zq5 q0;
    public final /* synthetic */ zq5 r0;
    public final /* synthetic */ im1 s0;
    public final /* synthetic */ wp7 t0;
    public final /* synthetic */ zq5 u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e48(WebView webView, Context context, bq bqVar, zq5 zq5Var, zq5 zq5Var2, im1 im1Var, wp7 wp7Var, zq5 zq5Var3, ek1 ek1Var) {
        super(2, ek1Var);
        this.n0 = webView;
        this.o0 = context;
        this.p0 = bqVar;
        this.q0 = zq5Var;
        this.r0 = zq5Var2;
        this.s0 = im1Var;
        this.t0 = wp7Var;
        this.u0 = zq5Var3;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((e48) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        e48 e48Var = new e48(this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, this.t0, this.u0, ek1Var);
        e48Var.m0 = obj;
        return e48Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:15|16|28|97|29|33|(1:35)|36|(12:38|(1:40)(1:41)|(1:48)|49|(1:51)(1:52)|(1:59)|60|(1:62)(1:63)|(1:70)(1:69)|71|78|(0)(0))(2:72|73)) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0085, code lost:
    
        if (r11 == r4) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a1, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a2, code lost:
    
        r0 = new defpackage.tg7(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0128, code lost:
    
        if (defpackage.s38.z0(500, r20) != r4) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x017a, code lost:
    
        if (r0 == r4) goto L85;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x014f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x0128 -> B:76:0x012b). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object tg7Var;
        Object obj2;
        int i;
        pu0 pu0Var;
        Object objX0;
        Object objO;
        String cookie;
        String strA;
        String strA2;
        String strA3;
        Integer numO;
        dj9 dj9Var = dj9.a;
        Object obj3 = (im1) this.m0;
        jm1 jm1Var = jm1.X;
        byte b = this.l0;
        try {
        } catch (Throwable th) {
            tg7Var = new tg7(th);
            obj2 = obj3;
        }
        if (b == 0) {
            x32.R(obj);
            i = 0;
            if (i < 20) {
            }
        } else if (b == 1) {
            i = this.k0;
            cookie = this.i0;
            x32.R(obj);
            objO = obj;
            String str = cookie;
            int i2 = i;
            String str2 = (String) objO;
            t24 t24Var = u24.d;
            ww6 ww6Var = t24Var.b;
            Object objD = t24Var.d((String) t24Var.b(np8.a, str2));
            objD.getClass();
            Object tg7Var2 = (x34) objD;
            if (tg7Var2 instanceof tg7) {
                tg7Var2 = null;
            }
            x34 x34Var = (x34) tg7Var2;
            if (x34Var != null) {
                Object obj4 = x34Var.get("v");
                c44 c44Var = obj4 instanceof c44 ? (c44) obj4 : null;
                if (c44Var == null || (strA = c44Var.a()) == null || strA.length() <= 0) {
                    strA = null;
                }
                Object obj5 = x34Var.get("d");
                c44 c44Var2 = obj5 instanceof c44 ? (c44) obj5 : null;
                if (c44Var2 == null || (strA2 = c44Var2.a()) == null || strA2.length() <= 0) {
                    strA2 = null;
                }
                Object obj6 = x34Var.get("s");
                c44 c44Var3 = obj6 instanceof c44 ? (c44) obj6 : null;
                pu0Var = new pu0((c44Var3 == null || (strA3 = c44Var3.a()) == null || (numO = zp8.O(10, strA3)) == null) ? 0 : numO.intValue(), str, strA, strA2);
                this.q0.setValue(Boolean.FALSE);
                if (pu0Var != null) {
                }
            } else {
                i = i2;
                this.m0 = obj3;
                this.i0 = null;
                this.k0 = i;
                this.l0 = (byte) 2;
            }
        } else {
            if (b != 2) {
                if (b != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Object obj7 = this.j0;
                x32.R(obj);
                objX0 = obj;
                obj3 = obj7;
                tg7Var = (List) objX0;
                obj2 = obj3;
                pu0 pu0Var2 = obj2;
                Object obj8 = ge2.X;
                if (tg7Var instanceof tg7) {
                    tg7Var = obj8;
                }
                List list = (List) tg7Var;
                if (list.size() > 1) {
                    this.r0.setValue(new g48(list, pu0Var2));
                } else {
                    im1 im1Var = this.s0;
                    zq5 zq5Var = this.r0;
                    bq bqVar = this.p0;
                    Context context = this.o0;
                    wp7 wp7Var = this.t0;
                    zq5 zq5Var2 = this.u0;
                    t5 t5Var = (t5) i81.L0(list);
                    zq5Var.setValue(i48.a);
                    rr5.Y(im1Var, null, null, new v20(bqVar, pu0Var2, t5Var, context, wp7Var, zq5Var2, zq5Var, null, (byte) 3), 3);
                }
                return dj9Var;
            }
            i = this.k0;
            x32.R(obj);
            i++;
            if (i < 20) {
                cookie = CookieManager.getInstance().getCookie("https://music.youtube.com");
                if (cookie == null) {
                    cookie = "";
                }
                if (rp8.R(cookie, "SAPISID", false)) {
                    WebView webView = this.n0;
                    this.m0 = obj3;
                    this.i0 = cookie;
                    this.k0 = i;
                    this.l0 = (byte) 1;
                    dt0 dt0Var = new dt0(1, a52.N(this));
                    dt0Var.q();
                    webView.evaluateJavascript("(function(){try{return JSON.stringify({v:ytcfg.get('VISITOR_DATA')||'',d:ytcfg.get('DATASYNC_ID')||'',s:String(ytcfg.get('SESSION_INDEX')||'0')})}catch(e){return ''}})()", new cy4(dt0Var, (byte) 1));
                    objO = dt0Var.o();
                } else {
                    this.m0 = obj3;
                    this.i0 = null;
                    this.k0 = i;
                    this.l0 = (byte) 2;
                }
                return jm1Var;
            }
            pu0Var = null;
            this.q0.setValue(Boolean.FALSE);
            if (pu0Var != null) {
                zq5 zq5Var3 = this.r0;
                String string = this.o0.getString(R.string.account_read_failed);
                string.getClass();
                zq5Var3.setValue(new h48(string));
                return dj9Var;
            }
            wq3 wq3Var = (wq3) this.p0.f.X;
            wq3Var.d = pu0Var.a;
            wq3Var.g = pu0Var.d;
            wq3Var.h = pu0Var.c;
            bq bqVar2 = this.p0;
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            d48 d48Var = new d48(bqVar2, null, (byte) 0);
            this.m0 = null;
            this.i0 = null;
            this.j0 = pu0Var;
            this.l0 = (byte) 3;
            objX0 = rr5.x0(mw1Var, d48Var, this);
            obj3 = pu0Var;
        }
    }
}
