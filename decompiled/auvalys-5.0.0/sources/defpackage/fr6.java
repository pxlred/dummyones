package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.BlurMaskFilter;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fr6 {
    public Bitmap A;
    public y01 B;
    public final ArrayList C;
    public final my5[] D;
    public my5 E;
    public my5 F;
    public Bitmap G;
    public Bitmap H;
    public Bitmap I;
    public byte[] J;
    public int[] K;
    public int[] L;
    public int[] M;
    public final Rect N;
    public Bitmap O;
    public Bitmap P;
    public final ArrayList Q;
    public final ArrayList R;
    public final boolean[] S;
    public final List T;
    public final int U;
    public final ed2 V;
    public final br6 a;
    public final fp6 b;
    public final ne7 c;
    public final int d;
    public final int e;
    public final boolean f;
    public final boolean g;
    public final np7 h;
    public final short i;
    public final short j;
    public final float k;
    public final float l;
    public final float m;
    public final c53 n;
    public final ArrayList o;
    public final y01 p;
    public final Matrix q;
    public final boolean r;
    public final boolean s;
    public final boolean t;
    public final float u;
    public final float v;
    public final int w;
    public final long[] x;
    public int y;
    public Bitmap z;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x05be  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0325  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fr6(br6 br6Var, fp6 fp6Var, ne7 ne7Var, int i, int i2, boolean z, boolean z2, np7 np7Var) throws Throwable {
        Throwable th;
        boolean z3;
        ed2 ed2Var;
        boolean z4;
        int i3;
        y01 y01Var;
        List<w69> list;
        Bitmap bitmap;
        int i4;
        Matrix matrix;
        List list2;
        List list3;
        List list4;
        fp6Var.getClass();
        ne7Var.getClass();
        this.a = br6Var;
        this.b = fp6Var;
        this.c = ne7Var;
        this.d = i;
        this.e = i2;
        this.f = z;
        this.g = z2;
        this.h = np7Var;
        or6 or6Var = fp6Var.a;
        short s = or6Var.X;
        this.i = s;
        short s2 = or6Var.Y;
        this.j = s2;
        float f = i / s;
        this.k = f;
        this.l = i2 / s2;
        this.m = f;
        this.n = fp6Var.e;
        ps3 ps3VarQ = r55.Q(fp6Var.b);
        ArrayList arrayList = new ArrayList(j81.r0(ps3VarQ, 10));
        Iterator it = ps3VarQ.iterator();
        while (true) {
            os3 os3Var = (os3) it;
            if (!os3Var.Z) {
                break;
            }
            int iNextInt = os3Var.nextInt();
            List list5 = this.c.b.a;
            arrayList.add(Integer.valueOf(((Number) ((iNextInt < 0 || iNextInt >= list5.size()) ? -9462584 : list5.get(iNextInt))).intValue()));
        }
        this.o = arrayList;
        y01 y01Var2 = this.c.c;
        this.p = y01Var2;
        this.q = y01Var2 != null ? br6.l(this.b, y01Var2, (Bitmap) y01Var2.c) : null;
        np7 np7Var2 = this.h;
        boolean z5 = np7Var2 != np7.X;
        this.r = z5;
        np7 np7Var3 = np7.h0;
        np7 np7Var4 = np7.Z;
        this.s = (np7Var2 == np7Var4 || np7Var2 == np7Var3) && this.b.f == j80.Y;
        this.t = z5 && this.c.i;
        c53 c53Var = this.n;
        this.u = c53Var.k + 180.0f;
        this.v = ((c53Var.c * 42.0f) + 6.0f) * this.m;
        this.w = this.g ? 3 : z5 ? 4 : this.f ? 7 : 5;
        this.x = new long[10];
        int size = this.b.c.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i5 = 0; i5 < size; i5++) {
            l43 l43Var = new l43();
            l43Var.b = new int[0];
            l43Var.c = new int[0];
            l43Var.d = new float[0];
            l43Var.e = new float[0];
            l43Var.f = new int[0];
            l43Var.g = new float[0];
            arrayList2.add(l43Var);
        }
        this.C = arrayList2;
        this.D = new my5[this.b.c.size()];
        this.J = new byte[0];
        this.K = new int[0];
        this.L = new int[0];
        this.M = new int[0];
        this.N = new Rect();
        this.Q = new ArrayList();
        List<vu0> list6 = this.b.c;
        ArrayList arrayList3 = new ArrayList(j81.r0(list6, 10));
        for (vu0 vu0Var : list6) {
            Matrix matrix2 = new Matrix();
            Camera camera = su0.a;
            su0.f(vu0Var, this.n, 440, 660, 0.0f).invert(matrix2);
            arrayList3.add(matrix2);
        }
        this.R = arrayList3;
        this.S = new boolean[this.b.c.size()];
        this.T = ge2.X;
        HashMap map = fd2.a;
        o53 o53Var = this.b.i.a;
        o53Var.getClass();
        int iOrdinal = o53Var.ordinal();
        this.U = iOrdinal != 0 ? iOrdinal != 2 ? iOrdinal != 3 ? -7492 : -1649921 : -3152641 : -3102;
        if (this.r) {
            int i6 = this.d;
            int i7 = this.e;
            short s3 = this.i;
            short s4 = this.j;
            float f2 = this.m;
            th = null;
            fp6 fp6Var2 = this.b;
            wy4 wy4Var = fp6Var2.i;
            z3 = true;
            o53 o53Var2 = wy4Var.a;
            float f3 = wy4Var.c;
            float f4 = this.n.k;
            float f5 = fp6Var2.g;
            or6 or6Var2 = fp6Var2.a;
            or6 or6Var3 = or6.i0;
            short s5 = or6Var2.Y;
            ed2Var = new ed2(i6, i7, s3, s4, f2, o53Var2, f3, f4, f5, or6Var2 == or6Var3 ? s5 * 0.8f : s5 - 300.0f);
        } else {
            th = null;
            z3 = true;
            ed2Var = null;
        }
        this.V = ed2Var;
        List list7 = this.b.c;
        ArrayList arrayList4 = new ArrayList(j81.r0(list7, 10));
        Iterator it2 = list7.iterator();
        while (it2.hasNext()) {
            arrayList4.add(i52.k((vu0) it2.next()));
        }
        int size2 = this.b.c.size();
        for (int i8 = 0; i8 < size2; i8++) {
            for (int i9 = 0; i9 < i8; i9++) {
                if (RectF.intersects((RectF) arrayList4.get(i8), (RectF) arrayList4.get(i9))) {
                    this.S[i8] = z3;
                }
            }
        }
        if (this.r) {
            short s6 = this.j;
            short s7 = this.i;
            float f6 = this.v;
            float f7 = this.l;
            float f8 = this.k;
            boolean z6 = this.t;
            c53 c53Var2 = this.n;
            ne7 ne7Var2 = this.c;
            np7 np7Var5 = this.h;
            Matrix matrix3 = this.q;
            int i10 = this.e;
            int i11 = this.d;
            y01 y01Var3 = this.p;
            fp6 fp6Var3 = this.b;
            boolean z7 = this.s;
            if (z7) {
                z4 = z7;
                if (np7Var5 == np7Var3 && y01Var3 != null) {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i10, Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap.getClass();
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    canvas.scale(f8, f7);
                    this.a.c(canvas, this.b, this.c, this.p, this.q, true, true);
                    x33 x33Var = x33.a;
                    i3 = 0;
                    this.B = new y01(x33.b(bitmapCreateBitmap, f6, false), new Matrix());
                    bitmapCreateBitmap.recycle();
                }
                y01Var = this.B;
                if (y01Var != null) {
                    ((Matrix) y01Var.d).setScale(s7 / y01Var.a, s6 / y01Var.b);
                }
                float f9 = 0.01f;
                if (np7Var5 == np7Var4 && z4 && fp6Var3.h.h > 0.01f) {
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(Math.max(2, i11 / 4), Math.max(2, i10 / 4), Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap2.getClass();
                    Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                    canvas2.drawColor(-16777216);
                    canvas2.scale(bitmapCreateBitmap2.getWidth() / s7, bitmapCreateBitmap2.getHeight() / s6);
                    br6.d(canvas2, fp6Var3, ne7Var2, y01Var3);
                    this.A = bitmapCreateBitmap2;
                }
                List list8 = fp6Var3.c;
                List list9 = fp6Var3.k;
                List list10 = fp6Var3.j;
                int i12 = i3;
                for (Object obj : list8) {
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        r55.l0();
                        throw th;
                    }
                    vu0 vu0Var2 = (vu0) obj;
                    float f10 = f9;
                    if (c53Var2.h > f10) {
                        RectF rectFK = i52.k(vu0Var2);
                        float f11 = (c53Var2.j * 80.0f) + 4.0f;
                        list2 = list8;
                        float f12 = vu0Var2.g;
                        list3 = list9;
                        list4 = list10;
                        float f13 = -((((f12 * 1.1f) + 0.5f) * ((c53Var2.i * 34.0f) + 3.0f) * 3.0f) + 30.0f + (((vu0Var2.c * 0.4f) + 0.6f) * yf9.a(f12, 1.6f, 0.2f, f11)) + 30.0f);
                        rectFK.inset(f13, f13);
                        this.D[i12] = i(rectFK, new yl2((Object) vu0Var2, (Object) this, i12, (byte) 4));
                    } else {
                        list2 = list8;
                        list3 = list9;
                        list4 = list10;
                    }
                    f9 = f10;
                    i12 = i13;
                    list8 = list2;
                    list9 = list3;
                    list10 = list4;
                }
                List list11 = list8;
                list = list9;
                List list12 = list10;
                bitmap = y01Var3 == null ? (Bitmap) y01Var3.d : th;
                Bitmap bitmap2 = y01Var3 == null ? (Bitmap) y01Var3.e : th;
                if (bitmap != 0 || bitmap2 == 0 || matrix3 == null || np7Var5 != np7.Y || z6) {
                    i4 = i10;
                    matrix = matrix3;
                } else {
                    matrix = matrix3;
                    Matrix matrix4 = new Matrix(matrix);
                    Bitmap bitmap3 = (Bitmap) y01Var3.c;
                    matrix4.preScale(bitmap3.getWidth() / bitmap.getWidth(), bitmap3.getHeight() / bitmap.getHeight());
                    RectF rectF = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
                    matrix4.mapRect(rectF);
                    this.E = i(rectF, new z66(bitmap, matrix4, (byte) 15));
                    if (list11.isEmpty()) {
                        i4 = i10;
                    } else {
                        double radians = Math.toRadians(c53Var2.k);
                        Matrix matrix5 = new Matrix(matrix);
                        matrix5.preScale(bitmap3.getWidth() / bitmap2.getWidth(), bitmap3.getHeight() / bitmap2.getHeight());
                        i4 = i10;
                        matrix5.postTranslate(((float) Math.cos(radians)) * 26.0f, ((float) Math.sin(radians)) * 26.0f);
                        float fI = br6.i(matrix5);
                        RectF rectF2 = new RectF(0.0f, 0.0f, bitmap2.getWidth(), bitmap2.getHeight());
                        matrix5.mapRect(rectF2);
                        rectF2.inset(-80.0f, -80.0f);
                        this.F = i(rectF2, new mh((Object) bitmap2, (Object) matrix5, fI, (byte) 4));
                        this.G = Bitmap.createBitmap(i11, i4, Bitmap.Config.ALPHA_8);
                    }
                }
                if (z6 && !list11.isEmpty()) {
                    int i14 = (i11 + 1) / 2;
                    boolean z8 = z3;
                    int i15 = (i4 + 1) / 2;
                    this.O = Bitmap.createBitmap(Math.max(z8 ? 1 : 0, i14), Math.max(z8 ? 1 : 0, i15), Bitmap.Config.ARGB_8888);
                    this.P = Bitmap.createBitmap(Math.max(z8 ? 1 : 0, i14), Math.max(z8 ? 1 : 0, i15), Bitmap.Config.ALPHA_8);
                }
                yc7 yc7Var = new yc7();
                yc7Var.X = -1;
                int i16 = 0;
                for (Object obj2 : list12) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        r55.l0();
                        throw th;
                    }
                    if (((dm8) obj2).b == fm8.Z) {
                        g(yc7Var, this, i16);
                        this.Q.add(new dr6(i16));
                    } else if (yc7Var.X < 0) {
                        yc7Var.X = i16;
                    }
                    i16 = i17;
                }
                g(yc7Var, this, list12.size());
                if (!list.isEmpty()) {
                    RectF rectF3 = new RectF();
                    for (w69 w69Var : list) {
                        sw8 sw8Var = au1.a;
                        zt1 zt1VarB = au1.b(w69Var, ne7Var2.b.a);
                        float f14 = ((zt1VarB.f + zt1VarB.g) * 0.75f) + 40.0f;
                        float f15 = w69Var.e;
                        float f16 = w69Var.f;
                        rectF3.union(new RectF(f15 - f14, f16 - f14, f15 + f14, f16 + f14));
                    }
                    my5 my5VarI = i(rectF3, new xn6(this, (byte) 5));
                    if (my5VarI != null) {
                        this.Q.add(new cr6(my5VarI));
                    }
                }
                this.T = br6.h(fp6Var3, ne7Var2, (!z4 || z6) ? th : matrix);
            }
            Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(i11, i10, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap3.getClass();
            z4 = z7;
            Canvas canvas3 = new Canvas(bitmapCreateBitmap3);
            canvas3.scale(f8, f7);
            this.a.c(canvas3, this.b, this.c, this.p, this.q, true, true);
            this.z = bitmapCreateBitmap3;
            x33 x33Var2 = x33.a;
            this.B = new y01(x33.b(bitmapCreateBitmap3, f6, false), new Matrix());
            i3 = 0;
            y01Var = this.B;
            if (y01Var != null) {
            }
            float f92 = 0.01f;
            if (np7Var5 == np7Var4) {
                Bitmap bitmapCreateBitmap22 = Bitmap.createBitmap(Math.max(2, i11 / 4), Math.max(2, i10 / 4), Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap22.getClass();
                Canvas canvas22 = new Canvas(bitmapCreateBitmap22);
                canvas22.drawColor(-16777216);
                canvas22.scale(bitmapCreateBitmap22.getWidth() / s7, bitmapCreateBitmap22.getHeight() / s6);
                br6.d(canvas22, fp6Var3, ne7Var2, y01Var3);
                this.A = bitmapCreateBitmap22;
            }
            List list82 = fp6Var3.c;
            List list92 = fp6Var3.k;
            List list102 = fp6Var3.j;
            int i122 = i3;
            while (r7.hasNext()) {
            }
            List list112 = list82;
            list = list92;
            List list122 = list102;
            if (y01Var3 == null) {
            }
            if (y01Var3 == null) {
            }
            if (bitmap != 0) {
                i4 = i10;
                matrix = matrix3;
            }
            if (z6) {
                int i142 = (i11 + 1) / 2;
                boolean z82 = z3;
                int i152 = (i4 + 1) / 2;
                this.O = Bitmap.createBitmap(Math.max(z82 ? 1 : 0, i142), Math.max(z82 ? 1 : 0, i152), Bitmap.Config.ARGB_8888);
                this.P = Bitmap.createBitmap(Math.max(z82 ? 1 : 0, i142), Math.max(z82 ? 1 : 0, i152), Bitmap.Config.ALPHA_8);
            }
            yc7 yc7Var2 = new yc7();
            yc7Var2.X = -1;
            int i162 = 0;
            while (r2.hasNext()) {
            }
            g(yc7Var2, this, list122.size());
            if (!list.isEmpty()) {
            }
            this.T = br6.h(fp6Var3, ne7Var2, (!z4 || z6) ? th : matrix);
        }
    }

    public static final void b(fr6 fr6Var, zc7 zc7Var, int i) {
        long jNanoTime = System.nanoTime();
        long[] jArr = fr6Var.x;
        jArr[i] = (jNanoTime - zc7Var.X) + jArr[i];
        zc7Var.X = jNanoTime;
    }

    public static final void g(yc7 yc7Var, fr6 fr6Var, int i) {
        int i2 = yc7Var.X;
        if (i2 < 0) {
            return;
        }
        List<dm8> listSubList = fr6Var.b.j.subList(i2, i);
        RectF rectF = new RectF();
        for (dm8 dm8Var : listSubList) {
            g76 g76VarC = au1.c(dm8Var, dm8Var.b == fm8.h0 ? (Bitmap) fr6Var.c.e.get(dm8Var.c) : null);
            float fFloatValue = ((((Number) g76VarC.Y).floatValue() + ((Number) g76VarC.X).floatValue()) * 0.62f) + 24.0f;
            float f = dm8Var.d;
            float f2 = dm8Var.e;
            rectF.union(new RectF(f - fFloatValue, f2 - fFloatValue, f + fFloatValue, f2 + fFloatValue));
        }
        my5 my5VarI = fr6Var.i(rectF, new z66(listSubList, fr6Var, (byte) 16));
        if (my5VarI != null) {
            fr6Var.Q.add(new cr6(my5VarI));
        }
        yc7Var.X = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0a0c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02ce A[PHI: r7
      0x02ce: PHI (r7v17 java.lang.Integer) = (r7v9 java.lang.Integer), (r7v12 java.lang.Integer) binds: [B:79:0x02cc, B:82:0x02dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0338  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Bitmap bitmap, wm5 wm5Var, tq9 tq9Var) throws Throwable {
        Matrix matrix;
        Matrix matrixK;
        Matrix matrix2;
        Matrix matrix3;
        Matrix matrix4;
        float f;
        bc0 bc0Var;
        List list;
        RectF rectF;
        float f2;
        float f3;
        y01 y01Var;
        y01 y01Var2;
        Bitmap bitmap2;
        Canvas canvas;
        Bitmap bitmap3;
        Matrix matrix5;
        bc0 bc0Var2;
        Bitmap bitmap4;
        Matrix matrix6;
        List listH;
        byte b;
        Canvas canvas2;
        ArrayList arrayList;
        v13 v13Var;
        float f4;
        int i;
        float f5;
        Matrix matrix7;
        Canvas canvas3;
        fr6 fr6Var;
        int i2;
        fp6 fp6Var;
        Matrix matrix8;
        ArrayList arrayList2;
        v13 v13Var2;
        v13 o84Var;
        Iterator it;
        Bitmap bitmap5;
        List list2;
        Bitmap bitmap6;
        y01 y01Var3;
        bc0 bc0Var3;
        Canvas canvas4;
        Matrix matrix9;
        Paint paint;
        Canvas canvas5;
        Canvas canvas6;
        Canvas canvas7;
        Canvas canvas8;
        int i3;
        float f6;
        Bitmap bitmapB;
        y01 y01Var4;
        y01 y01Var5;
        Bitmap bitmapL;
        float f7;
        Bitmap bitmapE;
        Bitmap bitmap7;
        float f8;
        float f9;
        y01 y01Var6;
        this.y++;
        zc7 zc7Var = new zc7();
        zc7Var.X = System.nanoTime();
        Canvas canvas9 = new Canvas(bitmap);
        canvas9.scale(this.k, this.l);
        boolean zA = wm5Var.a();
        float f10 = wm5Var.k;
        float f11 = wm5Var.j;
        float f12 = wm5Var.i;
        float f13 = wm5Var.h;
        float f14 = wm5Var.g;
        if (zA || (f14 == 1.0f && f13 == 0.0f && f12 == 0.0f)) {
            matrix = null;
        } else {
            Matrix matrix10 = new Matrix();
            matrix10.setTranslate(-f11, -f10);
            matrix10.postScale(f14, f14);
            matrix10.postTranslate(f11 + f13, f10 + f12);
            matrix = matrix10;
        }
        List list3 = wm5Var.c;
        bc0 bc0Var4 = (!this.t || tq9Var == null) ? null : tq9Var.d;
        if (bc0Var4 != null) {
            fp6 fp6Var2 = this.b;
            tq9Var.getClass();
            Bitmap bitmap8 = tq9Var.a;
            int i4 = tq9Var.b;
            int i5 = tq9Var.c;
            bitmap8.getClass();
            Bitmap bitmap9 = tq9Var.a;
            fp6Var2.getClass();
            bitmap9.getClass();
            matrixK = br6.k(fp6Var2, i4, i5, bitmap9.getWidth(), bitmap9.getHeight());
            if (matrix != null) {
                matrixK.postConcat(matrix);
            }
        } else {
            matrixK = null;
        }
        if (bc0Var4 != null) {
            matrix2 = new Matrix(matrixK);
            tq9Var.getClass();
            matrix2.preScale(tq9Var.a.getWidth() / bc0Var4.b, tq9Var.a.getHeight() / bc0Var4.c);
        } else {
            matrix2 = null;
        }
        if (bc0Var4 != null) {
            matrix4 = matrix2;
            matrix3 = matrixK;
            this.H = k(this.H, bc0Var4.a, bc0Var4.b, bc0Var4.c, this.N);
        } else {
            matrix3 = matrixK;
            matrix4 = matrix2;
        }
        np7 np7Var = this.h;
        np7 np7Var2 = np7.X;
        if (np7Var == np7Var2) {
            this.a.c(canvas9, this.b, this.c, this.p, this.q, true, true);
            x33 x33Var = x33.a;
            f = 1.0f;
            y01Var = new y01(x33.b(bitmap, this.v, false), new Matrix());
            bc0Var = bc0Var4;
            list = list3;
        } else {
            bc0 bc0Var5 = bc0Var4;
            if (this.z != null) {
                bitmap.eraseColor(-16777216);
                Bitmap bitmap10 = this.z;
                bitmap10.getClass();
                Matrix matrix11 = new Matrix();
                matrix11.setTranslate(0, 0);
                matrix11.postScale(1.0f / this.k, 1.0f / this.l);
                if (matrix != null) {
                    matrix11.postConcat(matrix);
                }
                canvas9.drawBitmap(bitmap10, matrix11, new Paint(2));
                f = 1.0f;
                bc0Var = bc0Var5;
                list = list3;
            } else if (np7Var != np7.Z || tq9Var == null) {
                f = 1.0f;
                bc0Var = bc0Var5;
                list = list3;
                bitmap.eraseColor(0);
                y01 y01Var7 = this.p;
                if (y01Var7 == null || this.q == null) {
                    rectF = null;
                    f2 = this.b.h.f;
                    if (f2 > 0.0f) {
                        if (rectF != null) {
                            canvas9.save();
                            Path path = new Path();
                            path.addRoundRect(rectF, 34.0f, 34.0f, Path.Direction.CW);
                            canvas9.clipPath(path);
                            x33 x33Var2 = x33.a;
                            canvas9.drawColor(x33.r(this.b.h.f, -16777216));
                            canvas9.restore();
                        } else {
                            x33 x33Var3 = x33.a;
                            canvas9.drawColor(x33.r(f2, -16777216));
                        }
                    }
                    short s = this.i;
                    short s2 = this.j;
                    Integer num = (Integer) i81.M0(0, this.o);
                    int iP = sg0.P(num == null ? num.intValue() : -9462584);
                    Integer num2 = (Integer) i81.M0(1, this.o);
                    int iP2 = sg0.P((num2 == null || (num2 = (Integer) i81.M0(0, this.o)) != null) ? num2.intValue() : -9462584);
                    f3 = this.b.h.h * 0.22f;
                    if (f3 > 0.005f) {
                        float f15 = s;
                        float f16 = s2;
                        float fSqrt = (float) Math.sqrt((f15 * f16) / 2073600.0f);
                        fd2.d(canvas9, 0.1574074f * f15, 0.1875f * f16, 820.0f * fSqrt, iP, f3);
                        fd2.d(canvas9, f15 * 0.8611111f, f16 * 0.78125f, fSqrt * 760.0f, iP2, f3);
                        canvas9 = canvas9;
                    }
                    if (this.b.g > 0.01f) {
                        float fHypot = ((float) Math.hypot(this.i, this.j)) * 0.75f;
                        float f17 = this.i;
                        float f18 = this.j;
                        Paint paint2 = new Paint();
                        x33 x33Var4 = x33.a;
                        paint2.setShader(new RadialGradient(this.i / 2.0f, this.j / 2.0f, fHypot, new int[]{0, 0, x33.r(this.b.g * 0.42f, -16777216)}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP));
                        Canvas canvas10 = canvas9;
                        canvas10.drawRect(0.0f, 0.0f, f17, f18, paint2);
                        canvas9 = canvas10;
                    }
                } else {
                    Matrix matrix12 = new Matrix(this.q);
                    if (matrix != null) {
                        matrix12.postConcat(matrix);
                    }
                    RectF rectF2 = new RectF(0.0f, 0.0f, ((Bitmap) y01Var7.c).getWidth(), ((Bitmap) y01Var7.c).getHeight());
                    matrix12.mapRect(rectF2);
                    if (rectF2.left > 1.0f || rectF2.top > 1.0f || rectF2.right < this.i - 1.0f || rectF2.bottom < this.j - 1.0f) {
                        this.a.e(canvas9, this.b, y01Var7, matrix12, true);
                        Paint paint3 = new Paint(1);
                        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        canvas9.drawRoundRect(rectF2, 34.0f, 34.0f, paint3);
                        rectF = rectF2;
                    }
                    f2 = this.b.h.f;
                    if (f2 > 0.0f) {
                    }
                    short s3 = this.i;
                    short s22 = this.j;
                    Integer num3 = (Integer) i81.M0(0, this.o);
                    int iP3 = sg0.P(num3 == null ? num3.intValue() : -9462584);
                    Integer num22 = (Integer) i81.M0(1, this.o);
                    if (num22 == null) {
                        int iP22 = sg0.P((num22 == null || (num22 = (Integer) i81.M0(0, this.o)) != null) ? num22.intValue() : -9462584);
                        f3 = this.b.h.h * 0.22f;
                        if (f3 > 0.005f) {
                        }
                        if (this.b.g > 0.01f) {
                        }
                    }
                }
            } else {
                bitmap.eraseColor(-16777216);
                y01 y01Var8 = new y01(tq9Var.a, tq9Var.b, tq9Var.c, null, null);
                Matrix matrixL = br6.l(this.b, y01Var8, tq9Var.a);
                if (matrix != null) {
                    matrixL.postConcat(matrix);
                }
                f = 1.0f;
                bc0Var = bc0Var5;
                list = list3;
                this.a.c(canvas9, this.b, this.c, y01Var8, matrixL, false, this.A == null);
                Bitmap bitmap11 = this.A;
                if (bitmap11 != null) {
                    RectF rectF3 = new RectF(0.0f, 0.0f, this.i, this.j);
                    Paint paint4 = new Paint(2);
                    paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SCREEN));
                    canvas9.drawBitmap(bitmap11, (Rect) null, rectF3, paint4);
                }
                x33 x33Var5 = x33.a;
                y01Var = new y01(x33.b(bitmap, this.v, false), new Matrix());
            }
            y01Var = null;
        }
        if (y01Var != null) {
            ((Matrix) y01Var.d).setScale(this.i / y01Var.a, this.j / y01Var.b);
        }
        if (y01Var == null) {
            y01 y01Var9 = this.B;
            if (y01Var9 != null) {
                if (matrix == null) {
                    y01Var6 = y01Var9;
                } else {
                    Bitmap bitmap12 = (Bitmap) y01Var9.c;
                    Matrix matrix13 = new Matrix((Matrix) y01Var9.d);
                    matrix13.postConcat(matrix);
                    y01Var6 = new y01(bitmap12, matrix13, (int[]) y01Var9.e);
                }
                y01Var2 = y01Var6;
            } else {
                y01Var2 = null;
            }
        } else {
            y01Var2 = y01Var;
        }
        b(this, zc7Var, 0);
        if (this.h == np7Var2) {
            y01 y01Var10 = this.p;
            if ((y01Var10 != null ? (Bitmap) y01Var10.d : null) == null || ((Bitmap) y01Var10.e) == null || this.q == null) {
            }
        } else if (this.G != null) {
            Bitmap bitmapCreateBitmap = this.G;
            if (bitmapCreateBitmap != null) {
                bitmapCreateBitmap.eraseColor(0);
            } else {
                bitmapCreateBitmap = Bitmap.createBitmap(this.d, this.e, Bitmap.Config.ALPHA_8);
                bitmapCreateBitmap.getClass();
            }
            bitmap2 = bitmapCreateBitmap;
        } else {
            bitmap2 = null;
        }
        if (bitmap2 != null) {
            Canvas canvas11 = new Canvas(bitmap2);
            canvas11.scale(this.k, this.l);
            canvas = canvas11;
        } else {
            canvas = null;
        }
        Paint paint5 = new Paint(1);
        paint5.setColor(-16777216);
        Iterator it2 = list.iterator();
        int i6 = 0;
        while (true) {
            y01 y01Var11 = y01Var2;
            if (!it2.hasNext()) {
                List list4 = list;
                Bitmap bitmap13 = bitmap2;
                y01 y01Var12 = y01Var;
                bc0 bc0Var6 = bc0Var;
                Matrix matrix14 = matrix;
                Canvas canvas12 = canvas9;
                np7 np7Var3 = this.h;
                if ((np7Var3 == np7.X || np7Var3 == np7.Z) && y01Var12 != null && (bitmap3 = (Bitmap) y01Var12.c) != null) {
                    bitmap3.recycle();
                }
                if (bc0Var6 != null) {
                    matrix4.getClass();
                    matrix5 = matrix4;
                    bc0Var2 = bc0Var6;
                    c(canvas12, bc0Var2, matrix5, list4);
                } else {
                    matrix5 = matrix4;
                    bc0Var2 = bc0Var6;
                }
                if (bitmap13 != null) {
                    int iSaveLayer = canvas12.saveLayer(null, null);
                    my5 my5Var = this.F;
                    if (my5Var != null) {
                        matrix6 = matrix14;
                        f(canvas12, my5Var, matrix6, null);
                    } else {
                        matrix6 = matrix14;
                        y01 y01Var13 = this.p;
                        if (y01Var13 != null && this.q != null && (bitmap5 = (Bitmap) y01Var13.e) != null) {
                            double radians = Math.toRadians(this.n.k);
                            Matrix matrix15 = new Matrix(this.q);
                            matrix15.preScale(((Bitmap) this.p.c).getWidth() / bitmap5.getWidth(), ((Bitmap) this.p.c).getHeight() / bitmap5.getHeight());
                            matrix15.postTranslate(((float) Math.cos(radians)) * 26.0f, ((float) Math.sin(radians)) * 26.0f);
                            float fI = br6.i(matrix15);
                            Paint paint6 = new Paint(3);
                            x33 x33Var6 = x33.a;
                            paint6.setColor(x33.r(0.6f, -16777216));
                            paint6.setMaskFilter(new BlurMaskFilter(Math.max(0.5f, 22.0f / fI), BlurMaskFilter.Blur.NORMAL));
                            canvas12.drawBitmap(bitmap5, matrix15, paint6);
                        }
                        canvas12.save();
                        canvas12.setMatrix(null);
                        Paint paint7 = new Paint();
                        paint7.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                        bitmap4 = bitmap13;
                        canvas12.drawBitmap(bitmap4, 0.0f, 0.0f, paint7);
                        canvas12.restore();
                        canvas12.restoreToCount(iSaveLayer);
                    }
                    canvas12.save();
                    canvas12.setMatrix(null);
                    Paint paint72 = new Paint();
                    paint72.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                    bitmap4 = bitmap13;
                    canvas12.drawBitmap(bitmap4, 0.0f, 0.0f, paint72);
                    canvas12.restore();
                    canvas12.restoreToCount(iSaveLayer);
                } else {
                    bitmap4 = bitmap13;
                    matrix6 = matrix14;
                }
                if (bitmap4 != null && this.G == null) {
                    bitmap4.recycle();
                }
                b(this, zc7Var, 4);
                if (this.r) {
                    listH = this.T;
                } else {
                    fp6 fp6Var3 = this.b;
                    listH = br6.h(fp6Var3, this.c, fp6Var3.n != null ? null : this.q);
                }
                ArrayList arrayList3 = new ArrayList(j81.r0(listH, 10));
                Iterator it3 = listH.iterator();
                while (it3.hasNext()) {
                    ar6 ar6Var = (ar6) it3.next();
                    boolean zA2 = wm5Var.a();
                    List list5 = wm5Var.c;
                    if (zA2) {
                        it = it3;
                    } else {
                        float f19 = ar6Var.a;
                        int i7 = ar6Var.g;
                        it = it3;
                        float[] fArr = {f19, ar6Var.b};
                        int size = list5.size();
                        if (i7 >= 0 && i7 < size) {
                            Camera camera = su0.a;
                            Matrix matrixF = su0.f((vu0) list5.get(i7), this.n, 440, 660, 0.0f);
                            matrixF.preConcat((Matrix) this.R.get(i7));
                            matrixF.mapPoints(fArr);
                        } else if (matrix6 != null) {
                            matrix6.mapPoints(fArr);
                        }
                        ar6Var = new ar6(fArr[0], fArr[1], ar6Var.c, ar6Var.d, ar6Var.e, ar6Var.f, ar6Var.g);
                    }
                    arrayList3.add(ar6Var);
                    it3 = it;
                }
                int i8 = 0;
                int size2 = arrayList3.size();
                int i9 = 0;
                int i10 = 0;
                while (i10 < size2) {
                    Object obj = arrayList3.get(i10);
                    i10++;
                    int i11 = i9 + 1;
                    if (i9 < 0) {
                        r55.l0();
                        throw null;
                    }
                    ar6 ar6Var2 = (ar6) obj;
                    if (!ar6Var2.e) {
                        d(canvas12, ar6Var2, i9, wm5Var);
                    }
                    i9 = i11;
                }
                y01 y01Var14 = this.p;
                Bitmap bitmap14 = y01Var14 != null ? (Bitmap) y01Var14.d : null;
                if (this.t) {
                    if (bc0Var2 != null) {
                        tq9Var.getClass();
                        Bitmap bitmap15 = tq9Var.a;
                        matrix3.getClass();
                        matrix5.getClass();
                        Rect rect = this.N;
                        Bitmap bitmap16 = this.H;
                        if (bitmap16 != null && !rect.isEmpty()) {
                            RectF rectF4 = new RectF(rect);
                            rectF4.inset(-1.0f, -1.0f);
                            matrix5.mapRect(rectF4);
                            if (Build.VERSION.SDK_INT >= 33) {
                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                BitmapShader bitmapShader = new BitmapShader(bitmap15, tileMode, tileMode);
                                bitmapShader.setLocalMatrix(matrix3);
                                bitmapShader.setFilterMode(2);
                                BitmapShader bitmapShader2 = new BitmapShader(bitmap16, tileMode, tileMode);
                                bitmapShader2.setLocalMatrix(matrix5);
                                bitmapShader2.setFilterMode(2);
                                Paint paint8 = new Paint();
                                paint8.setShader(new ComposeShader(bitmapShader, bitmapShader2, PorterDuff.Mode.DST_IN));
                                canvas12.drawRect(rectF4, paint8);
                            } else {
                                int iSaveLayer2 = canvas12.saveLayer(rectF4, null);
                                canvas12.drawBitmap(bitmap16, matrix5, new Paint(2));
                                Paint paint9 = new Paint(2);
                                paint9.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                                canvas12.drawBitmap(bitmap15, matrix3, paint9);
                                canvas12.restoreToCount(iSaveLayer2);
                            }
                        }
                    }
                } else if (bitmap14 != null && this.q != null && !this.s) {
                    my5 my5Var2 = this.E;
                    if (my5Var2 != null) {
                        f(canvas12, my5Var2, matrix6, null);
                    } else {
                        Matrix matrix16 = new Matrix(this.q);
                        matrix16.preScale(((Bitmap) this.p.c).getWidth() / bitmap14.getWidth(), ((Bitmap) this.p.c).getHeight() / bitmap14.getHeight());
                        canvas12.drawBitmap(bitmap14, matrix16, new Paint(3));
                    }
                }
                int size3 = arrayList3.size();
                int i12 = 0;
                int i13 = 0;
                while (i13 < size3) {
                    Object obj2 = arrayList3.get(i13);
                    i13++;
                    int i14 = i12 + 1;
                    if (i12 < 0) {
                        r55.l0();
                        throw null;
                    }
                    ar6 ar6Var3 = (ar6) obj2;
                    if (ar6Var3.e) {
                        d(canvas12, ar6Var3, i12, wm5Var);
                    }
                    i12 = i14;
                }
                b(this, zc7Var, 5);
                byte b2 = 7;
                kl6 kl6Var = new kl6(this, bitmap, b2);
                if (this.r) {
                    b = 7;
                    canvas2 = canvas12;
                    arrayList = arrayList3;
                    v13Var = null;
                    f4 = 1.0f;
                    i = -16777216;
                    f5 = 0.0f;
                    if (wm5Var.a()) {
                        matrix7 = null;
                    } else {
                        matrix7 = new Matrix();
                        matrix7.setTranslate(wm5Var.l, wm5Var.m);
                    }
                    Iterator it4 = this.Q.iterator();
                    it4.getClass();
                    while (it4.hasNext()) {
                        Object next = it4.next();
                        next.getClass();
                        er6 er6Var = (er6) next;
                        if (er6Var instanceof cr6) {
                            f(canvas2, ((cr6) er6Var).a, matrix7, null);
                        } else {
                            if (!(er6Var instanceof dr6)) {
                                k91.d();
                                return;
                            }
                            dm8 dm8Var = (dm8) this.b.j.get(((dr6) er6Var).a);
                            ah9 ah9VarV = m52.V(wm5Var.n, wm5Var.b, dm8Var.a.hashCode());
                            Matrix matrix17 = matrix7;
                            e(canvas2, dm8Var, wm5Var.a() ? 0.0f : wm5Var.l, wm5Var.a() ? 0.0f : wm5Var.m, ah9VarV.b, ah9VarV.c, kl6Var, ah9VarV.a);
                            matrix7 = matrix17;
                        }
                    }
                } else {
                    Iterator it5 = this.b.j.iterator();
                    while (it5.hasNext()) {
                        Canvas canvas13 = canvas12;
                        e(canvas13, (dm8) it5.next(), 0.0f, 0.0f, 1.0f, 0.0f, kl6Var, 1.0f);
                        canvas12 = canvas13;
                        b2 = b2;
                        arrayList3 = arrayList3;
                    }
                    Canvas canvas14 = canvas12;
                    b = b2;
                    canvas2 = canvas14;
                    arrayList = arrayList3;
                    v13Var = null;
                    f4 = 1.0f;
                    i = -16777216;
                    f5 = 0.0f;
                    for (w69 w69Var : this.b.k) {
                        sw8 sw8Var = au1.a;
                        au1.a(canvas2, w69Var, this.c.b.a);
                    }
                }
                b(this, zc7Var, 6);
                ed2 ed2Var = this.V;
                if (ed2Var != null) {
                    np7 np7Var4 = this.h;
                    np7 np7Var5 = np7.h0;
                    ed2Var.a(bitmap, np7Var4 == np7Var5 ? f5 : this.b.i.f, wm5Var.a);
                    b(this, zc7Var, b);
                    if (this.h != np7Var5) {
                        HashMap map = fd2.a;
                        fd2.a(bitmap, this.b.i.b, this.m, 8);
                    }
                    br6 br6Var = this.a;
                    fp6 fp6Var4 = this.b;
                    v13 v13Var3 = v13Var;
                    ne7 ne7Var = this.c;
                    Matrix matrix18 = this.q;
                    if (this.t) {
                        if (bc0Var2 != null) {
                            matrix5.getClass();
                            Matrix matrix19 = new Matrix();
                            o84Var = !matrix5.invert(matrix19) ? new o84((byte) 29) : new hx4((Object) new float[2], (Object) matrix19, (Object) bc0Var2, (byte) 10);
                        } else {
                            o84Var = new o84((byte) 27);
                        }
                        canvas3 = canvas2;
                        matrix8 = matrix18;
                        v13Var2 = o84Var;
                        arrayList2 = arrayList;
                        fp6Var = fp6Var4;
                    } else {
                        canvas3 = canvas2;
                        fp6Var = fp6Var4;
                        matrix8 = matrix18;
                        arrayList2 = arrayList;
                        v13Var2 = v13Var3;
                    }
                    br6Var.f(canvas3, fp6Var, ne7Var, matrix8, arrayList2, v13Var2);
                    fr6Var = this;
                    i2 = 8;
                } else {
                    canvas3 = canvas2;
                    ArrayList arrayList4 = arrayList;
                    HashMap map2 = fd2.a;
                    short s4 = this.i;
                    short s5 = this.j;
                    float f20 = this.m;
                    fp6 fp6Var5 = this.b;
                    wy4 wy4Var = fp6Var5.i;
                    o53 o53Var = wy4Var.a;
                    float f21 = wy4Var.c;
                    float f22 = this.n.k;
                    float f23 = fp6Var5.g;
                    or6 or6Var = fp6Var5.a;
                    or6 or6Var2 = or6.i0;
                    short s6 = or6Var.Y;
                    fr6Var = this;
                    Bitmap bitmap17 = bitmap;
                    fd2.e(bitmap17, s4, s5, f20, o53Var, f21, f22, f23, or6Var == or6Var2 ? s6 * 0.8f : s6 - 300.0f);
                    fd2.a(bitmap17, fr6Var.b.i.b, fr6Var.m, 4);
                    int i15 = 8;
                    fr6Var.a.f(canvas3, fr6Var.b, fr6Var.c, fr6Var.q, arrayList4, null);
                    float f24 = fr6Var.b.i.f;
                    int i16 = wm5Var.a;
                    if (f24 > 0.01f) {
                        int width = bitmap17.getWidth();
                        int height = bitmap17.getHeight();
                        float f25 = f24 * 15.0f;
                        int[] iArr = new int[width * 32];
                        int i17 = 0;
                        while (i17 < height) {
                            int iMin = Math.min(32, height - i17);
                            int i18 = i8;
                            bitmap17.getPixels(iArr, 0, width, 0, i17, width, iMin);
                            int i19 = i18;
                            while (i19 < iMin) {
                                int i20 = i17 + i19;
                                int i21 = i18;
                                while (i21 < width) {
                                    int i22 = (1013904223 * i16) + (668265263 * i20) + (374761393 * i21);
                                    int i23 = (i22 ^ (i22 >>> 13)) * 1274126177;
                                    int i24 = (i19 * width) + i21;
                                    int i25 = i15;
                                    int i26 = iArr[i24];
                                    int iM0 = k75.m0(((((i23 ^ (i23 >>> 16)) & 65535) / 32767.5f) - f4) * f25);
                                    int[] iArr2 = iArr;
                                    iArr2[i24] = v62.B((i26 & 255) + iM0, 0, 255) | (i26 & i) | (v62.B(((i26 >> 16) & 255) + iM0, 0, 255) << 16) | (v62.B(((i26 >> 8) & 255) + iM0, 0, 255) << 8);
                                    i21++;
                                    i20 = i20;
                                    i15 = i25;
                                    i18 = 0;
                                    i19 = i19;
                                    iArr = iArr2;
                                }
                                i19++;
                                iArr = iArr;
                            }
                            bitmap17 = bitmap;
                            i8 = i18;
                            iArr = iArr;
                            bitmap17.setPixels(iArr, 0, width, 0, i17, width, iMin);
                            i17 += iMin;
                        }
                    }
                    i2 = i15;
                }
                b(fr6Var, zc7Var, i2);
                t.q(canvas3, fr6Var.i, fr6Var.j, fr6Var.c.g.d);
                b(fr6Var, zc7Var, 9);
                return;
            }
            Object next2 = it2.next();
            int i27 = i6 + 1;
            if (i6 < 0) {
                r55.l0();
                throw null;
            }
            vu0 vu0Var = (vu0) next2;
            if (i81.M0(i6, this.b.b) != null) {
                int iIntValue = ((Number) this.o.get(i6)).intValue();
                Paint paint10 = paint5;
                my5 my5Var3 = this.D[i6];
                if (my5Var3 == null || wm5Var.a()) {
                    list2 = list;
                    bitmap6 = bitmap2;
                    bc0Var3 = bc0Var;
                    matrix9 = matrix;
                    canvas6 = canvas;
                    if (my5Var3 != null) {
                        f(canvas9, my5Var3, null, null);
                    } else {
                        Camera camera2 = su0.a;
                        su0.d(canvas9, vu0Var, this.n, iIntValue, this.m);
                    }
                } else {
                    list2 = list;
                    bitmap6 = bitmap2;
                    double radians2 = Math.toRadians(this.n.k);
                    matrix9 = matrix;
                    float fA = yf9.a(vu0Var.c, 0.4f, 0.6f, yf9.a(this.n.j, 80.0f, 4.0f, 1.6f) * wm5Var.e[i6]);
                    Matrix matrix20 = new Matrix();
                    bc0Var3 = bc0Var;
                    float fM0 = k75.m0(((((float) Math.cos(radians2)) * fA) + wm5Var.d[r8]) * this.k) / this.k;
                    float f26 = wm5Var.d[(i6 * 2) + 1];
                    canvas6 = canvas;
                    matrix20.setTranslate(fM0, k75.m0(((((float) Math.sin(radians2)) * fA) + f26) * this.l) / this.l);
                    Paint paint11 = new Paint();
                    paint11.setAlpha(k75.m0(v62.A(f - (wm5Var.e[i6] * 0.9f), 0.5f, f) * 255.0f));
                    f(canvas9, my5Var3, matrix20, paint11);
                }
                float fM02 = k75.m0(v62.A((vu0Var.c * this.m) * 1.1f, 0.2f, 1.9f) * 20.0f) / 20.0f;
                float f27 = (!this.f || this.g) ? 0.0f : (1.25f - vu0Var.c) * (1.0f - vu0Var.g) * this.n.g * 5.5f;
                br6 br6Var2 = this.a;
                fp6 fp6Var6 = this.b;
                ne7 ne7Var2 = this.c;
                float f28 = f27 * this.m;
                if (f28 < 0.0f) {
                    f28 = 0.0f;
                }
                fp6Var6.getClass();
                ne7Var2.getClass();
                tr6 tr6Var = (tr6) i81.M0(i6, fp6Var6.b);
                if (tr6Var == null) {
                    y01Var3 = y01Var;
                    i3 = iIntValue;
                    canvas7 = canvas6;
                    canvas8 = canvas9;
                    f6 = fM02;
                    bitmapB = null;
                } else {
                    c53 c53Var = fp6Var6.e;
                    canvas7 = canvas6;
                    String str = tr6Var.a;
                    boolean z = i81.M0(i6, ne7Var2.a) != null;
                    canvas8 = canvas9;
                    y01Var3 = y01Var;
                    String str2 = str + "|" + z + "|" + c53Var.e + "|" + fM02 + "|" + k75.m0(f28 * 2.0f) + "|" + iIntValue;
                    synchronized (br6Var2.a) {
                        try {
                            Bitmap bitmap18 = (Bitmap) br6Var2.a.get(str2);
                            if (bitmap18 == null) {
                                Camera camera3 = su0.a;
                                i3 = iIntValue;
                                bitmapB = su0.b(tr6Var, (Bitmap) i81.M0(i6, ne7Var2.a), i3, c53Var, fM02, ne7Var2.g, new o84((byte) 26));
                                f6 = fM02;
                                if (f28 >= 0.8f) {
                                    Bitmap bitmapA = br6.a(bitmapB, f28);
                                    bitmapB.recycle();
                                    bitmapB = bitmapA;
                                }
                                br6Var2.a.put(str2, bitmapB);
                            } else {
                                i3 = iIntValue;
                                f6 = fM02;
                                bitmapB = bitmap18;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                if (bitmapB == null) {
                    canvas5 = canvas8;
                    paint = paint10;
                } else {
                    if (i6 <= 0 || !this.S[i6] || this.h == np7.h0) {
                        y01Var4 = y01Var11;
                        y01Var5 = null;
                    } else {
                        x33 x33Var7 = x33.a;
                        Bitmap bitmapB2 = x33.b(bitmap, this.v, false);
                        Matrix matrix21 = new Matrix();
                        y01Var5 = new y01(bitmapB2, matrix21);
                        matrix21.setScale(this.i / y01Var5.a, this.j / y01Var5.b);
                        y01Var4 = y01Var5;
                    }
                    Camera camera4 = su0.a;
                    Matrix matrixF2 = su0.f(vu0Var, this.n, 440, 660, 0.0f);
                    b(this, zc7Var, 1);
                    if (y01Var4 != null) {
                        l43 l43Var = (l43) this.C.get(i6);
                        c53 c53Var2 = this.n;
                        float f29 = vu0Var.c * this.m;
                        if (this.f) {
                            f8 = 2.6f;
                        } else if (this.g) {
                            f9 = 4.0f;
                            int i28 = i3;
                            i3 = i28;
                            bitmapL = x32.L(l43Var, y01Var4, matrixF2, c53Var2, i28, f29, f9, !this.g, this.u - vu0Var.d);
                        } else {
                            f8 = 3.0f;
                        }
                        f9 = f8;
                        int i282 = i3;
                        i3 = i282;
                        bitmapL = x32.L(l43Var, y01Var4, matrixF2, c53Var2, i282, f29, f9, !this.g, this.u - vu0Var.d);
                    } else {
                        bitmapL = null;
                    }
                    b(this, zc7Var, 2);
                    c53 c53Var3 = this.n;
                    fp6 fp6Var7 = this.b;
                    float f30 = fp6Var7.i.g;
                    int i29 = this.w;
                    float[] fArr2 = wm5Var.f;
                    if (i6 < 0 || i6 >= fArr2.length) {
                        paint = paint10;
                        f7 = -1.0f;
                    } else {
                        f7 = fArr2[i6];
                        paint = paint10;
                    }
                    br6 br6Var3 = this.a;
                    Bitmap bitmap19 = bitmapB;
                    float fA2 = v62.A(f6 * 0.5f, 0.1f, 1.0f);
                    String str3 = fp6Var7.e.e + "|" + fA2;
                    synchronized (br6Var3.d) {
                        bitmapE = (Bitmap) br6Var3.d.get(str3);
                        if (bitmapE == null) {
                            bitmapE = su0.e(fp6Var7.e, fA2);
                            br6Var3.d.put(str3, bitmapE);
                        }
                    }
                    int i30 = i6;
                    canvas5 = canvas8;
                    su0.c(canvas5, vu0Var, c53Var3, bitmap19, bitmapL, i3, f30, i29, f7, bitmapE, this.u);
                    b(this, zc7Var, 3);
                    if (y01Var5 != null && (bitmap7 = (Bitmap) y01Var5.c) != null) {
                        bitmap7.recycle();
                    }
                    if (this.h == np7.X) {
                        l43 l43Var2 = (l43) this.C.get(i30);
                        Bitmap bitmap20 = l43Var2.a;
                        if (bitmap20 != null) {
                            bitmap20.recycle();
                        }
                        l43Var2.a = null;
                    }
                    if (canvas7 != null) {
                        canvas4 = canvas7;
                        canvas4.drawPath(su0.h(vu0Var, this.n, 0.0f), paint);
                    }
                }
                canvas4 = canvas7;
            } else {
                list2 = list;
                bitmap6 = bitmap2;
                y01Var3 = y01Var;
                bc0Var3 = bc0Var;
                canvas4 = canvas;
                matrix9 = matrix;
                paint = paint5;
                canvas5 = canvas9;
            }
            canvas9 = canvas5;
            canvas = canvas4;
            y01Var2 = y01Var11;
            i6 = i27;
            list = list2;
            bitmap2 = bitmap6;
            bc0Var = bc0Var3;
            y01Var = y01Var3;
            f = 1.0f;
            paint5 = paint;
            matrix = matrix9;
        }
    }

    public final void c(Canvas canvas, bc0 bc0Var, Matrix matrix, List list) throws Throwable {
        Bitmap bitmap;
        c53 c53Var;
        Throwable th;
        RectF rectF;
        byte[] bArr;
        int iM0;
        Bitmap bitmap2;
        int i = bc0Var.c;
        int i2 = bc0Var.b;
        Bitmap bitmap3 = this.O;
        if (bitmap3 == null || (bitmap = this.P) == null) {
            return;
        }
        Rect rect = this.N;
        boolean zIsEmpty = rect.isEmpty();
        c53 c53Var2 = this.n;
        if (zIsEmpty) {
            c53Var = c53Var2;
            rectF = null;
            th = null;
        } else {
            double radians = Math.toRadians(c53Var2.k);
            RectF rectF2 = new RectF(rect);
            matrix.mapRect(rectF2);
            c53Var = c53Var2;
            th = null;
            rectF2.offset(((float) Math.cos(radians)) * 26.0f, ((float) Math.sin(radians)) * 26.0f);
            rectF2.inset(-60.0f, -60.0f);
            RectF rectF3 = new RectF();
            Iterator it = list.iterator();
            boolean z = false;
            while (it.hasNext()) {
                RectF rectF4 = new RectF(i52.k((vu0) it.next()));
                if (rectF4.intersect(rectF2)) {
                    if (z) {
                        rectF3.union(rectF4);
                    } else {
                        rectF3.set(rectF4);
                    }
                    z = true;
                }
            }
            rectF = z ? rectF3 : null;
        }
        if (rectF == null) {
            return;
        }
        float width = bitmap3.getWidth() / this.i;
        float height = bitmap3.getHeight() / this.j;
        Rect rect2 = new Rect((int) Math.floor(rectF.left * width), (int) Math.floor(rectF.top * height), (int) Math.ceil(rectF.right * width), (int) Math.ceil(rectF.bottom * height));
        if (rect2.intersect(0, 0, bitmap3.getWidth(), bitmap3.getHeight())) {
            int i3 = i2 * i;
            if (this.J.length != i3) {
                this.J = new byte[i3];
                this.L = new int[i3];
                this.M = new int[i3];
            }
            float fI = br6.i(matrix);
            byte[] bArr2 = r75.a;
            byte[] bArr3 = bc0Var.a;
            float f = ((22.0f / fI) * 0.57735f) + 0.5f;
            byte[] bArr4 = this.J;
            int[] iArr = this.L;
            int[] iArr2 = this.M;
            bArr4.getClass();
            iArr.getClass();
            iArr2.getClass();
            if (f <= 0.3f) {
                bArr = bArr3;
                iM0 = 0;
            } else {
                bArr = bArr3;
                iM0 = k75.m0(((float) Math.sqrt((f * f) + 0.25f)) - 0.5f);
                if (iM0 < 1) {
                    iM0 = 1;
                }
            }
            int i4 = i2 * i;
            if (iM0 <= 0) {
                byte[] bArr5 = bArr;
                bitmap2 = bitmap3;
                System.arraycopy(bArr5, 0, bArr4, 0, i4);
            } else {
                byte[] bArr6 = bArr;
                bitmap2 = bitmap3;
                int i5 = 0;
                while (i5 < i4) {
                    int i6 = i5;
                    iArr[i6] = bArr6[i6] & 255;
                    i5 = i6 + 1;
                }
                for (int i7 = 0; i7 < 3; i7++) {
                    r75.c(i2, i, iM0, iArr, iArr2);
                    r75.b(i2, i, iM0, iArr2, iArr);
                }
                for (int i8 = 0; i8 < i4; i8++) {
                    bArr4[i8] = (byte) v62.B(iArr[i8], 0, 255);
                }
            }
            Bitmap bitmapK = k(this.I, this.J, bc0Var.b, bc0Var.c, null);
            this.I = bitmapK;
            c53 c53Var3 = c53Var;
            double radians2 = Math.toRadians(c53Var3.k);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.postTranslate(((float) Math.cos(radians2)) * 26.0f, ((float) Math.sin(radians2)) * 26.0f);
            Canvas canvas2 = new Canvas(bitmap);
            canvas2.clipRect(rect2);
            canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
            canvas2.scale(width, height);
            Paint paint = new Paint(1);
            paint.setColor(-16777216);
            int i9 = 0;
            for (Object obj : list) {
                int i10 = i9 + 1;
                if (i9 < 0) {
                    r55.l0();
                    throw th;
                }
                vu0 vu0Var = (vu0) obj;
                if (i81.M0(i9, this.b.b) != null && RectF.intersects(i52.k(vu0Var), rectF)) {
                    Camera camera = su0.a;
                    canvas2.drawPath(su0.h(vu0Var, c53Var3, 0.0f), paint);
                }
                i9 = i10;
            }
            Bitmap bitmap4 = bitmap2;
            Canvas canvas3 = new Canvas(bitmap4);
            canvas3.clipRect(rect2);
            canvas3.drawColor(0, PorterDuff.Mode.CLEAR);
            canvas3.save();
            canvas3.scale(width, height);
            Paint paint2 = new Paint(2);
            paint2.setAlpha(153);
            canvas3.drawBitmap(bitmapK, matrix2, paint2);
            canvas3.restore();
            Paint paint3 = new Paint();
            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            canvas3.drawBitmap(bitmap, 0.0f, 0.0f, paint3);
            canvas.drawBitmap(bitmap4, rect2, new RectF(rect2.left / width, rect2.top / height, rect2.right / width, rect2.bottom / height), new Paint(2));
        }
    }

    public final void d(Canvas canvas, ar6 ar6Var, int i, wm5 wm5Var) {
        ah9 ah9VarV = m52.V(wm5Var.n, wm5Var.b, (i * 7919) + 13);
        HashMap map = fd2.a;
        fd2.b(canvas, ar6Var.a, ar6Var.b, ar6Var.c * ah9VarV.b, this.U, ar6Var.d * ah9VarV.a, ah9VarV.c);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(Canvas canvas, dm8 dm8Var, float f, float f2, float f3, float f4, v13 v13Var, float f5) {
        dm8 dm8VarA = dm8Var;
        fm8 fm8Var = dm8VarA.b;
        String str = dm8VarA.c;
        fm8 fm8Var2 = fm8.h0;
        ne7 ne7Var = this.c;
        Bitmap bitmap = fm8Var == fm8Var2 ? (Bitmap) ne7Var.e.get(str) : null;
        if (dm8VarA.b == fm8Var2 && bitmap == null) {
            return;
        }
        if (f != 0.0f || f2 != 0.0f || f3 != 1.0f || f4 != 0.0f) {
            dm8VarA = dm8.a(dm8VarA, null, dm8VarA.d + f, dm8VarA.e + f2, dm8VarA.f * f3, dm8VarA.g + f4, false, 135);
        }
        int iSaveLayerAlpha = f5 < 0.999f ? canvas.saveLayerAlpha(null, k75.m0(255.0f * f5)) : -1;
        sw8 sw8Var = au1.a;
        Bitmap bitmap2 = bitmap != null ? (Bitmap) ne7Var.f.get(str) : null;
        v13 o84Var = v13Var == null ? new o84((byte) 28) : v13Var;
        float f6 = this.n.k;
        g76 g76VarC = au1.c(dm8VarA, bitmap);
        float fFloatValue = ((Number) g76VarC.X).floatValue();
        float fFloatValue2 = ((Number) g76VarC.Y).floatValue();
        canvas.save();
        float f7 = dm8VarA.d;
        float f8 = dm8VarA.e;
        canvas.translate(f7, f8);
        canvas.rotate(dm8VarA.g);
        boolean z = dm8VarA.h;
        if (z) {
            canvas.scale(-1.0f, 1.0f);
        }
        int iOrdinal = dm8VarA.b.ordinal();
        if (iOrdinal == 0) {
            float f9 = fFloatValue / 240.0f;
            canvas.scale(f9, f9);
            Path path = (Path) au1.a.getValue();
            Paint paint = new Paint(1);
            paint.setColor(-15394529);
            canvas.drawPath(path, paint);
        } else if (iOrdinal == 1) {
            float f10 = fFloatValue / 240.0f;
            float fA = v62.A(((Number) o84Var.l(Float.valueOf(f7), Float.valueOf(f8))).floatValue() * 0.6f, 0.0f, 0.6f);
            if (fA > 0.02f) {
                float f11 = fFloatValue * 0.42f;
                Paint paint2 = new Paint(1);
                x33 x33Var = x33.a;
                paint2.setShader(new RadialGradient(0.0f, 0.0f, f11, x33.r(fA, -16447733), x33.r(0.0f, -16447733), Shader.TileMode.CLAMP));
                canvas.drawCircle(0.0f, 0.0f, f11, paint2);
            }
            canvas.scale(f10, f10);
            Paint paint3 = new Paint(1);
            x33 x33Var2 = x33.a;
            paint3.setShader(new RadialGradient(0.0f, 0.0f, 70.0f, x33.r(0.55f, -2848), x33.r(0.0f, -7492), Shader.TileMode.CLAMP));
            canvas.drawCircle(0.0f, 0.0f, 70.0f, paint3);
            Path path2 = new Path();
            for (int i = 0; i < 16; i++) {
                double radians = Math.toRadians(((i * 360.0d) / 16.0d) - 90.0d);
                double d = i % 2 == 1 ? 13.0f : (i / 2) % 2 == 0 ? 112.0f : 58.0f;
                float fCos = (float) (Math.cos(radians) * d);
                float fSin = (float) (Math.sin(radians) * d);
                if (i == 0) {
                    path2.moveTo(fCos, fSin);
                } else {
                    path2.lineTo(fCos, fSin);
                }
            }
            path2.close();
            Paint paint4 = new Paint(1);
            paint4.setShader(new RadialGradient(0.0f, 0.0f, 112.0f, new int[]{-1, -2328, -8016}, new float[]{0.0f, 0.35f, 1.0f}, Shader.TileMode.CLAMP));
            canvas.drawPath(path2, paint4);
            Paint paint5 = new Paint(1);
            paint5.setColor(-1);
            canvas.drawCircle(0.0f, 0.0f, 16.0f, paint5);
        } else {
            if (iOrdinal != 2) {
                k91.d();
                return;
            }
            if (bitmap == null) {
                canvas.restore();
                if (iSaveLayerAlpha < 0) {
                    canvas.restoreToCount(iSaveLayerAlpha);
                    return;
                }
                return;
            }
            float width = fFloatValue / bitmap.getWidth();
            Matrix matrix = new Matrix();
            matrix.setScale(width, width);
            matrix.postTranslate((-fFloatValue) / 2.0f, (-fFloatValue2) / 2.0f);
            if (bitmap2 != null) {
                double radians2 = Math.toRadians(f6 - r10);
                float fMax = Math.max(fFloatValue, fFloatValue2) * 0.06f;
                Matrix matrix2 = new Matrix(matrix);
                double dCos = Math.cos(radians2);
                double d2 = fMax;
                matrix2.postTranslate(((float) (dCos * d2)) * (z ? -1.0f : 1.0f), (float) (Math.sin(radians2) * d2));
                float fMax2 = Math.max(0.5f, Math.max(fFloatValue, fFloatValue2) * 0.022f) / width;
                Paint paint6 = new Paint(3);
                x33 x33Var3 = x33.a;
                paint6.setColor(x33.r(0.32f, -16777216));
                paint6.setMaskFilter(new BlurMaskFilter(fMax2, BlurMaskFilter.Blur.NORMAL));
                canvas.drawBitmap(bitmap2, matrix2, paint6);
            }
            canvas.drawBitmap(bitmap, matrix, new Paint(3));
        }
        canvas.restore();
        if (iSaveLayerAlpha < 0) {
        }
    }

    public final void f(Canvas canvas, my5 my5Var, Matrix matrix, Paint paint) {
        Matrix matrix2 = new Matrix();
        matrix2.setTranslate(my5Var.Y, my5Var.Z);
        matrix2.postScale(1.0f / this.k, 1.0f / this.l);
        if (matrix != null) {
            matrix2.postConcat(matrix);
        }
        Bitmap bitmap = (Bitmap) my5Var.h0;
        if (paint == null) {
            paint = new Paint(2);
        }
        canvas.drawBitmap(bitmap, matrix2, paint);
    }

    public final void h() {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        Bitmap bitmap4;
        Bitmap bitmap5 = this.z;
        if (bitmap5 != null) {
            bitmap5.recycle();
        }
        this.z = null;
        Bitmap bitmap6 = this.A;
        if (bitmap6 != null) {
            bitmap6.recycle();
        }
        this.A = null;
        y01 y01Var = this.B;
        if (y01Var != null && (bitmap4 = (Bitmap) y01Var.c) != null) {
            bitmap4.recycle();
        }
        this.B = null;
        ArrayList arrayList = this.C;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            l43 l43Var = (l43) obj;
            Bitmap bitmap7 = l43Var.a;
            if (bitmap7 != null) {
                bitmap7.recycle();
            }
            l43Var.a = null;
        }
        my5[] my5VarArr = this.D;
        int length = my5VarArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            my5 my5Var = my5VarArr[i3];
            int i5 = i4 + 1;
            if (my5Var != null && (bitmap3 = (Bitmap) my5Var.h0) != null) {
                bitmap3.recycle();
            }
            my5VarArr[i4] = null;
            i3++;
            i4 = i5;
        }
        my5 my5Var2 = this.E;
        if (my5Var2 != null && (bitmap2 = (Bitmap) my5Var2.h0) != null) {
            bitmap2.recycle();
        }
        this.E = null;
        my5 my5Var3 = this.F;
        if (my5Var3 != null && (bitmap = (Bitmap) my5Var3.h0) != null) {
            bitmap.recycle();
        }
        this.F = null;
        Bitmap bitmap8 = this.G;
        if (bitmap8 != null) {
            bitmap8.recycle();
        }
        this.G = null;
        Bitmap bitmap9 = this.H;
        if (bitmap9 != null) {
            bitmap9.recycle();
        }
        this.H = null;
        Bitmap bitmap10 = this.I;
        if (bitmap10 != null) {
            bitmap10.recycle();
        }
        this.I = null;
        Bitmap bitmap11 = this.O;
        if (bitmap11 != null) {
            bitmap11.recycle();
        }
        this.O = null;
        Bitmap bitmap12 = this.P;
        if (bitmap12 != null) {
            bitmap12.recycle();
        }
        this.P = null;
        ArrayList arrayList2 = this.Q;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            er6 er6Var = (er6) obj2;
            if (er6Var instanceof cr6) {
                ((Bitmap) ((cr6) er6Var).a.h0).recycle();
            }
        }
        arrayList2.clear();
    }

    public final my5 i(RectF rectF, h13 h13Var) {
        int i;
        float f = rectF.left;
        float f2 = this.k;
        int i2 = this.d;
        int iB = v62.B((int) Math.floor(f * f2), 0, i2);
        float f3 = rectF.top;
        float f4 = this.l;
        int i3 = this.e;
        int iB2 = v62.B((int) Math.floor(f3 * f4), 0, i3);
        int iB3 = v62.B((int) Math.ceil(rectF.right * f2), 0, i2);
        int iB4 = v62.B((int) Math.ceil(rectF.bottom * f4), 0, i3);
        int i4 = iB3 - iB;
        if (i4 < 1 || (i = iB4 - iB2) < 1) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i4, i, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.translate(-iB, -iB2);
        canvas.scale(f2, f4);
        h13Var.b(canvas);
        return new my5(bitmapCreateBitmap, iB, iB2);
    }

    public final String j() {
        int i = this.y;
        if (i < 1) {
            i = 1;
        }
        List listZ = r55.Z("background", "shadows", "glass", "cards", "person shadow", "glints+person", "front", "grade", "glow", "mark");
        return i81.Q0(r55.Q(listZ), " ", null, null, new yl2((Object) listZ, (Object) this, i, (byte) 3), 30) + " ms/frame over " + i + " frames";
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap k(Bitmap bitmap, byte[] bArr, int i, int i2, Rect rect) {
        Bitmap bitmapCreateBitmap;
        if (bitmap == null) {
            bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            if (bitmap != null) {
                bitmap.recycle();
            }
            bitmapCreateBitmap.getClass();
        } else {
            bitmapCreateBitmap = (bitmap.getWidth() == i && bitmap.getHeight() == i2 && !bitmap.isRecycled()) ? bitmap : null;
            if (bitmapCreateBitmap == null) {
            }
        }
        int i3 = i * i2;
        if (this.K.length < i3) {
            this.K = new int[i3];
        }
        int i4 = i;
        int i5 = -1;
        int i6 = -1;
        int i7 = i2;
        for (int i8 = 0; i8 < i2; i8++) {
            int i9 = i8 * i;
            for (int i10 = 0; i10 < i; i10++) {
                int i11 = i9 + i10;
                int i12 = bArr[i11] & 255;
                this.K[i11] = i12 << 24;
                if (i12 != 0 && rect != null) {
                    if (i10 < i4) {
                        i4 = i10;
                    }
                    if (i10 > i5) {
                        i5 = i10;
                    }
                    if (i8 < i7) {
                        i7 = i8;
                    }
                    if (i8 > i6) {
                        i6 = i8;
                    }
                }
            }
        }
        Bitmap bitmap2 = bitmapCreateBitmap;
        bitmap2.setPixels(this.K, 0, i, 0, 0, i, i2);
        if (rect != null) {
            if (i5 < 0) {
                rect.setEmpty();
                return bitmap2;
            }
            rect.set(i4, i7, i5 + 1, i6 + 1);
        }
        return bitmap2;
    }
}
