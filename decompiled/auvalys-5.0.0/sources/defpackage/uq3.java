package defpackage;

import java.io.Closeable;
import java.io.InputStream;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uq3 extends l80 {
    public final /* synthetic */ long v;
    public final /* synthetic */ f13 w;
    public final /* synthetic */ h13 x;

    public uq3(long j, f13 f13Var, h13 h13Var) {
        this.v = j;
        this.w = f13Var;
        this.x = h13Var;
    }

    @Override // defpackage.l80
    public final long C() {
        return this.v;
    }

    @Override // defpackage.l80
    public final void p0(z67 z67Var) {
        Closeable closeable = (Closeable) this.w.a();
        h13 h13Var = this.x;
        try {
            InputStream inputStream = (InputStream) closeable;
            byte[] bArr = new byte[65536];
            long j = 0;
            while (true) {
                int i = inputStream.read(bArr);
                if (i < 0) {
                    s38.w0(closeable, null);
                    return;
                }
                z67Var.j(i, bArr);
                j += i;
                long j2 = this.v;
                float fA = 0.0f;
                if (j2 > 0) {
                    fA = v62.A(j / j2, 0.0f, 1.0f);
                }
                h13Var.b(Float.valueOf(fA));
            }
        } finally {
        }
    }
}
