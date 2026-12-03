package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mc1 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ List j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mc1(List list, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = list;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                ((mc1) o(ek1Var, im1Var)).q(dj9Var);
                return dj9Var;
            case 1:
                ((mc1) o(ek1Var, im1Var)).q(dj9Var);
                return dj9Var;
            default:
                return ((mc1) o(ek1Var, im1Var)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        List list = this.j0;
        switch (b) {
            case 0:
                return new mc1(list, ek1Var, (byte) 0);
            case 1:
                return new mc1(list, ek1Var, (byte) 1);
            default:
                return new mc1(list, ek1Var, (byte) 2);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        int iIntValue;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        int i = 0;
        List<Bitmap> list = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                th6 th6VarA = yw5.a();
                if (th6VarA != null) {
                    th6.j(th6VarA, list, 0, 6);
                }
                return dj9Var;
            case 1:
                x32.R(obj);
                be3.i(cd3.a(be3.d(), this.j0, null, null, null, null, null, null, null, null, null, 1022));
                return dj9Var;
            default:
                x32.R(obj);
                list.getClass();
                ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                for (Bitmap bitmap : list) {
                    if (bitmap == null) {
                        iIntValue = -9462584;
                    } else {
                        x33 x33Var = x33.a;
                        Integer numQ = x33.q(bitmap);
                        iIntValue = numQ != null ? numQ.intValue() : x33.l(bitmap);
                    }
                    arrayList.add(Integer.valueOf(iIntValue));
                }
                float[] fArr = new float[36];
                float[] fArr2 = new float[3];
                Iterator it = list.iterator();
                float f = 0.0f;
                while (true) {
                    if (!it.hasNext()) {
                        for (int i2 = 1; i2 < 36; i2++) {
                            if (fArr[i2] > fArr[i]) {
                                i = i2;
                            }
                        }
                        float f2 = f > 0.0f ? fArr[i] / f : 0.0f;
                        return new gn1(arrayList, f2 < 0.04f ? null : Float.valueOf((i * 10.0f) + 5.0f), v62.A(f2 * 4.0f, 0.0f, 1.0f));
                    }
                    Bitmap bitmap2 = (Bitmap) it.next();
                    if (bitmap2 != null) {
                        x33 x33Var2 = x33.a;
                        for (int i3 : x33.n(20, bitmap2)) {
                            ea1.g(i3, fArr2);
                            f += 1.0f;
                            if (fArr2[1] >= 0.15f) {
                                float f3 = fArr2[2];
                                if (f3 >= 0.08f && f3 <= 0.92f) {
                                    int iB = v62.B((int) (fArr2[0] / 10.0f), 0, 35);
                                    fArr[iB] = fArr[iB] + fArr2[1];
                                }
                            }
                        }
                    }
                }
                break;
        }
    }
}
