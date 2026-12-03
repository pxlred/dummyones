package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ll6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ String k0;
    public final /* synthetic */ bq l0;
    public final /* synthetic */ boolean m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ll6(String str, bq bqVar, boolean z, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = str;
        this.l0 = bqVar;
        this.m0 = z;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((ll6) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new ll6(this.k0, this.l0, this.m0, ek1Var, (byte) 0);
            default:
                return new ll6(this.k0, this.l0, this.m0, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object value;
        Object value2;
        Object value3;
        sj8 sj8Var;
        Set set;
        Object value4;
        String strC;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        boolean z = this.m0;
        jm1 jm1Var = jm1.X;
        String str = this.k0;
        bq bqVar = this.l0;
        switch (b) {
            case 0:
                boolean z2 = this.j0;
                try {
                    try {
                        try {
                            if (!z2) {
                                x32.R(obj);
                                nl6 nl6Var = nl6.a;
                                do {
                                    sj8Var = nl6.d;
                                    set = (Set) sj8Var.getValue();
                                    if (set.contains(str)) {
                                        return dj9Var;
                                    }
                                } while (!sj8Var.l(set, kz7.t0(set, str)));
                                this.j0 = true;
                                obj = nl6Var.e(bqVar, str, this);
                                if (obj == jm1Var) {
                                    return jm1Var;
                                }
                            } else {
                                if (!z2) {
                                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                x32.R(obj);
                            }
                            g76 g76Var = (g76) obj;
                            fk6 fk6Var = (fk6) g76Var.X;
                            dm6 dm6Var = (dm6) g76Var.Y;
                            ConcurrentHashMap concurrentHashMap = oj6.a;
                            String str2 = dm6Var.a;
                            str2.getClass();
                            hr7 hr7Var = hr7.a;
                            String strF = hr7Var.f();
                            String strConcat = (strF == null || (strC = hr7Var.c("link.playlist")) == null) ? null : strF.concat(strC);
                            String strConcat2 = strConcat != null ? strConcat.concat(str2) : null;
                            if (strConcat2 == null) {
                                throw new z08(m18.m0);
                            }
                            if (z) {
                                nl6 nl6Var2 = nl6.a;
                                if (tt3.o0(nl6.c(), str)) {
                                    nl6.a();
                                }
                                Context context = bqVar.a;
                                String string = context.getString(R.string.share_pl_text, xl6.b(xl6.a, fk6Var.b), strConcat2);
                                string.getClass();
                                String str3 = fk6Var.b;
                                Intent intent = new Intent("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", string);
                                if (str3 != null) {
                                    intent.putExtra("android.intent.extra.SUBJECT", str3);
                                }
                                try {
                                    context.startActivity(Intent.createChooser(intent, null).addFlags(268435456));
                                } catch (Throwable unused) {
                                }
                            } else {
                                nl6 nl6Var3 = nl6.a;
                                if (!tt3.o0(nl6.c(), str)) {
                                    e86 e86Var = jb9.a;
                                    String string2 = bqVar.a.getString(R.string.share_pl_updated_toast);
                                    string2.getClass();
                                    jb9.b(string2, null);
                                }
                            }
                            sj8 sj8Var2 = nl6.d;
                            do {
                                value4 = sj8Var2.getValue();
                            } while (!sj8Var2.l(value4, kz7.n0((Set) value4, str)));
                            return dj9Var;
                        } catch (Exception e) {
                            Log.w("AuvalysPlShare", "share failed: ".concat(e.getClass().getSimpleName()));
                            nl6 nl6Var4 = nl6.a;
                            nl6.b(bqVar, str, m18.h0);
                            sj8 sj8Var3 = nl6.d;
                            do {
                                value2 = sj8Var3.getValue();
                            } while (!sj8Var3.l(value2, kz7.n0((Set) value2, str)));
                            return dj9Var;
                        }
                    } catch (CancellationException e2) {
                        throw e2;
                    } catch (z08 e3) {
                        nl6 nl6Var5 = nl6.a;
                        nl6.b(bqVar, str, e3.X);
                        sj8 sj8Var4 = nl6.d;
                        do {
                            value = sj8Var4.getValue();
                        } while (!sj8Var4.l(value, kz7.n0((Set) value, str)));
                        return dj9Var;
                    }
                } catch (Throwable th) {
                    sj8 sj8Var5 = nl6.d;
                    do {
                        value3 = sj8Var5.getValue();
                    } while (!sj8Var5.l(value3, kz7.n0((Set) value3, str)));
                    throw th;
                }
            default:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    nl6 nl6Var6 = nl6.a;
                    if (tt3.o0(nl6.c(), str)) {
                        u6 u6Var = u6.a;
                        Context context2 = bqVar.a;
                        this.j0 = true;
                        obj = u6Var.e(context2, this);
                        if (obj == jm1Var) {
                            return jm1Var;
                        }
                    }
                    nl6 nl6Var7 = nl6.a;
                    u6 u6Var2 = u6.a;
                    u6.c(bqVar, new xu(bqVar, str, z), false);
                    return dj9Var;
                }
                if (!z3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                if (!((Boolean) obj).booleanValue()) {
                    nl6 nl6Var8 = nl6.a;
                    nl6.a();
                }
                nl6 nl6Var72 = nl6.a;
                u6 u6Var22 = u6.a;
                u6.c(bqVar, new xu(bqVar, str, z), false);
                return dj9Var;
        }
    }
}
