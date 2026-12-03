package defpackage;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qm1 extends FilterInputStream {
    public final h13 X;
    public final x6 Y;
    public long Z;
    public long h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qm1(InputStream inputStream, h13 h13Var, x6 x6Var) {
        super(inputStream);
        inputStream.getClass();
        h13Var.getClass();
        this.X = h13Var;
        this.Y = x6Var;
    }

    public final void d(long j) throws IOException {
        if (!((Boolean) this.Y.a()).booleanValue()) {
            ju1.q("cancelled");
            return;
        }
        long j2 = this.Z + j;
        this.Z = j2;
        if (j2 - this.h0 >= 65536) {
            this.h0 = j2;
            this.X.b(Long.valueOf(j2));
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        bArr.getClass();
        int i3 = super.read(bArr, i, i2);
        if (i3 > 0) {
            d(i3);
        }
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i = super.read();
        if (i >= 0) {
            d(1L);
        }
        return i;
    }
}
