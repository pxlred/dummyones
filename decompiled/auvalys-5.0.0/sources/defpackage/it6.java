package defpackage;

import ai.onnxruntime.OrtSession;
import ai.onnxruntime.R;
import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.net.Uri;
import java.io.File;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class it6 extends lm {
    public final e86 A;
    public final e86 B;
    public fs6 C;
    public yi8 D;
    public final f28 E;
    public final f28 F;
    public List G;
    public final et H;
    public fp6 I;
    public List J;
    public gn1 K;
    public Bitmap L;
    public Bitmap M;
    public Bitmap N;
    public Bitmap O;
    public Bitmap P;
    public List Q;
    public RectF R;
    public final HashMap S;
    public final HashMap T;
    public final sw8 U;
    public final br6 V;
    public final an5 W;
    public yi8 X;
    public final nj2 Y;
    public final hg0 Z;
    public int a0;
    public hc6 b0;
    public mr6 c;
    public yi8 c0;
    public final e86 d;
    public ls9 d0;
    public final e86 e;
    public final sm8 e0;
    public final e86 f;
    public boolean f0;
    public final e86 g;
    public hg9 g0;
    public final e86 h;
    public yi8 h0;
    public final e86 i;
    public final sw8 i0;
    public final e86 j;
    public boolean j0;
    public final e86 k;
    public yi8 k0;
    public final e86 l;
    public final b86 l0;
    public final e86 m;
    public final b86 m0;
    public final e86 n;
    public final sw8 n0;
    public final e86 o;
    public final e86 p;
    public final e86 q;
    public final e86 r;
    public final t98 s;
    public final e86 t;
    public final a86 u;
    public final e86 v;
    public final e86 w;
    public final e86 x;
    public boolean y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public it6(Application application) {
        Object tg7Var;
        Object tg7Var2;
        super(application);
        application.getClass();
        this.d = n62.N(wr6.X);
        ge2 ge2Var = ge2.X;
        this.e = n62.N(ge2Var);
        this.f = n62.N(le2.X);
        ek1 ek1Var = null;
        this.g = n62.N(new fp6(null, null, 32767));
        this.h = n62.N(hu7.a);
        this.i = n62.N(xr6.X);
        this.j = n62.N(null);
        Boolean bool = Boolean.FALSE;
        this.k = n62.N(bool);
        this.l = n62.N(bool);
        this.m = n62.N(bool);
        this.n = n62.N(bool);
        this.o = n62.N(null);
        this.p = n62.N(br1.X);
        this.q = n62.N(bool);
        this.r = n62.N(ge2Var);
        this.s = new t98();
        e86 e86VarN = n62.N(bool);
        this.t = e86VarN;
        this.u = new a86(0.0f);
        this.v = n62.N(bool);
        this.w = n62.N(null);
        this.x = n62.N(bool);
        this.z = true;
        this.A = n62.N(bool);
        this.B = n62.N(hp6.a);
        f28 f28VarT = eh9.t(8, 5, null);
        this.E = f28VarT;
        this.F = f28VarT;
        this.G = ge2Var;
        this.H = new et();
        this.J = ge2Var;
        this.K = new gn1(ge2Var, null, 0.0f);
        this.Q = ge2Var;
        this.S = new HashMap();
        this.T = new HashMap();
        this.U = new sw8(new iq6(this, (byte) 15));
        br6 br6Var = new br6();
        this.V = br6Var;
        this.W = new an5(br6Var, new uq6(this, (byte) 13));
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new qz0((byte) 4));
        executorServiceNewSingleThreadExecutor.getClass();
        nj2 nj2Var = new nj2(executorServiceNewSingleThreadExecutor);
        this.Y = nj2Var;
        this.Z = rr5.c(-1, null, null, 6);
        byte b = 16;
        this.e0 = new sm8(application, eh9.l0(this), new iq6(this, b), new iq6(this, (byte) 17), new iq6(this, (byte) 18));
        this.i0 = new sw8(new iq6(this, (byte) 19));
        e86VarN.setValue(Boolean.valueOf(x()));
        rr5.Y(eh9.l0(this), w32.a, null, new vl(2, ek1Var, (byte) 8), 2);
        rr5.Y(eh9.l0(this), nj2Var, null, new d7(this, ek1Var, b), 2);
        try {
            tg7Var = Integer.valueOf(((Number) y76.D(this.b).e.T0(us9.c)).intValue());
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        this.l0 = new b86(((Number) (tg7Var instanceof tg7 ? 0 : tg7Var)).intValue());
        try {
            tg7Var2 = Integer.valueOf(((Number) y76.D(this.b).e.T0(us9.d)).intValue());
        } catch (Throwable th2) {
            tg7Var2 = new tg7(th2);
        }
        this.m0 = new b86(((Number) (tg7Var2 instanceof tg7 ? 30 : tg7Var2)).intValue());
        this.n0 = new sw8(new yi6(this));
    }

    public static long K(String str) {
        str.getClass();
        el2 el2Var = vh6.a;
        el2 el2Var2 = vh6.a;
        if (el2Var2 == null) {
            return -1L;
        }
        fc5 fc5VarA = el2Var2.a();
        if (!tt3.o0(fc5VarA != null ? fc5VarA.a : null, str)) {
            el2Var2 = null;
        }
        if (el2Var2 != null) {
            return el2Var2.K0();
        }
        return -1L;
    }

    public static ArrayList P(fp6 fp6Var, bt btVar, boolean z) {
        List list = fp6Var.c;
        List listH = i52.h(btVar, list.size(), fp6Var.a);
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                r55.l0();
                throw null;
            }
            vu0 vu0VarA = (vu0) obj;
            if (z || !vu0VarA.h) {
                vu0VarA = vu0.a((vu0) listH.get(i), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, vu0VarA.g, 191);
            }
            arrayList.add(vu0VarA);
            i = i2;
        }
        return arrayList;
    }

    public static String j(String str) {
        String string = rp8.F0(rp8.A0(80, i81.Q0(i81.m1(rp8.r0(zp8.L(str, "\r", ""), new char[]{'\n'}), 3), "\n", null, null, null, 62))).toString();
        if (rp8.e0(string)) {
            return null;
        }
        return string;
    }

    public static int l(cr1 cr1Var, boolean z) {
        int i = cr1Var == null ? -1 : js6.a[cr1Var.ordinal()];
        return i != 1 ? i != 2 ? z ? R.string.poster_msg_cutout_failed_video : R.string.poster_msg_cutout_failed : R.string.poster_msg_out_of_memory : z ? R.string.poster_msg_no_person_video : R.string.poster_msg_no_person;
    }

    public final lu7 A() {
        return (lu7) this.h.getValue();
    }

    public final xr6 B() {
        return (xr6) this.i.getValue();
    }

    public final void C(h13 h13Var) {
        fp6 fp6VarS = s();
        fp6 fp6Var = (fp6) h13Var.b(fp6VarS);
        if (tt3.o0(fp6Var, fp6VarS)) {
            return;
        }
        if (this.I == null) {
            this.I = fp6VarS;
        }
        c0(fp6Var);
        b0(true);
        R();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object D(List list, fk1 fk1Var) {
        rs6 rs6Var;
        it6 it6Var;
        if (fk1Var instanceof rs6) {
            rs6Var = (rs6) fk1Var;
            int i = rs6Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                rs6Var.k0 = i - Integer.MIN_VALUE;
            } else {
                rs6Var = new rs6(this, fk1Var);
            }
        }
        Object objX0 = rs6Var.i0;
        int i2 = rs6Var.k0;
        byte b = 2;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objX0);
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            ys5 ys5Var = new ys5((Object) list, (Object) this, ek1Var, (byte) 12);
            rs6Var.k0 = 1;
            objX0 = rr5.x0(mw1Var, ys5Var, rs6Var);
            if (objX0 != jm1Var) {
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it6Var = rs6Var.h0;
            x32.R(objX0);
            it6Var.K = (gn1) objX0;
            this.V.b();
            R();
            return dj9.a;
        }
        x32.R(objX0);
        List list2 = (List) objX0;
        this.J = list2;
        px1 px1Var2 = w32.a;
        mc1 mc1Var = new mc1(list2, ek1Var, b);
        rs6Var.h0 = this;
        rs6Var.k0 = 2;
        objX0 = rr5.x0(px1Var2, mc1Var, rs6Var);
        if (objX0 != jm1Var) {
            it6Var = this;
            it6Var.K = (gn1) objX0;
            this.V.b();
            R();
            return dj9.a;
        }
        return jm1Var;
    }

    public final void E(fp6 fp6Var) {
        List list = fp6Var.j;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = ((dm8) it.next()).c;
            if (str != null) {
                arrayList.add(str);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!this.S.containsKey((String) obj)) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        rr5.Y(eh9.l0(this), null, null, new ji6((Object) arrayList2, (Object) this, (ek1) null, (byte) 3), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object F(File file, String str, fk1 fk1Var) {
        us6 us6Var;
        Object objX0;
        File file2;
        String str2;
        File file3;
        File file4;
        Bitmap bitmap;
        boolean zBooleanValue;
        if (fk1Var instanceof us6) {
            us6Var = (us6) fk1Var;
            int i = us6Var.n0;
            if ((i & Integer.MIN_VALUE) != 0) {
                us6Var.n0 = i - Integer.MIN_VALUE;
            } else {
                us6Var = new us6(this, fk1Var);
            }
        }
        us6 us6Var2 = us6Var;
        Object objX02 = us6Var2.l0;
        int i2 = us6Var2.n0;
        byte b = 1;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objX02);
            us6Var2.h0 = file;
            us6Var2.i0 = str;
            us6Var2.n0 = 1;
            objX0 = rr5.x0(w32.a, new xs6(this, ek1Var, b), us6Var2);
            if (objX0 != jm1Var) {
                file2 = file;
                str2 = str;
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            file4 = us6Var2.k0;
            bitmap = us6Var2.j0;
            file3 = us6Var2.h0;
            x32.R(objX02);
            zBooleanValue = ((Boolean) objX02).booleanValue();
            bitmap.recycle();
            file3.delete();
            if (zBooleanValue) {
                return new gp6(tm5.Z, file4, "image/jpeg", bs9.MOTION_PHOTO);
            }
            return null;
        }
        String str3 = us6Var2.i0;
        File file5 = us6Var2.h0;
        x32.R(objX02);
        objX0 = objX02;
        str2 = str3;
        file2 = file5;
        Bitmap bitmap2 = (Bitmap) objX0;
        if (bitmap2 != null) {
            File fileK0 = k0();
            str2.getClass();
            File file6 = new File(fileK0, str2.concat(".MP.jpg"));
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            l5 l5Var = new l5(file2, (Object) file6, (Object) this, (Object) bitmap2, (ek1) null, (byte) 8);
            us6Var2.h0 = file2;
            us6Var2.i0 = null;
            us6Var2.j0 = bitmap2;
            us6Var2.k0 = file6;
            us6Var2.n0 = 2;
            objX02 = rr5.x0(mw1Var, l5Var, us6Var2);
            if (objX02 != jm1Var) {
                file3 = file2;
                file4 = file6;
                bitmap = bitmap2;
                zBooleanValue = ((Boolean) objX02).booleanValue();
                bitmap.recycle();
                file3.delete();
                if (zBooleanValue) {
                }
            }
            return jm1Var;
        }
        return null;
    }

    public final void G() {
        if (t() instanceof gp6) {
            d0(hp6.a);
        }
        lm5 lm5Var = s().o;
        tr6 tr6Var = (tr6) i81.M0(lm5Var.d, s().b);
        if (tr6Var != null && lm5Var.e < 0) {
            List list = cp6.a;
            g0(new y5(cp6.d(-1L, K(tr6Var.a), w() * 1000, (tr6Var.e != null ? r0.intValue() : 0) * 1000), (byte) 16));
        }
        this.A.setValue(Boolean.TRUE);
    }

    public final void H() {
        mr6 mr6Var = this.c;
        if (mr6Var == null) {
            return;
        }
        yi8 yi8Var = this.h0;
        ek1 ek1Var = null;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        w31 w31VarL0 = eh9.l0(this);
        px1 px1Var = w32.a;
        this.h0 = rr5.Y(w31VarL0, mw1.Z, null, new vs4(mr6Var, this, ek1Var, (byte) 23), 2);
    }

    public final g76 I(fp6 fp6Var) {
        Float fValueOf = Float.valueOf(0.0f);
        fp6Var.getClass();
        dd6 dd6Var = fp6Var.h;
        or6 or6Var = fp6Var.a;
        Bitmap bitmap = this.L;
        if (bitmap == null) {
            return new g76(fValueOf, fValueOf);
        }
        int i = (((dd6Var.d % 360) + 360) % 360) % 180;
        int width = i == 0 ? bitmap.getWidth() : bitmap.getHeight();
        int height = i == 0 ? bitmap.getHeight() : bitmap.getWidth();
        short s = or6Var.X;
        short s2 = or6Var.Y;
        float f = width;
        float f2 = height;
        float fMax = Math.max(s / f, s2 / f2) * dd6Var.a;
        return new g76(Float.valueOf(Math.abs((f * fMax) - or6Var.X) / 2.0f), Float.valueOf(Math.abs((f2 * fMax) - s2) / 2.0f));
    }

    public final void J(String str) {
        if (s().j.size() >= 30) {
            this.E.i(Integer.valueOf(R.string.poster_msg_sticker_limit));
        } else {
            rr5.Y(eh9.l0(this), null, null, new ws6(this, str, null, (byte) 0), 3);
        }
    }

    public final ne7 L() {
        y01 y01Var;
        Bitmap bitmap;
        Bitmap bitmap2 = this.M;
        if (bitmap2 == null || (bitmap = this.L) == null) {
            y01Var = null;
        } else {
            int width = bitmap.getWidth();
            Bitmap bitmap3 = this.L;
            bitmap3.getClass();
            y01Var = new y01(bitmap2, width, bitmap3.getHeight(), this.P, this.O);
        }
        return new ne7(this.J, this.K, y01Var, this.Q, new HashMap(this.S), new HashMap(this.T), (qu0) this.U.getValue(), this.R, v() != null);
    }

    public final void M(fp6 fp6Var) {
        et etVar = this.H;
        etVar.addLast(fp6Var);
        while (etVar.Z > 40) {
            etVar.removeFirst();
        }
        this.q.setValue(Boolean.TRUE);
    }

    public final void N() {
        rr5.Y(eh9.l0(this), null, null, new gb((Object) this, (ek1) null, (byte) 22), 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a3, code lost:
    
        if (h0(r0, true, r7) == r11) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object O(fk1 fk1Var) {
        ys6 ys6Var;
        cs6 cs6Var;
        if (fk1Var instanceof ys6) {
            ys6Var = (ys6) fk1Var;
            int i = ys6Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ys6Var.k0 = i - Integer.MIN_VALUE;
            } else {
                ys6Var = new ys6(this, fk1Var);
            }
        }
        ys6 ys6Var2 = ys6Var;
        Object objX0 = ys6Var2.i0;
        int i2 = ys6Var2.k0;
        Object obj = jm1.X;
        if (i2 == 0) {
            x32.R(objX0);
            cs6 cs6Var2 = s().n;
            if (cs6Var2 == null) {
                return Boolean.FALSE;
            }
            Uri uri = Uri.parse(cs6Var2.a);
            lt9 lt9Var = new lt9(cs6Var2.b, cs6Var2.c, cs6Var2.d, 0, cs6Var2.e);
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            zs6 zs6Var = new zs6(this, uri, cs6Var2, lt9Var, null, (byte) 0);
            ys6Var2.h0 = cs6Var2;
            ys6Var2.k0 = 1;
            objX0 = rr5.x0(mw1Var, zs6Var, ys6Var2);
            if (objX0 != obj) {
                cs6Var = cs6Var2;
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objX0);
            R();
            return Boolean.TRUE;
        }
        cs6Var = ys6Var2.h0;
        x32.R(objX0);
        Bitmap bitmap = (Bitmap) objX0;
        if (bitmap == null) {
            return Boolean.FALSE;
        }
        cs6 cs6Var3 = s().n;
        if (!tt3.o0(cs6Var3 != null ? cs6Var3.a : null, cs6Var.a)) {
            return Boolean.FALSE;
        }
        ys6Var2.h0 = null;
        ys6Var2.k0 = 2;
    }

    public final void Q() {
        h();
        m();
        Boolean bool = Boolean.FALSE;
        this.v.setValue(bool);
        mr6 mr6Var = this.c;
        ek1 ek1Var = null;
        if (mr6Var != null) {
            w31 w31VarL0 = eh9.l0(this);
            px1 px1Var = w32.a;
            rr5.Y(w31VarL0, mw1.Z, null, new ns6(mr6Var, ek1Var, (byte) 2), 2);
        }
        this.L = null;
        this.M = null;
        this.N = null;
        this.O = null;
        this.P = null;
        this.Q = ge2.X;
        this.R = null;
        this.m.setValue(bool);
        e0(false);
        this.V.b();
        i(new vq6((byte) 14));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R() {
        g76 g76Var;
        om8 om8Var;
        Bitmap bitmap = this.L;
        fp6 fp6VarS = s();
        boolean z = ((Boolean) this.v.getValue()).booleanValue() || s().n != null;
        sm8 sm8Var = this.e0;
        sm8Var.getClass();
        fp6VarS.getClass();
        hf2 hf2Var = fp6VarS.h.k;
        ek1 ek1Var = null;
        if (bitmap != null && !bitmap.isRecycled() && hf2Var != hf2.Y) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            float fB = 1.0f;
            float fA = bf2.a(fp6VarS, width, height, width, 1.0f);
            if (hf2Var != hf2.Z || z || !((Boolean) rr8.b.getValue()).booleanValue() || fA < 1.3f) {
                g76Var = null;
                if (g76Var == null) {
                    float fMin = Math.min((((Number) g76Var.X).floatValue() * 4.0f) / width, 2048.0f / Math.max(width, height));
                    if (fMin >= 1.0f) {
                        fB = fMin;
                    }
                } else {
                    fB = bf2.b(fA, width, height);
                }
                om8Var = new om8(bitmap, hf2Var, u06.b(width, fB, 2), u06.b(height, fB, 2), g76Var);
                if (!om8Var.a(sm8Var.j)) {
                    sm8Var.j = om8Var;
                    if (om8Var.a(sm8Var.i)) {
                        sm8Var.e();
                    } else {
                        sm8Var.e();
                        sm8Var.k = rr5.Y(sm8Var.b, null, null, new ub7((Object) sm8Var, (Object) om8Var, ek1Var, (byte) 20), 3);
                    }
                }
            } else {
                float fMin2 = Math.min(1.0f, (float) Math.sqrt(300000.0f / (r9 * r10)));
                int iB = u06.b(width, fMin2, 16);
                int iB2 = u06.b(height, fMin2, 16);
                if (fA / fMin2 >= 1.3f) {
                    g76Var = new g76(Integer.valueOf(iB), Integer.valueOf(iB2));
                }
                if (g76Var == null) {
                }
                om8Var = new om8(bitmap, hf2Var, u06.b(width, fB, 2), u06.b(height, fB, 2), g76Var);
                if (!om8Var.a(sm8Var.j)) {
                }
            }
        } else if (sm8Var.k != null || sm8Var.g != null || sm8Var.j != null) {
            sm8Var.e();
            sm8Var.j = null;
            sm8Var.i = null;
            sm8Var.g = null;
            sm8Var.h = null;
            sm8Var.e.a();
        }
        this.Z.b(dj9.a);
        Y();
    }

    public final void S() {
        if (t() instanceof gp6) {
            d0(hp6.a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008f A[PHI: r10 r11
      0x008f: PHI (r10v4 android.graphics.Bitmap) = (r10v3 android.graphics.Bitmap), (r10v10 android.graphics.Bitmap) binds: [B:32:0x008c, B:18:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x008f: PHI (r11v10 java.lang.Object) = (r11v9 java.lang.Object), (r11v1 java.lang.Object) binds: [B:32:0x008c, B:18:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object T(mr6 mr6Var, fk1 fk1Var) {
        at6 at6Var;
        mr6 mr6Var2;
        Bitmap bitmap;
        hm8 hm8Var;
        if (fk1Var instanceof at6) {
            at6Var = (at6) fk1Var;
            int i = at6Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                at6Var.l0 = i - Integer.MIN_VALUE;
            } else {
                at6Var = new at6(this, fk1Var);
            }
        }
        Object objX0 = at6Var.j0;
        int i2 = at6Var.l0;
        byte b = 4;
        byte b2 = 3;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = null;
        Object obj = jm1.X;
        if (i2 == 0) {
            x32.R(objX0);
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            ns6 ns6Var = new ns6(mr6Var, ek1Var, b2);
            at6Var.h0 = mr6Var;
            at6Var.l0 = 1;
            objX0 = rr5.x0(mw1Var, ns6Var, at6Var);
            if (objX0 != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                bitmap = at6Var.i0;
                mr6Var2 = at6Var.h0;
                x32.R(objX0);
                px1 px1Var2 = w32.a;
                mw1 mw1Var2 = mw1.Z;
                ns6 ns6Var2 = new ns6(mr6Var2, ek1Var, b);
                at6Var.h0 = null;
                at6Var.i0 = bitmap;
                at6Var.l0 = 3;
                objX0 = rr5.x0(mw1Var2, ns6Var2, at6Var);
                if (objX0 != obj) {
                    hm8Var = (hm8) objX0;
                    if (hm8Var != null) {
                    }
                    return dj9Var;
                }
                return obj;
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    x32.R(objX0);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bitmap = at6Var.i0;
            x32.R(objX0);
            hm8Var = (hm8) objX0;
            if (hm8Var != null) {
                int i3 = hm8Var.b;
                int i4 = hm8Var.a;
                if (i4 == bitmap.getWidth() && i3 == bitmap.getHeight()) {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i4, i3, Bitmap.Config.ALPHA_8);
                    bitmapCreateBitmap.getClass();
                    if (bitmapCreateBitmap.getRowBytes() == i4) {
                        bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(hm8Var.c));
                        at6Var.h0 = null;
                        at6Var.i0 = null;
                        at6Var.l0 = 4;
                        if (g(bitmapCreateBitmap, at6Var) == obj) {
                            return obj;
                        }
                    }
                }
            }
            return dj9Var;
        }
        mr6Var = at6Var.h0;
        x32.R(objX0);
        Bitmap bitmap2 = (Bitmap) objX0;
        if (bitmap2 != null) {
            at6Var.h0 = mr6Var;
            at6Var.i0 = bitmap2;
            at6Var.l0 = 2;
            if (h0(bitmap2, false, at6Var) != obj) {
                mr6Var2 = mr6Var;
                bitmap = bitmap2;
                px1 px1Var22 = w32.a;
                mw1 mw1Var22 = mw1.Z;
                ns6 ns6Var22 = new ns6(mr6Var2, ek1Var, b);
                at6Var.h0 = null;
                at6Var.i0 = bitmap;
                at6Var.l0 = 3;
                objX0 = rr5.x0(mw1Var22, ns6Var22, at6Var);
                if (objX0 != obj) {
                }
            }
            return obj;
        }
        return dj9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0181, code lost:
    
        if (r3.g(r1, r7) == r15) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [cs6, ek1, mr6] */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.graphics.Bitmap, cs6, mr6] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object U(cs6 cs6Var, fk1 fk1Var) {
        bt6 bt6Var;
        cs6 cs6Var2;
        Bitmap bitmap;
        it6 it6Var;
        mr6 mr6Var;
        ?? r4;
        mr6 mr6Var2;
        ls9 ls9Var;
        Bitmap bitmap2;
        ?? r42;
        hm8 hm8Var;
        if (fk1Var instanceof bt6) {
            bt6Var = (bt6) fk1Var;
            int i = bt6Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                bt6Var.m0 = i - Integer.MIN_VALUE;
            } else {
                bt6Var = new bt6(this, fk1Var);
            }
        }
        bt6 bt6Var2 = bt6Var;
        Object objX0 = bt6Var2.k0;
        int i2 = bt6Var2.m0;
        byte b = 5;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objX0);
            Uri uri = Uri.parse(cs6Var.a);
            lt9 lt9Var = new lt9(cs6Var.b, cs6Var.c, cs6Var.d, 0, cs6Var.e);
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            zs6 zs6Var = new zs6(this, uri, cs6Var, lt9Var, null, (byte) 1);
            bt6Var2.h0 = cs6Var;
            bt6Var2.m0 = 1;
            objX0 = rr5.x0(mw1Var, zs6Var, bt6Var2);
            if (objX0 != jm1Var) {
                cs6Var2 = cs6Var;
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                Bitmap bitmap3 = bt6Var2.i0;
                cs6 cs6Var3 = bt6Var2.h0;
                x32.R(objX0);
                bitmap = bitmap3;
                cs6Var2 = cs6Var3;
                this.v.setValue(Boolean.TRUE);
                it6Var = this;
                mr6Var = it6Var.c;
                if (mr6Var != null) {
                    px1 px1Var2 = w32.a;
                    mw1 mw1Var2 = mw1.Z;
                    r4 = 0;
                    as asVar = new as(mr6Var, cs6Var2, it6Var, false ? 1 : 0, (byte) 28);
                    bt6Var2.h0 = null;
                    bt6Var2.i0 = bitmap;
                    bt6Var2.j0 = mr6Var;
                    bt6Var2.m0 = 3;
                    objX0 = rr5.x0(mw1Var2, asVar, bt6Var2);
                    if (objX0 != jm1Var) {
                        mr6Var2 = mr6Var;
                        ls9Var = (ls9) objX0;
                        if (ls9Var != null) {
                        }
                    }
                    return jm1Var;
                }
                return dj9Var;
            }
            if (i2 == 3) {
                mr6Var2 = bt6Var2.j0;
                Bitmap bitmap4 = bt6Var2.i0;
                x32.R(objX0);
                bitmap = bitmap4;
                r4 = 0;
                it6Var = this;
                ls9Var = (ls9) objX0;
                if (ls9Var != null) {
                    it6Var.d0 = ls9Var;
                    it6Var.f0 = true;
                    it6Var.p.setValue(ls9Var.Y.m);
                    px1 px1Var3 = w32.a;
                    mw1 mw1Var3 = mw1.Z;
                    ns6 ns6Var = new ns6(mr6Var2, r4, b);
                    bt6Var2.h0 = r4;
                    bt6Var2.i0 = bitmap;
                    bt6Var2.j0 = r4;
                    bt6Var2.m0 = 4;
                    objX0 = rr5.x0(mw1Var3, ns6Var, bt6Var2);
                    if (objX0 != jm1Var) {
                        bitmap2 = bitmap;
                        r42 = r4;
                        hm8Var = (hm8) objX0;
                        if (hm8Var != null) {
                        }
                        it6Var.e0(true);
                        it6Var.V.b();
                        it6Var.R();
                        return dj9Var;
                    }
                    return jm1Var;
                }
                return dj9Var;
            }
            if (i2 != 4) {
                if (i2 != 5) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(objX0);
                it6Var = this;
                it6Var.e0(true);
                it6Var.V.b();
                it6Var.R();
                return dj9Var;
            }
            bitmap2 = bt6Var2.i0;
            x32.R(objX0);
            it6Var = this;
            r42 = 0;
            hm8Var = (hm8) objX0;
            if (hm8Var != null) {
                int i3 = hm8Var.b;
                int i4 = hm8Var.a;
                if (i4 == bitmap2.getWidth() && i3 == bitmap2.getHeight()) {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i4, i3, Bitmap.Config.ALPHA_8);
                    bitmapCreateBitmap.getClass();
                    if (bitmapCreateBitmap.getRowBytes() == i4) {
                        bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(hm8Var.c));
                        bt6Var2.h0 = r42;
                        bt6Var2.i0 = r42;
                        bt6Var2.j0 = r42;
                        bt6Var2.m0 = 5;
                    }
                }
            }
            it6Var.e0(true);
            it6Var.V.b();
            it6Var.R();
            return dj9Var;
        }
        cs6Var2 = bt6Var2.h0;
        x32.R(objX0);
        Bitmap bitmap5 = (Bitmap) objX0;
        if (bitmap5 == null) {
            c0(fp6.a(s(), null, null, null, null, null, null, 0.0f, null, null, null, null, null, 0, null, null, 24575));
            H();
            this.E.i(new Integer(R.string.poster_msg_video_gone));
            return dj9Var;
        }
        bt6Var2.h0 = cs6Var2;
        bt6Var2.i0 = bitmap5;
        bt6Var2.m0 = 2;
        if (h0(bitmap5, true, bt6Var2) != jm1Var) {
            bitmap = bitmap5;
            this.v.setValue(Boolean.TRUE);
            it6Var = this;
            mr6Var = it6Var.c;
            if (mr6Var != null) {
            }
            return dj9Var;
        }
        return jm1Var;
    }

    public final void V() {
        if (s().n != null) {
            W();
            return;
        }
        Bitmap bitmap = this.L;
        if (bitmap != null && r() == null) {
            hc6 hc6Var = new hc6();
            this.b0 = hc6Var;
            a0(Float.valueOf(0.0f));
            this.c0 = rr5.Y(eh9.l0(this), null, null, new ey4(this, hc6Var, bitmap, null), 3);
        }
    }

    public final void W() {
        Bitmap bitmap;
        mr6 mr6Var;
        cs6 cs6Var = s().n;
        if (cs6Var == null || (bitmap = this.L) == null || (mr6Var = this.c) == null || r() != null) {
            return;
        }
        this.f0 = true;
        long jW = w() * 1000;
        long j = cs6Var.f;
        br1 br1Var = (br1) this.p.getValue();
        hc6 hc6Var = new hc6();
        this.b0 = hc6Var;
        a0(Float.valueOf(0.0f));
        this.g0 = new hg9(cs6Var.a, Long.valueOf(j), Long.valueOf(jW));
        Y();
        this.c0 = rr5.Y(eh9.l0(this), null, null, new et6(mr6Var, this, hc6Var, bitmap, new z66(this, hc6Var, (byte) 20), cs6Var, j, jW, br1Var, null), 3);
    }

    public final void X() {
        jp6 jp6VarT = t();
        ek1 ek1Var = null;
        gp6 gp6Var = jp6VarT instanceof gp6 ? (gp6) jp6VarT : null;
        if (gp6Var == null) {
            return;
        }
        rr5.Y(eh9.l0(this), null, null, new vs4(this, gp6Var, ek1Var, (byte) 24), 3);
    }

    public final void Y() {
        yi8 yi8Var = this.X;
        ek1 ek1Var = null;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        an5 an5Var = this.W;
        synchronized (an5Var.c) {
            if (an5Var.e != null) {
                an5Var.e = null;
                an5Var.c.notifyAll();
            }
        }
        if (q()) {
            this.X = rr5.Y(eh9.l0(this), null, null, new qs6(this, ek1Var, (byte) 2), 3);
        }
    }

    public final void Z(boolean z) {
        this.l.setValue(Boolean.valueOf(z));
    }

    public final void a0(Float f) {
        this.o.setValue(f);
    }

    public final void b0(boolean z) {
        this.k.setValue(Boolean.valueOf(z));
    }

    public final void c0(fp6 fp6Var) {
        this.g.setValue(fp6Var);
    }

    @Override // defpackage.iu9
    public final void d() {
        sm8 sm8Var = this.e0;
        sm8Var.e();
        sm8Var.n.close();
        m0();
        ls9 ls9Var = this.d0;
        if (ls9Var != null) {
            ls9Var.close();
        }
        this.d0 = null;
        yi8 yi8Var = this.X;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        an5 an5Var = this.W;
        synchronized (an5Var.c) {
            an5Var.f = true;
            an5Var.e = null;
            an5Var.c.notifyAll();
        }
        fs6 fs6Var = this.C;
        if (fs6Var != null) {
            fs6Var.a();
        }
        this.Z.d(null);
        this.V.b();
        this.Y.close();
        synchronized (jc6.b) {
            try {
                OrtSession ortSession = jc6.a;
                if (ortSession != null) {
                    ortSession.close();
                }
            } catch (Throwable unused) {
            }
            jc6.a = null;
        }
    }

    public final void d0(jp6 jp6Var) {
        this.B.setValue(jp6Var);
    }

    public final void e(fm8 fm8Var) {
        if (s().j.size() >= 30) {
            this.E.i(Integer.valueOf(R.string.poster_msg_sticker_limit));
            return;
        }
        String string = UUID.randomUUID().toString();
        string.getClass();
        String strA0 = rp8.A0(10, string);
        int iHashCode = strA0.hashCode();
        i(new ox3((Object) strA0, (Object) fm8Var, (Object) new d2a(iHashCode, iHashCode >> 31), (byte) 20));
        i0(new iu7(strA0));
    }

    public final void e0(boolean z) {
        this.n.setValue(Boolean.valueOf(z));
    }

    public final void f() {
        b0(true);
        H();
        R();
    }

    public final void f0(int i) {
        cs6 cs6Var;
        cs6 cs6Var2 = s().n;
        List list = cp6.a;
        ek1 ek1Var = null;
        int iA = cp6.a(i, cs6Var2 != null ? Long.valueOf(cs6Var2.b) : null);
        c0(fp6.a(s(), null, null, null, null, null, null, 0.0f, null, null, null, null, null, 0, cs6Var2 != null ? cs6.a(cs6Var2, v62.C(cs6Var2.f, 0L, Math.max(0L, cs6Var2.b - (iA * 1000)))) : null, lm5.a(s().o, null, iA, null, 0, 0L, 29), 8191));
        b0(true);
        H();
        if (cs6Var2 != null && ((cs6Var = s().n) == null || cs6Var.f != cs6Var2.f)) {
            this.k0 = rr5.Y(eh9.l0(this), null, null, new qs6(this, ek1Var, (byte) 3), 3);
        } else if (cs6Var2 != null) {
            u0();
        } else {
            Y();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(Bitmap bitmap, fk1 fk1Var) {
        ks6 ks6Var;
        Bitmap bitmap2;
        Bitmap bitmap3;
        Bitmap bitmap4;
        Bitmap bitmap5;
        it6 it6Var;
        Bitmap bitmap6;
        it6 it6Var2;
        if (fk1Var instanceof ks6) {
            ks6Var = (ks6) fk1Var;
            int i = ks6Var.n0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ks6Var.n0 = i - Integer.MIN_VALUE;
            } else {
                ks6Var = new ks6(this, fk1Var);
            }
        }
        Object objX0 = ks6Var.l0;
        int i2 = ks6Var.n0;
        dj9 dj9Var = dj9.a;
        byte b = 1;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objX0);
            Bitmap bitmap7 = this.L;
            if (bitmap7 == null || (bitmap2 = this.M) == null) {
                return dj9Var;
            }
            this.N = bitmap;
            px1 px1Var = w32.a;
            ls6 ls6Var = new ls6(bitmap, bitmap2, ek1Var, b);
            ks6Var.h0 = bitmap;
            ks6Var.i0 = bitmap7;
            ks6Var.j0 = bitmap2;
            ks6Var.n0 = 1;
            Object objX02 = rr5.x0(px1Var, ls6Var, ks6Var);
            if (objX02 != jm1Var) {
                bitmap3 = bitmap;
                bitmap4 = bitmap2;
                bitmap5 = bitmap7;
                objX0 = objX02;
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it6Var2 = ks6Var.k0;
                x32.R(objX0);
                it6Var2.R = (RectF) objX0;
                e0(true);
                this.V.b();
                return dj9Var;
            }
            it6Var = ks6Var.k0;
            bitmap5 = ks6Var.i0;
            bitmap6 = ks6Var.h0;
            x32.R(objX0);
            it6Var.P = (Bitmap) objX0;
            px1 px1Var2 = w32.a;
            qe qeVar = new qe(bitmap6, ek1Var, (byte) 4);
            ks6Var.h0 = null;
            ks6Var.i0 = bitmap5;
            ks6Var.j0 = null;
            ks6Var.k0 = this;
            ks6Var.n0 = 3;
            objX0 = rr5.x0(px1Var2, qeVar, ks6Var);
            if (objX0 != jm1Var) {
                it6Var2 = this;
                it6Var2.R = (RectF) objX0;
                e0(true);
                this.V.b();
                return dj9Var;
            }
            return jm1Var;
        }
        bitmap4 = ks6Var.j0;
        bitmap5 = ks6Var.i0;
        bitmap3 = ks6Var.h0;
        x32.R(objX0);
        objX0.getClass();
        Bitmap bitmap8 = (Bitmap) objX0;
        this.O = bitmap8;
        px1 px1Var3 = w32.a;
        ls6 ls6Var2 = new ls6(bitmap4, bitmap8, ek1Var, (byte) 0);
        ks6Var.h0 = bitmap3;
        ks6Var.i0 = bitmap5;
        ks6Var.j0 = null;
        ks6Var.k0 = this;
        ks6Var.n0 = 2;
        objX0 = rr5.x0(px1Var3, ls6Var2, ks6Var);
        if (objX0 != jm1Var) {
            it6Var = this;
            bitmap6 = bitmap3;
            it6Var.P = (Bitmap) objX0;
            px1 px1Var22 = w32.a;
            qe qeVar2 = new qe(bitmap6, ek1Var, (byte) 4);
            ks6Var.h0 = null;
            ks6Var.i0 = bitmap5;
            ks6Var.j0 = null;
            ks6Var.k0 = this;
            ks6Var.n0 = 3;
            objX0 = rr5.x0(px1Var22, qeVar2, ks6Var);
            if (objX0 != jm1Var) {
            }
        }
        return jm1Var;
    }

    public final void g0(h13 h13Var) {
        lm5 lm5Var = (lm5) h13Var.b(s().o);
        if (tt3.o0(lm5Var, s().o)) {
            return;
        }
        c0(fp6.a(s(), null, null, null, null, null, null, 0.0f, null, null, null, null, null, 0, null, lm5Var, 16383));
        H();
    }

    public final void h() {
        boolean z = r() != null;
        m0();
        this.f0 = false;
        if (z) {
            Y();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h0(Bitmap bitmap, boolean z, fk1 fk1Var) {
        ft6 ft6Var;
        Bitmap bitmap2;
        it6 it6Var;
        it6 it6Var2;
        List list;
        if (fk1Var instanceof ft6) {
            ft6Var = (ft6) fk1Var;
            int i = ft6Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ft6Var.m0 = i - Integer.MIN_VALUE;
            } else {
                ft6Var = new ft6(this, fk1Var);
            }
        }
        Object objX0 = ft6Var.k0;
        int i2 = ft6Var.m0;
        byte b = 1;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objX0);
            this.L = bitmap;
            px1 px1Var = w32.a;
            is6 is6Var = new is6(bitmap, this, ek1Var, b);
            ft6Var.h0 = bitmap;
            ft6Var.i0 = this;
            ft6Var.j0 = z;
            ft6Var.m0 = 1;
            objX0 = rr5.x0(px1Var, is6Var, ft6Var);
            if (objX0 != jm1Var) {
                bitmap2 = bitmap;
                it6Var = this;
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it6Var2 = ft6Var.i0;
            x32.R(objX0);
            list = (List) objX0;
            it6Var2.Q = list;
            this.N = null;
            this.O = null;
            this.P = null;
            this.R = null;
            e0(false);
            this.m.setValue(Boolean.TRUE);
            this.V.b();
            b0(true);
            R();
            return dj9.a;
        }
        z = ft6Var.j0;
        it6Var = ft6Var.i0;
        bitmap2 = ft6Var.h0;
        x32.R(objX0);
        it6Var.M = (Bitmap) objX0;
        if (z) {
            list = ge2.X;
            it6Var2 = this;
            it6Var2.Q = list;
            this.N = null;
            this.O = null;
            this.P = null;
            this.R = null;
            e0(false);
            this.m.setValue(Boolean.TRUE);
            this.V.b();
            b0(true);
            R();
            return dj9.a;
        }
        px1 px1Var2 = w32.a;
        qe qeVar = new qe(bitmap2, ek1Var, (byte) 5);
        ft6Var.h0 = null;
        ft6Var.i0 = this;
        ft6Var.j0 = z;
        ft6Var.m0 = 2;
        objX0 = rr5.x0(px1Var2, qeVar, ft6Var);
        if (objX0 != jm1Var) {
            it6Var2 = this;
            list = (List) objX0;
            it6Var2.Q = list;
            this.N = null;
            this.O = null;
            this.P = null;
            this.R = null;
            e0(false);
            this.m.setValue(Boolean.TRUE);
            this.V.b();
            b0(true);
            R();
            return dj9.a;
        }
        return jm1Var;
    }

    public final void i(h13 h13Var) {
        fp6 fp6VarS = s();
        fp6 fp6Var = (fp6) h13Var.b(fp6VarS);
        if (tt3.o0(fp6Var, fp6VarS)) {
            return;
        }
        fp6 fp6Var2 = this.I;
        if (fp6Var2 != null) {
            fp6VarS = fp6Var2;
        }
        M(fp6VarS);
        this.I = null;
        c0(fp6Var);
        f();
    }

    public final void i0(lu7 lu7Var) {
        lu7Var.getClass();
        if (lu7Var.equals(A())) {
            return;
        }
        this.h.setValue(lu7Var);
        Y();
    }

    public final void j0(long j, boolean z) {
        cs6 cs6Var = s().n;
        if (cs6Var == null) {
            return;
        }
        List list = cp6.a;
        long jC = v62.C(j, 0L, Math.max(0L, cs6Var.b - (w() * 1000)));
        if (jC != cs6Var.f) {
            c0(fp6.a(s(), null, null, null, null, null, null, 0.0f, null, null, null, null, null, 0, cs6.a(cs6Var, jC), null, 24575));
            b0(true);
        }
        if (z) {
            H();
            yi8 yi8Var = this.k0;
            ek1 ek1Var = null;
            if (yi8Var != null) {
                yi8Var.j(null);
            }
            this.k0 = rr5.Y(eh9.l0(this), null, null, new qs6(this, ek1Var, (byte) 4), 3);
        }
    }

    public final void k() {
        this.N = null;
        this.O = null;
        this.P = null;
        this.R = null;
        e0(false);
        this.V.b();
    }

    public final File k0() {
        File file = new File(this.b.getCacheDir(), "shared/poster");
        file.mkdirs();
        long jCurrentTimeMillis = System.currentTimeMillis() - 3600000;
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.lastModified() < jCurrentTimeMillis) {
                    file2.delete();
                }
            }
        }
        return file;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0071, code lost:
    
        if (g(r10, r0) == r6) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l0(fk1 fk1Var) {
        gt6 gt6Var;
        Bitmap bitmap;
        if (fk1Var instanceof gt6) {
            gt6Var = (gt6) fk1Var;
            int i = gt6Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                gt6Var.k0 = i - Integer.MIN_VALUE;
            } else {
                gt6Var = new gt6(this, fk1Var);
            }
        }
        Object objX0 = gt6Var.i0;
        int i2 = gt6Var.k0;
        byte b = 2;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = null;
        Object obj = jm1.X;
        if (i2 == 0) {
            x32.R(objX0);
            bitmap = this.L;
            if (bitmap != null) {
                Bitmap bitmapC = this.e0.c(bitmap);
                if (bitmapC == null) {
                    bitmapC = bitmap;
                }
                px1 px1Var = w32.a;
                is6 is6Var = new is6(bitmapC, this, ek1Var, b);
                gt6Var.h0 = bitmap;
                gt6Var.k0 = 1;
                objX0 = rr5.x0(px1Var, is6Var, gt6Var);
                if (objX0 != obj) {
                }
                return obj;
            }
            return dj9Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objX0);
            this.V.b();
            R();
            return dj9Var;
        }
        bitmap = gt6Var.h0;
        x32.R(objX0);
        Bitmap bitmap2 = (Bitmap) objX0;
        if (this.L == bitmap) {
            this.M = bitmap2;
            Bitmap bitmap3 = this.N;
            if (bitmap3 != null) {
                gt6Var.h0 = null;
                gt6Var.k0 = 2;
            }
            this.V.b();
            R();
            return dj9Var;
        }
        return dj9Var;
    }

    public final void m() {
        ls9 ls9Var = this.d0;
        if (ls9Var != null) {
            ls9Var.close();
        }
        this.d0 = null;
        mr6 mr6Var = this.c;
        if (mr6Var != null) {
            iq9 iq9Var = iq9.a;
            try {
                kp2.w0(new File(mr6Var.a, "videocut"));
            } catch (Throwable unused) {
            }
        }
    }

    public final void m0() {
        hc6 hc6Var = this.b0;
        if (hc6Var != null) {
            hc6Var.a = true;
            try {
                OrtSession.RunOptions runOptions = hc6Var.b;
                if (runOptions != null) {
                    runOptions.setTerminate(true);
                }
            } catch (Throwable unused) {
            }
        }
        yi8 yi8Var = this.c0;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        a0(null);
        this.b0 = null;
        this.g0 = null;
    }

    public final void n() {
        fp6 fp6Var = this.I;
        if (fp6Var == null) {
            return;
        }
        this.I = null;
        if (fp6Var.equals(s())) {
            return;
        }
        M(fp6Var);
        f();
    }

    public final void n0(h13 h13Var, boolean z) {
        z66 z66Var = new z66(this, h13Var, (byte) 22);
        if (z) {
            C(z66Var);
        } else {
            i(z66Var);
        }
    }

    public final void o(jp6 jp6Var) {
        this.C = null;
        d0(jp6Var == null ? hp6.a : jp6Var);
        if (jp6Var == null) {
            this.E.i(Integer.valueOf(R.string.poster_msg_export_failed));
        } else {
            e86 e86Var = this.A;
            if (!((Boolean) e86Var.getValue()).booleanValue()) {
                e86Var.setValue(Boolean.TRUE);
            }
        }
        Y();
    }

    public final void o0(String str, boolean z, h13 h13Var) {
        str.getClass();
        hs6 hs6Var = new hs6((byte) 1, h13Var, str);
        if (z) {
            C(hs6Var);
        } else {
            i(hs6Var);
        }
    }

    public final boolean p() {
        return ((Boolean) this.l.getValue()).booleanValue();
    }

    public final void p0(String str, boolean z, h13 h13Var) {
        str.getClass();
        hs6 hs6Var = new hs6((byte) 0, h13Var, str);
        if (z) {
            C(hs6Var);
        } else {
            i(hs6Var);
        }
    }

    public final boolean q() {
        e86 e86Var = hb6.a;
        if (!hb6.a().e || ((Boolean) this.x.getValue()).booleanValue() || !this.z || ((wr6) this.d.getValue()) != wr6.h0 || !tt3.o0(A(), hu7.a) || this.y || (t() instanceof ip6) || s().c.isEmpty()) {
            return false;
        }
        return s().n == null || r() == null;
    }

    public final int q0() {
        List list = us9.a;
        int iH = this.m0.h();
        ArrayList arrayListR0 = r0();
        if (arrayListR0.contains(Integer.valueOf(iH))) {
            return iH;
        }
        ArrayList arrayList = new ArrayList();
        int size = arrayListR0.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListR0.get(i);
            i++;
            if (((Number) obj).intValue() <= iH) {
                arrayList.add(obj);
            }
        }
        Integer num = (Integer) i81.T0(arrayList);
        if (num != null) {
            return num.intValue();
        }
        Integer num2 = (Integer) i81.W0(arrayListR0);
        if (num2 != null) {
            return num2.intValue();
        }
        return 30;
    }

    public final Float r() {
        return (Float) this.o.getValue();
    }

    public final ArrayList r0() {
        or6 or6Var = s().a;
        int iS0 = s0();
        or6Var.getClass();
        g76 g76VarA = us9.a(or6Var, iS0);
        int iIntValue = ((Number) g76VarA.X).intValue();
        int iIntValue2 = ((Number) g76VarA.Y).intValue();
        List list = us9.b;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int iIntValue3 = ((Number) obj).intValue();
            if (iIntValue3 == 24 || n69.o0.E(iIntValue, iIntValue2, iIntValue3)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final fp6 s() {
        return (fp6) this.g.getValue();
    }

    public final int s0() {
        Integer num = (Integer) this.n0.getValue();
        if (num != null) {
            return num.intValue();
        }
        List list = us9.a;
        int iH = this.l0.h();
        e86 e86Var = hb6.a;
        int i = hb6.a().i ? 1080 : 720;
        List listT0 = t0();
        if (listT0.isEmpty()) {
            return 720;
        }
        if (listT0.contains(Integer.valueOf(iH))) {
            return iH;
        }
        if (iH <= 0) {
            iH = i;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listT0) {
            if (((Number) obj).intValue() <= iH) {
                arrayList.add(obj);
            }
        }
        Integer num2 = (Integer) i81.T0(arrayList);
        return num2 != null ? num2.intValue() : ((Number) i81.X0(listT0)).intValue();
    }

    public final jp6 t() {
        return (jp6) this.B.getValue();
    }

    public final List t0() {
        Integer num = (Integer) this.n0.getValue();
        if (num != null) {
            return r55.Y(Integer.valueOf(num.intValue()));
        }
        ArrayList arrayListP = n69.p(s().a);
        ArrayList arrayList = new ArrayList();
        int size = arrayListP.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListP.get(i);
            i++;
            if (((Number) obj).intValue() < 1440 || !x()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean u() {
        return ((Boolean) this.m.getValue()).booleanValue();
    }

    public final void u0() {
        cs6 cs6Var = s().n;
        if (cs6Var == null) {
            return;
        }
        long jW = w() * 1000;
        hg9 hg9Var = this.g0;
        if (r() == null || hg9Var == null || !tt3.o0(hg9Var.X, cs6Var.a) || ((Number) hg9Var.Y).longValue() != cs6Var.f || jW > ((Number) hg9Var.Z).longValue()) {
            if (r() == null && v() != null) {
                Y();
                return;
            }
            boolean z = this.f0;
            m0();
            m();
            k();
            R();
            if (z) {
                W();
            }
        }
    }

    public final ls9 v() {
        ls9 ls9Var;
        cs6 cs6Var = s().n;
        if (cs6Var != null && (ls9Var = this.d0) != null) {
            String str = cs6Var.a;
            long j = cs6Var.f;
            long jW = w() * 1000;
            str.getClass();
            if (!ls9Var.j0 && ls9Var.Y.a(j, jW, str)) {
                return ls9Var;
            }
        }
        return null;
    }

    public final boolean v0(Bitmap bitmap, dl3 dl3Var, OutputStream outputStream) {
        Bitmap bitmapCreateBitmap;
        int iB = dl3Var != dl3.PNG ? v62.B(s().m, 1, 100) : 100;
        if (dl3Var == dl3.JPEG && bitmap.hasAlpha()) {
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.drawColor(-16777216);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        } else {
            bitmapCreateBitmap = bitmap;
        }
        bitmapCreateBitmap.getClass();
        boolean zCompress = bitmapCreateBitmap.compress(dl3Var.Z, iB, outputStream);
        if (bitmapCreateBitmap != bitmap) {
            bitmapCreateBitmap.recycle();
        }
        return zCompress;
    }

    public final int w() {
        List list = cp6.a;
        int i = s().o.b;
        cs6 cs6Var = s().n;
        return cp6.a(i, cs6Var != null ? Long.valueOf(cs6Var.b) : null);
    }

    public final boolean x() {
        return ((Boolean) this.i0.getValue()).booleanValue();
    }

    public final boolean y() {
        if (((wr6) this.d.getValue()) != wr6.h0 || !((Boolean) this.k.getValue()).booleanValue()) {
            return false;
        }
        if (u()) {
            return true;
        }
        List list = s().b;
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((tr6) it.next()).a);
        }
        return !arrayList.equals(this.G);
    }

    public final Set z() {
        return (Set) this.f.getValue();
    }
}
