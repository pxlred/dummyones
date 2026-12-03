package defpackage;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class mh implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ float Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ mh(float f, Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = f;
        this.Z = obj;
        this.h0 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01d5 A[PHI: r2
      0x01d5: PHI (r2v9 float) = (r2v8 float), (r2v15 float) binds: [B:49:0x01e9, B:43:0x01d1] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        float fFloatValue;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.h0;
        float f = this.Y;
        Object obj3 = this.Z;
        switch (b) {
            case 0:
                lj3 lj3Var = (lj3) obj3;
                ad0 ad0Var = (ad0) obj2;
                r74 r74Var = (r74) obj;
                r74Var.d();
                eq eqVar = r74Var.X.Y;
                long jF = eqVar.F();
                eqVar.z().i();
                try {
                    n85 n85Var = (n85) eqVar.Y;
                    n85Var.J(f, 0.0f);
                    n85Var.H(0L, 45.0f);
                    n92.l0(r74Var, lj3Var, ad0Var, 46);
                    return dj9Var;
                } finally {
                    wl1.t(eqVar, jF);
                }
            case 1:
                xc7 xc7Var = (xc7) obj3;
                c94 c94Var = (c94) obj2;
                po poVar = (po) obj;
                if (f > 0.0f) {
                    fFloatValue = ((Number) poVar.e.getValue()).floatValue();
                    f = fFloatValue > f ? f : fFloatValue;
                } else if (f < 0.0f) {
                    fFloatValue = ((Number) poVar.e.getValue()).floatValue();
                    if (fFloatValue < f) {
                    }
                }
                float f2 = f - xc7Var.X;
                if (f2 != c94Var.a(f2) || f != ((Number) poVar.e.getValue()).floatValue()) {
                    poVar.a();
                }
                xc7Var.X += f2;
                return dj9Var;
            case 2:
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                ot5.k(n92Var, ((Number) ((um) obj3).e()).floatValue(), ((Number) ((f13) obj2).a()).floatValue(), f);
                return dj9Var;
            case 3:
                ud6 ud6Var = (ud6) obj2;
                td6 td6Var = (td6) obj;
                td6Var.getClass();
                if (!((Boolean) ((pj8) obj3).getValue()).booleanValue()) {
                    td6Var.x(ud6Var, k75.m0(f), 0, 0.0f);
                }
                return dj9Var;
            case 4:
                Canvas canvas = (Canvas) obj;
                canvas.getClass();
                Paint paint = new Paint(3);
                x33 x33Var = x33.a;
                paint.setColor(x33.r(0.6f, -16777216));
                paint.setMaskFilter(new BlurMaskFilter(Math.max(0.5f, 22.0f / f), BlurMaskFilter.Blur.NORMAL));
                canvas.drawBitmap((Bitmap) obj3, (Matrix) obj2, paint);
                return dj9Var;
            case 5:
                fk7 fk7Var = (fk7) obj2;
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                float fFloatValue2 = ((Number) ((s47) obj3).a.e()).floatValue();
                z63Var.f((1.0f - fFloatValue2) * f);
                z63Var.m(fFloatValue2 > 5.0E-4f ? 1.0f : 0.0f);
                z63Var.B0(fk7Var);
                z63Var.r(true);
                return dj9Var;
            case 6:
                yj9 yj9Var = (yj9) obj3;
                h13 h13Var = (h13) obj2;
                long jLongValue = ((Long) obj).longValue();
                long j = yj9Var.b;
                if (j == Long.MIN_VALUE) {
                    yj9Var.b = jLongValue;
                    j = jLongValue;
                }
                float f3 = yj9Var.e;
                so soVar = new so(f3);
                so soVar2 = yj9.f;
                long jC = f == 0.0f ? yj9Var.a.c(new so(f3), soVar2, yj9Var.c) : k75.n0((jLongValue - j) / f);
                float f4 = ((so) yj9Var.a.A(jC, soVar, soVar2, yj9Var.c)).a;
                yj9Var.c = (so) yj9Var.a.k(jC, soVar, soVar2, yj9Var.c);
                yj9Var.b = jLongValue;
                float f5 = yj9Var.e - f4;
                yj9Var.e = f4;
                h13Var.b(Float.valueOf(f5));
                return dj9Var;
            default:
                wp7 wp7Var = (wp7) obj2;
                lb4 lb4Var = (lb4) obj;
                lb4Var.getClass();
                lb4.b0(lb4Var, "title", new ce1(-1743994341, true, new re3((wb4) obj3, f, (byte) 4)), 2);
                lb4.b0(lb4Var, "streak", new ce1(-656143484, true, new k8(wp7Var, (byte) 5)), 2);
                lb4.b0(lb4Var, "activity", new ce1(-1991517213, true, new k8(wp7Var, (byte) 6)), 2);
                boolean z = eo2.d("recognition") != null;
                boolean z2 = eo2.d("equalizer") != null;
                if (z || z2) {
                    lb4.b0(lb4Var, "tools", new ce1(-707531040, true, new pd4(z, wp7Var, z2)), 2);
                }
                lb4.b0(lb4Var, "account", new ce1(968076354, true, new k8(wp7Var, (byte) 7)), 2);
                lb4.b0(lb4Var, "more", new ce1(-367297375, true, new k8(wp7Var, (byte) 8)), 2);
                return dj9Var;
        }
    }

    public /* synthetic */ mh(Object obj, float f, Object obj2, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = f;
        this.h0 = obj2;
    }

    public /* synthetic */ mh(Object obj, Object obj2, float f, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.Y = f;
    }
}
