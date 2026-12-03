package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class lc4 {
    public static final qm3 a = qm3.n("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");

    public static m85 a(fc5 fc5Var, Bitmap bitmap) {
        pb5 pb5VarI = i(fc5Var, bitmap);
        wc5 wc5Var = fc5Var.d;
        Boolean bool = wc5Var.r;
        int i = (bool == null || !bool.booleanValue()) ? 0 : 1;
        Boolean bool2 = wc5Var.s;
        if (bool2 != null && bool2.booleanValue()) {
            i |= 2;
        }
        return new m85(pb5VarI, i);
    }

    public static long b(zg6 zg6Var, xc5 xc5Var, long j) {
        long j2 = zg6Var == null ? 0L : zg6Var.Z;
        long jC = c(zg6Var, xc5Var, j);
        long jD = d(xc5Var);
        return jD == -9223372036854775807L ? Math.max(jC, j2) : ao9.i(j2, jC, jD);
    }

    public static long c(zg6 zg6Var, xc5 xc5Var, long j) {
        if (zg6Var == null) {
            return 0L;
        }
        long jMax = zg6Var.Y;
        if (zg6Var.X == 3) {
            jMax = Math.max(0L, jMax + ((long) (zg6Var.h0 * ((j == -9223372036854775807L ? null : Long.valueOf(j)) != null ? r4.longValue() : SystemClock.elapsedRealtime() - zg6Var.l0))));
        }
        long j2 = jMax;
        long jD = d(xc5Var);
        return jD == -9223372036854775807L ? Math.max(0L, j2) : ao9.i(j2, 0L, jD);
    }

    public static long d(xc5 xc5Var) {
        if (xc5Var == null || !xc5Var.X.containsKey("android.media.metadata.DURATION")) {
            return -9223372036854775807L;
        }
        long jA = xc5Var.a("android.media.metadata.DURATION");
        if (jA <= 0) {
            return -9223372036854775807L;
        }
        return jA;
    }

    public static long e(int i) {
        switch (i) {
            case 0:
                return 0L;
            case 1:
                return 1L;
            case 2:
                return 2L;
            case 3:
                return 3L;
            case 4:
                return 4L;
            case 5:
                return 5L;
            case 6:
                return 6L;
            default:
                qi0.n(u06.k(i, "Unrecognized FolderType: "));
                return 0L;
        }
    }

    public static int f(long j) {
        if (j == 0) {
            return 0;
        }
        if (j == 1) {
            return 1;
        }
        if (j == 2) {
            return 2;
        }
        if (j == 3) {
            return 3;
        }
        if (j == 4) {
            return 4;
        }
        if (j == 5) {
            return 5;
        }
        return j == 6 ? 6 : 0;
    }

    public static int g(int i) {
        if (i == -110) {
            return 8;
        }
        if (i == -109) {
            return 11;
        }
        if (i == -6) {
            return 2;
        }
        if (i == -2) {
            return 1;
        }
        if (i == 1) {
            return 10;
        }
        switch (i) {
            case -107:
                return 9;
            case -106:
                return 7;
            case -105:
                return 6;
            case -104:
                return 5;
            case -103:
                return 4;
            case -102:
                return 3;
            default:
                return 0;
        }
    }

    public static hc5 h(Context context, Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        try {
            bundle.setClassLoader(context.getClassLoader());
            int i = bundle.getInt("androidx.media.MediaBrowserCompat.Extras.KEY_ROOT_CHILDREN_SUPPORTED_FLAGS", -1);
            if (i >= 0) {
                bundle.remove("androidx.media.MediaBrowserCompat.Extras.KEY_ROOT_CHILDREN_SUPPORTED_FLAGS");
                boolean z = true;
                if (i != 1) {
                    z = false;
                }
                bundle.putBoolean("androidx.media3.session.LibraryParams.Extras.KEY_ROOT_CHILDREN_BROWSABLE_ONLY", z);
            }
            Bundle bundle2 = Bundle.EMPTY;
            return new hc5(bundle, bundle.getBoolean("android.service.media.extra.RECENT"), bundle.getBoolean("android.service.media.extra.OFFLINE"), bundle.getBoolean("android.service.media.extra.SUGGESTED"));
        } catch (Exception unused) {
            Bundle bundle3 = Bundle.EMPTY;
            return new hc5(bundle, false, false, false);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static pb5 i(fc5 fc5Var, Bitmap bitmap) {
        int i;
        CharSequence charSequence;
        String str = fc5Var.a.equals("") ? null : fc5Var.a;
        wc5 wc5Var = fc5Var.d;
        Bitmap bitmap2 = bitmap != null ? bitmap : null;
        Bundle bundle = wc5Var.J;
        CharSequence charSequence2 = wc5Var.a;
        CharSequence charSequence3 = wc5Var.g;
        CharSequence charSequence4 = wc5Var.f;
        fm3 fm3Var = wc5Var.K;
        Integer num = wc5Var.I;
        Integer num2 = wc5Var.q;
        if (bundle != null) {
            bundle = new Bundle(bundle);
        }
        boolean z = (num2 == null || num2.intValue() == -1) ? false : true;
        boolean z2 = num != null;
        if (z || z2) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            if (z) {
                num2.getClass();
                i = 0;
                bundle.putLong("android.media.extra.BT_FOLDER_TYPE", e(num2.intValue()));
            } else {
                i = 0;
            }
            if (z2) {
                num.getClass();
                bundle.putLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT", num.intValue());
            }
        } else {
            i = 0;
        }
        if (!fm3Var.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST", new ArrayList<>(fm3Var));
        }
        CharSequence charSequence5 = wc5Var.e;
        if (charSequence5 != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putCharSequence("androidx.media3.mediadescriptioncompat.title", charSequence2);
        } else {
            int i2 = 3;
            CharSequence[] charSequenceArr = new CharSequence[3];
            int i3 = i;
            int i4 = i3;
            while (true) {
                int i5 = 2;
                if (i3 < i2) {
                    String[] strArr = xc5.i0;
                    if (i4 < strArr.length) {
                        int i6 = i4 + 1;
                        String str2 = strArr[i4];
                        str2.getClass();
                        switch (str2.hashCode()) {
                            case -1853648227:
                                if (!str2.equals("android.media.metadata.ARTIST")) {
                                    i5 = -1;
                                    break;
                                } else {
                                    i5 = i;
                                    break;
                                }
                            case -1850878751:
                                if (str2.equals("android.media.metadata.AUTHOR")) {
                                    i5 = 1;
                                    break;
                                }
                                break;
                            case -1224124471:
                                if (!str2.equals("android.media.metadata.WRITER")) {
                                }
                                break;
                            case 194702059:
                                if (str2.equals("android.media.metadata.DISPLAY_SUBTITLE")) {
                                    i5 = 3;
                                    break;
                                }
                                break;
                            case 1058837545:
                                if (str2.equals("android.media.metadata.DISPLAY_DESCRIPTION")) {
                                    i5 = 4;
                                    break;
                                }
                                break;
                            case 1684534006:
                                if (str2.equals("android.media.metadata.COMPOSER")) {
                                    i5 = 5;
                                    break;
                                }
                                break;
                            case 1879671865:
                                if (str2.equals("android.media.metadata.ALBUM")) {
                                    i5 = 6;
                                    break;
                                }
                                break;
                            case 1897146402:
                                if (str2.equals("android.media.metadata.TITLE")) {
                                    i5 = 7;
                                    break;
                                }
                                break;
                            case 1965214221:
                                if (str2.equals("android.media.metadata.ALBUM_ARTIST")) {
                                    i5 = 8;
                                    break;
                                }
                                break;
                        }
                        switch (i5) {
                            case 0:
                                charSequence = wc5Var.b;
                                break;
                            case 1:
                            default:
                                charSequence = null;
                                break;
                            case 2:
                                charSequence = wc5Var.A;
                                break;
                            case 3:
                                charSequence = charSequence4;
                                break;
                            case 4:
                                charSequence = charSequence3;
                                break;
                            case 5:
                                charSequence = wc5Var.B;
                                break;
                            case 6:
                                charSequence = wc5Var.c;
                                break;
                            case 7:
                                charSequence = charSequence2;
                                break;
                            case 8:
                                charSequence = wc5Var.d;
                                break;
                        }
                        if (!TextUtils.isEmpty(charSequence)) {
                            charSequenceArr[i3] = charSequence;
                            i3++;
                        }
                        i4 = i6;
                        i2 = 3;
                    }
                }
            }
            charSequence5 = charSequenceArr[i];
            charSequence4 = charSequenceArr[1];
            charSequence3 = charSequenceArr[2];
        }
        return new pb5(str, charSequence5, charSequence4, charSequence3, bitmap2, wc5Var.n, bundle, fc5Var.f.a);
    }

    public static fc5 j(pb5 pb5Var) throws IOException {
        pb5Var.getClass();
        String str = pb5Var.X;
        ub5 ub5Var = new ub5();
        xb5 xb5Var = new xb5();
        List list = Collections.EMPTY_LIST;
        xt2 xt2Var = fm3.Y;
        jd7 jd7Var = jd7.i0;
        zb5 zb5Var = new zb5();
        cc5 cc5Var = cc5.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        z44 z44Var = new z44((byte) 3);
        z44Var.Y = pb5Var.m0;
        cc5 cc5Var2 = new cc5(z44Var);
        wc5 wc5VarL = l(pb5Var, 0);
        w02.L(((Uri) xb5Var.e) == null || ((UUID) xb5Var.d) != null);
        wb5 wb5Var = new wb5(ub5Var);
        ac5 ac5Var = new ac5(zb5Var);
        if (wc5VarL == null) {
            wc5VarL = wc5.L;
        }
        return new fc5(str2, wb5Var, null, ac5Var, wc5VarL, cc5Var2);
    }

    public static fc5 k(String str, xc5 xc5Var, int i) throws IOException {
        cc5 cc5Var;
        ub5 ub5Var = new ub5();
        xb5 xb5Var = new xb5();
        List list = Collections.EMPTY_LIST;
        xt2 xt2Var = fm3.Y;
        jd7 jd7Var = jd7.i0;
        zb5 zb5Var = new zb5();
        cc5 cc5Var2 = cc5.d;
        if (str == null) {
            str = null;
        }
        CharSequence charSequence = xc5Var.X.getCharSequence("android.media.metadata.MEDIA_URI");
        String string = charSequence != null ? charSequence.toString() : null;
        if (string != null) {
            z44 z44Var = new z44((byte) 3);
            z44Var.Y = Uri.parse(string);
            cc5Var = new cc5(z44Var);
        } else {
            cc5Var = cc5Var2;
        }
        wc5 wc5VarM = m(xc5Var, i);
        w02.L(((Uri) xb5Var.e) == null || ((UUID) xb5Var.d) != null);
        if (str == null) {
            str = "";
        }
        String str2 = str;
        wb5 wb5Var = new wb5(ub5Var);
        ac5 ac5Var = new ac5(zb5Var);
        if (wc5VarM == null) {
            wc5VarM = wc5.L;
        }
        return new fc5(str2, wb5Var, null, ac5Var, wc5VarM, cc5Var);
    }

    public static wc5 l(pb5 pb5Var, int i) throws IOException {
        m67 m67Var;
        byte[] bArr;
        if (pb5Var == null) {
            return wc5.L;
        }
        CharSequence charSequence = pb5Var.Y;
        vc5 vc5Var = new vc5();
        vc5Var.f = pb5Var.Z;
        vc5Var.g = pb5Var.h0;
        vc5Var.n = pb5Var.k0;
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                m67Var = new m67(-1.0f, i);
                break;
            default:
                m67Var = null;
                break;
        }
        vc5Var.i = q(m67Var);
        Bitmap bitmap = pb5Var.i0;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (pb5Var.j0 == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                        pb5Var.j0 = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                    } finally {
                    }
                } catch (IOException e) {
                    r55.q0("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = pb5Var.j0;
        }
        if (bArr != null) {
            vc5Var.b(bArr, 3);
        }
        Bundle bundle = pb5Var.l0;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : null;
        if (bundle2 != null && bundle2.containsKey("android.media.extra.BT_FOLDER_TYPE")) {
            vc5Var.q = Integer.valueOf(f(bundle2.getLong("android.media.extra.BT_FOLDER_TYPE")));
            bundle2.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        vc5Var.r = Boolean.FALSE;
        if (bundle2 != null && bundle2.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            vc5Var.H = Integer.valueOf((int) bundle2.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle2.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle2 != null && bundle2.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle2.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            vc5Var.J = fm3.k(fm3.k(stringArrayList));
        }
        if (bundle2 == null || !bundle2.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            vc5Var.a = charSequence;
        } else {
            vc5Var.a = bundle2.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            vc5Var.e = charSequence;
            bundle2.remove("androidx.media3.mediadescriptioncompat.title");
        }
        if (bundle2 != null && !bundle2.isEmpty()) {
            vc5Var.I = bundle2;
        }
        vc5Var.s = Boolean.TRUE;
        return new wc5(vc5Var);
    }

    public static wc5 m(xc5 xc5Var, int i) throws IOException {
        CharSequence charSequence;
        CharSequence charSequence2;
        m67 m67VarA;
        m67 m67VarA2;
        m67 m67Var;
        String string;
        if (xc5Var == null) {
            return wc5.L;
        }
        Bundle bundle = xc5Var.X;
        vc5 vc5Var = new vc5();
        CharSequence charSequence3 = bundle.getCharSequence("android.media.metadata.DISPLAY_TITLE");
        if (charSequence3 != null) {
            charSequence2 = bundle.getCharSequence("android.media.metadata.DISPLAY_SUBTITLE");
            charSequence = bundle.getCharSequence("android.media.metadata.DISPLAY_DESCRIPTION");
        } else {
            CharSequence[] charSequenceArr = new CharSequence[3];
            int i2 = 0;
            int i3 = 0;
            while (i2 < 3) {
                String[] strArr = xc5.i0;
                if (i3 >= strArr.length) {
                    break;
                }
                int i4 = i3 + 1;
                CharSequence charSequence4 = bundle.getCharSequence(strArr[i3]);
                if (!TextUtils.isEmpty(charSequence4)) {
                    charSequenceArr[i2] = charSequence4;
                    i2++;
                }
                i3 = i4;
            }
            CharSequence charSequence5 = charSequenceArr[0];
            CharSequence charSequence6 = charSequenceArr[1];
            charSequence = charSequenceArr[2];
            charSequence3 = charSequence5;
            charSequence2 = charSequence6;
        }
        CharSequence charSequence7 = bundle.getCharSequence("android.media.metadata.TITLE");
        if (charSequence7 == null) {
            charSequence7 = charSequence3;
        }
        vc5Var.a = charSequence7;
        vc5Var.e = charSequence3;
        vc5Var.f = charSequence2;
        vc5Var.g = charSequence;
        vc5Var.b = bundle.getCharSequence("android.media.metadata.ARTIST");
        vc5Var.c = bundle.getCharSequence("android.media.metadata.ALBUM");
        vc5Var.d = bundle.getCharSequence("android.media.metadata.ALBUM_ARTIST");
        byte[] bArr = null;
        try {
            m67VarA = m67.a(bundle.getParcelable("android.media.metadata.RATING"));
        } catch (Exception e) {
            r55.q0("MediaMetadata", "Failed to retrieve a key as Rating.", e);
            m67VarA = null;
        }
        vc5Var.j = q(m67VarA);
        if (bundle.containsKey("android.media.metadata.DURATION")) {
            long jA = xc5Var.a("android.media.metadata.DURATION");
            if (jA >= 0) {
                vc5Var.c(Long.valueOf(jA));
            }
        }
        try {
            m67VarA2 = m67.a(bundle.getParcelable("android.media.metadata.USER_RATING"));
        } catch (Exception e2) {
            r55.q0("MediaMetadata", "Failed to retrieve a key as Rating.", e2);
            m67VarA2 = null;
        }
        l67 l67VarQ = q(m67VarA2);
        if (l67VarQ != null) {
            vc5Var.i = l67VarQ;
        } else {
            switch (i) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    m67Var = new m67(-1.0f, i);
                    break;
                default:
                    m67Var = null;
                    break;
            }
            vc5Var.i = q(m67Var);
        }
        if (bundle.containsKey("android.media.metadata.YEAR")) {
            vc5Var.t = Integer.valueOf((int) xc5Var.a("android.media.metadata.YEAR"));
        }
        String[] strArr2 = {"android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.ART_URI"};
        int i5 = 0;
        while (true) {
            if (i5 < 3) {
                String str = strArr2[i5];
                if (bundle.containsKey(str)) {
                    CharSequence charSequence8 = bundle.getCharSequence(str);
                    if (charSequence8 != null) {
                        string = charSequence8.toString();
                    }
                } else {
                    i5++;
                }
            }
        }
        string = null;
        Uri uri = string != null ? Uri.parse(string) : null;
        if (uri != null) {
            vc5Var.n = uri;
        }
        Bitmap bitmapB = xc5Var.b();
        if (bitmapB != null) {
            if (xc5Var.Z == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bitmapB.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                        xc5Var.Z = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                    } finally {
                    }
                } catch (IOException e3) {
                    r55.q0("MediaMetadata", "Failed to compress MediaMetadataCompat artwork", e3);
                }
            }
            bArr = xc5Var.Z;
        }
        if (bArr != null) {
            vc5Var.b(bArr, 3);
        }
        boolean zContainsKey = bundle.containsKey("android.media.metadata.BT_FOLDER_TYPE");
        vc5Var.r = Boolean.valueOf(zContainsKey);
        if (zContainsKey) {
            vc5Var.q = Integer.valueOf(f(xc5Var.a("android.media.metadata.BT_FOLDER_TYPE")));
        }
        if (bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            vc5Var.H = Integer.valueOf((int) xc5Var.a("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
        }
        vc5Var.s = Boolean.TRUE;
        Bundle bundle2 = new Bundle(bundle);
        jj9 it = a.iterator();
        while (it.hasNext()) {
            bundle2.remove((String) it.next());
        }
        if (!bundle2.isEmpty()) {
            vc5Var.I = bundle2;
        }
        return new wc5(vc5Var);
    }

    public static xc5 n(wc5 wc5Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        cj4 cj4Var = new cj4((byte) 13);
        cj4Var.J("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = wc5Var.a;
        Bundle bundle = wc5Var.J;
        Integer num = wc5Var.q;
        Uri uri2 = wc5Var.n;
        if (charSequence != null) {
            cj4Var.K(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = wc5Var.e;
        if (charSequence2 != null) {
            cj4Var.K(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = wc5Var.f;
        if (charSequence3 != null) {
            cj4Var.K(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = wc5Var.g;
        if (charSequence4 != null) {
            cj4Var.K(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = wc5Var.b;
        if (charSequence5 != null) {
            cj4Var.K(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = wc5Var.c;
        if (charSequence6 != null) {
            cj4Var.K(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = wc5Var.d;
        if (charSequence7 != null) {
            cj4Var.K(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        if (wc5Var.u != null) {
            cj4Var.H("android.media.metadata.YEAR", r7.intValue());
        }
        CharSequence charSequence8 = wc5Var.A;
        if (charSequence8 != null) {
            cj4Var.K(charSequence8, "android.media.metadata.WRITER");
        }
        CharSequence charSequence9 = wc5Var.B;
        if (charSequence9 != null) {
            cj4Var.K(charSequence9, "android.media.metadata.COMPOSER");
        }
        if (uri != null) {
            cj4Var.J("android.media.metadata.MEDIA_URI", uri.toString());
        }
        if (uri2 != null) {
            cj4Var.J("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            cj4Var.J("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            cj4Var.J("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            cj4Var.G("android.media.metadata.DISPLAY_ICON", bitmap);
            cj4Var.G("android.media.metadata.ALBUM_ART", bitmap);
        }
        if (num != null && num.intValue() != -1) {
            cj4Var.H("android.media.metadata.BT_FOLDER_TYPE", e(num.intValue()));
        }
        if (j == -9223372036854775807L && (l = wc5Var.h) != null) {
            j = l.longValue();
        }
        if (j == -9223372036854775807L) {
            j = -1;
        }
        cj4Var.H("android.media.metadata.DURATION", j);
        m67 m67VarR = r(wc5Var.i);
        if (m67VarR != null) {
            cj4Var.I("android.media.metadata.USER_RATING", m67VarR);
        }
        m67 m67VarR2 = r(wc5Var.j);
        if (m67VarR2 != null) {
            cj4Var.I("android.media.metadata.RATING", m67VarR2);
        }
        if (wc5Var.I != null) {
            cj4Var.H("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT", r6.intValue());
        }
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj == null || (obj instanceof CharSequence)) {
                    cj4Var.K((CharSequence) obj, str2);
                } else if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                    cj4Var.H(str2, ((Number) obj).longValue());
                }
            }
        }
        return new xc5((Bundle) cj4Var.X);
    }

    public static vf6 o(zg6 zg6Var, Context context) {
        if (zg6Var != null) {
            int i = zg6Var.j0;
            if (zg6Var.X == 7) {
                CharSequence charSequenceX = zg6Var.k0;
                if (charSequenceX == null) {
                    charSequenceX = x(t(i), context);
                }
                Bundle bundle = zg6Var.o0;
                String string = charSequenceX != null ? charSequenceX.toString() : null;
                int iT = t(i);
                if (iT == -5) {
                    iT = 2000;
                } else if (iT == -1) {
                    iT = 1000;
                }
                int i2 = iT;
                if (bundle == null) {
                    bundle = Bundle.EMPTY;
                }
                return new vf6(string, null, i2, bundle, SystemClock.elapsedRealtime());
            }
        }
        return null;
    }

    public static int p(int i) {
        if (i == 0) {
            return 0;
        }
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                r55.p0("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                return 0;
            }
        }
        return i2;
    }

    public static l67 q(m67 m67Var) {
        if (m67Var == null) {
            return null;
        }
        float f = m67Var.Y;
        int i = m67Var.X;
        switch (i) {
            case 1:
                if (m67Var.c()) {
                    return new j93(i == 1 && f == 1.0f);
                }
                return new j93();
            case 2:
                if (m67Var.c()) {
                    return new b99(i == 2 && f == 1.0f);
                }
                return new b99();
            case 3:
                return m67Var.c() ? new cj8(m67Var.b(), 3) : new cj8(3);
            case 4:
                return m67Var.c() ? new cj8(m67Var.b(), 4) : new cj8(4);
            case 5:
                return m67Var.c() ? new cj8(m67Var.b(), 5) : new cj8(5);
            case 6:
                if (!m67Var.c()) {
                    return new ya6();
                }
                if (i != 6 || !m67Var.c()) {
                    f = -1.0f;
                }
                return new ya6(f);
            default:
                return null;
        }
    }

    public static m67 r(l67 l67Var) {
        if (l67Var != null) {
            int iW = w(l67Var);
            if (!l67Var.b()) {
                switch (iW) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new m67(-1.0f, iW);
                    default:
                        return null;
                }
            }
            switch (iW) {
                case 1:
                    return new m67(((j93) l67Var).c ? 1.0f : 0.0f, 1);
                case 2:
                    return new m67(((b99) l67Var).c ? 1.0f : 0.0f, 2);
                case 3:
                case 4:
                case 5:
                    return m67.e(((cj8) l67Var).c, iW);
                case 6:
                    return m67.d(((ya6) l67Var).b);
            }
        }
        return null;
    }

    public static int s(int i) {
        if (i == -1 || i == 0) {
            return 0;
        }
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2 && i != 3) {
                r55.p0("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i + " was converted to `Player.REPEAT_MODE_OFF`");
                return 0;
            }
        }
        return i2;
    }

    public static int t(int i) {
        switch (i) {
            case 1:
                return -2;
            case 2:
                return -6;
            case 3:
                return -102;
            case 4:
                return -103;
            case 5:
                return -104;
            case 6:
                return -105;
            case 7:
                return -106;
            case 8:
                return -110;
            case 9:
                return -107;
            case DictionaryEntry.BASE_FORM /* 10 */:
                return 1;
            case DictionaryEntry.READING /* 11 */:
                return -109;
            default:
                return -1;
        }
    }

    public static boolean u(int i) {
        if (i == -1 || i == 0) {
            return false;
        }
        if (i == 1 || i == 2) {
            return true;
        }
        qi0.n(u06.k(i, "Unrecognized ShuffleMode: "));
        return false;
    }

    public static void v(tk4 tk4Var) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        long j = 3000;
        while (true) {
            try {
                try {
                    tk4Var.get(j, TimeUnit.MILLISECONDS);
                    if (z) {
                        return;
                    } else {
                        return;
                    }
                } catch (InterruptedException unused) {
                    z = true;
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    if (jElapsedRealtime2 >= 3000) {
                        throw new TimeoutException();
                    }
                    j = 3000 - jElapsedRealtime2;
                }
            } finally {
                if (z) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public static int w(l67 l67Var) {
        if (l67Var instanceof j93) {
            return 1;
        }
        if (l67Var instanceof b99) {
            return 2;
        }
        if (!(l67Var instanceof cj8)) {
            return l67Var instanceof ya6 ? 6 : 0;
        }
        int i = ((cj8) l67Var).b;
        int i2 = 3;
        if (i != 3) {
            i2 = 4;
            if (i != 4) {
                i2 = 5;
                if (i != 5) {
                    return 0;
                }
            }
        }
        return i2;
    }

    public static String x(int i, Context context) {
        if (i == -100) {
            return context.getString(R.string.error_message_disconnected);
        }
        if (i == 1) {
            return context.getString(R.string.error_message_info_cancelled);
        }
        if (i == -6) {
            return context.getString(R.string.error_message_not_supported);
        }
        if (i == -5) {
            return context.getString(R.string.error_message_io);
        }
        if (i == -4) {
            return context.getString(R.string.error_message_permission_denied);
        }
        if (i == -3) {
            return context.getString(R.string.error_message_bad_value);
        }
        if (i == -2) {
            return context.getString(R.string.error_message_invalid_state);
        }
        switch (i) {
            case -110:
                return context.getString(R.string.error_message_content_already_playing);
            case -109:
                return context.getString(R.string.error_message_end_of_playlist);
            case -108:
                return context.getString(R.string.error_message_setup_required);
            case -107:
                return context.getString(R.string.error_message_skip_limit_reached);
            case -106:
                return context.getString(R.string.error_message_not_available_in_region);
            case -105:
                return context.getString(R.string.error_message_parental_control_restricted);
            case -104:
                return context.getString(R.string.error_message_concurrent_stream_limit);
            case -103:
                return context.getString(R.string.error_message_premium_account_required);
            case -102:
                return context.getString(R.string.error_message_authentication_expired);
            default:
                return context.getString(R.string.error_message_fallback);
        }
    }

    public static boolean y(long j, long j2) {
        return (j & j2) != 0;
    }
}
