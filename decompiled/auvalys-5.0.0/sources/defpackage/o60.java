package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o60 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ um k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o60(um umVar, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = umVar;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Throwable {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ((o60) o(ek1Var, im1Var)).q(dj9Var);
                break;
        }
        return ((o60) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        um umVar = this.k0;
        switch (b) {
            case 0:
                return new o60(umVar, ek1Var, (byte) 0);
            case 1:
                return new o60(umVar, ek1Var, (byte) 1);
            case 2:
                return new o60(umVar, ek1Var, (byte) 2);
            case 3:
                return new o60(umVar, ek1Var, (byte) 3);
            case 4:
                return new o60(umVar, ek1Var, (byte) 4);
            case 5:
                return new o60(umVar, ek1Var, (byte) 5);
            case 6:
                return new o60(umVar, ek1Var, (byte) 6);
            case 7:
                return new o60(umVar, ek1Var, (byte) 7);
            case 8:
                return new o60(umVar, ek1Var, (byte) 8);
            case 9:
                return new o60(umVar, ek1Var, (byte) 9);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new o60(umVar, ek1Var, (byte) 10);
            case DictionaryEntry.READING /* 11 */:
                return new o60(umVar, ek1Var, (byte) 11);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new o60(umVar, ek1Var, (byte) 12);
            case 13:
                return new o60(umVar, ek1Var, (byte) 13);
            case 14:
                return new o60(umVar, ek1Var, (byte) 14);
            case 15:
                return new o60(umVar, ek1Var, (byte) 15);
            case 16:
                return new o60(umVar, ek1Var, (byte) 16);
            case 17:
                return new o60(umVar, ek1Var, (byte) 17);
            case 18:
                return new o60(umVar, ek1Var, (byte) 18);
            case 19:
                return new o60(umVar, ek1Var, (byte) 19);
            case 20:
                return new o60(umVar, ek1Var, (byte) 20);
            case 21:
                return new o60(umVar, ek1Var, (byte) 21);
            case 22:
                return new o60(umVar, ek1Var, (byte) 22);
            case 23:
                return new o60(umVar, ek1Var, (byte) 23);
            case 24:
                return new o60(umVar, ek1Var, (byte) 24);
            case 25:
                return new o60(umVar, ek1Var, (byte) 25);
            case 26:
                return new o60(umVar, ek1Var, (byte) 26);
            case 27:
                return new o60(umVar, ek1Var, (byte) 27);
            case 28:
                return new o60(umVar, ek1Var, (byte) 28);
            default:
                return new o60(umVar, ek1Var, (byte) 29);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws Throwable {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (z) {
                    if (z) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Float f = new Float(1.0f);
                zg9 zg9VarH0 = rw.h0(200, 0, null, 6);
                this.j0 = true;
                return um.b(this.k0, f, zg9VarH0, null, null, this, 12) == jm1Var ? jm1Var : dj9Var;
            case 1:
                boolean z2 = this.j0;
                if (z2) {
                    if (z2) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Float f2 = new Float(1.0f);
                zg9 zg9VarH02 = rw.h0(180, 0, null, 6);
                this.j0 = true;
                return um.b(this.k0, f2, zg9VarH02, null, null, this, 12) == jm1Var ? jm1Var : dj9Var;
            case 2:
                boolean z3 = this.j0;
                if (z3) {
                    if (z3) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Float f3 = new Float(0.0f);
                zg9 zg9VarH03 = rw.h0(300, 0, null, 6);
                this.j0 = true;
                return um.b(this.k0, f3, zg9VarH03, null, null, this, 12) == jm1Var ? jm1Var : dj9Var;
            case 3:
                boolean z4 = this.j0;
                if (z4) {
                    if (z4) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Float f4 = new Float(0.0f);
                zg9 zg9VarH04 = rw.h0(300, 0, null, 6);
                this.j0 = true;
                return um.b(this.k0, f4, zg9VarH04, null, null, this, 12) == jm1Var ? jm1Var : dj9Var;
            case 4:
                boolean z5 = this.j0;
                if (z5) {
                    if (z5) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Float f5 = new Float(1.0f);
                zg9 zg9VarH05 = rw.h0(140, 0, null, 6);
                this.j0 = true;
                return um.b(this.k0, f5, zg9VarH05, null, null, this, 12) == jm1Var ? jm1Var : dj9Var;
            case 5:
                boolean z6 = this.j0;
                if (z6) {
                    if (z6) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Float f6 = new Float(1.0f);
                zg9 zg9VarH06 = rw.h0(200, 0, null, 6);
                this.j0 = true;
                return um.b(this.k0, f6, zg9VarH06, null, null, this, 12) == jm1Var ? jm1Var : dj9Var;
            case 6:
                boolean z7 = this.j0;
                if (z7) {
                    if (z7) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Float f7 = new Float(0.0f);
                zg9 zg9VarH07 = rw.h0(220, 0, null, 6);
                this.j0 = true;
                return um.b(this.k0, f7, zg9VarH07, null, null, this, 12) == jm1Var ? jm1Var : dj9Var;
            case 7:
                boolean z8 = this.j0;
                if (z8) {
                    if (z8) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Float f8 = new Float(1.0f);
                e86 e86Var = po6.a;
                zg9 zg9VarH08 = rw.h0(140, 0, null, 6);
                this.j0 = true;
                return um.b(this.k0, f8, zg9VarH08, null, null, this, 12) == jm1Var ? jm1Var : dj9Var;
            case 8:
                boolean z9 = this.j0;
                if (z9) {
                    if (z9) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Float f9 = new Float(1.0f);
                zg9 zg9VarH09 = rw.h0(110, 0, null, 6);
                this.j0 = true;
                return um.b(this.k0, f9, zg9VarH09, null, null, this, 12) == jm1Var ? jm1Var : dj9Var;
            case 9:
                boolean z10 = this.j0;
                if (z10) {
                    if (z10) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Float f10 = new Float(0.85f);
                zg9 zg9VarH010 = rw.h0(150, 0, null, 6);
                this.j0 = true;
                return um.b(this.k0, f10, zg9VarH010, null, null, this, 12) == jm1Var ? jm1Var : dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                boolean z11 = this.j0;
                if (z11) {
                    if (z11) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Float f11 = new Float(1.0f);
                zg9 zg9VarH011 = rw.h0(40, 0, null, 6);
                this.j0 = true;
                return um.b(this.k0, f11, zg9VarH011, null, null, this, 12) == jm1Var ? jm1Var : dj9Var;
            case DictionaryEntry.READING /* 11 */:
                boolean z12 = this.j0;
                if (z12) {
                    if (z12) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Float f12 = new Float(0.0f);
                zg9 zg9VarH012 = rw.h0(200, 0, null, 6);
                this.j0 = true;
                return um.b(this.k0, f12, zg9VarH012, null, null, this, 12) == jm1Var ? jm1Var : dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                boolean z13 = this.j0;
                if (z13) {
                    if (z13) {
                        throw wl1.d(obj);
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                f28 f28Var = zp4.e;
                bj bjVar = new bj((Object) this.k0, (byte) 9);
                this.j0 = true;
                f28Var.a(bjVar, this);
                return jm1Var;
            case 13:
                boolean z14 = this.j0;
                if (z14) {
                    if (z14) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Float f13 = new Float(1.0f);
                e86 e86Var2 = po6.a;
                zg9 zg9VarH013 = rw.h0(140, 0, null, 6);
                this.j0 = true;
                return um.b(this.k0, f13, zg9VarH013, null, null, this, 12) == jm1Var ? jm1Var : dj9Var;
            case 14:
                boolean z15 = this.j0;
                if (z15) {
                    if (z15) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Float f14 = new Float(0.0f);
                li8 li8VarF0 = rw.f0(0.0f, 500.0f, null, 5);
                this.j0 = true;
                return um.b(this.k0, f14, li8VarF0, null, null, this, 12) == jm1Var ? jm1Var : dj9Var;
            case 15:
                boolean z16 = this.j0;
                if (!z16) {
                    x32.R(obj);
                    Float f15 = new Float(0.0f);
                    this.j0 = true;
                    return um.b(this.k0, f15, null, null, null, this, 14) == jm1Var ? jm1Var : dj9Var;
                }
                if (z16) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 16:
                boolean z17 = this.j0;
                if (z17) {
                    if (z17) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Float f16 = new Float(0.985f);
                zg9 zg9VarH014 = rw.h0(120, 0, null, 6);
                this.j0 = true;
                return um.b(this.k0, f16, zg9VarH014, null, null, this, 12) == jm1Var ? jm1Var : dj9Var;
            case 17:
                boolean z18 = this.j0;
                if (z18) {
                    if (z18) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Float f17 = new Float(1.0f);
                zg9 zg9VarH015 = rw.h0(120, 0, null, 6);
                this.j0 = true;
                return um.b(this.k0, f17, zg9VarH015, null, null, this, 12) == jm1Var ? jm1Var : dj9Var;
            case 18:
                boolean z19 = this.j0;
                if (z19) {
                    if (z19) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Float f18 = new Float(0.0f);
                li8 li8VarF02 = rw.f0(1.0f, 200.0f, null, 4);
                this.j0 = true;
                return um.b(this.k0, f18, li8VarF02, null, null, this, 12) == jm1Var ? jm1Var : dj9Var;
            case 19:
                boolean z20 = this.j0;
                if (z20) {
                    if (z20) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Float f19 = new Float(0.78f);
                li8 li8VarF03 = rw.f0(0.62f, 1100.0f, null, 4);
                this.j0 = true;
                return um.b(this.k0, f19, li8VarF03, null, null, this, 12) == jm1Var ? jm1Var : dj9Var;
            case 20:
                boolean z21 = this.j0;
                if (z21) {
                    if (z21) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Float f20 = new Float(1.0f);
                li8 li8VarF04 = rw.f0(0.32f, 380.0f, null, 4);
                this.j0 = true;
                return um.b(this.k0, f20, li8VarF04, null, null, this, 12) == jm1Var ? jm1Var : dj9Var;
            case 21:
                boolean z22 = this.j0;
                if (z22) {
                    if (z22) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Float f21 = new Float(1.0f);
                li8 li8VarF05 = rw.f0(0.5f, 700.0f, null, 4);
                this.j0 = true;
                return um.b(this.k0, f21, li8VarF05, null, null, this, 12) == jm1Var ? jm1Var : dj9Var;
            case 22:
                boolean z23 = this.j0;
                if (z23) {
                    if (z23) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Float f22 = new Float(0.0f);
                li8 li8VarF06 = rw.f0(0.55f, 520.0f, null, 4);
                this.j0 = true;
                return um.b(this.k0, f22, li8VarF06, null, null, this, 12) == jm1Var ? jm1Var : dj9Var;
            case 23:
                boolean z24 = this.j0;
                if (z24) {
                    if (z24) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Float f23 = new Float(0.0f);
                li8 li8VarF07 = rw.f0(0.5f, 500.0f, null, 4);
                this.j0 = true;
                return um.b(this.k0, f23, li8VarF07, null, null, this, 12) == jm1Var ? jm1Var : dj9Var;
            case 24:
                boolean z25 = this.j0;
                if (z25) {
                    if (z25) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Float f24 = new Float(0.0f);
                li8 li8VarF08 = rw.f0(0.55f, 520.0f, null, 4);
                this.j0 = true;
                return um.b(this.k0, f24, li8VarF08, null, null, this, 12) == jm1Var ? jm1Var : dj9Var;
            case 25:
                boolean z26 = this.j0;
                if (z26) {
                    if (z26) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Float f25 = new Float(0.0f);
                li8 li8Var = new li8(1.0f, 300.0f, new Float(0.5f));
                this.j0 = true;
                return um.b(this.k0, f25, li8Var, null, null, this, 12) == jm1Var ? jm1Var : dj9Var;
            case 26:
                boolean z27 = this.j0;
                if (z27) {
                    if (z27) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Float f26 = new Float(1.0f);
                zg9 zg9VarH016 = rw.h0(220, 0, null, 6);
                this.j0 = true;
                return um.b(this.k0, f26, zg9VarH016, null, null, this, 12) == jm1Var ? jm1Var : dj9Var;
            case 27:
                boolean z28 = this.j0;
                if (z28) {
                    if (z28) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Float f27 = new Float(0.0f);
                zg9 zg9VarH017 = rw.h0(220, 0, null, 6);
                this.j0 = true;
                return um.b(this.k0, f27, zg9VarH017, null, null, this, 12) == jm1Var ? jm1Var : dj9Var;
            case 28:
                boolean z29 = this.j0;
                if (z29) {
                    if (z29) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Float f28 = new Float(0.0f);
                li8 li8VarF09 = rw.f0(0.78f, 420.0f, null, 4);
                this.j0 = true;
                return um.b(this.k0, f28, li8VarF09, null, null, this, 12) == jm1Var ? jm1Var : dj9Var;
            default:
                boolean z30 = this.j0;
                if (z30) {
                    if (z30) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Float f29 = new Float(1.0f);
                zg9 zg9VarH018 = rw.h0(700, 0, ec2.a, 2);
                this.j0 = true;
                return um.b(this.k0, f29, zg9VarH018, null, null, this, 12) == jm1Var ? jm1Var : dj9Var;
        }
    }
}
