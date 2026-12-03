package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mk6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ Context j0;
    public final /* synthetic */ String k0;
    public final /* synthetic */ hk6 l0;
    public final /* synthetic */ String m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mk6(Context context, String str, hk6 hk6Var, String str2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = context;
        this.k0 = str;
        this.l0 = hk6Var;
        this.m0 = str2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((mk6) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new mk6(this.j0, this.k0, this.l0, this.m0, ek1Var, (byte) 0);
            default:
                return new mk6(this.j0, this.k0, this.l0, this.m0, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws IOException {
        byte b = this.i0;
        hk6 hk6Var = this.l0;
        String str = this.k0;
        switch (b) {
            case 0:
                x32.R(obj);
                kk6 kk6Var = kk6.a;
                return kk6.g(this.j0, u06.n(str, ".", hk6Var.X), this.m0);
            default:
                x32.R(obj);
                kk6 kk6Var2 = kk6.a;
                Context context = this.j0;
                context.getClass();
                hk6Var.getClass();
                String str2 = hk6Var.Y;
                String str3 = hk6Var.X;
                String str4 = this.m0;
                str4.getClass();
                if (Build.VERSION.SDK_INT < 29) {
                    File file = new File(context.getFilesDir(), "exports");
                    file.mkdirs();
                    kk6.g(context, kk6.f(str, str3, new g94(file, (byte) 28)), str4);
                    String absolutePath = file.getAbsolutePath();
                    absolutePath.getClass();
                    return new ik6(absolutePath, true);
                }
                context.getContentResolver();
                Uri contentUri = MediaStore.Files.getContentUri("external_primary");
                String strN = wl1.n(Environment.DIRECTORY_DOCUMENTS, "/AuvalysExports");
                contentUri.getClass();
                String strF = kk6.f(str, str3, new w14(1, kk6.c(context, contentUri, strN), Set.class, "contains", "contains(Ljava/lang/Object;)Z", 0, (byte) 2));
                kk6.g(context, strF, str4);
                Iterator it = r55.Z(str2, "application/octet-stream").iterator();
                while (it.hasNext()) {
                    if (kk6.e(context, contentUri, strN, strF, (String) it.next(), str4)) {
                        return new ik6(u06.n(strN, "/", strF), false);
                    }
                }
                String strN2 = wl1.n(Environment.DIRECTORY_DOWNLOADS, "/AuvalysExports");
                Uri uri = MediaStore.Downloads.EXTERNAL_CONTENT_URI;
                uri.getClass();
                String strF2 = kk6.f(str, str3, new w14(1, kk6.c(context, uri, strN2), Set.class, "contains", "contains(Ljava/lang/Object;)Z", 0, (byte) 1));
                Uri uri2 = MediaStore.Downloads.EXTERNAL_CONTENT_URI;
                uri2.getClass();
                if (kk6.e(context, uri2, strN2, strF2, str2, str4)) {
                    return new ik6(u06.n(strN2, "/", strF2), false);
                }
                ju1.q("no public folder accepted the file");
                return null;
        }
    }
}
