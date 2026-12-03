package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l15 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ lu1 k0;
    public final /* synthetic */ fe8 l0;
    public final /* synthetic */ yc8 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l15(lu1 lu1Var, fe8 fe8Var, yc8 yc8Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = lu1Var;
        this.l0 = fe8Var;
        this.m0 = yc8Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((l15) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new l15(this.k0, this.l0, this.m0, ek1Var, (byte) 0);
            default:
                return new l15(this.k0, this.l0, this.m0, ek1Var, (byte) 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                try {
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused) {
                }
                if (!z) {
                    x32.R(obj);
                    o45 o45Var = (o45) q65.h0(this.l0, (LinkedHashMap) this.k0.Z);
                    yc8 yc8Var = this.m0;
                    this.j0 = true;
                    obj = o45Var.a(yc8Var, this);
                    if (obj == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return (de8) obj;
            default:
                boolean z2 = this.j0;
                yc8 yc8Var2 = this.m0;
                Object[] objArr = 0;
                if (!z2) {
                    x32.R(obj);
                    l15 l15Var = new l15(this.k0, this.l0, yc8Var2, objArr == true ? 1 : 0, (byte) 0);
                    this.j0 = true;
                    obj = c0a.x(9000L, l15Var, this);
                    if (obj == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                de8 de8Var = (de8) obj;
                ae8 ae8Var = de8Var instanceof ae8 ? (ae8) de8Var : null;
                List list = ae8Var != null ? ae8Var.a : null;
                if (list == null) {
                    list = ge2.X;
                }
                ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(n72.R(yc8Var2, (ht0) it.next()));
                }
                return arrayList;
        }
    }
}
