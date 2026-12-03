package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class aj1 extends u90 {
    public final ContentResolver i0;
    public Uri j0;
    public AssetFileDescriptor k0;
    public FileInputStream l0;
    public long m0;
    public boolean n0;

    public aj1(Context context) {
        super(false);
        this.i0 = context.getContentResolver();
    }

    @Override // defpackage.as1
    public final void close() {
        this.j0 = null;
        try {
            try {
                FileInputStream fileInputStream = this.l0;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.l0 = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.k0;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e) {
                        throw new zi1(e, 2000);
                    }
                } finally {
                    this.k0 = null;
                    if (this.n0) {
                        this.n0 = false;
                        b();
                    }
                }
            } catch (IOException e2) {
                throw new zi1(e2, 2000);
            }
        } catch (Throwable th) {
            this.l0 = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.k0;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.k0 = null;
                    if (this.n0) {
                        this.n0 = false;
                        b();
                    }
                    throw th;
                } catch (IOException e3) {
                    throw new zi1(e3, 2000);
                }
            } finally {
                this.k0 = null;
                if (this.n0) {
                    this.n0 = false;
                    b();
                }
            }
        }
    }

    @Override // defpackage.as1
    public final long j(hs1 hs1Var) throws IOException {
        int i;
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        long jPosition;
        try {
            try {
                Uri uri = hs1Var.a;
                long j = hs1Var.g;
                long j2 = hs1Var.f;
                Uri uriNormalizeScheme = uri.normalizeScheme();
                this.j0 = uriNormalizeScheme;
                c();
                boolean zEquals = Objects.equals(uriNormalizeScheme.getScheme(), "content");
                ContentResolver contentResolver = this.i0;
                if (zEquals) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                    assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openTypedAssetFileDescriptor(uriNormalizeScheme, "*/*", bundle);
                } else {
                    assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uriNormalizeScheme, "r");
                }
                this.k0 = assetFileDescriptorOpenAssetFileDescriptor;
                if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                    i = 2000;
                    try {
                        throw new zi1(new IOException("Could not open file descriptor for: " + uriNormalizeScheme), 2000);
                    } catch (IOException e) {
                        e = e;
                        throw new zi1(e, e instanceof FileNotFoundException ? 2005 : i);
                    }
                }
                long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
                FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
                this.l0 = fileInputStream;
                if (length != -1 && j2 > length) {
                    throw new zi1(null, 2008);
                }
                long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
                long jSkip = fileInputStream.skip(startOffset + j2) - startOffset;
                if (jSkip != j2) {
                    throw new zi1(null, 2008);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    long size = channel.size();
                    if (size == 0) {
                        this.m0 = -1L;
                        jPosition = -1;
                    } else {
                        jPosition = size - channel.position();
                        this.m0 = jPosition;
                        if (jPosition < 0) {
                            throw new zi1(null, 2008);
                        }
                    }
                } else {
                    jPosition = length - jSkip;
                    this.m0 = jPosition;
                    if (jPosition < 0) {
                        throw new zi1(null, 2008);
                    }
                }
                if (j != -1) {
                    this.m0 = jPosition == -1 ? j : Math.min(jPosition, j);
                }
                this.n0 = true;
                d(hs1Var);
                return j != -1 ? j : this.m0;
            } catch (zi1 e2) {
                throw e2;
            }
        } catch (IOException e3) {
            e = e3;
            i = 2000;
        }
    }

    @Override // defpackage.wr1
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.m0;
        if (j != 0) {
            if (j != -1) {
                try {
                    i2 = (int) Math.min(j, i2);
                } catch (IOException e) {
                    throw new zi1(e, 2000);
                }
            }
            FileInputStream fileInputStream = this.l0;
            String str = ao9.a;
            int i3 = fileInputStream.read(bArr, i, i2);
            if (i3 != -1) {
                long j2 = this.m0;
                if (j2 != -1) {
                    this.m0 = j2 - i3;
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
