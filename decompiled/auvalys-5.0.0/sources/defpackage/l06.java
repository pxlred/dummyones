package defpackage;

import android.content.Context;
import com.auvalys.music.core.db.AuvalysDatabase;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l06 extends vt8 implements v13 {
    public m06 i0;
    public pk6 j0;
    public AuvalysDatabase k0;
    public x2 l0;
    public long m0;
    public byte n0;
    public /* synthetic */ Object o0;
    public final /* synthetic */ m06 p0;
    public final /* synthetic */ fk6 q0;
    public final /* synthetic */ pk6 r0;
    public final /* synthetic */ Context s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l06(m06 m06Var, fk6 fk6Var, pk6 pk6Var, Context context, ek1 ek1Var) {
        super(2, ek1Var);
        this.p0 = m06Var;
        this.q0 = fk6Var;
        this.r0 = pk6Var;
        this.s0 = context;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((l06) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        l06 l06Var = new l06(this.p0, this.q0, this.r0, this.s0, ek1Var);
        l06Var.o0 = obj;
        return l06Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0124, code lost:
    
        if (r7.h(r3, true, r21) == r2) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092 A[Catch: all -> 0x002b, TryCatch #0 {all -> 0x002b, blocks: (B:17:0x0040, B:55:0x0104, B:57:0x0108, B:62:0x0112, B:20:0x004d, B:51:0x00e0, B:10:0x0026, B:24:0x005e, B:36:0x008e, B:38:0x0092, B:43:0x009c, B:27:0x006b, B:29:0x0073, B:31:0x0077, B:47:0x00b2), top: B:71:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009c A[Catch: all -> 0x002b, TryCatch #0 {all -> 0x002b, blocks: (B:17:0x0040, B:55:0x0104, B:57:0x0108, B:62:0x0112, B:20:0x004d, B:51:0x00e0, B:10:0x0026, B:24:0x005e, B:36:0x008e, B:38:0x0092, B:43:0x009c, B:27:0x006b, B:29:0x0073, B:31:0x0077, B:47:0x00b2), top: B:71:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0112 A[Catch: all -> 0x002b, TRY_LEAVE, TryCatch #0 {all -> 0x002b, blocks: (B:17:0x0040, B:55:0x0104, B:57:0x0108, B:62:0x0112, B:20:0x004d, B:51:0x00e0, B:10:0x0026, B:24:0x005e, B:36:0x008e, B:38:0x0092, B:43:0x009c, B:27:0x006b, B:29:0x0073, B:31:0x0077, B:47:0x00b2), top: B:71:0x0012 }] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        m06 m06Var;
        x2 x2Var;
        pk6 pk6Var;
        AuvalysDatabase auvalysDatabase;
        m06 m06Var2;
        v2a v2aVar;
        k06 k06Var;
        long j;
        m06 m06Var3;
        v2a v2aVar2;
        Object tg7Var = dj9.a;
        jm1 jm1Var = jm1.X;
        byte b = this.n0;
        byte b2 = 3;
        byte b3 = 1;
        ek1 ek1Var = null;
        try {
            if (b == 0) {
                x32.R(obj);
                m06Var = this.p0;
                fk6 fk6Var = this.q0;
                pk6 pk6Var2 = this.r0;
                AuvalysDatabase auvalysDatabaseA = m06Var.b.a();
                if (fk6Var == null) {
                    r98 r98Var = m06Var.e;
                    r98Var.getClass();
                    x2Var = l80.W(r98Var).c;
                    bq bqVar = m06Var.b;
                    this.o0 = null;
                    this.i0 = m06Var;
                    this.j0 = pk6Var2;
                    this.k0 = auvalysDatabaseA;
                    this.l0 = x2Var;
                    this.n0 = (byte) 3;
                    px1 px1Var = w32.a;
                    if (rr5.x0(mw1.Z, new el8(bqVar, x2Var, ek1Var, b3), this) != jm1Var) {
                        pk6Var = pk6Var2;
                        auvalysDatabase = auvalysDatabaseA;
                        x2 x2Var2 = x2Var;
                        m06 m06Var4 = m06Var;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        k06Var = new k06(auvalysDatabase, m06Var4, pk6Var, jCurrentTimeMillis, x2Var2, null);
                        this.o0 = null;
                        this.i0 = m06Var4;
                        this.j0 = null;
                        this.k0 = null;
                        this.l0 = null;
                        this.m0 = jCurrentTimeMillis;
                        this.n0 = (byte) 4;
                        if (mj7.T0(auvalysDatabase, k06Var, this) != jm1Var) {
                        }
                    }
                } else if (fk6Var.f) {
                    v2aVar = sd0.s;
                    if (v2aVar == null) {
                    }
                } else {
                    kd kdVar = new kd(auvalysDatabaseA, fk6Var, ek1Var, b2);
                    this.o0 = null;
                    this.i0 = m06Var;
                    this.j0 = null;
                    this.n0 = (byte) 1;
                    if (mj7.T0(auvalysDatabaseA, kdVar, this) != jm1Var) {
                        m06Var2 = m06Var;
                        m06Var = m06Var2;
                        v2aVar = sd0.s;
                        if (v2aVar == null) {
                            v2aVar = null;
                            if (v2aVar == null) {
                            }
                        }
                    }
                }
                return jm1Var;
            }
            if (b != 1) {
                if (b != 2) {
                    if (b == 3) {
                        x2Var = this.l0;
                        AuvalysDatabase auvalysDatabase2 = this.k0;
                        pk6 pk6Var3 = this.j0;
                        m06Var = this.i0;
                        x32.R(obj);
                        auvalysDatabase = auvalysDatabase2;
                        pk6Var = pk6Var3;
                        x2 x2Var22 = x2Var;
                        m06 m06Var42 = m06Var;
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        k06Var = new k06(auvalysDatabase, m06Var42, pk6Var, jCurrentTimeMillis2, x2Var22, null);
                        this.o0 = null;
                        this.i0 = m06Var42;
                        this.j0 = null;
                        this.k0 = null;
                        this.l0 = null;
                        this.m0 = jCurrentTimeMillis2;
                        this.n0 = (byte) 4;
                        if (mj7.T0(auvalysDatabase, k06Var, this) != jm1Var) {
                            return jm1Var;
                        }
                        j = jCurrentTimeMillis2;
                        m06Var3 = m06Var42;
                        v2aVar2 = sd0.s;
                        if (v2aVar2 != null) {
                            v2aVar2 = null;
                            if (v2aVar2 == null) {
                            }
                        }
                    } else if (b == 4) {
                        j = this.m0;
                        m06Var3 = this.i0;
                        x32.R(obj);
                        v2aVar2 = sd0.s;
                        if (v2aVar2 != null || !v2aVar2.d()) {
                            v2aVar2 = null;
                        }
                        if (v2aVar2 == null) {
                            String str = m06Var3.c;
                            this.o0 = null;
                            this.i0 = null;
                            this.j0 = null;
                            this.k0 = null;
                            this.m0 = j;
                            this.n0 = (byte) 5;
                        } else {
                            tg7Var = null;
                        }
                    } else if (b != 5) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                }
                x32.R(obj);
            } else {
                m06Var2 = this.i0;
                x32.R(obj);
                m06Var = m06Var2;
                v2aVar = sd0.s;
                if (v2aVar == null || !v2aVar.d()) {
                    v2aVar = null;
                }
                if (v2aVar == null) {
                    String str2 = m06Var.c;
                    this.o0 = null;
                    this.i0 = null;
                    this.j0 = null;
                    this.n0 = (byte) 2;
                    if (v2aVar.h(str2, false, this) == jm1Var) {
                        return jm1Var;
                    }
                }
            }
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        Context context = this.s0;
        Throwable thA = ug7.a(tg7Var);
        if (thA != null) {
            x32.Q(context, x32.K(context, thA));
        }
        return new ug7(tg7Var);
    }
}
