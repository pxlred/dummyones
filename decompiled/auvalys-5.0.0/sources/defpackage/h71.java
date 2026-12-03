package defpackage;

import ai.onnxruntime.OrtSession;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Log;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h71 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h71(Object obj, Object obj2, Object obj3, Object obj4, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = obj;
        this.k0 = obj2;
        this.l0 = obj3;
        this.m0 = obj4;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws PackageManager.NameNotFoundException {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                ((h71) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return dj9Var;
            case 1:
                return ((h71) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 2:
                ((h71) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return dj9Var;
            case 3:
                return ((h71) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 4:
                return ((h71) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 5:
                ((h71) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return dj9Var;
            case 6:
                ((h71) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return dj9Var;
            case 7:
                ((h71) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return dj9Var;
            case 8:
                ((h71) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return dj9Var;
            case 9:
                return ((h71) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((h71) o((ek1) obj2, obj)).q(dj9Var);
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                return ((h71) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return ((h71) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 13:
                return ((h71) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 14:
                return ((h71) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 15:
                ((h71) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return dj9Var;
            case 16:
                return ((h71) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((h71) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.m0;
        Object obj3 = this.l0;
        Object obj4 = this.k0;
        switch (b) {
            case 0:
                h71 h71Var = new h71((byte[]) obj4, (i71) obj3, (lz7) obj2, ek1Var, (byte) 0);
                h71Var.j0 = obj;
                return h71Var;
            case 1:
                return new h71((List) this.j0, (pj8) obj4, (Map) obj3, (pj8) obj2, ek1Var, (byte) 1);
            case 2:
                h71 h71Var2 = new h71((vn6) obj4, (o49) obj3, (b69) obj2, ek1Var, (byte) 2);
                h71Var2.j0 = obj;
                return h71Var2;
            case 3:
                return new h71((Bitmap) this.j0, (a86) obj4, (a86) obj3, (zq5) obj2, ek1Var, (byte) 3);
            case 4:
                return new h71((List) this.j0, (pj8) obj4, (pj8) obj3, (pj8) obj2, ek1Var, (byte) 4);
            case 5:
                return new h71((bq) this.j0, (rc8) obj4, (v05) obj3, (if9) obj2, ek1Var, (byte) 5);
            case 6:
                return new h71((wp7) this.j0, (xb8) obj4, (String) obj3, (ArrayList) obj2, ek1Var, (byte) 6);
            case 7:
                return new h71((pb6) this.j0, (vz5) obj4, (Context) obj3, (bq) obj2, ek1Var, (byte) 7);
            case 8:
                return new h71((fc5) this.j0, (ej6) obj4, (zq5) obj3, (th6) obj2, ek1Var, (byte) 8);
            case 9:
                return new h71((it6) this.j0, (Bitmap) obj4, (hc6) obj3, (z66) obj2, ek1Var, (byte) 9);
            case DictionaryEntry.BASE_FORM /* 10 */:
                h71 h71Var3 = new h71((w30) obj4, (ad7) obj3, (ad7) obj2, ek1Var, (byte) 10);
                h71Var3.j0 = obj;
                return h71Var3;
            case DictionaryEntry.READING /* 11 */:
                h71 h71Var4 = new h71((Context) obj4, (Uri) obj3, (File) obj2, ek1Var, (byte) 11);
                h71Var4.j0 = obj;
                return h71Var4;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new h71((Context) this.j0, (Bitmap) obj4, (hc6) obj3, (zq5) obj2, ek1Var, (byte) 12);
            case 13:
                return new h71((g76) this.j0, (om8) obj4, (sm8) obj3, (pr8) obj2, ek1Var, (byte) 13);
            case 14:
                h71 h71Var5 = new h71((String) obj4, (String) obj3, (xi) obj2, ek1Var, (byte) 14);
                h71Var5.j0 = obj;
                return h71Var5;
            case 15:
                return new h71((Context) this.j0, (String) obj4, (String) obj3, (pa8) obj2, ek1Var, (byte) 15);
            case 16:
                h71 h71Var6 = new h71((nz8) obj4, (p09) obj3, (String) obj2, ek1Var, (byte) 16);
                h71Var6.j0 = obj;
                return h71Var6;
            default:
                return new h71((File) this.j0, (mk9) obj4, (Context) obj3, (PackageManager) obj2, ek1Var, (byte) 17);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v44, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r4v2, types: [int] */
    /* JADX WARN: Type inference failed for: r7v0, types: [ek1] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v8 */
    @Override // defpackage.t90
    public final Object q(Object obj) throws PackageManager.NameNotFoundException {
        Object tg7Var;
        BitmapFactory.Options options;
        List<xb8> listL0;
        tg7 tg7Var2;
        List<ok6> listK1;
        List list;
        ed1 ed1Var;
        Object tg7Var3;
        Bitmap bitmap;
        Object tg7Var4;
        kg7 kg7VarE;
        nz8 nz8Var;
        Object tg7Var5;
        g76 g76Var;
        yp ypVarA;
        PackageInfo packageArchiveInfo;
        byte b = 4;
        byte b2 = 24;
        byte b3 = 14;
        byte b4 = 3;
        list = null;
        List list2 = null;
        byte b5 = 0;
        boolean z = false;
        b5 = 0;
        byte b6 = 1;
        switch (this.i0) {
            case 0:
                lz7 lz7Var = (lz7) this.m0;
                x32.R(obj);
                byte[] bArr = (byte[]) this.k0;
                try {
                    options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                while (true) {
                    ?? r4 = b6 * 2;
                    if (Math.max(options.outWidth, options.outHeight) / r4 < 512) {
                        int length = bArr.length;
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inSampleSize = b6;
                        tg7Var = BitmapFactory.decodeByteArray(bArr, 0, length, options2);
                        if (tg7Var == null) {
                            throw new IOException("artwork could not be decoded");
                        }
                        if (!(tg7Var instanceof tg7)) {
                            lz7Var.k((Bitmap) tg7Var);
                        }
                        Throwable thA = ug7.a(tg7Var);
                        if (thA != null) {
                            lz7Var.l(thA);
                        }
                        return dj9.a;
                    }
                    b6 = r4;
                }
            case 1:
                pj8 pj8Var = (pj8) this.m0;
                Map map = (Map) this.l0;
                pj8 pj8Var2 = (pj8) this.k0;
                x32.R(obj);
                List list3 = (List) this.j0;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list3) {
                    String str = ((xb8) obj2).a;
                    str.getClass();
                    l62 l62Var = l62.a;
                    if (!l62.m(str)) {
                        arrayList.add(obj2);
                    }
                }
                if (((jd8) pj8Var2.getValue()) == jd8.X) {
                    listL0 = i81.k1(arrayList, new e81(map, (byte) 0));
                    if (!((Boolean) pj8Var.getValue()).booleanValue()) {
                        listL0 = i81.f1(listL0);
                    }
                } else {
                    listL0 = dt1.l0(arrayList, (jd8) pj8Var2.getValue(), ((Boolean) pj8Var.getValue()).booleanValue(), false, new y41(map, b6));
                }
                ArrayList arrayList2 = new ArrayList(j81.r0(listL0, 10));
                for (xb8 xb8Var : listL0) {
                    arrayList2.add(new rk4(xb8Var.a, xb8Var, 0, null, 12));
                }
                return arrayList2;
            case 2:
                x32.R(obj);
                im1 im1Var = (im1) this.j0;
                lm1 lm1Var = lm1.h0;
                vn6 vn6Var = (vn6) this.k0;
                rr5.Y(im1Var, null, lm1Var, new ol1(vn6Var, (o49) this.l0, , b5), 1);
                rr5.Y(im1Var, null, lm1Var, new kh1(vn6Var, (b69) this.m0, , b4), 1);
                return dj9.a;
            case 3:
                x32.R(obj);
                Bitmap bitmap2 = (Bitmap) this.j0;
                float fH = ((a86) this.k0).h();
                float fH2 = ((a86) this.l0).h();
                long j = ((dy5) ((zq5) this.m0).getValue()).a;
                try {
                    float fMax = Math.max(fH / bitmap2.getWidth(), fH / bitmap2.getHeight()) * fH2;
                    float width = ((fH - (bitmap2.getWidth() * fMax)) / 2.0f) + Float.intBitsToFloat((int) (j >> 32));
                    float height = ((fH - (bitmap2.getHeight() * fMax)) / 2.0f) + Float.intBitsToFloat((int) (j & 4294967295L));
                    int iB = v62.B(k75.m0(fH / fMax), 1, Math.min(bitmap2.getWidth(), bitmap2.getHeight()));
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap2, v62.B(k75.m0((-width) / fMax), 0, bitmap2.getWidth() - iB), v62.B(k75.m0((-height) / fMax), 0, bitmap2.getHeight() - iB), iB, iB);
                    bitmapCreateBitmap.getClass();
                    if (iB > 1024) {
                        bitmapCreateBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, 1024, 1024, true);
                    }
                    bitmapCreateBitmap.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 90, byteArrayOutputStream);
                        ?? byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        tg7Var2 = byteArray;
                    } finally {
                    }
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                return (byte[]) (tg7Var2 instanceof tg7 ? 0 : tg7Var2);
            case 4:
                pj8 pj8Var3 = (pj8) this.l0;
                x32.R(obj);
                List list4 = (List) this.j0;
                pj8 pj8Var4 = (pj8) this.k0;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : list4) {
                    ok6 ok6Var = (ok6) obj3;
                    if (!((Boolean) pj8Var4.getValue()).booleanValue() || !ok6Var.a.j) {
                        arrayList3.add(obj3);
                    }
                }
                if (dw4.a[((ag2) pj8Var3.getValue()).ordinal()] == 4) {
                    listK1 = i81.k1(arrayList3, new d12((byte) 27));
                } else {
                    int iOrdinal = ((ag2) pj8Var3.getValue()).ordinal();
                    Comparator d12Var = iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? new d12((byte) 26) : new cd1(new tg((byte) 25), new dd1(new o84(b3), b4)) : new tg((byte) 24) : new d12((byte) 25);
                    if (((Boolean) ((pj8) this.m0).getValue()).booleanValue()) {
                        d12Var = d12Var.reversed();
                    }
                    d12Var.getClass();
                    listK1 = i81.k1(arrayList3, d12Var);
                }
                ArrayList arrayList4 = new ArrayList(j81.r0(listK1, 10));
                for (ok6 ok6Var2 : listK1) {
                    int i = ok6Var2.b;
                    xb8 xb8Var2 = ok6Var2.a;
                    arrayList4.add(new rk4(i + ":" + xb8Var2.a, xb8Var2, ok6Var2.b, null, 8));
                }
                return arrayList4;
            case 5:
                if9 if9Var = (if9) this.m0;
                x32.R(obj);
                kf9 kf9VarY = u02.y((bq) this.j0);
                rc8 rc8Var = (rc8) this.k0;
                if (tt3.o0(rc8Var.i, kf9VarY.a) && tt3.o0(rc8Var.j, kf9VarY.b)) {
                    b5 = 1;
                }
                v05 v05Var = (v05) this.l0;
                if ((if9Var != null && tt3.o0(if9Var.a, rc8Var.a) && (list = if9Var.c) != null) || ((list = rc8Var.h) != null && b5 != 0)) {
                    list2 = list;
                }
                v05Var.J.setValue(list2);
                return dj9.a;
            case 6:
                x32.R(obj);
                wp7 wp7Var = (wp7) this.j0;
                String str2 = ((xb8) this.k0).a;
                String str3 = (String) this.l0;
                String strQ0 = i81.Q0((ArrayList) this.m0, ", ", null, null, null, 62);
                y95 y95VarB = wp7Var.b.b();
                if (y95VarB != null) {
                    int iO0 = y95VarB.O0();
                    for (int i2 = 0; i2 < iO0; i2++) {
                        fc5 fc5VarM0 = y95VarB.M0(i2);
                        fc5VarM0.getClass();
                        if (tt3.o0(fc5VarM0.a, str2)) {
                            vc5 vc5VarA = fc5VarM0.d.a();
                            vc5VarA.a = str3;
                            vc5VarA.b = strQ0;
                            wc5 wc5Var = new wc5(vc5VarA);
                            try {
                                tb5 tb5VarA = fc5VarM0.a();
                                tb5VarA.k = wc5Var;
                                y95VarB.x0(i2, tb5VarA.a());
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
                return dj9.a;
            case 7:
                x32.R(obj);
                if (((Boolean) ((pb6) this.j0).a.getValue()).booleanValue()) {
                    vz5 vz5Var = (vz5) this.k0;
                    if (!vz5Var.b) {
                        vz5Var.b = true;
                        sw4 sw4Var = sw4.a;
                        sw4.i((bq) this.m0, (Context) this.l0);
                    }
                }
                return dj9.a;
            case 8:
                ej6 ej6Var = (ej6) this.k0;
                im1 im1Var2 = ej6Var.a;
                e86 e86Var = ej6Var.h;
                x32.R(obj);
                fc5 fc5Var = (fc5) this.j0;
                zq5 zq5Var = (zq5) this.l0;
                if (fc5Var != null) {
                    if (!((Boolean) zq5Var.getValue()).booleanValue() || ((Boolean) e86Var.getValue()).booleanValue() || ((Number) ej6Var.b.e()).floatValue() < -0.001f) {
                        zq5Var.setValue(Boolean.TRUE);
                        e86Var.setValue(Boolean.FALSE);
                        rr5.Y(im1Var2, null, null, new qd3(ej6Var, null), 3);
                    }
                } else if (((Boolean) zq5Var.getValue()).booleanValue()) {
                    rr5.Y(im1Var2, null, null, new vs4(new sf6((th6) this.m0, zq5Var, b), ej6Var, , (byte) 18), 3);
                }
                return dj9.a;
            case 9:
                x32.R(obj);
                OrtSession ortSession = jc6.a;
                return jc6.j(((it6) this.j0).b, (Bitmap) this.k0, (hc6) this.l0, new dt6((z66) this.m0, b6));
            case DictionaryEntry.BASE_FORM /* 10 */:
                dj9 dj9Var = dj9.a;
                Object obj4 = this.j0;
                x32.R(obj);
                w30 w30Var = (w30) this.k0;
                et etVar = (et) w30Var.f;
                etVar.addLast(obj4);
                hg0 hg0Var = (hg0) w30Var.e;
                for (Object objM = hg0Var.m(); !(objM instanceof hw0); objM = hg0Var.m()) {
                    iw0.b(objM);
                    etVar.addLast(objM);
                }
                Log.d("CXCP", "PruningProcessingQueue: Pruning " + etVar);
                if (((Boolean) ((v13) w30Var.a).l(etVar, ((ad7) this.l0).X)).booleanValue() && (ed1Var = (ed1) ((ad7) this.m0).X) != null) {
                    ed1Var.X(dj9Var);
                }
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                x32.R(obj);
                Context context = (Context) this.k0;
                Uri uri = (Uri) this.l0;
                File file = (File) this.m0;
                try {
                    OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri);
                    if (outputStreamOpenOutputStream != null) {
                        try {
                            FileInputStream fileInputStream = new FileInputStream(file);
                            try {
                                l6a.r(fileInputStream, outputStreamOpenOutputStream, 8192);
                                fileInputStream.close();
                                outputStreamOpenOutputStream.close();
                                z = true;
                            } finally {
                            }
                        } finally {
                        }
                    }
                    tg7Var3 = Boolean.valueOf(z);
                } catch (Throwable th3) {
                    tg7Var3 = new tg7(th3);
                }
                Throwable thA2 = ug7.a(tg7Var3);
                if (thA2 == null) {
                    return tg7Var3;
                }
                Log.w("AuvalysSync", "backup copy failed: ".concat(thA2.getClass().getSimpleName()));
                return Boolean.FALSE;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                x32.R(obj);
                OrtSession ortSession2 = jc6.a;
                return jc6.j((Context) this.j0, (Bitmap) this.k0, (hc6) this.l0, new xq7((zq5) this.m0, b2));
            case 13:
                x32.R(obj);
                g76 g76Var2 = (g76) this.j0;
                Object obj5 = g76Var2.X;
                Object obj6 = g76Var2.Y;
                int iIntValue = ((Number) obj5).intValue();
                om8 om8Var = (om8) this.k0;
                Bitmap bitmap3 = om8Var.a;
                Bitmap bitmap4 = om8Var.a;
                if (iIntValue == bitmap3.getWidth() && ((Number) obj6).intValue() == bitmap4.getHeight()) {
                    bitmap = bitmap4;
                } else {
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap4, ((Number) g76Var2.X).intValue(), ((Number) obj6).intValue(), true);
                    bitmapCreateScaledBitmap.getClass();
                    bitmap = bitmapCreateScaledBitmap;
                }
                try {
                    rr8 rr8Var = rr8.a;
                    sm8 sm8Var = (sm8) this.l0;
                    Application application = sm8Var.a;
                    int i3 = om8Var.c;
                    int i4 = om8Var.d;
                    pr8 pr8Var = (pr8) this.m0;
                    return rr8Var.b(application, bitmap, i3, i4, pr8Var, new rm8(sm8Var, pr8Var, b5));
                } finally {
                    if (bitmap != bitmap4) {
                        bitmap.recycle();
                    }
                }
            case 14:
                x32.R(obj);
                r81 r81Var = new r81((byte) 14);
                r81Var.P(((String) this.k0) + "&range=0-1023");
                r81Var.z("User-Agent", (String) this.l0);
                r81Var.t();
                try {
                    kg7VarE = new e77(((wq3) ((xi) this.m0).Z).a, r81Var.m(), false).e();
                } catch (Throwable th4) {
                    tg7Var4 = new tg7(th4);
                }
                try {
                    int i5 = kg7VarE.h0;
                    boolean z2 = i5 == 200 || i5 == 206;
                    kg7VarE.close();
                    tg7Var4 = Boolean.valueOf(z2);
                    return tg7Var4 instanceof tg7 ? Boolean.FALSE : tg7Var4;
                } finally {
                }
            case 15:
                x32.R(obj);
                Context context2 = (Context) this.j0;
                String str4 = (String) this.k0;
                String str5 = (String) this.l0;
                String str6 = ((pa8) this.m0).c;
                context2.getClass();
                str4.getClass();
                str5.getClass();
                if (z09.b.d(str4)) {
                    t.A(new File(new File(context2.getFilesDir(), "temu"), u06.n("t_", str4, ".json")), str5);
                    File file2 = new File(new File(context2.getFilesDir(), "temu"), u06.n("t_", str4, ".etag"));
                    if (str6 == null || rp8.e0(str6)) {
                        file2.delete();
                    } else {
                        t.A(file2, str6);
                    }
                }
                return dj9.a;
            case 16:
                x32.R(obj);
                nz8 nz8Var2 = (nz8) this.k0;
                if (nz8Var2 == null) {
                    return he2.X;
                }
                p09 p09Var = (p09) this.l0;
                List list5 = p09Var.a.e;
                String str7 = (String) this.m0;
                ArrayList arrayList5 = new ArrayList();
                Iterator it = list5.iterator();
                while (it.hasNext()) {
                    String str8 = ((h19) it.next()).a;
                    if (tt3.o0(str8, str7) || (nz8Var = (nz8) p09Var.b.get(str8)) == null) {
                        g76Var = null;
                    } else {
                        try {
                            z44 z44Var = new z44((byte) 0);
                            tg7Var5 = new g76(str8, new Integer(aq8.l(new lw6(nz8Var2, z44Var), new lw6(nz8Var, z44Var), null).a));
                        } catch (Throwable th5) {
                            tg7Var5 = new tg7(th5);
                        }
                        boolean z3 = tg7Var5 instanceof tg7;
                        Object obj7 = tg7Var5;
                        if (z3) {
                            obj7 = null;
                        }
                        g76Var = (g76) obj7;
                    }
                    if (g76Var != null) {
                        arrayList5.add(g76Var);
                    }
                }
                return q65.m0(arrayList5);
            default:
                lp9 lp9Var = lp9.X;
                x32.R(obj);
                al9 al9Var = al9.a;
                File file3 = (File) this.j0;
                mk9 mk9Var = (mk9) this.k0;
                Context context3 = (Context) this.l0;
                String packageName = context3.getPackageName();
                packageName.getClass();
                int i6 = zp.a;
                PackageManager packageManager = (PackageManager) this.m0;
                packageManager.getClass();
                String packageName2 = context3.getPackageName();
                packageName2.getClass();
                try {
                    PackageInfo packageInfo = packageManager.getPackageInfo(packageName2, zp.a);
                    packageInfo.getClass();
                    ypVarA = zp.a(packageInfo);
                } catch (PackageManager.NameNotFoundException | RuntimeException unused2) {
                    ypVarA = null;
                }
                w14 w14Var = new w14(1, al9Var, al9.class, "sha256", "sha256(Ljava/io/File;)Ljava/lang/String;", 0, (byte) 9);
                file3.getClass();
                mk9Var.getClass();
                if (file3.isFile()) {
                    if (file3.length() != mk9Var.c) {
                        return lp9.Y;
                    }
                    try {
                        if (!((String) w14Var.b(file3)).equalsIgnoreCase(mk9Var.d)) {
                            return lp9.Z;
                        }
                        int i7 = zp.a;
                        String path = file3.getPath();
                        path.getClass();
                        try {
                            packageArchiveInfo = packageManager.getPackageArchiveInfo(path, zp.a);
                        } catch (RuntimeException unused3) {
                        }
                        yp ypVarA2 = packageArchiveInfo != null ? zp.a(packageArchiveInfo) : null;
                        if (ypVarA2 == null) {
                            return lp9.h0;
                        }
                        if (!((String) ypVarA2.Y).equals(packageName)) {
                            return lp9.i0;
                        }
                        long j2 = ypVarA2.X;
                        if (j2 != mk9Var.a || (ypVarA != null && j2 <= ypVarA.X)) {
                            return lp9.j0;
                        }
                        xi xiVar = ypVarA != null ? (xi) ypVarA.Z : null;
                        xi xiVar2 = (xi) ypVarA2.Z;
                        if (xiVar != null && xiVar2 != null) {
                            List list6 = (List) xiVar2.Z;
                            List list7 = (List) xiVar.Z;
                            if (!list7.isEmpty() && !list6.isEmpty()) {
                                if (i81.x1(list7).equals(i81.x1(list6))) {
                                    return null;
                                }
                                if (!xiVar.Y && !xiVar2.Y && list7.size() == 1 && ((List) xiVar2.h0).contains(list7.get(0))) {
                                    return null;
                                }
                            }
                        }
                        return lp9.k0;
                    } catch (IOException unused4) {
                    }
                }
                return lp9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h71(Object obj, Object obj2, Object obj3, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
        this.l0 = obj2;
        this.m0 = obj3;
    }
}
