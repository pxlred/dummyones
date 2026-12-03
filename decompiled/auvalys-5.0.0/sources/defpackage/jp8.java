package defpackage;

import ai.onnxruntime.R;
import android.content.res.Configuration;
import android.view.View;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class jp8 {
    public static final boolean a(AbstractCollection abstractCollection) {
        abstractCollection.getClass();
        if (abstractCollection.isEmpty()) {
            return false;
        }
        Iterator it = abstractCollection.iterator();
        while (it.hasNext()) {
            jl9 jl9Var = (jl9) it.next();
            if (jl9Var == null || !m(jl9Var)) {
                if (jl9Var instanceof eo8) {
                    HashSet hashSet = ((eo8) jl9Var).v.X;
                    hashSet.getClass();
                    if (a(hashSet)) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final int b(lf1 lf1Var) {
        Configuration configuration = (Configuration) ((b33) lf1Var).k(ch.a);
        return configuration.screenHeightDp < configuration.screenWidthDp ? 0 : 1;
    }

    public static final int c(CharSequence charSequence, int i) {
        int length = charSequence.length();
        while (i < length) {
            if (charSequence.charAt(i) == '\n') {
                return i;
            }
            i++;
        }
        return charSequence.length();
    }

    public static final int d(CharSequence charSequence, int i) {
        while (i > 0) {
            if (charSequence.charAt(i - 1) == '\n') {
                return i;
            }
            i--;
        }
        return 0;
    }

    public static final bi4 e(View view) {
        view.getClass();
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_lifecycle_owner);
            bi4 bi4Var = tag instanceof bi4 ? (bi4) tag : null;
            if (bi4Var != null) {
                return bi4Var;
            }
            Object objD = lo8.d(view);
            view = objD instanceof View ? (View) objD : null;
        }
        return null;
    }

    public static final cp f(h69 h69Var) {
        cp cpVar = h69Var.a;
        long j = h69Var.b;
        cpVar.getClass();
        return cpVar.subSequence(q79.f(j), q79.e(j));
    }

    public static final cp g(h69 h69Var, int i) {
        cp cpVar = h69Var.a;
        cp cpVar2 = h69Var.a;
        long j = h69Var.b;
        int iE = q79.e(j);
        int iE2 = q79.e(j);
        int length = iE2 + i;
        if (((i ^ length) & (iE2 ^ length)) < 0) {
            length = cpVar2.Y.length();
        }
        return cpVar.subSequence(iE, Math.min(length, cpVar2.Y.length()));
    }

    public static final cp h(h69 h69Var, int i) {
        cp cpVar = h69Var.a;
        long j = h69Var.b;
        int iF = q79.f(j);
        int i2 = iF - i;
        if (((iF ^ i2) & (i ^ iF)) < 0) {
            i2 = 0;
        }
        return cpVar.subSequence(Math.max(0, i2), q79.f(j));
    }

    public static final mt9 i(ArrayList arrayList, h13 h13Var) {
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            int iS = ((im9) h13Var.b((jl9) obj)).s();
            if (iS != 0) {
                if (i2 != iS && i2 != 0) {
                    o32.e0("UseCaseUtil", wl1.l("Unexpected configurations: Overwriting current previewStabilizationMode(", i2, ") with useCasePreviewStabilization(", iS, ")!"));
                }
                i2 = iS;
            }
        }
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            int iP = ((im9) h13Var.b((jl9) obj2)).p();
            if (iP != 0) {
                if (i != iP && i != 0) {
                    o32.e0("UseCaseUtil", wl1.l("Unexpected configurations: Overwriting current videoStabilizationMode(", i, ") with useCaseVideoStabilization(", iP, ")!"));
                }
                i = iP;
            }
        }
        mt9.X.getClass();
        return (i2 == 1 || i == 1) ? mt9.Z : i2 == 2 ? mt9.i0 : i == 2 ? mt9.h0 : mt9.Y;
    }

    public static int j(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 4) {
            return 2;
        }
        if (i == 8) {
            return 3;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 32) {
            return 5;
        }
        if (i == 64) {
            return 6;
        }
        if (i == 128) {
            return 7;
        }
        if (i == 256) {
            return 8;
        }
        if (i == 512) {
            return 9;
        }
        qi0.n(u06.k(i, "type needs to be >= FIRST and <= LAST, type="));
        return 0;
    }

    public static final int k(int i, int i2) {
        return (i >> i2) & 31;
    }

    public static final Object[] l(Object[] objArr, int i, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        rt.B0(0, i, 6, objArr, objArr2);
        rt.y0(i + 2, i, objArr.length, objArr, objArr2);
        objArr2[i] = obj;
        objArr2[i + 1] = obj2;
        return objArr2;
    }

    public static final boolean m(jl9 jl9Var) {
        jl9Var.getClass();
        if (jl9Var.h.g(im9.b0)) {
            return jl9Var.h.o() == km9.h0;
        }
        o32.D("UseCaseUtil", jl9Var + " UseCase does not have capture type.");
        return false;
    }

    public static final Object[] n(int i, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 2];
        rt.B0(0, i, 6, objArr, objArr2);
        rt.y0(i, i + 2, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public static final Object[] o(int i, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 1];
        rt.B0(0, i, 6, objArr, objArr2);
        rt.y0(i, i + 1, objArr.length, objArr, objArr2);
        return objArr2;
    }
}
