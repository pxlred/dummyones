package defpackage;

import android.app.Activity;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class uk implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ uk(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.Y = z;
        this.i0 = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [android.view.ViewTreeObserver$OnWindowFocusChangeListener, zq] */
    @Override // defpackage.h13
    public final Object b(Object obj) {
        SurfaceTexture surfaceTexture;
        byte b = this.X;
        Matrix matrix = null;
        byte b2 = 1;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.i0;
        boolean z = this.Y;
        Object obj3 = this.h0;
        Object obj4 = this.Z;
        switch (b) {
            case 0:
                lj3 lj3Var = (lj3) obj3;
                ad0 ad0Var = (ad0) obj2;
                r74 r74Var = (r74) obj;
                r74Var.d();
                lt0 lt0Var = r74Var.X;
                if (((Boolean) ((f13) obj4).a()).booleanValue()) {
                    if (z) {
                        long jP0 = lt0Var.P0();
                        eq eqVar = lt0Var.Y;
                        long jF = eqVar.F();
                        eqVar.z().i();
                        try {
                            ((n85) eqVar.Y).I(-1.0f, 1.0f, jP0);
                            n92.l0(r74Var, lj3Var, ad0Var, 46);
                        } finally {
                        }
                    } else {
                        n92.l0(r74Var, lj3Var, ad0Var, 46);
                    }
                }
                return dj9Var;
            case 1:
                Activity activity = (Activity) obj4;
                ei4 ei4Var = (ei4) obj3;
                final View view = (View) obj2;
                ((k42) obj).getClass();
                final Window window = activity != null ? activity.getWindow() : null;
                if (window == null || !z) {
                    return new ik((byte) 1);
                }
                xm xmVar = new xm(window, view, b2);
                ?? r15 = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: zq
                    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
                    public final void onWindowFocusChanged(boolean z2) {
                        if (z2) {
                            tc7 tc7Var = new tc7(view);
                            int i = Build.VERSION.SDK_INT;
                            Window window2 = window;
                            c0a e0aVar = i >= 35 ? new e0a(window2, tc7Var, (byte) 1) : i >= 30 ? new c0a(window2, tc7Var, (byte) 1) : new c0a(window2, tc7Var, (byte) 0);
                            e0aVar.r();
                            e0aVar.l(1);
                        }
                    }
                };
                tc7 tc7Var = new tc7(view);
                int i = Build.VERSION.SDK_INT;
                c0a e0aVar = i >= 35 ? new e0a(window, tc7Var, (byte) 1) : i >= 30 ? new c0a(window, tc7Var, (byte) 1) : new c0a(window, tc7Var, (byte) 0);
                e0aVar.r();
                e0aVar.l(1);
                ei4Var.a(xmVar);
                view.getViewTreeObserver().addOnWindowFocusChangeListener(r15);
                return new kr(ei4Var, xmVar, view, r15, window);
            case 2:
                th6 th6Var = (th6) obj3;
                zq5 zq5Var = (zq5) obj2;
                boolean z2 = ((Float.intBitsToFloat((int) (((dy5) obj).a >> 32)) > (((float) ((int) (((cu8) ((vn6) obj4)).C0 >> 32))) / 2.0f) ? 1 : (Float.intBitsToFloat((int) (((dy5) obj).a >> 32)) == (((float) ((int) (((cu8) ((vn6) obj4)).C0 >> 32))) / 2.0f) ? 0 : -1)) < 0) != z;
                long jM = th6Var.m() + (z2 ? -5000L : 5000L);
                long jH = th6Var.j.h();
                th6Var.q(v62.C(jM, 0L, jH < 0 ? 0L : jH));
                zq5Var.setValue(new g76(5, Boolean.valueOf(z2)));
                return dj9Var;
            case 3:
                ud6 ud6Var = (ud6) obj3;
                ud6 ud6Var2 = (ud6) obj2;
                td6 td6Var = (td6) obj;
                td6Var.getClass();
                if (!((Boolean) ((pj8) obj4).getValue()).booleanValue()) {
                    td6Var.x(ud6Var, 0, 0, 0.0f);
                }
                if (!z) {
                    td6Var.x(ud6Var2, 0, ud6Var.Y, 0.0f);
                }
                return dj9Var;
            case 4:
                sj sjVar = (sj) obj4;
                k76 k76Var = (k76) obj3;
                bq8 bq8Var = (bq8) obj2;
                r74 r74Var2 = (r74) obj;
                r74Var2.getClass();
                lt0 lt0Var2 = r74Var2.X;
                eq eqVar2 = lt0Var2.Y;
                long jF2 = eqVar2.F();
                eqVar2.z().i();
                try {
                    ((n85) eqVar2.Y).w(sjVar);
                    n92.I0(r74Var2, k76Var.b, 0L, 0L, 0.0f, null, 0, 126);
                    eqVar2.z().q();
                    eqVar2.R(jF2);
                    r74Var2.d();
                    if (z) {
                        eq eqVar3 = lt0Var2.Y;
                        long jF3 = eqVar3.F();
                        eqVar3.z().i();
                        try {
                            ((n85) eqVar3.Y).w(sjVar);
                            n92.d1(r74Var2, sjVar, k76Var.d, 0.0f, bq8Var, 52);
                        } finally {
                        }
                    }
                    return dj9Var;
                } finally {
                }
            case 5:
                aj0 aj0Var = (aj0) obj4;
                String str = ((aj7) obj3).X;
                pj8 pj8Var = (pj8) obj2;
                ((Boolean) obj).getClass();
                aj0Var.c1(p25.p, z ? kz7.n0((Set) pj8Var.getValue(), str) : kz7.t0((Set) pj8Var.getValue(), str));
                return dj9Var;
            default:
                zu9 zu9Var = (zu9) obj4;
                h13 h13Var = (h13) obj3;
                float[] fArr = (float[]) obj2;
                yu9 yu9Var = (yu9) obj;
                if (!us3.a(0L, 0L) && (surfaceTexture = yu9Var.getSurfaceTexture()) != null) {
                    surfaceTexture.setDefaultBufferSize(0, 0);
                }
                zu9Var.getClass();
                if (yu9Var.getSurfaceTextureListener() != zu9Var) {
                    h13Var.b(zu9Var);
                    yu9Var.setSurfaceTextureListener(zu9Var);
                }
                yu9Var.setOpaque(z);
                if (fArr != null) {
                    matrix = zu9Var.d;
                    s55.M(matrix, fArr);
                }
                yu9Var.setTransform(matrix);
                return dj9Var;
        }
    }

    public /* synthetic */ uk(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = z;
        this.h0 = obj2;
        this.i0 = obj3;
    }
}
