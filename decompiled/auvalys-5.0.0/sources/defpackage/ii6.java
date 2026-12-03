package defpackage;

import ai.onnxruntime.R;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ii6 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ ii6(wp7 wp7Var, List list, f13 f13Var, f13 f13Var2) {
        this.X = (byte) 10;
        this.Y = wp7Var;
        this.h0 = list;
        this.Z = f13Var;
        this.i0 = f13Var2;
    }

    @Override // defpackage.f13
    public final Object a() throws IOException {
        am8 am8VarB;
        Object tg7Var;
        int i = 0;
        boolean zY = true;
        switch (this.X) {
            case 0:
                o42.p0((Context) this.Y, (g9) this.Z, (List) this.h0, (fc5) this.i0);
                return dj9.a;
            case 1:
                bq bqVar = (bq) this.Y;
                f13 f13Var = (f13) this.Z;
                zq5 zq5Var = (zq5) this.h0;
                fk6 fk6Var = (fk6) this.i0;
                if (!rp8.e0((String) zq5Var.getValue())) {
                    rr5.Y(bqVar.b, null, null, new ys5(bqVar, fk6Var, zq5Var, (ek1) null), 3);
                    f13Var.a();
                }
                return dj9.a;
            case 2:
                it6 it6Var = (it6) this.Z;
                Context context = (Context) this.Y;
                String str = (String) this.h0;
                h13 h13Var = (h13) this.i0;
                mr6 mr6Var = it6Var.c;
                if (mr6Var != null) {
                    am8 am8VarB2 = zl8.b(context, mr6Var, str);
                    if (am8VarB2 != null) {
                        h13Var.b(am8VarB2);
                    } else {
                        it6Var.E.i(Integer.valueOf(R.string.poster_msg_sticker_unreadable));
                    }
                }
                return dj9.a;
            case 3:
                it6 it6Var2 = (it6) this.Z;
                Context context2 = (Context) this.Y;
                gm8 gm8Var = (gm8) this.h0;
                h13 h13Var2 = (h13) this.i0;
                mr6 mr6Var2 = it6Var2.c;
                if (mr6Var2 != null && (am8VarB = zl8.b(context2, mr6Var2, gm8Var.a)) != null) {
                    h13Var2.b(am8VarB);
                }
                return dj9.a;
            case 4:
                o18 o18Var = (o18) this.Z;
                Context context3 = (Context) this.Y;
                u55 u55Var = (u55) this.h0;
                it6 it6Var3 = (it6) this.i0;
                if (qr6.a[o18Var.a.ordinal()] == 1) {
                    context3.getClass();
                    if (Build.VERSION.SDK_INT >= 29 || st3.m(context3, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                        it6Var3.X();
                    } else {
                        u55Var.T("android.permission.WRITE_EXTERNAL_STORAGE");
                    }
                } else {
                    Application application = it6Var3.b;
                    context3.getClass();
                    jp6 jp6VarT = it6Var3.t();
                    gp6 gp6Var = jp6VarT instanceof gp6 ? (gp6) jp6VarT : null;
                    if (gp6Var != null) {
                        try {
                            tg7Var = FileProvider.c(application, application.getPackageName() + ".files", gp6Var.b);
                        } catch (Throwable th) {
                            tg7Var = new tg7(th);
                        }
                        Uri uri = (Uri) (tg7Var instanceof tg7 ? null : tg7Var);
                        if (uri != null) {
                            zY = q42.Y(context3, o18Var, uri, gp6Var.c);
                        }
                    }
                    if (!zY) {
                        Toast.makeText(context3, R.string.lyrics_share_no_whatsapp, 0).show();
                    }
                }
                return dj9.a;
            case 5:
                f13 f13Var2 = (f13) this.Y;
                String str2 = (String) this.Z;
                hx6 hx6Var = (hx6) this.h0;
                zq5 zq5Var2 = (zq5) this.i0;
                f13Var2.a();
                sw6 sw6Var = sw6.a;
                str2.getClass();
                vn vnVar = sw6.b;
                synchronized (vnVar) {
                    vnVar.remove(str2);
                }
                h07 h07Var = ((fx6) hx6Var).a;
                zq5Var2.setValue(new fx6(new h07(py6.a(h07Var.a, null, null, null, 55), h07Var.b)));
                return dj9.a;
            case 6:
                th6 th6Var = (th6) this.Y;
                ArrayList arrayList = (ArrayList) this.Z;
                h13 h13Var3 = (h13) this.h0;
                ((zq5) this.i0).setValue(Boolean.FALSE);
                th6Var.a(arrayList);
                h13Var3.b(le2.X);
                return dj9.a;
            case 7:
                List list = (List) this.h0;
                Set set = (Set) this.Y;
                h13 h13Var4 = (h13) this.Z;
                th6 th6Var2 = (th6) this.i0;
                int iG0 = r65.g0(j81.r0(list, 10));
                if (iG0 < 16) {
                    iG0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
                for (Object obj : list) {
                    linkedHashMap.put(Integer.valueOf(((s27) obj).a), obj);
                }
                Set set2 = set;
                set2.getClass();
                Iterator it = i81.k1(set2, ks5.Z).iterator();
                while (it.hasNext()) {
                    s27 s27Var = (s27) linkedHashMap.get(Integer.valueOf(((Number) it.next()).intValue()));
                    if (s27Var != null) {
                        int i2 = s27Var.a;
                        fc5 fc5Var = s27Var.b;
                        th6Var2.getClass();
                        fc5Var.getClass();
                        if (i2 != th6Var2.l.h()) {
                            th6Var2.p(i2);
                        }
                    }
                }
                h13Var4.b(le2.X);
                return dj9.a;
            case 8:
                ta7 ta7Var = (ta7) this.Z;
                im1 im1Var = (im1) this.h0;
                zq5 zq5Var3 = (zq5) this.i0;
                Context context4 = (Context) this.Y;
                dj9 dj9Var = dj9.a;
                if (ta7Var != null) {
                    zq5Var3.setValue(Boolean.TRUE);
                    rr5.Y(im1Var, null, null, new ca7(context4, ta7Var, zq5Var3, null, (byte) 0), 3);
                }
                return dj9Var;
            case 9:
                aj0 aj0Var = (aj0) this.Y;
                du6 du6Var = (du6) this.Z;
                a86 a86Var = (a86) this.h0;
                zq5 zq5Var4 = (zq5) this.i0;
                aj0Var.c1(du6Var, Float.valueOf(a86Var.h()));
                zq5Var4.setValue(Boolean.FALSE);
                return dj9.a;
            case DictionaryEntry.BASE_FORM /* 10 */:
                wp7 wp7Var = (wp7) this.Y;
                List list2 = (List) this.h0;
                f13 f13Var3 = (f13) this.Z;
                f13 f13Var4 = (f13) this.i0;
                y95 y95VarB = wp7Var.b.b();
                if (y95VarB != null) {
                    list2.getClass();
                    Iterator it2 = i81.k1(list2, ks5.Z).iterator();
                    while (it2.hasNext()) {
                        int iIntValue = ((Number) it2.next()).intValue();
                        if (iIntValue >= 0 && iIntValue < y95VarB.O0()) {
                            y95VarB.O(iIntValue);
                        }
                    }
                }
                s57.n(f13Var3, f13Var4);
                return dj9.a;
            case DictionaryEntry.READING /* 11 */:
                rr5.Y((im1) this.Y, null, null, new gb((um) this.Z, (f13) this.h0, (a86) this.i0, null, (byte) 27), 3);
                return dj9.a;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ig8 ig8Var = (ig8) this.Y;
                sh8 sh8Var = (sh8) this.Z;
                wp7 wp7Var2 = (wp7) this.h0;
                eh8 eh8Var = (eh8) this.i0;
                ig8Var.k = null;
                if (sh8Var == sh8.h0) {
                    um2.t("spotify_signin", wp7Var2.e);
                } else {
                    eh8Var.a(true);
                }
                return dj9.a;
            case 13:
                x13 x13Var = (x13) this.Y;
                zq5 zq5Var5 = (zq5) this.Z;
                zq5 zq5Var6 = (zq5) this.h0;
                zq5 zq5Var7 = (zq5) this.i0;
                if (((Boolean) zq5Var5.getValue()).booleanValue()) {
                    zq5Var6.setValue(Boolean.TRUE);
                } else {
                    x13Var.d(null, Boolean.FALSE, ((am8) zq5Var7.getValue()).a());
                }
                return dj9.a;
            case 14:
                List list3 = (List) this.h0;
                qz8 qz8Var = (qz8) this.Y;
                wp7 wp7Var3 = (wp7) this.Z;
                String str3 = (String) this.i0;
                Iterator it3 = list3.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        i = -1;
                    } else if (!tt3.o0(((oc9) it3.next()).a, qz8Var.a)) {
                        i++;
                    }
                }
                Integer numValueOf = Integer.valueOf(i);
                if (i < 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    rw.o(list3, wp7Var3, str3, numValueOf.intValue(), null);
                }
                return dj9.a;
            default:
                im1 im1Var2 = (im1) this.Z;
                zq5 zq5Var8 = (zq5) this.h0;
                v19 v19Var = (v19) this.i0;
                Context context5 = (Context) this.Y;
                zq5Var8.setValue(Boolean.TRUE);
                rr5.Y(im1Var2, null, null, new qo8(v19Var, context5, zq5Var8, null, (byte) 5), 3);
                return dj9.a;
        }
    }

    public /* synthetic */ ii6(Object obj, Context context, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = context;
        this.h0 = obj2;
        this.i0 = obj3;
    }

    public /* synthetic */ ii6(Object obj, Object obj2, Object obj3, Context context, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.i0 = obj3;
        this.Y = context;
    }

    public /* synthetic */ ii6(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
        this.i0 = obj4;
    }

    public /* synthetic */ ii6(List list, Object obj, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.h0 = list;
        this.Y = obj;
        this.Z = obj2;
        this.i0 = obj3;
    }
}
