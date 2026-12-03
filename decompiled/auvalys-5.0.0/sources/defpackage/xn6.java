package defpackage;

import android.database.Cursor;
import android.graphics.Canvas;
import android.view.MotionEvent;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xn6 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ xn6(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        float f;
        float f2;
        float fA;
        float f3;
        int i;
        float f4;
        float f5;
        float f6;
        vu0 vu0Var;
        int i2 = 0;
        Throwable th = null;
        switch (this.X) {
            case 0:
                ((fm) ((yn6) this.Y).e()).b((MotionEvent) obj);
                return dj9.a;
            case 1:
                o08 o08Var = (o08) this.Y;
                fp6 fp6Var = (fp6) obj;
                fp6Var.getClass();
                return fp6.a(fp6Var, null, null, null, null, c53.a(fp6Var.e, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, o08Var, 6143), null, 0.0f, null, null, null, null, null, 0, null, null, 32751);
            case 2:
                o53 o53Var = (o53) this.Y;
                fp6 fp6Var2 = (fp6) obj;
                fp6Var2.getClass();
                return fp6.a(fp6Var2, null, null, null, null, null, null, 0.0f, null, wy4.a(fp6Var2.i, o53Var, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 126), null, null, null, 0, null, null, 32511);
            case 3:
                pi4 pi4Var = (pi4) this.Y;
                fp6 fp6Var3 = (fp6) obj;
                fp6Var3.getClass();
                return fp6.a(fp6Var3, null, null, null, null, null, null, 0.0f, dd6.a(fp6Var3.h, 0.0f, 0.0f, 0.0f, 0, false, 0.0f, 0.0f, 0.0f, pi4Var, false, null, 1791), null, null, null, null, 0, null, null, 32639);
            case 4:
                a89 a89Var = (a89) this.Y;
                w69 w69Var = (w69) obj;
                w69Var.getClass();
                return w69.a(w69Var, null, null, a89Var, 0, 0.0f, 0.0f, 0.0f, 0.0f, 251);
            case 5:
                fr6 fr6Var = (fr6) this.Y;
                Canvas canvas = (Canvas) obj;
                canvas.getClass();
                for (w69 w69Var2 : fr6Var.b.k) {
                    sw8 sw8Var = au1.a;
                    au1.a(canvas, w69Var2, fr6Var.c.b.a);
                }
                return dj9.a;
            case 6:
                or6 or6Var = (or6) this.Y;
                fp6 fp6Var4 = (fp6) obj;
                fp6Var4.getClass();
                List list = fp6Var4.c;
                short s = or6Var.Y;
                short s2 = or6Var.X;
                or6 or6Var2 = fp6Var4.a;
                if (or6Var2 == or6Var) {
                    return fp6Var4;
                }
                float f7 = s2;
                float f8 = f7 / or6Var2.X;
                float f9 = s;
                float f10 = f9 / or6Var2.Y;
                float fA2 = v62.A((float) Math.sqrt((f7 * f9) / (r4 * r3)), 0.5f, 1.6f);
                List listH = i52.h(fp6Var4.d, list.size(), or6Var);
                ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                for (Object obj2 : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        Throwable th2 = th;
                        r55.l0();
                        throw th2;
                    }
                    vu0 vu0Var2 = (vu0) obj2;
                    Throwable th3 = th;
                    if (vu0Var2.h) {
                        f = vu0Var2.a * f8;
                        f2 = vu0Var2.b * f10;
                        fA = v62.A(vu0Var2.c * fA2, 0.3f, 1.8f);
                        f3 = 0.0f;
                        i = 248;
                        f4 = 0.0f;
                        f5 = 0.0f;
                        f6 = 0.0f;
                        vu0Var = vu0Var2;
                    } else {
                        vu0Var = (vu0) listH.get(i2);
                        i = 191;
                        f = 0.0f;
                        f2 = 0.0f;
                        fA = 0.0f;
                        f4 = 0.0f;
                        f5 = 0.0f;
                        f6 = 0.0f;
                        f3 = vu0Var2.g;
                    }
                    arrayList.add(vu0.a(vu0Var, f, f2, fA, f4, f5, f6, f3, i));
                    i2 = i3;
                    th = th3;
                }
                List<dm8> list2 = fp6Var4.j;
                ArrayList arrayList2 = new ArrayList(j81.r0(list2, 10));
                for (dm8 dm8Var : list2) {
                    arrayList2.add(dm8.a(dm8Var, null, v62.A(dm8Var.d * f8, 0.0f, f7), v62.A(dm8Var.e * f10, 0.0f, f9), v62.A(dm8Var.f * fA2, 0.25f, 4.0f), 0.0f, false, 199));
                }
                List<w69> list3 = fp6Var4.k;
                ArrayList arrayList3 = new ArrayList(j81.r0(list3, 10));
                for (w69 w69Var3 : list3) {
                    arrayList3.add(w69.a(w69Var3, null, null, null, 0, v62.A(w69Var3.e * f8, 0.0f, f7), v62.A(w69Var3.f * f10, 0.0f, f9), v62.A(w69Var3.g * fA2, 0.3f, 4.0f), 0.0f, 143));
                }
                dd6 dd6Var = fp6Var4.h;
                return fp6.a(fp6Var4, or6Var, null, arrayList, null, null, null, 0.0f, dd6.a(dd6Var, 0.0f, dd6Var.b * f8, dd6Var.c * f10, 0, false, 0.0f, 0.0f, 0.0f, null, false, null, 2041), null, arrayList2, arrayList3, null, 0, null, null, 31098);
            case 7:
                y43 y43Var = (y43) this.Y;
                fp6 fp6Var5 = (fp6) obj;
                fp6Var5.getClass();
                return fp6.a(fp6Var5, null, null, null, null, c53.a(fp6Var5.e, 0.0f, 0.0f, y43Var.X, y43Var.Y, 0.0f, y43Var.Z, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 8147), null, 0.0f, null, null, null, null, null, 0, null, null, 32751);
            case 8:
                tm5 tm5Var = (tm5) this.Y;
                lm5 lm5Var = (lm5) obj;
                lm5Var.getClass();
                return lm5.a(lm5Var, tm5Var, 0, null, 0, 0L, 30);
            case 9:
                ((et) ((r81) this.Y).i0).addLast(obj);
                return dj9.a;
            case DictionaryEntry.BASE_FORM /* 10 */:
                Float f11 = (Float) this.Y;
                ww7 ww7Var = (ww7) obj;
                ww7Var.getClass();
                if (f11 != null) {
                    uw7.k(ww7Var, new ty6(v62.A(f11.floatValue(), 0.0f, 1.0f), new x31(0.0f, 1.0f), 0));
                }
                return dj9.a;
            case DictionaryEntry.READING /* 11 */:
                ((et) ((w30) this.Y).f).addLast(obj);
                return dj9.a;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                es2 es2Var = (es2) this.Y;
                ww7 ww7Var2 = (ww7) obj;
                if (es2Var.a() > 0.0f) {
                    uw7.k(ww7Var2, new ty6(es2Var.a(), new x31(0.0f, 1.0f), 0));
                }
                return dj9.a;
            case 13:
                return wl1.n(((NumberFormat) this.Y).format(((Long) obj).longValue()), "");
            case 14:
                xa7 xa7Var = (xa7) this.Y;
                ((k42) obj).getClass();
                return new ca(xa7Var, (byte) 15);
            case 15:
                ((fg1) this.Y).y(obj);
                return dj9.a;
            case 16:
                fc7 fc7Var = (fc7) this.Y;
                Throwable th4 = (Throwable) obj;
                CancellationException cancellationException = new CancellationException("Recomposer effect job completed");
                cancellationException.initCause(th4);
                synchronized (fc7Var.c) {
                    try {
                        t14 t14Var = fc7Var.d;
                        if (t14Var != null) {
                            sj8 sj8Var = fc7Var.u;
                            cc7 cc7Var = cc7.Y;
                            sj8Var.getClass();
                            sj8Var.n(null, cc7Var);
                            t14Var.j(cancellationException);
                            fc7Var.r = null;
                            t14Var.n0(new y97(fc7Var, th4, (byte) 5));
                        } else {
                            fc7Var.e = cancellationException;
                            sj8 sj8Var2 = fc7Var.u;
                            cc7 cc7Var2 = cc7.X;
                            sj8Var2.getClass();
                            sj8Var2.n(null, cc7Var2);
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
                return dj9.a;
            case 17:
                ((kc7) this.Y).a((sc2) obj);
                return dj9.a;
            case 18:
                t41 t41Var = (t41) this.Y;
                Cursor cursor = (Cursor) obj;
                String strP0 = sd0.p0(cursor, "id");
                String str = strP0 == null ? "" : strP0;
                String strP02 = sd0.p0(cursor, "title");
                String str2 = strP02 == null ? "" : strP02;
                String strP03 = sd0.p0(cursor, "artistNames");
                String str3 = strP03 == null ? "" : strP03;
                String strP04 = sd0.p0(cursor, "artistIds");
                String str4 = strP04 == null ? "" : strP04;
                Long lS = sd0.S(cursor, "year");
                Integer numValueOf = lS != null ? Integer.valueOf((int) lS.longValue()) : null;
                String strP05 = sd0.p0(cursor, "thumbnailUrl");
                String strP06 = sd0.p0(cursor, "playlistId");
                Long lS2 = sd0.S(cursor, "songCount");
                t41Var.b(new dc(str, str2, str3, str4, numValueOf, strP05, strP06, lS2 != null ? Integer.valueOf((int) lS2.longValue()) : null, sd0.S(cursor, "savedAt"), 0L, sd0.M(cursor, "uploaded"), 512));
                return dj9.a;
            case 19:
                t41 t41Var2 = (t41) this.Y;
                Cursor cursor2 = (Cursor) obj;
                String strP07 = sd0.p0(cursor2, "id");
                if (strP07 == null) {
                    strP07 = "";
                }
                String strP08 = sd0.p0(cursor2, "name");
                if (strP08 == null) {
                    strP08 = "";
                }
                t41Var2.b(new bu(strP07, strP08, sd0.p0(cursor2, "thumbnailUrl"), sd0.M(cursor2, "isChannel"), sd0.S(cursor2, "followedAt"), 0L, sd0.M(cursor2, "podcastChannel")));
                return dj9.a;
            case 20:
                s4 s4Var = (s4) this.Y;
                Cursor cursor3 = (Cursor) obj;
                boolean zM = sd0.M(cursor3, "pinned");
                String strP09 = sd0.p0(cursor3, "songId");
                String str5 = strP09 == null ? "" : strP09;
                String strP010 = sd0.p0(cursor3, "source");
                String str6 = strP010 == null ? "" : strP010;
                String strP011 = zM ? sd0.p0(cursor3, "synced") : null;
                String strP012 = zM ? sd0.p0(cursor3, "plain") : null;
                Long lS3 = sd0.S(cursor3, "offsetMs");
                int iLongValue = (int) (lS3 != null ? lS3.longValue() : 0L);
                Long lS4 = sd0.S(cursor3, "romanize");
                s4Var.b(new c15(str5, str6, strP011, strP012, iLongValue, zM, 0L, (lS4 != null ? lS4.longValue() : 1L) != 0, 960));
                return dj9.a;
            case 21:
                p70 p70Var = (p70) this.Y;
                Cursor cursor4 = (Cursor) obj;
                String strP013 = sd0.p0(cursor4, "songId");
                if (strP013 == null) {
                    strP013 = "";
                }
                String strP014 = sd0.p0(cursor4, "source");
                String str7 = strP014 != null ? strP014 : "";
                Long lS5 = sd0.S(cursor4, "pickedAt");
                p70Var.b(new l25(lS5 != null ? lS5.longValue() : 0L, strP013, str7));
                return dj9.a;
            case 22:
                x41 x41Var = (x41) this.Y;
                Cursor cursor5 = (Cursor) obj;
                String strP015 = sd0.p0(cursor5, "id");
                String str8 = strP015 == null ? "" : strP015;
                String strP016 = sd0.p0(cursor5, "type");
                String str9 = strP016 == null ? "" : strP016;
                String strP017 = sd0.p0(cursor5, "targetId");
                String str10 = strP017 == null ? "" : strP017;
                String strP018 = sd0.p0(cursor5, "title");
                String str11 = strP018 == null ? "" : strP018;
                String strP019 = sd0.p0(cursor5, "subtitle");
                String strP020 = sd0.p0(cursor5, "thumbnailUrl");
                boolean zM2 = sd0.M(cursor5, "explicit");
                Long lS6 = sd0.S(cursor5, "createdAt");
                x41Var.b(new nd6(str8, str9, str10, str11, strP019, strP020, zM2, lS6 != null ? lS6.longValue() : 0L));
                return dj9.a;
            case 23:
                t41 t41Var3 = (t41) this.Y;
                Cursor cursor6 = (Cursor) obj;
                String strP021 = sd0.p0(cursor6, "id");
                String str12 = strP021 == null ? "" : strP021;
                String strP022 = sd0.p0(cursor6, "title");
                String str13 = strP022 == null ? "" : strP022;
                String strP023 = sd0.p0(cursor6, "author");
                String strP024 = sd0.p0(cursor6, "thumbnailUrl");
                String strP025 = sd0.p0(cursor6, "channelId");
                Long lS7 = sd0.S(cursor6, "savedAt");
                Long lS8 = sd0.S(cursor6, "episodeCount");
                t41Var3.b(new wm6(str12, str13, strP023, strP024, strP025, lS7, 0L, lS8 != null ? Integer.valueOf((int) lS8.longValue()) : null));
                return dj9.a;
            case 24:
                dj9 dj9Var = dj9.a;
                kb kbVar = (kb) this.Y;
                Cursor cursor7 = (Cursor) obj;
                String strP026 = sd0.p0(cursor7, "songId");
                if (strP026 == null) {
                    strP026 = "";
                }
                Long lS9 = sd0.S(cursor7, "day");
                long jLongValue = lS9 != null ? lS9.longValue() : 0L;
                Long lS10 = sd0.S(cursor7, "at");
                long jLongValue2 = lS10 != null ? lS10.longValue() : 0L;
                HashMap map = (HashMap) kbVar.Y;
                long[] jArr = (long[]) kbVar.Z;
                yc7 yc7Var = (yc7) kbVar.h0;
                yy2 yy2Var = (yy2) kbVar.i0;
                Integer num = (Integer) map.get(strP026);
                if (num != null) {
                    int iIntValue = num.intValue();
                    int i4 = yc7Var.X;
                    int i5 = i4 * 3;
                    jArr[i5] = iIntValue;
                    jArr[i5 + 1] = jLongValue;
                    jArr[i5 + 2] = jLongValue2;
                    int i6 = i4 + 1;
                    yc7Var.X = i6;
                    if (i6 == 500 && yc7Var.X != 0) {
                        yy2Var.x(new p70((Object) jArr, (Object) yc7Var, (byte) 12), "removed");
                        yc7Var.X = 0;
                    }
                }
                return dj9Var;
            case 25:
                kb kbVar2 = (kb) this.Y;
                Cursor cursor8 = (Cursor) obj;
                String strP027 = sd0.p0(cursor8, "id");
                String str14 = strP027 == null ? "" : strP027;
                String strP028 = sd0.p0(cursor8, "title");
                String str15 = strP028 == null ? "" : strP028;
                String strP029 = sd0.p0(cursor8, "artistNames");
                String str16 = strP029 == null ? "" : strP029;
                String strP030 = sd0.p0(cursor8, "artistIds");
                String str17 = strP030 == null ? "" : strP030;
                String strP031 = sd0.p0(cursor8, "albumId");
                String strP032 = sd0.p0(cursor8, "albumTitle");
                Long lS11 = sd0.S(cursor8, "durationSec");
                kbVar2.b(new xb8(str14, str15, str16, str17, strP031, strP032, lS11 != null ? Integer.valueOf((int) lS11.longValue()) : null, sd0.p0(cursor8, "thumbnailUrl"), sd0.M(cursor8, "explicit"), sd0.M(cursor8, "isVideo"), sd0.S(cursor8, "likedAt"), sd0.S(cursor8, "addedAt"), null, sd0.M(cursor8, "blocked"), sd0.M(cursor8, "uploaded"), sd0.M(cursor8, "episode"), 61440));
                return dj9.a;
            case 26:
                ro2 ro2Var = (ro2) this.Y;
                bz2 bz2Var = (bz2) obj;
                bz2Var.getClass();
                ro2Var.i = bz2Var;
                return dj9.a;
            case 27:
                qn7 qn7Var = ((on7) this.Y).Z;
                return Boolean.valueOf(qn7Var != null ? qn7Var.c(obj) : true);
            case 28:
                lq7 lq7Var = (lq7) this.Y;
                float fFloatValue = ((Float) obj).floatValue();
                b86 b86Var = lq7Var.a;
                float fH = b86Var.h() + fFloatValue + lq7Var.g;
                float fA3 = v62.A(fH, 0.0f, lq7Var.f.h());
                boolean z = fH == fA3;
                float fH2 = fA3 - b86Var.h();
                int iRound = Math.round(fH2);
                b86Var.i(b86Var.h() + iRound);
                lq7Var.g = fH2 - iRound;
                if (!z) {
                    fFloatValue = fH2;
                }
                return Float.valueOf(fFloatValue);
            default:
                oc9 oc9Var = (oc9) this.Y;
                sp5 sp5Var = (sp5) obj;
                sp5Var.getClass();
                oc9 oc9Var2 = sp5Var instanceof oc9 ? (oc9) sp5Var : null;
                return Boolean.valueOf(tt3.o0(oc9Var2 != null ? oc9Var2.a : null, oc9Var.a));
        }
    }
}
