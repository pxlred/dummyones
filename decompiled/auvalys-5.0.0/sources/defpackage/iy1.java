package defpackage;

import android.graphics.Point;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.text.TextUtils;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class iy1 implements qy1, gx, re5 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ iy1(md5 md5Var, jc5 jc5Var, String str, hc5 hc5Var) {
        this.Y = md5Var;
        this.Z = jc5Var;
        this.X = str;
        this.h0 = hc5Var;
    }

    @Override // defpackage.re5
    public void a(md5 md5Var) {
        se5 se5Var = (se5) this.Y;
        ey7 ey7Var = (ey7) this.X;
        Bundle bundle = (Bundle) this.Z;
        ResultReceiver resultReceiver = (ResultReceiver) this.h0;
        tc5 tc5Var = se5Var.g;
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        tl3 tl3VarP = tc5Var.p(md5Var, ey7Var, bundle);
        if (resultReceiver != null) {
            tl3VarP.a(new vp2(tl3VarP, resultReceiver, (byte) 22), z22.X);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008a A[PHI: r0
      0x008a: PHI (r0v2 md5) = (r0v1 md5), (r0v1 md5), (r0v11 md5) binds: [B:14:0x003e, B:16:0x0044, B:32:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.gx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tk4 apply(Object obj) {
        Object obj2;
        Boolean bool;
        md5 md5Var = (md5) this.Y;
        jc5 jc5Var = (jc5) this.Z;
        String str = (String) this.X;
        hc5 hc5Var = (hc5) this.h0;
        de4 de4Var = (de4) obj;
        if (de4Var.a != 0 || (obj2 = de4Var.c) == null || (bool = ((fc5) obj2).d.r) == null || !bool.booleanValue()) {
            int i = de4Var.a;
            if (i == 0) {
                i = -3;
            }
            return new tl3(de4.b(i));
        }
        if (md5Var.b != 0) {
            jc5Var.getClass();
            w02.A(!TextUtils.isEmpty(str));
            tc5 tc5Var = jc5Var.a;
            if (tc5Var.A && tc5Var.i(md5Var)) {
                fm3 fm3VarU0 = tc5Var.h.f.u0();
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    if (i3 >= fm3VarU0.size()) {
                        fm3 fm3VarU02 = tc5Var.g.h.u0();
                        while (true) {
                            if (i2 >= fm3VarU02.size()) {
                                md5Var = null;
                                break;
                            }
                            md5 md5Var2 = (md5) fm3VarU02.get(i2);
                            if (tc5.k(md5Var2)) {
                                md5Var = md5Var2;
                                break;
                            }
                            i2++;
                        }
                    } else {
                        md5 md5Var3 = (md5) fm3VarU0.get(i3);
                        if (tc5.k(md5Var3)) {
                            md5Var = md5Var3;
                            break;
                        }
                        i3++;
                    }
                }
                if (md5Var != null) {
                }
            } else {
                tc5Var.c(md5Var, new oo1(tc5Var, str, hc5Var));
            }
        }
        return new tl3(new de4(0, SystemClock.elapsedRealtime(), null, null, null, 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0066  */
    @Override // defpackage.qy1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public jd7 c(int i, sc9 sc9Var, int[] iArr) {
        int i2;
        int i3;
        int i4;
        Point point;
        int i5;
        sc9 sc9Var2 = sc9Var;
        oy1 oy1Var = (oy1) this.Y;
        String str = (String) this.X;
        int[] iArr2 = (int[]) this.Z;
        Point point2 = (Point) this.h0;
        int i6 = iArr2[i];
        int i7 = point2 != null ? point2.x : oy1Var.i;
        int i8 = point2 != null ? point2.y : oy1Var.j;
        boolean z = oy1Var.l;
        if (i7 == Integer.MAX_VALUE || i8 == Integer.MAX_VALUE) {
            i2 = Integer.MAX_VALUE;
        } else {
            int i9 = Integer.MAX_VALUE;
            for (int i10 = 0; i10 < sc9Var2.a; i10++) {
                jx2 jx2Var = sc9Var2.d[i10];
                int i11 = jx2Var.v;
                int i12 = jx2Var.w;
                if (i11 > 0 && i12 > 0) {
                    if (z) {
                        if ((i11 > i12) != (i7 > i8)) {
                            i4 = i8;
                            i3 = i7;
                        }
                        int i13 = i11 * i3;
                        int i14 = i12 * i4;
                        if (i13 < i14) {
                        }
                        i5 = jx2Var.v;
                        int i15 = i5 * i12;
                        if (i5 < ((int) (point.x * 0.98f))) {
                        }
                    } else {
                        i3 = i8;
                        i4 = i7;
                        int i132 = i11 * i3;
                        int i142 = i12 * i4;
                        point = i132 < i142 ? new Point(i4, ao9.e(i142, i11)) : new Point(ao9.e(i132, i12), i3);
                        i5 = jx2Var.v;
                        int i152 = i5 * i12;
                        if (i5 < ((int) (point.x * 0.98f)) && i12 >= ((int) (point.y * 0.98f)) && i152 < i9) {
                            i9 = i152;
                        }
                    }
                }
            }
            i2 = i9;
        }
        cm3 cm3VarJ = fm3.j();
        int i16 = 0;
        while (i16 < sc9Var2.a) {
            int iB = sc9Var2.d[i16].b();
            cm3VarJ.c(new sy1(i, sc9Var2, i16, oy1Var, iArr[i16], str, i6, i2 == Integer.MAX_VALUE || (iB != -1 && iB <= i2)));
            i16++;
            sc9Var2 = sc9Var;
        }
        return cm3VarJ.f();
    }

    public /* synthetic */ iy1(Object obj, Object obj2, Cloneable cloneable, Parcelable parcelable) {
        this.Y = obj;
        this.X = obj2;
        this.Z = cloneable;
        this.h0 = parcelable;
    }
}
