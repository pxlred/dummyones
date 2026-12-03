package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.zip.Inflater;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ls9 implements Closeable {
    public final File X;
    public final xp9 Y;
    public final oy2 Z;
    public final oy2 h0;
    public final yp9 i0;
    public volatile boolean j0;
    public final ThreadLocal k0 = new ThreadLocal();

    public ls9(File file, xp9 xp9Var) {
        this.X = file;
        this.Y = xp9Var;
        this.Z = new oy2(new File(file, "masks.pack"));
        this.h0 = new oy2(new File(file, "frames.pack"));
        this.i0 = new yp9(xp9Var.c, xp9Var.d, xp9Var.e);
    }

    public static final Bitmap j(ls9 ls9Var, ad7 ad7Var, int i, Bitmap bitmap) throws IOException {
        oy2 oy2Var = ls9Var.h0;
        int[] iArr = oy2Var.i0;
        int i2 = iArr[i];
        Object obj = ad7Var.X;
        if (((byte[]) obj).length < i2) {
            obj = new byte[i2 * 2];
            ad7Var.X = obj;
        }
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, iArr[i]);
        byteBufferWrap.getClass();
        oy2Var.j(oy2Var.h0[i], byteBufferWrap);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inMutable = true;
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        if (bitmap == null || bitmap.isRecycled()) {
            bitmap = null;
        }
        options.inBitmap = bitmap;
        try {
            return BitmapFactory.decodeByteArray((byte[]) ad7Var.X, 0, i2, options);
        } catch (IllegalArgumentException unused) {
            byte[] bArr2 = (byte[]) ad7Var.X;
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inMutable = true;
            return BitmapFactory.decodeByteArray(bArr2, 0, i2, options2);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.j0 = true;
        this.Z.close();
        this.h0.close();
    }

    public final bc0 d(float f, int i, long j, long j2) {
        if (this.j0) {
            return null;
        }
        try {
            ThreadLocal threadLocal = this.k0;
            ks9 ks9Var = (ks9) threadLocal.get();
            if (ks9Var == null) {
                xp9 xp9Var = this.Y;
                ks9Var = new ks9(xp9Var.g * xp9Var.h);
                threadLocal.set(ks9Var);
            }
            if (!l((long) (1000.0f * f), ks9Var, ks9Var.b)) {
                return null;
            }
            bp6 bp6VarC = cp6.c(f, i, j, j2);
            int iM0 = bp6VarC != null ? k75.m0(bp6VarC.a * 255.0f) : 0;
            if (bp6VarC != null && iM0 > 0) {
                if (l(((bp6VarC.b * 1000000) / 30) + ((-this.i0.c) * 1000), ks9Var, ks9Var.c)) {
                    byte[] bArr = r75.a;
                    byte[] bArr2 = ks9Var.b;
                    r75.d(bArr2, ks9Var.c, iM0 / 255.0f, bArr2);
                }
            }
            byte[] bArr3 = ks9Var.b;
            xp9 xp9Var2 = this.Y;
            return new bc0(bArr3, xp9Var2.g, xp9Var2.h);
        } catch (IOException unused) {
            return null;
        }
    }

    public final boolean l(long j, ks9 ks9Var, byte[] bArr) throws IOException {
        int iInflate;
        oy2 oy2Var = this.Z;
        int iD = oy2Var.d(j);
        if (iD >= 0) {
            byte[] bArr2 = ks9Var.a;
            int length = bArr2.length;
            int i = oy2Var.i0[iD];
            if (length < i) {
                bArr2 = new byte[i * 2];
                ks9Var.a = bArr2;
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr2, 0, i);
            byteBufferWrap.getClass();
            oy2Var.j(oy2Var.h0[iD], byteBufferWrap);
            byte[] bArr3 = r75.a;
            byte[] bArr4 = ks9Var.a;
            Inflater inflater = ks9Var.d;
            inflater.reset();
            inflater.setInput(bArr4, 0, i);
            int i2 = 0;
            while (i2 < bArr.length && !inflater.finished() && ((iInflate = inflater.inflate(bArr, i2, bArr.length - i2)) != 0 || (!inflater.needsInput() && !inflater.needsDictionary()))) {
                i2 += iInflate;
            }
            if (i2 == bArr.length) {
                return true;
            }
        }
        return false;
    }
}
