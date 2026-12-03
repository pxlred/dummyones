package defpackage;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ai8 {
    public final File a;
    public final File b;
    public final or5 c;
    public final sj8 d;
    public final y67 e;
    public volatile String f;
    public volatile String g;

    public ai8(Context context) {
        File file = new File(context.getApplicationContext().getNoBackupFilesDir(), "spotify");
        this.a = file;
        File file2 = new File(file, "session.bin");
        this.b = file2;
        this.c = new or5();
        sj8 sj8VarK = k75.k(Boolean.valueOf(file2.exists() && file2.length() > 0));
        this.d = sj8VarK;
        this.e = s22.k(sj8VarK);
    }

    public static byte[] c(String str) {
        Object tg7Var;
        Cipher cipher;
        byte[] iv;
        try {
            cipher = Cipher.getInstance("AES/GCM/NoPadding");
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            KeyStore.Entry entry = keyStore.getEntry("auvalys_spotify_session", null);
            KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
            SecretKey secretKey = secretKeyEntry != null ? secretKeyEntry.getSecretKey() : null;
            if (secretKey == null) {
                secretKey = e();
            }
            cipher.init(1, secretKey);
            iv = cipher.getIV();
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (iv.length != 12) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        byte[] bArrV0 = rt.V0(new byte[]{1}, iv);
        byte[] bytes = str.getBytes(cx0.a);
        bytes.getClass();
        byte[] bArrDoFinal = cipher.doFinal(bytes);
        bArrDoFinal.getClass();
        tg7Var = rt.V0(bArrV0, bArrDoFinal);
        return (byte[]) (tg7Var instanceof tg7 ? null : tg7Var);
    }

    public static SecretKey e() throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder("auvalys_spotify_session", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build());
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        secretKeyGenerateKey.getClass();
        return secretKeyGenerateKey;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v8, types: [mr5] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [mr5] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v9, types: [mr5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fk1 fk1Var) {
        wh8 wh8Var;
        or5 or5Var;
        Throwable th;
        ?? r8;
        String str;
        if (fk1Var instanceof wh8) {
            wh8Var = (wh8) fk1Var;
            int i = wh8Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                wh8Var.k0 = i - Integer.MIN_VALUE;
            } else {
                wh8Var = new wh8(this, fk1Var);
            }
        }
        Object obj = wh8Var.i0;
        jm1 jm1Var = jm1.X;
        int i2 = wh8Var.k0;
        ek1 ek1Var = null;
        try {
            if (i2 == 0) {
                x32.R(obj);
                or5Var = this.c;
                wh8Var.h0 = or5Var;
                wh8Var.k0 = 1;
                if (or5Var.d(wh8Var) != jm1Var) {
                }
                return jm1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                r8 = wh8Var.h0;
                try {
                    x32.R(obj);
                    r8 = r8;
                    str = (String) obj;
                    or5Var = r8;
                    or5Var.j(null);
                    return str;
                } catch (Throwable th2) {
                    th = th2;
                    r8.j(null);
                    throw th;
                }
            }
            ?? r2 = wh8Var.h0;
            x32.R(obj);
            or5Var = r2;
            str = this.f;
            if (str != null) {
                or5Var.j(null);
                return str;
            }
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            xh8 xh8Var = new xh8(this, ek1Var, (byte) 0);
            wh8Var.h0 = or5Var;
            wh8Var.k0 = 2;
            Object objX0 = rr5.x0(mw1Var, xh8Var, wh8Var);
            if (objX0 != jm1Var) {
                or5 or5Var2 = or5Var;
                obj = objX0;
                r8 = or5Var2;
                str = (String) obj;
                or5Var = r8;
                or5Var.j(null);
                return str;
            }
            return jm1Var;
        } catch (Throwable th3) {
            or5 or5Var3 = or5Var;
            th = th3;
            r8 = or5Var3;
            r8.j(null);
            throw th;
        }
    }

    public final void b() {
        this.f = null;
        this.g = null;
        try {
            this.b.delete();
        } catch (Throwable unused) {
        }
        this.d.n(null, Boolean.FALSE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r1v4, types: [mr5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fk1 fk1Var) throws Throwable {
        yh8 yh8Var;
        or5 or5Var;
        Throwable th;
        mr5 mr5Var;
        if (fk1Var instanceof yh8) {
            yh8Var = (yh8) fk1Var;
            int i = yh8Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                yh8Var.k0 = i - Integer.MIN_VALUE;
            } else {
                yh8Var = new yh8(this, fk1Var);
            }
        }
        Object obj = yh8Var.i0;
        int i2 = yh8Var.k0;
        byte b = 1;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        try {
            if (i2 == 0) {
                x32.R(obj);
                or5Var = this.c;
                yh8Var.h0 = or5Var;
                yh8Var.k0 = 1;
                if (or5Var.d(yh8Var) != jm1Var) {
                }
                return jm1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mr5Var = yh8Var.h0;
                try {
                    x32.R(obj);
                    mr5Var.j(null);
                    return dj9.a;
                } catch (Throwable th2) {
                    th = th2;
                    mr5Var.j(null);
                    throw th;
                }
            }
            ?? r1 = yh8Var.h0;
            x32.R(obj);
            or5Var = r1;
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            xh8 xh8Var = new xh8(this, ek1Var, b);
            yh8Var.h0 = or5Var;
            yh8Var.k0 = 2;
            if (rr5.x0(mw1Var, xh8Var, yh8Var) != jm1Var) {
                mr5Var = or5Var;
                mr5Var.j(null);
                return dj9.a;
            }
            return jm1Var;
        } catch (Throwable th3) {
            or5 or5Var2 = or5Var;
            th = th3;
            mr5Var = or5Var2;
            mr5Var.j(null);
            throw th;
        }
    }

    public final void f(String str) throws NoSuchAlgorithmException {
        this.f = str;
        str.getClass();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str.getBytes(cx0.a);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        bArrDigest.getClass();
        this.g = i81.Q0(rt.d1(8, bArrDigest), "", null, null, new hg8((byte) 3), 30);
        this.d.n(null, Boolean.TRUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(String str, fk1 fk1Var) {
        zh8 zh8Var;
        String str2;
        mr5 mr5Var;
        Throwable th;
        mr5 mr5Var2;
        if (fk1Var instanceof zh8) {
            zh8Var = (zh8) fk1Var;
            int i = zh8Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                zh8Var.l0 = i - Integer.MIN_VALUE;
            } else {
                zh8Var = new zh8(this, fk1Var);
            }
        }
        Object objX0 = zh8Var.j0;
        int i2 = zh8Var.l0;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        try {
            if (i2 == 0) {
                x32.R(objX0);
                zh8Var.h0 = str;
                or5 or5Var = this.c;
                zh8Var.i0 = or5Var;
                zh8Var.l0 = 1;
                if (or5Var.d(zh8Var) != jm1Var) {
                    str2 = str;
                    mr5Var = or5Var;
                }
                return jm1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mr5Var2 = zh8Var.i0;
                try {
                    x32.R(objX0);
                    Boolean bool = (Boolean) objX0;
                    bool.getClass();
                    mr5Var2.j(null);
                    return bool;
                } catch (Throwable th2) {
                    th = th2;
                    mr5Var2.j(null);
                    throw th;
                }
            }
            mr5Var = zh8Var.i0;
            str2 = zh8Var.h0;
            x32.R(objX0);
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            ht6 ht6Var = new ht6((Object) this, str2, ek1Var, (byte) 11);
            zh8Var.h0 = null;
            zh8Var.i0 = mr5Var;
            zh8Var.l0 = 2;
            objX0 = rr5.x0(mw1Var, ht6Var, zh8Var);
            if (objX0 != jm1Var) {
                mr5Var2 = mr5Var;
                Boolean bool2 = (Boolean) objX0;
                bool2.getClass();
                mr5Var2.j(null);
                return bool2;
            }
            return jm1Var;
        } catch (Throwable th3) {
            mr5 mr5Var3 = mr5Var;
            th = th3;
            mr5Var2 = mr5Var3;
            mr5Var2.j(null);
            throw th;
        }
    }

    public final void h(byte[] bArr) throws IOException {
        File file = this.a;
        file.mkdirs();
        File file2 = new File(file, "session.tmp");
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            fileOutputStream.write(bArr);
            fileOutputStream.getFD().sync();
            fileOutputStream.close();
            File file3 = this.b;
            if (file2.renameTo(file3)) {
                return;
            }
            file3.delete();
            if (file2.renameTo(file3)) {
                return;
            }
            ju1.q("rename failed");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                s38.w0(fileOutputStream, th);
                throw th2;
            }
        }
    }
}
