package com.auvalys.music.feature.account.auvalys;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.auvalys.music.MainActivity;
import defpackage.bn;
import defpackage.bq;
import defpackage.ek1;
import defpackage.f20;
import defpackage.g20;
import defpackage.h20;
import defpackage.o20;
import defpackage.p50;
import defpackage.rp8;
import defpackage.rr5;
import defpackage.tg7;
import defpackage.y76;
import defpackage.zp8;
import java.net.URLDecoder;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class AuthDoneActivity extends Activity {
    /* JADX WARN: Removed duplicated region for block: B:15:0x003b A[EDGE_INSN: B:108:0x003b->B:15:0x003b BREAK  A[LOOP:0: B:29:0x008e->B:111:0x008e], EDGE_INSN: B:109:0x003b->B:15:0x003b BREAK  A[LOOP:0: B:29:0x008e->B:111:0x008e], EDGE_INSN: B:110:0x003b->B:15:0x003b BREAK  A[LOOP:0: B:29:0x008e->B:111:0x008e], EDGE_INSN: B:15:0x003b->B:92:0x014f BREAK  A[LOOP:1: B:76:0x0123->B:90:0x0147]] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0156  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        Object f20Var;
        String string;
        int length;
        Object tg7Var;
        Object tg7Var2;
        super.onCreate(bundle);
        if (bundle == null) {
            p50 p50Var = p50.a;
            Context applicationContext = getApplicationContext();
            applicationContext.getClass();
            Intent intent = getIntent();
            String dataString = intent != null ? intent.getDataString() : null;
            bq bqVarD = y76.D(applicationContext);
            Base64.Encoder encoder = o20.a;
            h20 h20Var = h20.a;
            if (dataString == null || (string = rp8.D0(dataString).toString()) == null || string.length() > 4096 || !zp8.N(string, "auvalys://auth/done", true)) {
                f20Var = h20Var;
                if (!f20Var.equals(h20Var)) {
                    rr5.Y(bqVarD.b, null, null, new bn(bqVarD, f20Var, (ek1) null, (byte) 1), 3);
                }
            } else {
                String strW0 = rp8.w0(string.substring(19), '#');
                if (strW0.length() <= 0 || zp8.N(strW0, "?", false) || strW0.equals("/") || zp8.N(strW0, "/?", false)) {
                    String strT0 = rp8.t0('?', strW0, "");
                    HashMap map = new HashMap();
                    Iterator it = rp8.r0(strT0, new char[]{'&'}).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            String str = (String) it.next();
                            if (str.length() != 0) {
                                try {
                                    tg7Var = URLDecoder.decode(rp8.w0(str, '='), "UTF-8");
                                } catch (Throwable th) {
                                    tg7Var = new tg7(th);
                                }
                                if (tg7Var instanceof tg7) {
                                    tg7Var = null;
                                }
                                String str2 = (String) tg7Var;
                                if (str2 == null) {
                                    break;
                                }
                                try {
                                    tg7Var2 = URLDecoder.decode(rp8.t0('=', str, ""), "UTF-8");
                                } catch (Throwable th2) {
                                    tg7Var2 = new tg7(th2);
                                }
                                if (tg7Var2 instanceof tg7) {
                                    tg7Var2 = null;
                                }
                                String str3 = (String) tg7Var2;
                                if (str3 == null || map.put(str2, str3) != null) {
                                    break;
                                }
                            }
                        } else {
                            String str4 = (String) map.get("state");
                            if (str4 == null || str4.length() <= 0) {
                                str4 = null;
                            }
                            String str5 = (String) map.get("error");
                            if (str5 != null) {
                                f20Var = new g20(rp8.A0(64, str5), str4);
                            } else {
                                String str6 = (String) map.get("code");
                                if (str6 != null && str4 != null && 1 <= (length = str6.length()) && length < 513) {
                                    for (int i = 0; i < str6.length(); i++) {
                                        char cCharAt = str6.charAt(i);
                                        if ((Character.isLetterOrDigit(cCharAt) && cCharAt < 128) || cCharAt == '-' || cCharAt == '_' || cCharAt == '.' || cCharAt == '~') {
                                        }
                                    }
                                    f20Var = new f20(str6, str4);
                                }
                            }
                        }
                    }
                    f20Var = h20Var;
                    if (!f20Var.equals(h20Var)) {
                    }
                }
            }
        }
        try {
            startActivity(new Intent(this, (Class<?>) MainActivity.class).addFlags(603979776));
        } catch (Throwable unused) {
        }
        finish();
    }
}
