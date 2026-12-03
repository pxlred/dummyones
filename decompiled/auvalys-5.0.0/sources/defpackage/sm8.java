package defpackage;

import ai.onnxruntime.OrtSession;
import android.app.Application;
import android.graphics.Bitmap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sm8 {
    public final Application a;
    public final w31 b;
    public final iq6 c;
    public final iq6 d;
    public final iq6 e;
    public final e86 f = n62.N(null);
    public Bitmap g;
    public Bitmap h;
    public om8 i;
    public om8 j;
    public yi8 k;
    public pr8 l;
    public om8 m;
    public final nj2 n;

    public sm8(Application application, w31 w31Var, iq6 iq6Var, iq6 iq6Var2, iq6 iq6Var3) {
        this.a = application;
        this.b = w31Var;
        this.c = iq6Var;
        this.d = iq6Var2;
        this.e = iq6Var3;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new qz0((byte) 5));
        executorServiceNewSingleThreadExecutor.getClass();
        this.n = new nj2(executorServiceNewSingleThreadExecutor);
    }

    public static String a(om8 om8Var) {
        int iIdentityHashCode = System.identityHashCode(om8Var.a);
        Bitmap bitmap = om8Var.a;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = om8Var.c;
        int i2 = om8Var.d;
        g76 g76Var = om8Var.e;
        int pixel = 17;
        for (int i3 = 0; i3 < 16; i3++) {
            for (int i4 = 0; i4 < 16; i4++) {
                pixel = (pixel * 31) + bitmap.getPixel(((bitmap.getWidth() - 1) * i4) / 15, ((bitmap.getHeight() - 1) * i3) / 15);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(iIdentityHashCode);
        sb.append("|");
        sb.append(width);
        sb.append("x");
        sb.append(height);
        wl1.s(i, i2, "|", "x", sb);
        sb.append("|");
        sb.append(g76Var);
        sb.append("|");
        sb.append(pixel);
        return sb.toString();
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x01ca -> B:68:0x01ce). Please report as a decompilation issue!!! */
    public final java.lang.Object b(defpackage.om8 r26, defpackage.fk1 r27) {
        /*
            Method dump skipped, instructions count: 876
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sm8.b(om8, fk1):java.lang.Object");
    }

    public final Bitmap c(Bitmap bitmap) {
        Bitmap bitmap2 = this.g;
        if (bitmap2 == null || bitmap == null || this.h != bitmap || bitmap2.isRecycled()) {
            return null;
        }
        return bitmap2;
    }

    public final void d(Float f) {
        this.f.setValue(f);
    }

    public final void e() {
        pr8 pr8Var = this.l;
        if (pr8Var != null) {
            pr8Var.a = true;
            try {
                OrtSession.RunOptions runOptions = pr8Var.b;
                if (runOptions != null) {
                    runOptions.setTerminate(true);
                }
            } catch (Throwable unused) {
            }
        }
        this.l = null;
        yi8 yi8Var = this.k;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        this.k = null;
        d(null);
    }
}
