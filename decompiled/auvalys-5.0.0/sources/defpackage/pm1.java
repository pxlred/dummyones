package defpackage;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.security.MessageDigest;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pm1 extends FilterOutputStream {
    public final MessageDigest X;
    public long Y;

    public pm1(FilterOutputStream filterOutputStream, MessageDigest messageDigest) {
        super(filterOutputStream);
        this.X = messageDigest;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        bArr.getClass();
        ((FilterOutputStream) this).out.write(bArr, i, i2);
        this.X.update(bArr, i, i2);
        this.Y += i2;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) throws IOException {
        ((FilterOutputStream) this).out.write(i);
        this.X.update((byte) i);
        this.Y++;
    }
}
