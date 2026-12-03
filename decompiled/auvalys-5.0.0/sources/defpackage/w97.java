package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.LruCache;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w97 {
    public static final w97 a = new w97();
    public static final LruCache b = new LruCache(32);

    public static void b(Canvas canvas, float f, float f2, float f3, int i) {
        lt0 lt0Var = new lt0();
        v02 v02VarG = w02.g();
        wf wfVarA = xf.a(canvas);
        kt0 kt0Var = lt0Var.X;
        r02 r02Var = kt0Var.a;
        y64 y64Var = kt0Var.b;
        it0 it0Var = kt0Var.c;
        long j = kt0Var.d;
        kt0Var.a = v02VarG;
        kt0Var.b = y64.X;
        kt0Var.c = wfVarA;
        kt0Var.d = (Float.floatToRawIntBits(1080.0f) << 32) | (Float.floatToRawIntBits(1920.0f) & 4294967295L);
        wfVarA.i();
        long j2 = i << 32;
        mj7.w0(lt0Var, new q50(j2, j2), f3 / 373.0f, (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L), 0.0f, null, 56);
        wfVarA.q();
        kt0Var.a = r02Var;
        kt0Var.b = y64Var;
        kt0Var.c = it0Var;
        kt0Var.d = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x008a, code lost:
    
        if (r9 == r6) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Enum a(Context context, j67 j67Var, fk1 fk1Var) {
        s97 s97Var;
        String str;
        String str2;
        if (fk1Var instanceof s97) {
            s97Var = (s97) fk1Var;
            int i = s97Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                s97Var.k0 = i - Integer.MIN_VALUE;
            } else {
                s97Var = new s97(this, fk1Var);
            }
        }
        Object objX0 = s97Var.i0;
        int i2 = s97Var.k0;
        m87 m87Var = m87.Z;
        LruCache lruCache = b;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objX0);
            f67 f67Var = (f67) i81.L0(j67Var.a);
            if (f67Var == null || (str = f67Var.a.h) == null) {
                return m87Var;
            }
            d87 d87Var = (d87) lruCache.get(str);
            if (d87Var != null) {
                return d87Var.a;
            }
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            vs4 vs4Var = new vs4(context, str, ek1Var, (byte) 25);
            s97Var.h0 = str;
            s97Var.k0 = 1;
            Object objX02 = rr5.x0(mw1Var, vs4Var, s97Var);
            if (objX02 != jm1Var) {
                str2 = str;
                objX0 = objX02;
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = s97Var.h0;
            x32.R(objX0);
            d87 d87Var2 = (d87) objX0;
            lruCache.put(str2, d87Var2);
            return d87Var2.a;
        }
        str2 = s97Var.h0;
        x32.R(objX0);
        Bitmap bitmap = (Bitmap) objX0;
        if (bitmap == null) {
            return m87Var;
        }
        px1 px1Var2 = w32.a;
        qe qeVar = new qe(bitmap, ek1Var, (byte) 6);
        s97Var.h0 = str2;
        s97Var.k0 = 2;
        objX0 = rr5.x0(px1Var2, qeVar, s97Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Context context, ta7 ta7Var, float f, fk1 fk1Var) {
        u97 u97Var;
        Context context2;
        ta7 ta7Var2;
        float f2;
        if (fk1Var instanceof u97) {
            u97Var = (u97) fk1Var;
            int i = u97Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                u97Var.m0 = i - Integer.MIN_VALUE;
            } else {
                u97Var = new u97(this, fk1Var);
            }
        }
        Object objX0 = u97Var.k0;
        int i2 = u97Var.m0;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objX0);
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            vd4 vd4Var = new vd4((Object) context, (Object) ta7Var, f, ek1Var, (byte) 2);
            u97Var.h0 = context;
            u97Var.i0 = ta7Var;
            u97Var.j0 = f;
            u97Var.m0 = 1;
            objX0 = rr5.x0(mw1Var, vd4Var, u97Var);
            if (objX0 != jm1Var) {
                context2 = context;
                ta7Var2 = ta7Var;
                f2 = f;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(objX0);
                return objX0;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        float f3 = u97Var.j0;
        ta7 ta7Var3 = u97Var.i0;
        Context context3 = u97Var.h0;
        x32.R(objX0);
        f2 = f3;
        ta7Var2 = ta7Var3;
        context2 = context3;
        Bitmap[] bitmapArr = (Bitmap[]) objX0;
        px1 px1Var2 = w32.a;
        v97 v97Var = new v97(context2, ta7Var2, bitmapArr, f2, null);
        u97Var.h0 = null;
        u97Var.i0 = null;
        u97Var.j0 = f2;
        u97Var.m0 = 2;
        Object objX02 = rr5.x0(px1Var2, v97Var, u97Var);
        return objX02 == jm1Var ? jm1Var : objX02;
    }
}
