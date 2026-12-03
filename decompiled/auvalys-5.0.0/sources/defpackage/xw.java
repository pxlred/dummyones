package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xw extends u90 {
    public final AssetManager i0;
    public Uri j0;
    public InputStream k0;
    public long l0;
    public boolean m0;

    public xw(Context context) {
        super(false);
        this.i0 = context.getAssets();
    }

    @Override // defpackage.as1
    public final void close() {
        this.j0 = null;
        try {
            try {
                InputStream inputStream = this.k0;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e) {
                throw new ww(e, 2000);
            }
        } finally {
            this.k0 = null;
            if (this.m0) {
                this.m0 = false;
                b();
            }
        }
    }

    @Override // defpackage.as1
    public final long j(hs1 hs1Var) throws IOException {
        try {
            Uri uri = hs1Var.a;
            long j = hs1Var.f;
            this.j0 = uri;
            String path = uri.getPath();
            path.getClass();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            c();
            InputStream inputStreamOpen = this.i0.open(path, 1);
            this.k0 = inputStreamOpen;
            if (inputStreamOpen.skip(j) < j) {
                throw new ww(null, 2008);
            }
            long j2 = hs1Var.g;
            if (j2 != -1) {
                this.l0 = j2;
            } else {
                long jAvailable = this.k0.available();
                this.l0 = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.l0 = -1L;
                }
            }
            this.m0 = true;
            d(hs1Var);
            return this.l0;
        } catch (ww e) {
            throw e;
        } catch (IOException e2) {
            throw new ww(e2, e2 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // defpackage.wr1
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.l0;
        if (j != 0) {
            if (j != -1) {
                try {
                    i2 = (int) Math.min(j, i2);
                } catch (IOException e) {
                    throw new ww(e, 2000);
                }
            }
            InputStream inputStream = this.k0;
            String str = ao9.a;
            int i3 = inputStream.read(bArr, i, i2);
            if (i3 != -1) {
                long j2 = this.l0;
                if (j2 != -1) {
                    this.l0 = j2 - i3;
                }
                a(i3);
                return i3;
            }
        }
        return -1;
    }

    @Override // defpackage.as1
    public final Uri x() {
        return this.j0;
    }
}
