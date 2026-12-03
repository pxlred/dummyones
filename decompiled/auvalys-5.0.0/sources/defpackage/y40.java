package defpackage;

import ai.onnxruntime.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class y40 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ y40(bq bqVar, oc9 oc9Var, zq5 zq5Var, zq5 zq5Var2) {
        this.X = (byte) 27;
        this.Y = bqVar;
        this.Z = oc9Var;
        this.i0 = zq5Var;
        this.h0 = zq5Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [ek1] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r15v24, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r9v11, types: [int] */
    /* JADX WARN: Type inference failed for: r9v12, types: [int] */
    @Override // defpackage.f13
    public final Object a() {
        Activity activity;
        Object value;
        yg2 yg2Var;
        List listY;
        ArrayList arrayList;
        th6 th6VarA;
        th6 th6VarA2;
        byte b = this.X;
        xa2 xa2Var = xa2.NANOSECONDS;
        x42 x42Var = x42.Y;
        byte b2 = 2;
        ?? r9 = 0;
        z = false;
        boolean z = false;
        Activity activity2 = null;
        dj9 dj9Var = dj9.a;
        Object obj = this.i0;
        Object obj2 = this.h0;
        Object obj3 = this.Z;
        Object obj4 = this.Y;
        switch (b) {
            case 0:
                Context baseContext = (Context) obj4;
                l50 l50Var = (l50) obj3;
                f50 f50Var = (f50) obj2;
                zq5 zq5Var = (zq5) obj;
                while (true) {
                    if (baseContext instanceof Activity) {
                        activity = (Activity) baseContext;
                    } else if (baseContext instanceof ContextWrapper) {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                        baseContext.getClass();
                    } else {
                        activity = null;
                    }
                }
                if (activity != null) {
                    zq5Var.setValue(Boolean.TRUE);
                    p50 p50Var = p50.a;
                    p50.f(activity, l50Var, f50Var);
                }
                return dj9Var;
            case 1:
                Context context = (Context) obj4;
                bq bqVar = (bq) obj3;
                Uri uri = (Uri) obj2;
                e86 e86Var = c90.a;
                th6 th6Var = ((wp7) obj).b;
                context.getClass();
                bqVar.getClass();
                if (c90.a() == b90.X) {
                    c90.b(b90.Z);
                    rr5.Y(bqVar.b, null, null, new re(context, bqVar, uri, th6Var, (ek1) null), 3);
                }
                return dj9Var;
            case 2:
                go0 go0Var = (go0) obj2;
                Trace.beginSection("CameraFactoryAdapter#appComponent");
                long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                tp0 tp0Var = (tp0) ((sw8) go0Var.b).getValue();
                wn0 wn0Var = (wn0) go0Var.g;
                es0 es0Var = (es0) go0Var.f;
                tp0Var.getClass();
                wn0Var.getClass();
                w30 w30Var = new w30();
                w30Var.a = (Context) obj4;
                w30Var.b = (g30) obj3;
                w30Var.c = tp0Var;
                w30Var.d = (yq3) obj;
                w30Var.e = wn0Var;
                w30Var.f = es0Var;
                ir1 ir1Var = new ir1(w30Var);
                if (o32.P(3, "CXCP")) {
                    long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
                    ww1 ww1Var = ta2.Y;
                    Log.d("CXCP", "Created CameraFactoryAdapter in ".concat(String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{Double.valueOf(ta2.i(o32.c0(jElapsedRealtimeNanos2 - jElapsedRealtimeNanos, xa2Var)))}, 1))));
                }
                return ir1Var;
            case 3:
                ho0 ho0Var = (ho0) obj3;
                Context context2 = (Context) obj4;
                g30 g30Var = (g30) obj2;
                ta2 ta2Var = (ta2) obj;
                try {
                    Trace.beginSection("Create CameraPipe");
                    long jElapsedRealtimeNanos3 = SystemClock.elapsedRealtimeNanos();
                    Context contextA = dk1.a(context2);
                    contextA.getClass();
                    rp0 rp0Var = new rp0(new sx7(g30Var.a), 119);
                    yq3 yq3Var = ho0Var.a;
                    tp0 tp0VarA = vp0.a(new pp0(contextA, rp0Var, new op0((jp0) yq3Var.Y, (xd5) yq3Var.Z, ta2Var, 8), new qp0()));
                    if (o32.P(3, "CXCP")) {
                        long jElapsedRealtimeNanos4 = SystemClock.elapsedRealtimeNanos();
                        ww1 ww1Var2 = ta2.Y;
                        Log.d("CXCP", "Created CameraPipe in ".concat(String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{Double.valueOf(ta2.i(o32.c0(jElapsedRealtimeNanos4 - jElapsedRealtimeNanos3, xa2Var)))}, 1))));
                    }
                    return tp0VarA;
                } finally {
                    Trace.endSection();
                }
            case 4:
                String str = (String) obj2;
                ((f13) obj4).a();
                h13 h13Var = ((ny3) obj3).b;
                ad adVar = ((oc9) obj).d;
                str = adVar != null ? adVar.a : 0;
                if (str == 0) {
                    str = "";
                }
                h13Var.b(new bc(str, str, null, null, null, null, 252));
                return dj9Var;
            case 5:
                zq5 zq5Var2 = (zq5) obj;
                zq5Var2.setValue(Boolean.TRUE);
                rr5.Y((im1) obj4, null, null, new m0(obj3, obj2, (Object) zq5Var2, (ek1) null, (byte) 18), 3);
                return dj9Var;
            case 6:
                mo1 mo1Var = (mo1) obj3;
                bq bqVar2 = (bq) obj2;
                ((zq5) obj).setValue(mo1Var);
                ck1 ck1Var = bqVar2.b;
                px1 px1Var = w32.a;
                rr5.Y(ck1Var, mw1.Z, null, new as((Context) obj4, mo1Var, bqVar2, null, (byte) 10), 2);
                return dj9Var;
            case 7:
                im1 im1Var = (im1) obj4;
                i88 i88Var = (i88) obj3;
                String str2 = (String) obj2;
                p34 p34Var = kh2.a;
                String str3 = (String) ((zq5) obj).getValue();
                str3.getClass();
                String strA0 = rp8.A0(24, rp8.D0(str3).toString());
                if (strA0.length() != 0) {
                    sj8 sj8Var = kh2.c;
                    do {
                        value = sj8Var.getValue();
                        yg2Var = (yg2) value;
                        listY = r55.Y(new oh2(strA0, yg2Var.a, System.currentTimeMillis()));
                        List list = yg2Var.c;
                        arrayList = new ArrayList();
                        for (Object obj5 : list) {
                            if (!tt3.o0(((oh2) obj5).a, strA0)) {
                                arrayList.add(obj5);
                            }
                        }
                    } while (!sj8Var.l(value, yg2.a(yg2Var, null, null, i81.b1(listY, arrayList), null, 11)));
                    kh2.f(0L);
                }
                rr5.Y(im1Var, null, null, new gi2(i88Var, str2, str, b2), 3);
                return dj9Var;
            case 8:
                a30 a30Var = (a30) obj4;
                eb ebVar = new eb((byte) 16, obj3, obj2, (String) obj);
                to3 to3VarA = a30Var.a();
                to3 to3Var = to3.Z;
                if (to3VarA != to3Var) {
                    a30Var.d.setValue(to3Var);
                    sj8 sj8Var2 = a30Var.f;
                    sj8Var2.getClass();
                    sj8Var2.n(null, 0L);
                    rr5.Y(a30Var.c, null, null, new gb(a30Var, ebVar, (ek1) str, b2), 3);
                }
                return dj9Var;
            case 9:
                wp7 wp7Var = (wp7) obj3;
                sp5 sp5Var = (sp5) obj2;
                ny3 ny3Var = (ny3) obj;
                String str4 = ((c22) obj4).d;
                if (str4 != null) {
                    Map mapSingletonMap = Collections.singletonMap("id", str4);
                    mapSingletonMap.getClass();
                    hl8.o(wp7Var, "playlist", mapSingletonMap);
                } else if (sp5Var instanceof oc9) {
                    ny3Var.a.l(sp5Var, r55.Y(sp5Var));
                } else {
                    ny3Var.b.b(sp5Var);
                }
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                sp5 sp5Var2 = (sp5) obj4;
                ny3 ny3Var2 = (ny3) obj3;
                List list2 = (List) obj2;
                pj8 pj8Var = (pj8) obj;
                if (!(sp5Var2 instanceof oc9)) {
                    ny3Var2.b.b(sp5Var2);
                } else if (!((Boolean) pj8Var.getValue()).booleanValue() || (th6VarA = yw5.a()) == null) {
                    ny3Var2.a.l(sp5Var2, list2);
                } else {
                    th6VarA.u();
                }
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                ny3 ny3Var3 = (ny3) obj4;
                oc9 oc9Var = (oc9) obj3;
                List list3 = (List) obj2;
                if (!((Boolean) ((pj8) obj).getValue()).booleanValue() || (th6VarA2 = yw5.a()) == null) {
                    ny3Var3.a.l(oc9Var, list3);
                } else {
                    th6VarA2.u();
                }
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                Float f = (Float) obj4;
                up3 up3Var = (up3) obj3;
                Float f2 = (Float) obj2;
                tp3 tp3Var = (tp3) obj;
                if (!f.equals(up3Var.X) || !f2.equals(up3Var.Y)) {
                    up3Var.X = f;
                    up3Var.Y = f2;
                    up3Var.h0 = new sy8(tp3Var, mj7.n, f, f2, null);
                    up3Var.l0.b.setValue(Boolean.TRUE);
                    up3Var.i0 = false;
                    up3Var.j0 = true;
                }
                return dj9Var;
            case 13:
                Context context3 = (Context) obj4;
                bq bqVar3 = (bq) obj3;
                List list4 = (List) obj2;
                f13 f13Var = (f13) obj;
                context3.getClass();
                bqVar3.getClass();
                list4.getClass();
                l62 l62Var = l62.a;
                if (!list4.isEmpty()) {
                    Context applicationContext = context3.getApplicationContext();
                    l62.i.addAll(list4);
                    ck1 ck1Var2 = bqVar3.b;
                    px1 px1Var2 = w32.a;
                    rr5.Y(ck1Var2, mw1.Z, null, new pv((Object) list4, (Object) applicationContext, (Object) bqVar3, (ek1) null, (byte) 1), 2);
                }
                f13Var.a();
                return dj9Var;
            case 14:
                Context context4 = (Context) obj4;
                fk6 fk6Var = (fk6) obj2;
                String string = context4.getString(R.string.menus_delete_playlist);
                string.getClass();
                String string2 = context4.getString(R.string.menus_delete_playlist_confirm, fk6Var.b);
                String string3 = context4.getString(R.string.library_ok);
                string3.getClass();
                ((h13) obj3).b(new eh5(string, string2, string3, false, true, new cz3((bq) obj, fk6Var, r9)));
                return dj9Var;
            case 15:
                ((h13) obj4).b(new ch5(new j04((bq) obj3, (String) obj2, (zq5) obj, null, (byte) 4), true));
                return dj9Var;
            case 16:
                Context context5 = (Context) obj4;
                bq bqVar4 = (bq) obj3;
                Map map = (Map) obj;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj6 : (List) obj2) {
                    if (map.get((String) obj6) == x42Var) {
                        arrayList2.add(obj6);
                    }
                }
                context5.getClass();
                bqVar4.getClass();
                l62 l62Var2 = l62.a;
                l62.b(context5, bqVar4, arrayList2);
                return dj9Var;
            case 17:
                Context context6 = (Context) obj4;
                String str5 = (String) obj2;
                ((f13) obj3).a();
                str5.getClass();
                String strConcat = "https://music.youtube.com/watch?v=".concat(str5);
                String str6 = ((xb8) obj).b;
                context6.getClass();
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", strConcat);
                if (str6 != null) {
                    intent.putExtra("android.intent.extra.SUBJECT", str6);
                }
                try {
                    context6.startActivity(Intent.createChooser(intent, null).addFlags(268435456));
                } catch (Throwable unused) {
                }
                return dj9Var;
            case 18:
                Context context7 = (Context) obj4;
                String string4 = context7.getString(R.string.menus_delete_upload);
                string4.getClass();
                String string5 = context7.getString(R.string.menus_delete_upload_confirm);
                String string6 = context7.getString(R.string.menus_delete);
                string6.getClass();
                ((h13) obj3).b(new eh5(string4, string5, string6, true, false, new by1((wp7) obj2, (xb8) obj, (byte) 26)));
                return dj9Var;
            case 19:
                Context context8 = (Context) obj4;
                bq bqVar5 = (bq) obj3;
                ?? r15 = (ArrayList) obj2;
                pj8 pj8Var2 = (pj8) obj;
                ArrayList arrayList3 = new ArrayList();
                int size = r15.size();
                while (r9 < size) {
                    Object obj7 = r15.get(r9);
                    r9++;
                    if (((Map) pj8Var2.getValue()).get((String) obj7) == x42Var) {
                        arrayList3.add(obj7);
                    }
                }
                context8.getClass();
                bqVar5.getClass();
                l62 l62Var3 = l62.a;
                l62.b(context8, bqVar5, arrayList3);
                return dj9Var;
            case 20:
                bq bqVar6 = (bq) obj3;
                rr5.Y(bqVar6.b, null, null, new re((Object) bqVar6, obj, obj4, (ek1) null, (byte) 10), 3);
                ((f13) obj2).a();
                return dj9Var;
            case 21:
                bq bqVar7 = (bq) obj4;
                rr5.Y(bqVar7.b, null, null, new i53((Object) bqVar7, obj2, obj, (ek1) null, (byte) 11), 3);
                ((f13) obj3).a();
                return dj9Var;
            case 22:
                eu8 eu8Var = (eu8) obj4;
                zq5 zq5Var3 = (zq5) obj;
                boolean z2 = eu8Var.c;
                eu8Var.c = false;
                ((ad7) obj3).X = rr5.Y((im1) obj2, null, null, new j9(eu8Var, str, (byte) 18), 3);
                if (z2) {
                    fk7 fk7Var = ym4.a;
                    ((f13) zq5Var3.getValue()).a();
                }
                return dj9Var;
            case 23:
                Context baseContext2 = (Context) obj4;
                pb6 pb6Var = (pb6) obj3;
                f13 f13Var2 = (f13) obj2;
                bq bqVar8 = (bq) obj;
                baseContext2.getClass();
                boolean z3 = st3.m(baseContext2, Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_AUDIO" : "android.permission.READ_EXTERNAL_STORAGE") == 0;
                if (z3 && !((Boolean) pb6Var.a.getValue()).booleanValue()) {
                    pb6Var.a.setValue(Boolean.TRUE);
                    pb6Var.b.setValue(Boolean.FALSE);
                    f13Var2.a();
                } else if (!z3) {
                    pb6Var.a.setValue(Boolean.FALSE);
                    if (((Boolean) bqVar8.e.T0(gw4.d)).booleanValue()) {
                        while (true) {
                            if (baseContext2 instanceof ContextWrapper) {
                                if (baseContext2 instanceof Activity) {
                                    activity2 = (Activity) baseContext2;
                                } else {
                                    baseContext2 = ((ContextWrapper) baseContext2).getBaseContext();
                                }
                            }
                        }
                        if (activity2 != null) {
                            if (!st3.J(activity2, Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_AUDIO" : "android.permission.READ_EXTERNAL_STORAGE")) {
                                z = true;
                            }
                        }
                        pb6Var.b.setValue(Boolean.valueOf(z));
                    }
                }
                return dj9Var;
            case 24:
                rr5.Y(((bq) obj4).b, null, null, new vs4((wp7) obj2, (fk6) obj, str, b2), 3);
                ((f13) obj3).a();
                return dj9Var;
            case 25:
                rr5.Y((im1) obj3, null, null, new i53(obj2, obj, obj4, (ek1) null, (byte) 23), 3);
                return dj9Var;
            case 26:
                rr5.Y((im1) obj4, null, null, new i53(obj3, obj2, obj, (ek1) null, (byte) 25), 3);
                return dj9Var;
            case 27:
                ((zq5) obj2).setValue(new ch5(new ll((bq) obj4, (oc9) obj3, str, (byte) 10), ((xb8) ((zq5) obj).getValue()) == null));
                return dj9Var;
            case 28:
                th6 th6Var2 = (th6) obj2;
                fc5 fc5Var = (fc5) obj;
                Context context9 = (Context) obj4;
                ((f13) obj3).a();
                th6Var2.getClass();
                fc5Var.getClass();
                if (!n72.H(fc5Var)) {
                    th6.r(th6Var2, "auvalys.RADIO_ITEM", th6.t(fc5Var), null, 4);
                }
                e86 e86Var2 = jb9.a;
                wl1.x(context9, R.string.look_starting_radio, null);
                return dj9Var;
            default:
                rr5.Y((im1) obj3, null, null, new ji6((Object) m52.T((fc5) obj4), obj2, obj, (ek1) null, (byte) 0), 3);
                return dj9Var;
        }
    }

    public /* synthetic */ y40(im1 im1Var, zq5 zq5Var, Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = im1Var;
        this.i0 = zq5Var;
        this.Z = obj;
        this.h0 = obj2;
    }

    public /* synthetic */ y40(Object obj, Context context, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = context;
        this.h0 = obj2;
        this.i0 = obj3;
    }

    public /* synthetic */ y40(Object obj, Object obj2, Object obj3, Context context, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.i0 = obj3;
        this.Y = context;
    }

    public /* synthetic */ y40(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
        this.i0 = obj4;
    }
}
