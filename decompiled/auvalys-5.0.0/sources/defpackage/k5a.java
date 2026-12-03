package defpackage;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import com.auvalys.music.AuvalysApp;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class k5a {
    public static final p34 a = o32.e(new x4a((byte) 7));
    public static final sj8 b;
    public static final sj8 c;

    static {
        sj8 sj8VarK = k75.k(null);
        b = sj8VarK;
        c = sj8VarK;
    }

    public static void a(bq bqVar, j5a j5aVar) {
        wq3 wq3Var = (wq3) bqVar.f.X;
        wq3Var.d = j5aVar != null ? j5aVar.a : null;
        wq3Var.g = j5aVar != null ? j5aVar.d : 0;
        wq3Var.h = j5aVar != null ? j5aVar.c : null;
    }

    public static SecretKey b() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, UnrecoverableEntryException, InvalidAlgorithmParameterException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        KeyStore.Entry entry = keyStore.getEntry("auvalys_yt_session", null);
        KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
        if (secretKeyEntry != null) {
            SecretKey secretKey = secretKeyEntry.getSecretKey();
            secretKey.getClass();
            return secretKey;
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder("auvalys_yt_session", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build());
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        secretKeyGenerateKey.getClass();
        return secretKeyGenerateKey;
    }

    public static j5a c(AuvalysApp auvalysApp) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String string = auvalysApp.getSharedPreferences("yt_session", 0).getString("data", null);
        if (string == null) {
            return null;
        }
        w44 w44VarSerializer = j5a.Companion.serializer();
        byte[] bArrDecode = Base64.decode(string, 2);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, b(), new GCMParameterSpec(128, bArrDecode, 0, 12));
        byte[] bArrDoFinal = cipher.doFinal(bArrDecode, 12, bArrDecode.length - 12);
        bArrDoFinal.getClass();
        return (j5a) a.b(w44VarSerializer, new String(bArrDoFinal, cx0.a));
    }

    public static void d(Context context, bq bqVar, j5a j5aVar) {
        context.getClass();
        bqVar.getClass();
        byte[] bytes = a.c(j5a.Companion.serializer(), j5aVar).getBytes(cx0.a);
        bytes.getClass();
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, b());
        byte[] iv = cipher.getIV();
        iv.getClass();
        byte[] bArrDoFinal = cipher.doFinal(bytes);
        bArrDoFinal.getClass();
        String strEncodeToString = Base64.encodeToString(rt.V0(iv, bArrDoFinal), 2);
        strEncodeToString.getClass();
        context.getSharedPreferences("yt_session", 0).edit().putString("data", strEncodeToString).apply();
        if (!rp8.R(j5aVar.a, "SAPISID", false)) {
            j5aVar = null;
        }
        sj8 sj8Var = b;
        sj8Var.m(j5aVar);
        a(bqVar, (j5a) sj8Var.getValue());
    }
}
