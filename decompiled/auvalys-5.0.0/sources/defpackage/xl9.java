package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.view.View;
import com.auvalys.music.core.db.AuvalysDatabase;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xl9 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xl9(Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
        this.l0 = obj2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((xl9) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.l0;
        Object obj3 = this.k0;
        switch (b) {
            case 0:
                return new xl9((h13) obj3, (ed1) obj2, ek1Var, (byte) 0);
            case 1:
                return new xl9((ln9) obj3, (Context) obj2, ek1Var, (byte) 1);
            case 2:
                return new xl9((aj0) obj3, (fc5) obj2, ek1Var, (byte) 2);
            case 3:
                return new xl9((fc5) obj3, (bq) obj2, ek1Var, (byte) 3);
            case 4:
                return new xl9((js2) obj3, (uv9) obj2, ek1Var, (byte) 4);
            case 5:
                return new xl9((a86) obj3, (zq5) obj2, ek1Var, (byte) 5);
            case 6:
                return new xl9((Context) obj3, (vc7) obj2, ek1Var, (byte) 6);
            case 7:
                return new xl9((fc7) obj3, (View) obj2, ek1Var, (byte) 7);
            default:
                return new xl9((aj0) obj3, (String) obj2, ek1Var, (byte) 8);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Long l;
        ek1 ek1Var = null;
        switch (this.i0) {
            case 0:
                jm1 jm1Var = jm1.X;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    h13 h13Var = (h13) this.k0;
                    this.j0 = true;
                    obj = h13Var.b(this);
                    if (obj == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                sg0.h0((pz1) obj, (ed1) this.l0);
                return dj9.a;
            case 1:
                jm1 jm1Var2 = jm1.X;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    ln9 ln9Var = (ln9) this.k0;
                    Context context = (Context) this.l0;
                    this.j0 = true;
                    if (ln9Var.g(context, this) == jm1Var2) {
                        return jm1Var2;
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 2:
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
                aj0 aj0Var = (aj0) this.k0;
                String str = ((fc5) this.l0).a;
                str.getClass();
                this.j0 = true;
                Object objE0 = aj0Var.e0(str, this);
                return objE0 == jm1Var3 ? jm1Var3 : objE0;
            case 3:
                jm1 jm1Var4 = jm1.X;
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    t98 t98Var = ms9.a;
                    String str2 = ((fc5) this.k0).a;
                    str2.getClass();
                    HashMap map = ms9.c;
                    synchronized (map) {
                        l = (Long) map.remove(str2);
                    }
                    if (l != null && l.longValue() > System.currentTimeMillis() && ms9.a.get(str2) == null) {
                        ms9.b(str2, true);
                    }
                    if (!n72.J((fc5) this.k0)) {
                        pq9 pq9Var = pq9.a;
                        bq bqVar = (bq) this.l0;
                        fc5 fc5Var = (fc5) this.k0;
                        this.j0 = true;
                        if (pq9Var.b(bqVar, fc5Var, this) == jm1Var4) {
                            return jm1Var4;
                        }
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
                if (!z5) {
                    x32.R(obj);
                    js2 js2Var = (js2) this.k0;
                    bj bjVar = new bj(this.l0, (byte) 15);
                    this.j0 = true;
                    if (js2Var.a(bjVar, this) == jm1Var5) {
                        return jm1Var5;
                    }
                } else {
                    if (!z5) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 5:
                jm1 jm1Var6 = jm1.X;
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    m6 m6VarO = m52.O(new bq4((a86) this.k0, (byte) 4));
                    ff8 ff8Var = new ff8((zq5) this.l0, (byte) 1);
                    this.j0 = true;
                    if (m6VarO.a(ff8Var, this) == jm1Var6) {
                        return jm1Var6;
                    }
                } else {
                    if (!z6) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 6:
                jm1 jm1Var7 = jm1.X;
                boolean z7 = this.j0;
                if (z7) {
                    if (z7) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                s57 s57Var = s57.F0;
                AuvalysDatabase auvalysDatabaseA = y76.D((Context) this.k0).a();
                boolean z8 = ((vc7) this.l0).X;
                this.j0 = true;
                Object objF = s57Var.F(auvalysDatabaseA, z8, this);
                return objF == jm1Var7 ? jm1Var7 : objF;
            case 7:
                dj9 dj9Var = dj9.a;
                fc7 fc7Var = (fc7) this.k0;
                View view = (View) this.l0;
                jm1 jm1Var8 = jm1.X;
                boolean z9 = this.j0;
                try {
                    if (!z9) {
                        x32.R(obj);
                        this.j0 = true;
                        Object objV = y12.V(fc7Var.u, new i9(2, ek1Var, (byte) 8), this);
                        if (objV != jm1Var8) {
                            objV = dj9Var;
                        }
                        if (objV == jm1Var8) {
                            return jm1Var8;
                        }
                    } else {
                        if (!z9) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                    if (u0a.a(view) == fc7Var) {
                        view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
                    }
                    return dj9Var;
                } finally {
                    if (u0a.a(view) == fc7Var) {
                        view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
                    }
                }
            default:
                jm1 jm1Var9 = jm1.X;
                boolean z10 = this.j0;
                int i = 0;
                if (!z10) {
                    x32.R(obj);
                    aj0 aj0Var2 = (aj0) this.k0;
                    String str3 = (String) this.l0;
                    mr7 mr7Var = mr7.ARTISTS;
                    this.j0 = true;
                    obj = aj0Var2.o1(str3, mr7Var, false, this);
                    if (obj == jm1Var9) {
                        return jm1Var9;
                    }
                } else {
                    if (!z10) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                ArrayList arrayList = ((ur7) obj).b;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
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
                    if (obj3 instanceof yt) {
                        arrayList3.add(obj3);
                    }
                }
                return i81.L0(arrayList3);
        }
    }
}
