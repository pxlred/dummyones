package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Size;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class aa implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    public /* synthetic */ aa(aj0 aj0Var, Context context, im1 im1Var, zq5 zq5Var, zq5 zq5Var2) {
        this.X = (byte) 16;
        this.Y = aj0Var;
        this.Z = context;
        this.h0 = im1Var;
        this.j0 = zq5Var;
        this.i0 = zq5Var2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b;
        uh4 uh4Var;
        tk4 tk4VarC0;
        byte b2;
        byte b3 = 26;
        byte b4 = 13;
        byte b5 = 6;
        byte b6 = 4;
        byte b7 = 2;
        final byte b8 = 1;
        switch (this.X) {
            case 0:
                v9 v9Var = (v9) this.Y;
                rd1 rd1Var = (rd1) this.Z;
                String str = (String) this.h0;
                tt3 tt3Var = (tt3) this.i0;
                ba baVar = new ba((zq5) this.j0);
                Bundle bundle = rd1Var.g;
                str.getClass();
                rd1Var.c(str);
                rd1Var.e.put(str, new x9(baVar, tt3Var));
                LinkedHashMap linkedHashMap = rd1Var.f;
                if (linkedHashMap.containsKey(str)) {
                    Object obj2 = linkedHashMap.get(str);
                    linkedHashMap.remove(str);
                    baVar.c(obj2);
                }
                n9 n9Var = (n9) mj7.C0(bundle, str, n9.class);
                if (n9Var != null) {
                    bundle.remove(str);
                    baVar.c(tt3Var.G0(n9Var.Y, n9Var.X));
                }
                v9Var.a = new z9(rd1Var, str, tt3Var, (byte) 1);
                return new ca(v9Var, (byte) 0);
            case 1:
                h69 h69Var = (h69) this.Y;
                dj djVar = (dj) this.Z;
                ol3 ol3Var = (ol3) this.h0;
                zu7 zu7Var = (zu7) this.i0;
                h13 h13Var = (h13) this.j0;
                tc4 tc4Var = (tc4) obj;
                jc4 jc4Var = djVar.a;
                tc4Var.h = h69Var;
                tc4Var.i = ol3Var;
                tc4Var.c = zu7Var;
                tc4Var.d = h13Var;
                tc4Var.e = jc4Var != null ? jc4Var.t0 : null;
                tc4Var.f = jc4Var != null ? jc4Var.u0 : null;
                tc4Var.g = jc4Var != null ? (cu9) dt1.M(jc4Var, jg1.v) : null;
                return dj9.a;
            case 2:
                List list = (List) this.Y;
                wp7 wp7Var = (wp7) this.Z;
                im1 im1Var = (im1) this.h0;
                bq bqVar = (bq) this.i0;
                zq5 zq5Var = (zq5) this.j0;
                lb4 lb4Var = (lb4) obj;
                lb4Var.getClass();
                lb4Var.c0(list.size(), new z8(new nj1((byte) 12), list, (byte) 14), new b9(list, (byte) 8), new ce1(802480018, true, new c9(b8, wp7Var, list)));
                Long l = (Long) bo1.b.getValue();
                if (l != null) {
                    lb4.b0(lb4Var, null, new ce1(1130727925, true, new la4((Object) im1Var, (Object) bqVar, (Object) l, (Object) zq5Var, (byte) 6)), 3);
                }
                return dj9.a;
            case 3:
                u20 u20Var = (u20) this.Y;
                final a30 a30Var = (a30) this.Z;
                e86 e86Var = a30Var.h;
                im1 im1Var2 = (im1) this.h0;
                Context context = (Context) this.i0;
                i88 i88Var = (i88) this.j0;
                lb4 lb4Var2 = (lb4) obj;
                lb4Var2.getClass();
                if (u20Var != null) {
                    lb4.b0(lb4Var2, null, new ce1(1021941283, true, new yf0(u20Var, b6)), 3);
                }
                if (u20Var == null) {
                    int iOrdinal = a30Var.a().ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1 || iOrdinal == 2) {
                            final byte b9 = 0;
                            lb4.b0(lb4Var2, null, new ce1(-61761845, true, new x13() { // from class: sh2
                                @Override // defpackage.x13
                                public final Object d(Object obj3, Object obj4, Object obj5) {
                                    Object tg7Var;
                                    byte b10 = b9;
                                    dj9 dj9Var = dj9.a;
                                    a30 a30Var2 = a30Var;
                                    switch (b10) {
                                        case 0:
                                            lf1 lf1Var = (lf1) obj4;
                                            int iIntValue = ((Integer) obj5).intValue();
                                            ((o94) obj3).getClass();
                                            b33 b33Var = (b33) lf1Var;
                                            if (!b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                                b33Var.V();
                                                break;
                                            } else {
                                                mi2.c(rw.Y(-1074924786, new cy1(a30Var2, m52.n(a30Var2.f, b33Var), (byte) 2), b33Var), b33Var, 6);
                                                break;
                                            }
                                        default:
                                            lf1 lf1Var2 = (lf1) obj4;
                                            int iIntValue2 = ((Integer) obj5).intValue();
                                            ((o94) obj3).getClass();
                                            b33 b33Var2 = (b33) lf1Var2;
                                            if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                                b33Var2.V();
                                                break;
                                            } else {
                                                String str2 = (String) a30Var2.g.getValue();
                                                String strI = un9.i(R.string.sound_eq_autoeq_search_hint, b33Var2);
                                                boolean zI = b33Var2.i(a30Var2);
                                                Object objP = b33Var2.P();
                                                if (zI || objP == kf1.a) {
                                                    objP = new x20(a30Var2, (byte) 1);
                                                    b33Var2.k0(objP);
                                                }
                                                mi2.g(0, b33Var2, (h13) objP, str2, strI);
                                                t20 t20Var = (t20) a30Var2.e.getValue();
                                                try {
                                                    tg7Var = Long.valueOf(Long.parseLong(rp8.D0(kp2.A0(a30Var2.b.d, cx0.a)).toString()));
                                                } catch (Throwable th) {
                                                    tg7Var = new tg7(th);
                                                }
                                                if (tg7Var instanceof tg7) {
                                                    tg7Var = null;
                                                }
                                                Long l2 = (Long) tg7Var;
                                                if (t20Var != null && l2 != null && l2.longValue() > 0) {
                                                    b33Var2.b0(1935131391);
                                                    z69.b(un9.j(R.string.sound_eq_autoeq_db_info, new Object[]{Integer.valueOf(t20Var.a.size()), String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(l2.longValue() / 1048576.0d)}, 1))}, b33Var2), rr5.g0(il5.b, 20.0f, 2.0f), ((k76) b33Var2.k(i89.a)).g, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(i89.b)).e, b33Var2, 48, 0, 131064);
                                                    b33Var2.q(false);
                                                    break;
                                                } else {
                                                    b33Var2.b0(1935521526);
                                                    b33Var2.q(false);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                    return dj9Var;
                                }
                            }), 3);
                        } else if (iOrdinal == 3) {
                            lb4.b0(lb4Var2, null, new ce1(1767444492, true, new x13() { // from class: sh2
                                @Override // defpackage.x13
                                public final Object d(Object obj3, Object obj4, Object obj5) {
                                    Object tg7Var;
                                    byte b10 = b8;
                                    dj9 dj9Var = dj9.a;
                                    a30 a30Var2 = a30Var;
                                    switch (b10) {
                                        case 0:
                                            lf1 lf1Var = (lf1) obj4;
                                            int iIntValue = ((Integer) obj5).intValue();
                                            ((o94) obj3).getClass();
                                            b33 b33Var = (b33) lf1Var;
                                            if (!b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                                b33Var.V();
                                                break;
                                            } else {
                                                mi2.c(rw.Y(-1074924786, new cy1(a30Var2, m52.n(a30Var2.f, b33Var), (byte) 2), b33Var), b33Var, 6);
                                                break;
                                            }
                                        default:
                                            lf1 lf1Var2 = (lf1) obj4;
                                            int iIntValue2 = ((Integer) obj5).intValue();
                                            ((o94) obj3).getClass();
                                            b33 b33Var2 = (b33) lf1Var2;
                                            if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                                b33Var2.V();
                                                break;
                                            } else {
                                                String str2 = (String) a30Var2.g.getValue();
                                                String strI = un9.i(R.string.sound_eq_autoeq_search_hint, b33Var2);
                                                boolean zI = b33Var2.i(a30Var2);
                                                Object objP = b33Var2.P();
                                                if (zI || objP == kf1.a) {
                                                    objP = new x20(a30Var2, (byte) 1);
                                                    b33Var2.k0(objP);
                                                }
                                                mi2.g(0, b33Var2, (h13) objP, str2, strI);
                                                t20 t20Var = (t20) a30Var2.e.getValue();
                                                try {
                                                    tg7Var = Long.valueOf(Long.parseLong(rp8.D0(kp2.A0(a30Var2.b.d, cx0.a)).toString()));
                                                } catch (Throwable th) {
                                                    tg7Var = new tg7(th);
                                                }
                                                if (tg7Var instanceof tg7) {
                                                    tg7Var = null;
                                                }
                                                Long l2 = (Long) tg7Var;
                                                if (t20Var != null && l2 != null && l2.longValue() > 0) {
                                                    b33Var2.b0(1935131391);
                                                    z69.b(un9.j(R.string.sound_eq_autoeq_db_info, new Object[]{Integer.valueOf(t20Var.a.size()), String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(l2.longValue() / 1048576.0d)}, 1))}, b33Var2), rr5.g0(il5.b, 20.0f, 2.0f), ((k76) b33Var2.k(i89.a)).g, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(i89.b)).e, b33Var2, 48, 0, 131064);
                                                    b33Var2.q(false);
                                                    break;
                                                } else {
                                                    b33Var2.b0(1935521526);
                                                    b33Var2.q(false);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                    return dj9Var;
                                }
                            }), 3);
                            if (((List) e86Var.getValue()).isEmpty() && !rp8.e0((String) a30Var.g.getValue())) {
                                lb4.b0(lb4Var2, null, oz.l, 3);
                            }
                            List list2 = (List) e86Var.getValue();
                            lb4Var2.c0(list2.size(), new z8(new ah2((byte) 6), list2, (byte) 16), new b9(list2, (byte) 9), new ce1(802480018, true, new tb7(list2, im1Var2, context, a30Var, i88Var, (byte) 1)));
                        } else if (iOrdinal != 4) {
                            k91.d();
                            return null;
                        }
                    }
                } else {
                    List list3 = u20Var.b;
                    lb4Var2.c0(list3.size(), new z8(new ah2((byte) 7), list3, (byte) 17), new b9(list3, (byte) 10), new ce1(802480018, true, new ji2(list3, a30Var, (byte) 0)));
                }
                return dj9.a;
            case 4:
                List list4 = (List) this.Y;
                yc7 yc7Var = (yc7) this.Z;
                List list5 = (List) this.h0;
                h13 h13Var2 = (h13) this.i0;
                x84 x84Var = (x84) this.j0;
                su6 su6Var = (su6) obj;
                tq8 tq8Var = su6Var.e;
                int iD = tq8Var != null ? tq8Var.d() : 0;
                int iC = 0;
                for (int i = 0; i < iD; i++) {
                    q26 q26Var = x84Var.t;
                    q26 q26Var2 = q26.X;
                    tq8 tq8Var2 = su6Var.e;
                    iC += (int) (q26Var == q26Var2 ? (tq8Var2 != null ? tq8Var2.c(i) : 0L) & 4294967295L : (tq8Var2 != null ? tq8Var2.c(i) : 0L) >> 32);
                }
                if (list4 != null) {
                    list4.add(Integer.valueOf(iC));
                }
                if (yc7Var.X != list5.size()) {
                    yc7Var.X++;
                } else if (h13Var2 != null && list4 != null) {
                    h13Var2.b(new a94(list4));
                }
                return dj9.a;
            case 5:
                List list6 = (List) this.Y;
                Context context2 = (Context) this.Z;
                im1 im1Var3 = (im1) this.h0;
                wb4 wb4Var = (wb4) this.i0;
                mx0 mx0Var = (mx0) this.j0;
                String str2 = (String) obj;
                str2.getClass();
                Iterator it = list6.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i2 = -1;
                    } else if (!tt3.o0(((ix0) it.next()).a.a, str2)) {
                        i2++;
                    }
                }
                int i3 = i2;
                if (i3 < 0) {
                    e86 e86Var2 = jb9.a;
                    wl1.x(context2, R.string.live_chat_quote_gone, null);
                } else {
                    rr5.Y(im1Var3, null, null, new um4(wb4Var, i3, mx0Var, str2, null), 3);
                }
                return dj9.a;
            case 6:
                List list7 = (List) this.Y;
                fx0 fx0Var = (fx0) this.Z;
                mx0 mx0Var2 = (mx0) this.h0;
                xk7 xk7Var = (xk7) this.i0;
                v13 v13Var = (v13) this.j0;
                lb4 lb4Var3 = (lb4) obj;
                lb4Var3.getClass();
                lb4Var3.c0(list7.size(), new yf4(new ff4((byte) 9), list7, b8), new yf4(new ff4((byte) 10), list7, b7), new ce1(802480018, true, new tb7(list7, fx0Var, mx0Var2, xk7Var, v13Var)));
                return dj9.a;
            case 7:
                String str3 = (String) this.h0;
                String str4 = (String) this.Y;
                f13 f13Var = (f13) this.Z;
                String str5 = (String) this.i0;
                f13 f13Var2 = (f13) this.j0;
                ww7 ww7Var = (ww7) obj;
                ww7Var.getClass();
                uw7.f(ww7Var, str3);
                uw7.l(ww7Var, 0);
                ww7Var.a(kw7.b, new u3(str4, new u50(f13Var2, (byte) 10)));
                if (f13Var != null) {
                    uw7.d(ww7Var, str5, new u50(f13Var, (byte) 11));
                }
                return dj9.a;
            case 8:
                List list8 = (List) this.Y;
                Map map = (Map) this.Z;
                h13 h13Var3 = (h13) this.h0;
                bq bqVar2 = (bq) this.i0;
                k76 k76Var = (k76) this.j0;
                lb4 lb4Var4 = (lb4) obj;
                lb4Var4.getClass();
                lb4Var4.c0(list8.size(), new yf4(new ff4(b3), list8, b5), new b9(list8, (byte) 23), new ce1(802480018, true, new tb7(list8, map, h13Var3, bqVar2, k76Var, (byte) 4)));
                return dj9.a;
            case 9:
                bq bqVar3 = (bq) this.Y;
                f13 f13Var3 = (f13) this.Z;
                wp7 wp7Var2 = (wp7) this.h0;
                fk6 fk6Var = (fk6) this.i0;
                Context context3 = (Context) this.j0;
                byte[] bArr = (byte[]) obj;
                bArr.getClass();
                rr5.Y(bqVar3.b, null, null, new yb((Object) wp7Var2, (Object) fk6Var, (Object) bArr, (Object) context3, (ek1) null, (byte) 20), 3);
                f13Var3.a();
                return dj9.a;
            case DictionaryEntry.BASE_FORM /* 10 */:
                Bitmap bitmap = (Bitmap) this.Y;
                lj3 lj3Var = (lj3) this.Z;
                a86 a86Var = (a86) this.h0;
                a86 a86Var2 = (a86) this.i0;
                zq5 zq5Var2 = (zq5) this.j0;
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                float fH = a86Var.h();
                float fH2 = a86Var2.h() * Math.max(fH / width, fH / height);
                float width2 = bitmap.getWidth() * fH2;
                float height2 = bitmap.getHeight() * fH2;
                n92.v0(n92Var, lj3Var, 0L, (bitmap.getWidth() << 32) | (bitmap.getHeight() & 4294967295L), (k75.m0(Float.intBitsToFloat((int) (((dy5) zq5Var2.getValue()).a >> 32)) + ((a86Var.h() - width2) / 2.0f)) << 32) | (k75.m0(Float.intBitsToFloat((int) (((dy5) zq5Var2.getValue()).a & 4294967295L)) + ((a86Var.h() - height2) / 2.0f)) & 4294967295L), (k75.m0(width2) << 32) | (k75.m0(height2) & 4294967295L), 0.0f, null, 0, 992);
                return dj9.a;
            case DictionaryEntry.READING /* 11 */:
                r98 r98Var = (r98) this.Y;
                fe8 fe8Var = (fe8) this.Z;
                z83 z83Var = (z83) this.h0;
                b86 b86Var = (b86) this.i0;
                a86 a86Var3 = (a86) this.j0;
                int iIndexOf = r98Var.indexOf(fe8Var);
                s35 s35Var = s35.a;
                b86Var.i(iIndexOf);
                a86Var3.i(0.0f);
                ((de6) z83Var).a(0);
                return dj9.a;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                List list9 = (List) this.Y;
                String str6 = (String) this.h0;
                ny3 ny3Var = (ny3) this.Z;
                String str7 = (String) this.i0;
                b66 b66Var = (b66) this.j0;
                lb4 lb4Var5 = (lb4) obj;
                lb4Var5.getClass();
                if (list9.isEmpty()) {
                    lb4.b0(lb4Var5, "empty", new ce1(429256952, true, new gc1(str6, b5)), 2);
                }
                lb4Var5.c0(list9.size(), new yf4(new o84((byte) 25), list9, (byte) 22), new vv4(list9, (byte) 7), new ce1(2039820996, true, new tb7(list9, ny3Var, str7, b66Var, list9, (byte) 5)));
                return dj9.a;
            case 13:
                Context context4 = (Context) this.Y;
                zq5 zq5Var3 = (zq5) this.j0;
                zq5 zq5Var4 = (zq5) this.Z;
                bi4 bi4Var = (bi4) this.h0;
                zq5 zq5Var5 = (zq5) this.i0;
                k42 k42Var = (k42) obj;
                k42Var.getClass();
                Handler handler = new Handler(Looper.getMainLooper());
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                ad7 ad7Var = new ad7();
                mv6 mv6Var = new mv6(k26.m(new xi3((byte) 2).Y));
                gk3.t(mv6Var);
                lv6 lv6Var = new lv6(mv6Var);
                lv6Var.v = lv6.C;
                lv6Var.H(new ba(zq5Var3));
                xi3 xi3Var = new xi3((byte) 0);
                xi3Var.Y.y(fj3.Y, 0);
                xi3Var.Y.y(gk3.B, new wf7(t.z0, new xf7(new Size(1280, 720))));
                fj3 fj3Var = new fj3(k26.m(xi3Var.Y));
                gk3.t(fj3Var);
                if (((Integer) fj3Var.a(fj3.i0, 1)).intValue() == 4) {
                    if (((Boolean) fj3Var.a(fj3.k0, Boolean.FALSE)).booleanValue()) {
                        qi0.n("setOutputImageRotationEnabled(true) is not supported when PRIVATE format is used.");
                        return null;
                    }
                }
                aj3 aj3Var = new aj3(fj3Var);
                cd9 cd9Var = new cd9(new aa((Object) atomicBoolean, (Object) handler, (Object) atomicBoolean2, (Object) k42Var, (Object) zq5Var4, (byte) 14));
                synchronized (aj3Var.u) {
                    try {
                        dj3 dj3Var = aj3Var.v;
                        b = 18;
                        if (dj3Var != null) {
                            dj3Var.i(executorServiceNewSingleThreadExecutor, new vl1(cd9Var, b));
                        }
                        if (aj3Var.x == null) {
                            aj3Var.d = 1;
                            aj3Var.q();
                        }
                        aj3Var.w = executorServiceNewSingleThreadExecutor;
                        aj3Var.x = cd9Var;
                    } finally {
                    }
                }
                yv6 yv6Var = yv6.b;
                context4.getClass();
                lu1 lu1Var = yv6.b.a;
                synchronized (lu1Var.Y) {
                    Object obj3 = dk1.a;
                    int iE = Build.VERSION.SDK_INT >= 34 ? y3.e(context4) : 0;
                    LinkedHashMap linkedHashMap2 = sh4.a;
                    synchronized (linkedHashMap2) {
                        try {
                            Integer numValueOf = Integer.valueOf(iE);
                            Object obj4 = linkedHashMap2.get(numValueOf);
                            Object obj5 = obj4;
                            if (obj4 == null) {
                                uh4 uh4Var2 = new uh4();
                                linkedHashMap2.put(numValueOf, uh4Var2);
                                obj5 = uh4Var2;
                            }
                            uh4Var = (uh4) obj5;
                        } finally {
                        }
                    }
                    lu1Var.j0 = uh4Var;
                    tk4VarC0 = (l23) lu1Var.Z;
                    b2 = 15;
                    if (tk4VarC0 == null) {
                        cs0 cs0Var = new cs0(context4, null);
                        tk4 tk4Var = (tk4) lu1Var.h0;
                        nv0 nv0VarN0 = r55.n0(r55.n0(tk4Var instanceof l23 ? (l23) tk4Var : new l23(tk4Var), new vl1((Object) new g94(cs0Var, (byte) 11), (byte) 19), a32.a()), new or1(new vl1((Object) new ox3(lu1Var, cs0Var, context4, b6), (byte) 20), b2), a32.a());
                        lu1Var.Z = nv0VarN0;
                        nv0VarN0.a(new n23(nv0VarN0, new or1((Object) lu1Var, (byte) 28), (byte) 0), a32.a());
                        tk4VarC0 = r55.c0(nv0VarN0);
                    }
                }
                nv0 nv0VarN02 = r55.n0(tk4VarC0, new or1(new df5(new vq6(b), (byte) 27), b2), a32.a());
                nv0VarN02.a(new cj3(atomicBoolean2, nv0VarN02, ad7Var, k42Var, bi4Var, lv6Var, aj3Var, zq5Var5), st3.t(context4));
                return new e17(atomicBoolean2, k42Var, aj3Var, executorServiceNewSingleThreadExecutor, ad7Var, lv6Var, zq5Var3);
            case 14:
                AtomicBoolean atomicBoolean3 = (AtomicBoolean) this.Y;
                Handler handler2 = (Handler) this.Z;
                AtomicBoolean atomicBoolean4 = (AtomicBoolean) this.h0;
                k42 k42Var2 = (k42) this.i0;
                zq5 zq5Var6 = (zq5) this.j0;
                String str8 = (String) obj;
                str8.getClass();
                if (atomicBoolean3.compareAndSet(false, true)) {
                    handler2.post(new dh1(atomicBoolean4, k42Var2, handler2, str8, zq5Var6, atomicBoolean3));
                }
                return dj9.a;
            case 15:
                List list10 = (List) this.Y;
                im1 im1Var4 = (im1) this.Z;
                v13 v13Var2 = (v13) this.h0;
                DateFormat dateFormat = (DateFormat) this.i0;
                zq5 zq5Var7 = (zq5) this.j0;
                lb4 lb4Var6 = (lb4) obj;
                lb4Var6.getClass();
                lb4Var6.c0(list10.size(), new yf4(new n07(b3), list10, (byte) 29), new vv4(list10, (byte) 13), new ce1(802480018, true, new tb7(list10, im1Var4, v13Var2, dateFormat, zq5Var7, (byte) 0)));
                return dj9.a;
            case 16:
                aj0 aj0Var = (aj0) this.Y;
                Context context5 = (Context) this.Z;
                im1 im1Var5 = (im1) this.h0;
                zq5 zq5Var8 = (zq5) this.j0;
                zq5 zq5Var9 = (zq5) this.i0;
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                if (iIntValue == 0) {
                    aj0Var.c1(r62.d, 0);
                    context5.getClass();
                    try {
                        context5.getSharedPreferences("downloads_images", 0).edit().putInt("image_cache_max_mb", 0).apply();
                    } catch (Throwable unused) {
                    }
                    rr5.Y(im1Var5, mw1.Z, null, new v7(context5, false ? 1 : 0, b4), 2);
                } else if (iIntValue * 1048576 < ((q68) zq5Var8.getValue()).c) {
                    zq5Var9.setValue(num);
                } else {
                    aj0Var.c1(r62.d, num);
                    context5.getClass();
                    try {
                        context5.getSharedPreferences("downloads_images", 0).edit().putInt("image_cache_max_mb", iIntValue).apply();
                    } catch (Throwable unused2) {
                    }
                }
                return dj9.a;
            case 17:
                qq1 qq1Var = (qq1) this.Y;
                gy5 gy5Var = (gy5) this.Z;
                h69 h69Var2 = (h69) this.h0;
                rc4 rc4Var = (rc4) this.i0;
                nb8 nb8Var = (nb8) this.j0;
                r74 r74Var = (r74) obj;
                r74Var.d();
                lt0 lt0Var = r74Var.X;
                float fH3 = qq1Var.c.h();
                if (fH3 != 0.0f) {
                    long j = h69Var2.b;
                    int i4 = q79.c;
                    int iN = gy5Var.n((int) (j >> 32));
                    d79 d79VarD = rc4Var.d();
                    qc7 qc7VarC = d79VarD != null ? d79VarD.a.c(iN) : new qc7(0.0f, 0.0f, 0.0f, 0.0f);
                    float fFloor = (float) Math.floor(r74Var.D0(2.0f));
                    if (fFloor < 1.0f) {
                        fFloor = 1.0f;
                    }
                    float f = fFloor / 2.0f;
                    float f2 = qc7VarC.a + f;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (lt0Var.b() >> 32)) - f;
                    if (f2 > fIntBitsToFloat) {
                        f2 = fIntBitsToFloat;
                    }
                    if (f2 >= f) {
                        f = f2;
                    }
                    float fFloor2 = ((int) fFloor) % 2 == 1 ? ((float) Math.floor(f)) + 0.5f : (float) Math.rint(f);
                    long jFloatToRawIntBits = (Float.floatToRawIntBits(fFloor2) << 32) | (Float.floatToRawIntBits(qc7VarC.b) & 4294967295L);
                    long jFloatToRawIntBits2 = (Float.floatToRawIntBits(fFloor2) << 32) | (Float.floatToRawIntBits(qc7VarC.d) & 4294967295L);
                    it0 it0Var = lt0Var.X.c;
                    cd9 cd9VarJ = lt0Var.h0;
                    if (cd9VarJ == null) {
                        cd9VarJ = yd5.j();
                        cd9VarJ.C(1);
                        lt0Var.h0 = cd9VarJ;
                    }
                    Paint paint = (Paint) cd9VarJ.Z;
                    nb8Var.a(fH3, lt0Var.b(), cd9VarJ);
                    if (!tt3.o0((s81) cd9VarJ.i0, null)) {
                        cd9VarJ.u(null);
                    }
                    if (cd9VarJ.Y != 3) {
                        cd9VarJ.s(3);
                    }
                    if (paint.getStrokeWidth() != fFloor) {
                        cd9VarJ.B(fFloor);
                    }
                    if (paint.getStrokeMiter() != 4.0f) {
                        paint.setStrokeMiter(4.0f);
                    }
                    if (cd9VarJ.m() != 0) {
                        cd9VarJ.z(0);
                    }
                    if (cd9VarJ.n() != 0) {
                        cd9VarJ.A(0);
                    }
                    if (!tt3.o0((tj) cd9VarJ.j0, null)) {
                        cd9VarJ.w(null);
                    }
                    if (!paint.isFilterBitmap()) {
                        cd9VarJ.v(1);
                    }
                    it0Var.s(jFloatToRawIntBits, jFloatToRawIntBits2, cd9VarJ);
                }
                return dj9.a;
            default:
                String str9 = (String) this.h0;
                zq5 zq5Var10 = (zq5) this.j0;
                aj0 aj0Var2 = (aj0) this.Y;
                ye9 ye9Var = (ye9) this.Z;
                pj8 pj8Var = (pj8) this.i0;
                String str10 = (String) obj;
                str10.getClass();
                if (str10.equals(str9)) {
                    zq5Var10.setValue("model_custom");
                } else {
                    yd5.q(aj0Var2, ye9Var, pj8Var, str10);
                }
                return dj9.a;
        }
    }

    public /* synthetic */ aa(Context context, zq5 zq5Var, zq5 zq5Var2, bi4 bi4Var, zq5 zq5Var3) {
        this.X = (byte) 13;
        this.Y = context;
        this.j0 = zq5Var;
        this.Z = zq5Var2;
        this.h0 = bi4Var;
        this.i0 = zq5Var3;
    }

    public /* synthetic */ aa(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
        this.i0 = obj4;
        this.j0 = obj5;
    }

    public /* synthetic */ aa(String str, zq5 zq5Var, aj0 aj0Var, ye9 ye9Var, pj8 pj8Var) {
        this.X = (byte) 18;
        this.h0 = str;
        this.j0 = zq5Var;
        this.Y = aj0Var;
        this.Z = ye9Var;
        this.i0 = pj8Var;
    }

    public /* synthetic */ aa(String str, String str2, f13 f13Var, String str3, f13 f13Var2) {
        this.X = (byte) 7;
        this.h0 = str;
        this.Y = str2;
        this.Z = f13Var;
        this.i0 = str3;
        this.j0 = f13Var2;
    }

    public /* synthetic */ aa(ArrayList arrayList, yc7 yc7Var, List list, h13 h13Var, int i, x84 x84Var) {
        this.X = (byte) 4;
        this.Y = arrayList;
        this.Z = yc7Var;
        this.h0 = list;
        this.i0 = h13Var;
        this.j0 = x84Var;
    }

    public /* synthetic */ aa(List list, String str, ny3 ny3Var, String str2, b66 b66Var) {
        this.X = (byte) 12;
        this.Y = list;
        this.h0 = str;
        this.Z = ny3Var;
        this.i0 = str2;
        this.j0 = b66Var;
    }
}
