package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wz8 implements as1 {
    public final as1 X;
    public final ii0 Y;
    public boolean Z;
    public long h0;

    public wz8(as1 as1Var, ii0 ii0Var) {
        as1Var.getClass();
        this.X = as1Var;
        ii0Var.getClass();
        this.Y = ii0Var;
    }

    @Override // defpackage.as1
    public final void close() throws hi0 {
        ii0 ii0Var = this.Y;
        try {
            this.X.close();
            if (this.Z) {
                this.Z = false;
                if (ii0Var.c == null) {
                    return;
                }
                try {
                    ii0Var.a();
                } catch (IOException e) {
                    throw new hi0(e);
                }
            }
        } catch (Throwable th) {
            if (this.Z) {
                this.Z = false;
                if (ii0Var.c != null) {
                    try {
                        ii0Var.a();
                    } catch (IOException e2) {
                        throw new hi0(e2);
                    }
                }
            }
            throw th;
        }
    }

    @Override // defpackage.as1
    public final Map g() {
        return this.X.g();
    }

    @Override // defpackage.as1
    public final long j(hs1 hs1Var) throws hi0 {
        long j;
        long j2;
        hs1 hs1Var2 = hs1Var;
        long j3 = this.X.j(hs1Var2);
        this.h0 = j3;
        if (j3 == 0) {
            return 0L;
        }
        long j4 = hs1Var2.g;
        if (j4 != -1 || j3 == -1) {
            j = 0;
        } else {
            if (j4 == j3) {
                j2 = 0;
            } else {
                j2 = 0;
                hs1Var2 = new hs1(hs1Var2.a, hs1Var2.b, hs1Var2.c, hs1Var2.d, hs1Var2.e, hs1Var2.f, j3, hs1Var2.h, hs1Var2.i);
            }
            j = j2;
        }
        byte b = hs1Var2.i;
        this.Z = true;
        ii0 ii0Var = this.Y;
        ii0Var.getClass();
        hs1Var2.h.getClass();
        if (hs1Var2.g == -1 && (b & 2) == 2) {
            ii0Var.c = null;
        } else {
            ii0Var.c = hs1Var2;
            ii0Var.d = (b & 4) == 4 ? ii0Var.b : Long.MAX_VALUE;
            ii0Var.h = j;
            try {
                ii0Var.b(hs1Var2);
            } catch (IOException e) {
                throw new hi0(e);
            }
        }
        return this.h0;
    }

    @Override // defpackage.wr1
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.h0 == 0) {
            return -1;
        }
        int i3 = this.X.read(bArr, i, i2);
        if (i3 > 0) {
            ii0 ii0Var = this.Y;
            hs1 hs1Var = ii0Var.c;
            if (hs1Var != null) {
                int i4 = 0;
                while (i4 < i3) {
                    try {
                        if (ii0Var.g == ii0Var.d) {
                            ii0Var.a();
                            ii0Var.b(hs1Var);
                        }
                        int iMin = (int) Math.min(i3 - i4, ii0Var.d - ii0Var.g);
                        OutputStream outputStream = ii0Var.f;
                        String str = ao9.a;
                        outputStream.write(bArr, i + i4, iMin);
                        i4 += iMin;
                        long j = iMin;
                        ii0Var.g += j;
                        ii0Var.h += j;
                    } catch (IOException e) {
                        throw new hi0(e);
                    }
                }
            }
            long j2 = this.h0;
            if (j2 != -1) {
                this.h0 = j2 - i3;
            }
        }
        return i3;
    }

    @Override // defpackage.as1
    public final Uri x() {
        return this.X.x();
    }

    @Override // defpackage.as1
    public final void y(wu1 wu1Var) {
        wu1Var.getClass();
        this.X.y(wu1Var);
    }
}
