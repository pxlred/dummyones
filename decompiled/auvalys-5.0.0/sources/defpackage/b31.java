package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.view.TextureView;
import java.io.File;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b31 {
    public final Context a;
    public el2 c;
    public File d;
    public long e;
    public TextureView f;
    public q8 i;
    public eb j;
    public boolean k;
    public final y21 l;
    public final y21 m;
    public final Handler b = new Handler(Looper.getMainLooper());
    public final WeakHashMap g = new WeakHashMap();
    public it9 h = it9.d;
    public final a31 n = new a31(this);

    /* JADX WARN: Type inference failed for: r2v4, types: [y21] */
    /* JADX WARN: Type inference failed for: r2v5, types: [y21] */
    public b31(Context context) {
        this.a = context;
        final byte b = 0;
        this.l = new Runnable(this) { // from class: y21
            public final /* synthetic */ b31 Y;

            {
                this.Y = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                b31 b31Var = this.Y;
                switch (b2) {
                    case 0:
                        el2 el2Var = b31Var.c;
                        if (el2Var != null) {
                            b31Var.e = el2Var.K0();
                            el2Var.stop();
                            break;
                        }
                        break;
                    default:
                        Handler handler = b31Var.b;
                        handler.removeCallbacks(b31Var.l);
                        handler.removeCallbacks(b31Var.m);
                        el2 el2Var2 = b31Var.c;
                        if (el2Var2 != null) {
                            el2Var2.p0(b31Var.n);
                            try {
                                el2Var2.i1();
                            } catch (Throwable unused) {
                            }
                        }
                        b31Var.c = null;
                        b31Var.d = null;
                        b31Var.f = null;
                        b31Var.k = false;
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.m = new Runnable(this) { // from class: y21
            public final /* synthetic */ b31 Y;

            {
                this.Y = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                b31 b31Var = this.Y;
                switch (b22) {
                    case 0:
                        el2 el2Var = b31Var.c;
                        if (el2Var != null) {
                            b31Var.e = el2Var.K0();
                            el2Var.stop();
                            break;
                        }
                        break;
                    default:
                        Handler handler = b31Var.b;
                        handler.removeCallbacks(b31Var.l);
                        handler.removeCallbacks(b31Var.m);
                        el2 el2Var2 = b31Var.c;
                        if (el2Var2 != null) {
                            el2Var2.p0(b31Var.n);
                            try {
                                el2Var2.i1();
                            } catch (Throwable unused) {
                            }
                        }
                        b31Var.c = null;
                        b31Var.d = null;
                        b31Var.f = null;
                        b31Var.k = false;
                        break;
                }
            }
        };
    }

    public final void a(TextureView textureView) {
        float width = textureView.getWidth();
        float height = textureView.getHeight();
        it9 it9Var = this.h;
        float f = it9Var.a * it9Var.c;
        float f2 = it9Var.b;
        if (width <= 0.0f || height <= 0.0f || f <= 0.0f || f2 <= 0.0f) {
            return;
        }
        float fMax = Math.max(width / f, height / f2);
        Matrix matrix = new Matrix();
        matrix.setScale((f * fMax) / width, (f2 * fMax) / height, width / 2.0f, height / 2.0f);
        textureView.setTransform(matrix);
    }
}
