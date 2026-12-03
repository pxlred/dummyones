package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.GZIPInputStream;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c7 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c7(ek1 ek1Var, h13 h13Var) {
        super(2, ek1Var);
        this.i0 = (byte) 13;
        this.k0 = h13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Throwable {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                ((c7) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 1:
                ((c7) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 2:
                ((c7) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 3:
                ((c7) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 4:
                ((c7) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 5:
                break;
            case 6:
                ((c7) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 7:
                break;
            case 8:
                ((c7) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 9:
                ((c7) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                break;
            case DictionaryEntry.READING /* 11 */:
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                break;
            case 13:
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                break;
            case 17:
                ((c7) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 18:
                ((c7) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 19:
                break;
            case 20:
                break;
            case 21:
                ((c7) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 22:
                ((c7) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 23:
                break;
            case 24:
                ((c7) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 25:
                ((c7) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 26:
                break;
            case 27:
                ((c7) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 28:
                ((c7) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            default:
                ((c7) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
        }
        return dj9Var;
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.k0;
        switch (b) {
            case 0:
                return new c7(this.j0, obj2, ek1Var, (byte) 0);
            case 1:
                return new c7(this.j0, obj2, ek1Var, (byte) 1);
            case 2:
                return new c7(this.j0, obj2, ek1Var, (byte) 2);
            case 3:
                return new c7(this.j0, obj2, ek1Var, (byte) 3);
            case 4:
                return new c7(this.j0, obj2, ek1Var, (byte) 4);
            case 5:
                c7 c7Var = new c7((w20) obj2, ek1Var, (byte) 5);
                c7Var.j0 = obj;
                return c7Var;
            case 6:
                return new c7(this.j0, obj2, ek1Var, (byte) 6);
            case 7:
                return new c7(this.j0, obj2, ek1Var, (byte) 7);
            case 8:
                return new c7(this.j0, obj2, ek1Var, (byte) 8);
            case 9:
                return new c7(this.j0, obj2, ek1Var, (byte) 9);
            case DictionaryEntry.BASE_FORM /* 10 */:
                c7 c7Var2 = new c7((File) obj2, ek1Var, (byte) 10);
                c7Var2.j0 = obj;
                return c7Var2;
            case DictionaryEntry.READING /* 11 */:
                c7 c7Var3 = new c7((lj3) obj2, ek1Var, (byte) 11);
                c7Var3.j0 = obj;
                return c7Var3;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                c7 c7Var4 = new c7((qq1) obj2, ek1Var, (byte) 12);
                c7Var4.j0 = obj;
                return c7Var4;
            case 13:
                c7 c7Var5 = new c7(ek1Var, (h13) obj2);
                c7Var5.j0 = obj;
                return c7Var5;
            case 14:
                c7 c7Var6 = new c7((lj8) obj2, ek1Var, (byte) 14);
                c7Var6.j0 = obj;
                return c7Var6;
            case 15:
                return new c7(this.j0, obj2, ek1Var, (byte) 15);
            case 16:
                c7 c7Var7 = new c7((WebView[]) obj2, ek1Var, (byte) 16);
                c7Var7.j0 = obj;
                return c7Var7;
            case 17:
                return new c7(obj2, (pj8) this.j0, ek1Var, (byte) 17);
            case 18:
                return new c7(obj2, (pj8) this.j0, ek1Var, (byte) 18);
            case 19:
                return new c7(this.j0, obj2, ek1Var, (byte) 19);
            case 20:
                c7 c7Var8 = new c7((x6) obj2, ek1Var, (byte) 20);
                c7Var8.j0 = obj;
                return c7Var8;
            case 21:
                return new c7(obj2, (pj8) this.j0, ek1Var, (byte) 21);
            case 22:
                c7 c7Var9 = new c7((vh4) obj2, ek1Var, (byte) 22);
                c7Var9.j0 = obj;
                return c7Var9;
            case 23:
                return new c7(this.j0, obj2, ek1Var, (byte) 23);
            case 24:
                return new c7(this.j0, obj2, ek1Var, (byte) 24);
            case 25:
                return new c7(this.j0, obj2, ek1Var, (byte) 25);
            case 26:
                return new c7(this.j0, obj2, ek1Var, (byte) 26);
            case 27:
                return new c7(this.j0, obj2, ek1Var, (byte) 27);
            case 28:
                return new c7(obj2, (pj8) this.j0, ek1Var, (byte) 28);
            default:
                return new c7(this.j0, obj2, ek1Var, (byte) 29);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0520  */
    /* JADX WARN: Type inference failed for: r0v113, types: [p34, u24] */
    /* JADX WARN: Type inference failed for: r6v0, types: [ek1] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v21 */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        Object tg7Var;
        Object tg7Var2;
        Object objG;
        Object tg7Var3;
        Object tg7Var4;
        String str;
        String str2;
        String strX = null;
        switch (this.i0) {
            case 0:
                x32.R(obj);
                k50 k50Var = (k50) ((zq5) this.j0).getValue();
                g50 g50Var = k50Var instanceof g50 ? (g50) k50Var : null;
                if (g50Var != null) {
                    bq bqVar = (bq) this.k0;
                    u6 u6Var = u6.a;
                    bqVar.getClass();
                    if (g50Var.a > u6.e) {
                        u6.e = g50Var.a;
                        if (g50Var.b == f50.Z && !((Boolean) u6.c.getValue()).booleanValue()) {
                            u6.a(bqVar, null, false);
                        }
                    }
                }
                return dj9.a;
            case 1:
                x32.R(obj);
                b8 b8Var = b8.a;
                t.A(new File(b8.b((Context) this.j0), "pending.json"), b8.b.c(wa6.Companion.serializer(), (wa6) this.k0));
                return dj9.a;
            case 2:
                x32.R(obj);
                uv uvVar = (uv) this.j0;
                bj1 bj1Var = (bj1) this.k0;
                bj1Var.getClass();
                bj1 bj1Var2 = uvVar.k;
                uvVar.k = bj1Var;
                if (bj1Var2 != null && !bj1Var2.equals(bj1Var)) {
                    uvVar.e();
                }
                return dj9.a;
            case 3:
                x32.R(obj);
                ((qf) this.j0).y(((g00) this.k0).a);
                return dj9.a;
            case 4:
                x32.R(obj);
                Iterator it = ((f00) this.j0).e.iterator();
                it.getClass();
                while (it.hasNext()) {
                    ((yn0) it.next()).y(((g00) this.k0).a);
                }
                return dj9.a;
            case 5:
                x32.R(obj);
                w20 w20Var = (w20) this.k0;
                if (w20Var.a()) {
                    try {
                        tg7Var = new t20(kp2.z0(w20Var.c));
                    } catch (Throwable th) {
                        tg7Var = new tg7(th);
                    }
                    if (!(tg7Var instanceof tg7)) {
                        return tg7Var;
                    }
                }
                return null;
            case 6:
                x32.R(obj);
                nu0 nu0Var = (nu0) this.j0;
                if (nu0Var != null) {
                    nu0Var.n();
                }
                uv9 uv9Var = (uv9) this.k0;
                if (uv9Var != null) {
                    uv9Var.a(null);
                }
                return dj9.a;
            case 7:
                x32.R(obj);
                return ((im0) this.j0).a((String) this.k0);
            case 8:
                x32.R(obj);
                Set set = g01.a;
                String str3 = ((fc5) this.j0).a;
                str3.getClass();
                if (set.add(str3)) {
                    e86 e86Var = jb9.a;
                    jb9.b((String) this.k0, null);
                }
                return dj9.a;
            case 9:
                x32.R(obj);
                ((aj0) this.j0).c1(w01.b, Boolean.TRUE);
                e86 e86Var2 = jb9.a;
                jb9.b((String) this.k0, null);
                return dj9.a;
            case DictionaryEntry.BASE_FORM /* 10 */:
                x32.R(obj);
                try {
                    GZIPInputStream gZIPInputStream = new GZIPInputStream(new BufferedInputStream(new FileInputStream((File) this.k0), 8192));
                    try {
                        de9 de9Var = (de9) n51.a(gZIPInputStream).iterator();
                        objG = ah.G((x34) (!de9Var.hasNext() ? null : de9Var.next()));
                    } finally {
                        try {
                            if (objG instanceof tg7) {
                            }
                            tg7Var2 = (i51) objG;
                            gZIPInputStream.close();
                        } finally {
                        }
                    }
                    if (objG instanceof tg7) {
                        objG = null;
                    }
                    tg7Var2 = (i51) objG;
                    gZIPInputStream.close();
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                if (tg7Var2 instanceof tg7) {
                    return null;
                }
                return tg7Var2;
            case DictionaryEntry.READING /* 11 */:
                x32.R(obj);
                try {
                    Bitmap bitmapP0 = tt3.p0((lj3) this.k0);
                    int width = bitmapP0.getWidth() * 3;
                    int height = bitmapP0.getHeight() * 3;
                    if (width <= 0 || height <= 0) {
                        tg7Var3 = null;
                    } else {
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapP0, width, height, true);
                        bitmapCreateScaledBitmap.getClass();
                        int i = width * height;
                        int[] iArr = new int[i];
                        int i2 = height;
                        bitmapCreateScaledBitmap.getPixels(iArr, 0, width, 0, 0, width, i2);
                        if (bitmapCreateScaledBitmap != bitmapP0) {
                            bitmapCreateScaledBitmap.recycle();
                        }
                        int[] iArr2 = new int[i];
                        for (int i3 = 0; i3 < 2; i3++) {
                            ym1 ym1Var = ym1.a;
                            int[] iArr3 = iArr;
                            int[] iArr4 = iArr2;
                            int i4 = i2;
                            ym1.b(iArr3, iArr4, width, i4, 4, true);
                            iArr = iArr3;
                            iArr2 = iArr4;
                            i2 = i4;
                            ym1.b(iArr2, iArr, width, i2, 4, false);
                        }
                        double d = 0.0d;
                        for (int i5 = 0; i5 < i; i5++) {
                            int i6 = iArr[i5];
                            d += ((((i6 & 255) * 0.114d) + ((((i6 >> 8) & 255) * 0.587d) + (((i6 >> 16) & 255) * 0.299d))) * ((i6 >>> 24) / 255.0d)) / 255.0d;
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, width, i2, Bitmap.Config.ARGB_8888);
                        bitmapCreateBitmap.getClass();
                        tg7Var3 = new rm1(new ti(bitmapCreateBitmap), (float) (d / i));
                    }
                } catch (Throwable th3) {
                    tg7Var3 = new tg7(th3);
                }
                if (tg7Var3 instanceof tg7) {
                    return null;
                }
                return tg7Var3;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                x32.R(obj);
                im1 im1Var = (im1) this.j0;
                qq1 qq1Var = (qq1) this.k0;
                t14 t14Var = (t14) qq1Var.b.getAndSet(null);
                AtomicReference atomicReference = qq1Var.b;
                yi8 yi8VarY = rr5.Y(im1Var, null, null, new d7(t14Var, qq1Var, S, (byte) 6), 3);
                while (true) {
                    if (!atomicReference.compareAndSet(null, yi8VarY)) {
                        if (atomicReference.get() != null) {
                            z = false;
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 13:
                x32.R(obj);
                o86 o86Var = (o86) this.j0;
                o86Var.getClass();
                return ((h13) this.k0).b(o86Var.c());
            case 14:
                x32.R(obj);
                lj8 lj8Var = (lj8) this.j0;
                return Boolean.valueOf((lj8Var instanceof sr1) && ((sr1) lj8Var).a <= ((sr1) ((lj8) this.k0)).a);
            case 15:
                x32.R(obj);
                t20 t20Var = (t20) this.j0;
                String str4 = (String) this.k0;
                List<u20> list = t20Var.a;
                str4.getClass();
                Set set2 = s20.h;
                String lowerCase = s55.P(str4).toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                String string = rp8.D0(lowerCase).toString();
                if (string.length() == 0) {
                    return i81.m1(list, 100);
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (u20 u20Var : list) {
                    String lowerCase2 = u20Var.a.toLowerCase(Locale.ROOT);
                    lowerCase2.getClass();
                    if (lowerCase2.equals(string)) {
                        arrayList.add(u20Var);
                    } else if (zp8.N(lowerCase2, string, false)) {
                        arrayList2.add(u20Var);
                    } else if (rp8.R(lowerCase2, string, false)) {
                        arrayList3.add(u20Var);
                    }
                }
                return i81.m1(i81.b1(i81.b1(arrayList, arrayList2), arrayList3), 100);
            case 16:
                x32.R(obj);
                WebView webView = ((WebView[]) this.k0)[0];
                if (webView == null) {
                    return null;
                }
                try {
                    webView.stopLoading();
                    webView.setWebViewClient(new WebViewClient());
                    webView.loadUrl("about:blank");
                    webView.destroy();
                    tg7Var4 = dj9.a;
                } catch (Throwable th4) {
                    tg7Var4 = new tg7(th4);
                }
                return new ug7(tg7Var4);
            case 17:
                x32.R(obj);
                if (((Boolean) ((pj8) this.j0).getValue()).booleanValue() && be3.e()) {
                    bq bqVar2 = (bq) this.k0;
                    bqVar2.getClass();
                    e86 e86Var3 = be3.h;
                    if (!((Boolean) e86Var3.getValue()).booleanValue() && !be3.q) {
                        ny0 ny0VarC = be3.c();
                        oy0 oy0Var = (oy0) be3.g.getValue();
                        if (ny0VarC == null) {
                            str = be3.d().j;
                        } else if (oy0Var != null) {
                            str = oy0Var.e;
                        } else {
                            str2 = null;
                            if (str2 != null) {
                                e86Var3.setValue(Boolean.TRUE);
                                be3.p = rr5.Y(bqVar2.b, null, null, new pd3(bqVar2, str2, ny0VarC, be3.m, (ek1) null), 3);
                            }
                        }
                        str2 = str;
                        if (str2 != null) {
                        }
                    }
                }
                return dj9.a;
            case 18:
                x32.R(obj);
                zq5 zq5Var = (zq5) this.j0;
                if (((wi8) zq5Var.getValue()) instanceof ti8) {
                    zq5Var.setValue(new ti8((hn3) this.k0));
                }
                return dj9.a;
            case 19:
                x32.R(obj);
                wq3 wq3Var = (wq3) this.j0;
                kg7 kg7VarE = new e77(wq3Var.a, (df7) this.k0, false).e();
                try {
                    if (kg7VarE.j()) {
                        ?? r0 = wq3Var.f;
                        t77 t77Var = kg7VarE.k0;
                        S = t77Var != null ? t77Var.s() : 0;
                        if (S == 0) {
                            S = "";
                        }
                        strX = ym8.x(ym8.f(r0.d(S), "responseContext", "visitorData"));
                    }
                    kg7VarE.close();
                    return strX;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            case 20:
                im1 im1Var2 = (im1) this.j0;
                x32.R(obj);
                zl1 zl1VarH = im1Var2.H();
                x6 x6Var = (x6) this.k0;
                try {
                    v89 v89Var = new v89();
                    v89Var.j0 = y12.j0(y12.Z(zl1VarH), true, v89Var);
                    while (true) {
                        Unsafe unsafe = vt.a;
                        long j = v89.k0;
                        int intVolatile = unsafe.getIntVolatile(v89Var, j);
                        if (intVolatile != 0) {
                            if (intVolatile != 2 && intVolatile != 3) {
                                v89.p(intVolatile);
                                throw null;
                            }
                        } else if (!unsafe.compareAndSwapInt(v89Var, j, intVolatile, 0)) {
                        }
                    }
                    try {
                        return x6Var.a();
                    } finally {
                        v89Var.o();
                    }
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 21:
                x32.R(obj);
                ji8 ji8Var = (ji8) this.k0;
                zq5 zq5Var2 = (zq5) this.j0;
                ArrayList arrayList4 = ky3.a;
                ji8.a(ji8Var, ((Boolean) zq5Var2.getValue()).booleanValue() ? 1.0f : 0.0f);
                return dj9.a;
            case 22:
                x32.R(obj);
                im1 im1Var3 = (im1) this.j0;
                vh4 vh4Var = (vh4) this.k0;
                ei4 ei4Var = vh4Var.X;
                if (ei4Var.i.compareTo(oh4.Y) >= 0) {
                    ei4Var.a(vh4Var);
                } else {
                    y12.K(im1Var3.H(), null);
                }
                return dj9.a;
            case 23:
                bn3 bn3Var = bn3.Y;
                rj4 rj4Var = (rj4) this.k0;
                x32.R(obj);
                try {
                    r81 r81Var = new r81((byte) 14);
                    r81Var.P((String) this.j0);
                    ig5 ig5Var = og8.d;
                    r81Var.z("User-Agent", mf0.a("ua.chrome142"));
                    r81Var.z("Accept-Language", "en-US,en;q=0.8");
                    kg7 kg7VarE2 = new e77(rj4Var.b, r81Var.m(), false).e();
                    try {
                        if (!kg7VarE2.j()) {
                            throw new cn3(bn3Var);
                        }
                        t77 t77Var2 = kg7VarE2.k0;
                        if (t77Var2 == null) {
                            throw new cn3(bn3Var);
                        }
                        lg0 lg0VarS0 = t77Var2.s0();
                        lg0VarS0.Z(24000000L);
                        String strN = lg0VarS0.c().N();
                        if (strN.length() > 12000000) {
                            strN = strN.substring(0, 12000000);
                        }
                        if (strN.length() >= 12000000) {
                            throw new cn3(bn3Var);
                        }
                        kg7VarE2.close();
                        return strN;
                    } finally {
                    }
                } catch (IOException unused) {
                    throw new cn3(bn3Var);
                }
            case 24:
                x32.R(obj);
                zq5 zq5Var3 = (zq5) this.j0;
                c30 c30Var = ws4.a;
                if (((Boolean) zq5Var3.getValue()).booleanValue()) {
                    sj8 sj8Var = zp4.f;
                    Boolean bool = Boolean.FALSE;
                    sj8Var.getClass();
                    sj8Var.n(null, bool);
                    if (gs4.c.getValue() != null) {
                        ((zq5) this.k0).setValue(Boolean.TRUE);
                    }
                }
                return dj9.a;
            case 25:
                x32.R(obj);
                k35 k35Var = (k35) this.j0;
                fc5 fc5Var = (fc5) this.k0;
                k35Var.getClass();
                fc5Var.getClass();
                rr5.Y(k35Var.a.b, null, null, new d7(k35Var, fc5Var, S, (byte) 12), 3);
                return dj9.a;
            case 26:
                x32.R(obj);
                List list2 = (List) this.k0;
                ky7 ky7Var = new ky7();
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    ky7Var.a(((jl9) it2.next()).s);
                }
                return Boolean.valueOf(((Number) ky7Var.b().g.a().getUpper()).intValue() > 30);
            case 27:
                x32.R(obj);
                ((v05) this.j0).N = ((Boolean) ((pj8) this.k0).getValue()).booleanValue();
                return dj9.a;
            case 28:
                x32.R(obj);
                if (((List) ((zq5) this.j0).getValue()).isEmpty()) {
                    ((v05) this.k0).K.setValue(ge2.X);
                }
                return dj9.a;
            default:
                x32.R(obj);
                rr5.u0((Context) this.j0, (pz4) this.k0);
                return dj9.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c7(Object obj, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c7(Object obj, pj8 pj8Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
        this.j0 = pj8Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c7(Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = obj;
        this.k0 = obj2;
    }
}
