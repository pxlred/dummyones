package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.ImageWriter;
import android.os.Build;
import android.util.Size;
import androidx.camera.core.internal.compat.quirk.OnePixelShiftQuirk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class aj3 extends jl9 {
    public static final yi3 D = new yi3();
    public hy7 A;
    public ul3 B;
    public iy7 C;
    public final Object u;
    public dj3 v;
    public ExecutorService w;
    public cd9 x;
    public Rect y;
    public Matrix z;

    public aj3(fj3 fj3Var) {
        super(fj3Var);
        this.u = new Object();
    }

    @Override // defpackage.jl9
    public final void A(Matrix matrix) {
        super.A(matrix);
        synchronized (this.u) {
            try {
                dj3 dj3Var = this.v;
                if (dj3Var != null) {
                    dj3Var.j(matrix);
                }
                this.z = matrix;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.jl9
    public final void C(Rect rect) {
        this.l = rect;
        synchronized (this.u) {
            try {
                dj3 dj3Var = this.v;
                if (dj3Var != null) {
                    dj3Var.k(rect);
                }
                this.y = rect;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x023b A[Catch: IllegalArgumentException -> 0x0241, TRY_ENTER, TryCatch #2 {IllegalArgumentException -> 0x0241, blocks: (B:29:0x00a9, B:31:0x00b7, B:111:0x023b, B:112:0x0240), top: B:123:0x00a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b7 A[Catch: IllegalArgumentException -> 0x0241, TRY_LEAVE, TryCatch #2 {IllegalArgumentException -> 0x0241, blocks: (B:29:0x00a9, B:31:0x00b7, B:111:0x023b, B:112:0x0240), top: B:123:0x00a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x019c  */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v4, types: [android.media.ImageWriter, java.lang.Object, java.lang.String, r77] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hy7 G(fj3 fj3Var, z30 z30Var) {
        Object obj;
        r77 r77Var;
        ?? r6;
        dj3 dj3Var;
        boolean z;
        boolean z2;
        int iB;
        kl8.h();
        Size size = z30Var.a;
        Executor executor = (Executor) fj3Var.a(m89.M, lj2.a());
        executor.getClass();
        byte b = 0;
        ?? r62 = 1;
        byte b2 = 6;
        int iIntValue = ((Integer) ((fj3) this.h).a(fj3.Y, 0)).intValue() == 1 ? ((Integer) ((fj3) this.h).a(fj3.Z, 6)).intValue() : 4;
        try {
            if (this.h.b() == 34) {
                if (Build.VERSION.SDK_INT < 29) {
                    qi0.n("OUTPUT_IMAGE_FORMAT_PRIVATE is only supported on Android Q (API 29) or higher.");
                    return null;
                }
                try {
                    iB = this.h.b();
                    try {
                    } catch (IllegalArgumentException e) {
                        e = e;
                    }
                } catch (IllegalArgumentException e2) {
                    e = e2;
                    r62 = 0;
                }
                if (fj3Var.a(fj3.h0, null) != null) {
                    throw new ClassCastException();
                }
                try {
                    r6 = 0;
                    r77Var = new r77(x32.k(size.getWidth(), size.getHeight(), iB, iIntValue, 256L));
                } catch (IllegalArgumentException e3) {
                    e = e3;
                    r62 = 0;
                    o32.f0("ImageAnalysis", "Failed to create ImageReader with USAGE_GPU_SAMPLED_IMAGE, falling back to default usage.", e);
                    obj = r62;
                    int iB2 = this.h.b();
                    if (fj3Var.a(fj3.h0, obj) == null) {
                    }
                }
                synchronized (this.u) {
                    H();
                    dj3Var = this.v;
                }
                if (d() != null) {
                    z = ((Boolean) ((fj3) this.h).a(fj3.k0, Boolean.FALSE)).booleanValue() && i(d(), false) % 180 != 0;
                }
                int height = z ? size.getHeight() : size.getWidth();
                int width = z ? size.getWidth() : size.getHeight();
                fj3 fj3Var2 = (fj3) this.h;
                i30 i30Var = fj3.i0;
                int i = ((Integer) fj3Var2.a(i30Var, 1)).intValue() == 2 ? 1 : 35;
                boolean z3 = this.h.b() == 35 && ((Integer) ((fj3) this.h).a(i30Var, 1)).intValue() == 2;
                boolean z4 = this.h.b() == 35 && ((Integer) ((fj3) this.h).a(i30Var, 1)).intValue() == 3;
                if (this.h.b() == 35) {
                    z2 = ((Boolean) ((fj3) this.h).a(fj3.k0, Boolean.FALSE)).booleanValue() || Boolean.TRUE.equals((Boolean) ((fj3) this.h).a(fj3.j0, r6));
                }
                r77 r77Var2 = (z3 || (z2 && !z4)) ? new r77(x32.k(height, width, i, r77Var.q(), 0L)) : r6;
                if (r77Var2 != null) {
                    synchronized (dj3Var.x0) {
                        r77 r77Var3 = dj3Var.l0;
                        if (r77Var3 != null) {
                            r77Var3.i();
                            dj3Var.l0 = r6;
                        }
                        ImageWriter imageWriter = dj3Var.m0;
                        if (imageWriter != null) {
                            imageWriter.close();
                            dj3Var.m0 = r6;
                        }
                        dj3Var.l0 = r77Var2;
                    }
                }
                I();
                r77Var.p(dj3Var, executor);
                hy7 hy7VarD = hy7.d(fj3Var, z30Var.a);
                wg1 wg1Var = z30Var.f;
                if (wg1Var != null) {
                    hy7VarD.b.f(wg1Var);
                }
                ul3 ul3Var = this.B;
                if (ul3Var != null) {
                    ul3Var.a();
                }
                ul3 ul3Var2 = new ul3(r77Var.getSurface(), size, this.h.b());
                this.B = ul3Var2;
                r55.c0(ul3Var2.e).a(new vp2(r77Var, r77Var2, b2), s55.B());
                hy7VarD.h = z30Var.d;
                a(hy7VarD, z30Var);
                hy7VarD.b(this.B, z30Var.c, r6, -1);
                iy7 iy7Var = this.C;
                if (iy7Var != null) {
                    iy7Var.b();
                }
                iy7 iy7Var2 = new iy7(new ui3(this, dj3Var, b));
                this.C = iy7Var2;
                hy7VarD.f = iy7Var2;
                return hy7VarD;
            }
            obj = null;
            int iB22 = this.h.b();
            if (fj3Var.a(fj3.h0, obj) == null) {
                throw new ClassCastException();
            }
            r77Var = new r77(x32.k(size.getWidth(), size.getHeight(), iB22, iIntValue, 0L));
            r6 = obj;
            synchronized (this.u) {
            }
        } catch (IllegalArgumentException e4) {
            if (this.h.b() == 34) {
                throw new IllegalArgumentException("Failed to allocate ImageReader for OUTPUT_IMAGE_FORMAT_PRIVATE on the device.", e4);
            }
            throw e4;
        }
    }

    public final void H() {
        dj3 ej3Var;
        cd9 cd9Var;
        synchronized (this.u) {
            try {
                fj3 fj3Var = (fj3) this.h;
                if (((Integer) fj3Var.a(fj3.Y, 0)).intValue() == 1) {
                    ej3Var = new ej3();
                    this.v = ej3Var;
                } else {
                    ij3 ij3Var = new ij3((Executor) fj3Var.a(m89.M, lj2.a()));
                    this.v = ij3Var;
                    ej3Var = ij3Var;
                }
                ej3Var.h0 = ((Integer) ((fj3) this.h).a(fj3.i0, 1)).intValue();
                this.v.i0 = ((Boolean) ((fj3) this.h).a(fj3.k0, Boolean.FALSE)).booleanValue();
                ep0 ep0VarD = d();
                Boolean bool = (Boolean) ((fj3) this.h).a(fj3.j0, null);
                boolean zA = ep0VarD != null ? ep0VarD.r().D().a(OnePixelShiftQuirk.class) : false;
                dj3 dj3Var = this.v;
                if (bool != null) {
                    zA = bool.booleanValue();
                }
                dj3Var.j0 = zA;
                if (ep0VarD != null) {
                    this.v.Y = i(ep0VarD, false);
                }
                Rect rect = this.y;
                if (rect != null) {
                    this.v.k(rect);
                }
                Matrix matrix = this.z;
                if (matrix != null) {
                    this.v.j(matrix);
                }
                ExecutorService executorService = this.w;
                if (executorService != null && (cd9Var = this.x) != null) {
                    this.v.i(executorService, cd9Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void I() {
        synchronized (this.u) {
            try {
                ep0 ep0VarD = d();
                if (ep0VarD != null) {
                    this.v.Y = i(ep0VarD, false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.jl9
    public final im9 g(boolean z, lm9 lm9Var) {
        D.getClass();
        fj3 fj3Var = yi3.a;
        wg1 wg1VarA = lm9Var.a(fj3Var.o(), 1);
        if (z) {
            wg1VarA = wg1.l(wg1VarA, fj3Var);
        }
        if (wg1VarA == null) {
            return null;
        }
        return new fj3(k26.m(((xi3) l(wg1VarA)).Y));
    }

    @Override // defpackage.jl9
    public final im9 t(cp0 cp0Var, hm9 hm9Var) {
        synchronized (this.u) {
        }
        return hm9Var.k();
    }

    public final String toString() {
        return "ImageAnalysis:".concat(h());
    }

    @Override // defpackage.jl9
    public final void u(int i) {
        if (B(i)) {
            I();
        }
    }

    @Override // defpackage.jl9
    public final z30 x(wg1 wg1Var) {
        this.A.a(wg1Var);
        Object[] objArr = {this.A.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        E(Collections.unmodifiableList(arrayList));
        eb2 eb2VarB = this.i.b();
        eb2VarB.j0 = wg1Var;
        return eb2VarB.a();
    }

    @Override // defpackage.jl9
    public final z30 y(z30 z30Var, z30 z30Var2) {
        o32.z("ImageAnalysis", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + z30Var + ", secondaryStreamSpec " + z30Var2);
        fj3 fj3Var = (fj3) this.h;
        f();
        hy7 hy7VarG = G(fj3Var, z30Var);
        this.A = hy7VarG;
        Object[] objArr = {hy7VarG.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        E(Collections.unmodifiableList(arrayList));
        return z30Var;
    }

    @Override // defpackage.jl9
    public final void z() {
        kl8.h();
        iy7 iy7Var = this.C;
        if (iy7Var != null) {
            iy7Var.b();
            this.C = null;
        }
        ul3 ul3Var = this.B;
        if (ul3Var != null) {
            ul3Var.a();
            this.B = null;
        }
        synchronized (this.u) {
            dj3 dj3Var = this.v;
            dj3Var.y0 = false;
            dj3Var.c();
            synchronized (dj3Var.x0) {
                r77 r77Var = dj3Var.l0;
                if (r77Var != null) {
                    r77Var.i();
                    dj3Var.l0 = null;
                }
                ImageWriter imageWriter = dj3Var.m0;
                if (imageWriter != null) {
                    imageWriter.close();
                    dj3Var.m0 = null;
                }
            }
            this.v = null;
        }
    }
}
