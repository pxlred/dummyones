package defpackage;

import android.content.Context;
import android.util.Log;
import android.widget.Toast;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u62 implements ks2 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Context Y;

    public u62(im1 im1Var, Context context) {
        this.X = (byte) 2;
        this.Y = context;
    }

    @Override // defpackage.ks2
    public final Object h(Object obj, ek1 ek1Var) {
        Object tg7Var;
        switch (this.X) {
            case 0:
                try {
                    this.Y.getSharedPreferences("downloads_images", 0).edit().putInt("image_cache_max_mb", ((Number) obj).intValue()).apply();
                } catch (Throwable unused) {
                }
                return dj9.a;
            case 1:
                Toast.makeText(this.Y, ((Number) obj).intValue(), 0).show();
                return dj9.a;
            default:
                dj9 dj9Var = dj9.a;
                int iIntValue = ((Number) obj).intValue();
                qb8 qb8Var = qb8.a;
                qb8.e = iIntValue;
                b58 b58Var = qb8.b;
                if (b58Var != null) {
                    try {
                        pb8 pb8Var = qb8.c;
                        long j = iIntValue < 0 ? Long.MAX_VALUE : iIntValue * 1048576;
                        pb8Var.getClass();
                        synchronized (b58Var) {
                            pb8Var.a = j;
                            pb8Var.a(b58Var, 0L);
                        }
                        tg7Var = dj9Var;
                    } catch (Throwable th) {
                        tg7Var = new tg7(th);
                    }
                    Throwable thA = ug7.a(tg7Var);
                    if (thA != null) {
                        Log.w("AuvalysCache", "applying cache limit failed", thA);
                    }
                    if (iIntValue == 0) {
                        qb8.a.a(this.Y);
                    }
                }
                return dj9Var;
        }
    }

    public /* synthetic */ u62(Context context, byte b) {
        this.X = b;
        this.Y = context;
    }
}
