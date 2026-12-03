package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Toast;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class qh implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    public /* synthetic */ qh(g9 g9Var, la1 la1Var, f13 f13Var, th6 th6Var, Context context, List list) {
        this.X = (byte) 21;
        this.Z = f13Var;
        this.Y = context;
        this.h0 = th6Var;
        this.i0 = list;
        this.j0 = g9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0230  */
    @Override // defpackage.f13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() {
        xb8 xb8Var;
        byte b = this.X;
        byte b2 = 2;
        boolean z = true;
        byte b3 = 0;
        int i = 0;
        ek1 ek1Var = null;
        dj9 dj9Var = dj9.a;
        Object obj = this.j0;
        Object obj2 = this.i0;
        Object obj3 = this.h0;
        Object obj4 = this.Z;
        Object obj5 = this.Y;
        switch (b) {
            case 0:
                ((j22) obj5).i((f13) obj4, (h22) obj3, (y64) obj2, (r02) obj);
                break;
            case 1:
                oc9 oc9Var = (oc9) obj5;
                b66 b66Var = (b66) obj3;
                ny3 ny3Var = (ny3) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (!tt3.o0(oc9Var.a, (String) obj4)) {
                    ny3Var.a.l(oc9Var, arrayList);
                    break;
                } else {
                    b66Var.c();
                    break;
                }
            case 2:
                Context context = (Context) obj5;
                im1 im1Var = (im1) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                String str = (String) obj;
                th6 th6Var = ((wp7) obj3).b;
                ArrayList arrayList3 = new ArrayList(j81.r0(arrayList2, 10));
                int size = arrayList2.size();
                while (b3 < size) {
                    arrayList3.add(n72.d0((xb8) arrayList2.get(b3)));
                    b3++;
                }
                context.getClass();
                im1Var.getClass();
                th6Var.getClass();
                if (!arrayList3.isEmpty()) {
                    rr5.Y(im1Var, null, null, new pi6(th6Var, context, true, arrayList3, 0, str, null), 3);
                    break;
                }
                break;
            case 3:
                um umVar = (um) obj5;
                ny3 ny3Var2 = (ny3) obj4;
                Context context2 = (Context) obj3;
                im1 im1Var2 = (im1) obj2;
                float fFloatValue = ((Number) umVar.e()).floatValue();
                gd7 gd7Var = nc1.a;
                oc9 oc9Var2 = (oc9) ((zq5) obj).getValue();
                if (fFloatValue >= 300.0f) {
                    ny3Var2.c.b(oc9Var2);
                    Toast.makeText(context2, context2.getString(R.string.play_next), 0).show();
                } else if (fFloatValue <= -300.0f) {
                    ny3Var2.d.b(oc9Var2);
                    Toast.makeText(context2, context2.getString(R.string.add_to_queue), 0).show();
                }
                rr5.Y(im1Var2, null, null, new o60(umVar, ek1Var, b2), 3);
                break;
            case 4:
                z83 z83Var = (z83) obj4;
                zq5 zq5Var = (zq5) obj2;
                zq5 zq5Var2 = (zq5) obj;
                ((zq5) obj3).setValue(Boolean.FALSE);
                float f = ((xc7) obj5).X;
                boolean zBooleanValue = f <= 8.0f ? f < -8.0f ? false : ((Boolean) zq5Var.getValue()).booleanValue() : true;
                if (zBooleanValue != ((Boolean) zq5Var.getValue()).booleanValue()) {
                    ((de6) z83Var).a(9);
                    ((h13) zq5Var2.getValue()).b(Boolean.valueOf(zBooleanValue));
                    break;
                }
                break;
            case 5:
                zq5 zq5Var3 = (zq5) obj4;
                zq5Var3.setValue(Boolean.TRUE);
                rr5.Y((im1) obj5, null, null, new yb(obj3, obj2, obj, (Object) zq5Var3, (ek1) null, (byte) 6), 3);
                break;
            case 6:
                ((h13) obj5).b(new gq1(i52.c((zq5) obj4), ((Number) ((zq5) obj3).getValue()).intValue(), (Integer) ((zq5) obj2).getValue(), ((Boolean) ((zq5) obj).getValue()).booleanValue()));
                break;
            case 7:
                bq bqVar = (bq) obj5;
                ((f13) obj4).a();
                rr5.Y(bqVar.b, null, null, new k04(bqVar, (List) obj, ek1Var, b3), 3);
                ((wp7) obj3).e.b((kk7) obj2);
                break;
            case 8:
                Context context3 = (Context) obj5;
                ((f13) obj4).a();
                g04 g04Var = new g04((f13) obj, null, (byte) 0);
                context3.getClass();
                rr5.Y(qh5.a, null, null, new h04(context3, (wp7) obj3, true, (String) obj2, g04Var, null), 3);
                break;
            case 9:
                Context context4 = (Context) obj5;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                ((f13) obj4).a();
                dc dcVar = (dc) ((zq5) obj).getValue();
                String str4 = dcVar != null ? dcVar.g : null;
                String strConcat = str4 != null ? "https://music.youtube.com/playlist?list=".concat(str4) : u06.m("https://music.youtube.com/browse/", str2);
                context4.getClass();
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", strConcat);
                if (str3 != null) {
                    intent.putExtra("android.intent.extra.SUBJECT", str3);
                }
                try {
                    context4.startActivity(Intent.createChooser(intent, null).addFlags(268435456));
                    break;
                } catch (Throwable unused) {
                    break;
                }
            case DictionaryEntry.BASE_FORM /* 10 */:
                bq bqVar2 = (bq) obj5;
                rr5.Y(bqVar2.b, null, null, new bn((wp7) obj4, (xb8) obj3, bqVar2, (oc9) obj2, (zq5) obj, (ek1) null), 3);
                break;
            case DictionaryEntry.READING /* 11 */:
                bq bqVar3 = (bq) obj5;
                rr5.Y(bqVar3.b, null, null, new i53((Object) bqVar3, obj2, obj, (ek1) null, (byte) 8), 3);
                Handler handler = io5.a;
                io5.a((Context) obj3, R.string.menus_msg_removed_playlist, new Object[0], false);
                ((f13) obj4).a();
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                Context context5 = (Context) obj5;
                ((f13) obj4).a();
                g04 g04Var2 = new g04((f13) obj, null, (byte) 3);
                String str5 = ((fk6) obj2).b;
                context5.getClass();
                rr5.Y(qh5.a, null, null, new h04(context5, (wp7) obj3, true, str5, g04Var2, null), 3);
                break;
            case 13:
                bq bqVar4 = (bq) obj5;
                rr5.Y(bqVar4.b, null, null, new cj(obj4, (Object) bqVar4, obj3, obj2, obj, (ek1) null, (byte) 7), 3);
                break;
            case 14:
                ((f13) obj4).a();
                ym4.u((Context) obj5, (im1) obj3, new ll((yp4) obj2, (h13) obj, ek1Var, (byte) 7));
                break;
            case 15:
                String string = rp8.D0((String) ((zq5) obj4).getValue()).toString();
                Boolean bool = (Boolean) ((zq5) obj3).getValue();
                bool.booleanValue();
                Boolean bool2 = (Boolean) ((zq5) obj2).getValue();
                bool2.booleanValue();
                Boolean bool3 = (Boolean) ((zq5) obj).getValue();
                bool3.booleanValue();
                ((y13) obj5).j(string, bool, bool2, bool3);
                break;
            case 16:
                Context context6 = (Context) obj5;
                im1 im1Var3 = (im1) obj4;
                ArrayList arrayList4 = (ArrayList) obj2;
                fk6 fk6Var = (fk6) obj;
                th6 th6Var2 = ((wp7) obj3).b;
                ArrayList arrayList5 = new ArrayList(j81.r0(arrayList4, 10));
                int size2 = arrayList4.size();
                while (i < size2) {
                    Object obj6 = arrayList4.get(i);
                    i++;
                    arrayList5.add(n72.d0((xb8) obj6));
                }
                String str6 = fk6Var.b;
                context6.getClass();
                im1Var3.getClass();
                th6Var2.getClass();
                if (!arrayList5.isEmpty()) {
                    rr5.Y(im1Var3, null, null, new pi6(th6Var2, context6, true, arrayList5, 0, str6, null), 3);
                    break;
                }
                break;
            case 17:
                aj0 aj0Var = (aj0) obj5;
                Context context7 = (Context) obj4;
                zq5 zq5Var4 = (zq5) obj3;
                pj8 pj8Var = (pj8) obj;
                if (!tt3.o0((String) zq5Var4.getValue(), (String) ((pj8) obj2).getValue())) {
                    aj0Var.c1(cz4.j, (String) zq5Var4.getValue());
                    List list = p64.a;
                    p64.a(context7, (String) zq5Var4.getValue(), ((Boolean) pj8Var.getValue()).booleanValue());
                    break;
                }
                break;
            case 18:
                ((f13) obj4).a();
                rr5.Y(((bq) obj5).b, null, null, new gb((k35) obj3, (fc5) obj2, (Context) obj, null, (byte) 15, false), 3);
                break;
            case 19:
                rr5.Y((im1) obj5, null, null, new yb(obj3, obj2, obj4, obj, (ek1) null, (byte) 24), 3);
                break;
            case 20:
                Context context8 = (Context) obj3;
                fk6 fk6Var2 = (fk6) obj2;
                String string2 = context8.getString(R.string.menus_delete_playlist);
                string2.getClass();
                String string3 = context8.getString(R.string.menus_delete_playlist_confirm, fk6Var2.b);
                String string4 = context8.getString(R.string.library_ok);
                string4.getClass();
                ((h13) obj5).b(new eh5(string2, string3, string4, false, true, new ty3((bq) obj, (f13) obj4, fk6Var2, z ? 1 : 0)));
                break;
            case 21:
                Context context9 = (Context) obj5;
                th6 th6Var3 = (th6) obj3;
                g9 g9Var = (g9) obj;
                ((f13) obj4).a();
                oh6 oh6VarX = o42.x("system_equalizer", (List) obj2);
                try {
                    if (oh6VarX != null) {
                        oh6VarX.d.b(g9Var);
                    } else {
                        context9.getClass();
                        th6Var3.getClass();
                        y95 y95VarB = th6Var3.b();
                        if (y95VarB != null) {
                            y95VarB.a1();
                            x95 x95Var = y95VarB.c;
                            Bundle bundleO0 = x95Var.Q0() ? x95Var.O0() : Bundle.EMPTY;
                            int i2 = bundleO0 != null ? bundleO0.getInt("audio_session_id", 0) : 0;
                            Intent intentAddFlags = new Intent("android.media.action.DISPLAY_AUDIO_EFFECT_CONTROL_PANEL").putExtra("android.media.extra.PACKAGE_NAME", context9.getPackageName()).putExtra("android.media.extra.AUDIO_SESSION", i2).putExtra("android.media.extra.CONTENT_TYPE", 0).addFlags(268435456);
                            intentAddFlags.getClass();
                            if (intentAddFlags.resolveActivity(context9.getPackageManager()) != null) {
                                context9.startActivity(intentAddFlags);
                            }
                        }
                    }
                    break;
                } catch (Throwable unused2) {
                    break;
                }
            case 22:
                th6 th6Var4 = (th6) obj4;
                x13 x13Var = (x13) obj2;
                Context context10 = (Context) obj;
                ((zq5) obj3).setValue(null);
                if (!((String) obj5).equals("played")) {
                    th6Var4.getClass();
                    th6.r(th6Var4, "auvalys.CLEAR_QUEUE", null, null, 6);
                    break;
                } else {
                    z66 z66Var = new z66(x13Var, context10, (byte) 27);
                    th6Var4.getClass();
                    th6.r(th6Var4, "auvalys.REMOVE_PLAYED", null, new g94(z66Var, (byte) 26), 2);
                    break;
                }
            case 23:
                xu2 xu2Var = (xu2) obj5;
                f13 f13Var = (f13) obj4;
                tr7 tr7Var = (tr7) obj3;
                zq5 zq5Var5 = (zq5) obj;
                if (!((Boolean) ((zq5) obj2).getValue()).booleanValue()) {
                    if (f13Var == null) {
                        tr7Var.g.setValue(null);
                        yi8 yi8Var = tr7Var.n;
                        if (yi8Var != null) {
                            yi8Var.j(null);
                        }
                        zq5Var5.setValue("");
                        tr7Var.l("");
                        break;
                    } else {
                        f13Var.a();
                        break;
                    }
                } else {
                    xu2.a(xu2Var);
                    break;
                }
            case 24:
                Context context11 = (Context) obj5;
                bq bqVar5 = (bq) obj3;
                ArrayList arrayList6 = (ArrayList) obj2;
                f13 f13Var2 = (f13) obj4;
                f13 f13Var3 = (f13) obj;
                ArrayList arrayList7 = new ArrayList(j81.r0(arrayList6, 10));
                int size3 = arrayList6.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj7 = arrayList6.get(i3);
                    i3++;
                    arrayList7.add(((xb8) obj7).a);
                }
                context11.getClass();
                bqVar5.getClass();
                l62 l62Var = l62.a;
                if (!arrayList7.isEmpty()) {
                    Context applicationContext = context11.getApplicationContext();
                    ck1 ck1Var = bqVar5.b;
                    px1 px1Var = w32.a;
                    rr5.Y(ck1Var, mw1.Z, null, new f81(bqVar5, null, applicationContext, arrayList7), 2);
                }
                Handler handler2 = io5.a;
                io5.a(context11, R.string.menus_msg_removed_cache, new Object[0], false);
                s57.n(f13Var2, f13Var3);
                break;
            case 25:
                Context context12 = (Context) obj5;
                im1 im1Var4 = (im1) obj4;
                ArrayList arrayList8 = (ArrayList) obj2;
                th6 th6Var5 = ((wp7) obj3).b;
                String str7 = ((s28) obj).b;
                context12.getClass();
                im1Var4.getClass();
                th6Var5.getClass();
                if (!arrayList8.isEmpty()) {
                    rr5.Y(im1Var4, null, null, new pi6(th6Var5, context12, true, arrayList8, 0, str7, null), 3);
                    break;
                }
                break;
            case 26:
                String str8 = (String) obj5;
                wp7 wp7Var = (wp7) obj4;
                qh8 qh8Var = (qh8) obj3;
                e86 e86Var = qh8Var.m;
                Context context13 = (Context) obj2;
                String str9 = (String) obj;
                if (str8 == null) {
                    context13.getClass();
                    str9.getClass();
                    if (!((Boolean) e86Var.getValue()).booleanValue() && ((String) qh8Var.n.getValue()) == null) {
                        ArrayList arrayListC = qh8Var.c();
                        if (!arrayListC.isEmpty() && qh8Var.a()) {
                            e86Var.setValue(Boolean.TRUE);
                            rr5.Y(qh8Var.a, null, null, new ji6(qh8Var, context13, str9, arrayListC, null, (byte) 10), 3);
                            break;
                        }
                    }
                } else {
                    l0 l0Var = wp7Var.e;
                    Map mapSingletonMap = Collections.singletonMap("id", str8);
                    mapSingletonMap.getClass();
                    l0Var.b(new kk7("playlist", mapSingletonMap));
                    break;
                }
                break;
            case 27:
                im1 im1Var5 = (im1) obj5;
                zq5 zq5Var6 = (zq5) obj2;
                bq bqVar6 = (bq) obj;
                f13 f13Var4 = (f13) obj4;
                xb8 xb8Var2 = (xb8) ((zq5) obj3).getValue();
                if (xb8Var2 != null && (xb8Var = (xb8) zq5Var6.getValue()) != null) {
                    rr5.Y(im1Var5, null, null, new ji6(bqVar6, f13Var4, xb8Var2, xb8Var, (ek1) null), 3);
                    break;
                }
                break;
            case 28:
                bq bqVar7 = (bq) obj5;
                rr5.Y(bqVar7.b, null, null, new cj((Object) bqVar7, obj4, obj3, obj2, obj, (ek1) null, (byte) 29), 3);
                break;
            default:
                bq bqVar8 = (bq) obj5;
                rw.n((zq5) obj4, false);
                rr5.Y(bqVar8.b, null, null, new cj((Object) bqVar8, obj3, obj2, obj, (ek1) null, (byte) 28), 3);
                break;
        }
        return dj9Var;
        return dj9Var;
        return dj9Var;
    }

    public /* synthetic */ qh(bq bqVar, Context context, f13 f13Var, String str, Integer num) {
        this.X = (byte) 11;
        this.Y = bqVar;
        this.h0 = context;
        this.Z = f13Var;
        this.i0 = str;
        this.j0 = num;
    }

    public /* synthetic */ qh(f13 f13Var, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.X = b;
        this.Z = f13Var;
        this.Y = obj;
        this.h0 = obj2;
        this.i0 = obj3;
        this.j0 = obj4;
    }

    public /* synthetic */ qh(Object obj, Object obj2, Object obj3, bq bqVar, f13 f13Var, byte b) {
        this.X = b;
        this.Y = obj;
        this.h0 = obj2;
        this.i0 = obj3;
        this.j0 = bqVar;
        this.Z = f13Var;
    }

    public /* synthetic */ qh(Object obj, Object obj2, Object obj3, f13 f13Var, Object obj4, byte b) {
        this.X = b;
        this.Y = obj;
        this.h0 = obj2;
        this.i0 = obj3;
        this.Z = f13Var;
        this.j0 = obj4;
    }

    public /* synthetic */ qh(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
        this.i0 = obj4;
        this.j0 = obj5;
    }
}
