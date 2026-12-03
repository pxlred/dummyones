package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fo {
    public final hq2 a;
    public fk7 b;
    public fk7 c;
    public final um d = rr5.a(1.0f);
    public float e = -1.0f;
    public fk7 f;

    public fo(fk7 fk7Var, hq2 hq2Var) {
        this.a = hq2Var;
        this.b = fk7Var;
        this.c = fk7Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b2, code lost:
    
        if (r15 != r10) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0126, code lost:
    
        if (r15 != r10) goto L65;
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fk7 fk7Var, fk1 fk1Var) {
        eo eoVar;
        Object obj;
        fk7 fk7Var2;
        float f;
        if (fk1Var instanceof eo) {
            eoVar = (eo) fk1Var;
            int i = eoVar.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                eoVar.k0 = i - Integer.MIN_VALUE;
            } else {
                eoVar = new eo(this, fk1Var);
            }
        }
        eo eoVar2 = eoVar;
        Object objB = eoVar2.i0;
        int i2 = eoVar2.k0;
        dj9 dj9Var = dj9.a;
        um umVar = this.d;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objB);
            if (tt3.o0(this.c, fk7Var)) {
                return dj9Var;
            }
            if (tt3.o0(fk7Var, this.b)) {
                this.b = this.c;
                this.c = fk7Var;
                this.f = null;
                float fFloatValue = ((Number) umVar.e()).floatValue();
                float fFloatValue2 = ((Number) mj7.n.b.b(umVar.d.Z)).floatValue();
                Float f2 = new Float(1.0f - fFloatValue);
                eoVar2.h0 = fFloatValue2;
                eoVar2.k0 = 1;
                if (umVar.g(eoVar2, f2) != jm1Var) {
                    f = fFloatValue2;
                    Float f3 = new Float(1.0f);
                    Float f4 = new Float(-f);
                    eoVar2.k0 = 2;
                    objB = um.b(umVar, f3, this.a, f4, null, eoVar2, 8);
                }
            } else {
                float fFloatValue3 = ((Number) umVar.e()).floatValue();
                fk7 fk7Var3 = this.b;
                fk7 fk7Var4 = this.c;
                if (fFloatValue3 == 1.0f) {
                    fk7Var2 = fk7Var4;
                } else {
                    fk7Var2 = fk7Var3;
                    if (fFloatValue3 != 0.0f) {
                        if (tt3.o0(fk7Var3, fk7Var4)) {
                            obj = fk7Var3;
                            if (fFloatValue3 >= 0.5f) {
                                obj = fk7Var4;
                            }
                            obj.getClass();
                            fk7Var2 = (fk7) obj;
                        } else {
                            Object objC = fk7Var3 != null ? fk7Var3.c(fFloatValue3, fk7Var4) : null;
                            if (objC == null && fk7Var4 != null) {
                                objC = fk7Var4.c(1.0f - fFloatValue3, fk7Var3);
                            }
                            if (objC == null) {
                                obj = fk7Var3;
                                if (fFloatValue3 >= 0.5f) {
                                }
                            } else {
                                obj = objC;
                            }
                            obj.getClass();
                            fk7Var2 = (fk7) obj;
                        }
                    }
                }
                this.b = fk7Var2;
                this.c = fk7Var;
                this.f = null;
                Float f5 = new Float(0.0f);
                eoVar2.k0 = 3;
                if (umVar.g(eoVar2, f5) != jm1Var) {
                    Float f6 = new Float(1.0f);
                    eoVar2.k0 = 4;
                    objB = um.b(umVar, f6, this.a, null, null, eoVar2, 12);
                }
            }
            return jm1Var;
        }
        if (i2 == 1) {
            f = eoVar2.h0;
            x32.R(objB);
            Float f32 = new Float(1.0f);
            Float f42 = new Float(-f);
            eoVar2.k0 = 2;
            objB = um.b(umVar, f32, this.a, f42, null, eoVar2, 8);
        } else {
            if (i2 == 2) {
                x32.R(objB);
                return dj9Var;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(objB);
                return dj9Var;
            }
            x32.R(objB);
            Float f62 = new Float(1.0f);
            eoVar2.k0 = 4;
            objB = um.b(umVar, f62, this.a, null, null, eoVar2, 12);
        }
    }
}
