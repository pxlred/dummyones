package defpackage;

import android.os.Build;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class n55 {
    public static final vw7 a = new vw7("MagnifierPositionInRoot");

    public static boolean a() {
        return Build.VERSION.SDK_INT >= 28;
    }

    public static ll5 b(h13 h13Var, h13 h13Var2, he6 he6Var) {
        return a() ? new k55(h13Var, h13Var2, he6Var) : il5.b;
    }
}
