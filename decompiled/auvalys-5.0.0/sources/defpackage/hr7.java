package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Base64;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hr7 {
    public static final hr7 a = new hr7();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static volatile Context c;
    public static volatile byte[] d;
    public static volatile boolean e;
    public static volatile Map f;

    static {
        Map map = ir7.a;
        f = ir7.a;
    }

    public final String a() {
        String strC;
        String strF = f();
        if (strF == null || (strC = a.c("api.search")) == null) {
            return null;
        }
        return strF.concat(strC);
    }

    public final String b() {
        String strC = c("ua.app");
        if (strC != null) {
            return zp8.L(strC, "{v}", "5.0.0");
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008b A[Catch: all -> 0x00c9, TRY_ENTER, TryCatch #2 {all -> 0x00c9, blocks: (B:22:0x0037, B:26:0x003f, B:31:0x0046, B:33:0x004e, B:35:0x005e, B:38:0x0065, B:42:0x007a, B:44:0x007d, B:47:0x0083, B:51:0x008b, B:53:0x00b9, B:54:0x00c1, B:58:0x00cc, B:40:0x006c), top: B:82:0x0037 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String c(String str) {
        byte[] bArrDecode;
        String str2;
        Context context;
        byte[] byteArray;
        Signature[] apkContentsSigners;
        String str3 = (String) b.get(str);
        if (str3 != null) {
            return str3;
        }
        String str4 = (String) f.get(str);
        if (str4 != null && (c != null || d != null)) {
            byte[] bArrDigest = d;
            if (bArrDigest == null) {
                if (e || (context = c) == null) {
                    bArrDigest = null;
                } else {
                    synchronized (this) {
                        try {
                            byte[] bArr = d;
                            if (bArr != null) {
                                bArrDigest = bArr;
                            } else if (e) {
                                bArrDigest = null;
                            } else {
                                try {
                                    PackageManager packageManager = context.getPackageManager();
                                    if (Build.VERSION.SDK_INT >= 28) {
                                        SigningInfo signingInfo = packageManager.getPackageInfo(context.getPackageName(), 134217728).signingInfo;
                                        apkContentsSigners = (signingInfo == null || signingInfo.hasMultipleSigners()) ? null : signingInfo.getApkContentsSigners();
                                    } else {
                                        apkContentsSigners = packageManager.getPackageInfo(context.getPackageName(), 64).signatures;
                                    }
                                } catch (Exception unused) {
                                }
                                if (apkContentsSigners == null) {
                                    byteArray = null;
                                    if (byteArray == null) {
                                        byte[] bytes = "7c2cfaa26f91590d1c198e60abded7fd".getBytes(cx0.a);
                                        bytes.getClass();
                                        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                        messageDigest.update(new byte[][]{byteArray}[0]);
                                        byte[] bArrDigest2 = messageDigest.digest();
                                        bArrDigest2.getClass();
                                        byte[][] bArr2 = {bytes, bArrDigest2};
                                        MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                                        for (int i = 0; i < 2; i++) {
                                            messageDigest2.update(bArr2[i]);
                                        }
                                        bArrDigest = messageDigest2.digest();
                                        bArrDigest.getClass();
                                    } else {
                                        bArrDigest = null;
                                    }
                                    d = bArrDigest;
                                    e = true;
                                } else {
                                    Signature signature = apkContentsSigners.length == 1 ? apkContentsSigners[0] : null;
                                    if (signature != null) {
                                        byteArray = signature.toByteArray();
                                    }
                                    if (byteArray == null) {
                                    }
                                    d = bArrDigest;
                                    e = true;
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
            if (bArrDigest != null) {
                try {
                    bArrDecode = Base64.getDecoder().decode(str4);
                } catch (IllegalArgumentException | GeneralSecurityException unused2) {
                }
                if (bArrDecode.length < 28) {
                    str2 = null;
                    if (str2 != null) {
                        b.put(str, str2);
                        return str2;
                    }
                    sj8 sj8Var = gr7.a;
                    if (!gr7.c) {
                        sj8 sj8Var2 = gr7.a;
                        Boolean bool = Boolean.TRUE;
                        sj8Var2.getClass();
                        sj8Var2.n(null, bool);
                    }
                } else {
                    Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                    cipher.init(2, new SecretKeySpec(bArrDigest, "AES"), new GCMParameterSpec(128, bArrDecode, 0, 12));
                    Charset charset = cx0.a;
                    byte[] bytes2 = str.getBytes(charset);
                    bytes2.getClass();
                    cipher.updateAAD(bytes2);
                    byte[] bArrDoFinal = cipher.doFinal(bArrDecode, 12, bArrDecode.length - 12);
                    bArrDoFinal.getClass();
                    str2 = new String(bArrDoFinal, charset);
                    if (str2 != null) {
                    }
                }
            } else {
                str2 = null;
                if (str2 != null) {
                }
            }
        }
        return null;
    }

    public final String d() {
        return c("ua.plain");
    }

    public final String e() {
        String strC;
        String strF = f();
        if (strF == null || (strC = a.c("link.room")) == null) {
            return null;
        }
        return strF.concat(strC);
    }

    public final String f() {
        String strC = c("server.base");
        if (strC != null) {
            return rp8.G0(strC, '/');
        }
        return null;
    }

    public final String g() {
        String strF = f();
        if (strF != null) {
            return rp8.u0(strF, "://", strF);
        }
        return null;
    }
}
