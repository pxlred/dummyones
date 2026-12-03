package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q67 extends u90 {
    public final Context i0;
    public hs1 j0;
    public AssetFileDescriptor k0;
    public FileInputStream l0;
    public long m0;
    public boolean n0;

    public q67(Context context) {
        super(false);
        this.i0 = context.getApplicationContext();
    }

    @Deprecated
    public static Uri buildRawResourceUri(int i) {
        return Uri.parse("rawresource:///" + i);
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
                        throw new p67(null, e, 2000);
                    }
                } finally {
                    this.k0 = null;
                    if (this.n0) {
                        this.n0 = false;
                        b();
                    }
                }
            } catch (IOException e2) {
                throw new p67(null, e2, 2000);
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
                    throw new p67(null, e3, 2000);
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
    public final long j(hs1 hs1Var) throws es1, Resources.NotFoundException, PackageManager.NameNotFoundException, NumberFormatException {
        Resources resourcesForApplication;
        int identifier;
        int i;
        Resources resources;
        long size;
        this.j0 = hs1Var;
        c();
        Uri uri = hs1Var.a;
        long j = hs1Var.g;
        long j2 = hs1Var.f;
        Uri uriNormalizeScheme = uri.normalizeScheme();
        boolean zEquals = TextUtils.equals("rawresource", uriNormalizeScheme.getScheme());
        Context context = this.i0;
        if (zEquals) {
            resources = context.getResources();
            List<String> pathSegments = uriNormalizeScheme.getPathSegments();
            if (pathSegments.size() != 1) {
                throw new p67("rawresource:// URI must have exactly one path element, found " + pathSegments.size(), null, 2000);
            }
            try {
                i = Integer.parseInt(pathSegments.get(0));
            } catch (NumberFormatException unused) {
                throw new p67("Resource identifier must be an integer.", null, 1004);
            }
        } else {
            if (!TextUtils.equals("android.resource", uriNormalizeScheme.getScheme())) {
                throw new p67("Unsupported URI scheme (" + uriNormalizeScheme.getScheme() + "). Only android.resource is supported.", null, 1004);
            }
            String path = uriNormalizeScheme.getPath();
            path.getClass();
            if (path.startsWith("/")) {
                path = path.substring(1);
            }
            String packageName = TextUtils.isEmpty(uriNormalizeScheme.getHost()) ? context.getPackageName() : uriNormalizeScheme.getHost();
            if (packageName.equals(context.getPackageName())) {
                resourcesForApplication = context.getResources();
            } else {
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication(packageName);
                } catch (PackageManager.NameNotFoundException e) {
                    throw new p67("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e, 2005);
                }
            }
            if (path.matches("\\d+")) {
                try {
                    identifier = Integer.parseInt(path);
                } catch (NumberFormatException unused2) {
                    throw new p67("Resource identifier must be an integer.", null, 1004);
                }
            } else {
                identifier = resourcesForApplication.getIdentifier(u06.n(packageName, ":", path), "raw", null);
                if (identifier == 0) {
                    throw new p67("Resource not found.", null, 2005);
                }
            }
            i = identifier;
            resources = resourcesForApplication;
        }
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = resources.openRawResourceFd(i);
            if (assetFileDescriptorOpenRawResourceFd == null) {
                throw new p67("Resource is compressed: " + uriNormalizeScheme, null, 2000);
            }
            this.k0 = assetFileDescriptorOpenRawResourceFd;
            long length = assetFileDescriptorOpenRawResourceFd.getLength();
            FileInputStream fileInputStream = new FileInputStream(this.k0.getFileDescriptor());
            this.l0 = fileInputStream;
            try {
                if (length != -1 && j2 > length) {
                    throw new p67(null, null, 2008);
                }
                long startOffset = this.k0.getStartOffset();
                long jSkip = fileInputStream.skip(startOffset + j2) - startOffset;
                if (jSkip != j2) {
                    throw new p67(null, null, 2008);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    if (channel.size() == 0) {
                        this.m0 = -1L;
                        size = -1;
                    } else {
                        size = channel.size() - channel.position();
                        this.m0 = size;
                        if (size < 0) {
                            throw new p67(null, null, 2008);
                        }
                    }
                } else {
                    size = length - jSkip;
                    this.m0 = size;
                    if (size < 0) {
                        throw new es1(2008);
                    }
                }
                if (j != -1) {
                    this.m0 = size == -1 ? j : Math.min(size, j);
                }
                this.n0 = true;
                d(hs1Var);
                return j != -1 ? j : this.m0;
            } catch (p67 e2) {
                throw e2;
            } catch (IOException e3) {
                throw new p67(null, e3, 2000);
            }
        } catch (Resources.NotFoundException e4) {
            throw new p67(null, e4, 2005);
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
                    throw new p67(null, e, 2000);
                }
            }
            FileInputStream fileInputStream = this.l0;
            String str = ao9.a;
            int i3 = fileInputStream.read(bArr, i, i2);
            long j2 = this.m0;
            if (i3 != -1) {
                if (j2 != -1) {
                    this.m0 = j2 - i3;
                }
                a(i3);
                return i3;
            }
            if (j2 != -1) {
                throw new p67("End of stream reached having not read sufficient data.", new EOFException(), 2000);
            }
        }
        return -1;
    }

    @Override // defpackage.as1
    public final Uri x() {
        hs1 hs1Var = this.j0;
        if (hs1Var != null) {
            return hs1Var.a;
        }
        return null;
    }
}
