package defpackage;

import android.security.keystore.KeyPermanentlyInvalidatedException;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableEntryException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.crypto.AEADBadTagException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xh8 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ ai8 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xh8(ai8 ai8Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = ai8Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, KeyStoreException, CertificateException, UnrecoverableEntryException, InvalidAlgorithmParameterException {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                return ((xh8) o(ek1Var, im1Var)).q(dj9Var);
            default:
                ((xh8) o(ek1Var, im1Var)).q(dj9Var);
                return dj9Var;
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        ai8 ai8Var = this.j0;
        switch (b) {
            case 0:
                return new xh8(ai8Var, ek1Var, (byte) 0);
            default:
                return new xh8(ai8Var, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, KeyStoreException, CertificateException, UnrecoverableEntryException, InvalidAlgorithmParameterException {
        Object tg7Var;
        byte b = this.i0;
        ai8 ai8Var = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                File file = ai8Var.b;
                if (!file.exists()) {
                    ai8Var.d.n(null, Boolean.FALSE);
                    return null;
                }
                try {
                    tg7Var = kp2.y0(file);
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (tg7Var instanceof tg7) {
                    tg7Var = null;
                }
                byte[] bArr = (byte[]) tg7Var;
                if (bArr == null) {
                    return null;
                }
                if (bArr.length == 0) {
                    ai8Var.b();
                    return null;
                }
                byte b2 = bArr[0];
                if (b2 == 0) {
                    String str = new String(bArr, 1, bArr.length - 1, cx0.a);
                    ai8Var.f(str);
                    byte[] bArrC = ai8.c(str);
                    if (bArrC == null) {
                        return str;
                    }
                    ai8Var.h(bArrC);
                    return str;
                }
                if (b2 != 1) {
                    ai8Var.b();
                    return null;
                }
                try {
                    KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                    keyStore.load(null);
                    KeyStore.Entry entry = keyStore.getEntry("auvalys_spotify_session", null);
                    KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
                    SecretKey secretKey = secretKeyEntry != null ? secretKeyEntry.getSecretKey() : null;
                    if (secretKey == null) {
                        throw new UnrecoverableKeyException("no key");
                    }
                    byte[] bArrC0 = rt.C0(bArr, 1, 13);
                    Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                    cipher.init(2, secretKey, new GCMParameterSpec(128, bArrC0));
                    byte[] bArrDoFinal = cipher.doFinal(bArr, 13, bArr.length - 13);
                    bArrDoFinal.getClass();
                    String str2 = new String(bArrDoFinal, cx0.a);
                    ai8Var.f(str2);
                    return str2;
                } catch (Exception e) {
                    if (!(e instanceof AEADBadTagException) && !(e instanceof KeyPermanentlyInvalidatedException) && !(e instanceof UnrecoverableKeyException)) {
                        Log.w("AuvalysSpotify", "keystore busy: ".concat(e.getClass().getSimpleName()));
                        return null;
                    }
                    Log.w("AuvalysSpotify", "stored sign-in unreadable, signing out");
                    ai8Var.b();
                    return null;
                }
            default:
                x32.R(obj);
                ai8Var.b();
                return dj9.a;
        }
    }
}
