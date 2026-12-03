package defpackage;

import ai.onnxruntime.R;
import android.app.Activity;
import android.app.ActivityOptions;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.webkit.WebView;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l5 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public /* synthetic */ Object j0;
    public /* synthetic */ Object k0;
    public /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(ap8 ap8Var, String str, jz jzVar, String str2, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 9;
        this.m0 = ap8Var;
        this.k0 = str;
        this.n0 = jzVar;
        this.l0 = str2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws NoSuchAlgorithmException, UnsupportedEncodingException, g6 {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                ((l5) o(ek1Var, im1Var)).q(dj9Var);
                return dj9Var;
            case 1:
                ((l5) o(ek1Var, im1Var)).q(dj9Var);
                return dj9Var;
            case 2:
                ((l5) o(ek1Var, im1Var)).q(dj9Var);
                return dj9Var;
            case 3:
                return ((l5) o(ek1Var, im1Var)).q(dj9Var);
            case 4:
                return ((l5) o(ek1Var, im1Var)).q(dj9Var);
            case 5:
                ((l5) o(ek1Var, im1Var)).q(dj9Var);
                return dj9Var;
            case 6:
                return ((l5) o(ek1Var, im1Var)).q(dj9Var);
            case 7:
                return ((l5) o(ek1Var, im1Var)).q(dj9Var);
            case 8:
                return ((l5) o(ek1Var, im1Var)).q(dj9Var);
            default:
                ((l5) o(ek1Var, im1Var)).q(dj9Var);
                return dj9Var;
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.n0;
        Object obj3 = this.m0;
        switch (b) {
            case 0:
                return new l5((String) this.k0, (String) this.l0, (bq) this.j0, (File) obj3, (t80) obj2, ek1Var, (byte) 0);
            case 1:
                return new l5((u80) this.k0, (Context) this.l0, (bq) this.j0, (Uri) obj3, (r4) obj2, ek1Var, (byte) 1);
            case 2:
                return new l5((Activity) this.k0, (bq) this.j0, (wa6) this.l0, (wq1) obj3, (l50) obj2, ek1Var);
            case 3:
                l5 l5Var = new l5((ef0) this.l0, (yv5) this.j0, (r4) obj3, (eb) obj2, ek1Var);
                l5Var.k0 = obj;
                return l5Var;
            case 4:
                l5 l5Var2 = new l5((WebView[]) this.j0, (eq) obj3, (String) this.k0, (ed1) obj2, ek1Var);
                l5Var2.l0 = obj;
                return l5Var2;
            case 5:
                return new l5((ny0) this.k0, (List) this.l0, this.j0, (xm6) obj3, (de3) obj2, ek1Var, (byte) 5);
            case 6:
                l5 l5Var3 = new l5((String) this.k0, (String) this.l0, (wq3) obj3, (String) obj2, ek1Var);
                l5Var3.j0 = obj;
                return l5Var3;
            case 7:
                l5 l5Var4 = new l5((File) obj3, this.l0, this.j0, obj2, ek1Var, (byte) 7);
                l5Var4.k0 = obj;
                return l5Var4;
            case 8:
                l5 l5Var5 = new l5((File) obj3, this.l0, this.j0, obj2, ek1Var, (byte) 8);
                l5Var5.k0 = obj;
                return l5Var5;
            default:
                l5 l5Var6 = new l5((ap8) obj3, (String) this.k0, (jz) obj2, (String) this.l0, ek1Var);
                l5Var6.j0 = obj;
                return l5Var6;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0493  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws NoSuchAlgorithmException, UnsupportedEncodingException, g6 {
        String str;
        String string;
        oy0 oy0Var;
        xm6 xm6Var;
        Object tg7Var;
        Object tg7Var2;
        Object tg7Var3;
        Object tg7Var4;
        t77 t77Var;
        byte b = this.i0;
        Object tg7Var5 = dj9.a;
        Object obj2 = this.n0;
        Object obj3 = this.m0;
        switch (b) {
            case 0:
                x32.R(obj);
                s5 s5Var = s5.a;
                r81 r81VarB = s5.b((String) this.k0);
                r81VarB.z("Accept", "application/gzip");
                r81VarB.z("Authorization", "Bearer " + ((String) this.l0));
                r81VarB.t();
                try {
                    kg7 kg7VarE = new e77(s5Var.h((bq) this.j0), r81VarB.m(), false).e();
                    int i = kg7VarE.h0;
                    File file = (File) obj3;
                    t80 t80Var = (t80) obj2;
                    try {
                        boolean zJ = kg7VarE.j();
                        t77 t77Var2 = kg7VarE.k0;
                        String str2 = "";
                        if (!zJ) {
                            String strS = t77Var2 != null ? t77Var2.s() : null;
                            if (strS != null) {
                                str2 = strS;
                            }
                            throw new g6(k7.b(i, rp8.A0(4096, str2)), i, k7.c(kg7.d(kg7VarE, "Retry-After")));
                        }
                        m7 m7Var = m7.q0;
                        if (t77Var2 == null) {
                            throw new g6(m7Var, i, 4);
                        }
                        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                        File parentFile = file.getParentFile();
                        if (parentFile != null) {
                            parentFile.mkdirs();
                        }
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file), 8192);
                        try {
                            InputStream inputStreamD = t77Var2.d();
                            try {
                                byte[] bArr = new byte[65536];
                                long j = 0;
                                while (true) {
                                    int i2 = inputStreamD.read(bArr);
                                    if (i2 < 0) {
                                        m7 m7Var2 = m7Var;
                                        inputStreamD.close();
                                        bufferedOutputStream.close();
                                        String str3 = t80Var.d;
                                        if (str3 == null || (string = rp8.D0(str3).toString()) == null) {
                                            str = null;
                                        } else {
                                            String lowerCase = string.toLowerCase(Locale.ROOT);
                                            lowerCase.getClass();
                                            if (lowerCase.length() == 64) {
                                                str = lowerCase;
                                            }
                                        }
                                        byte[] bArrDigest = messageDigest.digest();
                                        bArrDigest.getClass();
                                        String strR0 = rt.R0(bArrDigest, "", new i3((byte) 3), 30);
                                        if (str != null && !str.equals(strR0)) {
                                            throw new g6(m7Var2, i, 4);
                                        }
                                        kg7VarE.close();
                                        return tg7Var5;
                                    }
                                    m7 m7Var3 = m7Var;
                                    j += i2;
                                    if (j > 8388608) {
                                        throw new g6(m7.l0, i, 4);
                                    }
                                    messageDigest.update(bArr, 0, i2);
                                    bufferedOutputStream.write(bArr, 0, i2);
                                    m7Var = m7Var3;
                                }
                            } finally {
                            }
                        } finally {
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                } catch (IOException e) {
                    Log.w("AuvalysAccount", "backup download failed: ".concat(e.getClass().getSimpleName()));
                    throw new g6(((Boolean) xh1.b.getValue()).booleanValue() ? m7.Y : m7.X, 0, 6);
                }
                break;
            case 1:
                x32.R(obj);
                e86 e86Var = v10.a;
                v10.e(p10.a);
                if (((u80) this.k0) == u80.Y) {
                    v10.d((Context) this.l0, (bq) this.j0, (Uri) obj3);
                } else {
                    ((r4) obj2).a();
                }
                return tg7Var5;
            case 2:
                l50 l50Var = (l50) obj2;
                bq bqVar = (bq) this.j0;
                x32.R(obj);
                Activity activity = (Activity) this.k0;
                if (activity.isFinishing() || activity.isDestroyed()) {
                    p50 p50Var = p50.a;
                    p50.b(bqVar, null);
                } else {
                    String strF = hr7.a.f();
                    if (strF == null) {
                        p50 p50Var2 = p50.a;
                        p50.b(bqVar, new Integer(R.string.seal_short));
                    } else {
                        Base64.Encoder encoder = o20.a;
                        wa6 wa6Var = (wa6) this.l0;
                        String str4 = wa6Var.a;
                        String str5 = wa6Var.b;
                        str5.getClass();
                        Base64.Encoder encoder2 = o20.a;
                        MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                        byte[] bytes = str5.getBytes(cx0.b);
                        bytes.getClass();
                        String strEncodeToString = encoder2.encodeToString(messageDigest2.digest(bytes));
                        strEncodeToString.getClass();
                        str4.getClass();
                        String strEncode = URLEncoder.encode(str4, "UTF-8");
                        strEncode.getClass();
                        String strEncode2 = URLEncoder.encode(strEncodeToString, "UTF-8");
                        strEncode2.getClass();
                        String strO = u06.o(strF, "/v1/auth/google/start?state=", strEncode, "&challenge=", strEncode2);
                        try {
                            ey eyVar = new ey((wq1) obj3);
                            Intent intent = (Intent) eyVar.Z;
                            intent.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", 1);
                            intent.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", false);
                            eyVar.i0 = ActivityOptions.makeCustomAnimation(activity, R.anim.au_tab_up, R.anim.au_tab_hold);
                            intent.putExtra("android.support.customtabs.extra.EXIT_ANIMATION_BUNDLE", ActivityOptions.makeCustomAnimation(activity, R.anim.au_tab_hold, R.anim.au_tab_down).toBundle());
                            eyVar.X = (byte) 2;
                            intent.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", false);
                            intent.putExtra("org.chromium.chrome.browser.customtabs.EXTRA_DISABLE_STAR_BUTTON", true);
                            intent.putExtra("org.chromium.chrome.browser.customtabs.EXTRA_DISABLE_DOWNLOAD_BUTTON", true);
                            eyVar.Y = false;
                            if (l50Var != null) {
                                int i3 = l50Var.a;
                                intent.putExtra("androidx.browser.customtabs.extra.COLOR_SCHEME", l50Var.b ? 2 : 1);
                                int i4 = i3 | (-16777216);
                                int i5 = (-16777216) | i3;
                                Bundle bundle = new Bundle();
                                bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", i4);
                                bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", i5);
                                eyVar.j0 = bundle;
                            }
                            yq3 yq3VarB = eyVar.b();
                            Uri uri = Uri.parse(strO);
                            Intent intent2 = (Intent) yq3VarB.Y;
                            intent2.setData(uri);
                            activity.startActivity(intent2, (Bundle) yq3VarB.Z);
                        } catch (ActivityNotFoundException unused) {
                            p50 p50Var3 = p50.a;
                            p50.b(bqVar, new Integer(R.string.account_auvalys_no_browser));
                        } catch (Exception e2) {
                            Log.w("AuvalysAccount", "browser did not open: ".concat(e2.getClass().getSimpleName()));
                            p50 p50Var4 = p50.a;
                            p50.b(bqVar, new Integer(R.string.account_auvalys_sign_in_failed));
                        }
                    }
                }
                return tg7Var5;
            case 3:
                x32.R(obj);
                im1 im1Var = (im1) this.k0;
                ef0 ef0Var = (ef0) this.l0;
                ek1 ek1Var = null;
                rr5.Y(im1Var, null, null, new m0((Object) ef0Var, this.j0, obj3, ek1Var, (byte) 12), 3);
                return rr5.Y(im1Var, null, null, new k0(ef0Var, (eb) obj2, ek1Var, (byte) 17), 3);
            case 4:
                x32.R(obj);
                ed1 ed1Var = (ed1) obj2;
                try {
                    ((WebView[]) this.j0)[0] = ((eq) obj3).L(ed1Var, (String) this.k0);
                } catch (Throwable th2) {
                    tg7Var5 = new tg7(th2);
                }
                if (ug7.a(tg7Var5) != null) {
                    ed1Var.X(y93.a);
                }
                return new ug7(tg7Var5);
            case 5:
                x32.R(obj);
                ny0 ny0VarC = be3.c();
                ny0 ny0Var = (ny0) this.k0;
                if (tt3.o0(ny0VarC, ny0Var)) {
                    be3.j(false);
                    e86 e86Var2 = be3.g;
                    oy0 oy0Var2 = (oy0) e86Var2.getValue();
                    List list = (List) this.l0;
                    if (list == null) {
                        oy0 oy0Var3 = oy0Var2 == null ? new oy0(ny0Var, false, null, ge2.X, null, null) : oy0Var2;
                        Throwable thA = ug7.a(this.j0);
                        xm6 xm6Var2 = (xm6) obj3;
                        if (xm6Var2 == null) {
                            xm6Var = oy0Var2 != null ? oy0Var2.f : null;
                        } else {
                            xm6Var = xm6Var2;
                        }
                        oy0Var = oy0.a(oy0Var3, thA, null, null, xm6Var, 25);
                    } else {
                        de3 de3Var = (de3) obj2;
                        oy0Var = new oy0((ny0) this.k0, false, null, be3.b(0, list), de3Var != null ? de3Var.c : null, (xm6) obj3);
                    }
                    e86Var2.setValue(oy0Var);
                }
                return tg7Var5;
            case 6:
                x32.R(obj);
                r81 r81Var = new r81((byte) 14);
                r81Var.P((String) this.k0);
                r81Var.t();
                r81Var.z("User-Agent", (String) this.l0);
                wq3 wq3Var = (wq3) obj3;
                if (wq3Var.c()) {
                    wq3Var.d(r81Var, (String) obj2);
                }
                try {
                    kg7 kg7VarE2 = new e77(wq3Var.a, r81Var.m(), false).e();
                    try {
                        boolean zJ2 = kg7VarE2.j();
                        kg7VarE2.close();
                        tg7Var = Boolean.valueOf(zJ2);
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                } catch (Throwable th3) {
                    tg7Var = new tg7(th3);
                }
                return tg7Var instanceof tg7 ? Boolean.FALSE : tg7Var;
            case 7:
                x32.R(obj);
                File file2 = (File) obj3;
                it6 it6Var = (it6) this.l0;
                Bitmap bitmap = (Bitmap) this.j0;
                dl3 dl3Var = (dl3) obj2;
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        boolean zV0 = it6Var.v0(bitmap, dl3Var, fileOutputStream);
                        fileOutputStream.close();
                        tg7Var2 = Boolean.valueOf(zV0);
                    } finally {
                    }
                } catch (Throwable th4) {
                    tg7Var2 = new tg7(th4);
                }
                return tg7Var2 instanceof tg7 ? Boolean.FALSE : tg7Var2;
            case 8:
                x32.R(obj);
                File file3 = (File) obj3;
                File file4 = (File) this.l0;
                it6 it6Var2 = (it6) this.j0;
                Bitmap bitmap2 = (Bitmap) obj2;
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    it6Var2.v0(bitmap2, dl3.JPEG, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArray.getClass();
                    w02.F0(byteArray, file3, file4);
                    tg7Var3 = Boolean.TRUE;
                } catch (Throwable th5) {
                    tg7Var3 = new tg7(th5);
                }
                Throwable thA2 = ug7.a(tg7Var3);
                if (thA2 != null) {
                    Log.w("AuvalysPoster", "motion photo failed", thA2);
                }
                return tg7Var3 instanceof tg7 ? Boolean.FALSE : tg7Var3;
            default:
                x32.R(obj);
                jz jzVar = (jz) obj2;
                String str6 = (String) this.l0;
                ap8 ap8Var = (ap8) obj3;
                try {
                    r81 r81Var2 = new r81((byte) 14);
                    r81Var2.P(jzVar.d);
                    r81Var2.z("User-Agent", str6);
                    r81Var2.z("Range", "bytes=0-4095");
                    r81Var2.t();
                    df7 df7VarM = r81Var2.m();
                    Set set = ap8.p;
                    sy5 sy5Var = (sy5) ap8Var.m.getValue();
                    sy5Var.getClass();
                    kg7 kg7VarE3 = new e77(sy5Var, df7VarM, false).e();
                    try {
                        int i6 = kg7VarE3.h0;
                        Object objK0 = ((i6 == 200 || i6 == 206) && (t77Var = kg7VarE3.k0) != null) ? sg0.k0(t77Var.d()) : null;
                        kg7VarE3.close();
                        tg7Var4 = objK0;
                    } finally {
                    }
                } catch (Throwable th6) {
                    tg7Var4 = new tg7(th6);
                }
                cz czVar = (cz) (tg7Var4 instanceof tg7 ? null : tg7Var4);
                if (czVar != null) {
                    ap8Var.l.put((String) this.k0, czVar);
                }
                return tg7Var5;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(ef0 ef0Var, yv5 yv5Var, r4 r4Var, eb ebVar, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 3;
        this.l0 = ef0Var;
        this.j0 = yv5Var;
        this.m0 = r4Var;
        this.n0 = ebVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(Activity activity, bq bqVar, wa6 wa6Var, wq1 wq1Var, l50 l50Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 2;
        this.k0 = activity;
        this.j0 = bqVar;
        this.l0 = wa6Var;
        this.m0 = wq1Var;
        this.n0 = l50Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l5(File file, Object obj, Object obj2, Object obj3, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.m0 = file;
        this.l0 = obj;
        this.j0 = obj2;
        this.n0 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
        this.l0 = obj2;
        this.j0 = obj3;
        this.m0 = obj4;
        this.n0 = obj5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(String str, String str2, wq3 wq3Var, String str3, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 6;
        this.k0 = str;
        this.l0 = str2;
        this.m0 = wq3Var;
        this.n0 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(WebView[] webViewArr, eq eqVar, String str, ed1 ed1Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 4;
        this.j0 = webViewArr;
        this.m0 = eqVar;
        this.k0 = str;
        this.n0 = ed1Var;
    }
}
