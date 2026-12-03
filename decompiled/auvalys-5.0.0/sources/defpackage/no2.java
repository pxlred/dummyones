package defpackage;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class no2 extends u90 {
    public RandomAccessFile i0;
    public Uri j0;
    public long k0;
    public boolean l0;

    @Override // defpackage.as1
    public final void close() {
        this.j0 = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.i0;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e) {
                throw new mo2(e, 2000);
            }
        } finally {
            this.i0 = null;
            if (this.l0) {
                this.l0 = false;
                b();
            }
        }
    }

    @Override // defpackage.as1
    public final long j(hs1 hs1Var) throws IOException {
        Uri uri = hs1Var.a;
        long j = hs1Var.f;
        this.j0 = uri;
        c();
        try {
            String path = uri.getPath();
            path.getClass();
            RandomAccessFile randomAccessFile = new RandomAccessFile(path, "r");
            this.i0 = randomAccessFile;
            try {
                randomAccessFile.seek(j);
                long length = hs1Var.g;
                if (length == -1) {
                    length = this.i0.length() - j;
                }
                this.k0 = length;
                if (length < 0) {
                    throw new mo2(null, null, 2008);
                }
                this.l0 = true;
                d(hs1Var);
                return this.k0;
            } catch (IOException e) {
                throw new mo2(e, 2000);
            }
        } catch (FileNotFoundException e2) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new mo2(e2, ((e2.getCause() instanceof ErrnoException) && ((ErrnoException) e2.getCause()).errno == OsConstants.EACCES) ? 2006 : 2005);
            }
            String path2 = uri.getPath();
            String query = uri.getQuery();
            String fragment = uri.getFragment();
            StringBuilder sbO = um2.o("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=", path2, ",query=", query, ",fragment=");
            sbO.append(fragment);
            throw new mo2(sbO.toString(), e2, 1004);
        } catch (SecurityException e3) {
            throw new mo2(e3, 2006);
        } catch (RuntimeException e4) {
            throw new mo2(e4, 2000);
        }
    }

    @Override // defpackage.wr1
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.k0;
        if (j == 0) {
            return -1;
        }
        try {
            RandomAccessFile randomAccessFile = this.i0;
            String str = ao9.a;
            int i3 = randomAccessFile.read(bArr, i, (int) Math.min(j, i2));
            if (i3 > 0) {
                this.k0 -= i3;
                a(i3);
            }
            return i3;
        } catch (IOException e) {
            throw new mo2(e, 2000);
        }
    }

    @Override // defpackage.as1
    public final Uri x() {
        return this.j0;
    }
}
