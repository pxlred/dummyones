package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t97 extends vt8 implements v13 {
    public Object[] i0;
    public Bitmap[] j0;
    public Bitmap[] k0;
    public int l0;
    public int m0;
    public boolean n0;
    public /* synthetic */ Object o0;
    public final /* synthetic */ ta7 p0;
    public final /* synthetic */ float q0;
    public final /* synthetic */ Context r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t97(ta7 ta7Var, float f, Context context, ek1 ek1Var) {
        super(2, ek1Var);
        this.p0 = ta7Var;
        this.q0 = f;
        this.r0 = context;
    }

    public static final qz1 s(im1 im1Var, Context context, String str, int i) {
        return rr5.v(im1Var, null, new ub4(str, context, i, null), 3);
    }

    public static final int t(float f, float f2, int i) {
        return Math.max(i, k75.m0(f2 * f * 2.0f));
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((t97) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        t97 t97Var = new t97(this.p0, this.q0, this.r0, ek1Var);
        t97Var.o0 = obj;
        return t97Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f3 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00e5 -> B:36:0x00e7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00ea -> B:38:0x00ed). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Bitmap[] bitmapArr;
        int i;
        pz1[] pz1VarArr;
        im1 im1Var = (im1) this.o0;
        boolean z = this.n0;
        if (!z) {
            x32.R(obj);
            pz1[] pz1VarArr2 = new pz1[12];
            ta7 ta7Var = this.p0;
            Iterator it = i81.m1(ta7Var.a.a, 5).iterator();
            int i2 = 0;
            while (true) {
                boolean zHasNext = it.hasNext();
                Context context = this.r0;
                float f = this.q0;
                if (zHasNext) {
                    Object next = it.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        r55.l0();
                        throw null;
                    }
                    f67 f67Var = (f67) next;
                    if (i2 == 0) {
                        pz1VarArr2[0] = s(im1Var, context, f67Var.a.h, t(f, 200.0f, 240));
                    } else {
                        pz1VarArr2[i3] = s(im1Var, context, f67Var.a.h, t(f, 50.0f, 96));
                    }
                    i2 = i3;
                } else {
                    int i4 = 0;
                    for (Object obj2 : i81.m1(ta7Var.a.b, 5)) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            r55.l0();
                            throw null;
                        }
                        pz1VarArr2[i4 + 6] = s(im1Var, context, ((e67) obj2).d, t(f, 96.0f, 96));
                        i4 = i5;
                    }
                    pz1VarArr2[11] = s(im1Var, context, ta7Var.d.b, t(f, 312.0f, 192));
                    bitmapArr = new Bitmap[12];
                    i = 0;
                    pz1VarArr = pz1VarArr2;
                }
            }
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.m0;
            int i6 = this.l0;
            bitmapArr = this.k0;
            Bitmap[] bitmapArr2 = this.j0;
            pz1VarArr = (pz1[]) this.i0;
            x32.R(obj);
            Bitmap bitmap = (Bitmap) obj;
            bitmapArr[i] = bitmap;
            i = i6 + 1;
            bitmapArr = bitmapArr2;
            if (i >= 12) {
                return bitmapArr;
            }
            pz1 pz1Var = pz1VarArr[i];
            if (pz1Var != null) {
                this.o0 = null;
                this.i0 = pz1VarArr;
                this.j0 = bitmapArr;
                this.k0 = bitmapArr;
                this.l0 = i;
                this.m0 = i;
                this.n0 = true;
                obj = pz1Var.h0(this);
                jm1 jm1Var = jm1.X;
                if (obj == jm1Var) {
                    return jm1Var;
                }
                i6 = i;
                bitmapArr2 = bitmapArr;
                Bitmap bitmap2 = (Bitmap) obj;
                bitmapArr[i] = bitmap2;
                i = i6 + 1;
                bitmapArr = bitmapArr2;
                if (i >= 12) {
                }
            } else {
                i6 = i;
                bitmap2 = null;
                bitmapArr2 = bitmapArr;
                bitmapArr[i] = bitmap2;
                i = i6 + 1;
                bitmapArr = bitmapArr2;
                if (i >= 12) {
                }
            }
        }
    }
}
