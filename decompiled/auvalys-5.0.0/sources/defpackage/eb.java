package defpackage;

import ai.onnxruntime.R;
import android.app.AlarmManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.UserManager;
import android.util.Log;
import android.widget.Toast;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.feature.playback.alarm.AlarmReceiver;
import com.auvalys.music.playback.PlaybackService;
import java.io.File;
import java.io.InputStream;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class eb implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ eb(b33 b33Var, ov0 ov0Var, n78 n78Var, pn5 pn5Var) {
        this.X = (byte) 20;
        this.Y = b33Var;
        this.Z = ov0Var;
        this.h0 = n78Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x036d, code lost:
    
        if (r8.y0 == false) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x036f, code lost:
    
        r9 = (defpackage.qc7) r8.w0.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0378, code lost:
    
        if (r9 == null) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0383, code lost:
    
        if (defpackage.dj1.t1(r8, r9, 0, 0, 3) != true) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0385, code lost:
    
        r8.y0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0387, code lost:
    
        r0.e = r8.r1(r15, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0390, code lost:
    
        return r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:262:0x076f  */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Iterable, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v28 */
    @Override // defpackage.f13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() {
        Object next;
        String str;
        Object tg7Var;
        Object tg7Var2;
        int i;
        int size;
        Bundle bundle;
        String string;
        boolean zBooleanValue = true;
        ?? r6 = 0;
        int i2 = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        switch (this.X) {
            case 0:
                Context context = (Context) this.Y;
                String str2 = (String) this.Z;
                AlarmReceiver alarmReceiver = (AlarmReceiver) this.h0;
                int i3 = AlarmReceiver.a;
                dj9 dj9Var = dj9.a;
                jb jbVar = jb.a;
                context.getClass();
                Iterator it = jbVar.a(context).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (tt3.o0(((qp5) next).a, str2)) {
                        }
                    } else {
                        next = null;
                    }
                }
                qp5 qp5Var = (qp5) next;
                if (qp5Var != null) {
                    ZonedDateTime zonedDateTimePlusSeconds = ZonedDateTime.now().plusSeconds(61L);
                    zonedDateTimePlusSeconds.getClass();
                    t.t(context, qp5Var, zonedDateTimePlusSeconds);
                    if (qp5Var.d && (str = qp5Var.e) != null) {
                        try {
                            UserManager userManager = (UserManager) context.getSystemService(UserManager.class);
                            tg7Var = Boolean.valueOf(userManager != null ? userManager.isUserUnlocked() : true);
                        } catch (Throwable th) {
                            tg7Var = new tg7(th);
                        }
                        Boolean bool = Boolean.TRUE;
                        boolean z5 = tg7Var instanceof tg7;
                        Object obj = tg7Var;
                        if (z5) {
                            obj = bool;
                        }
                        if (((Boolean) obj).booleanValue()) {
                            try {
                                zBooleanValue = ((Boolean) y06.f0(de2.X, new gb((Object) context, (Object) str, (ek1) (z ? 1 : 0), (byte) r6))).booleanValue();
                            } catch (Exception e) {
                                Log.w("AuvalysAlarm", "could not check the alarm's playlist", e);
                            }
                            if (zBooleanValue) {
                                int i4 = PlaybackService.T0;
                                boolean z6 = qp5Var.g;
                                String str3 = qp5Var.a;
                                str3.getClass();
                                Intent intentPutExtra = new Intent(context, (Class<?>) PlaybackService.class).setAction("com.auvalys.music.action.PLAY_ALARM").putExtra("playlist_id", str).putExtra("random", z6).putExtra("alarm_id", str3);
                                intentPutExtra.getClass();
                                try {
                                    context.startForegroundService(intentPutExtra);
                                    tg7Var2 = dj9Var;
                                } catch (Throwable th2) {
                                    tg7Var2 = new tg7(th2);
                                }
                                Throwable thA = ug7.a(tg7Var2);
                                if (thA != null) {
                                    Log.w("AuvalysPlayback", "alarm start refused", thA);
                                }
                            } else {
                                jb.a.b(context, new ib(str2, r6));
                                try {
                                    AlarmManager alarmManager = (AlarmManager) context.getSystemService(AlarmManager.class);
                                    if (alarmManager != null) {
                                        alarmManager.cancel(t.m(context, str2));
                                    }
                                } catch (Throwable unused) {
                                }
                                new Handler(Looper.getMainLooper()).post(new fb(alarmReceiver, context, qp5Var));
                            }
                        }
                    }
                }
                return dj9Var;
            case 1:
                im1 im1Var = (im1) this.Z;
                Context context2 = (Context) this.Y;
                qp5 qp5Var2 = (qp5) this.h0;
                px1 px1Var = w32.a;
                rr5.Y(im1Var, mw1.Z, null, new ob(context2, qp5Var2, z2 ? 1 : 0, r6), 2);
                return dj9.a;
            case 2:
                List list = (List) this.Y;
                mu7 mu7Var = (mu7) this.Z;
                List list2 = (List) this.h0;
                ?? arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (mu7Var.b().contains(Integer.valueOf(((Number) obj2).intValue()))) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
                int size2 = arrayList.size();
                while (r6 < size2) {
                    arrayList2.add((oc9) list2.get(((Number) arrayList.get(r6)).intValue()));
                    r6++;
                }
                return arrayList2;
            case 3:
                fc5 fc5Var = (fc5) this.Y;
                File file = (File) this.Z;
                zq5 zq5Var = (zq5) this.h0;
                ot0 ot0Var = ot0.a;
                ao aoVar = ot0.b;
                if (aoVar == null) {
                    qi0.p("canvas not started");
                    return null;
                }
                fc5Var.getClass();
                kj6 kj6VarB = l6a.B(fc5Var);
                if (kj6VarB != null) {
                    Map map = j79.a;
                    i79 i79VarJ = j79.j(kj6VarB.a, kj6VarB.b);
                    String strO = u06.o(j79.a(kj6VarB.a()), "|", i79VarJ.a, "|", i81.Q0(i81.j1(i79VarJ.b), ",", null, null, null, 62));
                    synchronized (aoVar) {
                        ((vn) aoVar.h).remove(fc5Var.a);
                        ((vn) aoVar.g).remove(strO);
                        ((HashMap) aoVar.i).put(strO, Long.valueOf(System.currentTimeMillis()));
                    }
                    try {
                        file.delete();
                    } catch (Throwable unused2) {
                    }
                    aoVar.i();
                }
                zq5Var.setValue(null);
                return dj9.a;
            case 4:
                bq bqVar = (bq) this.Z;
                zq5 zq5Var2 = (zq5) this.h0;
                Context context3 = (Context) this.Y;
                zq5Var2.setValue(Boolean.TRUE);
                ck1 ck1Var = bqVar.b;
                px1 px1Var2 = w32.a;
                rr5.Y(ck1Var, q55.a, null, new v50(bqVar, context3, zq5Var2, (ek1) null, (byte) 0), 2);
                return dj9.a;
            case 5:
                d70 d70Var = (d70) this.Y;
                sp1 sp1Var = (sp1) this.Z;
                v13 v13Var = (v13) this.h0;
                if (d70Var != null && sp1Var != null) {
                    z50 z50Var = sp1Var.a;
                    float f = z50Var.c;
                    qp1 qp1VarD = sp1Var.e;
                    if (qp1VarD == null) {
                        qp1 qp1VarA = sp1Var.a();
                        float f2 = f / 2.0f;
                        qp1VarA.getClass();
                        qp1VarD = z50Var.d(qp1VarA, v62.A(qp1VarA.a, z50Var.d, z50Var.e), f2, f2);
                    }
                    float f3 = qp1VarD.a;
                    int iM0 = k75.m0(f / f3);
                    int i5 = z50Var.a;
                    int i6 = z50Var.b;
                    int iB = v62.B(iM0, 1, Math.min(i5, i6));
                    v13Var.l(d70Var, new rp1(v62.B(k75.m0((-qp1VarD.b) / f3), 0, i5 - iB), v62.B(k75.m0((-qp1VarD.c) / f3), 0, i6 - iB), iB));
                }
                return dj9.a;
            case 6:
                u70 u70Var = (u70) this.Y;
                r81 r81Var = (r81) this.Z;
                yc7 yc7Var = (yc7) this.h0;
                u70Var.a();
                ny nyVar = (ny) r81Var.Z;
                int i7 = yc7Var.X;
                do {
                    i = nyVar.get();
                } while (!nyVar.compareAndSet(i, ((i >>> 27) & 15) == i7 ? i - 1 : i));
                return dj9.a;
            case 7:
                ef0 ef0Var = (ef0) this.Y;
                qc7 qc7VarR1 = ef0.r1(ef0Var, (yv5) this.Z, (r4) this.h0);
                if (qc7VarR1 == null) {
                    return null;
                }
                dj1 dj1Var = ef0Var.s0;
                if (us3.a(dj1Var.z0, -1L)) {
                    jq3.c("Expected BringIntoViewRequester to not be used before parents are placed.");
                }
                return qc7VarR1.j(dj1Var.v1(qc7VarR1, dj1Var.s1(), 0L) ^ (-9223372034707292160L));
            case 8:
                gx9 gx9Var = (gx9) this.Z;
                yy0 yy0VarZ = sg0.Z((Context) this.Y, (jz0) this.h0);
                if (yy0VarZ != null) {
                    return new lz0(gx9Var, yy0VarZ);
                }
                ju1.q("no file");
                return null;
            case 9:
                c21 c21Var = (c21) this.Y;
                u45 u45Var = (u45) this.Z;
                int iIntValue = ((Number) ((pj8) this.h0).getValue()).intValue();
                long jH = u45Var.a.h() - u45Var.e;
                List list3 = c21Var.i;
                if (iIntValue >= 0) {
                    size = iIntValue + 1;
                } else {
                    Iterator it2 = list3.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            i2 = -1;
                        } else if (((z01) it2.next()).a <= jH) {
                            i2++;
                        }
                    }
                    size = i2 < 0 ? list3.size() : i2;
                }
                while (size < list3.size() && ((z01) list3.get(size)).c == null) {
                    size++;
                }
                return Integer.valueOf(size < list3.size() ? size : -1);
            case DictionaryEntry.BASE_FORM /* 10 */:
                Context context4 = (Context) this.Y;
                rb8 rb8Var = (rb8) this.Z;
                z01 z01Var = (z01) this.h0;
                vz0 vz0Var = vz0.a;
                String str4 = rb8Var.a;
                long j = z01Var.a;
                long j2 = z01Var.b;
                context4.getClass();
                str4.getClass();
                z11 z11Var = (z11) vz0.e(context4, str4).c.getValue();
                vz0.d(context4, str4, z11.a(z11Var, 0, 0, false, st3.F(j, j2, z11Var.d), null, false, 55));
                return dj9.a;
            case DictionaryEntry.READING /* 11 */:
                f17 f17Var = (f17) this.Y;
                zq5 zq5Var3 = (zq5) this.Z;
                zq5 zq5Var4 = (zq5) this.h0;
                zq5Var3.setValue(f17Var);
                zq5Var4.setValue(Boolean.FALSE);
                return dj9.a;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                Context context5 = (Context) this.Y;
                Uri uri = (Uri) this.h0;
                String str5 = (String) this.Z;
                InputStream inputStreamOpenInputStream = context5.getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream != null) {
                    return inputStreamOpenInputStream;
                }
                ju1.q("cannot open ".concat(str5));
                return null;
            case 13:
                f13 f13Var = (f13) this.Y;
                ny3 ny3Var = (ny3) this.Z;
                fv fvVar = (fv) this.h0;
                f13Var.a();
                h13 h13Var = ny3Var.b;
                String str6 = fvVar.b;
                str6.getClass();
                h13Var.b(new yt(str6, fvVar.a, (List) null, (String) null, false, 28));
                return dj9.a;
            case 14:
                dj1 dj1Var2 = (dj1) this.Y;
                yj9 yj9Var = (yj9) this.Z;
                hf0 hf0Var = (hf0) this.h0;
                dj9 dj9Var2 = dj9.a;
                ye0 ye0Var = dj1Var2.x0;
                while (true) {
                    dr5 dr5Var = ye0Var.a;
                    int i8 = dr5Var.Z;
                    if (i8 == 0) {
                        break;
                    } else {
                        if (i8 == 0) {
                            w57.n("MutableVector is empty.");
                            return null;
                        }
                        qc7 qc7Var = (qc7) ((cj1) dr5Var.X[i8 - 1]).a.a();
                        if (!(qc7Var == null ? true : dj1.t1(dj1Var2, qc7Var, 0L, 0L, 3))) {
                            break;
                        } else {
                            dr5 dr5Var2 = ye0Var.a;
                            ((cj1) dr5Var2.k(dr5Var2.Z - 1)).b.u(dj9Var2);
                        }
                    }
                }
            case 15:
                z83 z83Var = (z83) this.Y;
                zq5 zq5Var5 = (zq5) this.Z;
                zq5 zq5Var6 = (zq5) this.h0;
                ((de6) z83Var).a(9);
                ((h13) zq5Var5.getValue()).b(Boolean.valueOf(!((Boolean) zq5Var6.getValue()).booleanValue()));
                return dj9.a;
            case 16:
                rr5.Y((im1) this.Y, null, null, new gi2((i88) this.h0, (String) this.Z, z3 ? 1 : 0, r6), 3);
                return dj9.a;
            case 17:
                z83 z83Var2 = (z83) this.h0;
                Context context6 = (Context) this.Y;
                String str7 = (String) this.Z;
                ((de6) z83Var2).a(0);
                m52.o(context6, "title", str7);
                e86 e86Var = jb9.a;
                wl1.x(context6, R.string.look_copied, null);
                return dj9.a;
            case 18:
                wc5 wc5Var = (wc5) this.Y;
                f13 f13Var2 = (f13) this.Z;
                h13 h13Var2 = (h13) this.h0;
                if (wc5Var != null && (bundle = wc5Var.J) != null && (string = bundle.getString("album_id")) != null) {
                    f13Var2.a();
                    h13Var2.b(new ik7(string));
                }
                return dj9.a;
            case 19:
                z83 z83Var3 = (z83) this.Z;
                Context context7 = (Context) this.Y;
                wc5 wc5Var2 = (wc5) this.h0;
                ((de6) z83Var3).a(0);
                CharSequence charSequence = wc5Var2.b;
                String string2 = charSequence != null ? charSequence.toString() : null;
                if (string2 == null) {
                    string2 = "";
                }
                m52.o(context7, "artists", string2);
                e86 e86Var2 = jb9.a;
                wl1.x(context7, R.string.look_copied, null);
                return dj9.a;
            case 20:
                b33 b33Var = (b33) this.Y;
                ov0 ov0Var = (ov0) this.Z;
                n78 n78Var = (n78) this.h0;
                mf1 mf1Var = b33Var.N;
                ov0 ov0Var2 = mf1Var.b;
                try {
                    mf1Var.b = ov0Var;
                    n78 n78Var2 = b33Var.H;
                    int[] iArr = b33Var.o;
                    yp5 yp5Var = b33Var.v;
                    b33Var.o = null;
                    b33Var.v = null;
                    try {
                        b33Var.H = n78Var;
                        boolean z7 = mf1Var.e;
                        try {
                            mf1Var.e = false;
                            b33Var.G(null, null);
                            b33Var.H = n78Var2;
                            b33Var.o = iArr;
                            b33Var.v = yp5Var;
                            mf1Var.b = ov0Var2;
                            return dj9.a;
                        } finally {
                            mf1Var.e = z7;
                        }
                    } catch (Throwable th3) {
                        b33Var.H = n78Var2;
                        b33Var.o = iArr;
                        b33Var.v = yp5Var;
                        throw th3;
                    }
                } catch (Throwable th4) {
                    mf1Var.b = ov0Var2;
                    throw th4;
                }
            case 21:
                zq5 zq5Var7 = (zq5) this.Y;
                zq5 zq5Var8 = (zq5) this.Z;
                zq5 zq5Var9 = (zq5) this.h0;
                if (((Set) zq5Var7.getValue()).isEmpty()) {
                    zq5Var8.setValue(Boolean.FALSE);
                    zq5Var9.setValue("");
                } else {
                    zq5Var7.setValue(le2.X);
                }
                return dj9.a;
            case 22:
                Object obj3 = qc7.e;
                x64[] x64VarArr = (x64[]) this.Y;
                oc9 oc9Var = ((kz2) this.Z).a;
                v13 v13Var2 = (v13) this.h0;
                x64 x64Var = x64VarArr[0];
                qc7 qc7VarV = (x64Var == null || !x64Var.N()) ? obj3 : w02.v(x64Var, true);
                if (qc7VarV.equals(obj3)) {
                    ce1 ce1Var = b14.a;
                    b14.c(oc9Var);
                } else {
                    v13Var2.l(oc9Var, qc7VarV);
                }
                return dj9.a;
            case 23:
                Object obj4 = qc7.e;
                x64[] x64VarArr2 = (x64[]) this.Y;
                sp5 sp5Var = (sp5) this.Z;
                v13 v13Var3 = (v13) this.h0;
                x64 x64Var2 = x64VarArr2[0];
                qc7 qc7VarV2 = (x64Var2 == null || !x64Var2.N()) ? obj4 : w02.v(x64Var2, true);
                if (!(sp5Var instanceof oc9) || qc7VarV2.equals(obj4)) {
                    b14.c(sp5Var);
                } else {
                    v13Var3.l(sp5Var, qc7VarV2);
                }
                return dj9.a;
            case 24:
                bq bqVar2 = (bq) this.Y;
                ny0 ny0Var = (ny0) this.Z;
                ny0 ny0Var2 = (ny0) this.h0;
                e86 e86Var3 = be3.a;
                be3.h(bqVar2, ny0Var.equals(ny0Var2) ? null : ny0Var);
                return dj9.a;
            case 25:
                f13 f13Var3 = (f13) this.Y;
                l0 l0Var = (l0) this.Z;
                ui8 ui8Var = (ui8) this.h0;
                f13Var3.a();
                String str8 = ui8Var.a.a;
                str8.getClass();
                Map mapSingletonMap = Collections.singletonMap("id", str8);
                mapSingletonMap.getClass();
                l0Var.b(new kk7("playlist", mapSingletonMap));
                return dj9.a;
            case 26:
                h13 h13Var3 = (h13) this.Y;
                zq5 zq5Var10 = (zq5) this.Z;
                a86 a86Var = (a86) this.h0;
                zq5Var10.setValue(Boolean.FALSE);
                h13Var3.b(Float.valueOf(a86Var.h()));
                return dj9.a;
            case 27:
                Context context8 = (Context) this.Y;
                aj0 aj0Var = (aj0) this.Z;
                ew3 ew3Var = (ew3) this.h0;
                RectF rectF = sw3.I;
                Integer numValueOf = Integer.valueOf(sw3.C);
                Integer numValueOf2 = Integer.valueOf(sw3.D);
                int iIntValue2 = numValueOf.intValue();
                int iIntValue3 = numValueOf2.intValue();
                if (rectF == null || iIntValue2 == 0 || rectF.top > iIntValue3 / 4) {
                    Toast.makeText(context8, R.string.island_no_cutout, 1).show();
                } else {
                    float f4 = context8.getResources().getDisplayMetrics().density;
                    float f5 = ew3Var.T;
                    float fWidth = rectF.width() / f4;
                    float fHeight = rectF.height() / f4;
                    float fA = v62.A(Math.max(ew3Var.r, (fWidth + 70.0f) / f5), 80.0f, 320.0f);
                    float fA2 = v62.A((fHeight + 8.0f) / f5, 24.0f, 64.0f);
                    float f6 = fA * f4 * f5;
                    float f7 = iIntValue2 - f6;
                    if (f7 < 1.0f) {
                        f7 = 1.0f;
                    }
                    float fA3 = v62.A(((rectF.centerX() - (f6 / 2.0f)) / (f7 / 2.0f)) - 1.0f, -1.0f, 1.0f);
                    float fA4 = um2.a(rectF.top - (4.0f * f4), sw3.E, f4, -60.0f, 700.0f);
                    aj0Var.c1(vw3.r, Float.valueOf(k75.m0(fA)));
                    aj0Var.c1(vw3.s, Float.valueOf(k75.m0(fA2)));
                    aj0Var.c1(vw3.O, Float.valueOf(fA3));
                    aj0Var.c1(vw3.Q, Float.valueOf(k75.m0(fA4)));
                    aj0Var.c1(vw3.P, Float.valueOf(0.0f));
                }
                return dj9.a;
            case 28:
                rr5.Y((im1) this.Y, null, null, new kh1((aj0) this.Z, (bv6) this.h0, z4 ? 1 : 0, (byte) 19), 3);
                return dj9.a;
            default:
                Context context9 = (Context) this.Y;
                bq bqVar3 = (bq) this.Z;
                List list4 = (List) this.h0;
                context9.getClass();
                bqVar3.getClass();
                list4.getClass();
                l62 l62Var = l62.a;
                l62.g(context9, bqVar3, list4);
                return dj9.a;
        }
    }

    public /* synthetic */ eb(bq bqVar, zq5 zq5Var, Context context) {
        this.X = (byte) 4;
        this.Z = bqVar;
        this.h0 = zq5Var;
        this.Y = context;
    }

    public /* synthetic */ eb(byte b, Object obj, Object obj2, String str) {
        this.X = b;
        this.Y = obj;
        this.h0 = obj2;
        this.Z = str;
    }

    public /* synthetic */ eb(z83 z83Var, Context context, String str) {
        this.X = (byte) 17;
        this.h0 = z83Var;
        this.Y = context;
        this.Z = str;
    }

    public /* synthetic */ eb(Object obj, Context context, Object obj2, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = context;
        this.h0 = obj2;
    }

    public /* synthetic */ eb(Object obj, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
    }
}
