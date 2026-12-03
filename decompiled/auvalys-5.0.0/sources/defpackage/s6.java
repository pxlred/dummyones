package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.util.Log;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.core.db.AuvalysDatabase;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public /* synthetic */ boolean k0;
    public Object l0;
    public /* synthetic */ Object m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public s6(zt5 zt5Var, int i, zq5 zq5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 11;
        this.l0 = zt5Var;
        this.k0 = i;
        this.m0 = zq5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((s6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                return ((s6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 2:
                return ((s6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                return ((s6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 4:
                return ((s6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 5:
                return ((s6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 6:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((s6) o((ek1) obj2, bool)).q(dj9Var);
            case 7:
                return ((s6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 8:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return ((s6) o((ek1) obj2, bool2)).q(dj9Var);
            case 9:
                return ((s6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return ((s6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.READING /* 11 */:
                return ((s6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return ((s6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 13:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                return ((s6) o((ek1) obj2, bool3)).q(dj9Var);
            case 14:
                return ((s6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 15:
                return ((s6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 16:
                return ((s6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 17:
                return ((s6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 18:
                return ((s6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((s6) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new s6(this.l0, this.m0, this.k0, ek1Var, (byte) 0);
            case 1:
                s6 s6Var = new s6((bq) this.l0, ek1Var, this.k0);
                s6Var.m0 = obj;
                return s6Var;
            case 2:
                s6 s6Var2 = new s6(this.m0, this.k0, ek1Var, (byte) 2);
                s6Var2.l0 = obj;
                return s6Var2;
            case 3:
                return new s6(this.k0, this.l0, this.m0, ek1Var, (byte) 3);
            case 4:
                return new s6(this.l0, this.m0, this.k0, ek1Var, (byte) 4);
            case 5:
                s6 s6Var3 = new s6(this.k0, ek1Var);
                s6Var3.m0 = obj;
                return s6Var3;
            case 6:
                s6 s6Var4 = new s6(this.l0, this.m0, ek1Var, (byte) 6);
                s6Var4.k0 = ((Boolean) obj).booleanValue();
                return s6Var4;
            case 7:
                return new s6((xz1) this.l0, ek1Var, this.k0, (LinkedHashSet) this.m0);
            case 8:
                s6 s6Var5 = new s6((xq2) this.m0, ek1Var);
                s6Var5.k0 = ((Boolean) obj).booleanValue();
                return s6Var5;
            case 9:
                return new s6(this.l0, this.m0, this.k0, ek1Var, (byte) 9);
            case DictionaryEntry.BASE_FORM /* 10 */:
                s6 s6Var6 = new s6(this.m0, this.k0, ek1Var, (byte) 10);
                s6Var6.l0 = obj;
                return s6Var6;
            case DictionaryEntry.READING /* 11 */:
                return new s6((zt5) this.l0, this.k0 ? 1 : 0, (zq5) this.m0, ek1Var);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new s6(this.l0, this.m0, this.k0, ek1Var, (byte) 12);
            case 13:
                s6 s6Var7 = new s6(this.l0, this.m0, ek1Var, (byte) 13);
                s6Var7.k0 = ((Boolean) obj).booleanValue();
                return s6Var7;
            case 14:
                return new s6(this.l0, this.k0, this.m0, ek1Var, (byte) 14);
            case 15:
                return new s6(this.k0, this.l0, this.m0, ek1Var, (byte) 15);
            case 16:
                return new s6(this.l0, this.m0, this.k0, ek1Var, (byte) 16);
            case 17:
                return new s6(this.l0, this.k0, this.m0, ek1Var, (byte) 17);
            case 18:
                return new s6(this.m0, this.k0, ek1Var, (byte) 18);
            default:
                return new s6(this.k0, this.l0, this.m0, ek1Var, (byte) 19);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0415  */
    /* JADX WARN: Type inference failed for: r1v15, types: [tg7] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:226:0x0400 -> B:349:0x0404). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object objE;
        Object tg7Var;
        zc7 zc7Var;
        Object tg7Var2;
        zc7 zc7Var2;
        jr2 jr2Var;
        zl1 zl1Var;
        Object tg7Var3;
        Throwable thA;
        Object objI;
        eh8 eh8Var;
        byte b = 0;
        byte b2 = 1;
        ek1 ek1Var = null;
        switch (this.i0) {
            case 0:
                boolean z = this.k0;
                f13 f13Var = (f13) this.m0;
                jm1 jm1Var = jm1.X;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    u6 u6Var = u6.a;
                    Context context = ((bq) this.l0).a;
                    this.j0 = true;
                    objE = u6Var.e(context, this);
                    if (objE == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objE = obj;
                }
                if (((Boolean) objE).booleanValue()) {
                    f13Var.a();
                } else {
                    u6 u6Var2 = u6.a;
                    if (((Boolean) u6.c.getValue()).booleanValue()) {
                        u6.d = new g76(Boolean.valueOf(z), f13Var);
                    } else if (u6.b() == null) {
                        u6.d(new o6(f13Var, z));
                    }
                }
                return dj9.a;
            case 1:
                jm1 jm1Var2 = jm1.X;
                boolean z3 = this.j0;
                try {
                    if (!z3) {
                        x32.R(obj);
                        try {
                            w98 w98VarO = w98.b.o(((bq) this.l0).a);
                            synchronized (w98VarO) {
                                try {
                                    kp2.w0(w98VarO.a);
                                } catch (Throwable unused) {
                                }
                            }
                        } catch (Throwable unused2) {
                        }
                        if (!this.k0) {
                            return dj9.a;
                        }
                        AuvalysDatabase auvalysDatabaseA = ((bq) this.l0).a();
                        f9 f9Var = new f9(auvalysDatabaseA.C(), ek1Var, b);
                        this.m0 = null;
                        this.j0 = true;
                        if (mj7.T0(auvalysDatabaseA, f9Var, this) == jm1Var2) {
                            return jm1Var2;
                        }
                    } else {
                        if (!z3) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                    tg7Var = dj9.a;
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                Throwable thA2 = ug7.a(tg7Var);
                if (thA2 != null) {
                    Log.w("Auvalys", "clearing after log out failed", thA2);
                }
                return dj9.a;
            case 2:
                dj9 tg7Var4 = dj9.a;
                jm1 jm1Var3 = jm1.X;
                boolean z4 = this.j0;
                try {
                    if (!z4) {
                        x32.R(obj);
                        md mdVar = (md) this.m0;
                        boolean z5 = this.k0;
                        a76 a76VarE = mdVar.b.a().E();
                        String str = mdVar.c;
                        Long l = z5 ? new Long(System.currentTimeMillis()) : null;
                        this.l0 = null;
                        this.j0 = true;
                        Object objV = sd0.V(this, new b6(l, str, (byte) 4), a76VarE.a, false, true);
                        if (objV != jm1Var3) {
                            objV = tg7Var4;
                        }
                        if (objV == jm1Var3) {
                            return jm1Var3;
                        }
                    } else {
                        if (!z4) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                } catch (Throwable th2) {
                    tg7Var4 = new tg7(th2);
                }
                return new ug7(tg7Var4);
            case 3:
                dj9 dj9Var = dj9.a;
                jm1 jm1Var4 = jm1.X;
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    if (this.k0) {
                        ei4 ei4Var = (ei4) this.l0;
                        oh4 oh4Var = oh4.i0;
                        se seVar = new se((a86) this.m0, null);
                        this.j0 = true;
                        if (k02.R(ei4Var, oh4Var, seVar, this) == jm1Var4) {
                            return jm1Var4;
                        }
                    }
                } else {
                    if (!z6) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9Var;
            case 4:
                jm1 jm1Var5 = jm1.X;
                boolean z7 = this.j0;
                if (z7) {
                    if (z7) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                ao aoVar = (ao) this.l0;
                fc5 fc5Var = (fc5) this.m0;
                boolean z8 = this.k0;
                this.j0 = true;
                Object objE2 = aoVar.e(fc5Var, z8, this);
                return objE2 == jm1Var5 ? jm1Var5 : objE2;
            case 5:
                dj9 dj9Var2 = dj9.a;
                im1 im1Var = (im1) this.m0;
                jm1 jm1Var6 = jm1.X;
                boolean z9 = this.j0;
                if (!z9) {
                    x32.R(obj);
                    if (this.k0) {
                        zc7Var = new zc7();
                    }
                    return dj9Var2;
                }
                if (!z9) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                zc7Var = (zc7) this.l0;
                x32.R(obj);
                while (r55.X(im1Var)) {
                    x41 x41Var = new x41((Object) zc7Var, (byte) 6);
                    this.m0 = im1Var;
                    this.l0 = zc7Var;
                    this.j0 = true;
                    zl1 zl1Var2 = this.Y;
                    zl1Var2.getClass();
                    if (a52.H(zl1Var2).o0(this, x41Var) == jm1Var6) {
                        return jm1Var6;
                    }
                }
                return dj9Var2;
            case 6:
                bq1 bq1Var = bq1.X;
                dj9 dj9Var3 = dj9.a;
                dq1 dq1Var = (dq1) this.l0;
                boolean z10 = this.k0;
                jm1 jm1Var7 = jm1.X;
                boolean z11 = this.j0;
                if (!z11) {
                    x32.R(obj);
                    if (z10) {
                        if (r55.X((im1) this.m0)) {
                        }
                    } else if (dq1Var.g != bq1Var) {
                        dq1Var.b();
                    }
                    return dj9Var3;
                }
                if (!z11) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                try {
                } catch (Throwable th3) {
                    tg7Var2 = new tg7(th3);
                }
                dq1Var.e();
                tg7Var2 = dj9Var3;
                if (ug7.a(tg7Var2) != null) {
                    dq1Var.b();
                }
                if (r55.X((im1) this.m0)) {
                    long j = dq1Var.g == bq1Var ? 250L : 50L;
                    this.k0 = z10;
                    this.j0 = true;
                    if (s38.z0(j, this) == jm1Var7) {
                        return jm1Var7;
                    }
                    dq1Var.e();
                    tg7Var2 = dj9Var3;
                    if (ug7.a(tg7Var2) != null) {
                    }
                    if (r55.X((im1) this.m0)) {
                    }
                }
                return dj9Var3;
            case 7:
                jm1 jm1Var8 = jm1.X;
                boolean z12 = this.j0;
                if (z12) {
                    if (z12) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                pz1 pz1VarF = ((xz1) this.l0).j().f((LinkedHashSet) this.m0, this.k0);
                this.j0 = true;
                Object objG = ((ed1) pz1VarF).g(this);
                return objG == jm1Var8 ? jm1Var8 : objG;
            case 8:
                boolean z13 = this.k0;
                jm1 jm1Var9 = jm1.X;
                boolean z14 = this.j0;
                if (!z14) {
                    x32.R(obj);
                    if (!z13) {
                        return dj9.a;
                    }
                    zc7Var2 = new zc7();
                    zc7Var2.X = -1L;
                } else {
                    if (!z14) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zc7Var2 = (zc7) this.l0;
                    x32.R(obj);
                }
                do {
                    jr2Var = new jr2(zc7Var2, (xq2) this.m0, b2);
                    this.l0 = zc7Var2;
                    this.k0 = z13;
                    this.j0 = true;
                    zl1Var = this.Y;
                    zl1Var.getClass();
                } while (a52.H(zl1Var).o0(this, jr2Var) != jm1Var9);
                return jm1Var9;
            case 9:
                dj9 dj9Var4 = dj9.a;
                jm1 jm1Var10 = jm1.X;
                boolean z15 = this.j0;
                if (!z15) {
                    x32.R(obj);
                    k35 k35Var = (k35) this.l0;
                    String str2 = ((rc8) this.m0).a;
                    boolean z16 = this.k0;
                    this.j0 = true;
                    Object objV2 = sd0.V(this, new ib(b2, str2, z16), k35Var.b().a, false, true);
                    if (objV2 != jm1Var10) {
                        objV2 = dj9Var4;
                    }
                    if (objV2 != jm1Var10) {
                        objV2 = dj9Var4;
                    }
                    if (objV2 == jm1Var10) {
                        return jm1Var10;
                    }
                } else {
                    if (!z15) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9Var4;
            case DictionaryEntry.BASE_FORM /* 10 */:
                dj9 dj9Var5 = dj9.a;
                jm1 jm1Var11 = jm1.X;
                boolean z17 = this.j0;
                try {
                } catch (Throwable th4) {
                    tg7Var3 = new tg7(th4);
                }
                if (!z17) {
                    x32.R(obj);
                    String str3 = (String) this.m0;
                    boolean z18 = this.k0;
                    v2a v2aVar = sd0.s;
                    tg7Var3 = null;
                    ?? r8 = 0;
                    v2a v2aVar2 = (v2aVar == null || !v2aVar.d()) ? null : v2aVar;
                    if (v2aVar2 != null) {
                        this.l0 = null;
                        this.j0 = true;
                        Object objE3 = v2aVar2.e(this, new q2a((byte) 3, (ek1) (r8 == true ? 1 : 0), v2aVar2, str3, z18), dj9Var5, "subscribe");
                        if (objE3 != jm1Var11) {
                            objE3 = dj9Var5;
                        }
                        if (objE3 == jm1Var11) {
                            return jm1Var11;
                        }
                    }
                    String str4 = (String) this.m0;
                    thA = ug7.a(tg7Var3);
                    if (thA != null) {
                        wl1.A("subscribe ", str4, " on YouTube failed", "AuvalysMenus", thA);
                    }
                    return dj9Var5;
                }
                if (!z17) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                tg7Var3 = dj9Var5;
                String str42 = (String) this.m0;
                thA = ug7.a(tg7Var3);
                if (thA != null) {
                }
                return dj9Var5;
            case DictionaryEntry.READING /* 11 */:
                dj9 dj9Var6 = dj9.a;
                zt5 zt5Var = (zt5) this.l0;
                jm1 jm1Var12 = jm1.X;
                boolean z19 = this.j0;
                if (!z19) {
                    x32.R(obj);
                    m6 m6VarO = m52.O(new yq(zt5Var, (byte) 10));
                    bu5 bu5Var = new bu5(zt5Var, this.k0 ? 1 : 0, (zq5) this.m0);
                    this.j0 = true;
                    Object objA = m6VarO.a(new dk0(new yc7(), bu5Var, (byte) 3), this);
                    if (objA != jm1Var12) {
                        objA = dj9Var6;
                    }
                    if (objA == jm1Var12) {
                        return jm1Var12;
                    }
                } else {
                    if (!z19) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9Var6;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                jm1 jm1Var13 = jm1.X;
                boolean z20 = this.j0;
                if (!z20) {
                    x32.R(obj);
                    ((de6) ((z83) this.l0)).a(0);
                    um umVar = (um) this.m0;
                    Float f = new Float(1.0f);
                    e86 e86Var = po6.a;
                    li8 li8VarF0 = rw.f0(this.k0 ? 0.7f : 0.82f, 520.0f, null, 4);
                    this.j0 = true;
                    if (um.b(umVar, f, li8VarF0, null, null, this, 12) == jm1Var13) {
                        return jm1Var13;
                    }
                } else {
                    if (!z20) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 13:
                dj9 dj9Var7 = dj9.a;
                boolean[] zArr = (boolean[]) this.l0;
                boolean z21 = this.k0;
                jm1 jm1Var14 = jm1.X;
                boolean z22 = this.j0;
                if (!z22) {
                    x32.R(obj);
                    if (z21 && zArr[0]) {
                        this.k0 = z21;
                        this.j0 = true;
                        if (s38.z0(5000L, this) == jm1Var14) {
                            return jm1Var14;
                        }
                    }
                    return dj9Var7;
                }
                if (!z22) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                e86 e86Var2 = hb6.a;
                if (!hb6.a().h) {
                    zArr[0] = false;
                    b86 b86Var = (b86) this.m0;
                    b86Var.i(b86Var.h() + 1);
                }
                return dj9Var7;
            case 14:
                boolean z23 = this.k0;
                fn6 fn6Var = (fn6) this.l0;
                jm1 jm1Var15 = jm1.X;
                boolean z24 = this.j0;
                if (!z24) {
                    x32.R(obj);
                    px1 px1Var = w32.a;
                    mw1 mw1Var = mw1.Z;
                    nk6 nk6Var = new nk6(fn6Var, z23, (nj6) this.m0, null);
                    this.j0 = true;
                    if (rr5.x0(mw1Var, nk6Var, this) == jm1Var15) {
                        return jm1Var15;
                    }
                } else {
                    if (!z24) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                x32.P(fn6Var.b.a, z23 ? R.string.podcasts_saved : R.string.podcasts_removed, new Object[0]);
                return dj9.a;
            case 15:
                dj9 dj9Var8 = dj9.a;
                s47 s47Var = (s47) this.l0;
                jm1 jm1Var16 = jm1.X;
                boolean z25 = this.j0;
                if (!z25) {
                    x32.R(obj);
                    if (this.k0) {
                        js2 js2VarF = l80.F(m52.O(new gq((ej6) this.m0, (byte) 17)));
                        r37 r37Var = new r37(s47Var, null);
                        this.j0 = true;
                        if (k02.p(js2VarF, r37Var, this) == jm1Var16) {
                            return jm1Var16;
                        }
                    } else {
                        s47Var.f.setValue(Boolean.FALSE);
                    }
                } else {
                    if (!z25) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9Var8;
            case 16:
                jm1 jm1Var17 = jm1.X;
                boolean z26 = this.j0;
                if (!z26) {
                    x32.R(obj);
                    wp7 wp7Var = (wp7) this.l0;
                    ArrayList arrayList = (ArrayList) this.m0;
                    boolean z27 = !this.k0;
                    this.j0 = true;
                    if (kz7.m0(wp7Var, arrayList, z27, this) == jm1Var17) {
                        return jm1Var17;
                    }
                } else {
                    if (!z26) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 17:
                jm1 jm1Var18 = jm1.X;
                boolean z28 = this.j0;
                if (!z28) {
                    x32.R(obj);
                    um umVar2 = (um) this.l0;
                    Float f2 = new Float(this.k0 ? 1.0f : 0.8f);
                    qo qoVar = (qo) this.m0;
                    this.j0 = true;
                    if (um.b(umVar2, f2, qoVar, null, null, this, 12) == jm1Var18) {
                        return jm1Var18;
                    }
                } else {
                    if (!z28) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 18:
                jm1 jm1Var19 = jm1.X;
                boolean z29 = this.j0;
                try {
                    if (!z29) {
                        x32.R(obj);
                        eh8 eh8Var2 = (eh8) this.m0;
                        ig8 ig8Var = k.e;
                        if (ig8Var == null) {
                            throw new IllegalStateException("Spotify not started");
                        }
                        String str5 = ((eh8) this.m0).b;
                        boolean z30 = this.k0;
                        this.l0 = eh8Var2;
                        this.j0 = true;
                        objI = ig8Var.i(str5, z30, this);
                        if (objI == jm1Var19) {
                            return jm1Var19;
                        }
                        eh8Var = eh8Var2;
                    } else {
                        if (!z29) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        eh8Var = (eh8) this.l0;
                        x32.R(obj);
                        objI = obj;
                    }
                    eh8Var.c.setValue((List) objI);
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    eh8 eh8Var3 = (eh8) this.m0;
                    sh8.Z.getClass();
                    eh8Var3.d.setValue(ww6.p(e2));
                }
                return dj9.a;
            default:
                jm1 jm1Var20 = jm1.X;
                boolean z31 = this.j0;
                if (!z31) {
                    x32.R(obj);
                    if (this.k0 && !((Boolean) ((wp7) this.l0).a.e.T0(jz2.a)).booleanValue()) {
                        this.j0 = true;
                        if (s38.z0(350L, this) == jm1Var20) {
                            return jm1Var20;
                        }
                    }
                    return dj9.a;
                }
                if (!z31) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                ((zq5) this.m0).setValue(Boolean.TRUE);
                return dj9.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s6(xz1 xz1Var, ek1 ek1Var, boolean z, LinkedHashSet linkedHashSet) {
        super(2, ek1Var);
        this.i0 = (byte) 7;
        this.l0 = xz1Var;
        this.k0 = z;
        this.m0 = linkedHashSet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s6(xq2 xq2Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 8;
        this.m0 = xq2Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s6(bq bqVar, ek1 ek1Var, boolean z) {
        super(2, ek1Var);
        this.i0 = (byte) 1;
        this.k0 = z;
        this.l0 = bqVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s6(Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.m0 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s6(Object obj, Object obj2, boolean z, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.m0 = obj2;
        this.k0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s6(Object obj, boolean z, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.m0 = obj;
        this.k0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s6(Object obj, boolean z, Object obj2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.k0 = z;
        this.m0 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s6(boolean z, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 5;
        this.k0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s6(boolean z, Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = z;
        this.l0 = obj;
        this.m0 = obj2;
    }
}
