package defpackage;

import android.os.Build;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class p71 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ u55 Y;

    public /* synthetic */ p71(u55 u55Var, byte b) {
        this.X = b;
        this.Y = u55Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        s9 s9Var = s9.a;
        dj9 dj9Var = dj9.a;
        u55 u55Var = this.Y;
        switch (b) {
            case 0:
                u55Var.T(new String[]{"audio/*"});
                break;
            case 1:
                try {
                    u55Var.T(Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_AUDIO" : "android.permission.READ_EXTERNAL_STORAGE");
                    break;
                } catch (Throwable unused) {
                    break;
                }
            case 2:
                u55Var.T(y12.k(s9Var));
                break;
            case 3:
                u55Var.T(y12.k(t9.a));
                break;
            case 4:
                u55Var.T(y12.k(s9Var));
                break;
            default:
                try {
                    u55Var.T(y12.k(s9Var));
                    break;
                } catch (Throwable unused2) {
                    break;
                }
        }
        return dj9Var;
        return dj9Var;
    }
}
