package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q2a extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public byte j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ boolean m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2a(ek1 ek1Var, v2a v2aVar, String str, boolean z) {
        super(1, ek1Var);
        this.i0 = (byte) 2;
        this.m0 = z;
        this.l0 = v2aVar;
        this.k0 = str;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.k0;
        Object obj3 = this.l0;
        switch (b) {
            case 0:
                return new q2a(obj3, obj2, this.m0, (ek1) obj, (byte) 0).q(dj9Var);
            case 1:
                return new q2a((byte) 1, (ek1) obj, (v2a) obj3, (String) obj2, this.m0).q(dj9Var);
            case 2:
                return new q2a((ek1) obj, (v2a) obj3, (String) obj2, this.m0).q(dj9Var);
            case 3:
                return new q2a((byte) 3, (ek1) obj, (v2a) obj3, (String) obj2, this.m0).q(dj9Var);
            default:
                return new q2a(obj3, obj2, this.m0, (ek1) obj, (byte) 4).q(dj9Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x016f, code lost:
    
        if (r0 == r9) goto L84;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01ce  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object objC;
        Object objC2;
        String str;
        boolean z;
        String strConcat;
        Object objV;
        wm6 wm6Var;
        String str2;
        Object objY1;
        Object objA;
        byte b = this.i0;
        byte b2 = 8;
        boolean z2 = this.m0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.l0;
        jm1 jm1Var = jm1.X;
        byte b3 = 2;
        Object obj3 = this.k0;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                v2a v2aVar = (v2a) obj2;
                byte b4 = this.j0;
                if (b4 == 0) {
                    x32.R(obj);
                    Map map = v2a.c;
                    this.j0 = (byte) 1;
                    objC = v2aVar.c().c((String) obj3, this);
                    if (objC != jm1Var) {
                    }
                    break;
                } else if (b4 == 1) {
                    x32.R(obj);
                    objC = obj;
                } else if (b4 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                p2a p2aVar = new p2a(v2aVar, (String) obj3, this.m0, (zc8) objC, null);
                this.j0 = (byte) 2;
                if (uv8.b(p2aVar, this) != jm1Var) {
                }
                break;
            case 1:
                v2a v2aVar2 = (v2a) obj2;
                String str3 = (String) obj3;
                byte b5 = this.j0;
                if (b5 == 0) {
                    x32.R(obj);
                    if (!xk1.c(str3)) {
                        Map map2 = v2a.c;
                        f6 f6VarC = v2aVar2.c();
                        this.j0 = (byte) 1;
                        objC2 = f6VarC.c(str3, this);
                        if (objC2 != jm1Var) {
                        }
                        break;
                    }
                } else if (b5 == 1) {
                    x32.R(obj);
                    objC2 = obj;
                } else if (b5 != 2 && b5 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                zc8 zc8Var = (zc8) objC2;
                if (z2) {
                    str = zc8Var != null ? zc8Var.d : null;
                    if (str == null) {
                        m2a m2aVar = new m2a(v2aVar2, str, ek1Var, b3);
                        this.j0 = (byte) 2;
                        if (uv8.b(m2aVar, this) != jm1Var) {
                        }
                    } else if (z2) {
                        this.j0 = (byte) 3;
                        if (v2aVar2.f(str3, true, this) != jm1Var) {
                        }
                    }
                } else {
                    if (zc8Var != null) {
                        str = zc8Var.e;
                    }
                    if (str == null) {
                    }
                }
                break;
            case 2:
                String str4 = (String) obj3;
                v2a v2aVar3 = (v2a) obj2;
                byte b6 = this.j0;
                boolean z3 = this.m0;
                try {
                    if (b6 == 0) {
                        x32.R(obj);
                        z = z3;
                        r2a r2aVar = new r2a((byte) 2, null, v2aVar3, str4, z);
                        strConcat = str4;
                        this.j0 = (byte) 1;
                        if (uv8.b(r2aVar, this) != jm1Var) {
                        }
                        break;
                    } else if (b6 == 1) {
                        x32.R(obj);
                        z = z3;
                        strConcat = str4;
                    } else if (b6 == 2) {
                        x32.R(obj);
                        objV = obj;
                        wm6Var = (wm6) objV;
                        if (wm6Var == null && (str2 = wm6Var.e) != null) {
                            Map map3 = v2a.c;
                            aj0 aj0Var = v2aVar3.a.f;
                            List listY = r55.Y(str2);
                            this.j0 = (byte) 3;
                            objY1 = aj0Var.y1(listY, true, this);
                            break;
                        }
                    } else if (b6 != 3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        x32.R(obj);
                        objY1 = obj;
                        ((Boolean) objY1).getClass();
                        break;
                    }
                    if (z) {
                        Map map4 = v2a.c;
                        f6 f6VarC2 = v2aVar3.c();
                        strConcat.getClass();
                        if (!zp8.N(strConcat, "MPSP", false)) {
                            strConcat = "MPSP".concat(rp8.m0(strConcat, "VL"));
                        }
                        this.j0 = (byte) 2;
                        objV = sd0.V(this, new w5(strConcat, b2), f6VarC2.a, true, false);
                        if (objV != jm1Var) {
                            wm6Var = (wm6) objV;
                            if (wm6Var == null) {
                            }
                        }
                    }
                } catch (Throwable unused) {
                    return dj9Var;
                }
                break;
            case 3:
                v2a v2aVar4 = (v2a) obj2;
                String str5 = (String) obj3;
                byte b7 = this.j0;
                if (b7 == 0) {
                    x32.R(obj);
                    if (!zp8.N(str5, "local:", false)) {
                        this.j0 = (byte) 1;
                        Map map5 = v2a.c;
                        objA = v2aVar4.a(str5, this);
                        if (objA != jm1Var) {
                        }
                        break;
                    }
                } else if (b7 == 1) {
                    x32.R(obj);
                    objA = obj;
                } else if (b7 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                r2a r2aVar2 = new r2a((byte) 4, null, v2aVar4, (String) objA, this.m0);
                this.j0 = (byte) 2;
                if (uv8.b(r2aVar2, this) != jm1Var) {
                }
                break;
            default:
                bq bqVar = (bq) obj3;
                switch (this.j0) {
                    case 0:
                        x32.R(obj);
                        int iOrdinal = ((vu8) obj2).ordinal();
                        rw8 rw8Var = rw8.a;
                        switch (iOrdinal) {
                            case 0:
                                this.j0 = (byte) 1;
                                if (rw8Var.f(bqVar, this) != jm1Var) {
                                }
                                break;
                            case 1:
                                this.j0 = (byte) 2;
                                if (rw8Var.e(bqVar, this) != jm1Var) {
                                }
                                break;
                            case 2:
                                this.j0 = (byte) 3;
                                if (rw8Var.m(bqVar, this) != jm1Var) {
                                }
                                break;
                            case 3:
                                this.j0 = (byte) 4;
                                if (rw8Var.j(bqVar, this) != jm1Var) {
                                }
                                break;
                            case 4:
                                this.j0 = (byte) 5;
                                if (rw8Var.l(bqVar, this) != jm1Var) {
                                }
                                break;
                            case 5:
                                this.j0 = (byte) 6;
                                if (rw8Var.a(bqVar, this) != jm1Var) {
                                }
                                break;
                            case 6:
                                this.j0 = (byte) 7;
                                if (rw8Var.i(bqVar, this) != jm1Var) {
                                }
                                break;
                            case 7:
                                this.j0 = (byte) 8;
                                if (rw8Var.c(bqVar, this) != jm1Var) {
                                }
                                break;
                            case 8:
                                this.j0 = (byte) 9;
                                if (rw8Var.h(bqVar, true, z2, this) != jm1Var) {
                                }
                                break;
                            default:
                                k91.d();
                                break;
                        }
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        x32.R(obj);
                        break;
                    default:
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        break;
                }
                break;
        }
        return jm1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q2a(byte b, ek1 ek1Var, v2a v2aVar, String str, boolean z) {
        super(1, ek1Var);
        this.i0 = b;
        this.k0 = str;
        this.l0 = v2aVar;
        this.m0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q2a(Object obj, Object obj2, boolean z, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.k0 = obj2;
        this.m0 = z;
    }
}
