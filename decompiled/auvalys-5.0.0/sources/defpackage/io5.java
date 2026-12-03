package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class io5 {
    public static final Handler a = new Handler(Looper.getMainLooper());

    public static void a(Context context, int i, Object[] objArr, boolean z) {
        context.getClass();
        String string = context.getString(i, Arrays.copyOf(objArr, objArr.length));
        string.getClass();
        b(context, string, z);
    }

    public static void b(Context context, String str, boolean z) {
        context.getClass();
        a.post(new ho5(context.getApplicationContext(), str, z));
    }
}
