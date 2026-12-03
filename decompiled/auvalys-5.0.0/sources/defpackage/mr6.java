package defpackage;

import java.io.File;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mr6 {
    public static final p34 b = o32.e(new vq6(12));
    public final File a;

    public mr6(File file) {
        this.a = file;
    }

    public final void a() {
        File file = this.a;
        new File(file, "photo.jpg").delete();
        b().delete();
        try {
            kp2.w0(new File(file, "videocut"));
        } catch (Throwable unused) {
        }
    }

    public final File b() {
        return new File(this.a, "mask.bin");
    }

    public final String c(String str) {
        Object tg7Var;
        try {
            File file = new File(this.a, str);
            if (!file.isFile()) {
                file = null;
            }
            tg7Var = file != null ? kp2.A0(file, cx0.a) : null;
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        return (String) (tg7Var instanceof tg7 ? null : tg7Var);
    }

    public final void d(String str, String str2) {
        File file = this.a;
        try {
            File file2 = new File(file, str.concat(".part"));
            kp2.B0(file2, str2, cx0.a);
            File file3 = new File(file, str);
            file3.delete();
            file2.renameTo(file3);
        } catch (Throwable unused) {
        }
    }
}
