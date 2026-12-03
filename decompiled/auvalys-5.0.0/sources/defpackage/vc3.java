package defpackage;

import java.io.Serializable;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vc3 extends vt8 implements v13 {
    public long i0;
    public long j0;
    public bd3 k0;
    public bq l0;
    public byte m0;
    public final /* synthetic */ bq n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vc3(bq bqVar, ek1 ek1Var) {
        super(2, ek1Var);
        this.n0 = bqVar;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((vc3) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new vc3(this.n0, ek1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[RETURN] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        long jCurrentTimeMillis;
        bd3 bd3Var;
        bq bqVar;
        long j;
        Object objD;
        List list;
        byte b = this.m0;
        jm1 jm1Var = jm1.X;
        try {
            if (b == 0) {
                x32.R(obj);
                jCurrentTimeMillis = System.currentTimeMillis();
                bd3Var = bd3.a;
                bq bqVar2 = this.n0;
                try {
                    this.k0 = bd3Var;
                    this.l0 = bqVar2;
                    this.i0 = jCurrentTimeMillis;
                    this.j0 = jCurrentTimeMillis;
                    this.m0 = (byte) 1;
                    objD = bd3Var.d(bqVar2, jCurrentTimeMillis, this);
                    if (objD != jm1Var) {
                        bqVar = bqVar2;
                        j = jCurrentTimeMillis;
                    }
                } catch (Exception e) {
                    e = e;
                    bqVar = bqVar2;
                    j = jCurrentTimeMillis;
                    fo0.B("home: ", e.getClass().getSimpleName(), ": ", e.getMessage(), "Auvalys");
                    list = null;
                    if (list == null) {
                    }
                    this.k0 = null;
                    this.l0 = null;
                    this.i0 = j;
                    this.m0 = (byte) 2;
                    bd3 bd3Var2 = bd3.a;
                    Serializable serializableF = bd3Var.f(bqVar, jCurrentTimeMillis, list, this);
                    if (serializableF == jm1Var) {
                    }
                }
            }
            if (b != 1) {
                if (b == 2) {
                    x32.R(obj);
                    return obj;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jCurrentTimeMillis = this.j0;
            j = this.i0;
            bqVar = this.l0;
            bd3Var = this.k0;
            try {
                x32.R(obj);
                objD = obj;
            } catch (Exception e2) {
                e = e2;
                fo0.B("home: ", e.getClass().getSimpleName(), ": ", e.getMessage(), "Auvalys");
                list = null;
                if (list == null) {
                }
                this.k0 = null;
                this.l0 = null;
                this.i0 = j;
                this.m0 = (byte) 2;
                bd3 bd3Var22 = bd3.a;
                Serializable serializableF2 = bd3Var.f(bqVar, jCurrentTimeMillis, list, this);
                if (serializableF2 == jm1Var) {
                }
            }
            list = (List) objD;
            if (list == null) {
                list = ge2.X;
            }
            this.k0 = null;
            this.l0 = null;
            this.i0 = j;
            this.m0 = (byte) 2;
            bd3 bd3Var222 = bd3.a;
            Serializable serializableF22 = bd3Var.f(bqVar, jCurrentTimeMillis, list, this);
            return serializableF22 == jm1Var ? jm1Var : serializableF22;
        } catch (CancellationException e3) {
            throw e3;
        }
    }
}
