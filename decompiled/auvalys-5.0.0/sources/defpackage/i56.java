package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.Intent;
import android.webkit.WebView;
import android.widget.Toast;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class i56 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ i56(f13 f13Var, la1 la1Var, List list, g9 g9Var) {
        this.X = (byte) 4;
        this.Y = f13Var;
        this.Z = list;
        this.h0 = g9Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        Object jk7Var;
        Object tg7Var;
        String strC;
        byte b = 0;
        byte b2 = 1;
        ek1 ek1Var = null;
        switch (this.X) {
            case 0:
                ((h13) this.Y).b(new hh5((String) this.Z, (ArrayList) this.h0, false));
                break;
            case 1:
                f13 f13Var = (f13) this.Y;
                Context context = (Context) this.Z;
                oc9 oc9Var = (oc9) this.h0;
                f13Var.a();
                String str = oc9Var.a;
                str.getClass();
                String strConcat = "https://music.youtube.com/watch?v=".concat(str);
                String str2 = oc9Var.b;
                context.getClass();
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", strConcat);
                if (str2 != null) {
                    intent.putExtra("android.intent.extra.SUBJECT", str2);
                }
                try {
                    context.startActivity(Intent.createChooser(intent, null).addFlags(268435456));
                } catch (Throwable unused) {
                }
                break;
            case 2:
                f13 f13Var2 = (f13) this.Y;
                wp7 wp7Var = (wp7) this.Z;
                ArrayList arrayList = (ArrayList) this.h0;
                f13Var2.a();
                l0 l0Var = wp7Var.e;
                String str3 = ((fv) arrayList.get(0)).b;
                str3.getClass();
                if (zp8.N(str3, "local:", false)) {
                    Map mapSingletonMap = Collections.singletonMap("id", str3);
                    mapSingletonMap.getClass();
                    jk7Var = new kk7("local_artist", mapSingletonMap);
                } else {
                    jk7Var = new jk7(str3);
                }
                l0Var.b(jk7Var);
                break;
            case 3:
                aj0 aj0Var = (aj0) this.Y;
                Context context2 = (Context) this.Z;
                b86 b86Var = (b86) this.h0;
                aj0Var.c1(dg6.n, Integer.valueOf(b86Var.h()));
                Toast.makeText(context2, context2.getString(R.string.playback_sleep_default_saved, Integer.valueOf(b86Var.h())), 0).show();
                break;
            case 4:
                f13 f13Var3 = (f13) this.Y;
                List list = (List) this.Z;
                g9 g9Var = (g9) this.h0;
                f13Var3.a();
                oh6 oh6VarX = o42.x("tempo", list);
                if (oh6VarX != null) {
                    try {
                        oh6VarX.d.b(g9Var);
                    } catch (Throwable unused2) {
                    }
                } else {
                    rf6 rf6Var = rf6.a;
                    rf6.b(pf6.Y);
                }
                break;
            case 5:
                Context context3 = (Context) this.Y;
                fk6 fk6Var = (fk6) this.Z;
                List list2 = (List) this.h0;
                nl6 nl6Var = nl6.a;
                nl6.a();
                String str4 = fk6Var.b;
                if (list2 == null) {
                    list2 = ge2.X;
                }
                String strF = zg5.f(str4, list2);
                context3.getClass();
                Intent intent2 = new Intent("android.intent.action.SEND");
                intent2.setType("text/plain");
                intent2.putExtra("android.intent.extra.TEXT", strF);
                if (str4 != null) {
                    intent2.putExtra("android.intent.extra.SUBJECT", str4);
                }
                try {
                    context3.startActivity(Intent.createChooser(intent2, null).addFlags(268435456));
                } catch (Throwable unused3) {
                }
                break;
            case 6:
                Context context4 = (Context) this.Y;
                String str5 = (String) this.Z;
                fk6 fk6Var2 = (fk6) this.h0;
                nl6 nl6Var2 = nl6.a;
                nl6.a();
                str5.getClass();
                String strConcat2 = "https://music.youtube.com/playlist?list=".concat(str5);
                String str6 = fk6Var2.b;
                context4.getClass();
                Intent intent3 = new Intent("android.intent.action.SEND");
                intent3.setType("text/plain");
                intent3.putExtra("android.intent.extra.TEXT", strConcat2);
                if (str6 != null) {
                    intent3.putExtra("android.intent.extra.SUBJECT", str6);
                }
                try {
                    context4.startActivity(Intent.createChooser(intent3, null).addFlags(268435456));
                } catch (Throwable unused4) {
                }
                break;
            case 7:
                w69 w69Var = (w69) this.Y;
                zq5 zq5Var = (zq5) this.Z;
                zq5 zq5Var2 = (zq5) this.h0;
                zq5Var.setValue(w69Var.a);
                zq5Var2.setValue(w69Var.b);
                break;
            case 8:
                j27 j27Var = (j27) this.Y;
                co7 co7Var = (co7) this.Z;
                io7 io7Var = (io7) this.h0;
                r81 r81Var = j27Var.f;
                try {
                    t.A((File) r81Var.Z, ((p34) r81Var.Y).c(co7.Companion.serializer(), co7Var));
                } catch (Throwable unused5) {
                }
                break;
            case 9:
                z83 z83Var = (z83) this.Y;
                im1 im1Var = (im1) this.Z;
                s47 s47Var = (s47) this.h0;
                ((de6) z83Var).a(6);
                rr5.Y(im1Var, null, null, new f47(s47Var, ek1Var, b2), 3);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                z83 z83Var2 = (z83) this.Y;
                Context context5 = (Context) this.Z;
                fc5 fc5Var = (fc5) this.h0;
                ((de6) z83Var2).a(6);
                tt3.M0(context5, fc5Var);
                break;
            case DictionaryEntry.READING /* 11 */:
                ta7 ta7Var = (ta7) this.Y;
                String str7 = (String) this.Z;
                zq5 zq5Var3 = (zq5) this.h0;
                if (ta7Var != null) {
                    str7.getClass();
                    w22.g = str7;
                    w22.h = ta7Var;
                    zq5Var3.setValue(Boolean.TRUE);
                }
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                p97 p97Var = (p97) this.Y;
                zq5 zq5Var4 = (zq5) this.Z;
                zq5 zq5Var5 = (zq5) this.h0;
                String str8 = (String) zq5Var4.getValue();
                String str9 = p97Var.a;
                if (!tt3.o0(str8, str9)) {
                    zq5Var4.setValue(str9);
                    zq5Var5.setValue(Boolean.FALSE);
                }
                break;
            case 13:
                bq bqVar = (bq) this.Y;
                zq5 zq5Var6 = (zq5) this.Z;
                za7 za7Var = (za7) this.h0;
                zq5Var6.setValue(null);
                rr5.Y(bqVar.b, null, null, new sb7(bqVar, za7Var, (ek1) null), 3);
                break;
            case 14:
                rr5.Y((im1) this.Y, null, null, new ub7((v13) this.Z, (qb7) this.h0, ek1Var, b), 3);
                break;
            case 15:
                Context context6 = (Context) this.Y;
                xa7 xa7Var = (xa7) this.Z;
                u55 u55Var = (u55) this.h0;
                dj9 dj9Var = dj9.a;
                context6.getClass();
                if (st3.m(context6, "android.permission.RECORD_AUDIO") != 0) {
                    try {
                        u55Var.T("android.permission.RECORD_AUDIO");
                        tg7Var = dj9Var;
                    } catch (Throwable th) {
                        tg7Var = new tg7(th);
                    }
                    if (ug7.a(tg7Var) != null) {
                        db7 db7Var = db7.X;
                        xa7Var.a();
                        xa7Var.b(new kb7(db7Var));
                        break;
                    }
                } else {
                    xa7Var.c();
                    break;
                }
                break;
            case 16:
                aj0 aj0Var2 = (aj0) this.Y;
                tb9 tb9Var = (tb9) this.Z;
                Object obj = (Set) this.h0;
                du6 du6Var = p25.p;
                if (tb9Var == tb9.X) {
                    obj = le2.X;
                }
                aj0Var2.c1(du6Var, obj);
                break;
            case 17:
                xu2 xu2Var = (xu2) this.Y;
                wp7 wp7Var2 = (wp7) this.Z;
                if (((Boolean) ((zq5) this.h0).getValue()).booleanValue()) {
                    xu2.a(xu2Var);
                } else if (wp7Var2 != null) {
                    wp7Var2.f.a();
                }
                break;
            case 18:
                tr7 tr7Var = (tr7) this.Y;
                zq5 zq5Var7 = (zq5) this.Z;
                kv2 kv2Var = (kv2) this.h0;
                zq5Var7.setValue("");
                tr7Var.l("");
                try {
                    kv2.a(kv2Var);
                } catch (Throwable unused6) {
                }
                break;
            case 19:
                zq5 zq5Var8 = (zq5) this.Y;
                f13 f13Var4 = (f13) this.Z;
                f13 f13Var5 = (f13) this.h0;
                zq5Var8.setValue(Boolean.FALSE);
                s57.n(f13Var4, f13Var5);
                break;
            case 20:
                ((h13) this.Y).b(new ch5(new ll((bq) this.Z, (ArrayList) this.h0, ek1Var, (byte) 13), true));
                break;
            case 21:
                xu2 xu2Var2 = (xu2) this.Y;
                wp7 wp7Var3 = (wp7) this.Z;
                uz7 uz7Var = (uz7) this.h0;
                xu2.a(xu2Var2);
                wp7Var3.e.b(new pk7(uz7Var.a, 2));
                break;
            case 22:
                f13 f13Var6 = (f13) this.Y;
                s28 s28Var = (s28) this.Z;
                Context context7 = (Context) this.h0;
                f13Var6.a();
                ConcurrentHashMap concurrentHashMap = oj6.a;
                String str10 = s28Var.a;
                String str11 = s28Var.b;
                hr7 hr7Var = hr7.a;
                String strF2 = hr7Var.f();
                String strConcat3 = (strF2 == null || (strC = hr7Var.c("link.playlist")) == null) ? null : strF2.concat(strC);
                String strConcat4 = strConcat3 != null ? strConcat3.concat(str10) : null;
                if (strConcat4 != null) {
                    String string = context7.getString(R.string.share_pl_text, str11, strConcat4);
                    string.getClass();
                    Intent intent4 = new Intent("android.intent.action.SEND");
                    intent4.setType("text/plain");
                    intent4.putExtra("android.intent.extra.TEXT", string);
                    if (str11 != null) {
                        intent4.putExtra("android.intent.extra.SUBJECT", str11);
                    }
                    try {
                        context7.startActivity(Intent.createChooser(intent4, null).addFlags(268435456));
                    } catch (Throwable unused7) {
                    }
                }
                break;
            case 23:
                m28 m28Var = (m28) this.Y;
                wp7 wp7Var4 = (wp7) this.Z;
                Context context8 = (Context) this.h0;
                String str12 = (String) m28Var.e.getValue();
                if (str12 != null) {
                    l0 l0Var2 = wp7Var4.e;
                    Map mapSingletonMap2 = Collections.singletonMap("id", str12);
                    mapSingletonMap2.getClass();
                    l0Var2.b(new kk7("playlist", mapSingletonMap2));
                } else {
                    qh2 qh2Var = new qh2(context8, wp7Var4, b2);
                    l lVar = new l(context8, (byte) 14);
                    k28 k28Var = (k28) m28Var.d.getValue();
                    j28 j28Var = k28Var instanceof j28 ? (j28) k28Var : null;
                    if (j28Var != null && !((Boolean) m28Var.f.getValue()).booleanValue()) {
                        m28Var.c(true);
                        rr5.Y(m28Var.b.b, null, null, new pv(m28Var, j28Var, qh2Var, lVar, (ek1) null), 3);
                    }
                }
                break;
            case 24:
                zq5 zq5Var9 = (zq5) this.Y;
                wp7 wp7Var5 = (wp7) this.Z;
                zq5 zq5Var10 = (zq5) this.h0;
                WebView webView = (WebView) zq5Var9.getValue();
                if (webView == null || !webView.canGoBack() || ((Boolean) zq5Var10.getValue()).booleanValue()) {
                    wp7Var5.f.a();
                } else {
                    webView.goBack();
                }
                break;
            case 25:
                zq5 zq5Var11 = (zq5) this.Y;
                a86 a86Var = (a86) this.Z;
                zq5 zq5Var12 = (zq5) this.h0;
                Boolean bool = Boolean.FALSE;
                zq5Var11.setValue(bool);
                a86Var.i(0.0f);
                zq5Var12.setValue(bool);
                break;
            case 26:
                sh8 sh8Var = (sh8) this.Y;
                wp7 wp7Var6 = (wp7) this.Z;
                qh8 qh8Var = (qh8) this.h0;
                ig8 ig8Var = k.e;
                if (ig8Var == null) {
                    qi0.p("Spotify not started");
                    break;
                } else {
                    ig8Var.k = null;
                    if (sh8Var == sh8.h0) {
                        um2.t("spotify_signin", wp7Var6.e);
                    } else {
                        qh8Var.e();
                    }
                    break;
                }
            case 27:
                h13 h13Var = (h13) this.Y;
                ob6 ob6Var = (ob6) this.Z;
                ((zq5) this.h0).setValue(Boolean.FALSE);
                h13Var.b(ob6Var);
                break;
            case 28:
                x13 x13Var = (x13) this.Y;
                zq5 zq5Var13 = (zq5) this.Z;
                zq5 zq5Var14 = (zq5) this.h0;
                Boolean bool2 = Boolean.FALSE;
                zq5Var13.setValue(bool2);
                x13Var.d(null, bool2, ((am8) zq5Var14.getValue()).a());
                break;
            default:
                rr5.Y((im1) this.Y, null, null, new ub7(this.Z, this.h0, ek1Var, (byte) 21), 3);
                break;
        }
        return dj9.a;
    }

    public /* synthetic */ i56(Object obj, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
    }
}
