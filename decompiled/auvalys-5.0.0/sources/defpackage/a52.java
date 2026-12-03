package defpackage;

import ai.onnxruntime.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Build;
import android.widget.EdgeEffect;
import android.widget.Toast;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.feature.lyrics.share.ShareVideoActivity;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class a52 {
    public static hl3 a = null;
    public static boolean b = false;
    public static Method c;
    public static hl3 d;
    public static hl3 e;

    public static final sv2 A(sv2 sv2Var) {
        sv2 sv2VarG = ((zu2) ((rg) eh9.B0(sv2Var)).getFocusOwner()).g();
        if (sv2VarG == null || !sv2VarG.r0) {
            return null;
        }
        return sv2VarG;
    }

    public static String B(String str) {
        if (rp8.e0(str) || str.length() > 4096) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = ju3.a;
        hr7 hr7Var = hr7.a;
        n33 n33Var = new n33(gd7.b(ju3.a(hr7Var.g(), hr7Var.c("link.room"), "auvalys://room/"), str));
        while (n33Var.hasNext()) {
            String strD = D(((e75) n33Var.next()).c());
            if (strD != null) {
                return strD;
            }
        }
        return null;
    }

    public static final qc7 C(sv2 sv2Var) {
        yv5 yv5Var;
        if (sv2Var.r0 && (yv5Var = sv2Var.l0) != null) {
            x64 x64VarT = w02.T(yv5Var);
            if (!x64VarT.N()) {
                x64VarT = null;
            }
            if (x64VarT != null) {
                return sv2Var.u1(x64VarT);
            }
        }
        return qc7.e;
    }

    public static String D(String str) {
        List listZ;
        Object next;
        String string = rp8.D0(str).toString();
        if (string != null && string.length() <= 512) {
            ConcurrentHashMap concurrentHashMap = ju3.a;
            String strE = hr7.a.e();
            if (strE == null) {
                listZ = r55.Y("auvalys://room/");
            } else {
                String strU0 = rp8.u0(strE, "://", strE);
                listZ = r55.Z(strE, "http://".concat(strU0), strU0, "auvalys://room/");
            }
            Iterator it = listZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                String str2 = (String) next;
                if (string.regionMatches(true, 0, str2, 0, str2.length())) {
                    break;
                }
            }
            String str3 = (String) next;
            if (str3 != null) {
                String strSubstring = string.substring(str3.length());
                int length = strSubstring.length();
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    }
                    char cCharAt = strSubstring.charAt(i);
                    if (cCharAt == '/' || cCharAt == '?' || cCharAt == '#' || y76.L(cCharAt)) {
                        break;
                    }
                    i++;
                }
                if (i >= 0) {
                    strSubstring = strSubstring.substring(0, i);
                }
                return op8.p(strSubstring);
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x006b, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0026, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final sv2 E(sv2 sv2Var) {
        boolean z = sv2Var.X.r0;
        if (z) {
            if (!z) {
                gq3.b("visitChildren called on an unattached node");
            }
            dr5 dr5Var = new dr5(new kl5[16]);
            kl5 kl5Var = sv2Var.X;
            kl5 kl5Var2 = kl5Var.j0;
            if (kl5Var2 == null) {
                eh9.N(dr5Var, kl5Var);
            } else {
                dr5Var.b(kl5Var2);
            }
            loop0: while (true) {
                int i = dr5Var.Z;
                if (i == 0) {
                    break;
                }
                kl5 kl5VarT0 = (kl5) dr5Var.k(i - 1);
                if ((kl5VarT0.h0 & 1024) == 0) {
                    eh9.N(dr5Var, kl5VarT0);
                } else {
                    while (true) {
                        if (kl5VarT0 == null) {
                            break;
                        }
                        if ((kl5VarT0.Z & 1024) != 0) {
                            dr5 dr5Var2 = null;
                            while (kl5VarT0 != null) {
                                if (kl5VarT0 instanceof sv2) {
                                    sv2 sv2Var2 = (sv2) kl5VarT0;
                                    if (sv2Var2.X.r0) {
                                        int iOrdinal = sv2Var2.w1().ordinal();
                                        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                                            break loop0;
                                        }
                                        if (iOrdinal != 3) {
                                            k91.d();
                                            return null;
                                        }
                                    }
                                } else if ((kl5VarT0.Z & 1024) != 0 && (kl5VarT0 instanceof c02)) {
                                    int i2 = 0;
                                    for (kl5 kl5Var3 = ((c02) kl5VarT0).t0; kl5Var3 != null; kl5Var3 = kl5Var3.j0) {
                                        if ((kl5Var3.Z & 1024) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                kl5VarT0 = kl5Var3;
                                            } else {
                                                if (dr5Var2 == null) {
                                                    dr5Var2 = new dr5(new kl5[16]);
                                                }
                                                if (kl5VarT0 != null) {
                                                    dr5Var2.b(kl5VarT0);
                                                    kl5VarT0 = null;
                                                }
                                                dr5Var2.b(kl5Var3);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                kl5VarT0 = eh9.t0(dr5Var2);
                            }
                        } else {
                            kl5VarT0 = kl5VarT0.j0;
                        }
                    }
                }
            }
        }
        return null;
    }

    public static final hl3 F() {
        hl3 hl3Var = a;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Dock", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(9.0f, 23.0f);
        w86Var.g(6.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.l(-0.45f, -1.0f, -1.0f, -1.0f);
        w86Var.h(9.0f, 21.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.l(0.45f, 1.0f, 1.0f, 1.0f);
        u06.y(w86Var, 16.0f, 1.01f, 8.0f, 1.0f);
        w86Var.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        w86Var.n(14.0f);
        w86Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86Var.g(8.0f);
        w86Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86Var.h(18.0f, 3.0f);
        w86Var.e(0.0f, -1.1f, -0.9f, -1.99f, -2.0f, -1.99f);
        u06.y(w86Var, 16.0f, 15.0f, 8.0f, 15.0f);
        w86Var.h(8.0f, 5.0f);
        w86Var.g(8.0f);
        w86Var.n(10.0f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        a = hl3VarD;
        return hl3VarD;
    }

    public static final boolean G(b89 b89Var) {
        ne6 ne6Var;
        bf6 bf6Var = b89Var.c;
        zd2 zd2Var = (bf6Var == null || (ne6Var = bf6Var.b) == null) ? null : new zd2(ne6Var.b);
        boolean z = false;
        if (zd2Var != null && zd2Var.a == 1) {
            z = true;
        }
        return !z;
    }

    public static final ql5 H(zl1 zl1Var) {
        ql5 ql5Var = (ql5) zl1Var.k0(u02.J0);
        if (ql5Var != null) {
            return ql5Var;
        }
        qi0.p("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
        return null;
    }

    public static long I(byte b2, byte b3) {
        int i;
        int i2 = b2 & 255;
        int i3 = b2 & 3;
        if (i3 != 0) {
            i = 2;
            if (i3 != 1 && i3 != 2) {
                i = b3 & 63;
            }
        } else {
            i = 1;
        }
        int i4 = i2 >> 3;
        return i * (i4 >= 16 ? 2500 << r6 : i4 >= 12 ? 10000 << (i4 & 1) : (i4 & 3) == 3 ? 60000 : 10000 << r6);
    }

    public static final c79 J(lw7 lw7Var) {
        h13 h13Var;
        ArrayList arrayList = new ArrayList();
        Object objG = lw7Var.X.g(kw7.a);
        if (objG == null) {
            objG = null;
        }
        u3 u3Var = (u3) objG;
        if (u3Var == null || (h13Var = (h13) u3Var.b) == null || !((Boolean) h13Var.b(arrayList)).booleanValue()) {
            return null;
        }
        return (c79) i81.L0(arrayList);
    }

    public static g76 K(float f, float f2, long j, long j2) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        float fHypot = (float) Math.hypot(Float.intBitsToFloat(i) - f, Float.intBitsToFloat(i2) - f2);
        int i3 = (int) (j2 >> 32);
        int i4 = (int) (j2 & 4294967295L);
        return new g76(Float.valueOf(fHypot > 1.0f ? ((float) Math.hypot(Float.intBitsToFloat(i3) - f, Float.intBitsToFloat(i4) - f2)) / fHypot : 1.0f), Float.valueOf((float) Math.toDegrees(((float) Math.atan2(Float.intBitsToFloat(i4) - f2, Float.intBitsToFloat(i3) - f)) - ((float) Math.atan2(Float.intBitsToFloat(i2) - f2, Float.intBitsToFloat(i) - f)))));
    }

    public static int L(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static Intent M(Context context, fc5 fc5Var, List list, pt9 pt9Var) {
        context.getClass();
        Intent intentPutExtra = new Intent(context, (Class<?>) ShareVideoActivity.class).putExtra("song", fc5Var.a);
        wc5 wc5Var = fc5Var.d;
        CharSequence charSequence = wc5Var.a;
        String string = charSequence != null ? charSequence.toString() : null;
        if (string == null) {
            string = "";
        }
        Intent intentPutExtra2 = intentPutExtra.putExtra("title", string);
        CharSequence charSequence2 = wc5Var.b;
        String string2 = charSequence2 != null ? charSequence2.toString() : null;
        Intent intentPutExtra3 = intentPutExtra2.putExtra("artist", string2 != null ? string2 : "");
        Uri uri = wc5Var.n;
        Intent intentPutExtra4 = intentPutExtra3.putExtra("art", uri != null ? uri.toString() : null).putExtra("length_ms", (n72.A(fc5Var) != null ? r7.intValue() : 0) * 1000).putStringArrayListExtra("lines", new ArrayList<>(list)).putExtra("style", pt9Var.name());
        if (!(context instanceof Activity)) {
            intentPutExtra4.addFlags(268435456);
        }
        intentPutExtra4.getClass();
        return intentPutExtra4;
    }

    public static ek1 N(ek1 ek1Var) {
        ek1Var.getClass();
        fk1 fk1Var = ek1Var instanceof fk1 ? (fk1) ek1Var : null;
        if (fk1Var == null || (ek1Var = fk1Var.Z) != null) {
            return ek1Var;
        }
        bm1 bm1Var = (bm1) fk1Var.z().k0(t.U0);
        ek1 q32Var = bm1Var != null ? new q32(bm1Var, fk1Var) : fk1Var;
        fk1Var.Z = q32Var;
        return q32Var;
    }

    public static float[] O(float[] fArr) {
        double d2 = fArr[0];
        double d3 = fArr[1];
        double d4 = fArr[2];
        double d5 = fArr[3];
        double d6 = fArr[4];
        double d7 = fArr[5];
        double d8 = fArr[6];
        double d9 = fArr[7];
        double d10 = fArr[8];
        double d11 = (d6 * d10) - (d9 * d7);
        double d12 = (d9 * d4) - (d3 * d10);
        double d13 = (d3 * d7) - (d6 * d4);
        double d14 = (d8 * d13) + (d5 * d12) + (d2 * d11);
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        fArrCopyOf[0] = (float) (d11 / d14);
        fArrCopyOf[3] = (float) fo0.c(d5, d10, d8 * d7, d14);
        fArrCopyOf[6] = (float) fo0.c(d8, d6, d5 * d9, d14);
        fArrCopyOf[1] = (float) (d12 / d14);
        fArrCopyOf[4] = (float) fo0.c(d8, d4, d2 * d10, d14);
        fArrCopyOf[7] = (float) fo0.c(d2, d9, d8 * d3, d14);
        fArrCopyOf[2] = (float) (d13 / d14);
        fArrCopyOf[5] = (float) fo0.c(d2, d7, d5 * d4, d14);
        fArrCopyOf[8] = (float) fo0.c(d5, d3, d2 * d6, d14);
        return fArrCopyOf;
    }

    public static final boolean P(sv2 sv2Var) {
        p74 p74Var;
        yv5 yv5Var;
        p74 p74Var2;
        yv5 yv5Var2 = sv2Var.l0;
        return (yv5Var2 == null || (p74Var = yv5Var2.y0) == null || !p74Var.I() || (yv5Var = sv2Var.l0) == null || (p74Var2 = yv5Var.y0) == null || !p74Var2.H()) ? false : true;
    }

    public static boolean Q(String str) {
        Object tg7Var;
        String host;
        try {
            tg7Var = new URI(rp8.D0(str).toString());
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        String lowerCase = null;
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        URI uri = (URI) tg7Var;
        if (uri == null) {
            return false;
        }
        Set setI1 = rt.i1(new String[]{"http", "https"});
        String scheme = uri.getScheme();
        if (scheme != null) {
            lowerCase = scheme.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        if (!i81.D0(setI1, lowerCase) || uri.getRawUserInfo() != null || (host = uri.getHost()) == null) {
            return false;
        }
        String lowerCase2 = host.toLowerCase(Locale.ROOT);
        lowerCase2.getClass();
        return lowerCase2.equals("spotify.link") || lowerCase2.equals("spoti.fi") || zp8.F(lowerCase2, ".app.link", false);
    }

    public static ch8 R(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (lowerCase.equals("playlist")) {
            return ch8.PLAYLIST;
        }
        if (lowerCase.equals("album")) {
            return ch8.ALBUM;
        }
        return null;
    }

    public static int S(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -1633172604:
                return !str.equals("need_account") ? R.string.social_err_later : R.string.social_err_need_account;
            case -1548612125:
                return !str.equals("offline") ? R.string.social_err_later : R.string.social_err_offline;
            case -1512277409:
                return !str.equals("need_username") ? R.string.social_err_later : R.string.live_err_need_username;
            case -1396343010:
                return !str.equals("banned") ? R.string.social_err_later : R.string.live_err_banned;
            case -994872697:
                return !str.equals("too_long") ? R.string.social_err_later : R.string.live_err_too_long;
            case -608496514:
                return !str.equals("rejected") ? R.string.social_err_later : R.string.live_err_rejected;
            case -430332880:
                return !str.equals("replaced") ? R.string.social_err_later : R.string.live_err_replaced;
            case 3035641:
                return !str.equals("busy") ? R.string.social_err_later : R.string.live_err_busy;
            case 3154575:
                return !str.equals("full") ? R.string.social_err_later : R.string.live_err_full;
            case 104264043:
                return !str.equals("muted") ? R.string.social_err_later : R.string.live_err_muted;
            case 772743457:
                return !str.equals("slow_mode") ? R.string.social_err_later : R.string.live_err_slow;
            case 1256808022:
                return !str.equals("room_ended") ? R.string.social_err_later : R.string.live_room_ended;
            case 1503566841:
                return !str.equals("forbidden") ? R.string.social_err_later : R.string.live_err_forbidden;
            case 1615526678:
                return !str.equals("not_found") ? R.string.social_err_later : R.string.live_err_not_found;
            default:
                return R.string.social_err_later;
        }
    }

    public static uh8 T(String str) {
        Object tg7Var;
        String lowerCase;
        String host;
        String string = rp8.D0(str).toString();
        if (zp8.N(string, "spotify:", true)) {
            List listR0 = rp8.r0(string, new char[]{':'});
            int size = listR0.size() - 1;
            for (int i = 1; i < size; i++) {
                ch8 ch8VarR = R((String) listR0.get(i));
                if (ch8VarR != null) {
                    String strW0 = rp8.w0((String) listR0.get(i + 1), '?');
                    if (gh8.b.d(strW0)) {
                        return new uh8(ch8VarR, strW0);
                    }
                }
            }
        } else {
            try {
                tg7Var = new URI(string);
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            if (tg7Var instanceof tg7) {
                tg7Var = null;
            }
            URI uri = (URI) tg7Var;
            if (uri != null) {
                Set setI1 = rt.i1(new String[]{"http", "https"});
                String scheme = uri.getScheme();
                if (scheme != null) {
                    lowerCase = scheme.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                } else {
                    lowerCase = null;
                }
                if (i81.D0(setI1, lowerCase) && uri.getRawUserInfo() == null && (host = uri.getHost()) != null) {
                    String lowerCase2 = host.toLowerCase(Locale.ROOT);
                    lowerCase2.getClass();
                    if (lowerCase2.equals("open.spotify.com") || lowerCase2.equals("play.spotify.com")) {
                        String path = uri.getPath();
                        if (path == null) {
                            path = "";
                        }
                        List listR02 = rp8.r0(path, new char[]{'/'});
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listR02) {
                            if (((String) obj).length() > 0) {
                                arrayList.add(obj);
                            }
                        }
                        int size2 = arrayList.size() - 1;
                        for (int i2 = 0; i2 < size2; i2++) {
                            ch8 ch8VarR2 = R((String) arrayList.get(i2));
                            if (ch8VarR2 != null) {
                                int i3 = i2 + 1;
                                if (gh8.b.d((CharSequence) arrayList.get(i3))) {
                                    return new uh8(ch8VarR2, (String) arrayList.get(i3));
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static void U(Context context, im1 im1Var, th6 th6Var, List list, int i, String str) {
        context.getClass();
        im1Var.getClass();
        th6Var.getClass();
        list.getClass();
        oc9 oc9Var = (oc9) i81.M0(i, list);
        if (oc9Var == null) {
            return;
        }
        fc5 fc5VarC = th6Var.c();
        if (tt3.o0(fc5VarC != null ? fc5VarC.a : null, oc9Var.a)) {
            th6Var.u();
        } else {
            if (list.isEmpty()) {
                return;
            }
            rr5.Y(im1Var, null, null, new pi6(th6Var, context, false, list, i, str, null), 3);
        }
    }

    public static void V(StringBuilder sb, String str) {
        str.getClass();
        sb.append('\"');
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\"') {
                sb.append("\\\"");
            } else if (cCharAt == '\\') {
                sb.append("\\\\");
            } else if (cCharAt == '\n') {
                sb.append("\\n");
            } else if (cCharAt == '\r') {
                sb.append("\\r");
            } else if (cCharAt == '\t') {
                sb.append("\\t");
            } else if (cCharAt < ' ' || cCharAt == 8232 || cCharAt == 8233) {
                sb.append("\\u");
                String hexString = Integer.toHexString(cCharAt);
                for (int length2 = hexString.length(); length2 < 4; length2++) {
                    sb.append('0');
                }
                sb.append(hexString);
            } else {
                sb.append(cCharAt);
            }
        }
        sb.append('\"');
    }

    public static s18 W(Intent intent) {
        Object tg7Var;
        String stringExtra = null;
        String stringExtra2 = intent != null ? intent.getStringExtra("song") : null;
        String str = "";
        String str2 = stringExtra2 == null ? "" : stringExtra2;
        String stringExtra3 = intent != null ? intent.getStringExtra("title") : null;
        String str3 = stringExtra3 == null ? "" : stringExtra3;
        String stringExtra4 = intent != null ? intent.getStringExtra("artist") : null;
        String str4 = stringExtra4 == null ? "" : stringExtra4;
        String stringExtra5 = intent != null ? intent.getStringExtra("art") : null;
        long longExtra = intent != null ? intent.getLongExtra("length_ms", 0L) : 0L;
        List stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("lines") : null;
        if (stringArrayListExtra == null) {
            stringArrayListExtra = ge2.X;
        }
        List list = stringArrayListExtra;
        if (intent != null) {
            try {
                stringExtra = intent.getStringExtra("style");
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
        }
        if (stringExtra != null) {
            str = stringExtra;
        }
        tg7Var = pt9.valueOf(str);
        if (tg7Var instanceof tg7) {
            tg7Var = pt9.LYRICS;
        }
        return new s18(str2, str3, str4, stringExtra5, longExtra, list, (pt9) tg7Var);
    }

    public static cv8 X(x34 x34Var, String str) {
        String strZ = kl8.z(x34Var, "kind", "type");
        if (strZ != null) {
            str = strZ;
        } else if (str == null) {
            str = "";
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String strZ2 = kl8.z(x34Var, "id", "browseId", "playlistId", "channelId");
        if (strZ2 == null) {
            return null;
        }
        String strZ3 = kl8.z(x34Var, "title", "name");
        String strQ = kl8.q(x34Var, "artists", "author", "artist", "subtitle");
        String strZ4 = kl8.z(x34Var, "thumbnail", "thumbnailUrl", "cover", "image");
        String strZ5 = lowerCase.equals("album") ? kl8.z(x34Var, "playlistId", "audioPlaylistId") : kl8.z(x34Var, "browseId");
        Long lR = kl8.r(x34Var, "year");
        return new cv8(lowerCase, strZ2, strZ3, strQ, strZ4, strZ5, lR != null ? Integer.valueOf((int) lR.longValue()) : null);
    }

    public static boolean Y(float f, float f2, float f3, float f4, float f5, long j) {
        double radians = Math.toRadians(-f5);
        double dIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - f;
        double dIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - f2;
        return Math.abs((float) ((Math.cos(radians) * dIntBitsToFloat) - (Math.sin(radians) * dIntBitsToFloat2))) <= f3 / 2.0f && Math.abs((float) ((Math.cos(radians) * dIntBitsToFloat2) + (Math.sin(radians) * dIntBitsToFloat))) <= f4 / 2.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ArrayList Z(Map map, int i, Integer num, boolean z) {
        map.getClass();
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[360];
        double d2 = 0.0d;
        for (Map.Entry entry : map.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            int iIntValue2 = ((Number) entry.getValue()).intValue();
            g93 g93Var = new g93(iIntValue);
            arrayList.add(g93Var);
            int iFloor = (int) Math.floor(g93Var.b);
            iArr[iFloor] = iArr[iFloor] + iIntValue2;
            d2 += iIntValue2;
        }
        double[] dArr = new double[360];
        int i2 = 0;
        Object[] objArr = 0;
        for (int i3 = 0; i3 < 360; i3++) {
            double d3 = iArr[i3] / d2;
            int i4 = i3 + 16;
            for (int i5 = i3 - 14; i5 < i4; i5++) {
                int i6 = i5 % 360;
                if (i6 < 0) {
                    i6 += 360;
                }
                dArr[i6] = dArr[i6] + d3;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            g93 g93Var2 = (g93) obj;
            double d4 = g93Var2.b;
            double d5 = g93Var2.c;
            int iRint = ((int) Math.rint(d4)) % 360;
            if (iRint < 0) {
                iRint += 360;
            }
            double d6 = dArr[iRint];
            if (!z || (d5 >= 5.0d && d6 > 0.01d)) {
                arrayList2.add(new tp7(g93Var2, ((d5 - 48.0d) * (d5 < 48.0d ? 0.1d : 0.3d)) + (d6 * 100.0d * 0.7d)));
            }
        }
        m81.u0(arrayList2, new sp7(objArr == true ? 1 : 0));
        ArrayList arrayList3 = new ArrayList();
        for (int i8 = 90; 14 < i8; i8--) {
            arrayList3.clear();
            int size2 = arrayList2.size();
            int i9 = 0;
            while (i9 < size2) {
                Object obj2 = arrayList2.get(i9);
                i9++;
                g93 g93Var3 = ((tp7) obj2).a;
                int size3 = arrayList3.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size3) {
                        arrayList3.add(g93Var3);
                        break;
                    }
                    Object obj3 = arrayList3.get(i10);
                    i10++;
                    if (180.0d - Math.abs(Math.abs(g93Var3.b - ((g93) obj3).b) - 180.0d) < i8) {
                        break;
                    }
                }
                if (arrayList3.size() >= i) {
                    break;
                }
            }
            if (arrayList3.size() >= i) {
                break;
            }
        }
        ArrayList arrayList4 = new ArrayList();
        if (arrayList3.isEmpty() && num != null) {
            arrayList4.add(num);
        }
        int size4 = arrayList3.size();
        while (i2 < size4) {
            Object obj4 = arrayList3.get(i2);
            i2++;
            arrayList4.add(Integer.valueOf(((g93) obj4).a));
        }
        return arrayList4;
    }

    public static final void a(final String str, final Float f, final List list, final f13 f13Var, String str2, boolean z, lf1 lf1Var, final int i, final int i2) {
        String str3;
        int i3;
        boolean z2;
        int i4;
        final boolean z3;
        str.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1500519697);
        int i5 = (b33Var.g(str) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i5 |= b33Var.g(f) ? 32 : 16;
        }
        int i6 = i5 | (b33Var.g(list) ? 256 : 128);
        if ((i & 3072) == 0) {
            i6 |= b33Var.i(f13Var) ? 2048 : 1024;
        }
        int i7 = i6 | 24576;
        int i8 = i2 & 32;
        if (i8 != 0) {
            i3 = i6 | 221184;
            str3 = str2;
        } else {
            str3 = str2;
            i3 = i7 | (b33Var.g(str3) ? 131072 : 65536);
        }
        int i9 = i2 & 64;
        if (i9 != 0) {
            i4 = i3 | 1572864;
            z2 = z;
        } else {
            z2 = z;
            i4 = i3 | (b33Var.h(z2) ? 1048576 : 524288);
        }
        if (b33Var.S(i4 & 1, (599187 & i4) != 599186)) {
            if (i8 != 0) {
                str3 = null;
            }
            boolean z4 = i9 != 0 ? false : z2;
            s22.a(str, null, list, f13Var, null, z4, rw.Y(47357226, new w(f, str3, (byte) 26), b33Var), b33Var, (i4 & 14) | 1572912 | (i4 & 896) | (i4 & 7168) | ((i4 >> 3) & 458752), 16);
            z3 = z4;
        } else {
            b33Var.V();
            z3 = z2;
        }
        final String str4 = str3;
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: sy6
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    a52.a(str, f, list, f13Var, str4, z3, (lf1) obj, o42.t0(i | 1), i2);
                    return dj9.a;
                }
            };
        }
    }

    public static final km a0(pm pmVar, int i) {
        Object next;
        Iterator<T> it = pmVar.getLayoutNodeToHolder().entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((p74) ((Map.Entry) next).getKey()).Y == i) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (km) entry.getValue();
        }
        return null;
    }

    public static final void b(int i, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-24092126);
        if (b33Var.S(i & 1, i != 0)) {
            final long J = gf8.J(b33Var);
            gf8.y(l68.f(il5.b, 1.0f), false, rw.Y(-173712883, new x13() { // from class: ne3
                @Override // defpackage.x13
                public final Object d(Object obj, Object obj2, Object obj3) {
                    lf1 lf1Var2 = (lf1) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((la1) obj).getClass();
                    b33 b33Var2 = (b33) lf1Var2;
                    if (b33Var2.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                        il5 il5Var = il5.b;
                        ll5 ll5VarI0 = rr5.i0(il5Var, 20.0f, 9.0f, 20.0f, 9.0f);
                        el7 el7VarA = cl7.a(new ys(8.0f, true, new qi0((byte) 6)), t.s0, b33Var2, 6);
                        int iHashCode = Long.hashCode(b33Var2.U);
                        sb6 sb6VarM = b33Var2.m();
                        ll5 ll5VarB = bi1.B(b33Var2, ll5VarI0);
                        ff1.l.getClass();
                        b33Var2.e0();
                        if (b33Var2.T) {
                            b33Var2.l(p74.W0);
                        } else {
                            b33Var2.n0();
                        }
                        nl8.B(b33Var2, t.O0, el7VarA);
                        nl8.B(b33Var2, t.N0, sb6VarM);
                        nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
                        nl8.y(b33Var2);
                        nl8.B(b33Var2, t.M0, ll5VarB);
                        b33Var2.b0(-2004194479);
                        for (int i2 = 0; i2 < 5; i2++) {
                            de0.a(bi1.h(rr5.B(l68.n(il5Var, 72.0f, 30.0f), hk7.b(16.0f)), J, oz.z), b33Var2, 0);
                        }
                        b33Var2.q(false);
                        b33Var2.q(true);
                    } else {
                        b33Var2.V();
                    }
                    return dj9.a;
                }
            }, b33Var), b33Var, 438, 0);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ne1(i, (byte) 27);
        }
    }

    public static void b0(short[] sArr, int i, short[] sArr2, int i2, short[] sArr3, int i3, int i4) {
        short[] sArr4 = new short[16];
        short[] sArr5 = new short[16];
        sd0.s(i4 >= 6);
        sd0.s(i4 <= i3);
        sd0.s(i4 <= 16);
        for (int i5 = 0; i5 < i4; i5++) {
            sArr5[i5] = (short) (0 - sArr3[i5]);
        }
        for (int i6 = 0; i6 < i4; i6++) {
            sArr4[i6] = sArr2[((i2 + i4) - i6) - 1];
        }
        int i7 = i2 + i4;
        int i8 = i + i4;
        int i9 = i3 - i4;
        short[] sArr6 = new short[i4];
        short[] sArr7 = new short[i9 + i4];
        for (int i10 = 0; i10 < i4; i10++) {
            sArr6[i10] = sArr5[(i4 - i10) - 1];
        }
        for (int i11 = 0; i11 < i4; i11++) {
            sArr7[i11] = sArr4[(i4 - i11) - 1];
        }
        for (int i12 = 0; i12 < i9; i12++) {
            sArr7[i12 + i4] = sArr2[i7 + i12];
        }
        for (int i13 = 0; i13 < i4; i13++) {
            sArr4[i13] = sArr2[((i7 + i9) - i13) - 1];
        }
        int i14 = 0;
        while (i14 < i9 - 3) {
            char c2 = 3;
            sd0.s(i4 >= 3);
            short s = sArr7[i14];
            short s2 = sArr7[i14 + 1];
            int i15 = i14 + 3;
            short s3 = sArr7[i14 + 2];
            int i16 = 0;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            short s4 = 0;
            while (true) {
                char c3 = c2;
                if (i16 >= i4 - 3) {
                    break;
                }
                short s5 = sArr6[i17];
                short s6 = sArr7[i15];
                int i22 = (s * s5) + i18;
                int i23 = (s5 * s2) + i19;
                short s7 = sArr6[i17 + 1];
                short s8 = sArr7[i15 + 1];
                int i24 = (s2 * s7) + i22;
                int i25 = (s7 * s3) + i23;
                int i26 = (s7 * s6) + (s5 * s3) + i20;
                int i27 = (s7 * s8) + (s5 * s6) + i21;
                int i28 = i17 + 3;
                short s9 = sArr6[i17 + 2];
                int i29 = i15 + 3;
                short s10 = sArr7[i15 + 2];
                int i30 = (s3 * s9) + i24;
                int i31 = (s9 * s6) + i25;
                int i32 = (s9 * s8) + i26;
                int i33 = (s9 * s10) + i27;
                i17 += 4;
                short s11 = sArr6[i28];
                i15 += 4;
                short s12 = sArr7[i29];
                int i34 = (s11 * s6) + i30;
                i19 = (s11 * s8) + i31;
                int i35 = (s11 * s10) + i32;
                int i36 = (s11 * s12) + i33;
                i16 += 4;
                i18 = i34;
                s3 = s12;
                i20 = i35;
                s2 = s10;
                s = s8;
                s4 = s6;
                i21 = i36;
                c2 = c3;
            }
            int i37 = i16 + 1;
            if (i16 < i4) {
                int i38 = i17 + 1;
                short s13 = sArr6[i17];
                int i39 = i15 + 1;
                short s14 = sArr7[i15];
                i18 = (s13 * s) + i18;
                i19 = (s13 * s2) + i19;
                i20 = (s13 * s3) + i20;
                i21 = (s13 * s14) + i21;
                i17 = i38;
                s4 = s14;
                i15 = i39;
            }
            int i40 = i16 + 2;
            if (i37 < i4) {
                int i41 = i17 + 1;
                short s15 = sArr6[i17];
                int i42 = i15 + 1;
                short s16 = sArr7[i15];
                i18 = (s2 * s15) + i18;
                i19 = (s15 * s3) + i19;
                i20 = (s15 * s4) + i20;
                i21 = (s15 * s16) + i21;
                s = s16;
                i15 = i42;
                i17 = i41;
            }
            if (i40 < i4) {
                short s17 = sArr6[i17];
                i18 = (s3 * s17) + i18;
                i19 = (s4 * s17) + i19;
                i20 = (s * s17) + i20;
                i21 = (s17 * sArr7[i15]) + i21;
            }
            int i43 = i8 + i14;
            int i44 = i7 + i14;
            sArr[i43] = sd0.u(sd0.t(i18, 12) + sArr2[i44]);
            sArr[i43 + 1] = sd0.u(sd0.t(i19, 12) + sArr2[i44 + 1]);
            sArr[i43 + 2] = sd0.u(sd0.t(i20, 12) + sArr2[i44 + 2]);
            sArr[i43 + 3] = sd0.u(sd0.t(i21, 12) + sArr2[i44 + 3]);
            i14 += 4;
        }
        while (i14 < i9) {
            int i45 = 0;
            for (int i46 = 0; i46 < i4; i46++) {
                i45 += sArr6[i46] * sArr7[i14 + i46];
            }
            sArr[i8 + i14] = sd0.u(sd0.t(i45, 12) + sArr2[i7 + i14]);
            i14++;
        }
        for (int i47 = i; i47 < i8; i47++) {
            sArr[i47] = 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x03b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(on3 on3Var, lf1 lf1Var, int i) {
        do3 do3Var;
        il5 il5Var;
        ne1 ne1Var;
        ne1 ne1Var2;
        ne1 ne1Var3;
        ne1 ne1Var4;
        boolean z;
        boolean z2;
        zq5 zq5Var;
        boolean z3;
        byte b2;
        ne1 ne1Var5 = t.M0;
        ne1 ne1Var6 = t.P0;
        ne1 ne1Var7 = t.N0;
        ne1 ne1Var8 = t.O0;
        bf3 bf3Var = oz.z;
        lb0 lb0Var = t.v0;
        vs vsVar = rw.e;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1286390439);
        int i2 = i | (b33Var.i(on3Var) ? 4 : 2);
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            Context context = (Context) b33Var.k(ch.b);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = n62.N(Boolean.FALSE);
                b33Var.k0(objP);
            }
            zq5 zq5Var2 = (zq5) objP;
            String str = on3Var.b;
            String str2 = on3Var.g;
            int i3 = on3Var.f;
            ArrayList arrayList = on3Var.d;
            String strJ = un9.j(R.string.imports_done_line, new Object[]{str, Integer.valueOf(on3Var.c)}, b33Var);
            rb2 rb2Var = i89.b;
            b89 b89Var = ((dh9) b33Var.k(rb2Var)).c;
            rb2 rb2Var2 = i89.a;
            int i4 = i3;
            z69.b(strJ, null, ((k76) b33Var.k(rb2Var2)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var, 0, 0, 131066);
            il5 il5Var2 = il5.b;
            d6.j(b33Var, l68.h(il5Var2, 10.0f));
            boolean zIsEmpty = arrayList.isEmpty();
            do3 do3Var2 = p74.W0;
            if (zIsEmpty) {
                b33Var.b0(-1135298563);
                do3Var = do3Var2;
                z69.b(un9.i(R.string.imports_all_found, b33Var), null, ((k76) b33Var.k(rb2Var2)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).d, b33Var, 0, 0, 131066);
                b33Var = b33Var;
                b33Var.q(false);
                il5Var = il5Var2;
                ne1Var3 = ne1Var5;
                ne1Var4 = ne1Var6;
                ne1Var = ne1Var8;
                ne1Var2 = ne1Var7;
            } else {
                do3Var = do3Var2;
                b33Var.b0(-1135177353);
                il5Var = il5Var2;
                z69.b(un9.j(R.string.imports_not_found, new Object[]{Integer.valueOf(arrayList.size())}, b33Var), null, ((k76) b33Var.k(rb2Var2)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).d, b33Var, 0, 0, 131066);
                b33Var = b33Var;
                ll5 ll5VarF0 = rr5.f0(st3.N(bi1.h(rr5.B(l68.j(wl1.h(il5Var, 6.0f, b33Var, il5Var, 1.0f), 0.0f, 180.0f, 1), hk7.b(12.0f)), ((k76) b33Var.k(rb2Var2)).c, bf3Var), st3.E(b33Var), false, 14), 10.0f);
                ka1 ka1VarA = ia1.a(vsVar, lb0Var, b33Var, 0);
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, ll5VarF0);
                ff1.l.getClass();
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var8, ka1VarA);
                ne1 ne1Var9 = ne1Var7;
                nl8.B(b33Var, ne1Var9, sb6VarM);
                ne1 ne1Var10 = ne1Var6;
                fo0.t(iHashCode, b33Var, ne1Var10, b33Var);
                ne1 ne1Var11 = ne1Var5;
                nl8.B(b33Var, ne1Var11, ll5VarB);
                b33Var.b0(994697445);
                ArrayList arrayList2 = arrayList;
                Iterator it = i81.m1(arrayList2, 30).iterator();
                while (it.hasNext()) {
                    b33 b33Var2 = b33Var;
                    z69.b((String) it.next(), null, ((k76) b33Var.k(i89.a)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).e, b33Var2, 0, 0, 131066);
                    ne1Var11 = ne1Var11;
                    ne1Var10 = ne1Var10;
                    ne1Var9 = ne1Var9;
                    b33Var = b33Var2;
                    ne1Var8 = ne1Var8;
                    arrayList2 = arrayList2;
                }
                ne1Var = ne1Var8;
                ne1Var2 = ne1Var9;
                ne1Var3 = ne1Var11;
                ne1Var4 = ne1Var10;
                ArrayList arrayList3 = arrayList2;
                b33Var.q(false);
                if (arrayList3.size() > 30) {
                    b33Var.b0(770956365);
                    b33 b33Var3 = b33Var;
                    z69.b(un9.j(R.string.imports_and_more, new Object[]{Integer.valueOf(arrayList3.size() - 30)}, b33Var), null, ((k76) b33Var.k(i89.a)).g, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).e, b33Var3, 0, 0, 131066);
                    b33Var = b33Var3;
                    z = false;
                } else {
                    z = false;
                    b33Var.b0(771067841);
                }
                b33Var.q(z);
                b33Var.q(true);
                b33Var.q(z);
            }
            Integer num = on3Var.e;
            if (str2 != null || num == null) {
                z2 = false;
                b33Var.b0(-1134316421);
                b33Var.q(false);
                if (str2 == null) {
                    b33Var.b0(-1134251787);
                    b33Var.q(z2);
                } else {
                    fo0.C(10.0f, -1134251786, b33Var, b33Var, il5Var);
                    String strJ2 = un9.j(R.string.imports_only_first, new Object[]{Integer.valueOf(i4)}, b33Var);
                    rb2 rb2Var3 = i89.b;
                    b89 b89Var2 = ((dh9) b33Var.k(rb2Var3)).e;
                    rb2 rb2Var4 = i89.a;
                    b33 b33Var4 = b33Var;
                    il5 il5Var3 = il5Var;
                    z69.b(strJ2, null, ((k76) b33Var.k(rb2Var4)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var2, b33Var4, 0, 0, 131066);
                    String strI = un9.i(R.string.imports_details, b33Var4);
                    b89 b89Var3 = ((dh9) b33Var4.k(rb2Var3)).f;
                    long j = ((k76) b33Var4.k(rb2Var4)).h;
                    ll5 ll5VarJ0 = rr5.j0(il5Var3, 0.0f, 4.0f, 0.0f, 0.0f, 13);
                    Object objP2 = b33Var4.P();
                    if (objP2 == zh0Var) {
                        zq5Var = zq5Var2;
                        objP2 = new yh2(zq5Var, (byte) 15);
                        b33Var4.k0(objP2);
                    } else {
                        zq5Var = zq5Var2;
                    }
                    z69.b(strI, rr5.h0(eh9.Z(ll5VarJ0, false, null, null, (f13) objP2, 15), 0.0f, 4.0f, 1), j, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var3, b33Var4, 0, 0, 131064);
                    b33Var = b33Var4;
                    if (((Boolean) zq5Var.getValue()).booleanValue()) {
                        b33Var.b0(1323565502);
                        ll5 ll5VarF02 = rr5.f0(bi1.h(rr5.B(l68.f(il5Var3, 1.0f), hk7.b(10.0f)), ((k76) b33Var.k(rb2Var4)).c, bf3Var), 10.0f);
                        ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var, 0);
                        int iHashCode2 = Long.hashCode(b33Var.U);
                        sb6 sb6VarM2 = b33Var.m();
                        ll5 ll5VarB2 = bi1.B(b33Var, ll5VarF02);
                        ff1.l.getClass();
                        b33Var.e0();
                        if (b33Var.T) {
                            b33Var.l(do3Var);
                        } else {
                            b33Var.n0();
                        }
                        nl8.B(b33Var, ne1Var, ka1VarA2);
                        nl8.B(b33Var, ne1Var2, sb6VarM2);
                        fo0.t(iHashCode2, b33Var, ne1Var4, b33Var);
                        nl8.B(b33Var, ne1Var3, ll5VarB2);
                        s22.e(null, rw.Y(-858640267, new s01(str2, (byte) 8), b33Var), b33Var, 48);
                        String strI2 = un9.i(R.string.imports_copy, b33Var);
                        b89 b89Var4 = ((dh9) b33Var.k(rb2Var3)).f;
                        long j2 = ((k76) b33Var.k(rb2Var4)).h;
                        ll5 ll5VarJ02 = rr5.j0(il5Var3, 0.0f, 6.0f, 0.0f, 0.0f, 13);
                        boolean zI = b33Var.i(context) | b33Var.g(str2);
                        Object objP3 = b33Var.P();
                        if (zI || objP3 == zh0Var) {
                            b2 = 1;
                            objP3 = new ru(context, str2, b2);
                            b33Var.k0(objP3);
                        } else {
                            b2 = 1;
                        }
                        z69.b(strI2, rr5.h0(eh9.Z(ll5VarJ02, false, null, null, (f13) objP3, 15), 0.0f, 4.0f, b2), j2, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var4, b33Var, 0, 0, 131064);
                        b33Var = b33Var;
                        b33Var.q(true);
                        z3 = false;
                        b33Var.q(false);
                    } else {
                        z3 = false;
                        b33Var.b0(1324391001);
                        b33Var.q(false);
                    }
                    b33Var.q(z3);
                }
            } else if (num.intValue() > i4) {
                fo0.C(8.0f, -1134477869, b33Var, b33Var, il5Var);
                b33 b33Var5 = b33Var;
                i4 = i4;
                z69.b(un9.j(R.string.imports_truncated, new Object[]{num, Integer.valueOf(i4)}, b33Var), null, ((k76) b33Var.k(i89.a)).g, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).e, b33Var5, 0, 0, 131066);
                b33Var = b33Var5;
                z2 = false;
                b33Var.q(false);
                if (str2 == null) {
                }
            } else {
                i4 = i4;
                z2 = false;
                b33Var.b0(-1134316421);
                b33Var.q(false);
                if (str2 == null) {
                }
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new w0(on3Var, i, (byte) 15);
        }
    }

    public static void c0(int i, int i2, int[] iArr) {
        int i3 = i2 - 65536;
        int i4 = 0;
        while (true) {
            int i5 = i - 1;
            if (i4 >= i5) {
                iArr[i5] = sd0.k0(i2, iArr[i5]);
                return;
            } else {
                iArr[i4] = sd0.k0(i2, iArr[i4]);
                i2 += sd0.d0(i2 * i3, 16);
                i4++;
            }
        }
    }

    public static final void d(zf2 zf2Var, aj0 aj0Var, ny3 ny3Var, final h13 h13Var, final z46 z46Var, final wp7 wp7Var, lf1 lf1Var, int i) {
        b33 b33Var;
        int i2;
        bq bqVar;
        zq5 zq5Var;
        ny0 ny0Var;
        zh0 zh0Var;
        ge2 ge2Var;
        Collection collectionJ0;
        ek1 ek1Var;
        zq5 zq5Var2;
        v13 v13Var;
        f13 f13Var;
        aj0Var.getClass();
        ny3Var.getClass();
        h13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1830440183);
        int i3 = i | (b33Var2.g(ny3Var) ? 256 : 128) | (b33Var2.i(h13Var) ? 2048 : 1024) | (b33Var2.g(z46Var) ? 16384 : 8192) | (b33Var2.i(wp7Var) ? 131072 : 65536);
        if (b33Var2.S(i3 & 1, (74881 & i3) != 74880)) {
            bq bqVar2 = wp7Var.a;
            boolean zI = b33Var2.i(bqVar2);
            Object objP = b33Var2.P();
            byte b2 = 2;
            zh0 zh0Var2 = kf1.a;
            ek1 ek1Var2 = null;
            if (zI || objP == zh0Var2) {
                objP = new wd3(bqVar2, ek1Var2, b2);
                b33Var2.k0(objP);
            }
            mj7.W(b33Var2, (v13) objP, dj9.a);
            bj1 bj1VarU = yd5.u(bqVar2.e, b33Var2);
            pj8 pj8VarV1 = bqVar2.e.v1(ij1.i, b33Var2, 0);
            zq5 zq5VarN = m52.n(be3.k, b33Var2);
            zq5 zq5VarN2 = m52.n(be3.j, b33Var2);
            cd3 cd3VarD = be3.d();
            ny0 ny0VarC = be3.c();
            final oy0 oy0Var = (oy0) be3.g.getValue();
            List list = (List) zq5VarN.getValue();
            boolean zBooleanValue = ((Boolean) pj8VarV1.getValue()).booleanValue();
            c86 c86Var = be3.i;
            boolean zH = b33Var2.h(zBooleanValue) | b33Var2.g(cd3VarD) | b33Var2.g(list) | b33Var2.g(bj1VarU) | b33Var2.f(c86Var.h()) | b33Var2.g(ny0VarC) | b33Var2.g(oy0Var);
            Object objP2 = b33Var2.P();
            ge2 ge2Var2 = ge2.X;
            if (zH || objP2 == zh0Var2) {
                if (ny0VarC == null) {
                    List list2 = (List) zq5VarN.getValue();
                    boolean zBooleanValue2 = ((Boolean) pj8VarV1.getValue()).booleanValue();
                    long jH = c86Var.h();
                    cd3VarD.getClass();
                    List list3 = cd3VarD.h;
                    zq5Var = zq5VarN2;
                    List list4 = cd3VarD.a;
                    bqVar = bqVar2;
                    List list5 = cd3VarD.c;
                    list2.getClass();
                    bj1VarU.getClass();
                    ArrayList arrayList = new ArrayList();
                    ny0Var = ny0VarC;
                    i2 = i3;
                    d2a d2aVar = new d2a((int) jH, (int) (jH >> 32));
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Iterator it = list2.iterator(); it.hasNext(); it = it) {
                        nd6 nd6Var = (nd6) it.next();
                        linkedHashMap.putIfAbsent(q42.H(m52.J(nd6Var).b), m52.J(nd6Var));
                    }
                    ArrayList arrayListB1 = i81.b1(list5, list4);
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        n81.v0(arrayList2, ((l5a) it2.next()).b.b);
                    }
                    Iterator it3 = bj1VarU.a(i81.b1(arrayListB1, arrayList2)).iterator();
                    while (it3.hasNext()) {
                        sp5 sp5Var = (sp5) it3.next();
                        Iterator it4 = it3;
                        if (linkedHashMap.size() >= 27) {
                            break;
                        }
                        linkedHashMap.putIfAbsent(q42.H(sp5Var), new c22(q42.H(sp5Var), sp5Var, false, null));
                        it3 = it4;
                        ge2Var2 = ge2Var2;
                        zh0Var2 = zh0Var2;
                        b33Var2 = b33Var2;
                    }
                    b33Var = b33Var2;
                    zh0Var = zh0Var2;
                    ge2Var = ge2Var2;
                    if (!linkedHashMap.isEmpty()) {
                        ss7 ss7Var = ss7.X;
                        Double dValueOf = Double.valueOf(m52.k(zBooleanValue2, d2aVar, ss7Var, 1, 0));
                        Collection collectionValues = linkedHashMap.values();
                        collectionValues.getClass();
                        arrayList.add(new g76(dValueOf, new rs7("dial", ss7Var, null, null, i81.m1(collectionValues, 27), null, null, null, null, false, null, 4076)));
                    }
                    List listA = bj1VarU.a(list4);
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : listA) {
                        oc9 oc9Var = (oc9) obj;
                        if (!bj1VarU.b || !oc9Var.h) {
                            arrayList3.add(obj);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        ss7 ss7Var2 = ss7.Y;
                        arrayList.add(new g76(Double.valueOf(m52.k(zBooleanValue2, d2aVar, ss7Var2, 1, 0)), new rs7("quick", ss7Var2, null, arrayList3, null, null, null, null, null, false, null, 4084)));
                    }
                    List list6 = cd3VarD.d;
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj2 : list6) {
                        if (bj1VarU.b(((kz2) obj2).a)) {
                            arrayList4.add(obj2);
                        }
                    }
                    if (!arrayList4.isEmpty()) {
                        ss7 ss7Var3 = ss7.h0;
                        arrayList.add(new g76(Double.valueOf(m52.k(zBooleanValue2, d2aVar, ss7Var3, 1, 0)), new rs7("fresh", ss7Var3, null, null, null, arrayList4, null, null, null, false, null, 4060)));
                    }
                    List listA2 = bj1VarU.a(list5);
                    if (!listA2.isEmpty()) {
                        ss7 ss7Var4 = ss7.i0;
                        arrayList.add(new g76(Double.valueOf(m52.k(zBooleanValue2, d2aVar, ss7Var4, 2, 0)), new rs7("keep", ss7Var4, listA2, null, null, null, null, null, null, listA2.size() >= 3, null, 3576)));
                    }
                    List listA3 = bj1VarU.a(cd3VarD.f);
                    if (!listA3.isEmpty()) {
                        ss7 ss7Var5 = ss7.j0;
                        arrayList.add(new g76(Double.valueOf(m52.k(zBooleanValue2, d2aVar, ss7Var5, 2, 0)), new rs7("mixes", ss7Var5, listA3, null, null, null, null, null, null, false, null, 4088)));
                    }
                    List listA4 = bj1VarU.a(cd3VarD.b);
                    if (!listA4.isEmpty()) {
                        ss7 ss7Var6 = ss7.k0;
                        arrayList.add(new g76(Double.valueOf(m52.k(zBooleanValue2, d2aVar, ss7Var6, 2, 0)), new rs7("forgotten", ss7Var6, null, listA4, null, null, null, null, null, false, null, 4084)));
                    }
                    if (!cd3VarD.e.isEmpty()) {
                        ss7 ss7Var7 = ss7.Z;
                        arrayList.add(new g76(Double.valueOf(m52.k(zBooleanValue2, d2aVar, ss7Var7, 2, 0)), new rs7("community", ss7Var7, null, null, null, null, cd3VarD.e, null, null, false, null, 4028)));
                    }
                    int i4 = 0;
                    for (Object obj3 : cd3VarD.g) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            r55.l0();
                            throw null;
                        }
                        hm5 hm5Var = (hm5) obj3;
                        List listA5 = bj1VarU.a(hm5Var.c);
                        if (!listA5.isEmpty()) {
                            ss7 ss7Var8 = ss7.l0;
                            arrayList.add(new g76(Double.valueOf(m52.k(zBooleanValue2, d2aVar, ss7Var8, 3, i4)), new rs7("more:".concat(hm5Var.a), ss7Var8, listA5, null, null, null, null, null, null, false, hm5Var.b, 2040)));
                        }
                        i4 = i5;
                    }
                    ArrayList arrayListZ = m52.Z(list3, bj1VarU);
                    ArrayList arrayList5 = new ArrayList(j81.r0(arrayListZ, 10));
                    int size = arrayListZ.size();
                    int i6 = 0;
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj4 = arrayListZ.get(i7);
                        i7++;
                        int i8 = i6 + 1;
                        if (i6 < 0) {
                            r55.l0();
                            throw null;
                        }
                        rs7 rs7Var = (rs7) obj4;
                        arrayList5.add(new g76(Double.valueOf(m52.k(zBooleanValue2, d2aVar, rs7Var.b, 3, i6)), rs7Var));
                        i6 = i8;
                    }
                    n81.v0(arrayList, arrayList5);
                    if (!cd3VarD.i.isEmpty()) {
                        ss7 ss7Var9 = ss7.o0;
                        arrayList.add(new g76(Double.valueOf(m52.k(zBooleanValue2, d2aVar, ss7Var9, 3, 0)), new rs7("moods", ss7Var9, null, null, null, null, null, cd3VarD.i, null, false, null, 3964)));
                    }
                    List listK1 = i81.k1(arrayList, new d12((byte) 4));
                    ArrayList arrayList6 = new ArrayList(j81.r0(listK1, 10));
                    Iterator it5 = listK1.iterator();
                    while (it5.hasNext()) {
                        arrayList6.add((rs7) ((g76) it5.next()).Y);
                    }
                    objP2 = arrayList6;
                } else {
                    b33Var = b33Var2;
                    i2 = i3;
                    bqVar = bqVar2;
                    zq5Var = zq5VarN2;
                    ny0Var = ny0VarC;
                    zh0Var = zh0Var2;
                    ge2Var = ge2Var2;
                    xm6 xm6Var = oy0Var != null ? oy0Var.f : null;
                    if (xm6Var == null) {
                        collectionJ0 = ge2Var;
                    } else {
                        List list7 = xm6Var.a;
                        List list8 = !list7.isEmpty() ? list7 : null;
                        rs7 rs7Var2 = list8 != null ? new rs7("shows", ss7.p0, list8, null, null, null, null, null, null, false, null, 4088) : null;
                        ArrayList arrayList7 = xm6Var.b;
                        ArrayList arrayList8 = !arrayList7.isEmpty() ? arrayList7 : null;
                        rs7 rs7Var3 = arrayList8 != null ? new rs7("later", ss7.q0, arrayList8, arrayList8, null, null, null, null, null, false, null, 4080) : null;
                        List list9 = xm6Var.c;
                        List list10 = (list9.isEmpty() || !list7.isEmpty()) ? null : list9;
                        collectionJ0 = rt.J0(new rs7[]{rs7Var2, rs7Var3, list10 != null ? new rs7("channels", ss7.r0, list10, null, null, null, null, null, null, false, null, 4088) : null});
                    }
                    List list11 = oy0Var != null ? oy0Var.d : null;
                    if (list11 == null) {
                        list11 = ge2Var;
                    }
                    objP2 = i81.b1(collectionJ0, m52.Z(list11, bj1VarU));
                }
                b33Var2 = b33Var;
                b33Var2.k0(objP2);
            } else {
                i2 = i3;
                bqVar = bqVar2;
                zq5Var = zq5VarN2;
                ny0Var = ny0VarC;
                zh0Var = zh0Var2;
                ge2Var = ge2Var2;
            }
            final List list12 = (List) objP2;
            Object objP3 = b33Var2.P();
            zh0 zh0Var3 = zh0Var;
            if (objP3 == zh0Var3) {
                List listA6 = eo2.a();
                ArrayList arrayList9 = new ArrayList();
                Iterator it6 = listA6.iterator();
                while (it6.hasNext()) {
                    ((qn2) it6.next()).getClass();
                    n81.v0(arrayList9, ge2Var);
                }
                b33Var2.k0(arrayList9);
                objP3 = arrayList9;
            }
            final List list13 = (List) objP3;
            final wb4 wb4VarA = yb4.a(0, 3, b33Var2);
            Object objP4 = b33Var2.P();
            if (objP4 == zh0Var3) {
                objP4 = o98.b(new yv(wb4VarA, (byte) 5));
                b33Var2.k0(objP4);
            }
            pj8 pj8Var = (pj8) objP4;
            Boolean bool = (Boolean) pj8Var.getValue();
            bool.getClass();
            Integer numValueOf = Integer.valueOf(list12.size());
            final bq bqVar3 = bqVar;
            boolean zI2 = b33Var2.i(bqVar3);
            Object objP5 = b33Var2.P();
            if (zI2 || objP5 == zh0Var3) {
                ek1Var = null;
                objP5 = new c7((Object) bqVar3, pj8Var, ek1Var, (byte) 17);
                b33Var2.k0(objP5);
            } else {
                ek1Var = null;
            }
            mj7.X(bool, numValueOf, (v13) objP5, b33Var2);
            final zq5 zq5VarK = gf8.K(wb4VarA, b33Var2, 0);
            Object objP6 = b33Var2.P();
            if (objP6 == zh0Var3) {
                objP6 = n62.N(ek1Var);
                b33Var2.k0(objP6);
            }
            zq5 zq5Var3 = (zq5) objP6;
            boolean z = ((i2 & 458752) == 131072 || b33Var2.g(wp7Var)) | ((i2 & 896) == 256);
            Object objP7 = b33Var2.P();
            if (z || objP7 == zh0Var3) {
                objP7 = new ny3(new cy1(wp7Var, ny3Var, (byte) 13), ny3Var.b, ny3Var.c, ny3Var.d);
                b33Var2.k0(objP7);
            }
            final ny3 ny3Var2 = (ny3) objP7;
            Object objP8 = b33Var2.P();
            if (objP8 == zh0Var3) {
                objP8 = new oh(zq5Var3, (byte) 2);
                b33Var2.k0(objP8);
            }
            v13 v13Var2 = (v13) objP8;
            final r02 r02Var = (r02) b33Var2.k(jg1.i);
            final float fD0 = r02Var.D0(56.0f);
            final float fD02 = r02Var.D0(6.0f);
            Object objP9 = b33Var2.P();
            if (objP9 == zh0Var3) {
                objP9 = mj7.s0(b33Var2);
                b33Var2.k0(objP9);
            }
            boolean zG = b33Var2.g(wb4VarA);
            Object objP10 = b33Var2.P();
            if (zG || objP10 == zh0Var3) {
                zq5Var2 = zq5Var3;
                v13Var = v13Var2;
                objP10 = new al0(wb4VarA, null, (byte) 2);
                b33Var2.k0(objP10);
            } else {
                zq5Var2 = zq5Var3;
                v13Var = v13Var2;
            }
            cu5.a(0, (h13) objP10, b33Var2, 6);
            boolean z2 = ny0Var != null;
            boolean zI3 = b33Var2.i(bqVar3);
            Object objP11 = b33Var2.P();
            if (zI3 || objP11 == zh0Var3) {
                objP11 = new p8(bqVar3, (byte) 6);
                b33Var2.k0(objP11);
            }
            sd0.a(z2, (f13) objP11, b33Var2, 0, 0);
            final ny0 ny0Var2 = ny0Var;
            boolean zI4 = b33Var2.i(ny0Var2) | b33Var2.g(wb4VarA) | b33Var2.d(fD02) | b33Var2.d(fD0);
            Object objP12 = b33Var2.P();
            if (zI4 || objP12 == zh0Var3) {
                objP12 = new f13() { // from class: oe3
                    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
                    @Override // defpackage.f13
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object a() {
                        float fQ;
                        if (ny0Var2 == null) {
                            fQ = wb4VarA.h() > 0 ? 1.0f : sp8.q(r0.i() - fD02, fD0);
                        }
                        return Float.valueOf(fQ);
                    }
                };
                b33Var2.k0(objP12);
            }
            f13 f13Var2 = (f13) objP12;
            final q64 q64VarT = sp8.t(b33Var2);
            final float fY = sp8.y(b33Var2);
            Object objP13 = b33Var2.P();
            if (objP13 == zh0Var3) {
                objP13 = fo0.i(0, b33Var2);
            }
            final b86 b86Var = (b86) objP13;
            int iH = ((Configuration) b33Var2.k(ch.a)).screenWidthDp;
            boolean zE = b33Var2.e(b86Var.h()) | b33Var2.e(iH);
            Object objP14 = b33Var2.P();
            if (zE || objP14 == zh0Var3) {
                if (b86Var.h() > 0) {
                    iH = b86Var.h();
                }
                float fMax = Math.max(iH, 280.0f);
                float fV = eh9.V(fMax, 150.0f, 2);
                float f = fMax - 20.0f;
                f13Var = f13Var2;
                float fA = v62.A(f / 1.62f, 176.0f, 264.0f);
                float fMin = Math.min((f - 12.0f) - 40.0f, 380.0f);
                float f2 = fMax - 40.0f;
                int iMax = Math.max(3, (int) Math.floor(f2 / 160.0f));
                objP14 = new ce3(fMax, fV, (2.0f * fV) + 12.0f, fA, fMin, fMin * 1.25f, eh9.V(fMax, 340.0f, 1), eh9.V(fMax, 150.0f, 2), iMax, iMax >= 6 ? 1 : iMax >= 4 ? 2 : 3, (f2 - ((iMax - 1) * 12.0f)) / iMax);
                b33Var2.k0(objP14);
            } else {
                f13Var = f13Var2;
            }
            final ce3 ce3Var = (ce3) objP14;
            final zq5 zq5Var4 = zq5Var;
            final zq5 zq5Var5 = zq5Var2;
            final v13 v13Var3 = v13Var;
            final f13 f13Var3 = f13Var;
            bl7.a(bqVar3, wp7Var.b, rw.Y(82355456, new v13() { // from class: pe3
                @Override // defpackage.v13
                public final Object l(Object obj5, Object obj6) {
                    lf1 lf1Var2 = (lf1) obj5;
                    int iIntValue = ((Integer) obj6).intValue();
                    byte b3 = 0;
                    b33 b33Var3 = (b33) lf1Var2;
                    if (b33Var3.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                        mp2 mp2Var = l68.c;
                        Object obj7 = r02Var;
                        boolean zG2 = b33Var3.g(obj7);
                        Object objP15 = b33Var3.P();
                        Object obj8 = kf1.a;
                        if (zG2 || objP15 == obj8) {
                            objP15 = new jr2(obj7, b86Var, (byte) 17);
                            b33Var3.k0(objP15);
                        }
                        ll5 ll5VarF0 = tt3.F0(mp2Var, (h13) objP15);
                        b85 b85VarC = de0.c(t.j0, false);
                        int iHashCode = Long.hashCode(b33Var3.U);
                        sb6 sb6VarM = b33Var3.m();
                        ll5 ll5VarB = bi1.B(b33Var3, ll5VarF0);
                        ff1.l.getClass();
                        b33Var3.e0();
                        if (b33Var3.T) {
                            b33Var3.l(p74.W0);
                        } else {
                            b33Var3.n0();
                        }
                        nl8.B(b33Var3, t.O0, b85VarC);
                        nl8.B(b33Var3, t.N0, sb6VarM);
                        nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
                        nl8.y(b33Var3);
                        nl8.B(b33Var3, t.M0, ll5VarB);
                        b17 b17VarQ = k02.Q(b33Var3);
                        boolean zBooleanValue3 = ((Boolean) be3.c.getValue()).booleanValue();
                        final bq bqVar4 = bqVar3;
                        boolean zI5 = b33Var3.i(bqVar4);
                        Object objP16 = b33Var3.P();
                        if (zI5 || objP16 == obj8) {
                            objP16 = new p8(bqVar4, (byte) 7);
                            b33Var3.k0(objP16);
                        }
                        f13 f13Var4 = (f13) objP16;
                        final float f3 = fY;
                        ce1 ce1VarY = rw.Y(-1712688191, new re3(b17VarQ, f3, b3), b33Var3);
                        final q64 q64Var = q64VarT;
                        final z46 z46Var2 = z46Var;
                        final wb4 wb4Var = wb4VarA;
                        final ny0 ny0Var3 = ny0Var2;
                        final f13 f13Var5 = f13Var3;
                        final pj8 pj8Var2 = zq5Var4;
                        final wp7 wp7Var2 = wp7Var;
                        final List list14 = list13;
                        final List list15 = list12;
                        final ce3 ce3Var2 = ce3Var;
                        final ny3 ny3Var3 = ny3Var2;
                        final h13 h13Var2 = h13Var;
                        final oy0 oy0Var2 = oy0Var;
                        final v13 v13Var4 = v13Var3;
                        k02.g(zBooleanValue3, f13Var4, mp2Var, b17VarQ, null, ce1VarY, false, 0.0f, rw.Y(-1970392866, new x13() { // from class: ee3
                            @Override // defpackage.x13
                            public final Object d(Object obj9, Object obj10, Object obj11) {
                                lf1 lf1Var3 = (lf1) obj10;
                                int iIntValue2 = ((Integer) obj11).intValue();
                                ((oe0) obj9).getClass();
                                b33 b33Var4 = (b33) lf1Var3;
                                if (b33Var4.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    mp2 mp2Var2 = l68.c;
                                    q64 q64Var2 = q64Var;
                                    ll5 ll5VarG = il5.b;
                                    if (q64Var2 != null) {
                                        ll5VarG = yd5.G(ll5VarG, q64Var2);
                                    }
                                    ll5 ll5VarC = mp2Var2.c(ll5VarG);
                                    b85 b85VarC2 = de0.c(t.j0, false);
                                    int iHashCode2 = Long.hashCode(b33Var4.U);
                                    sb6 sb6VarM2 = b33Var4.m();
                                    ll5 ll5VarB2 = bi1.B(b33Var4, ll5VarC);
                                    ff1.l.getClass();
                                    b33Var4.e0();
                                    if (b33Var4.T) {
                                        b33Var4.l(p74.W0);
                                    } else {
                                        b33Var4.n0();
                                    }
                                    nl8.B(b33Var4, t.O0, b85VarC2);
                                    nl8.B(b33Var4, t.N0, sb6VarM2);
                                    nl8.B(b33Var4, t.P0, Integer.valueOf(iHashCode2));
                                    nl8.y(b33Var4);
                                    nl8.B(b33Var4, t.M0, ll5VarB2);
                                    z46 z46VarJ = rr5.j(0.0f, f3, 0.0f, z46Var2.d, 5);
                                    ny0 ny0Var4 = ny0Var3;
                                    boolean zI6 = b33Var4.i(ny0Var4);
                                    f13 f13Var6 = f13Var5;
                                    boolean zG3 = zI6 | b33Var4.g(f13Var6);
                                    pj8 pj8Var3 = pj8Var2;
                                    boolean zG4 = zG3 | b33Var4.g(pj8Var3);
                                    wp7 wp7Var3 = wp7Var2;
                                    boolean zI7 = zG4 | b33Var4.i(wp7Var3);
                                    bq bqVar5 = bqVar4;
                                    boolean zI8 = zI7 | b33Var4.i(bqVar5);
                                    List list16 = list14;
                                    boolean zI9 = zI8 | b33Var4.i(list16);
                                    List list17 = list15;
                                    boolean zI10 = zI9 | b33Var4.i(list17);
                                    ce3 ce3Var3 = ce3Var2;
                                    boolean zG5 = zI10 | b33Var4.g(ce3Var3);
                                    ny3 ny3Var4 = ny3Var3;
                                    boolean zI11 = zG5 | b33Var4.i(ny3Var4);
                                    h13 h13Var3 = h13Var2;
                                    boolean zG6 = zI11 | b33Var4.g(h13Var3);
                                    oy0 oy0Var3 = oy0Var2;
                                    boolean zG7 = zG6 | b33Var4.g(oy0Var3);
                                    Object objP17 = b33Var4.P();
                                    if (zG7 || objP17 == kf1.a) {
                                        ge3 ge3Var = new ge3(ny0Var4, list16, list17, oy0Var3, f13Var6, wp7Var3, pj8Var3, bqVar5, ce3Var3, ny3Var4, h13Var3, v13Var4);
                                        b33Var4.k0(ge3Var);
                                        objP17 = ge3Var;
                                    }
                                    e32.b(mp2Var2, wb4Var, z46VarJ, false, null, null, null, false, null, (h13) objP17, b33Var4, 6, 504);
                                    b33Var4.q(true);
                                } else {
                                    b33Var4.V();
                                }
                                return dj9.a;
                            }
                        }, b33Var3), b33Var3, 100860288, 208);
                        String strI = un9.i(R.string.tab_home, b33Var3);
                        boolean zG3 = b33Var3.g(wb4Var);
                        Object objP17 = b33Var3.P();
                        if (zG3 || objP17 == obj8) {
                            objP17 = new yv(wb4Var, (byte) 6);
                            b33Var3.k0(objP17);
                        }
                        sp8.f(strI, f13Var5, (f13) objP17, q64Var, b33Var3, 6);
                        boolean zI6 = b33Var3.i(list15);
                        Object obj9 = zq5VarK;
                        boolean zG4 = zI6 | b33Var3.g(obj9);
                        Object objP18 = b33Var3.P();
                        if (zG4 || objP18 == obj8) {
                            objP18 = new by1(list15, obj9, (byte) 19);
                            b33Var3.k0(objP18);
                        }
                        gf8.i((f13) objP18, z46Var2.d, null, rw.Y(1754288310, new fe3((byte) 0, wp7Var2, list15), b33Var3), b33Var3, 24582);
                        zq5 zq5Var6 = zq5Var5;
                        g76 g76Var = (g76) zq5Var6.getValue();
                        if (g76Var == null) {
                            b33Var3.b0(964063920);
                        } else {
                            b33Var3.b0(964063921);
                            oc9 oc9Var2 = (oc9) g76Var.X;
                            qc7 qc7Var = (qc7) g76Var.Y;
                            boolean zI7 = b33Var3.i(ny3Var3) | b33Var3.i(oc9Var2);
                            Object objP19 = b33Var3.P();
                            if (zI7 || objP19 == obj8) {
                                objP19 = new by1(ny3Var3, oc9Var2, (byte) 20);
                                b33Var3.k0(objP19);
                            }
                            f13 f13Var6 = (f13) objP19;
                            Object objP20 = b33Var3.P();
                            if (objP20 == obj8) {
                                objP20 = new yh2(zq5Var6, (byte) 14);
                                b33Var3.k0(objP20);
                            }
                            f72.q(wp7Var2, oc9Var2, qc7Var, false, f13Var6, (f13) objP20, b33Var3, 196616);
                        }
                        b33Var3.q(false);
                        b33Var3.q(true);
                    } else {
                        b33Var3.V();
                    }
                    return dj9.a;
                }
            }, b33Var2), b33Var2, 456);
        } else {
            b33Var2.V();
        }
        zb7 zb7VarU = b33Var2.u();
        if (zb7VarU != null) {
            zb7VarU.d = new qe3(zf2Var, aj0Var, ny3Var, h13Var, z46Var, wp7Var, i, (byte) 0);
        }
    }

    public static boolean d0(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null && bArr.length >= bArr2.length) {
            for (int i = 0; i < bArr2.length; i++) {
                if (bArr[i] == bArr2[i]) {
                }
            }
            return true;
        }
        return false;
    }

    public static final void e(ce3 ce3Var, lf1 lf1Var, int i) {
        ce3 ce3Var2;
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1074481540);
        int i2 = (b33Var2.g(ce3Var) ? 4 : 2) | i;
        if (b33Var2.S(i2 & 1, (i2 & 3) != 2)) {
            long J = gf8.J(b33Var2);
            boolean z = ((ez4) b33Var2.k(i89.c)).a;
            fk7 fk7VarB = hk7.b(z ? 8.0f : 0.0f);
            fk7 fk7Var = te3.a;
            fk7 fk7Var2 = z ? te3.a : te3.b;
            il5 il5Var = il5.b;
            ll5 ll5VarH = bi1.h(rr5.B(l68.n(rr5.j0(il5Var, 20.0f, 28.0f, 0.0f, 12.0f, 4), 180.0f, 28.0f), fk7VarB), J, oz.z);
            lb0 lb0Var = t.v0;
            lb0Var.equals(t.w0);
            lb0Var.equals(lb0Var);
            ce3Var2 = ce3Var;
            b33Var = b33Var2;
            gf8.y(l68.f(il5Var, 1.0f), false, rw.Y(1252222255, new le3(ll5VarH, rr5.j0(new l1a(d32.Y, true, new gk5(lb0Var, (byte) 29), lb0Var), 20.0f, 0.0f, 0.0f, 0.0f, 14), ce3Var, fk7Var2, J), b33Var2), b33Var, 390, 2);
        } else {
            ce3Var2 = ce3Var;
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new w0(ce3Var2, i, (byte) 14);
        }
    }

    public static long e0(it6 it6Var, dm8 dm8Var) {
        String str;
        it6Var.getClass();
        dm8Var.getClass();
        sw8 sw8Var = au1.a;
        Bitmap bitmap = null;
        if (dm8Var.b == fm8.h0 && (str = dm8Var.c) != null) {
            bitmap = (Bitmap) it6Var.S.get(str);
        }
        float fFloatValue = ((Number) au1.c(dm8Var, bitmap).X).floatValue();
        return (Float.floatToRawIntBits(((Number) r4.Y).floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue) << 32);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0351 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(qn3 qn3Var, l0 l0Var, f13 f13Var, lf1 lf1Var, int i) {
        l0 l0Var2;
        b33 b33Var;
        rj4 rj4Var;
        im1 im1Var;
        zq5 zq5Var;
        String str;
        zq5 zq5Var2;
        Object obj;
        zq5 zq5Var3;
        boolean z;
        qn3 qn3Var2;
        qn3 qn3Var3;
        f13 f13Var2;
        boolean z2;
        List listZ;
        ArrayList arrayList;
        Iterator it;
        int i2;
        int i3;
        int i4;
        zq5 zq5Var4;
        im1 im1Var2;
        boolean z3;
        String str2;
        boolean z4;
        String str3;
        g76 g76Var;
        h23 h23Var;
        qn3Var.getClass();
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-2036676664);
        int i5 = i | (b33Var2.e(qn3Var.ordinal()) ? 4 : 2) | (b33Var2.i(l0Var) ? 32 : 16) | (b33Var2.i(f13Var) ? 256 : 128);
        if (b33Var2.S(i5 & 1, (i5 & 147) != 146)) {
            Context context = (Context) b33Var2.k(ch.b);
            bq bqVarD = y76.D(context);
            Object objP = b33Var2.P();
            Object obj2 = kf1.a;
            if (objP == obj2) {
                objP = new rj4(bqVarD);
                b33Var2.k0(objP);
            }
            rj4 rj4Var2 = (rj4) objP;
            Object objP2 = b33Var2.P();
            if (objP2 == obj2) {
                objP2 = mj7.s0(b33Var2);
                b33Var2.k0(objP2);
            }
            im1 im1Var3 = (im1) objP2;
            Object[] objArr = new Object[0];
            Object objP3 = b33Var2.P();
            if (objP3 == obj2) {
                objP3 = new dh2((byte) 26);
                b33Var2.k0(objP3);
            }
            zq5 zq5Var5 = (zq5) f72.T(objArr, (f13) objP3, b33Var2, 48);
            Object objP4 = b33Var2.P();
            vi8 vi8Var = vi8.a;
            if (objP4 == obj2) {
                objP4 = n62.N(vi8Var);
                b33Var2.k0(objP4);
            }
            zq5 zq5Var6 = (zq5) objP4;
            Object objP5 = b33Var2.P();
            if (objP5 == obj2) {
                objP5 = n62.N(null);
                b33Var2.k0(objP5);
            }
            zq5 zq5Var7 = (zq5) objP5;
            Object objP6 = b33Var2.P();
            if (objP6 == obj2) {
                objP6 = n62.N(null);
                b33Var2.k0(objP6);
            }
            zq5 zq5Var8 = (zq5) objP6;
            boolean z5 = ((wi8) zq5Var6.getValue()) instanceof ti8;
            qn3 qn3Var4 = qn3.SPOTIFY;
            String strI = un9.i(qn3Var == qn3Var4 ? R.string.imports_name_spotify : R.string.imports_name_apple, b33Var2);
            Object obj3 = (wi8) zq5Var6.getValue();
            if (tt3.o0(obj3, vi8Var)) {
                b33Var2.b0(1258910618);
                String strI2 = un9.i(R.string.imports_cancel, b33Var2);
                boolean zH = b33Var2.h(z5) | b33Var2.i(context) | ((i5 & 896) == 256);
                Object objP7 = b33Var2.P();
                if (zH || objP7 == obj2) {
                    zq5Var4 = zq5Var8;
                    im1Var2 = im1Var3;
                    z3 = z5;
                    str2 = strI;
                    Object xm3Var = new xm3(z3, context, f13Var, zq5Var4, zq5Var6, (byte) 0);
                    context = context;
                    zq5Var2 = zq5Var6;
                    b33Var2.k0(xm3Var);
                    objP7 = xm3Var;
                } else {
                    zq5Var4 = zq5Var8;
                    zq5Var2 = zq5Var6;
                    im1Var2 = im1Var3;
                    z3 = z5;
                    str2 = strI;
                }
                g76 g76Var2 = new g76(strI2, (h23) objP7);
                String strI3 = un9.i(R.string.imports_import, b33Var2);
                if (rp8.e0((String) zq5Var5.getValue())) {
                    rj4Var = rj4Var2;
                    im1Var = im1Var2;
                    obj = obj2;
                    zq5Var3 = zq5Var5;
                    str = str2;
                    qn3Var2 = qn3Var4;
                    z4 = false;
                    str3 = strI3;
                    g76Var = g76Var2;
                    z = z3;
                    zq5Var = zq5Var4;
                    qn3Var3 = qn3Var;
                    b33Var2.b0(371657973);
                    b33Var2.q(false);
                    h23Var = null;
                } else {
                    b33Var2.b0(371645171);
                    rj4Var = rj4Var2;
                    boolean zG = ((i5 & 14) == 4) | b33Var2.g(zq5Var5) | b33Var2.h(z3) | b33Var2.i(rj4Var2) | b33Var2.i(im1Var2) | b33Var2.g(str2) | b33Var2.i(context);
                    Object objP8 = b33Var2.P();
                    if (zG || objP8 == obj2) {
                        zq5 zq5Var9 = zq5Var2;
                        obj = obj2;
                        String str4 = str2;
                        qn3Var2 = qn3Var4;
                        str3 = strI3;
                        im1 im1Var4 = im1Var2;
                        boolean z6 = z3;
                        g76Var = g76Var2;
                        Object ym3Var = new ym3(im1Var4, qn3Var, rj4Var, zq5Var5, zq5Var7, zq5Var9, zq5Var4, context, str4, z6);
                        zq5Var2 = zq5Var9;
                        str = str4;
                        z = z6;
                        im1Var = im1Var4;
                        zq5Var3 = zq5Var5;
                        zq5Var = zq5Var4;
                        qn3Var3 = qn3Var;
                        b33Var2.k0(ym3Var);
                        objP8 = ym3Var;
                    } else {
                        im1Var = im1Var2;
                        obj = obj2;
                        zq5Var3 = zq5Var5;
                        str = str2;
                        qn3Var2 = qn3Var4;
                        str3 = strI3;
                        g76Var = g76Var2;
                        z = z3;
                        zq5Var = zq5Var4;
                        qn3Var3 = qn3Var;
                    }
                    h23Var = (h23) objP8;
                    z4 = false;
                    b33Var2.q(false);
                }
                listZ = r55.Z(g76Var, new g76(str3, h23Var));
                b33Var2.q(z4);
                l0Var2 = l0Var;
                f13Var2 = f13Var;
            } else {
                rj4Var = rj4Var2;
                im1Var = im1Var3;
                zq5Var = zq5Var8;
                str = strI;
                zq5Var2 = zq5Var6;
                obj = obj2;
                zq5Var3 = zq5Var5;
                z = z5;
                qn3Var2 = qn3Var4;
                qn3Var3 = qn3Var;
                if (obj3 instanceof ti8) {
                    b33Var2.b0(1258916163);
                    String strI4 = un9.i(R.string.imports_cancel, b33Var2);
                    boolean zH2 = b33Var2.h(z) | b33Var2.i(context) | ((i5 & 896) == 256);
                    Object objP9 = b33Var2.P();
                    if (zH2 || objP9 == obj) {
                        Object xm3Var2 = new xm3(z, context, f13Var, zq5Var, zq5Var2, (byte) 1);
                        f13Var2 = f13Var;
                        z = z;
                        b33Var2.k0(xm3Var2);
                        objP9 = xm3Var2;
                    } else {
                        f13Var2 = f13Var;
                    }
                    listZ = r55.Y(new g76(strI4, (h23) objP9));
                    b33Var2.q(false);
                    l0Var2 = l0Var;
                } else {
                    f13Var2 = f13Var;
                    if (!(obj3 instanceof ui8)) {
                        throw yf9.c(b33Var2, 1258909522, false);
                    }
                    b33Var2.b0(1258919773);
                    g76 g76Var3 = new g76(un9.i(R.string.imports_close, b33Var2), f13Var2);
                    String strI5 = un9.i(R.string.imports_open_playlist, b33Var2);
                    z2 = z;
                    boolean zI = ((i5 & 112) == 32) | ((i5 & 896) == 256) | b33Var2.i(obj3);
                    Object objP10 = b33Var2.P();
                    if (zI || objP10 == obj) {
                        l0Var2 = l0Var;
                        objP10 = new eb((Object) f13Var2, (Object) l0Var2, obj3, (byte) 25);
                        b33Var2.k0(objP10);
                    } else {
                        l0Var2 = l0Var;
                    }
                    listZ = r55.Z(g76Var3, new g76(strI5, (f13) objP10));
                    b33Var2.q(false);
                    String strI6 = un9.i(qn3Var3 != qn3Var2 ? R.string.imports_from_spotify : R.string.imports_from_apple, b33Var2);
                    b33Var2.b0(1258936228);
                    arrayList = new ArrayList(j81.r0(listZ, 10));
                    it = listZ.iterator();
                    i2 = 0;
                    while (true) {
                        i3 = i5;
                        if (it.hasNext()) {
                            b33Var2.q(false);
                            e86 e86Var = di3.a;
                            b33Var = b33Var2;
                            n62.j(strI6, null, arrayList, f13Var2, wl1.f(null, "link"), !z2, false, rw.Y(1919916597, new qc(im1Var, qn3Var3, rj4Var, zq5Var3, zq5Var2, zq5Var7, zq5Var, context, str, z2), b33Var2), b33Var, ((i3 << 3) & 7168) | 14155824, 0);
                            break;
                        }
                        Object next = it.next();
                        i4 = i2 + 1;
                        if (i2 < 0) {
                            r55.l0();
                            throw null;
                        }
                        g76 g76Var4 = (g76) next;
                        String str5 = (String) g76Var4.X;
                        f13 f13Var3 = (f13) g76Var4.Y;
                        boolean z7 = i2 == 1;
                        boolean z8 = i2 == 0 && listZ.size() > 1;
                        boolean z9 = f13Var3 != null;
                        boolean zG2 = b33Var2.g(f13Var3);
                        Object objP11 = b33Var2.P();
                        if (zG2 || objP11 == obj) {
                            objP11 = new u50(f13Var3, (byte) 3);
                            b33Var2.k0(objP11);
                        }
                        arrayList.add(new oo6(str5, z7, z8, z9, (f13) objP11, 4));
                        i5 = i3;
                        i2 = i4;
                    }
                }
            }
            z2 = z;
            String strI62 = un9.i(qn3Var3 != qn3Var2 ? R.string.imports_from_spotify : R.string.imports_from_apple, b33Var2);
            b33Var2.b0(1258936228);
            arrayList = new ArrayList(j81.r0(listZ, 10));
            it = listZ.iterator();
            i2 = 0;
            while (true) {
                i3 = i5;
                if (it.hasNext()) {
                }
                arrayList.add(new oo6(str5, z7, z8, z9, (f13) objP11, 4));
                i5 = i3;
                i2 = i4;
            }
        } else {
            l0Var2 = l0Var;
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new t4((byte) 18, i, (Object) qn3Var, (Object) l0Var2, (Object) f13Var);
        }
    }

    public static long f0(it6 it6Var, w69 w69Var) {
        it6Var.getClass();
        w69Var.getClass();
        sw8 sw8Var = au1.a;
        zt1 zt1VarB = au1.b(w69Var, it6Var.K.a);
        float f = zt1VarB.f;
        float f2 = zt1VarB.g;
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final void g(f13 f13Var, zq5 zq5Var, zq5 zq5Var2, Context context, boolean z) {
        if (!z) {
            f13Var.a();
            return;
        }
        t14 t14Var = (t14) zq5Var.getValue();
        if (t14Var != null) {
            t14Var.j(null);
        }
        zq5Var.setValue(null);
        zq5Var2.setValue(vi8.a);
        Toast.makeText(context, R.string.imports_cancelled, 0).show();
    }

    public static final String g0(int i) {
        if (i == 0) {
            return "android.widget.Button";
        }
        if (i == 1) {
            return "android.widget.CheckBox";
        }
        if (i == 3) {
            return "android.widget.RadioButton";
        }
        if (i == 5) {
            return "android.widget.ImageView";
        }
        if (i == 6) {
            return "android.widget.Spinner";
        }
        if (i == 7) {
            return "android.widget.NumberPicker";
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0033, code lost:
    
        if (defpackage.xr.a(r0) != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
    
        if (Q(r0) == false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(im1 im1Var, qn3 qn3Var, rj4 rj4Var, zq5 zq5Var, zq5 zq5Var2, zq5 zq5Var3, zq5 zq5Var4, Context context, String str, boolean z) {
        if (rp8.e0((String) zq5Var.getValue()) || z) {
            return;
        }
        String str2 = (String) zq5Var.getValue();
        rj4Var.getClass();
        qn3Var.getClass();
        str2.getClass();
        String strA = gh8.a(str2);
        if (strA != null) {
            int iOrdinal = qn3Var.ordinal();
            if (iOrdinal == 0) {
                if (T(strA) == null) {
                }
                zq5Var2.setValue(null);
                zq5Var3.setValue(new ti8(en3.a));
                zq5Var4.setValue(rr5.Y(im1Var, null, null, new zq0(rj4Var, qn3Var, str, zq5Var, im1Var, zq5Var3, context, zq5Var2, null), 3));
                return;
            }
            if (iOrdinal != 1) {
                k91.d();
                return;
            }
        }
        zq5Var2.setValue(Integer.valueOf(R.string.imports_error_link));
    }

    public static Object h0(v13 v13Var, Object obj, ek1 ek1Var) {
        v13Var.getClass();
        zl1 zl1VarZ = ek1Var.z();
        Object wt3Var = zl1VarZ == de2.X ? new wt3(ek1Var) : new xt3(ek1Var, zl1VarZ);
        eh9.U(2, v13Var);
        return v13Var.l(obj, wt3Var);
    }

    public static final void i(int i, lf1 lf1Var, f13 f13Var, ll5 ll5Var, String str) {
        str.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1555533535);
        int i2 = (b33Var.g(str) ? 4 : 2) | i | (b33Var.g(ll5Var) ? 32 : 16) | (b33Var.i(f13Var) ? 256 : 128);
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP;
            ll5 ll5VarB = rr5.B(l68.h(ll5Var, 56.0f), hk7.b(16.0f));
            rb2 rb2Var = i89.a;
            ll5 ll5VarH0 = rr5.h0(t32.P(bi1.h(ll5VarB, ((k76) b33Var.k(rb2Var)).c, oz.z), aq5Var, Float.valueOf(0.97f), false, null, f13Var, b33Var, ((i2 << 12) & 3670016) | 432, 28), 16.0f, 0.0f, 2);
            b85 b85VarC = de0.c(t.m0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarH0);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB2);
            z69.b(str, null, ((k76) b33Var.k(rb2Var)).e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(i89.b)).c, b33Var, i2 & 14, 24960, 110586);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new me3(str, ll5Var, f13Var, i);
        }
    }

    public static final void j(List list, wp7 wp7Var, lf1 lf1Var, int i) {
        ne1 ne1Var = t.M0;
        ne1 ne1Var2 = t.P0;
        ne1 ne1Var3 = t.N0;
        ne1 ne1Var4 = t.O0;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(937291704);
        int i2 = i | (b33Var.g(list) ? 4 : 2) | (b33Var.i(wp7Var) ? 32 : 16);
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            float f = ((ez4) b33Var.k(i89.c)).a ? 16.0f : 8.0f;
            il5 il5Var = il5.b;
            ll5 ll5VarH0 = rr5.h0(il5Var, 20.0f, 0.0f, 2);
            byte b2 = 6;
            ka1 ka1VarA = ia1.a(new ys(10.0f, true, new qi0(b2)), t.v0, b33Var, 6);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z = b33Var.T;
            do3 do3Var = p74.W0;
            if (z) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var4, ka1VarA);
            nl8.B(b33Var, ne1Var3, sb6VarM);
            fo0.t(iHashCode, b33Var, ne1Var2, b33Var);
            nl8.B(b33Var, ne1Var, ll5VarB);
            b33Var.b0(-1399823073);
            ArrayList arrayListC0 = i81.C0(list, 2);
            int size = arrayListC0.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayListC0.get(i4);
                int i5 = i4 + 1;
                int i6 = i3 + 1;
                if (i3 < 0) {
                    r55.l0();
                    throw null;
                }
                List list2 = (List) obj;
                ArrayList arrayList = arrayListC0;
                el7 el7VarA = cl7.a(new ys(10.0f, true, new qi0(b2)), t.s0, b33Var, 6);
                il5 il5Var2 = il5Var;
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, il5Var2);
                ff1.l.getClass();
                b33Var.e0();
                int i7 = size;
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var4, el7VarA);
                nl8.B(b33Var, ne1Var3, sb6VarM2);
                fo0.t(iHashCode2, b33Var, ne1Var2, b33Var);
                nl8.B(b33Var, ne1Var, ll5VarB2);
                b33Var.b0(1117553458);
                int i8 = 0;
                for (Object obj2 : list2) {
                    int i9 = i8 + 1;
                    if (i8 < 0) {
                        r55.l0();
                        throw null;
                    }
                    oc9 oc9Var = (oc9) obj2;
                    Object objP = b33Var.P();
                    zh0 zh0Var = kf1.a;
                    if (objP == zh0Var) {
                        objP = fo0.h(b33Var);
                    }
                    aq5 aq5Var = (aq5) objP;
                    ne1 ne1Var5 = ne1Var;
                    if (1.0f <= 0.0d) {
                        eq3.a("invalid weight; must be greater than zero");
                    }
                    ll5 ll5VarB3 = rr5.B(t32.Q(l68.h(new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 56.0f), aq5Var, 0.97f, b33Var, 432), hk7.b(f));
                    rb2 rb2Var = i89.a;
                    il5 il5Var3 = il5Var2;
                    long j = ((k76) b33Var.k(rb2Var)).b;
                    bf3 bf3Var = oz.z;
                    ll5 ll5VarH = bi1.h(ll5VarB3, j, bf3Var);
                    xi7 xi7VarA = li7.a(false, 0.0f, ((k76) b33Var.k(rb2Var)).e, null, 251);
                    boolean zE = ((i2 & 14) == 4) | ((i2 & 112) == 32 || b33Var.i(wp7Var)) | b33Var.e(i3) | b33Var.e(i8);
                    Object objP2 = b33Var.P();
                    if (zE || objP2 == zh0Var) {
                        objP2 = new je3(wp7Var, list, i3, i8);
                        b33Var.k0(objP2);
                    }
                    ll5 ll5VarY = eh9.Y(ll5VarH, aq5Var, xi7VarA, false, null, null, (f13) objP2, 28);
                    el7 el7VarA2 = cl7.a(rw.c, t.t0, b33Var, 48);
                    int iHashCode3 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM3 = b33Var.m();
                    ll5 ll5VarB4 = bi1.B(b33Var, ll5VarY);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(do3Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var4, el7VarA2);
                    nl8.B(b33Var, ne1Var3, sb6VarM3);
                    fo0.t(iHashCode3, b33Var, ne1Var2, b33Var);
                    nl8.B(b33Var, ne1Var5, ll5VarB4);
                    int i10 = i3;
                    ll5 ll5VarH2 = bi1.h(l68.m(il5Var3, 56.0f), ((k76) b33Var.k(rb2Var)).c, bf3Var);
                    b85 b85VarC = de0.c(t.j0, false);
                    int iHashCode4 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM4 = b33Var.m();
                    ll5 ll5VarB5 = bi1.B(b33Var, ll5VarH2);
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(do3Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var4, b85VarC);
                    nl8.B(b33Var, ne1Var3, sb6VarM4);
                    fo0.t(iHashCode4, b33Var, ne1Var2, b33Var);
                    nl8.B(b33Var, ne1Var5, ll5VarB5);
                    e99 e99VarJ0 = o42.j0(56, oc9Var.f);
                    int i11 = i7;
                    gf8.D(e99VarJ0 != null ? o42.q0(e99VarJ0, 168) : null, pe0.a.b(), 0.0f, null, b33Var, 384, 8);
                    b33Var.q(true);
                    b33 b33Var2 = b33Var;
                    z69.b(oc9Var.b, rr5.h0(il5Var3, 10.0f, 0.0f, 2), ((k76) b33Var.k(rb2Var)).e, 0L, null, 0L, null, 0L, 2, false, 2, 0, ((dh9) b33Var.k(i89.b)).k, b33Var2, 48, 24960, 110584);
                    b33Var = b33Var2;
                    b33Var.q(true);
                    arrayList = arrayList;
                    i8 = i9;
                    i3 = i10;
                    i7 = i11;
                    do3Var = do3Var;
                    ne1Var2 = ne1Var2;
                    ne1Var = ne1Var5;
                    il5Var2 = il5Var3;
                }
                ne1 ne1Var6 = ne1Var;
                ne1 ne1Var7 = ne1Var2;
                do3 do3Var2 = do3Var;
                il5 il5Var4 = il5Var2;
                ArrayList arrayList2 = arrayList;
                int i12 = i7;
                b33Var.q(false);
                if (list2.size() == 1) {
                    b33Var.b0(1117588800);
                    if (1.0f <= 0.0d) {
                        eq3.a("invalid weight; must be greater than zero");
                    }
                    d6.j(b33Var, new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                } else {
                    b33Var.b0(285540381);
                }
                b33Var.q(false);
                b33Var.q(true);
                arrayListC0 = arrayList2;
                i4 = i5;
                i3 = i6;
                size = i12;
                do3Var = do3Var2;
                ne1Var2 = ne1Var7;
                b2 = 6;
                ne1Var = ne1Var6;
                il5Var = il5Var4;
            }
            b33Var.q(false);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ke3(list, wp7Var, i);
        }
    }

    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v5 */
    public static final void k(Float f, lf1 lf1Var, int i) {
        b33 b33Var;
        vm vmVar;
        zh0 zh0Var;
        float f2;
        pj8 pj8Var;
        int i2;
        zh0 zh0Var2;
        ?? r14;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-75426597);
        int i3 = (b33Var2.g(f) ? 4 : 2) | i;
        if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
            k76 k76Var = (k76) b33Var2.k(i89.a);
            long jC = p81.c(k76Var.e, k76Var.n ? 0.18f : 0.12f);
            long j = k76Var.h;
            b33Var = b33Var2;
            vm vmVarB = wm.b(v62.A(f != null ? f.floatValue() : 0.0f, 0.0f, 1.0f), rw.h0(po6.a() ? 0 : 260, 0, null, 6), "update-progress", b33Var, 3072, 20);
            zh0 zh0Var3 = kf1.a;
            if (f != null || po6.a()) {
                vmVar = vmVarB;
                zh0Var = zh0Var3;
                f2 = 1.0f;
                b33Var.b0(-765197845);
                Object objP = b33Var.P();
                if (objP == zh0Var) {
                    objP = wl1.i(0.0f, b33Var);
                }
                pj8Var = (a86) objP;
                b33Var.q(false);
            } else {
                b33Var.b0(-765382481);
                zh0Var = zh0Var3;
                vmVar = vmVarB;
                up3 up3VarL = k02.l(k02.P("update-glide", b33Var, 0), 0.0f, 1.0f, rw.J(rw.h0(1300, 0, ec2.c, 2), ve7.X, 0L, 4), "x", b33Var, 29112, 0);
                b33Var = b33Var;
                b33Var.q(false);
                f2 = 1.0f;
                pj8Var = up3VarL;
            }
            ll5 ll5VarB = rr5.B(l68.h(l68.f(il5.b, f2), 4.0f), hk7.a(50));
            int i4 = i3 & 14;
            boolean zF = b33Var.f(jC) | (i4 == 4) | b33Var.g(vmVar) | b33Var.f(j) | b33Var.g(pj8Var);
            Object objP2 = b33Var.P();
            if (zF || objP2 == zh0Var) {
                i2 = 4;
                zh0Var2 = zh0Var;
                r14 = 0;
                rv3 rv3Var = new rv3(jC, f, j, pj8Var, vmVar);
                b33Var.k0(rv3Var);
                objP2 = rv3Var;
            } else {
                i2 = 4;
                zh0Var2 = zh0Var;
                r14 = 0;
            }
            ll5 ll5VarK = y06.K(ll5VarB, (h13) objP2);
            boolean z = i4 != i2 ? r14 : true;
            Object objP3 = b33Var.P();
            if (z || objP3 == zh0Var2) {
                objP3 = new xn6(f, (byte) 10);
                b33Var.k0(objP3);
            }
            de0.a(nw7.b(ll5VarK, r14, (h13) objP3), b33Var, r14);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gk5(f, i, (byte) 7);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v60, types: [nu] */
    /* JADX WARN: Type inference failed for: r4v21, types: [f13] */
    public static final void l(final rs7 rs7Var, final ce3 ce3Var, final wp7 wp7Var, final ny3 ny3Var, final h13 h13Var, final v13 v13Var, lf1 lf1Var, final int i) {
        h13 h13Var2;
        String str;
        ce1 ce1VarY;
        final byte b2;
        f13 f13Var;
        String str2;
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-805929535);
        int i2 = i | (b33Var2.g(rs7Var) ? 4 : 2) | (b33Var2.g(ce3Var) ? 32 : 16) | (b33Var2.i(wp7Var) ? 256 : 128) | (b33Var2.g(ny3Var) ? 2048 : 1024) | (b33Var2.i(h13Var) ? 16384 : 8192);
        final byte b3 = 0;
        if (b33Var2.S(i2 & 1, (74899 & i2) != 74898)) {
            ss7 ss7Var = rs7Var.b;
            List list = rs7Var.d;
            List list2 = rs7Var.c;
            int iOrdinal = ss7Var.ordinal();
            ce1 ce1VarY2 = null;
            Object obj = kf1.a;
            byte b4 = 6;
            switch (iOrdinal) {
                case 0:
                    h13Var2 = h13Var;
                    b33Var2.b0(-579411410);
                    s38.f(un9.i(R.string.home_go_tos, b33Var2), null, null, null, null, b33Var2, 0, 30);
                    b33Var2 = b33Var2;
                    s38.t(rs7Var, ce3Var, wp7Var, ny3Var, b33Var2, (i2 & 126) | 512 | (i2 & 896) | (i2 & 7168));
                    b33Var2.q(false);
                    break;
                case 1:
                    h13Var2 = h13Var;
                    b33Var2.b0(-579268934);
                    String strI = un9.i(R.string.home_quick_picks, b33Var2);
                    boolean z = ((i2 & 896) == 256 || b33Var2.i(wp7Var)) | ((i2 & 14) == 4);
                    Object objP = b33Var2.P();
                    if (z || objP == obj) {
                        objP = new f13() { // from class: he3
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b5 = b3;
                                dj9 dj9Var = dj9.a;
                                rs7 rs7Var2 = rs7Var;
                                wp7 wp7Var2 = wp7Var;
                                switch (b5) {
                                    case 0:
                                        th6.j(wp7Var2.b, rs7Var2.d, 0, 4);
                                        break;
                                    case 1:
                                        th6.j(wp7Var2.b, rs7Var2.d, 0, 4);
                                        break;
                                    case 2:
                                        th6 th6Var = wp7Var2.b;
                                        List list3 = rs7Var2.f;
                                        ArrayList arrayList = new ArrayList(j81.r0(list3, 10));
                                        Iterator it = list3.iterator();
                                        while (it.hasNext()) {
                                            arrayList.add(((kz2) it.next()).a);
                                        }
                                        th6.j(th6Var, arrayList, 0, 4);
                                        break;
                                    default:
                                        th6.j(wp7Var2.b, rs7Var2.d, 0, 4);
                                        break;
                                }
                                return dj9Var;
                            }
                        };
                        b33Var2.k0(objP);
                    }
                    s38.f(strI, null, null, (f13) objP, null, b33Var2, 0, 22);
                    b33Var2 = b33Var2;
                    s38.Z(list, ce3Var, ny3Var, true, b33Var2, (i2 & 112) | 3072 | ((i2 >> 3) & 896), 0);
                    b33Var2.q(false);
                    break;
                case 2:
                    h13Var2 = h13Var;
                    b33Var2.b0(-576789895);
                    s38.f(un9.i(R.string.home_community, b33Var2), null, null, null, null, b33Var2, 0, 30);
                    b33Var2 = b33Var2;
                    s38.l(rs7Var.g, ce3Var, wp7Var, ny3Var, b33Var2, (i2 & 112) | 512 | (i2 & 896) | (i2 & 7168));
                    b33Var2.q(false);
                    break;
                case 3:
                    h13Var2 = h13Var;
                    b33Var2.b0(-578840576);
                    String strI2 = un9.i(R.string.home_fresh, b33Var2);
                    boolean z2 = ((i2 & 896) == 256 || b33Var2.i(wp7Var)) | ((i2 & 14) == 4);
                    Object objP2 = b33Var2.P();
                    if (z2 || objP2 == obj) {
                        final byte b5 = 2;
                        objP2 = new f13() { // from class: he3
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b52 = b5;
                                dj9 dj9Var = dj9.a;
                                rs7 rs7Var2 = rs7Var;
                                wp7 wp7Var2 = wp7Var;
                                switch (b52) {
                                    case 0:
                                        th6.j(wp7Var2.b, rs7Var2.d, 0, 4);
                                        break;
                                    case 1:
                                        th6.j(wp7Var2.b, rs7Var2.d, 0, 4);
                                        break;
                                    case 2:
                                        th6 th6Var = wp7Var2.b;
                                        List list3 = rs7Var2.f;
                                        ArrayList arrayList = new ArrayList(j81.r0(list3, 10));
                                        Iterator it = list3.iterator();
                                        while (it.hasNext()) {
                                            arrayList.add(((kz2) it.next()).a);
                                        }
                                        th6.j(th6Var, arrayList, 0, 4);
                                        break;
                                    default:
                                        th6.j(wp7Var2.b, rs7Var2.d, 0, 4);
                                        break;
                                }
                                return dj9Var;
                            }
                        };
                        b33Var2.k0(objP2);
                    }
                    s38.f(strI2, null, null, (f13) objP2, null, b33Var2, 0, 22);
                    b33Var2 = b33Var2;
                    s38.A(rs7Var.f, ce3Var, ny3Var, v13Var, b33Var2, (i2 & 112) | ((i2 >> 3) & 896) | 3072);
                    b33Var2.q(false);
                    break;
                case 4:
                    h13Var2 = h13Var;
                    b33Var2.b0(-578624692);
                    s38.f(un9.i(R.string.home_keep_going, b33Var2), null, null, null, null, b33Var2, 0, 30);
                    b33Var2 = b33Var2;
                    if (rs7Var.j) {
                        b33Var2.b0(-1404135640);
                        s38.x(list2, ce3Var, ny3Var, v13Var, b33Var2, (i2 & 112) | ((i2 >> 3) & 896) | 3072);
                    } else {
                        b33Var2.b0(-1404134211);
                        s38.i0(list2, ce3Var, ny3Var, false, b33Var2, (i2 & 112) | ((i2 >> 3) & 896), 8);
                    }
                    b33Var2.q(false);
                    b33Var2.q(false);
                    break;
                case 5:
                    h13Var2 = h13Var;
                    b33Var2.b0(-578398144);
                    j5a j5aVar = (j5a) k5a.b.getValue();
                    String str3 = j5aVar != null ? j5aVar.e : null;
                    str = str3 != null ? str3 : "";
                    String strI3 = un9.i(R.string.home_mixes, b33Var2);
                    String str4 = rp8.e0(str) ? strI3 : str;
                    if (rp8.e0(str)) {
                        strI3 = null;
                    }
                    ce1 ce1VarY3 = rw.Y(1385224503, new v8(j5aVar, (byte) 1), b33Var2);
                    byte b6 = (i2 & 57344) != 16384 ? (byte) 0 : (byte) 1;
                    Object objP3 = b33Var2.P();
                    if (b6 != 0 || objP3 == obj) {
                        objP3 = new ep1(h13Var2, (byte) 8);
                        b33Var2.k0(objP3);
                    }
                    s38.f(str4, strI3, ce1VarY3, null, (f13) objP3, b33Var2, 384, 8);
                    b33Var2 = b33Var2;
                    s38.i0(list2, ce3Var, ny3Var, false, b33Var2, (i2 & 112) | ((i2 >> 3) & 896), 8);
                    b33Var2.q(false);
                    break;
                case 6:
                    h13Var2 = h13Var;
                    b33Var2.b0(-579042448);
                    String strI4 = un9.i(R.string.home_forgotten, b33Var2);
                    boolean z3 = ((i2 & 896) == 256 || b33Var2.i(wp7Var)) | ((i2 & 14) == 4);
                    Object objP4 = b33Var2.P();
                    if (z3 || objP4 == obj) {
                        final byte b7 = 1;
                        objP4 = new f13() { // from class: he3
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b52 = b7;
                                dj9 dj9Var = dj9.a;
                                rs7 rs7Var2 = rs7Var;
                                wp7 wp7Var2 = wp7Var;
                                switch (b52) {
                                    case 0:
                                        th6.j(wp7Var2.b, rs7Var2.d, 0, 4);
                                        break;
                                    case 1:
                                        th6.j(wp7Var2.b, rs7Var2.d, 0, 4);
                                        break;
                                    case 2:
                                        th6 th6Var = wp7Var2.b;
                                        List list3 = rs7Var2.f;
                                        ArrayList arrayList = new ArrayList(j81.r0(list3, 10));
                                        Iterator it = list3.iterator();
                                        while (it.hasNext()) {
                                            arrayList.add(((kz2) it.next()).a);
                                        }
                                        th6.j(th6Var, arrayList, 0, 4);
                                        break;
                                    default:
                                        th6.j(wp7Var2.b, rs7Var2.d, 0, 4);
                                        break;
                                }
                                return dj9Var;
                            }
                        };
                        b33Var2.k0(objP4);
                    }
                    s38.f(strI4, null, null, (f13) objP4, null, b33Var2, 0, 22);
                    b33Var2 = b33Var2;
                    s38.Z(list, ce3Var, ny3Var, false, b33Var2, (i2 & 112) | ((i2 >> 3) & 896), 8);
                    b33Var2.q(false);
                    break;
                case 7:
                    h13Var2 = h13Var;
                    b33Var2.b0(-577514830);
                    sp5 sp5Var = rs7Var.l;
                    String title = sp5Var != null ? sp5Var.getTitle() : null;
                    str = title != null ? title : "";
                    String strI5 = un9.i(R.string.home_more_like, b33Var2);
                    if (sp5Var == null) {
                        b33Var2.b0(-577331001);
                    } else {
                        b33Var2.b0(-577331000);
                        ce1VarY2 = rw.Y(-1037340072, new w0(sp5Var, (byte) 13), b33Var2);
                    }
                    b33Var2.q(false);
                    ce1 ce1Var = ce1VarY2;
                    boolean zI = b33Var2.i(sp5Var) | ((i2 & 57344) == 16384);
                    Object objP5 = b33Var2.P();
                    if (zI || objP5 == obj) {
                        objP5 = new by1(sp5Var, h13Var2, (byte) 22);
                        b33Var2.k0(objP5);
                    }
                    s38.f(str, strI5, ce1Var, null, (f13) objP5, b33Var2, 0, 8);
                    b33Var2 = b33Var2;
                    s38.i0(list2, ce3Var, ny3Var, false, b33Var2, (i2 & 112) | ((i2 >> 3) & 896), 8);
                    b33Var2.q(false);
                    break;
                case 8:
                case 9:
                    b33Var2.b0(-576592363);
                    m38 m38Var = rs7Var.i;
                    if (m38Var != null) {
                        String str5 = m38Var.a;
                        if (str5 == null) {
                            str5 = "";
                        }
                        String str6 = m38Var.e;
                        List list3 = m38Var.f;
                        if (list3.isEmpty()) {
                            list3 = null;
                        }
                        if (list3 == null) {
                            b33Var2.b0(-576382928);
                            b33Var2.q(false);
                            ce1VarY = null;
                        } else {
                            b33Var2.b0(-576382927);
                            ce1VarY = rw.Y(1023295628, new cy1(list3, m38Var, (byte) 14), b33Var2);
                            b33Var2.q(false);
                        }
                        if (list.isEmpty()) {
                            b2 = 3;
                            b33Var2.b0(-576172004);
                            b33Var2.q(false);
                            f13Var = null;
                        } else {
                            b33Var2.b0(-576216550);
                            boolean z4 = ((i2 & 896) == 256 || b33Var2.i(wp7Var)) | ((i2 & 14) == 4);
                            Object objP6 = b33Var2.P();
                            if (z4 || objP6 == obj) {
                                b2 = 3;
                                objP6 = new f13() { // from class: he3
                                    @Override // defpackage.f13
                                    public final Object a() {
                                        byte b52 = b2;
                                        dj9 dj9Var = dj9.a;
                                        rs7 rs7Var2 = rs7Var;
                                        wp7 wp7Var2 = wp7Var;
                                        switch (b52) {
                                            case 0:
                                                th6.j(wp7Var2.b, rs7Var2.d, 0, 4);
                                                break;
                                            case 1:
                                                th6.j(wp7Var2.b, rs7Var2.d, 0, 4);
                                                break;
                                            case 2:
                                                th6 th6Var = wp7Var2.b;
                                                List list32 = rs7Var2.f;
                                                ArrayList arrayList = new ArrayList(j81.r0(list32, 10));
                                                Iterator it = list32.iterator();
                                                while (it.hasNext()) {
                                                    arrayList.add(((kz2) it.next()).a);
                                                }
                                                th6.j(th6Var, arrayList, 0, 4);
                                                break;
                                            default:
                                                th6.j(wp7Var2.b, rs7Var2.d, 0, 4);
                                                break;
                                        }
                                        return dj9Var;
                                    }
                                };
                                b33Var2.k0(objP6);
                            } else {
                                b2 = 3;
                            }
                            f13Var = (f13) objP6;
                            b33Var2.q(false);
                        }
                        kj4 kj4Var = m38Var.c;
                        if (kj4Var != null && (str2 = kj4Var.a) != null) {
                            ce1VarY2 = new nu(str2, h13Var, kj4Var, m38Var);
                        }
                        s38.f(str5, str6, ce1VarY, f13Var, ce1VarY2, b33Var2, 0, 0);
                        b33Var2 = b33Var2;
                        if (rs7Var.b == ss7.m0) {
                            b33Var2.b0(-1404055774);
                            s38.Z(list, ce3Var, ny3Var, false, b33Var2, (i2 & 112) | ((i2 >> 3) & 896), 8);
                        } else {
                            b33Var2.b0(-1404054516);
                            s38.i0(list2, ce3Var, ny3Var, rs7Var.k, b33Var2, (i2 & 112) | ((i2 >> 3) & 896), 0);
                        }
                        b33Var2.q(false);
                        b33Var2.q(false);
                        h13Var2 = h13Var;
                        break;
                    } else {
                        b33Var2.q(false);
                        zb7 zb7VarU = b33Var2.u();
                        if (zb7VarU != null) {
                            final byte b8 = 1;
                            zb7VarU.d = new v13(rs7Var, ce3Var, wp7Var, ny3Var, h13Var, v13Var, i, b8) { // from class: ie3
                                public final /* synthetic */ byte X;
                                public final /* synthetic */ rs7 Y;
                                public final /* synthetic */ ce3 Z;
                                public final /* synthetic */ wp7 h0;
                                public final /* synthetic */ ny3 i0;
                                public final /* synthetic */ h13 j0;
                                public final /* synthetic */ v13 k0;

                                {
                                    this.X = b8;
                                }

                                @Override // defpackage.v13
                                public final Object l(Object obj2, Object obj3) {
                                    byte b9 = this.X;
                                    dj9 dj9Var = dj9.a;
                                    switch (b9) {
                                        case 0:
                                            ((Integer) obj3).getClass();
                                            int iT0 = o42.t0(197121);
                                            a52.l(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, (lf1) obj2, iT0);
                                            break;
                                        default:
                                            ((Integer) obj3).getClass();
                                            int iT02 = o42.t0(197121);
                                            a52.l(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, (lf1) obj2, iT02);
                                            break;
                                    }
                                    return dj9Var;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    break;
                case DictionaryEntry.BASE_FORM /* 10 */:
                    b33Var = b33Var2;
                    b33Var.b0(-575934915);
                    String strI6 = un9.i(R.string.home_moods, b33Var);
                    boolean z5 = (i2 & 57344) == 16384;
                    Object objP7 = b33Var.P();
                    if (z5 || objP7 == obj) {
                        objP7 = new ep1(h13Var, (byte) 5);
                        b33Var.k0(objP7);
                    }
                    s38.f(strI6, null, null, null, (f13) objP7, b33Var, 0, 14);
                    s38.J(rs7Var.h, ce3Var, h13Var, b33Var, ((i2 >> 6) & 896) | (i2 & 112));
                    b33Var.q(false);
                    h13Var2 = h13Var;
                    b33Var2 = b33Var;
                    break;
                case DictionaryEntry.READING /* 11 */:
                    b33Var = b33Var2;
                    b33Var.b0(-575745040);
                    String strI7 = un9.i(R.string.home_your_shows, b33Var);
                    boolean z6 = (i2 & 57344) == 16384;
                    Object objP8 = b33Var.P();
                    if (z6 || objP8 == obj) {
                        objP8 = new ep1(h13Var, b4);
                        b33Var.k0(objP8);
                    }
                    s38.f(strI7, null, null, null, (f13) objP8, b33Var, 0, 14);
                    s38.i0(list2, ce3Var, ny3Var, false, b33Var, (i2 & 112) | ((i2 >> 3) & 896), 8);
                    b33Var.q(false);
                    h13Var2 = h13Var;
                    b33Var2 = b33Var;
                    break;
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    b33Var = b33Var2;
                    b33Var.b0(-575511858);
                    String strI8 = un9.i(R.string.home_episodes_later, b33Var);
                    boolean z7 = (i2 & 57344) == 16384;
                    Object objP9 = b33Var.P();
                    if (z7 || objP9 == obj) {
                        objP9 = new ep1(h13Var, (byte) 7);
                        b33Var.k0(objP9);
                    }
                    s38.f(strI8, null, null, null, (f13) objP9, b33Var, 0, 14);
                    s38.i0(list2, ce3Var, ny3Var, false, b33Var, (i2 & 112) | ((i2 >> 3) & 896), 8);
                    b33Var.q(false);
                    h13Var2 = h13Var;
                    b33Var2 = b33Var;
                    break;
                case 13:
                    b33Var2.b0(-575276413);
                    b33Var = b33Var2;
                    s38.f(un9.i(R.string.home_podcast_channels, b33Var2), null, null, null, null, b33Var, 0, 30);
                    s38.i0(list2, ce3Var, ny3Var, false, b33Var, (i2 & 112) | ((i2 >> 3) & 896), 8);
                    b33Var.q(false);
                    h13Var2 = h13Var;
                    b33Var2 = b33Var;
                    break;
                default:
                    throw yf9.c(b33Var2, -1404161067, false);
            }
        } else {
            h13Var2 = h13Var;
            b33Var2.V();
        }
        zb7 zb7VarU2 = b33Var2.u();
        if (zb7VarU2 != null) {
            final byte b9 = 0;
            final h13 h13Var3 = h13Var2;
            zb7VarU2.d = new v13(rs7Var, ce3Var, wp7Var, ny3Var, h13Var3, v13Var, i, b9) { // from class: ie3
                public final /* synthetic */ byte X;
                public final /* synthetic */ rs7 Y;
                public final /* synthetic */ ce3 Z;
                public final /* synthetic */ wp7 h0;
                public final /* synthetic */ ny3 i0;
                public final /* synthetic */ h13 j0;
                public final /* synthetic */ v13 k0;

                {
                    this.X = b9;
                }

                @Override // defpackage.v13
                public final Object l(Object obj2, Object obj3) {
                    byte b92 = this.X;
                    dj9 dj9Var = dj9.a;
                    switch (b92) {
                        case 0:
                            ((Integer) obj3).getClass();
                            int iT0 = o42.t0(197121);
                            a52.l(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, (lf1) obj2, iT0);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            int iT02 = o42.t0(197121);
                            a52.l(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, (lf1) obj2, iT02);
                            break;
                    }
                    return dj9Var;
                }
            };
        }
    }

    public static float m(EdgeEffect edgeEffect, float f, float f2, r02 r02Var) {
        float f3 = jc2.a;
        double dA = r02Var.a() * 386.0878f * 160.0f * 0.84f;
        double d2 = jc2.a * dA;
        float fExp = (float) (Math.exp((jc2.b / jc2.c) * Math.log((Math.abs(f) * 0.35f) / d2)) * d2);
        int i = Build.VERSION.SDK_INT;
        if (fExp > (i >= 31 ? eh.f(edgeEffect) : 0.0f) * f2) {
            return 0.0f;
        }
        int iM0 = k75.m0(f);
        if (i >= 31) {
            edgeEffect.onAbsorb(iM0);
            return f;
        }
        if (edgeEffect.isFinished()) {
            edgeEffect.onAbsorb(iM0);
        }
        return f;
    }

    public static ArrayList n(byte[] bArr) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(((((bArr[11] & 255) << 8) | (bArr[10] & 255)) * 1000000000) / 48000).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    public static final xp5 o(ja4 ja4Var, ua4 ua4Var, ye0 ye0Var) {
        int iMin;
        x2 x2Var = l80.W(ua4Var.X).c;
        dr5 dr5Var = ye0Var.a;
        int i = 1;
        if (!(dr5Var.Z != 0) && x2Var.isEmpty()) {
            return is3.a;
        }
        xp5 xp5Var = new xp5();
        if (ye0Var.a.Z != 0) {
            int i2 = dr5Var.Z;
            if (i2 == 0) {
                w57.n("MutableVector is empty.");
                return null;
            }
            Object[] objArr = dr5Var.X;
            int i3 = ((r94) objArr[0]).a;
            for (int i4 = 0; i4 < i2; i4++) {
                int i5 = ((r94) objArr[i4]).a;
                if (i5 < i3) {
                    i3 = i5;
                }
            }
            if (i3 < 0) {
                jq3.a("negative minIndex");
            }
            int i6 = dr5Var.Z;
            if (i6 == 0) {
                w57.n("MutableVector is empty.");
                return null;
            }
            Object[] objArr2 = dr5Var.X;
            int i7 = ((r94) objArr2[0]).b;
            for (int i8 = 0; i8 < i6; i8++) {
                int i9 = ((r94) objArr2[i8]).b;
                if (i9 > i7) {
                    i7 = i9;
                }
            }
            iMin = Math.min(i7, ja4Var.a() - 1);
            i = i3;
        } else {
            iMin = 0;
        }
        int iA = x2Var.a();
        for (int i10 = 0; i10 < iA; i10++) {
            ta4 ta4Var = (ta4) x2Var.get(i10);
            int iO = v62.O(ta4Var.c, ja4Var, ta4Var.a);
            if ((i > iO || iO > iMin) && iO >= 0 && iO < ja4Var.a()) {
                xp5Var.a(iO);
            }
        }
        if (i <= iMin) {
            while (true) {
                xp5Var.a(i);
                if (i == iMin) {
                    break;
                }
                i++;
            }
        }
        int i11 = xp5Var.b;
        if (i11 == 0) {
            return xp5Var;
        }
        int[] iArr = xp5Var.a;
        iArr.getClass();
        Arrays.sort(iArr, 0, i11);
        return xp5Var;
    }

    public static int p(String str, Long l, boolean z) {
        str.getClass();
        return (str.equals("rejected") && l != null && z) ? R.string.live_err_new_account : str.equals("bad_request") ? R.string.live_chat_bad_text : S(str);
    }

    public static u57 q(long j, b33 b33Var) {
        long j2;
        di7 di7Var = l91.u;
        long jD = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD2 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD3 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        b91 b91Var = ((h75) b33Var.k(j75.b)).a;
        u57 u57Var = b91Var.d0;
        if (u57Var == null) {
            j2 = jD3;
            u57 u57Var2 = new u57(f91.c(b91Var, 25), f91.c(b91Var, 18), p81.c(f91.c(b91Var, 17), 0.38f), p81.c(f91.c(b91Var, 17), 0.38f));
            b91Var.d0 = u57Var2;
            u57Var = u57Var2;
        } else {
            j2 = jD3;
        }
        long j3 = j != 16 ? j : u57Var.a;
        if (jD == 16) {
            jD = u57Var.b;
        }
        long j4 = jD;
        if (jD2 == 16) {
            jD2 = u57Var.c;
        }
        return new u57(j3, j4, jD2, j2 != 16 ? j2 : u57Var.d);
    }

    public static long[] r(long[]... jArr) {
        long length = 0;
        for (long[] jArr2 : jArr) {
            length += jArr2.length;
        }
        int i = (int) length;
        w02.B(length == ((long) i), "the total number of elements (%s) in the arrays must fit in an int", length);
        long[] jArr3 = new long[i];
        int length2 = 0;
        for (long[] jArr4 : jArr) {
            System.arraycopy(jArr4, 0, jArr3, length2, jArr4.length);
            length2 += jArr4.length;
        }
        return jArr3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long[] s(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            jArr[i] = iArr[i];
        }
        return jArr;
    }

    public static long t(float f, float f2, float f3, float f4, float f5) {
        double radians = Math.toRadians(f5);
        double d2 = f3 / 2.0f;
        double d3 = f4 / 2.0f;
        float fCos = f + ((float) ((Math.cos(radians) * d2) - (Math.sin(radians) * d3)));
        float fCos2 = f2 + ((float) ((Math.cos(radians) * d3) + (Math.sin(radians) * d2)));
        return (Float.floatToRawIntBits(fCos2) & 4294967295L) | (Float.floatToRawIntBits(fCos) << 32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ek1 u(ek1 ek1Var, ek1 ek1Var2, v13 v13Var) {
        v13Var.getClass();
        if (v13Var instanceof t90) {
            return ((t90) v13Var).o(ek1Var2, ek1Var);
        }
        zl1 zl1VarZ = ek1Var2.z();
        return zl1VarZ == de2.X ? new ut3(ek1Var2, ek1Var, v13Var) : new vt3(ek1Var2, zl1VarZ, v13Var, ek1Var);
    }

    public static final float[] v(float f, float f2, float f3, float[] fArr) {
        return new float[]{(fArr[2] * f3) + (fArr[1] * f2) + (fArr[0] * f), (fArr[5] * f3) + (fArr[4] * f2) + (fArr[3] * f), (fArr[8] * f3) + (fArr[7] * f2) + (fArr[6] * f)};
    }

    public static final float[] w(float f, float f2, float f3, float[] fArr) {
        fArr.getClass();
        return new float[]{fArr[0] * f, fArr[1] * f2, fArr[2] * f3, fArr[3] * f, fArr[4] * f2, fArr[5] * f3, fArr[6] * f, fArr[7] * f2, fArr[8] * f3};
    }

    public static final float x(int i, int i2, float[] fArr, float[] fArr2) {
        int i3 = i2 * 3;
        return (fArr[i3 + 2] * fArr2[6 + i]) + (fArr[i3 + 1] * fArr2[3 + i]) + (fArr2[i] * fArr[i3]);
    }

    public static final void y(n92 n92Var, v63 v63Var) {
        long j;
        Canvas canvas;
        boolean z;
        boolean z2;
        Canvas canvas2;
        float f;
        it0 it0VarZ = n92Var.H0().z();
        v63 v63Var2 = (v63) n92Var.H0().Z;
        x63 x63Var = v63Var.a;
        if (v63Var.s) {
            return;
        }
        long j2 = v63Var.h;
        Canvas canvasB = xf.b(it0VarZ);
        boolean zIsHardwareAccelerated = canvasB.isHardwareAccelerated();
        if (!zIsHardwareAccelerated) {
            long j3 = v63Var.t;
            float f2 = (int) (j3 >> 32);
            float f3 = f2 - v63Var.v;
            float f4 = (int) (j3 & 4294967295L);
            float f5 = f4 - v63Var.w;
            long j4 = v63Var.u;
            float f6 = f2 + ((int) (j4 >> 32)) + v63Var.x;
            float f7 = f4 + ((int) (j4 & 4294967295L)) + v63Var.y;
            float fU = x63Var.u();
            s81 s81VarD = x63Var.D();
            int iW = x63Var.w();
            if (fU >= 1.0f && iW == 3 && s81VarD == null) {
                canvas2 = canvasB;
                if (x63Var.C() != 1) {
                    canvas2.save();
                    f = f3;
                    canvasB = canvas2;
                }
                canvasB.translate(f, f5);
                Matrix matrixR = x63Var.R();
                matrixR.preTranslate(v63Var.v, v63Var.w);
                canvasB.concat(matrixR);
                long j5 = v63Var.h;
                float f8 = v63Var.v;
                v63Var.h = dy5.e(j5, (Float.floatToRawIntBits(v63Var.w) & 4294967295L) | (Float.floatToRawIntBits(f8) << 32));
            } else {
                canvas2 = canvasB;
            }
            cd9 cd9VarJ = v63Var.p;
            if (cd9VarJ == null) {
                cd9VarJ = yd5.j();
                v63Var.p = cd9VarJ;
            }
            cd9VarJ.r(fU);
            cd9VarJ.s(iW);
            cd9VarJ.u(s81VarD);
            Paint paint = (Paint) cd9VarJ.Z;
            f = f3;
            canvasB = canvas2;
            canvasB.saveLayer(f, f5, f6, f7, paint);
            canvasB.translate(f, f5);
            Matrix matrixR2 = x63Var.R();
            matrixR2.preTranslate(v63Var.v, v63Var.w);
            canvasB.concat(matrixR2);
            long j52 = v63Var.h;
            float f82 = v63Var.v;
            v63Var.h = dy5.e(j52, (Float.floatToRawIntBits(v63Var.w) & 4294967295L) | (Float.floatToRawIntBits(f82) << 32));
        }
        v63Var.a();
        if (!x63Var.F()) {
            try {
                v63Var.a.U(v63Var.b, v63Var.c, v63Var, v63Var.e);
            } catch (Throwable unused) {
            }
        }
        boolean z3 = x63Var.S() > 0.0f;
        if (z3) {
            it0VarZ.t();
        }
        boolean z4 = !zIsHardwareAccelerated && v63Var.A;
        if (z4) {
            it0VarZ.i();
            m52 m52VarD = v63Var.d();
            if (m52VarD instanceof u26) {
                it0.r(it0VarZ, ((u26) m52VarD).f);
            } else if (m52VarD instanceof v26) {
                sj sjVarA = v63Var.m;
                if (sjVarA != null) {
                    sjVarA.k();
                } else {
                    sjVarA = vj.a();
                    v63Var.m = sjVarA;
                }
                sj.c(sjVarA, ((v26) m52VarD).f);
                it0VarZ.l(sjVarA);
            } else {
                if (!(m52VarD instanceof t26)) {
                    k91.d();
                    return;
                }
                it0VarZ.l(((t26) m52VarD).f);
            }
        }
        if (v63Var2 != null) {
            fl flVar = v63Var2.r;
            if (!flVar.X) {
                fq3.a("Only add dependencies during a tracking");
            }
            uq5 uq5Var = (uq5) flVar.h0;
            if (uq5Var != null) {
                uq5Var.a(v63Var);
            } else if (((v63) flVar.Y) != null) {
                uq5 uq5Var2 = lp7.a;
                uq5 uq5Var3 = new uq5();
                v63 v63Var3 = (v63) flVar.Y;
                v63Var3.getClass();
                uq5Var3.a(v63Var3);
                uq5Var3.a(v63Var);
                flVar.h0 = uq5Var3;
                flVar.Y = null;
            } else {
                flVar.Y = v63Var;
            }
            uq5 uq5Var4 = (uq5) flVar.i0;
            if (uq5Var4 != null) {
                z2 = !uq5Var4.l(v63Var);
            } else if (((v63) flVar.Z) != v63Var) {
                z2 = true;
            } else {
                flVar.Z = null;
                z2 = false;
            }
            if (z2) {
                v63Var.q++;
            }
        }
        if (((wf) it0VarZ).a.isHardwareAccelerated()) {
            j = j2;
            canvas = canvasB;
            z = z3;
            x63Var.B(it0VarZ);
        } else {
            lt0 lt0Var = v63Var.o;
            if (lt0Var == null) {
                lt0Var = new lt0();
                v63Var.o = lt0Var;
            }
            eq eqVar = lt0Var.Y;
            r02 r02Var = v63Var.b;
            y64 y64Var = v63Var.c;
            long jE0 = y32.e0(v63Var.u);
            r02 r02VarC = eqVar.C();
            y64 y64VarE = eqVar.E();
            canvas = canvasB;
            it0 it0VarZ2 = eqVar.z();
            j = j2;
            long jF = eqVar.F();
            z = z3;
            v63 v63Var4 = (v63) eqVar.Z;
            eqVar.P(r02Var);
            eqVar.Q(y64Var);
            eqVar.O(it0VarZ);
            eqVar.R(jE0);
            eqVar.Z = v63Var;
            it0VarZ.i();
            try {
                v63Var.c(lt0Var);
            } finally {
                it0VarZ.q();
                eqVar.P(r02VarC);
                eqVar.Q(y64VarE);
                eqVar.O(it0VarZ2);
                eqVar.R(jF);
                eqVar.Z = v63Var4;
            }
        }
        if (z4) {
            it0VarZ.q();
        }
        if (z) {
            it0VarZ.j();
        }
        if (!zIsHardwareAccelerated) {
            canvas.restore();
        }
        v63Var.h = j;
    }

    public static Long z(Long l) {
        if (l == null || l.longValue() <= 0) {
            return null;
        }
        return l.longValue() < 100000000000L ? Long.valueOf(l.longValue() * 1000) : l;
    }
}
