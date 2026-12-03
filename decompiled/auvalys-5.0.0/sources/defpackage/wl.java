package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Random;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wl extends ThreadLocal {
    public final /* synthetic */ byte a;

    public /* synthetic */ wl(byte b) {
        this.a = b;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.a) {
            case 0:
                Choreographer choreographer = Choreographer.getInstance();
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper != null) {
                    yl ylVar = new yl(choreographer, f72.z(looperMyLooper));
                    return bi1.I(ylVar, ylVar.p0);
                }
                qi0.p("no Looper on this thread");
                return null;
            case 1:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                simpleDateFormat.setLenient(false);
                simpleDateFormat.setTimeZone(zn9.e);
                return simpleDateFormat;
            case 2:
                return new HashMap();
            case 3:
                return new HashMap();
            case 4:
                return new Random();
            default:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    return s55.B();
                }
                if (Looper.myLooper() != null) {
                    return new u83(new Handler(Looper.myLooper()));
                }
                return null;
        }
    }
}
