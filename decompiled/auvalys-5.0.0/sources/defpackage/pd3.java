package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pd3 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 2;
    public byte j0;
    public final /* synthetic */ int k0;
    public /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd3(bq bqVar, String str, ny0 ny0Var, int i, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = bqVar;
        this.l0 = str;
        this.n0 = ny0Var;
        this.k0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((pd3) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.m0;
        Object obj3 = this.n0;
        switch (b) {
            case 0:
                return new pd3((bq) obj2, (String) this.l0, (ny0) obj3, this.k0, ek1Var);
            case 1:
                return new pd3((a27) obj2, (j27) obj3, this.k0, (String) this.l0, ek1Var);
            default:
                pd3 pd3Var = new pd3(this.k0, (Context) obj3, (bq) obj2, ek1Var);
                pd3Var.l0 = obj;
                return pd3Var;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:129:0x02b1, code lost:
    
        if (defpackage.rr5.x0(r15, r7, r14) == r1) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:?, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        if (r15.s(r1, r6, r14) == r8) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007e, code lost:
    
        if (r14 == r8) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00dc, code lost:
    
        if (r15 == r6) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00f9, code lost:
    
        if (r15 == r6) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01ee  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        de3 de3Var;
        g76 g76Var;
        ArrayList arrayListC;
        int i = 0;
        Object[] objArr = 0;
        switch (this.i0) {
            case 0:
                jm1 jm1Var = jm1.X;
                byte b = this.j0;
                try {
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    fo0.B("home: ", e2.getClass().getSimpleName(), ": ", e2.getMessage(), "Auvalys");
                    de3Var = null;
                }
                if (b == 0) {
                    x32.R(obj);
                    bq bqVar = (bq) this.m0;
                    String str = (String) this.l0;
                    aj0 aj0Var = bqVar.f;
                    this.j0 = (byte) 1;
                    obj = aj0Var.E0(str, this);
                    if (obj == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (b != 1) {
                        if (b == 2) {
                            x32.R(obj);
                            return dj9.a;
                        }
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                de3Var = (de3) obj;
                px1 px1Var = w32.a;
                q83 q83Var = q55.a;
                bs bsVar = new bs(de3Var, (ny0) this.n0, this.k0, (bq) this.m0, (ek1) null);
                this.j0 = (byte) 2;
                break;
            case 1:
                dj9 dj9Var = dj9.a;
                jm1 jm1Var2 = jm1.X;
                byte b2 = this.j0;
                ek1 ek1Var = null;
                if (b2 == 0) {
                    x32.R(obj);
                    a27 a27Var = (a27) this.m0;
                    if (a27Var instanceof z17) {
                        j27 j27Var = (j27) this.n0;
                        cm2 cm2Var = new cm2(j27Var, (String) this.l0, a27Var, ek1Var, (byte) 4);
                        this.j0 = (byte) 1;
                        obj = j27Var.b(cm2Var, this);
                        break;
                    } else {
                        if (!(a27Var instanceof y17)) {
                            k91.d();
                            return null;
                        }
                        j27 j27Var2 = (j27) this.n0;
                        d27 d27Var = new d27(j27Var2, (String) this.l0, ek1Var, objArr == true ? 1 : 0);
                        this.j0 = (byte) 2;
                        obj = j27Var2.b(d27Var, this);
                        break;
                    }
                    return jm1Var2;
                }
                if (b2 == 1) {
                    x32.R(obj);
                    g76Var = (g76) obj;
                } else {
                    if (b2 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    g76Var = (g76) obj;
                }
                a27 a27Var2 = (a27) this.m0;
                a27Var2.c = false;
                int i2 = this.k0;
                j27 j27Var3 = (j27) this.n0;
                if (i2 == j27Var3.i && j27Var3.h == a27Var2) {
                    if (g76Var == null) {
                        a27Var2.a++;
                    } else {
                        a27Var2.a = 0;
                        a27Var2.b((String) g76Var.Y);
                        List list = (List) g76Var.X;
                        a27 a27Var3 = (a27) this.m0;
                        if (a27Var3 instanceof z17) {
                            arrayListC = ((j27) this.n0).v(list, false);
                            if (arrayListC.isEmpty() && ((a27) this.m0).b >= 2) {
                                HashSet hashSetM = ((j27) this.n0).m();
                                ArrayList arrayListC2 = ((j27) this.n0).c(list);
                                ArrayList arrayList = new ArrayList();
                                int size = arrayListC2.size();
                                int i3 = 0;
                                while (i3 < size) {
                                    Object obj2 = arrayListC2.get(i3);
                                    i3++;
                                    if (!hashSetM.contains(((oc9) obj2).a)) {
                                        arrayList.add(obj2);
                                    }
                                }
                                arrayListC = arrayList;
                            }
                        } else {
                            if (!(a27Var3 instanceof y17)) {
                                k91.d();
                                return null;
                            }
                            arrayListC = ((j27) this.n0).c(list);
                        }
                        boolean zIsEmpty = arrayListC.isEmpty();
                        a27 a27Var4 = (a27) this.m0;
                        if (zIsEmpty) {
                            int i4 = a27Var4.b + 1;
                            a27Var4.b = i4;
                            if (i4 < 3 && a27Var4.a() != null) {
                                j27 j27Var4 = (j27) this.n0;
                                a27 a27Var5 = (a27) this.m0;
                                String strA = a27Var5.a();
                                if (strA != null) {
                                    int i5 = j27Var4.i;
                                    a27Var5.c = true;
                                    j27Var4.j = rr5.Y(j27Var4.c, null, null, new pd3(a27Var5, j27Var4, i5, strA, (ek1) null), 3);
                                }
                            }
                        } else {
                            a27Var4.b = 0;
                            el2 el2Var = (el2) ((j27) this.n0).d.a();
                            if (((a27) this.m0) instanceof y17) {
                                el2Var.B1();
                                kr3 hr3Var = el2Var.I ? new hr3(el2Var.m0()) : jr3.a;
                                a27 a27Var6 = (a27) this.m0;
                                u02.s0 = hr3Var;
                                try {
                                    ArrayList arrayList2 = new ArrayList(j81.r0(arrayListC, 10));
                                    int size2 = arrayListC.size();
                                    while (i < size2) {
                                        Object obj3 = arrayListC.get(i);
                                        i++;
                                        arrayList2.add(n72.f0(n72.b0((oc9) obj3), "queue_origin", a27Var6 instanceof y17 ? "list" : "added"));
                                    }
                                    el2Var.u0(arrayList2);
                                    u02.s0 = null;
                                    if (hr3Var instanceof hr3) {
                                        ((j27) this.n0).k();
                                    }
                                    ((j27) this.n0).r();
                                } catch (Throwable th) {
                                    u02.s0 = null;
                                    throw th;
                                }
                            }
                        }
                    }
                }
                return dj9Var;
            default:
                dj9 dj9Var2 = dj9.a;
                bq bqVar2 = (bq) this.m0;
                Context context = (Context) this.n0;
                jm1 jm1Var3 = jm1.X;
                byte b3 = this.j0;
                try {
                    if (b3 == 0) {
                        x32.R(obj);
                        int i6 = this.k0;
                        if (i6 == R.string.downloads_clear_all) {
                            l62 l62Var = l62.a;
                            Context applicationContext = context.getApplicationContext();
                            applicationContext.getClass();
                            this.l0 = null;
                            this.j0 = (byte) 1;
                            break;
                        } else if (i6 == R.string.downloads_cache_clear) {
                            qb8 qb8Var = qb8.a;
                            Context applicationContext2 = context.getApplicationContext();
                            applicationContext2.getClass();
                            qb8Var.a(applicationContext2);
                            l52 l52VarP = bqVar2.a().p();
                            this.l0 = null;
                            this.j0 = (byte) 2;
                            Object objV = sd0.V(this, new o22((byte) 11), l52VarP.a, false, true);
                            if (objV != jm1Var3) {
                                objV = dj9Var2;
                                break;
                            } else {
                                break;
                            }
                        } else {
                            p77 p77VarA = y58.a(context);
                            s77 s77VarC = p77VarA.c();
                            if (s77VarC != null) {
                                s77VarC.a();
                            }
                            k77 k77Var = (k77) p77VarA.a.e.getValue();
                            if (k77Var != null) {
                                k77Var.a();
                            }
                        }
                    } else {
                        if (b3 != 1 && b3 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                } catch (Throwable unused) {
                }
                return dj9Var2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd3(int i, Context context, bq bqVar, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = i;
        this.n0 = context;
        this.m0 = bqVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd3(a27 a27Var, j27 j27Var, int i, String str, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = a27Var;
        this.n0 = j27Var;
        this.k0 = i;
        this.l0 = str;
    }
}
