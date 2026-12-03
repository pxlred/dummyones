package defpackage;

import ai.onnxruntime.R;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.widget.Toast;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class wz3 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ wz3(zq5 zq5Var, zq5 zq5Var2, f13 f13Var) {
        this.X = (byte) 1;
        this.Y = zq5Var;
        this.Z = zq5Var2;
        this.h0 = f13Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2, types: [ah5] */
    @Override // defpackage.f13
    public final Object a() {
        qc7 qc7VarS;
        qc7 qc7VarS2;
        byte b = 18;
        byte b2 = 26;
        int i = 0;
        switch (this.X) {
            case 0:
                h13 h13Var = (h13) this.Z;
                String str = (String) this.h0;
                List list = (List) ((zq5) this.Y).getValue();
                if (list == null) {
                    list = ge2.X;
                }
                h13Var.b(new hh5(str, list, false));
                return dj9.a;
            case 1:
                return new k66((y13) ((zq5) this.Y).getValue(), (h13) ((zq5) this.Z).getValue(), ((Number) ((f13) this.h0).a()).intValue());
            case 2:
                j12 j12Var = (j12) this.Z;
                wb4 wb4Var = (wb4) this.h0;
                o94 o94Var = (o94) this.Y;
                lb4 lb4Var = (lb4) j12Var.getValue();
                return new mb4(wb4Var, lb4Var, o94Var, new yy2((ps3) wb4Var.e.f.getValue(), lb4Var));
            case 3:
                wb4 wb4Var2 = (wb4) this.Z;
                pj8 pj8Var = (pj8) this.h0;
                pj8 pj8Var2 = (pj8) this.Y;
                return Float.valueOf(wb4Var2.h() / (((Number) pj8Var.getValue()).intValue() - ((Number) pj8Var2.getValue()).intValue() >= 1 ? r2 : 1));
            case 4:
                f13 f13Var = (f13) this.Z;
                Context context = (Context) this.h0;
                wm6 wm6Var = (wm6) this.Y;
                f13Var.a();
                String strConcat = "https://music.youtube.com/playlist?list=".concat(rp8.m0(wm6Var.a, "MPSP"));
                String str2 = wm6Var.b;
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
                return dj9.a;
            case 5:
                Context context2 = (Context) this.Z;
                wp7 wp7Var = (wp7) this.h0;
                ec ecVar = (ec) this.Y;
                ll llVar = new ll(wp7Var, ecVar, ek1Var, (byte) 6);
                String str3 = ecVar.b;
                context2.getClass();
                rr5.Y(qh5.a, null, null, new h04(context2, wp7Var, false, str3, llVar, null), 3);
                return dj9.a;
            case 6:
                rr5.Y((im1) this.Z, null, null, new kh1((Context) this.h0, (vl4) this.Y, ek1Var, b2), 3);
                return dj9.a;
            case 7:
                rr5.Y((im1) this.Z, null, null, new tm4((Context) this.Y, (String) this.h0, ek1Var, b), 3);
                return dj9.a;
            case 8:
                f13 f13Var2 = (f13) this.Z;
                Context context3 = (Context) this.h0;
                yp4 yp4Var = (yp4) this.Y;
                f13Var2.a();
                String strConcat2 = yp4Var.d;
                gp4 gp4VarP0 = s38.P0(yp4Var);
                if (gp4VarP0 != null && rp8.e0(strConcat2)) {
                    String str4 = gp4VarP0.a;
                    str4.getClass();
                    String strE = hr7.a.e();
                    if (strE == null) {
                        strE = "auvalys://room/";
                    }
                    strConcat2 = strE.concat(str4);
                }
                context3.getClass();
                strConcat2.getClass();
                ClipboardManager clipboardManager = (ClipboardManager) context3.getSystemService(ClipboardManager.class);
                if (clipboardManager != null) {
                    try {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText("Auvalys", strConcat2));
                    } catch (Throwable unused2) {
                    }
                }
                if (Build.VERSION.SDK_INT < 33) {
                    e86 e86Var = jb9.a;
                    wl1.x(context3, R.string.live_msg_copied, null);
                }
                return dj9.a;
            case 9:
                rr5.Y((im1) this.Z, null, null, new kh1((fw0) this.h0, (Context) this.Y, ek1Var, (byte) 25), 3);
                return dj9.a;
            case DictionaryEntry.BASE_FORM /* 10 */:
                v13 v13Var = (v13) this.Z;
                ix0 ix0Var = (ix0) this.h0;
                float[] fArr = (float[]) this.Y;
                float f = fArr[2];
                float f2 = fArr[0];
                v13Var.l(ix0Var, f > f2 ? new ah5(f2, fArr[1], f, fArr[3]) : null);
                return dj9.a;
            case DictionaryEntry.READING /* 11 */:
                eu8 eu8Var = (eu8) this.Z;
                ad7 ad7Var = (ad7) this.h0;
                im1 im1Var = (im1) this.Y;
                eu8Var.c = false;
                ad7Var.X = rr5.Y(im1Var, null, null, new j9(eu8Var, ek1Var, b), 3);
                return dj9.a;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                Context context4 = (Context) this.Z;
                u55 u55Var = (u55) this.h0;
                zq5 zq5Var = (zq5) this.Y;
                if (st3.m(context4, "android.permission.CAMERA") == 0) {
                    zq5Var.setValue(Boolean.TRUE);
                } else {
                    u55Var.T("android.permission.CAMERA");
                }
                return dj9.a;
            case 13:
                a86 a86Var = (a86) this.Z;
                vn6 vn6Var = (vn6) this.h0;
                zq5 zq5Var2 = (zq5) this.Y;
                if (a86Var.h() < (-(((cu8) vn6Var).a() * 24.0f))) {
                    zq5Var2.setValue(Boolean.TRUE);
                } else {
                    a86Var.i(0.0f);
                }
                return dj9.a;
            case 14:
                o27 o27Var = (o27) this.Z;
                r98 r98Var = (r98) this.h0;
                th6 th6Var = (th6) this.Y;
                int i2 = o27Var.e;
                if (i2 >= 0) {
                    r98Var.remove(o27Var);
                    th6Var.p(i2);
                    lq4.s();
                }
                return dj9.a;
            case 15:
                rr5.Y((im1) this.Z, null, null, new i53((Context) this.h0, (np4) this.Y, ek1Var, b), 3);
                return dj9.a;
            case 16:
                rr5.Y((im1) this.Z, null, null, new kh1((wp7) this.h0, (Context) this.Y, ek1Var, (byte) 29), 3);
                return dj9.a;
            case 17:
                aj0 aj0Var = (aj0) this.Z;
                qi9 qi9Var = (qi9) this.h0;
                f13 f13Var3 = (f13) this.Y;
                aj0Var.c1(cz4.z, qi9Var);
                f13Var3.a();
                return dj9.a;
            case 18:
                aj0 aj0Var2 = (aj0) this.Z;
                j78 j78Var = (j78) this.h0;
                f13 f13Var4 = (f13) this.Y;
                aj0Var2.c1(cz4.u, j78Var);
                f13Var4.a();
                return dj9.a;
            case 19:
                v13 v13Var2 = (v13) this.Z;
                ad7 ad7Var2 = (ad7) this.h0;
                ze3 ze3Var = (ze3) this.Y;
                iz4 iz4Var = (iz4) ad7Var2.X;
                tq5 tq5Var = iz4Var.q0;
                if (tq5Var == null) {
                    long[] jArr = jp7.a;
                    tq5Var = new tq5();
                    iz4Var.q0 = tq5Var;
                }
                Object objG = tq5Var.g(ze3Var);
                if (objG == null) {
                    objG = new gz4(iz4Var, ze3Var);
                    tq5Var.m(ze3Var, objG);
                }
                gz4 gz4Var = (gz4) objG;
                gz4Var.Y = false;
                v13Var2.l(gz4Var, ze3Var);
                return dj9.a;
            case 20:
                rc8 rc8Var = (rc8) this.Z;
                zq5 zq5Var3 = (zq5) this.Y;
                zq5 zq5Var4 = (zq5) this.h0;
                dj9 dj9Var = dj9.a;
                if (rc8Var != null) {
                    List list2 = (List) zq5Var3.getValue();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        k05 k05Var = (k05) i81.M0(((Number) it.next()).intValue(), rc8Var.b.a);
                        String str5 = k05Var != null ? k05Var.a : null;
                        if (str5 != null) {
                            arrayList.add(str5);
                        }
                    }
                    zq5Var4.setValue(arrayList);
                    zq5Var3.setValue(ge2.X);
                }
                return dj9Var;
            case 21:
                rc8 rc8Var2 = (rc8) this.Z;
                Context context5 = (Context) this.h0;
                zq5 zq5Var5 = (zq5) this.Y;
                if (rc8Var2.b.b()) {
                    zq5Var5.setValue(Boolean.TRUE);
                } else {
                    Toast.makeText(context5, R.string.lyrics_timing_needs_sync, 0).show();
                }
                return dj9.a;
            case 22:
                Context context6 = (Context) this.Z;
                rc8 rc8Var3 = (rc8) this.h0;
                f13 f13Var5 = (f13) this.Y;
                List list3 = rc8Var3.b.a;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list3) {
                    if (!((k05) obj).f) {
                        arrayList2.add(obj);
                    }
                }
                String strQ0 = i81.Q0(arrayList2, "\n", null, null, new vz4((byte) 12), 30);
                try {
                    ClipboardManager clipboardManager2 = (ClipboardManager) context6.getSystemService(ClipboardManager.class);
                    if (clipboardManager2 != null) {
                        clipboardManager2.setPrimaryClip(ClipData.newPlainText("lyrics", strQ0));
                    }
                    Toast.makeText(context6, R.string.lyrics_copied, 0).show();
                } catch (RuntimeException unused3) {
                }
                f13Var5.a();
                return dj9.a;
            case 23:
                Context context7 = (Context) this.Z;
                String str6 = (String) this.h0;
                String str7 = (String) this.Y;
                Object systemService = context7.getSystemService("clipboard");
                ClipboardManager clipboardManager3 = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
                if (clipboardManager3 != null) {
                    clipboardManager3.setPrimaryClip(ClipData.newPlainText(str6, str7));
                }
                Handler handler = io5.a;
                io5.a(context7, R.string.library_msg_copied, new Object[0], false);
                return dj9.a;
            case 24:
                h13 h13Var2 = (h13) this.Z;
                yv5 yv5Var = (yv5) this.h0;
                vc7 vc7Var = (vc7) this.Y;
                qc7 qc7Var = qc7.e;
                vh7 vh7Var = yv5.b1;
                h13Var2.b(vh7Var);
                boolean zO0 = tt3.o0(yv5Var.N0, vh7Var.q0);
                b = yv5Var.Q0 != vh7Var.r0 ? (byte) 1 : (byte) 0;
                m52 m52VarA = vh7Var.q0.a(vh7Var.t0, vh7Var.w0, vh7Var.v0);
                vh7Var.z0 = m52VarA;
                boolean zO02 = tt3.o0(yv5Var.P0, m52VarA != null ? m52VarA.s() : null);
                vc7Var.X = !zO02;
                if (!zO0 || b != 0 || !zO02) {
                    yv5Var.N0 = vh7Var.q0;
                    yv5Var.Q0 = vh7Var.r0;
                    m52 m52Var = vh7Var.z0;
                    if (m52Var == null || (qc7VarS = m52Var.s()) == null) {
                        qc7VarS = qc7Var;
                    }
                    yv5Var.P0 = qc7VarS;
                    m52 m52Var2 = vh7Var.z0;
                    if (m52Var2 != null && (qc7VarS2 = m52Var2.s()) != null) {
                        qs3 qs3VarM = x32.M(qc7VarS2);
                        qc7Var = new qc7(qs3VarM.a, qs3VarM.b, qs3VarM.c, qs3VarM.d);
                    }
                    yv5Var.O0 = qc7Var;
                    if (yv5Var.R0 && (b != 0 || (yv5Var.Q0 && !zO0))) {
                        yv5Var.y0.F();
                    }
                }
                yv5Var.R0 = true;
                return dj9.a;
            case 25:
                List list4 = (List) this.Z;
                mu7 mu7Var = (mu7) this.h0;
                r98 r98Var2 = (r98) this.Y;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : list4) {
                    if (mu7Var.b().contains(Integer.valueOf(((Number) obj2).intValue()))) {
                        arrayList3.add(obj2);
                    }
                }
                ArrayList arrayList4 = new ArrayList(j81.r0(arrayList3, 10));
                int size = arrayList3.size();
                while (i < size) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    arrayList4.add((oc9) r98Var2.get(((Number) obj3).intValue()));
                }
                return arrayList4;
            case 26:
                mu7 mu7Var2 = (mu7) this.Z;
                zq5 zq5Var6 = (zq5) this.Y;
                zq5 zq5Var7 = (zq5) this.h0;
                if (mu7Var2.a()) {
                    mu7Var2.a.setValue(le2.X);
                    mu7Var2.b = -1;
                } else {
                    zq5Var6.setValue(Boolean.FALSE);
                    zq5Var7.setValue("");
                }
                return dj9.a;
            case 27:
                nj6 nj6Var = (nj6) this.Z;
                u02.G0 = new g76(nj6Var, new bh5(null, null, null, false, new ra4((ku7) this.h0, (List) this.Y, b2), 31));
                b14.c(nj6Var);
                return dj9.a;
            case 28:
                w23 w23Var = (w23) this.Z;
                r78 r78Var = (r78) this.h0;
                g26 g26Var = (g26) this.Y;
                if (w23Var != null) {
                    r78Var.a(r78Var.c(w23Var) - r78Var.t);
                }
                List listA = l80.A(r78Var, null, r78Var.t, null);
                ef1 ef1Var = (ef1) i81.S0(listA);
                Integer num = ef1Var != null ? ef1Var.c : null;
                List listU = g26Var.u(num);
                if (num != null && !listU.isEmpty()) {
                    ef1 ef1Var2 = (ef1) i81.J0(listU);
                    List listF0 = i81.F0(listU, 1);
                    int i3 = ef1Var2.a;
                    fl flVar = ef1Var2.b;
                    ef1Var2.getClass();
                    listU = i81.b1(r55.Y(new ef1(i3, flVar, num)), listF0);
                }
                return new cf1(i81.b1(listA, listU), g26Var.z());
            default:
                um umVar = (um) this.Z;
                um umVar2 = (um) this.h0;
                b86 b86Var = (b86) this.Y;
                return Float.valueOf(v62.A(((Number) umVar.e()).floatValue() - (((Number) umVar2.e()).floatValue() / (b86Var.h() >= 1 ? r0 : 1)), 0.0f, 1.0f));
        }
    }

    public /* synthetic */ wz3(Object obj, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.Y = obj3;
    }

    public /* synthetic */ wz3(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = obj2;
        this.h0 = obj3;
    }
}
