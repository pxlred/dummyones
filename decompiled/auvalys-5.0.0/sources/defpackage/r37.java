package defpackage;

import android.os.SystemClock;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r37 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public byte j0;
    public /* synthetic */ boolean k0;
    public final /* synthetic */ Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r37(um umVar, boolean z, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 0;
        this.l0 = umVar;
        this.k0 = z;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((r37) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                return ((r37) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 2:
                return ((r37) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((r37) o((ek1) obj2, bool)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.l0;
        switch (b) {
            case 0:
                return new r37((um) obj2, this.k0, ek1Var);
            case 1:
                return new r37((byte) 1, (um) obj2, ek1Var, this.k0);
            case 2:
                return new r37((byte) 2, (um) obj2, ek1Var, this.k0);
            default:
                r37 r37Var = new r37((s47) obj2, ek1Var);
                r37Var.k0 = ((Boolean) obj).booleanValue();
                return r37Var;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0060, code lost:
    
        if (defpackage.o47.r(r16) == r4) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d1, code lost:
    
        if (defpackage.um.b(r0, r1, r2, null, null, r16, 12) != r11) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e0, code lost:
    
        if (r2.g(r16, r0) == r11) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x012f, code lost:
    
        if (defpackage.um.b(r0, r1, r2, null, null, r16, 12) != r11) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0192, code lost:
    
        if (defpackage.um.b(r0, r1, r2, null, null, r16, 12) == r12) goto L92;
     */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        switch (this.i0) {
            case 0:
                boolean z = this.k0;
                jm1 jm1Var = jm1.X;
                byte b = this.j0;
                if (b == 0) {
                    x32.R(obj);
                    um umVar = (um) this.l0;
                    Float f = new Float(1.1f);
                    li8 li8VarF0 = rw.f0(z ? 0.28f : 0.36f, 420.0f, null, 4);
                    this.j0 = (byte) 1;
                    if (um.b(umVar, f, li8VarF0, null, null, this, 12) != jm1Var) {
                    }
                    break;
                } else if (b == 1) {
                    x32.R(obj);
                } else if (b != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                um umVar2 = (um) this.l0;
                Float f2 = new Float(1.0f);
                li8 li8VarF02 = rw.f0(z ? 0.28f : 0.36f, 420.0f, null, 4);
                this.j0 = (byte) 2;
                break;
            case 1:
                dj9 dj9Var = dj9.a;
                jm1 jm1Var2 = jm1.X;
                byte b2 = this.j0;
                if (b2 == 0) {
                    x32.R(obj);
                    if (this.k0) {
                        this.j0 = (byte) 1;
                        if (s38.z0(240L, this) != jm1Var2) {
                            um umVar3 = (um) this.l0;
                            Float f3 = new Float(1.0f);
                            zg9 zg9VarH0 = rw.h0(760, 0, sa7.a, 2);
                            this.j0 = (byte) 2;
                        }
                        break;
                    }
                } else if (b2 == 1) {
                    x32.R(obj);
                    um umVar32 = (um) this.l0;
                    Float f32 = new Float(1.0f);
                    zg9 zg9VarH02 = rw.h0(760, 0, sa7.a, 2);
                    this.j0 = (byte) 2;
                    break;
                } else if (b2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
            case 2:
                jm1 jm1Var3 = jm1.X;
                byte b3 = this.j0;
                if (b3 == 0) {
                    x32.R(obj);
                    boolean z2 = this.k0;
                    um umVar4 = (um) this.l0;
                    if (!z2) {
                        Float f4 = new Float(0.0f);
                        this.j0 = (byte) 3;
                        break;
                    } else {
                        Float f5 = new Float(0.3f);
                        this.j0 = (byte) 1;
                        if (umVar4.g(this, f5) != jm1Var3) {
                            um umVar5 = (um) this.l0;
                            Float f6 = new Float(1.0f);
                            li8 li8VarF03 = rw.f0(0.45f, 600.0f, null, 4);
                            this.j0 = (byte) 2;
                        }
                    }
                    break;
                } else if (b3 == 1) {
                    x32.R(obj);
                    um umVar52 = (um) this.l0;
                    Float f62 = new Float(1.0f);
                    li8 li8VarF032 = rw.f0(0.45f, 600.0f, null, 4);
                    this.j0 = (byte) 2;
                    break;
                } else if (b3 != 2 && b3 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
            default:
                boolean z3 = this.k0;
                jm1 jm1Var4 = jm1.X;
                byte b4 = this.j0;
                if (b4 == 0) {
                    x32.R(obj);
                    if (z3 && !((s47) this.l0).b()) {
                        this.k0 = z3;
                        this.j0 = (byte) 1;
                        if (s38.z0(700L, this) != jm1Var4) {
                        }
                        break;
                    }
                } else if (b4 != 1 && b4 != 2) {
                    if (b4 != 3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        x32.R(obj);
                        ((s47) this.l0).f.setValue(Boolean.TRUE);
                        break;
                    }
                } else {
                    x32.R(obj);
                }
                while (true) {
                    if (!u02.z0 && SystemClock.uptimeMillis() - u02.y0 >= 400) {
                        this.k0 = z3;
                        this.j0 = (byte) 3;
                        break;
                    } else {
                        this.k0 = z3;
                        this.j0 = (byte) 2;
                        if (s38.z0(100L, this) == jm1Var4) {
                        }
                    }
                }
                break;
        }
        return dj9.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r37(byte b, um umVar, ek1 ek1Var, boolean z) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = z;
        this.l0 = umVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r37(s47 s47Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 3;
        this.l0 = s47Var;
    }
}
