package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.feature.recognition.RecognitionActivity;
import com.auvalys.music.feature.recognition.RecognitionService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c07 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ Object k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c07(boolean z, f13 f13Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 8;
        this.j0 = z;
        this.k0 = f13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Throwable {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((c07) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                return ((c07) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 2:
                return ((c07) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                return ((c07) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 4:
                return ((c07) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 5:
                long j = ((dy5) obj).a;
                return new c07(this.k0, (ek1) obj2, (byte) 5).q(dj9Var);
            case 6:
                return ((c07) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 7:
                return ((c07) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 8:
                ((c07) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return dj9Var;
            case 9:
                return ((c07) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return ((c07) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.READING /* 11 */:
                return ((c07) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return ((c07) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 13:
                ((c07) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return jm1.X;
            case 14:
                return ((c07) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 15:
                return ((c07) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((c07) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.k0;
        switch (b) {
            case 0:
                return new c07(obj2, ek1Var, (byte) 0);
            case 1:
                return new c07(obj2, ek1Var, (byte) 1);
            case 2:
                return new c07(obj2, ek1Var, (byte) 2);
            case 3:
                return new c07(obj2, ek1Var, (byte) 3);
            case 4:
                return new c07(obj2, ek1Var, (byte) 4);
            case 5:
                return new c07(obj2, ek1Var, (byte) 5);
            case 6:
                return new c07(obj2, ek1Var, (byte) 6);
            case 7:
                return new c07(obj2, ek1Var, (byte) 7);
            case 8:
                return new c07(this.j0, (f13) obj2, ek1Var);
            case 9:
                return new c07(obj2, ek1Var, (byte) 9);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new c07(obj2, ek1Var, (byte) 10);
            case DictionaryEntry.READING /* 11 */:
                return new c07(obj2, ek1Var, (byte) 11);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new c07(obj2, ek1Var, (byte) 12);
            case 13:
                return new c07(obj2, ek1Var, (byte) 13);
            case 14:
                return new c07(obj2, ek1Var, (byte) 14);
            case 15:
                return new c07(obj2, ek1Var, (byte) 15);
            default:
                return new c07(obj2, ek1Var, (byte) 16);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [ek1] */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    @Override // defpackage.t90
    public final Object q(Object obj) throws Throwable {
        e31 e31Var;
        dj9 dj9Var;
        byte b = 10;
        cp cpVar = 0;
        cpVar = 0;
        switch (this.i0) {
            case 0:
                jm1 jm1Var = jm1.X;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    w30 w30Var = (w30) this.k0;
                    this.j0 = true;
                    cj cjVar = new cj((Object) w30Var, (ek1) cpVar, (byte) 18);
                    sr8 sr8Var = new sr8(this, z());
                    if (ur8.h(sr8Var, true, sr8Var, cjVar) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 1:
                jm1 jm1Var2 = jm1.X;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    this.j0 = true;
                    if (s38.z0(600L, this) == jm1Var2) {
                        return jm1Var2;
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                ((RecognitionActivity) this.k0).finish();
                return dj9.a;
            case 2:
                RecognitionService recognitionService = (RecognitionService) this.k0;
                jm1 jm1Var3 = jm1.X;
                boolean z3 = this.j0;
                if (z3) {
                    if (z3) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                s57 s57Var = s57.Z;
                bq bqVarD = y76.D(recognitionService);
                vy5 vy5Var = new vy5(recognitionService, (byte) 15);
                this.j0 = true;
                Object objB = s57Var.B(recognitionService, bqVarD, new n07((byte) 29), vy5Var, this);
                return objB == jm1Var3 ? jm1Var3 : objB;
            case 3:
                jm1 jm1Var4 = jm1.X;
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    um umVar = ((rk) this.k0).z0;
                    Float f = new Float(0.0f);
                    this.j0 = true;
                    if (umVar.g(this, f) == jm1Var4) {
                        return jm1Var4;
                    }
                } else {
                    if (!z4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 4:
                jm1 jm1Var5 = jm1.X;
                boolean z5 = this.j0;
                if (z5) {
                    if (z5) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                p41 p41Var = new p41((y67) ((qc6) this.k0).a.e.Z, (byte) 2);
                this.j0 = true;
                Object objU = y12.U(p41Var, this);
                return objU == jm1Var5 ? jm1Var5 : objU;
            case 5:
                dj9 dj9Var2 = dj9.a;
                pv7 pv7Var = (pv7) this.k0;
                jm1 jm1Var6 = jm1.X;
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    g76 g76VarE = pv7Var.e();
                    if (g76VarE != null) {
                        cp cpVar2 = (cp) g76VarE.X;
                        long j = ((q79) g76VarE.Y).a;
                        qe6 qe6Var = pv7Var.y0;
                        if (qe6Var != null) {
                            this.j0 = true;
                            Object objD = ((ue6) qe6Var).d(cpVar2, j, this);
                            if (objD != jm1Var6) {
                                objD = dj9Var2;
                            }
                            if (objD == jm1Var6) {
                                return jm1Var6;
                            }
                        }
                    }
                } else {
                    if (!z6) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9Var2;
            case 6:
                sm8 sm8Var = (sm8) this.k0;
                jm1 jm1Var7 = jm1.X;
                boolean z7 = this.j0;
                if (!z7) {
                    x32.R(obj);
                    this.j0 = true;
                    if (s38.z0(400L, this) == jm1Var7) {
                        return jm1Var7;
                    }
                } else {
                    if (!z7) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                if (((Float) sm8Var.f.getValue()) == null) {
                    sm8Var.d(new Float(0.0f));
                }
                return dj9.a;
            case 7:
                jm1 jm1Var8 = jm1.X;
                boolean z8 = this.j0;
                if (z8) {
                    if (z8) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                qz1 qz1Var = ((no8) this.k0).a;
                this.j0 = true;
                Object objG = qz1Var.g(this);
                return objG == jm1Var8 ? jm1Var8 : objG;
            case 8:
                x32.R(obj);
                if (this.j0) {
                    ((f13) this.k0).a();
                }
                return dj9.a;
            case 9:
                dj9 dj9Var3 = dj9.a;
                jm1 jm1Var9 = jm1.X;
                boolean z9 = this.j0;
                if (!z9) {
                    x32.R(obj);
                    qq1 qq1Var = (qq1) this.k0;
                    this.j0 = true;
                    qq1Var.getClass();
                    Object objG2 = r55.G(new c7(qq1Var, cpVar, (byte) 12), this);
                    if (objG2 != jm1Var9) {
                        objG2 = dj9Var3;
                    }
                    if (objG2 == jm1Var9) {
                        return jm1Var9;
                    }
                } else {
                    if (!z9) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9Var3;
            case DictionaryEntry.BASE_FORM /* 10 */:
                b69 b69Var = (b69) this.k0;
                dj9 dj9Var4 = dj9.a;
                jm1 jm1Var10 = jm1.X;
                boolean z10 = this.j0;
                if (!z10) {
                    x32.R(obj);
                    if (!q79.c(b69Var.l().b) && b69Var.h()) {
                        cp cpVarF = jp8.f(b69Var.l());
                        cp cpVarH = jp8.h(b69Var.l(), b69Var.l().a.Y.length());
                        cp cpVarG = jp8.g(b69Var.l(), b69Var.l().a.Y.length());
                        ap apVar = new ap(cpVarH);
                        apVar.a(cpVarG);
                        cp cpVarH2 = apVar.h();
                        int iF = q79.f(b69Var.l().b);
                        b69Var.c.b(b69.b(cpVarH2, or8.a(iF, iF)));
                        b69Var.r(o83.X);
                        b69Var.a.e = true;
                        cpVar = cpVarF;
                    }
                    if (cpVar != 0 && (e31Var = b69Var.g) != null) {
                        x21 x21VarI0 = y06.i0(cpVar);
                        this.j0 = true;
                        ((bg) e31Var).a(x21VarI0);
                        if (dj9Var4 == jm1Var10) {
                            return jm1Var10;
                        }
                    }
                } else {
                    if (!z10) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9Var4;
            case DictionaryEntry.READING /* 11 */:
                dj9 dj9Var5 = dj9.a;
                jm1 jm1Var11 = jm1.X;
                boolean z11 = this.j0;
                if (z11) {
                    if (z11) {
                        x32.R(obj);
                        return dj9Var5;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                sj4 sj4Var = (sj4) this.k0;
                this.j0 = true;
                sj4Var.getClass();
                sj4Var.a.a.a(new dk0(new lq5(), sj4Var, b), this);
                return jm1Var11;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                jm1 jm1Var12 = jm1.X;
                boolean z12 = this.j0;
                if (!z12) {
                    x32.R(obj);
                    ao aoVar = (ao) this.k0;
                    this.j0 = true;
                    if (aoVar.m(this) == jm1Var12) {
                        return jm1Var12;
                    }
                } else {
                    if (!z12) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 13:
                jm1 jm1Var13 = jm1.X;
                boolean z13 = this.j0;
                try {
                    if (!z13) {
                        x32.R(obj);
                        this.j0 = true;
                        s38.q0(this);
                        return jm1Var13;
                    }
                    if (!z13) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    throw new id1();
                } catch (Throwable th) {
                    ((e77) this.k0).c();
                    throw th;
                }
            case 14:
                jm1 jm1Var14 = jm1.X;
                boolean z14 = this.j0;
                if (z14) {
                    if (z14) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                List list = (List) this.k0;
                ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(r55.c0(((oz1) it.next()).c()));
                }
                pk4 pk4Var = new pk4(new ArrayList(arrayList), false, a32.a());
                this.j0 = true;
                Object objN = t32.n(pk4Var, this);
                return objN == jm1Var14 ? jm1Var14 : objN;
            case 15:
                b86 b86Var = (b86) this.k0;
                jm1 jm1Var15 = jm1.X;
                boolean z15 = this.j0;
                if (!z15) {
                    x32.R(obj);
                    long j2 = b86Var.h() == 0 ? 1000L : 3000L;
                    this.j0 = true;
                    if (s38.z0(j2, this) == jm1Var15) {
                        return jm1Var15;
                    }
                } else {
                    if (!z15) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                b86Var.i(b86Var.h() + 1);
                return dj9.a;
            default:
                jm1 jm1Var16 = jm1.X;
                boolean z16 = this.j0;
                if (!z16) {
                    x32.R(obj);
                    long j3 = ((lw9) this.k0).b;
                    this.j0 = true;
                    if (s38.A0(j3, this) == jm1Var16) {
                        return jm1Var16;
                    }
                } else {
                    if (!z16) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                lw9 lw9Var = (lw9) this.k0;
                synchronized (lw9Var.d) {
                    if (lw9Var.g || lw9Var.e != 0) {
                        dj9Var = dj9.a;
                    } else {
                        lw9Var.f = null;
                        lw9Var.g = true;
                        ((lw9) this.k0).c.a();
                        dj9Var = dj9.a;
                    }
                }
                return dj9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c07(Object obj, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
    }
}
