package defpackage;

import android.content.Context;
import java.io.File;
import java.util.List;
import java.util.TimeZone;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ao1 extends vt8 implements v13 {
    public /* synthetic */ Object i0;
    public final /* synthetic */ boolean j0;
    public final /* synthetic */ List k0;
    public final /* synthetic */ long l0;
    public final /* synthetic */ boolean m0;
    public final /* synthetic */ Context n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao1(boolean z, List list, long j, boolean z2, Context context, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = z;
        this.k0 = list;
        this.l0 = j;
        this.m0 = z2;
        this.n0 = context;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((ao1) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        ao1 ao1Var = new ao1(this.j0, this.k0, this.l0, this.m0, this.n0, ek1Var);
        ao1Var.i0 = obj;
        return ao1Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object tg7Var;
        tt ttVar;
        x32.R(obj);
        Context context = this.n0;
        boolean z = this.j0;
        List list = this.k0;
        long j = this.l0;
        boolean z2 = this.m0;
        try {
            if (z) {
                p34 p34Var = tn1.a;
                list.getClass();
                ttVar = new tt(new rn1(list, j, z2, null), (byte) 3);
            } else {
                p34 p34Var2 = tn1.a;
                TimeZone timeZone = TimeZone.getDefault();
                timeZone.getClass();
                list.getClass();
                ttVar = new tt(new sn1(list, j, timeZone, z2, null), (byte) 3);
            }
            tg7Var = t.z(new File(context.getCacheDir(), "shared"), t.l(j, z), ttVar, j);
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            return null;
        }
        return tg7Var;
    }
}
