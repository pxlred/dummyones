package defpackage;

import android.util.Log;
import com.auvalys.music.core.db.AuvalysDatabase;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class el8 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ bq l0;
    public final /* synthetic */ List m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ el8(bq bqVar, List list, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = bqVar;
        this.m0 = list;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((el8) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        List list = this.m0;
        bq bqVar = this.l0;
        switch (b) {
            case 0:
                el8 el8Var = new el8(bqVar, list, ek1Var, (byte) 0);
                el8Var.k0 = obj;
                return el8Var;
            default:
                el8 el8Var2 = new el8(bqVar, list, ek1Var, (byte) 1);
                el8Var2.k0 = obj;
                return el8Var2;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object tg7Var;
        byte b = this.i0;
        List list = this.m0;
        bq bqVar = this.l0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                try {
                    if (!z) {
                        x32.R(obj);
                        this.k0 = null;
                        this.j0 = true;
                        px1 px1Var = w32.a;
                        obj = rr5.x0(mw1.Z, new jk8(bqVar, null, list), this);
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
                    ((Boolean) obj).getClass();
                } catch (Throwable unused) {
                }
                return dj9.a;
            default:
                boolean z2 = this.j0;
                try {
                    if (!z2) {
                        x32.R(obj);
                        AuvalysDatabase auvalysDatabaseA = bqVar.a();
                        o5a o5aVar = new o5a(list, auvalysDatabaseA, bqVar, null);
                        this.k0 = null;
                        this.j0 = true;
                        obj = mj7.T0(auvalysDatabaseA, o5aVar, this);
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
                    tg7Var = (ArrayList) obj;
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                Throwable thA = ug7.a(tg7Var);
                if (thA != null) {
                    Log.w("Auvalys", "storing songs failed", thA);
                }
                return tg7Var instanceof tg7 ? ge2.X : tg7Var;
        }
    }
}
