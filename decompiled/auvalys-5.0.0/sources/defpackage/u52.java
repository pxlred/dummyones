package defpackage;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u52 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ bq l0;
    public final /* synthetic */ Context m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u52(bq bqVar, Context context, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = bqVar;
        this.m0 = context;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((u52) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                return ((u52) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 2:
                return ((u52) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                return ((u52) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((u52) o((ek1) obj2, (File) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        bq bqVar = this.l0;
        Context context = this.m0;
        switch (b) {
            case 0:
                u52 u52Var = new u52(context, bqVar, ek1Var, (byte) 0);
                u52Var.k0 = obj;
                return u52Var;
            case 1:
                u52 u52Var2 = new u52(bqVar, context, ek1Var, (byte) 1);
                u52Var2.k0 = obj;
                return u52Var2;
            case 2:
                u52 u52Var3 = new u52(bqVar, context, ek1Var, (byte) 2);
                u52Var3.k0 = obj;
                return u52Var3;
            case 3:
                u52 u52Var4 = new u52(context, bqVar, ek1Var, (byte) 3);
                u52Var4.k0 = obj;
                return u52Var4;
            default:
                u52 u52Var5 = new u52(context, bqVar, ek1Var, (byte) 4);
                u52Var5.k0 = obj;
                return u52Var5;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object tg7Var;
        Object tg7Var2;
        byte b = this.i0;
        bq bqVar = this.l0;
        Context context = this.m0;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        byte b2 = 1;
        switch (b) {
            case 0:
                boolean z = this.j0;
                try {
                    if (!z) {
                        x32.R(obj);
                        l52 l52VarP = bqVar.a().p();
                        this.k0 = null;
                        this.j0 = true;
                        obj = sd0.V(this, new o22((byte) 12), l52VarP.a, true, false);
                        if (obj == jm1Var) {
                            break;
                        }
                    } else if (!z) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        x32.R(obj);
                    }
                    tg7Var = (List) obj;
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (tg7Var instanceof tg7) {
                    tg7Var = ge2.X;
                }
                Iterable iterable = (Iterable) tg7Var;
                ArrayList arrayList = new ArrayList(j81.r0(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((m62) it.next()).a);
                }
                l62 l62Var = l62.a;
                context.getClass();
                Set setKeySet = l62.e.keySet();
                setKeySet.getClass();
                l62.b(context, bqVar, i81.s1(i81.w1(i81.b1(arrayList, setKeySet))));
                break;
            case 1:
                boolean z2 = this.j0;
                try {
                    if (!z2) {
                        ad7 ad7VarE = yf9.e(obj);
                        js2 js2VarF = l80.F(bqVar.a().A().f());
                        io ioVar = new io(ad7VarE, bqVar, context, b2);
                        this.k0 = null;
                        this.j0 = true;
                        if (js2VarF.a(ioVar, this) == jm1Var) {
                        }
                    } else if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        x32.R(obj);
                    }
                    tg7Var2 = dj9Var;
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                Throwable thA = ug7.a(tg7Var2);
                if (thA != null) {
                    Log.w("AuvalysDownloads", "watching likes stopped", thA);
                }
                break;
            case 2:
                im1 im1Var = (im1) this.k0;
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    js2 js2VarQ0 = bqVar.e.q0(r62.c);
                    u62 u62Var = new u62(im1Var, context);
                    this.k0 = null;
                    this.j0 = true;
                    if (js2VarQ0.a(u62Var, this) == jm1Var) {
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
                try {
                    if (!z4) {
                        x32.R(obj);
                        qb8 qb8Var = qb8.a;
                        Context applicationContext = context.getApplicationContext();
                        applicationContext.getClass();
                        qb8Var.a(applicationContext);
                        l52 l52VarP2 = bqVar.a().p();
                        this.k0 = null;
                        this.j0 = true;
                        Object objV = sd0.V(this, new o22((byte) 11), l52VarP2.a, false, true);
                        if (objV != jm1Var) {
                            objV = dj9Var;
                        }
                        if (objV == jm1Var) {
                        }
                    } else if (!z4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        x32.R(obj);
                    }
                } catch (Throwable unused) {
                }
                break;
            default:
                File file = (File) this.k0;
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    context.getClass();
                    Uri uriFromFile = Uri.fromFile(file);
                    uriFromFile.getClass();
                    this.k0 = null;
                    this.j0 = true;
                    px1 px1Var = w32.a;
                    Object objX0 = rr5.x0(mw1.Z, new d90(context, bqVar, uriFromFile, null), this);
                    if (objX0 != jm1Var) {
                        objX0 = dj9Var;
                    }
                    if (objX0 == jm1Var) {
                    }
                } else if (!z5) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u52(Context context, bq bqVar, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.m0 = context;
        this.l0 = bqVar;
    }
}
