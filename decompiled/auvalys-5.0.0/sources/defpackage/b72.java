package defpackage;

import android.content.Context;
import android.net.Uri;
import com.auvalys.music.playback.PlaybackService;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b72 implements qi6 {
    public static a72 b;
    public static el2 c;
    public static final b72 a = new b72();
    public static final ConcurrentHashMap d = new ConcurrentHashMap();

    public static void d(Context context, bq bqVar, fc5 fc5Var) {
        wc5 wc5Var;
        Uri uri;
        String string;
        if (fc5Var == null || (wc5Var = fc5Var.d) == null || (uri = wc5Var.n) == null || (string = uri.toString()) == null || !zp8.N(string, "http", false)) {
            return;
        }
        ck1 ck1Var = bqVar.b;
        px1 px1Var = w32.a;
        rr5.Y(ck1Var, mw1.Z, null, new x62(context, bqVar, string, (ek1) null), 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [tg7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String e(bq bqVar, String str) {
        String tg7Var;
        String strConcat;
        bqVar.getClass();
        str.getClass();
        ConcurrentHashMap concurrentHashMap = d;
        String str2 = (String) concurrentHashMap.get(str);
        if (str2 != null) {
            return str2;
        }
        try {
            tg7Var = (String) y06.f0(de2.X, new w52(bqVar, str, 0 == true ? 1 : 0, (byte) 1));
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        String str3 = tg7Var;
        if (str3 == null) {
            strConcat = "content://media/external/audio/media/".concat(rp8.m0(str, "local:"));
        } else {
            strConcat = (zp8.N(str3, "content://", false) || zp8.N(str3, "file://", false) || zp8.N(str3, "/", false)) ? str3 : null;
            if (strConcat == null) {
            }
        }
        concurrentHashMap.put(str, strConcat);
        return strConcat;
    }

    public static void f(bq bqVar, String str) {
        if (str == null || !zp8.N(str, "local:", false)) {
            l62 l62Var = l62.a;
            if (l62.m(str)) {
                return;
            }
            ck1 ck1Var = bqVar.b;
            px1 px1Var = w32.a;
            rr5.Y(ck1Var, mw1.Z, null, new y62(bqVar, null, str), 2);
        }
    }

    @Override // defpackage.qi6
    public final void a() {
        a72 a72Var = b;
        if (a72Var != null) {
            try {
                el2 el2Var = c;
                if (el2Var != null) {
                    el2Var.p0(a72Var);
                }
            } catch (Throwable unused) {
            }
        }
        b = null;
        c = null;
    }

    @Override // defpackage.qi6
    public final yr1 b(Context context, final bq bqVar, final yr1 yr1Var) {
        bqVar.getClass();
        yr1Var.getClass();
        final Context applicationContext = context.getApplicationContext();
        final bv1 bv1Var = new bv1(applicationContext);
        return new yr1() { // from class: w62
            @Override // defpackage.yr1
            public final as1 a() {
                return new xd4(applicationContext, bqVar, bv1Var, yr1Var);
            }
        };
    }

    @Override // defpackage.qi6
    public final void c(PlaybackService playbackService, bq bqVar, el2 el2Var) {
        c = el2Var;
        Context applicationContext = playbackService.getApplicationContext();
        a72 a72Var = new a72(el2Var, applicationContext, bqVar);
        b = a72Var;
        el2Var.m.a(a72Var);
        applicationContext.getClass();
        d(applicationContext, bqVar, el2Var.a());
        ck1 ck1Var = bqVar.b;
        px1 px1Var = w32.a;
        rr5.Y(ck1Var, mw1.Z, null, new z62(applicationContext, bqVar, null, (byte) 0), 2);
    }
}
