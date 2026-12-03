package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.os.Handler;
import android.util.Log;
import com.auvalys.music.core.db.AuvalysDatabase;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tv extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 0;
    public long j0;
    public byte k0;
    public Object l0;
    public boolean m0;
    public final /* synthetic */ boolean n0;
    public final /* synthetic */ String o0;
    public Object p0;
    public Object q0;
    public final /* synthetic */ Object r0;
    public Object s0;
    public final /* synthetic */ Object t0;
    public Object u0;
    public /* synthetic */ Object v0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv(boolean z, bq bqVar, fk6 fk6Var, boolean z2, String str, String str2, nj6 nj6Var, String str3, Context context, zq5 zq5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = z;
        this.p0 = bqVar;
        this.q0 = fk6Var;
        this.n0 = z2;
        this.o0 = str;
        this.r0 = str2;
        this.s0 = nj6Var;
        this.t0 = str3;
        this.u0 = context;
        this.v0 = zq5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((tv) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.t0;
        Object obj3 = this.r0;
        switch (b) {
            case 0:
                tv tvVar = new tv((iv) obj2, (uv) obj3, this.o0, this.n0, ek1Var);
                tvVar.v0 = obj;
                return tvVar;
            default:
                Context context = (Context) this.u0;
                zq5 zq5Var = (zq5) this.v0;
                tv tvVar2 = new tv(this.m0, (bq) this.p0, (fk6) this.q0, this.n0, this.o0, (String) obj3, (nj6) this.s0, (String) obj2, context, zq5Var, ek1Var);
                tvVar2.l0 = obj;
                return tvVar2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:188:0x039d, code lost:
    
        if (r0 == r10) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0063, code lost:
    
        if (r0.f(r1, r3, r41) == r10) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f0, code lost:
    
        if (r4.g(r3, true, r41) == r10) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0144, code lost:
    
        if (r12.c(r1, r2, r3, r0, r4, r11, r41) == r10) goto L70;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02eb A[Catch: all -> 0x027c, TRY_LEAVE, TryCatch #8 {all -> 0x027c, blocks: (B:142:0x02e7, B:144:0x02eb, B:116:0x026c, B:119:0x0272, B:121:0x0276, B:126:0x0282, B:129:0x029f, B:132:0x02a7, B:134:0x02ab, B:136:0x02b2, B:138:0x02bc, B:112:0x0239), top: B:209:0x0239 }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0310 A[Catch: all -> 0x0313, TryCatch #2 {all -> 0x0313, blocks: (B:148:0x030c, B:150:0x0310, B:154:0x0317), top: B:200:0x030c }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e5 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #5 {all -> 0x0035, blocks: (B:15:0x0030, B:45:0x00d3, B:47:0x00d7, B:55:0x00e5), top: B:206:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0104  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        dj9 dj9Var;
        Object obj2;
        Object tg7Var;
        Object obj3;
        ad7 ad7Var;
        Throwable thA;
        iv ivVar;
        uv uvVar;
        dj9 dj9Var2;
        v2a v2aVar;
        ad7 ad7VarE;
        iv ivVar2;
        boolean z;
        AuvalysDatabase auvalysDatabaseA;
        long jCurrentTimeMillis;
        Object objV;
        long j;
        String str;
        uv uvVar2;
        ad7 ad7Var2;
        bu buVar;
        Long l;
        long j2;
        AuvalysDatabase auvalysDatabase;
        Long l2;
        yt ytVar;
        Object obj4;
        Object objA;
        ad7 ad7Var3;
        ad7 ad7Var4;
        ad7 ad7Var5;
        Object tg7Var2;
        long j3;
        v2a v2aVar2;
        Object obj5 = "call to 'resume' before 'invoke' with coroutine";
        Object tg7Var3 = null;
        switch (this.i0) {
            case 0:
                dj9 dj9Var3 = dj9.a;
                im1 im1Var = (im1) this.v0;
                jm1 jm1Var = jm1.X;
                byte b = this.k0;
                try {
                } catch (Throwable th) {
                    th = th;
                    dj9Var = dj9Var3;
                    obj2 = obj5;
                }
                if (b != 0) {
                    if (b != 1) {
                        if (b == 2) {
                            long j4 = this.j0;
                            auvalysDatabase = (AuvalysDatabase) this.l0;
                            uvVar2 = (uv) this.q0;
                            ad7 ad7Var6 = (ad7) this.p0;
                            try {
                                x32.R(obj);
                                dj9Var = dj9Var3;
                                j2 = j4;
                                ad7VarE = ad7Var6;
                                obj4 = ad7VarE.X;
                                ad7Var4 = ad7VarE;
                            } catch (Throwable th2) {
                                th = th2;
                                dj9Var = dj9Var3;
                                obj2 = ad7Var6;
                            }
                            if (obj4 == null) {
                                a76 a76VarE = auvalysDatabase.E();
                                String str2 = uvVar2.c;
                                this.v0 = im1Var;
                                this.p0 = ad7VarE;
                                this.q0 = null;
                                this.s0 = null;
                                this.l0 = null;
                                this.u0 = ad7VarE;
                                this.j0 = j2;
                                this.k0 = (byte) 3;
                                objA = a76VarE.a(str2, this);
                                if (objA != jm1Var) {
                                    ad7Var3 = ad7VarE;
                                    ad7Var5 = ad7VarE;
                                    du duVar = (du) objA;
                                    ad7Var5.X = duVar == null ? duVar.b : null;
                                    ad7Var4 = ad7Var3;
                                }
                                return jm1Var;
                            }
                            tg7Var = dj9Var;
                            obj3 = ad7Var4;
                            ad7Var = obj3;
                            thA = ug7.a(tg7Var);
                            if (thA != null) {
                            }
                            ivVar = (iv) this.t0;
                            if (ivVar != null) {
                            }
                            uvVar = (uv) this.r0;
                            if (!uvVar.d) {
                            }
                            return dj9Var2;
                        }
                        if (b != 3) {
                            if (b != 4) {
                                if (b != 5) {
                                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                try {
                                    x32.R(obj);
                                } catch (Throwable unused) {
                                }
                                dj9Var2 = dj9Var3;
                                return dj9Var2;
                            }
                            ad7Var = (ad7) this.p0;
                            x32.R(obj);
                            dj9Var = dj9Var3;
                            uvVar = (uv) this.r0;
                            if (!uvVar.d) {
                                boolean z2 = this.n0;
                                try {
                                    v2a v2aVar3 = sd0.s;
                                    v2aVar = (v2aVar3 == null || !v2aVar3.d()) ? null : v2aVar3;
                                } catch (Throwable unused2) {
                                }
                                if (v2aVar != null) {
                                    String str3 = (String) ad7Var.X;
                                    if (str3 == null) {
                                        str3 = uvVar.c;
                                    }
                                    ek1 ek1Var = null;
                                    this.v0 = null;
                                    this.p0 = null;
                                    this.q0 = null;
                                    this.s0 = null;
                                    this.l0 = null;
                                    this.u0 = null;
                                    this.k0 = (byte) 5;
                                    dj9Var2 = dj9Var;
                                    try {
                                        Object objE = v2aVar.e(this, new q2a((byte) 3, ek1Var, v2aVar, str3, z2), dj9Var2, "subscribe");
                                        if (objE != jm1Var) {
                                            objE = dj9Var2;
                                            break;
                                        }
                                    } catch (Throwable unused3) {
                                    }
                                } else {
                                    dj9Var2 = dj9Var;
                                }
                            }
                            return dj9Var2;
                        }
                        ad7 ad7Var7 = (ad7) this.u0;
                        ad7 ad7Var8 = (ad7) this.p0;
                        x32.R(obj);
                        ad7Var3 = ad7Var8;
                        dj9Var = dj9Var3;
                        ad7Var5 = ad7Var7;
                        objA = obj;
                        try {
                            du duVar2 = (du) objA;
                            ad7Var5.X = duVar2 == null ? duVar2.b : null;
                            ad7Var4 = ad7Var3;
                            tg7Var = dj9Var;
                            obj3 = ad7Var4;
                        } catch (Throwable th3) {
                            th = th3;
                            obj2 = ad7Var3;
                        }
                        ad7Var = obj3;
                        thA = ug7.a(tg7Var);
                        if (thA != null) {
                            Log.w("Auvalys", "subscribe failed", thA);
                        }
                        ivVar = (iv) this.t0;
                        if (ivVar != null) {
                            uv uvVar3 = (uv) this.r0;
                            if (!uvVar3.d) {
                                this.v0 = im1Var;
                                this.p0 = ad7Var;
                                this.q0 = null;
                                this.s0 = null;
                                this.l0 = null;
                                this.u0 = null;
                                this.k0 = (byte) 4;
                                if (uvVar3.c(ivVar, this) != jm1Var) {
                                }
                                return jm1Var;
                            }
                        }
                        uvVar = (uv) this.r0;
                        if (!uvVar.d) {
                        }
                        return dj9Var2;
                    }
                    long j5 = this.j0;
                    boolean z3 = this.m0;
                    AuvalysDatabase auvalysDatabase2 = (AuvalysDatabase) this.u0;
                    String str4 = (String) this.l0;
                    ivVar2 = (iv) this.s0;
                    uv uvVar4 = (uv) this.q0;
                    ad7 ad7Var9 = (ad7) this.p0;
                    try {
                        x32.R(obj);
                        j = j5;
                        dj9Var = dj9Var3;
                        str = str4;
                        uvVar2 = uvVar4;
                        ad7Var2 = ad7Var9;
                        z = z3;
                        auvalysDatabaseA = auvalysDatabase2;
                        objV = obj;
                    } catch (Throwable th4) {
                        th = th4;
                        dj9Var = dj9Var3;
                        obj2 = ad7Var9;
                    }
                    tg7Var = new tg7(th);
                    obj3 = obj2;
                    ad7Var = obj3;
                    thA = ug7.a(tg7Var);
                    if (thA != null) {
                    }
                    ivVar = (iv) this.t0;
                    if (ivVar != null) {
                    }
                    uvVar = (uv) this.r0;
                    if (!uvVar.d) {
                    }
                    return dj9Var2;
                }
                ad7VarE = yf9.e(obj);
                ivVar2 = (iv) this.t0;
                ad7VarE.X = ivVar2 != null ? ivVar2.f : null;
                uv uvVar5 = (uv) this.r0;
                String str5 = this.o0;
                z = this.n0;
                auvalysDatabaseA = uvVar5.b.a();
                dj9Var = dj9Var3;
                try {
                    jCurrentTimeMillis = System.currentTimeMillis();
                    a76 a76VarE2 = auvalysDatabaseA.E();
                    String str6 = uvVar5.c;
                    this.v0 = im1Var;
                    this.p0 = ad7VarE;
                    this.q0 = uvVar5;
                    this.s0 = ivVar2;
                    this.l0 = str5;
                    this.u0 = auvalysDatabaseA;
                    this.m0 = z;
                    this.j0 = jCurrentTimeMillis;
                    this.k0 = (byte) 1;
                    objV = sd0.V(this, new y05(str6, (byte) 11), a76VarE2.a, true, false);
                } catch (Throwable th5) {
                    th = th5;
                    obj2 = ad7VarE;
                }
                if (objV == jm1Var) {
                    return jm1Var;
                }
                j = jCurrentTimeMillis;
                str = str5;
                uvVar2 = uvVar5;
                ad7Var2 = ad7VarE;
                bu buVar2 = (bu) objV;
                if (buVar2 == null) {
                    bu buVarH = (ivVar2 == null || (ytVar = ivVar2.a) == null) ? null : xk1.h(ytVar, null);
                    buVar = buVarH == null ? new bu(uvVar2.c, str, null, false, null, 0L, false, 124) : buVarH;
                } else {
                    buVar = buVar2;
                }
                au auVarN = auvalysDatabaseA.n();
                if (z) {
                    l = new Long((buVar2 == null || (l2 = buVar2.e) == null) ? j : l2.longValue());
                } else {
                    l = null;
                }
                bu buVarA = bu.a(buVar, null, null, false, l, j, false, 79);
                j2 = j;
                this.v0 = im1Var;
                this.p0 = ad7Var2;
                this.q0 = uvVar2;
                this.s0 = null;
                this.l0 = auvalysDatabaseA;
                this.u0 = null;
                this.j0 = j2;
                this.k0 = (byte) 2;
                if (auVarN.c(buVarA, this) == jm1Var) {
                    return jm1Var;
                }
                auvalysDatabase = auvalysDatabaseA;
                ad7VarE = ad7Var2;
                obj4 = ad7VarE.X;
                ad7Var4 = ad7VarE;
                if (obj4 == null) {
                }
                tg7Var = dj9Var;
                obj3 = ad7Var4;
                ad7Var = obj3;
                thA = ug7.a(tg7Var);
                if (thA != null) {
                }
                ivVar = (iv) this.t0;
                if (ivVar != null) {
                }
                uvVar = (uv) this.r0;
                if (!uvVar.d) {
                }
                return dj9Var2;
            default:
                dj9 dj9Var4 = dj9.a;
                im1 im1Var2 = (im1) this.l0;
                jm1 jm1Var2 = jm1.X;
                byte b2 = this.k0;
                try {
                    try {
                    } catch (Throwable th6) {
                        tg7Var3 = new tg7(th6);
                    }
                } catch (Throwable th7) {
                    tg7Var2 = new tg7(th7);
                }
                if (b2 == 0) {
                    x32.R(obj);
                    if (!this.m0) {
                        if (!this.n0) {
                            bq bqVar = (bq) this.p0;
                            String str7 = this.o0;
                            String str8 = (String) this.r0;
                            nj6 nj6Var = (nj6) this.s0;
                            String str9 = (String) this.t0;
                            zq5 zq5Var = (zq5) this.v0;
                            zg5 zg5Var = zg5.a;
                            fv fvVar = nj6Var.c;
                            String str10 = fvVar != null ? fvVar.a : null;
                            List list = (List) zq5Var.getValue();
                            this.l0 = null;
                            this.k0 = (byte) 4;
                            break;
                        } else {
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            vm6 vm6VarX = ((bq) this.p0).a().x();
                            String str11 = this.o0;
                            String str12 = (String) this.r0;
                            fv fvVar2 = ((nj6) this.s0).c;
                            wm6 wm6Var = new wm6(str11, str12, fvVar2 != null ? fvVar2.a : null, (String) this.t0, fvVar2 != null ? fvVar2.b : null, new Long(jCurrentTimeMillis2), jCurrentTimeMillis2, null, 128);
                            this.l0 = im1Var2;
                            this.j0 = jCurrentTimeMillis2;
                            this.k0 = (byte) 2;
                            Object objV2 = sd0.V(this, new z66(vm6VarX, wm6Var, (byte) 12), vm6VarX.a, false, true);
                            if (objV2 != jm1Var2) {
                                objV2 = dj9Var4;
                            }
                            if (objV2 != jm1Var2) {
                                j3 = jCurrentTimeMillis2;
                                String str13 = this.o0;
                                v2aVar2 = sd0.s;
                                if (v2aVar2 != null) {
                                    v2aVar2 = null;
                                    if (v2aVar2 != null) {
                                    }
                                    if (v2aVar2 != null) {
                                    }
                                    Context context = (Context) this.u0;
                                    if (ug7.a(tg7Var3) != null) {
                                    }
                                }
                            }
                        }
                    } else {
                        il6 il6Var = il6.a;
                        bq bqVar2 = (bq) this.p0;
                        fk6 fk6Var = (fk6) this.q0;
                        fk6Var.getClass();
                        String str14 = fk6Var.a;
                        this.l0 = null;
                        this.k0 = (byte) 1;
                        break;
                    }
                    return jm1Var2;
                }
                if (b2 == 1) {
                    x32.R(obj);
                } else if (b2 == 2) {
                    j3 = this.j0;
                    x32.R(obj);
                    String str132 = this.o0;
                    v2aVar2 = sd0.s;
                    if (v2aVar2 != null || !v2aVar2.d()) {
                        v2aVar2 = null;
                    }
                    if (v2aVar2 != null) {
                        v2aVar2 = null;
                    }
                    if (v2aVar2 != null) {
                        this.l0 = null;
                        this.j0 = j3;
                        this.k0 = (byte) 3;
                        break;
                    }
                    Context context2 = (Context) this.u0;
                    if (ug7.a(tg7Var3) != null) {
                    }
                } else if (b2 == 3) {
                    x32.R(obj);
                    tg7Var3 = dj9Var4;
                    Context context22 = (Context) this.u0;
                    if (ug7.a(tg7Var3) != null) {
                        Handler handler = io5.a;
                        io5.a(context22, R.string.menus_msg_account_failed, new Object[0], false);
                    }
                } else {
                    if (b2 != 4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    tg7Var2 = dj9Var4;
                    Context context3 = (Context) this.u0;
                    if (ug7.a(tg7Var2) != null) {
                        Handler handler2 = io5.a;
                        io5.a(context3, R.string.menus_msg_account_failed, new Object[0], false);
                    }
                }
                return dj9Var4;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv(iv ivVar, uv uvVar, String str, boolean z, ek1 ek1Var) {
        super(2, ek1Var);
        this.t0 = ivVar;
        this.r0 = uvVar;
        this.o0 = str;
        this.n0 = z;
    }
}
