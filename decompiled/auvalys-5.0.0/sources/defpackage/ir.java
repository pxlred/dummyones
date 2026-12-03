package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ir extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ um k0;
    public /* synthetic */ boolean l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ir(byte b, um umVar, ek1 ek1Var, boolean z) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = umVar;
        this.l0 = z;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((ir) o((ek1) obj2, bool)).q(dj9Var);
            case 1:
                return ((ir) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 2:
                return ((ir) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                return ((ir) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 4:
                return ((ir) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 5:
                return ((ir) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 6:
                return ((ir) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 7:
                return ((ir) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 8:
                return ((ir) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 9:
                return ((ir) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return ((ir) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.READING /* 11 */:
                return ((ir) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return ((ir) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((ir) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        um umVar = this.k0;
        switch (b) {
            case 0:
                ir irVar = new ir(umVar, ek1Var);
                irVar.l0 = ((Boolean) obj).booleanValue();
                return irVar;
            case 1:
                return new ir((byte) 1, umVar, ek1Var, this.l0);
            case 2:
                return new ir((byte) 2, umVar, ek1Var, this.l0);
            case 3:
                return new ir((byte) 3, umVar, ek1Var, this.l0);
            case 4:
                return new ir((byte) 4, umVar, ek1Var, this.l0);
            case 5:
                return new ir((byte) 5, umVar, ek1Var, this.l0);
            case 6:
                return new ir((byte) 6, umVar, ek1Var, this.l0);
            case 7:
                return new ir((byte) 7, umVar, ek1Var, this.l0);
            case 8:
                return new ir((byte) 8, umVar, ek1Var, this.l0);
            case 9:
                return new ir((byte) 9, umVar, ek1Var, this.l0);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new ir((byte) 10, umVar, ek1Var, this.l0);
            case DictionaryEntry.READING /* 11 */:
                return new ir((byte) 11, umVar, ek1Var, this.l0);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new ir((byte) 12, umVar, ek1Var, this.l0);
            default:
                return new ir((byte) 13, umVar, ek1Var, this.l0);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        byte b2 = 2;
        um umVar = this.k0;
        byte b3 = 0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        byte b4 = 1;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                boolean z = this.l0;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    Float f = new Float(z ? 1.0f : 0.0f);
                    li8 li8VarF0 = z ? rw.f0(0.8f, 360.0f, null, 4) : rw.f0(0.72f, 420.0f, null, 4);
                    this.l0 = z;
                    this.j0 = true;
                    if (um.b(this.k0, f, li8VarF0, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 1:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    Float f2 = new Float(1.0f);
                    li8 li8VarF02 = rw.f0(this.l0 ? 0.32f : 0.55f, 500.0f, null, 4);
                    this.j0 = true;
                    if (um.b(this.k0, f2, li8VarF02, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 2:
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    lt5 lt5Var = new lt5(b3, umVar, ek1Var, this.l0);
                    this.j0 = true;
                    if (k02.u(this, lt5Var) == jm1Var) {
                        break;
                    }
                } else if (!z4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 3:
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    lt5 lt5Var2 = new lt5(b4, umVar, ek1Var, this.l0);
                    this.j0 = true;
                    if (k02.u(this, lt5Var2) == jm1Var) {
                        break;
                    }
                } else if (!z5) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 4:
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    lt5 lt5Var3 = new lt5(b2, umVar, ek1Var, this.l0);
                    this.j0 = true;
                    if (k02.u(this, lt5Var3) == jm1Var) {
                        break;
                    }
                } else if (!z6) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 5:
                boolean z7 = this.l0;
                boolean z8 = this.j0;
                if (!z8) {
                    x32.R(obj);
                    Float f3 = new Float(z7 ? 1.0f : 0.0f);
                    zg9 zg9VarH0 = rw.h0(z7 ? 140 : 110, 0, null, 6);
                    this.j0 = true;
                    if (um.b(this.k0, f3, zg9VarH0, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z8) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 6:
                boolean z9 = this.j0;
                if (!z9) {
                    x32.R(obj);
                    Float f4 = new Float(this.l0 ? 0.3f : 0.0f);
                    zg9 zg9VarH02 = rw.h0(220, 0, null, 6);
                    this.j0 = true;
                    if (um.b(this.k0, f4, zg9VarH02, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z9) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 7:
                boolean z10 = this.j0;
                if (!z10) {
                    x32.R(obj);
                    Float f5 = new Float(1.0f);
                    zg9 zg9VarH03 = rw.h0(this.l0 ? 300 : 120, 0, ec2.a, 2);
                    this.j0 = true;
                    if (um.b(this.k0, f5, zg9VarH03, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z10) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 8:
                boolean z11 = this.j0;
                if (!z11) {
                    x32.R(obj);
                    Float f6 = new Float(this.l0 ? 1.0f : 0.0f);
                    li8 li8VarF03 = rw.f0(0.7f, 500.0f, null, 4);
                    this.j0 = true;
                    if (um.b(this.k0, f6, li8VarF03, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z11) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 9:
                boolean z12 = this.j0;
                if (!z12) {
                    x32.R(obj);
                    Float f7 = new Float(this.l0 ? 1.0f : 0.0f);
                    li8 li8VarF04 = rw.f0(0.7f, 500.0f, null, 4);
                    this.j0 = true;
                    if (um.b(this.k0, f7, li8VarF04, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z12) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                boolean z13 = this.j0;
                if (!z13) {
                    x32.R(obj);
                    Float f8 = new Float(this.l0 ? 1.0f : 0.0f);
                    li8 li8VarF05 = rw.f0(0.6f, 500.0f, null, 4);
                    this.j0 = true;
                    if (um.b(this.k0, f8, li8VarF05, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z13) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case DictionaryEntry.READING /* 11 */:
                boolean z14 = this.j0;
                if (!z14) {
                    x32.R(obj);
                    Float f9 = new Float(1.0f);
                    li8 li8VarF06 = rw.f0(this.l0 ? 0.32f : 0.55f, 500.0f, null, 4);
                    this.j0 = true;
                    if (um.b(this.k0, f9, li8VarF06, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z14) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                boolean z15 = this.j0;
                if (!z15) {
                    x32.R(obj);
                    Float f10 = new Float(1.0f);
                    li8 li8VarF07 = rw.f0(this.l0 ? 0.32f : 0.45f, 380.0f, null, 4);
                    this.j0 = true;
                    if (um.b(this.k0, f10, li8VarF07, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z15) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            default:
                boolean z16 = this.j0;
                if (!z16) {
                    x32.R(obj);
                    Float f11 = new Float(this.l0 ? 1.0f : 0.0f);
                    li8 li8VarF08 = rw.f0(0.72f, 1500.0f, null, 4);
                    this.j0 = true;
                    if (um.b(this.k0, f11, li8VarF08, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z16) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
        }
        return jm1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ir(um umVar, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 0;
        this.k0 = umVar;
    }
}
