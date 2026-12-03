package defpackage;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vv8 {
    public static final byte[] g;
    public final BufferedOutputStream a;
    public final DataInputStream b;
    public final SecretKeySpec c;
    public final SecureRandom d = new SecureRandom();
    public long e;
    public long f;

    static {
        byte[] bytes = "auralys-sync-v1".getBytes(cx0.b);
        bytes.getClass();
        g = bytes;
    }

    public vv8(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream, byte[] bArr) {
        this.a = bufferedOutputStream;
        this.b = new DataInputStream(bufferedInputStream);
        this.c = new SecretKeySpec(Arrays.copyOf(bArr, bArr.length), "AES");
    }

    public final String a(int i, long j) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, InvalidAlgorithmParameterException {
        DataInputStream dataInputStream = this.b;
        try {
            int i2 = dataInputStream.readInt();
            if (i2 < 28 || i2 > i) {
                throw new bv8("bad frame length");
            }
            byte[] bArr = new byte[i2];
            try {
                dataInputStream.readFully(bArr);
                try {
                    Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                    cipher.init(2, this.c, new GCMParameterSpec(128, bArr, 0, 12));
                    long j2 = this.f;
                    byte[] bArr2 = g;
                    byte[] bArrArray = ByteBuffer.allocate(bArr2.length + 9).put(bArr2).put((byte) 2).putLong(j2).array();
                    bArrArray.getClass();
                    cipher.updateAAD(bArrArray);
                    byte[] bArrDoFinal = cipher.doFinal(bArr, 12, i2 - 12);
                    this.f++;
                    bArrDoFinal.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(((int) Math.min(bArrDoFinal.length * 4, Math.min(8388608L, j))) + 64);
                    try {
                        GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArrDoFinal));
                        try {
                            byte[] bArr3 = new byte[65536];
                            long j3 = 0;
                            while (true) {
                                int i3 = gZIPInputStream.read(bArr3);
                                if (i3 < 0) {
                                    gZIPInputStream.close();
                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                    byteArray.getClass();
                                    return new String(byteArray, cx0.a);
                                }
                                j3 += i3;
                                if (j3 > j) {
                                    throw new bv8("message too large");
                                }
                                byteArrayOutputStream.write(bArr3, 0, i3);
                            }
                        } finally {
                        }
                    } catch (bv8 e) {
                        throw e;
                    } catch (IOException unused) {
                        throw new bv8("message is not gzip data");
                    }
                } catch (GeneralSecurityException e2) {
                    throw new fa6("frame did not authenticate", e2);
                }
            } catch (EOFException e3) {
                throw new fa6("closed inside a frame", e3);
            }
        } catch (EOFException e4) {
            throw new fa6("closed", e4);
        }
    }

    public final void b(String str) {
        byte[] bytes = str.getBytes(cx0.a);
        bytes.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((bytes.length / 4) + 64);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            gZIPOutputStream.write(bytes);
            gZIPOutputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArray.getClass();
            byte[] bArr = new byte[12];
            this.d.nextBytes(bArr);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, this.c, new GCMParameterSpec(128, bArr));
            long j = this.e;
            byte[] bArr2 = g;
            byte[] bArrArray = ByteBuffer.allocate(bArr2.length + 9).put(bArr2).put((byte) 1).putLong(j).array();
            bArrArray.getClass();
            cipher.updateAAD(bArrArray);
            byte[] bArrDoFinal = cipher.doFinal(byteArray);
            int length = 12 + bArrDoFinal.length;
            if (length > 33554432) {
                throw new bv8("message too large");
            }
            byte[] bArrArray2 = ByteBuffer.allocate(4).putInt(length).array();
            BufferedOutputStream bufferedOutputStream = this.a;
            bufferedOutputStream.write(bArrArray2);
            bufferedOutputStream.write(bArr);
            bufferedOutputStream.write(bArrDoFinal);
            bufferedOutputStream.flush();
            this.e++;
        } finally {
        }
    }
}
