package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class cw3 {
    public static final rb2 a = new rb2(new do3((byte) 9), (byte) 1);

    public static final void a(final f13 f13Var, final float f, boolean z, final f13 f13Var2, lf1 lf1Var, final int i, final int i2) {
        final boolean z2;
        int i3;
        ll5 ll5VarF0;
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-2125564570);
        int i4 = i | (b33Var.i(f13Var) ? 4 : 2) | (b33Var.d(f) ? 32 : 16);
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
            z2 = z;
        } else {
            z2 = z;
            i3 = i4 | (b33Var.h(z2) ? 256 : 128);
        }
        int i6 = i3 | (b33Var.i(f13Var2) ? 2048 : 1024);
        byte b = 0;
        if (b33Var.S(i6 & 1, (i6 & 1171) != 1170)) {
            if (i5 != 0) {
                z2 = false;
            }
            final xo6 xo6Var = (xo6) b33Var.k(a);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new float[2];
                b33Var.k0(objP);
            }
            final float[] fArr = (float[]) objP;
            mp2 mp2Var = l68.c;
            boolean z3 = (i6 & 14) == 4;
            Object objP2 = b33Var.P();
            if (z3 || objP2 == zh0Var) {
                objP2 = new m60(f13Var, (byte) 6);
                b33Var.k0(objP2);
            }
            ll5 ll5VarC = yd5.C(mp2Var, (h13) objP2);
            ll5 ll5VarB = il5.b;
            if (!z2 || xo6Var == null) {
                b33Var.b0(-1990653332);
                b33Var.q(false);
                ll5VarF0 = ll5VarB;
            } else {
                b33Var.b0(-1990878919);
                boolean zI = b33Var.i(fArr);
                Object objP3 = b33Var.P();
                if (zI || objP3 == zh0Var) {
                    objP3 = new sv3(fArr, (byte) 1);
                    b33Var.k0(objP3);
                }
                ll5VarF0 = dt1.f0(ll5VarB, (h13) objP3);
                b33Var.q(false);
            }
            ll5 ll5VarC2 = ll5VarC.c(ll5VarF0);
            boolean zG = b33Var.g(xo6Var) | ((i6 & 896) == 256) | b33Var.i(fArr) | ((i6 & 112) == 32);
            Object objP4 = b33Var.P();
            if (zG || objP4 == zh0Var) {
                objP4 = new h13() { // from class: uv3
                    @Override // defpackage.h13
                    public final Object b(Object obj) {
                        n92 n92Var = (n92) obj;
                        n92Var.getClass();
                        xo6 xo6Var2 = xo6Var;
                        lj3 lj3Var = xo6Var2 != null ? (lj3) xo6Var2.a.getValue() : null;
                        if (z2 && lj3Var != null && xo6Var2 != null) {
                            float f2 = xo6Var2.b;
                            float[] fArr2 = fArr;
                            cw3.d(n92Var, xo6Var2, lj3Var, f2 - fArr2[0], xo6Var2.c - fArr2[1]);
                        }
                        n92.I0(n92Var, p81.c(-72057594037927936L, f), 0L, 0L, 0.0f, null, 0, 126);
                        return dj9.a;
                    }
                };
                b33Var.k0(objP4);
            }
            ll5 ll5VarK = y06.K(ll5VarC2, (h13) objP4);
            if (f13Var2 != null) {
                b33Var.b0(1736912730);
                boolean z4 = (i6 & 7168) == 2048;
                Object objP5 = b33Var.P();
                if (z4 || objP5 == zh0Var) {
                    objP5 = new wv3(f13Var2, b);
                    b33Var.k0(objP5);
                }
                ll5VarB = xt8.b(ll5VarB, dj9.a, (PointerInputEventHandler) objP5);
            } else {
                b33Var.b0(1736914542);
            }
            b33Var.q(false);
            de0.a(ll5VarK.c(ll5VarB), b33Var, 0);
        } else {
            b33Var.V();
        }
        final boolean z5 = z2;
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(f, z5, f13Var2, i, i2) { // from class: vv3
                public final /* synthetic */ float Y;
                public final /* synthetic */ boolean Z;
                public final /* synthetic */ f13 h0;
                public final /* synthetic */ byte i0;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.i0 = i2;
                }

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(1);
                    cw3.a(this.X, this.Y, this.Z, this.h0, (lf1) obj, iT0, this.i0);
                    return dj9.a;
                }
            };
        }
    }

    public static final void b(int i, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(704947401);
        if (b33Var.S(i & 1, i != 0)) {
            View view = (View) b33Var.k(ch.f);
            boolean zI = b33Var.i(view);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                objP = new go1(view, (byte) 1);
                b33Var.k0(objP);
            }
            mj7.R(view, (h13) objP, b33Var);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ne1(i, (byte) 29);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(xo6 xo6Var, Context context, fk1 fk1Var) {
        xv3 xv3Var;
        Activity activity;
        Window window;
        int width;
        int[] iArr;
        xo6 xo6Var2;
        Bitmap bitmap;
        int i;
        int i2;
        Bitmap bitmap2;
        int[] iArr2;
        xo6 xo6Var3;
        if (fk1Var instanceof xv3) {
            xv3Var = (xv3) fk1Var;
            int i3 = xv3Var.n0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                xv3Var.n0 = i3 - Integer.MIN_VALUE;
            } else {
                xv3Var = new xv3(fk1Var);
            }
        }
        Object objO = xv3Var.m0;
        int i4 = xv3Var.n0;
        byte b = 2;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i4 == 0) {
            x32.R(objO);
            context.getClass();
            Context baseContext = context;
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (baseContext instanceof Activity) {
                    activity = (Activity) baseContext;
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            if (activity != null && (window = activity.getWindow()) != null) {
                View decorView = window.getDecorView();
                decorView.getClass();
                width = decorView.getWidth();
                int height = decorView.getHeight();
                if (width > 0 && height > 0) {
                    iArr = new int[2];
                    decorView.getLocationOnScreen(iArr);
                    int i5 = width / 12;
                    if (i5 < 1) {
                        i5 = 1;
                    }
                    int i6 = height / 12;
                    if (i6 < 1) {
                        i6 = 1;
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i5, i6, Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap.getClass();
                    xo6Var2 = xo6Var;
                    xv3Var.h0 = xo6Var2;
                    xv3Var.i0 = iArr;
                    xv3Var.j0 = bitmapCreateBitmap;
                    xv3Var.k0 = width;
                    xv3Var.l0 = height;
                    xv3Var.n0 = 1;
                    dt0 dt0Var = new dt0(1, a52.N(xv3Var));
                    dt0Var.q();
                    try {
                        PixelCopy.request(window, bitmapCreateBitmap, new yv3(dt0Var), new Handler(Looper.getMainLooper()));
                    } catch (Throwable unused) {
                        if (dt0Var.p() instanceof mw5) {
                            dt0Var.u(Boolean.FALSE);
                        }
                    }
                    objO = dt0Var.o();
                    if (objO != jm1Var) {
                        bitmap = bitmapCreateBitmap;
                        i = height;
                    }
                    return jm1Var;
                }
            }
            return dj9Var;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = xv3Var.l0;
            i2 = xv3Var.k0;
            bitmap2 = xv3Var.j0;
            iArr2 = xv3Var.i0;
            xo6Var3 = xv3Var.h0;
            x32.R(objO);
            xo6Var3.b = iArr2[0];
            xo6Var3.c = iArr2[1];
            xo6Var3.d = i2;
            xo6Var3.e = i;
            xo6Var3.a.setValue(new ti(bitmap2));
            return dj9Var;
        }
        i = xv3Var.l0;
        width = xv3Var.k0;
        bitmap = xv3Var.j0;
        iArr = xv3Var.i0;
        xo6Var2 = xv3Var.h0;
        x32.R(objO);
        if (((Boolean) objO).booleanValue()) {
            px1 px1Var = w32.a;
            qe qeVar = new qe(bitmap, ek1Var, b);
            xv3Var.h0 = xo6Var2;
            xv3Var.i0 = iArr;
            xv3Var.j0 = bitmap;
            xv3Var.k0 = width;
            xv3Var.l0 = i;
            xv3Var.n0 = 2;
            if (rr5.x0(px1Var, qeVar, xv3Var) != jm1Var) {
                i2 = width;
                bitmap2 = bitmap;
                iArr2 = iArr;
                xo6Var3 = xo6Var2;
                xo6Var3.b = iArr2[0];
                xo6Var3.c = iArr2[1];
                xo6Var3.d = i2;
                xo6Var3.e = i;
                xo6Var3.a.setValue(new ti(bitmap2));
            }
            return jm1Var;
        }
        return dj9Var;
    }

    public static void d(n92 n92Var, xo6 xo6Var, lj3 lj3Var, float f, float f2) {
        Bitmap bitmap = ((ti) lj3Var).a;
        n92.v0(n92Var, lj3Var, 0L, (bitmap.getWidth() << 32) | (bitmap.getHeight() & 4294967295L), (k75.m0(f) << 32) | (k75.m0(f2) & 4294967295L), (xo6Var.d << 32) | (xo6Var.e & 4294967295L), 1.0f, null, 1, 448);
    }

    public static final ll5 e(ll5 ll5Var, aq5 aq5Var, lf1 lf1Var, int i) {
        ll5Var.getClass();
        aq5Var.getClass();
        long j = ((k76) ((b33) lf1Var).k(i89.a)).n ? 2666130975108366336L : 1657324662872342528L;
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (objP == zh0Var) {
            objP = rr5.a(0.0f);
            b33Var.k0(objP);
        }
        um umVar = (um) objP;
        boolean zI = b33Var.i(umVar);
        Object objP2 = b33Var.P();
        byte b = 0;
        if (zI || objP2 == zh0Var) {
            objP2 = new aw3(aq5Var, umVar, null, b);
            b33Var.k0(objP2);
        }
        mj7.W(b33Var, (v13) objP2, aq5Var);
        boolean zI2 = b33Var.i(umVar) | b33Var.f(j);
        Object objP3 = b33Var.P();
        if (zI2 || objP3 == zh0Var) {
            objP3 = new tv3(umVar, j, b);
            b33Var.k0(objP3);
        }
        return y06.K(ll5Var, (h13) objP3);
    }

    public static final ll5 f(ll5 ll5Var, fk7 fk7Var, long j, long j2, f13 f13Var, float[] fArr, b33 b33Var, int i) {
        long j3;
        ll5Var.getClass();
        if ((i & 2) != 0) {
            j = ((k76) b33Var.k(i89.a)).n ? -60471855332458496L : -4238677454618624L;
        }
        long j4 = j;
        if ((i & 4) != 0) {
            j3 = ((k76) b33Var.k(i89.a)).n ? -4096544857806340096L : -4037485896390410240L;
        } else {
            j3 = j2;
        }
        Object obj = (i & 8) != 0 ? null : f13Var;
        float[] fArr2 = (i & 16) == 0 ? fArr : null;
        xo6 xo6Var = (xo6) b33Var.k(a);
        Object objP = b33Var.P();
        Object obj2 = kf1.a;
        if (objP == obj2) {
            objP = new float[2];
            b33Var.k0(objP);
        }
        float[] fArr3 = fArr2 == null ? (float[]) objP : fArr2;
        if (xo6Var == null || fArr2 != null) {
            b33Var.b0(604857885);
            b33Var.q(false);
        } else {
            b33Var.b0(604651177);
            boolean zI = b33Var.i(fArr3) | b33Var.g(obj);
            Object objP2 = b33Var.P();
            if (zI || objP2 == obj2) {
                objP2 = new jr2(fArr3, obj, (byte) 22);
                b33Var.k0(objP2);
            }
            ll5Var = dt1.f0(ll5Var, (h13) objP2);
            b33Var.q(false);
        }
        boolean zG = b33Var.g(fk7Var) | b33Var.g(xo6Var) | b33Var.f(j4) | b33Var.i(fArr3) | b33Var.f(j3);
        Object objP3 = b33Var.P();
        if (zG || objP3 == obj2) {
            Object rv3Var = new rv3(fk7Var, xo6Var, j4, fArr3, j3);
            b33Var.k0(rv3Var);
            objP3 = rv3Var;
        }
        return y06.L(ll5Var, (h13) objP3);
    }

    public static final ll5 g(ll5 ll5Var) {
        ll5Var.getClass();
        return xt8.b(ll5Var, dj9.a, io1.c);
    }

    public static final ll5 h(ll5 ll5Var, fk7 fk7Var, lf1 lf1Var, int i) {
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.7f);
        Float fValueOf3 = Float.valueOf(0.45f);
        Float fValueOf4 = Float.valueOf(0.0f);
        ll5Var.getClass();
        fk7Var.getClass();
        b33 b33Var = (b33) lf1Var;
        g76[] g76VarArr = ((k76) b33Var.k(i89.a)).n ? new g76[]{new g76(fValueOf4, new p81(p81.c(-4294967296L, 0.3f))), new g76(fValueOf3, new p81(p81.c(-4294967296L, 0.04f))), new g76(fValueOf2, new p81(p81.c(-4294967296L, 0.04f))), new g76(fValueOf, new p81(p81.c(-4294967296L, 0.14f)))} : new g76[]{new g76(fValueOf4, new p81(p81.c(-4294967296L, 0.95f))), new g76(fValueOf3, new p81(p81.c(-4294967296L, 0.35f))), new g76(fValueOf2, new p81(p81.c(-4294967296L, 0.35f))), new g76(fValueOf, new p81(p81.c(-4294967296L, 0.75f)))};
        boolean zG = b33Var.g(fk7Var) | b33Var.i(g76VarArr);
        Object objP = b33Var.P();
        if (zG || objP == kf1.a) {
            objP = new jr2(fk7Var, g76VarArr, (byte) 23);
            b33Var.k0(objP);
        }
        return y06.L(ll5Var, (h13) objP);
    }

    public static final ll5 i(ll5 ll5Var, float[] fArr) {
        ll5Var.getClass();
        fArr.getClass();
        return dt1.f0(ll5Var, new sv3(fArr, (byte) 0));
    }

    public static final xo6 j(lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        Context context = (Context) b33Var.k(ch.b);
        x43 x43Var = ((ez4) b33Var.k(i89.c)).c;
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        ek1 ek1Var = null;
        if (objP == zh0Var) {
            objP = (Build.VERSION.SDK_INT < 31 || !((x43Var == x43.Y || x43Var == x43.X) && q42.i0 == 0)) ? null : new xo6();
            b33Var.k0(objP);
        }
        xo6 xo6Var = (xo6) objP;
        dj9 dj9Var = dj9.a;
        Object objP2 = b33Var.P();
        if (objP2 == zh0Var) {
            objP2 = new ov3((byte) 1);
            b33Var.k0(objP2);
        }
        mj7.R(dj9Var, (h13) objP2, b33Var);
        if (xo6Var != null) {
            b33Var.b0(1090341517);
            boolean zI = b33Var.i(context);
            Object objP3 = b33Var.P();
            if (zI || objP3 == zh0Var) {
                objP3 = new i53(xo6Var, context, ek1Var, (byte) 7);
                b33Var.k0(objP3);
            }
            mj7.W(b33Var, (v13) objP3, xo6Var);
        } else {
            b33Var.b0(-559091757);
        }
        b33Var.q(false);
        return xo6Var;
    }
}
