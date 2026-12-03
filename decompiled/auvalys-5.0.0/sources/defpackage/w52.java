package defpackage;

import java.io.IOException;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w52 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ bq k0;
    public final /* synthetic */ String l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w52(bq bqVar, String str, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = bqVar;
        this.l0 = str;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((w52) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        String str = this.l0;
        bq bqVar = this.k0;
        switch (b) {
            case 0:
                return new w52(bqVar, str, ek1Var, (byte) 0);
            case 1:
                return new w52(bqVar, str, ek1Var, (byte) 1);
            case 2:
                return new w52(bqVar, str, ek1Var, (byte) 2);
            case 3:
                return new w52(bqVar, str, ek1Var, (byte) 3);
            case 4:
                return new w52(bqVar, str, ek1Var, (byte) 4);
            case 5:
                return new w52(bqVar, str, ek1Var, (byte) 5);
            case 6:
                return new w52(bqVar, str, ek1Var, (byte) 6);
            default:
                return new w52(bqVar, str, ek1Var, (byte) 7);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws IOException {
        byte b = this.i0;
        String str = this.l0;
        bq bqVar = this.k0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    l52 l52VarP = bqVar.a().p();
                    this.j0 = true;
                    Object objD = l52VarP.d(str, this);
                    if (objD == jm1Var) {
                        break;
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 1:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    vb8 vb8VarA = bqVar.a().A();
                    this.j0 = true;
                    obj = vb8VarA.c(str, this);
                    if (obj == jm1Var) {
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                xb8 xb8Var = (xb8) obj;
                if (xb8Var != null) {
                    break;
                }
                break;
            case 2:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    aj0 aj0Var = bqVar.f;
                    this.j0 = true;
                    obj = aj0Var.W(str, this);
                    if (obj == jm1Var) {
                    }
                } else if (!z3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                break;
            case 3:
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    aj0 aj0Var2 = bqVar.f;
                    this.j0 = true;
                    Object objW0 = aj0Var2.W0(str, this);
                    if (objW0 == jm1Var) {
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
            case 4:
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    aj0 aj0Var3 = bqVar.f;
                    this.j0 = true;
                    obj = aj0Var3.o1(str, mr7.SONGS, true, this);
                    if (obj == jm1Var) {
                    }
                } else if (!z5) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                ArrayList arrayList = ((ur7) obj).b;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    n81.v0(arrayList2, ((m38) obj2).b);
                }
                ArrayList arrayList3 = new ArrayList();
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    if (obj3 instanceof oc9) {
                        arrayList3.add(obj3);
                    }
                }
                break;
            case 5:
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    k35 k35VarW = k35.i.w(bqVar);
                    str.getClass();
                    a15 a15VarB = k35VarW.b();
                    a15VarB.getClass();
                    js2 js2VarU = w02.U(new kt2(t32.r(a15VarB.a, new String[]{"lyrics"}, new k52(str, (byte) 29)), k35VarW, (byte) 4), w32.a);
                    this.j0 = true;
                    Object objU = y12.U(js2VarU, this);
                    if (objU == jm1Var) {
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
            case 6:
                boolean z7 = this.j0;
                if (!z7) {
                    x32.R(obj);
                    kx2 kx2VarQ = bqVar.a().q();
                    this.j0 = true;
                    Object objA = kx2VarQ.a(str, this);
                    if (objA == jm1Var) {
                        break;
                    }
                } else if (!z7) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            default:
                boolean z8 = this.j0;
                if (!z8) {
                    x32.R(obj);
                    ap8 ap8Var = bqVar.g;
                    this.j0 = true;
                    Object objI = ap8Var.i(str, this);
                    if (objI == jm1Var) {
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
        }
        return jm1Var;
    }
}
