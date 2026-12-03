package defpackage;

import com.auvalys.music.core.db.AuvalysDatabase;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k06 extends vt8 implements h13 {
    public byte i0;
    public final /* synthetic */ AuvalysDatabase j0;
    public final /* synthetic */ m06 k0;
    public final /* synthetic */ pk6 l0;
    public final /* synthetic */ long m0;
    public final /* synthetic */ List n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k06(AuvalysDatabase auvalysDatabase, m06 m06Var, pk6 pk6Var, long j, List list, ek1 ek1Var) {
        super(1, ek1Var);
        this.j0 = auvalysDatabase;
        this.k0 = m06Var;
        this.l0 = pk6Var;
        this.m0 = j;
        this.n0 = list;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        long j = this.m0;
        List list = this.n0;
        return new k06(this.j0, this.k0, this.l0, j, list, (ek1) obj).q(dj9.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x008c, code lost:
    
        if (r1.b(r3, r29) == r12) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        Throwable th;
        jm1 jm1Var;
        Object objV;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        pk6 pk6Var = this.l0;
        AuvalysDatabase auvalysDatabase = this.j0;
        m06 m06Var = this.k0;
        jm1 jm1Var2 = jm1.X;
        if (b == 0) {
            x32.R(obj);
            tj6 tj6VarW = auvalysDatabase.w();
            String str = m06Var.c;
            nj6 nj6Var = pk6Var.a;
            th = null;
            String str2 = nj6Var.b;
            fv fvVar = nj6Var.c;
            String str3 = fvVar != null ? fvVar.a : null;
            String strB = xk1.b(nj6Var.d);
            String str4 = m06Var.c;
            boolean z = pk6Var.f;
            long j = this.m0;
            fk6 fk6Var = new fk6(str, str2, str3, strB, str4, z, false, j, j, null, null, 1600);
            this.i0 = (byte) 1;
            if (tj6VarW.l(fk6Var, this) != jm1Var2) {
            }
            return jm1Var2;
        }
        if (b == 1) {
            x32.R(obj);
            th = null;
        } else {
            if (b != 2) {
                if (b != 3) {
                    if (b == 4) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                jm1Var = jm1Var2;
                a76 a76VarE = auvalysDatabase.E();
                rk6 rk6Var = new rk6(m06Var.c, pk6Var.g, this.m0, 8);
                this.i0 = (byte) 4;
                objV = sd0.V(this, new ac4(a76VarE, rk6Var, (byte) 27), a76VarE.a, false, true);
                if (objV != jm1Var) {
                    objV = dj9Var;
                }
                return objV != jm1Var ? jm1Var : dj9Var;
            }
            x32.R(obj);
            th = null;
            tj6 tj6VarW2 = auvalysDatabase.w();
            List list = this.n0;
            ArrayList arrayList = new ArrayList(j81.r0(list, 10));
            int i = 0;
            for (Object obj2 : list) {
                int i2 = i + 1;
                if (i < 0) {
                    r55.l0();
                    throw th;
                }
                oc9 oc9Var = (oc9) obj2;
                arrayList.add(new jm6(i, this.m0, m06Var.c, oc9Var.a, oc9Var.i));
                i = i2;
                jm1Var2 = jm1Var2;
            }
            this.i0 = (byte) 3;
            Object objG = tj6VarW2.g(arrayList, this);
            jm1Var = jm1Var2;
            if (objG == jm1Var) {
                return jm1Var;
            }
            a76 a76VarE2 = auvalysDatabase.E();
            rk6 rk6Var2 = new rk6(m06Var.c, pk6Var.g, this.m0, 8);
            this.i0 = (byte) 4;
            objV = sd0.V(this, new ac4(a76VarE2, rk6Var2, (byte) 27), a76VarE2.a, false, true);
            if (objV != jm1Var) {
            }
            if (objV != jm1Var) {
            }
        }
        tj6 tj6VarW3 = auvalysDatabase.w();
        String str5 = m06Var.c;
        this.i0 = (byte) 2;
    }
}
