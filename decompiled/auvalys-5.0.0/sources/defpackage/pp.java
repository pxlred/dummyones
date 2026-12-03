package defpackage;

import android.view.View;
import android.view.translation.ViewTranslationCallback;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pp implements ViewTranslationCallback {
    public static final pp a = new pp();

    public final boolean onClearTranslation(View view) {
        f13 f13Var;
        view.getClass();
        gh contentCaptureManager$ui = ((rg) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.i0 = dh.X;
        ks3 ks3VarC = contentCaptureManager$ui.c();
        Object[] objArr = ks3VarC.c;
        long[] jArr = ks3VarC.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        tq5 tq5Var = ((sa) objArr[(i << 3) + i3]).a.d.X;
                        Object objG = tq5Var.g(tw7.F);
                        if (objG == null) {
                            objG = null;
                        }
                        if (objG != null) {
                            Object objG2 = tq5Var.g(kw7.n);
                            u3 u3Var = (u3) (objG2 != null ? objG2 : null);
                            if (u3Var != null && (f13Var = (f13) u3Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    public final boolean onHideTranslation(View view) {
        h13 h13Var;
        view.getClass();
        gh contentCaptureManager$ui = ((rg) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.i0 = dh.X;
        ks3 ks3VarC = contentCaptureManager$ui.c();
        Object[] objArr = ks3VarC.c;
        long[] jArr = ks3VarC.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        tq5 tq5Var = ((sa) objArr[(i << 3) + i3]).a.d.X;
                        Object objG = tq5Var.g(tw7.F);
                        if (objG == null) {
                            objG = null;
                        }
                        if (tt3.o0(objG, Boolean.TRUE)) {
                            Object objG2 = tq5Var.g(kw7.m);
                            u3 u3Var = (u3) (objG2 != null ? objG2 : null);
                            if (u3Var != null && (h13Var = (h13) u3Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    public final boolean onShowTranslation(View view) {
        h13 h13Var;
        view.getClass();
        gh contentCaptureManager$ui = ((rg) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.i0 = dh.Y;
        ks3 ks3VarC = contentCaptureManager$ui.c();
        Object[] objArr = ks3VarC.c;
        long[] jArr = ks3VarC.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        tq5 tq5Var = ((sa) objArr[(i << 3) + i3]).a.d.X;
                        Object objG = tq5Var.g(tw7.F);
                        if (objG == null) {
                            objG = null;
                        }
                        if (tt3.o0(objG, Boolean.FALSE)) {
                            Object objG2 = tq5Var.g(kw7.m);
                            u3 u3Var = (u3) (objG2 != null ? objG2 : null);
                            if (u3Var != null && (h13Var = (h13) u3Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }
}
