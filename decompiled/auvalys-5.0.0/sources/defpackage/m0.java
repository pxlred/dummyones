package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.core.db.AuvalysDatabase;
import java.io.File;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m0 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(Context context, qp5 qp5Var, boolean z, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 1;
        this.l0 = context;
        this.m0 = qp5Var;
        this.j0 = z;
    }

    private final Object A(Object obj) {
        boolean z = this.j0;
        if (!z) {
            x32.R(obj);
            i88 i88Var = (i88) this.k0;
            String string = ((Context) this.l0).getString(R.string.sound_eq_autoeq_err_none, ((u20) this.m0).a);
            string.getClass();
            this.j0 = true;
            Object objB = i88.b(i88Var, string, this);
            jm1 jm1Var = jm1.X;
            if (objB == jm1Var) {
                return jm1Var;
            }
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }

    private final Object B(Object obj) {
        im1 im1Var = (im1) this.k0;
        boolean z = this.j0;
        if (!z) {
            x32.R(obj);
            ps2 ps2Var = (ps2) this.l0;
            ks2 ks2Var = (ks2) this.m0;
            this.k0 = null;
            this.j0 = true;
            Object objD = ps2Var.d(im1Var, ks2Var, this);
            jm1 jm1Var = jm1.X;
            if (objD == jm1Var) {
                return jm1Var;
            }
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }

    private final Object s(Object obj) throws Throwable {
        xs1 xs1Var = (xs1) this.l0;
        boolean z = this.j0;
        ek1 ek1Var = null;
        if (z) {
            if (z) {
                x32.R(obj);
                return obj;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj);
        im1 im1Var = (im1) this.k0;
        ed1 ed1Var = new ed1();
        lj8 lj8VarB = xs1Var.k0.b();
        if (lj8VarB instanceof sr1) {
            lj8VarB = new rv5(((sr1) lj8VarB).a);
        }
        ci5 ci5Var = new ci5((v13) this.m0, ed1Var, lj8VarB, im1Var.H());
        aj0 aj0Var = xs1Var.o0;
        Object objB = ((hg0) aj0Var.Z).b(ci5Var);
        if (objB instanceof gw0) {
            Throwable th = ((gw0) objB).a;
            if (th == null) {
                throw new a41("Channel was closed normally");
            }
            throw th;
        }
        if (objB instanceof hw0) {
            qi0.p("Check failed.");
            return null;
        }
        if (((AtomicInteger) ((n85) aj0Var.h0).Y).getAndIncrement() == 0) {
            rr5.Y((im1) aj0Var.X, null, null, new d7((Object) aj0Var, ek1Var, (byte) 19), 3);
        }
        this.j0 = true;
        Object objG = ed1Var.g(this);
        jm1 jm1Var = jm1.X;
        return objG == jm1Var ? jm1Var : objG;
    }

    private final Object t(Object obj) {
        boolean z = this.j0;
        ek1 ek1Var = null;
        if (!z) {
            x32.R(obj);
            rx1 rx1Var = (rx1) this.k0;
            kr5 kr5Var = rx1Var.c;
            qx1 qx1Var = rx1Var.b;
            fr5 fr5Var = (fr5) this.l0;
            m0 m0Var = new m0((Object) rx1Var, this.m0, ek1Var, (byte) 22);
            this.j0 = true;
            kr5Var.getClass();
            Object objG = r55.G(new v20(fr5Var, kr5Var, m0Var, qx1Var, null), this);
            jm1 jm1Var = jm1.X;
            if (objG == jm1Var) {
                return jm1Var;
            }
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }

    private final Object v(Object obj) {
        boolean z = this.j0;
        if (z) {
            if (z) {
                x32.R(obj);
                return obj;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj);
        pz1 pz1VarH = ((xz1) this.k0).j().h((Map) this.l0, (vg1) this.m0);
        this.j0 = true;
        Object objG = ((ed1) pz1VarH).g(this);
        jm1 jm1Var = jm1.X;
        return objG == jm1Var ? jm1Var : objG;
    }

    private final Object w(Object obj) {
        boolean z = this.j0;
        if (z) {
            if (z) {
                x32.R(obj);
                return obj;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj);
        pz1 pz1VarC = ((xz1) this.k0).j().c((hm0) this.l0, (Map) this.m0);
        this.j0 = true;
        Object objG = ((ed1) pz1VarC).g(this);
        jm1 jm1Var = jm1.X;
        return objG == jm1Var ? jm1Var : objG;
    }

    private final Object y(Object obj) {
        Object tg7Var;
        jm1 jm1Var = jm1.X;
        boolean z = this.j0;
        if (!z) {
            x32.R(obj);
            File file = (File) this.m0;
            try {
                try {
                    tg7Var = file.isFile() ? kp2.A0(file, cx0.a) : null;
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (tg7Var instanceof tg7) {
                    tg7Var = null;
                }
                String str = (String) tg7Var;
                if (str != null) {
                    kh2.c.m(kh2.a.b(yg2.Companion.serializer(), str));
                }
            } catch (Throwable unused) {
            }
            p34 p34Var = kh2.a;
            kh2.g = true;
            js2 js2VarQ0 = ((bq) this.l0).e.q0(xd8.h);
            a7 a7Var = a7.i0;
            this.k0 = null;
            this.j0 = true;
            if (js2VarQ0.a(a7Var, this) == jm1Var) {
                return jm1Var;
            }
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Resources.NotFoundException, js {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((m0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                ((m0) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return dj9Var;
            case 2:
                return ((m0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                return ((m0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 4:
                return ((m0) o((ek1) obj2, (OutputStream) obj)).q(dj9Var);
            case 5:
                return ((m0) o((ek1) obj2, (fw6) obj)).q(dj9Var);
            case 6:
                return ((m0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 7:
                return ((m0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 8:
                return ((m0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 9:
                return ((m0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return ((m0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.READING /* 11 */:
                return ((m0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return ((m0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 13:
                return ((m0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 14:
                return ((m0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 15:
                return ((m0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 16:
                return ((m0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 17:
                return ((m0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 18:
                return ((m0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 19:
                return ((m0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 20:
                return ((m0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 21:
                return ((m0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 22:
                return ((m0) o((ek1) obj2, (kq7) obj)).q(dj9Var);
            case 23:
                return ((m0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 24:
                return ((m0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 25:
                return ((m0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 26:
                return ((m0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 27:
                return ((m0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 28:
                return ((m0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((m0) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.l0;
        Object obj3 = this.m0;
        switch (b) {
            case 0:
                return new m0(this.k0, obj2, obj3, ek1Var, (byte) 0);
            case 1:
                m0 m0Var = new m0((Context) obj2, (qp5) obj3, this.j0, ek1Var);
                m0Var.k0 = obj;
                return m0Var;
            case 2:
                m0 m0Var2 = new m0(obj2, obj3, ek1Var, (byte) 2);
                m0Var2.k0 = obj;
                return m0Var2;
            case 3:
                return new m0(this.k0, this.l0, obj3, ek1Var, (byte) 3);
            case 4:
                m0 m0Var3 = new m0(obj2, obj3, ek1Var, (byte) 4);
                m0Var3.k0 = obj;
                return m0Var3;
            case 5:
                m0 m0Var4 = new m0(obj2, obj3, ek1Var, (byte) 5);
                m0Var4.k0 = obj;
                return m0Var4;
            case 6:
                return new m0(obj2, obj3, ek1Var, (byte) 6);
            case 7:
                m0 m0Var5 = new m0(obj2, obj3, ek1Var, (byte) 7);
                m0Var5.k0 = obj;
                return m0Var5;
            case 8:
                return new m0(this.k0, obj2, obj3, ek1Var, (byte) 8);
            case 9:
                m0 m0Var6 = new m0(obj2, obj3, ek1Var, (byte) 9);
                m0Var6.k0 = obj;
                return m0Var6;
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new m0(this.k0, obj2, obj3, ek1Var, (byte) 10);
            case DictionaryEntry.READING /* 11 */:
                return new m0(this.k0, obj2, obj3, ek1Var, (byte) 11);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new m0(this.k0, obj2, obj3, ek1Var, (byte) 12);
            case 13:
                return new m0(this.k0, obj2, obj3, ek1Var, (byte) 13);
            case 14:
                return new m0(this.k0, obj2, obj3, ek1Var, (byte) 14);
            case 15:
                m0 m0Var7 = new m0(obj2, obj3, ek1Var, (byte) 15);
                m0Var7.k0 = obj;
                return m0Var7;
            case 16:
                m0 m0Var8 = new m0(obj2, obj3, ek1Var, (byte) 16);
                m0Var8.k0 = obj;
                return m0Var8;
            case 17:
                return new m0(this.k0, obj2, obj3, ek1Var, (byte) 17);
            case 18:
                return new m0(this.k0, obj2, obj3, ek1Var, (byte) 18);
            case 19:
                m0 m0Var9 = new m0(obj2, obj3, ek1Var, (byte) 19);
                m0Var9.k0 = obj;
                return m0Var9;
            case 20:
                return new m0(this.k0, obj2, obj3, ek1Var, (byte) 20);
            case 21:
                m0 m0Var10 = new m0(obj2, obj3, ek1Var, (byte) 21);
                m0Var10.k0 = obj;
                return m0Var10;
            case 22:
                m0 m0Var11 = new m0(obj2, obj3, ek1Var, (byte) 22);
                m0Var11.k0 = obj;
                return m0Var11;
            case 23:
                return new m0(this.k0, obj2, obj3, ek1Var, (byte) 23);
            case 24:
                return new m0((xz1) this.k0, ek1Var, obj2, obj3, (byte) 24);
            case 25:
                return new m0((xz1) this.k0, ek1Var, obj2, obj3, (byte) 25);
            case 26:
                m0 m0Var12 = new m0(obj2, obj3, ek1Var, (byte) 26);
                m0Var12.k0 = obj;
                return m0Var12;
            case 27:
                return new m0(this.k0, obj2, obj3, ek1Var, (byte) 27);
            case 28:
                m0 m0Var13 = new m0(obj2, obj3, ek1Var, (byte) 28);
                m0Var13.k0 = obj;
                return m0Var13;
            default:
                return new m0(this.k0, obj2, obj3, ek1Var, (byte) 29);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03cf  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Resources.NotFoundException, js {
        Object tg7Var;
        Object objB;
        fn1 fn1Var;
        Object objC;
        Object objF;
        Object objX0;
        Object objO;
        Object tg7Var2;
        Object objB2;
        Object objP;
        byte b = this.i0;
        byte b2 = 4;
        byte b3 = 0;
        Object tg7Var3 = dj9.a;
        Object obj2 = this.l0;
        jm1 jm1Var = jm1.X;
        Object obj3 = this.m0;
        Object obj4 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    this.j0 = true;
                    if (((aq5) this.k0).a((fv6) obj2, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                m42 m42Var = (m42) obj3;
                if (m42Var == null) {
                    return tg7Var3;
                }
                m42Var.a();
                return tg7Var3;
            case 1:
                x32.R(obj);
                Context context = (Context) obj2;
                String str = ((qp5) obj3).a;
                boolean z2 = this.j0;
                try {
                    jb jbVar = jb.a;
                    context.getClass();
                    str.getClass();
                    Iterator it = jbVar.b(context, new ib(str, z2)).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (tt3.o0(((qp5) next).a, str)) {
                                obj4 = next;
                            }
                        }
                    }
                    qp5 qp5Var = (qp5) obj4;
                    if (qp5Var != null) {
                        t.u(context, qp5Var);
                    }
                } catch (Throwable unused) {
                }
                return tg7Var3;
            case 2:
                boolean z3 = this.j0;
                try {
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (!z3) {
                    x32.R(obj);
                    Context context2 = (Context) obj2;
                    Uri uri = (Uri) obj3;
                    vk3 vk3Var = new vk3(context2);
                    vk3Var.c = uri;
                    vk3Var.c(96);
                    bl3.a(vk3Var);
                    yk3 yk3VarA = vk3Var.a();
                    p77 p77VarA = y58.a(context2);
                    this.k0 = null;
                    this.j0 = true;
                    objB = p77VarA.b(yk3VarA, this);
                    if (objB == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objB = obj;
                }
                ti3 ti3VarA = ((cl3) objB).a();
                tg7Var = ti3VarA != null ? q42.b0(ti3VarA) : null;
                if (!(tg7Var instanceof tg7)) {
                    return tg7Var;
                }
                return null;
            case 3:
                vm vmVar = (vm) this.k0;
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    this.j0 = true;
                    if (um.b(vmVar.Y, this.l0, (qo) obj3, null, null, this, 12) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                vmVar.getClass();
                return tg7Var3;
            case 4:
                OutputStream outputStream = (OutputStream) this.k0;
                boolean z5 = this.j0;
                if (z5) {
                    if (z5) {
                        x32.R(obj);
                        return tg7Var3;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                is isVar = (is) ((ao) obj2).k;
                String str2 = (String) obj3;
                ek1 ek1Var = null;
                this.k0 = null;
                this.j0 = true;
                if (!zp8.N(str2, "https://", false)) {
                    throw new js(0, "refused");
                }
                r81 r81Var = new r81((byte) 14);
                r81Var.P(str2);
                gd7 gd7Var = is.h;
                r81Var.z("User-Agent", mf0.a("ua.chrome142"));
                df7 df7VarM = r81Var.m();
                px1 px1Var = w32.a;
                Object objX02 = rr5.x0(mw1.Z, new as(isVar, df7VarM, outputStream, ek1Var, (byte) 0), this);
                if (objX02 != jm1Var) {
                    objX02 = tg7Var3;
                }
                return objX02 == jm1Var ? jm1Var : tg7Var3;
            case 5:
                oe9 oe9Var = (oe9) obj2;
                boolean z6 = this.j0;
                if (z6) {
                    if (z6) {
                        x32.R(obj);
                        return tg7Var3;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                fw6 fw6Var = (fw6) this.k0;
                m6 m6VarO = m52.O(new x6(oe9Var, (byte) 8));
                io ioVar = new io(fw6Var, oe9Var, (zq5) obj3, b3);
                this.j0 = true;
                return m6VarO.a(ioVar, this) == jm1Var ? jm1Var : tg7Var3;
            case 6:
                boolean z7 = this.j0;
                if (!z7) {
                    x32.R(obj);
                    fn1Var = fn1.a;
                    this.k0 = fn1Var;
                    this.j0 = true;
                    objC = fn1Var.c((Context) obj2, (String) obj3, this);
                    if (objC == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z7) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fn1Var = (fn1) this.k0;
                    x32.R(obj);
                    objC = obj;
                }
                fn1Var.getClass();
                fn1.b.setValue((p81) objC);
                return tg7Var3;
            case 7:
                boolean z8 = this.j0;
                try {
                    if (!z8) {
                        x32.R(obj);
                        uv uvVar = (uv) obj2;
                        lu luVar = (lu) obj3;
                        AuvalysDatabase auvalysDatabaseA = uvVar.b.a();
                        sv svVar = new sv(auvalysDatabaseA, uvVar, luVar, null, (byte) 0);
                        this.k0 = null;
                        this.j0 = true;
                        if (mj7.T0(auvalysDatabaseA, svVar, this) == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (!z8) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                } catch (Throwable th2) {
                    tg7Var3 = new tg7(th2);
                }
                Throwable thA = ug7.a(tg7Var3);
                if (thA != null) {
                    Log.w("Auvalys", "storing artist failed", thA);
                }
                return new ug7(tg7Var3);
            case 8:
                Context context3 = (Context) obj3;
                bq bqVar = (bq) this.k0;
                ArrayList arrayList = (ArrayList) obj2;
                boolean z9 = this.j0;
                try {
                    if (!z9) {
                        x32.R(obj);
                        ka4 ka4Var = new ka4(bqVar);
                        this.j0 = true;
                        if (ka4Var.Y(arrayList, this) == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (!z9) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                    ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        arrayList2.add(((xb8) obj5).a);
                    }
                    context3.getClass();
                    bqVar.getClass();
                    l62 l62Var = l62.a;
                    l62.g(context3, bqVar, arrayList2);
                    Handler handler = io5.a;
                    String quantityString = context3.getResources().getQuantityString(R.plurals.migrate_queued, arrayList.size(), new Integer(arrayList.size()));
                    quantityString.getClass();
                    io5.b(context3, quantityString, false);
                    return tg7Var3;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    Log.w("AuvalysMove", "queueing downloads failed", e2);
                    Handler handler2 = io5.a;
                    io5.a(context3, R.string.migrate_failed, new Object[0], false);
                    return tg7Var3;
                }
            case 9:
                boolean z10 = this.j0;
                try {
                    if (!z10) {
                        x32.R(obj);
                        if (((q7) obj2) == null) {
                            return tg7Var3;
                        }
                        bq bqVar2 = (bq) obj3;
                        oa8 oa8Var = oa8.a;
                        this.k0 = null;
                        this.j0 = true;
                        objF = oa8Var.f(bqVar2, this);
                        if (objF == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (!z10) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objF = obj;
                    }
                    return tg7Var3;
                } catch (Throwable unused2) {
                    return tg7Var3;
                }
            case DictionaryEntry.BASE_FORM /* 10 */:
                boolean z11 = this.j0;
                if (!z11) {
                    x32.R(obj);
                    this.j0 = true;
                    objX0 = rr5.x0(w32.a, new c70(((bq) this.k0).a, (Uri) obj2, objArr == true ? 1 : 0, b3), this);
                    if (objX0 == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z11) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objX0 = obj;
                }
                a70 a70Var = (a70) objX0;
                if (!(a70Var instanceof x60) || ((t14) obj3).d()) {
                    return a70Var;
                }
                ((x60) a70Var).a.recycle();
                return null;
            case DictionaryEntry.READING /* 11 */:
                Context context4 = (Context) this.k0;
                boolean z12 = this.j0;
                b90 b90Var = b90.X;
                try {
                    try {
                        try {
                            if (!z12) {
                                x32.R(obj);
                                this.j0 = true;
                                px1 px1Var2 = w32.a;
                                Object objX03 = rr5.x0(mw1.Z, new d90(context4, (bq) obj2, (Uri) obj3, null), this);
                                if (objX03 != jm1Var) {
                                    objX03 = tg7Var3;
                                }
                                if (objX03 == jm1Var) {
                                    return jm1Var;
                                }
                            } else {
                                if (!z12) {
                                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                x32.R(obj);
                            }
                            Handler handler3 = io5.a;
                            io5.a(context4, R.string.backup_done, new Object[0], false);
                        } finally {
                            e86 e86Var = c90.a;
                            c90.b(b90Var);
                        }
                    } catch (Exception e3) {
                        Log.w("AuvalysBackup", "backup failed", e3);
                        Handler handler4 = io5.a;
                        io5.a(context4, R.string.backup_failed, new Object[0], false);
                    }
                    return tg7Var3;
                } catch (CancellationException e4) {
                    throw e4;
                }
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ef0 ef0Var = (ef0) this.k0;
                boolean z13 = this.j0;
                if (z13) {
                    if (z13) {
                        x32.R(obj);
                        return tg7Var3;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                dj1 dj1Var = ef0Var.s0;
                df0 df0Var = new df0(ef0Var, (yv5) obj2, (r4) obj3);
                this.j0 = true;
                dj1Var.getClass();
                qc7 qc7Var = (qc7) df0Var.a();
                if (qc7Var == null || dj1.t1(dj1Var, qc7Var, 0L, 0L, 3)) {
                    objO = tg7Var3;
                } else {
                    dt0 dt0Var = new dt0(1, a52.N(this));
                    dt0Var.q();
                    cj1 cj1Var = new cj1(df0Var, dt0Var);
                    ye0 ye0Var = dj1Var.x0;
                    dr5 dr5Var = ye0Var.a;
                    qc7 qc7Var2 = (qc7) df0Var.a();
                    if (qc7Var2 == null) {
                        dt0Var.u(tg7Var3);
                    } else {
                        dt0Var.s(new p70((Object) ye0Var, (Object) cj1Var, (byte) 6));
                        ps3 ps3VarN0 = v62.n0(0, dr5Var.Z);
                        int i2 = ps3VarN0.X;
                        int i3 = ps3VarN0.Y;
                        if (i2 <= i3) {
                            while (true) {
                                qc7 qc7Var3 = (qc7) ((cj1) dr5Var.X[i3]).a.a();
                                if (qc7Var3 != null) {
                                    qc7 qc7VarF = qc7Var2.f(qc7Var3);
                                    if (qc7VarF.equals(qc7Var2)) {
                                        dr5Var.a(i3 + 1, cj1Var);
                                    } else if (!qc7VarF.equals(qc7Var3)) {
                                        CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                                        int i4 = dr5Var.Z - 1;
                                        if (i4 <= i3) {
                                            while (true) {
                                                ((cj1) dr5Var.X[i3]).b.D(cancellationException);
                                                if (i4 != i3) {
                                                    i4++;
                                                }
                                            }
                                        }
                                    }
                                }
                                if (i3 != i2) {
                                    i3--;
                                }
                            }
                            dr5Var.a(0, cj1Var);
                            if (!dj1Var.A0) {
                                dj1Var.u1(0L);
                            }
                        } else {
                            dr5Var.a(0, cj1Var);
                            if (!dj1Var.A0) {
                            }
                        }
                    }
                    objO = dt0Var.o();
                    if (objO != jm1Var) {
                    }
                }
                return objO == jm1Var ? jm1Var : tg7Var3;
            case 13:
                boolean z14 = this.j0;
                if (z14) {
                    if (z14) {
                        x32.R(obj);
                        return tg7Var3;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                pj0 pj0Var = (pj0) ((aj0) this.k0).h0;
                dk0 dk0Var = new dk0((String) obj2, (gk0) obj3, b3);
                this.j0 = true;
                return pj0Var.a(dk0Var, this) == jm1Var ? jm1Var : tg7Var3;
            case 14:
                vf vfVar = (vf) obj3;
                String str3 = (String) obj2;
                boolean z15 = this.j0;
                try {
                } catch (Exception e5) {
                    Log.w("CXCP", "Failed to open ".concat(vo0.b(str3)), e5);
                    int iW = yd5.w(e5);
                    if (iW != 0) {
                        vfVar.c(null, new tf(y31.j0, new ao0(iW), e5, 2));
                    }
                    yd5.w(e5);
                }
                if (!z15) {
                    x32.R(obj);
                    xd5 xd5Var = ((ar0) this.k0).a;
                    this.j0 = true;
                    xd5Var.A(str3, vfVar);
                    if (tg7Var3 == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z15) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return null;
            case 15:
                im1 im1Var = (im1) this.k0;
                boolean z16 = this.j0;
                if (z16) {
                    if (z16) {
                        x32.R(obj);
                        return tg7Var3;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                rv0 rv0VarJ = ((tv0) obj3).j(im1Var);
                this.k0 = null;
                this.j0 = true;
                Object objY = n72.y((ks2) obj2, rv0VarJ, true, this);
                if (objY != jm1Var) {
                    objY = tg7Var3;
                }
                return objY == jm1Var ? jm1Var : tg7Var3;
            case 16:
                boolean z17 = this.j0;
                try {
                    if (!z17) {
                        x32.R(obj);
                        ex7 ex7Var = (ex7) obj2;
                        this.k0 = null;
                        this.j0 = true;
                        if (ex7Var.a(this, obj3) == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (!z17) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                    tg7Var2 = tg7Var3;
                } catch (Throwable th3) {
                    tg7Var2 = new tg7(th3);
                }
                if (tg7Var2 instanceof tg7) {
                    tg7Var3 = new gw0(ug7.a(tg7Var2));
                }
                return new iw0(tg7Var3);
            case 17:
                lz7 lz7Var = (lz7) obj3;
                Context context5 = ((i71) this.k0).X;
                boolean z18 = this.j0;
                try {
                    if (!z18) {
                        x32.R(obj);
                        context5.getClass();
                        vk3 vk3Var2 = new vk3(context5);
                        vk3Var2.c = (Uri) obj2;
                        vk3Var2.c(512);
                        bl3.a(vk3Var2);
                        yk3 yk3VarA2 = vk3Var2.a();
                        context5.getClass();
                        p77 p77VarA2 = y58.a(context5);
                        this.j0 = true;
                        objB2 = p77VarA2.b(yk3VarA2, this);
                        if (objB2 == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (!z18) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objB2 = obj;
                    }
                    cl3 cl3Var = (cl3) objB2;
                    if (cl3Var instanceof lr8) {
                        lz7Var.k(q42.b0(((lr8) cl3Var).a));
                        return tg7Var3;
                    }
                    if (!(cl3Var instanceof pi2)) {
                        throw new id1();
                    }
                    lz7Var.l(((pi2) cl3Var).c);
                    return tg7Var3;
                } catch (Throwable th4) {
                    lz7Var.l(th4);
                    return tg7Var3;
                }
            case 18:
                bq bqVar3 = (bq) this.k0;
                zq5 zq5Var = (zq5) obj3;
                boolean z19 = this.j0;
                try {
                    try {
                        if (!z19) {
                            x32.R(obj);
                            this.j0 = true;
                            objP = t.X0.p(bqVar3, (Long) obj2, 50, this);
                            if (objP == jm1Var) {
                                return jm1Var;
                            }
                        } else {
                            if (!z19) {
                                qi0.p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            x32.R(obj);
                            objP = obj;
                        }
                        xo1 xo1Var = (xo1) objP;
                        e86 e86Var2 = bo1.a;
                        p34 p34Var = tn1.a;
                        e86 e86Var3 = bo1.a;
                        List list = (List) e86Var3.getValue();
                        if (list == null) {
                            list = ge2.X;
                        }
                        e86Var3.setValue(tn1.e(list, xo1Var));
                        bo1.b.setValue(xo1Var.b);
                    } catch (va8 e6) {
                        e86 e86Var4 = jb9.a;
                        Context context6 = bqVar3.a;
                        gb8 gb8Var = e6.X;
                        String string = context6.getString(on1.a[gb8Var.ordinal()] == 1 ? R.string.crash_admin_forbidden : ua8.b(gb8Var));
                        string.getClass();
                        jb9.b(string, null);
                    }
                    return tg7Var3;
                } finally {
                    zq5Var.setValue(Boolean.FALSE);
                }
            case 19:
                im1 im1Var2 = (im1) this.k0;
                boolean z20 = this.j0;
                if (z20) {
                    if (z20) {
                        x32.R(obj);
                        return tg7Var3;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                rr5.Y(im1Var2, null, null, new o60((um) obj3, objArr2 == true ? 1 : 0, b2), 3);
                Float f = new Float(1.0f);
                li8 li8VarF0 = rw.f0(0.9f, 620.0f, null, 4);
                this.k0 = null;
                this.j0 = true;
                return um.b((um) obj2, f, li8VarF0, null, null, this, 12) == jm1Var ? jm1Var : tg7Var3;
            case 20:
                qp1 qp1Var = (qp1) obj2;
                sp1 sp1Var = (sp1) this.k0;
                boolean z21 = this.j0;
                if (!z21) {
                    x32.R(obj);
                    um umVarA = rr5.a(0.0f);
                    Float f2 = new Float(1.0f);
                    li8 li8VarF02 = rw.f0(1.0f, 420.0f, null, 4);
                    s4 s4Var = new s4((Object) sp1Var, obj3, (Object) qp1Var, (byte) 15);
                    this.j0 = true;
                    if (um.b(umVarA, f2, li8VarF02, null, s4Var, this, 4) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z21) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                sp1Var.c.setValue(qp1Var);
                sp1Var.e = null;
                return tg7Var3;
            case 21:
                return s(obj);
            case 22:
                e86 e86Var5 = ((rx1) obj2).d;
                boolean z22 = this.j0;
                try {
                    if (!z22) {
                        x32.R(obj);
                        kq7 kq7Var = (kq7) this.k0;
                        e86Var5.setValue(Boolean.TRUE);
                        this.j0 = true;
                        if (((v13) obj3).l(kq7Var, this) == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (!z22) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                    return tg7Var3;
                } finally {
                    e86Var5.setValue(Boolean.FALSE);
                }
            case 23:
                return t(obj);
            case 24:
                return v(obj);
            case 25:
                return w(obj);
            case 26:
                return y(obj);
            case 27:
                return A(obj);
            case 28:
                return B(obj);
            default:
                boolean z23 = this.j0;
                if (!z23) {
                    x32.R(obj);
                    this.j0 = true;
                    if (((aq5) this.k0).a((pu2) obj2, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z23) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                m42 m42Var2 = (m42) obj3;
                if (m42Var2 == null) {
                    return tg7Var3;
                }
                m42Var2.a();
                return tg7Var3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m0(xz1 xz1Var, ek1 ek1Var, Object obj, Object obj2, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = xz1Var;
        this.l0 = obj;
        this.m0 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m0(Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.m0 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m0(Object obj, Object obj2, Object obj3, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
        this.l0 = obj2;
        this.m0 = obj3;
    }
}
