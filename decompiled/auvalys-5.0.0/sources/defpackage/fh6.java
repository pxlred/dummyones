package defpackage;

import android.content.Context;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fh6 implements cr9 {
    public static final vr8 a = yr8.f(new bs1((byte) 5));

    @Override // defpackage.cr9
    public final er9 a(Context context, qi0 qi0Var, v81 v81Var, boolean z, uy0 uy0Var) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException, vq9 {
        try {
            Class cls = (Class) a.get();
            Object objNewInstance = cls.getConstructor(null).newInstance(null);
            cls.getMethod("setEnableReplayableCache", Boolean.TYPE).invoke(objNewInstance, Boolean.FALSE);
            Object objInvoke = cls.getMethod("build", null).invoke(objNewInstance, null);
            objInvoke.getClass();
            return ((cr9) objInvoke).a(context, qi0Var, v81Var, z, uy0Var);
        } catch (Exception e) {
            throw new vq9(e);
        }
    }
}
