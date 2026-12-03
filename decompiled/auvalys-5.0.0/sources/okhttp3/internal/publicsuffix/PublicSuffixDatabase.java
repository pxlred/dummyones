package okhttp3.internal.publicsuffix;

import defpackage.a77;
import defpackage.a83;
import defpackage.ce6;
import defpackage.ge2;
import defpackage.i81;
import defpackage.kz7;
import defpackage.n72;
import defpackage.nx7;
import defpackage.qi0;
import defpackage.r55;
import defpackage.rp8;
import defpackage.tt;
import defpackage.tt3;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class PublicSuffixDatabase {
    public static final byte[] e = {42};
    public static final List f = r55.Y("*");
    public static final PublicSuffixDatabase g = new PublicSuffixDatabase();
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final CountDownLatch b = new CountDownLatch(1);
    public byte[] c;
    public byte[] d;

    public static List c(String str) {
        List listR0 = rp8.r0(str, new char[]{'.'});
        return tt3.o0(i81.R0(listR0), "") ? i81.G0(1, listR0) : listR0;
    }

    public final String a(String str) throws InterruptedException {
        String strN;
        String strN2;
        String strN3;
        List listR0;
        int size;
        int size2;
        String unicode = IDN.toUnicode(str);
        unicode.getClass();
        List listC = c(unicode);
        List listR02 = ge2.X;
        if (this.a.get() || !this.a.compareAndSet(false, true)) {
            try {
                this.b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z = false;
            while (true) {
                try {
                    try {
                        b();
                        break;
                    } catch (InterruptedIOException unused2) {
                        Thread.interrupted();
                        z = true;
                    } catch (IOException e2) {
                        ce6 ce6Var = ce6.a;
                        ce6.a.getClass();
                        ce6.i(5, "Failed to read public suffix list", e2);
                        if (z) {
                        }
                    }
                } finally {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
        if (this.c == null) {
            qi0.p("Unable to load publicsuffixes.gz resource from the classpath.");
            return null;
        }
        int size3 = listC.size();
        byte[][] bArr = new byte[size3][];
        for (int i = 0; i < size3; i++) {
            String str2 = (String) listC.get(i);
            Charset charset = StandardCharsets.UTF_8;
            charset.getClass();
            byte[] bytes = str2.getBytes(charset);
            bytes.getClass();
            bArr[i] = bytes;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= size3) {
                strN = null;
                break;
            }
            byte[] bArr2 = this.c;
            if (bArr2 == null) {
                tt3.N0("publicSuffixListBytes");
                throw null;
            }
            strN = n72.n(bArr2, bArr, i2);
            if (strN != null) {
                break;
            }
            i2++;
        }
        if (size3 > 1) {
            byte[][] bArr3 = (byte[][]) bArr.clone();
            int length = bArr3.length - 1;
            for (int i3 = 0; i3 < length; i3++) {
                bArr3[i3] = e;
                byte[] bArr4 = this.c;
                if (bArr4 == null) {
                    tt3.N0("publicSuffixListBytes");
                    throw null;
                }
                strN2 = n72.n(bArr4, bArr3, i3);
                if (strN2 != null) {
                    break;
                }
            }
            strN2 = null;
        } else {
            strN2 = null;
        }
        if (strN2 != null) {
            int i4 = size3 - 1;
            for (int i5 = 0; i5 < i4; i5++) {
                byte[] bArr5 = this.d;
                if (bArr5 == null) {
                    tt3.N0("publicSuffixExceptionListBytes");
                    throw null;
                }
                strN3 = n72.n(bArr5, bArr, i5);
                if (strN3 != null) {
                    break;
                }
            }
            strN3 = null;
        } else {
            strN3 = null;
        }
        if (strN3 != null) {
            listR0 = rp8.r0("!".concat(strN3), new char[]{'.'});
        } else if (strN == null && strN2 == null) {
            listR0 = f;
        } else {
            List listR03 = strN != null ? rp8.r0(strN, new char[]{'.'}) : listR02;
            if (strN2 != null) {
                listR02 = rp8.r0(strN2, new char[]{'.'});
            }
            listR0 = listR03.size() > listR02.size() ? listR03 : listR02;
        }
        if (listC.size() == listR0.size() && ((String) listR0.get(0)).charAt(0) != '!') {
            return null;
        }
        if (((String) listR0.get(0)).charAt(0) == '!') {
            size = listC.size();
            size2 = listR0.size();
        } else {
            size = listC.size();
            size2 = listR0.size() + 1;
        }
        return nx7.f0(nx7.c0(new tt(c(str), (byte) 1), size - size2), ".", null, 62);
    }

    public final void b() {
        try {
            InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
            if (resourceAsStream != null) {
                a77 a77Var = new a77(new a83(kz7.C0(resourceAsStream)));
                try {
                    long j = a77Var.readInt();
                    a77Var.v0(j);
                    byte[] bArrE = a77Var.Y.E(j);
                    long j2 = a77Var.readInt();
                    a77Var.v0(j2);
                    byte[] bArrE2 = a77Var.Y.E(j2);
                    a77Var.close();
                    synchronized (this) {
                        this.c = bArrE;
                        this.d = bArrE2;
                    }
                } finally {
                }
            }
        } finally {
            this.b.countDown();
        }
    }
}
