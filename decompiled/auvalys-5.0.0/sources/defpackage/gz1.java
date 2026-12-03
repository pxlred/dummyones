package defpackage;

import android.content.Context;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gz1 implements cr9 {
    public final boolean a;
    public final z33 b;
    public final ExecutorService c;
    public final i43 d;
    public final byte e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    /* JADX WARN: Multi-variable type inference failed */
    public gz1(boolean z, z33 z33Var, ExecutorService executorService, i43 i43Var, int i, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = z33Var;
        this.c = executorService;
        this.d = i43Var;
        this.e = i;
        this.f = z2;
        this.g = z3;
        this.h = z4;
    }

    @Override // defpackage.cr9
    public final /* bridge */ /* synthetic */ er9 a(Context context, qi0 qi0Var, v81 v81Var, boolean z, uy0 uy0Var) {
        return c(context, qi0Var, v81Var, z, z22.X, uy0Var);
    }

    public final DefaultVideoFrameProcessor$Factory$Builder b() {
        DefaultVideoFrameProcessor$Factory$Builder defaultVideoFrameProcessor$Factory$Builder = new DefaultVideoFrameProcessor$Factory$Builder();
        defaultVideoFrameProcessor$Factory$Builder.a = this.c;
        defaultVideoFrameProcessor$Factory$Builder.b = this.b;
        defaultVideoFrameProcessor$Factory$Builder.c = this.d;
        defaultVideoFrameProcessor$Factory$Builder.d = this.e;
        defaultVideoFrameProcessor$Factory$Builder.e = this.f;
        defaultVideoFrameProcessor$Factory$Builder.f = !this.a;
        defaultVideoFrameProcessor$Factory$Builder.g = this.g;
        defaultVideoFrameProcessor$Factory$Builder.h = this.h;
        return defaultVideoFrameProcessor$Factory$Builder;
    }

    public final iz1 c(final Context context, final qi0 qi0Var, final v81 v81Var, final boolean z, final Executor executor, final dr9 dr9Var) throws vq9 {
        ExecutorService executorServiceNewSingleThreadExecutor;
        ExecutorService executorService = this.c;
        if (executorService == null) {
            String str = ao9.a;
            executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new pg1("Effect:DefaultVideoFrameProcessor:GlThread", (byte) 1));
        } else {
            executorServiceNewSingleThreadExecutor = executorService;
        }
        final ar9 ar9Var = new ar9(executorServiceNewSingleThreadExecutor, executorService == null, new bz1(dr9Var, (byte) 1));
        z33 yq3Var = this.b;
        final boolean z2 = yq3Var == null || executorService == null;
        if (yq3Var == null) {
            yq3Var = new yq3((byte) 17);
        }
        final z33 z33Var = yq3Var;
        try {
            return (iz1) executorServiceNewSingleThreadExecutor.submit(new Callable() { // from class: fz1
                @Override // java.util.concurrent.Callable
                public final Object call() throws k43 {
                    Pair pairCreate;
                    z33 z33Var2 = z33Var;
                    gz1 gz1Var = this.a;
                    boolean z3 = gz1Var.f;
                    i43 i43Var = gz1Var.d;
                    byte b = gz1Var.e;
                    boolean z4 = gz1Var.a;
                    boolean z5 = gz1Var.g;
                    boolean z6 = gz1Var.h;
                    int i = iz1.z;
                    EGLDisplay eGLDisplayS = k75.S();
                    v81 v81Var2 = v81Var;
                    boolean zH = v81.h(v81Var2);
                    int[] iArr = zH ? k75.u : k75.t;
                    try {
                        EGLContext eGLContextQ = z33Var2.q(eGLDisplayS, 3, iArr);
                        pairCreate = Pair.create(eGLContextQ, z33Var2.M(eGLContextQ, eGLDisplayS));
                    } catch (k43 unused) {
                        EGLContext eGLContextQ2 = z33Var2.q(eGLDisplayS, 2, iArr);
                        pairCreate = Pair.create(eGLContextQ2, z33Var2.M(eGLContextQ2, eGLDisplayS));
                    }
                    u81 u81VarA = v81Var2.a();
                    u81VarA.c = 1;
                    u81VarA.d = null;
                    v81 v81VarA = u81VarA.a();
                    if (!zH) {
                        v81VarA = v81Var2;
                    }
                    dr9 dr9Var2 = dr9Var;
                    bz1 bz1Var = new bz1(dr9Var2, (byte) 0);
                    hb2 hb2Var = new hb2();
                    Context context2 = context;
                    hb2Var.b = context2;
                    hb2Var.c = v81VarA;
                    hb2Var.d = z33Var2;
                    ar9 ar9Var2 = ar9Var;
                    hb2Var.e = ar9Var2;
                    Executor executor2 = executor;
                    hb2Var.g = executor2;
                    hb2Var.f = bz1Var;
                    SparseArray sparseArray = new SparseArray();
                    hb2Var.h = sparseArray;
                    hb2Var.a = z5;
                    fr3 fr3Var = new fr3(new an2(z33Var2, ar9Var2, z4, z5));
                    sparseArray.put(1, fr3Var);
                    sparseArray.put(4, fr3Var);
                    sparseArray.put(2, new fr3(new qc0(z33Var2, ar9Var2, z6)));
                    sparseArray.put(3, new fr3(new i39(z33Var2, ar9Var2)));
                    EGLContext eGLContext = (EGLContext) pairCreate.first;
                    EGLSurface eGLSurface = (EGLSurface) pairCreate.second;
                    boolean z7 = z;
                    return new iz1(context2, z33Var2, z2, eGLDisplayS, hb2Var, ar9Var2, dr9Var2, executor2, new xp2(context2, eGLDisplayS, eGLContext, eGLSurface, v81Var2, ar9Var2, executor2, dr9Var2, i43Var, b, z7), z7, v81Var2, qi0Var, z3 ? new ye7(context2, zH) : null);
                }
            }).get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new vq9(e);
        } catch (ExecutionException e2) {
            throw new vq9(e2);
        }
    }
}
