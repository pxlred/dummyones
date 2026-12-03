package defpackage;

import android.os.Build;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jm0 {
    public static final Map c;
    public static final Map d;
    public final im0 a;
    public final hp8 b;

    static {
        Map mapSingletonMap = Collections.singletonMap("Google", rt.i1(new String[]{"oriole", "raven", "bluejay", "panther", "cheetah", "lynx"}));
        mapSingletonMap.getClass();
        c = mapSingletonMap;
        d = q65.i0(new g76("google", rt.i1(new String[]{"pixel 4", "pixel 4 xl"})), new g76("samsung", kz7.z0("sm-g770f")));
    }

    public jm0(im0 im0Var, hp8 hp8Var) {
        im0Var.getClass();
        hp8Var.getClass();
        this.a = im0Var;
        this.b = hp8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(String str) {
        boolean z;
        str.getClass();
        this.b.getClass();
        if (Build.VERSION.SDK_INT <= 32) {
            kp0 kp0Var = lp0.i;
            lp0 lp0VarA = this.a.a(str);
            kp0Var.getClass();
            z = kp0.c(lp0VarA);
        }
        return z || ("motorola".equalsIgnoreCase(Build.BRAND) && "moto e20".equalsIgnoreCase(Build.MODEL) && str.equals("1"));
    }
}
