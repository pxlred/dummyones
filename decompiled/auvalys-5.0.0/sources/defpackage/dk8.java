package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dk8 implements ot1 {
    public final bx7 a;

    public dk8(bx7 bx7Var) {
        this.a = bx7Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0080  */
    /* JADX WARN: Type inference failed for: r1v4, types: [gk8] */
    @Override // defpackage.ot1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fc0 a(ee8 ee8Var, j26 j26Var) throws ErrnoException {
        ImageDecoder.Source sourceCreateSource;
        v86 v86VarJ0;
        Bitmap.Config configB = bl3.b(j26Var);
        Context context = j26Var.a;
        if (configB == Bitmap.Config.ARGB_8888 || configB == Bitmap.Config.HARDWARE) {
            el3 el3Var = ee8Var.a;
            if (el3Var.getFileSystem() != ap2.X || (v86VarJ0 = el3Var.j0()) == null) {
                y32 y32VarA = el3Var.A();
                if (y32VarA instanceof bx) {
                    sourceCreateSource = ImageDecoder.createSource(context.getAssets(), ((bx) y32VarA).c);
                } else if ((y32VarA instanceof ej1) && Build.VERSION.SDK_INT >= 29) {
                    try {
                        final AssetFileDescriptor assetFileDescriptor = ((ej1) y32VarA).c;
                        Os.lseek(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), OsConstants.SEEK_SET);
                        sourceCreateSource = ImageDecoder.createSource((Callable<AssetFileDescriptor>) new Callable() { // from class: gk8
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return assetFileDescriptor;
                            }
                        });
                    } catch (ErrnoException unused) {
                    }
                } else if (y32VarA instanceof hg7) {
                    hg7 hg7Var = (hg7) y32VarA;
                    sourceCreateSource = hg7Var.c.equals(context.getPackageName()) ? ImageDecoder.createSource(context.getResources(), hg7Var.d) : y32VarA instanceof uh0 ? ImageDecoder.createSource(((uh0) y32VarA).c) : null;
                }
            } else {
                sourceCreateSource = ImageDecoder.createSource(v86VarJ0.toFile());
            }
            if (sourceCreateSource != null) {
                return new fc0(sourceCreateSource, ee8Var.a, j26Var, this.a);
            }
        }
        return null;
    }
}
