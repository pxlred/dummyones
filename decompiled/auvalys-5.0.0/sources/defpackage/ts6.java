package defpackage;

import android.app.Application;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ts6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ it6 j0;
    public final /* synthetic */ String k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ts6(it6 it6Var, String str, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = it6Var;
        this.k0 = str;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                return ((ts6) o(ek1Var, im1Var)).q(dj9Var);
            case 1:
                return ((ts6) o(ek1Var, im1Var)).q(dj9Var);
            default:
                ((ts6) o(ek1Var, im1Var)).q(dj9Var);
                return dj9Var;
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        String str = this.k0;
        it6 it6Var = this.j0;
        switch (b) {
            case 0:
                return new ts6(it6Var, str, ek1Var, (byte) 0);
            case 1:
                return new ts6(it6Var, str, ek1Var, (byte) 1);
            default:
                return new ts6(it6Var, str, ek1Var, (byte) 2);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        switch (this.i0) {
            case 0:
                x32.R(obj);
                return rr5.c0(this.j0.b, this.k0);
            case 1:
                x32.R(obj);
                return rr5.c0(this.j0.b, this.k0);
            default:
                x32.R(obj);
                Application application = this.j0.b;
                String str = this.k0;
                synchronized (rr5.D) {
                    try {
                        rr5.F(application, str);
                        ArrayList arrayListB0 = rr5.b0(application);
                        ArrayList arrayList = new ArrayList();
                        int size = arrayListB0.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayListB0.get(i);
                            i++;
                            if (!((gm8) obj2).a.equals(str)) {
                                arrayList.add(obj2);
                            }
                        }
                        rr5.y0(application, arrayList);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return dj9.a;
        }
    }
}
