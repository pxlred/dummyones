package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i53 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public Object k0;
    public Object l0;
    public final /* synthetic */ Object m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i53(boolean z, zq5 zq5Var, zq5 zq5Var2, zq5 zq5Var3, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 16;
        this.j0 = z;
        this.k0 = zq5Var;
        this.l0 = zq5Var2;
        this.m0 = zq5Var3;
    }

    private final Object s(Object obj) {
        Object tg7Var;
        boolean z = this.j0;
        try {
            if (!z) {
                x32.R(obj);
                k35 k35Var = (k35) this.l0;
                String str = (String) this.m0;
                vb8 vb8VarA = k35Var.a.a().A();
                this.k0 = null;
                this.j0 = true;
                obj = vb8VarA.c(str, this);
                jm1 jm1Var = jm1.X;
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
            tg7Var = (xb8) obj;
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            return null;
        }
        return tg7Var;
    }

    private final Object t(Object obj) {
        boolean z = this.j0;
        if (!z) {
            x32.R(obj);
            k35 k35Var = (k35) this.k0;
            String str = ((fc5) this.l0).a;
            str.getClass();
            this.j0 = true;
            Object objI = k35Var.i(str, this);
            jm1 jm1Var = jm1.X;
            if (objI == jm1Var) {
                return jm1Var;
            }
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        ((f13) this.m0).a();
        return dj9.a;
    }

    private final Object v(Object obj) throws Throwable {
        rc8 rc8Var = (rc8) this.l0;
        boolean z = this.j0;
        ek1 ek1Var = null;
        try {
            if (!z) {
                x32.R(obj);
                m6 m6Var = new m6(new i53((bq) this.k0, rc8Var, ek1Var, (byte) 27), (byte) 8);
                dk0 dk0Var = new dk0(rc8Var, (Context) this.m0, (byte) 13);
                this.j0 = true;
                Object objA = m6Var.a(dk0Var, this);
                jm1 jm1Var = jm1.X;
                if (objA == jm1Var) {
                    return jm1Var;
                }
            } else {
                if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            Log.w("AuvalysLyrics", "translation failed", e2);
            e86 e86Var = jf9.a;
            jf9.a(new if9(rc8Var.a, hf9.Z, null));
        }
        return dj9.a;
    }

    private final Object w(Object obj) {
        Object next;
        String strT0;
        ks2 ks2Var = (ks2) this.k0;
        jm1 jm1Var = jm1.X;
        boolean z = this.j0;
        if (!z) {
            x32.R(obj);
            ye9 ye9VarQ = u02.q((bq) this.l0);
            kf9 kf9VarY = u02.y((bq) this.l0);
            String str = kf9VarY.a;
            Context context = ((bq) this.l0).a;
            context.getClass();
            ye9VarQ.getClass();
            String string = context.getApplicationContext().getSharedPreferences("lyrics_secrets", 0).getString("key_".concat(ye9VarQ.X), "");
            if (string == null) {
                string = "";
            }
            String str2 = (String) ((bq) this.l0).e.T0(ff9.b);
            Iterator it = rp8.r0((CharSequence) ((bq) this.l0).e.T0(ff9.c), new char[]{'\n'}).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (zp8.N((String) next, ye9VarQ.X.concat("="), false)) {
                    break;
                }
            }
            String str3 = (String) next;
            if (str3 != null) {
                strT0 = rp8.t0('=', str3, str3);
            } else {
                strT0 = (String) i81.L0(ye9VarQ.h0);
                if (strT0 == null) {
                    strT0 = "";
                }
            }
            ze9 ze9Var = new ze9(ye9VarQ, string, str2, strT0, str, re9.b(str), kf9VarY.b.equals("transcription") ? se9.Y : se9.X, (String) ((bq) this.l0).e.T0(ff9.e), (bu1) ((bq) this.l0).e.T0(ff9.g));
            List<k05> list = ((rc8) this.m0).b.a;
            ArrayList arrayList = new ArrayList(j81.r0(list, 10));
            for (k05 k05Var : list) {
                arrayList.add(k05Var.f ? "" : k05Var.a);
            }
            u02 u02Var = u02.D0;
            bq bqVar = (bq) this.l0;
            lu1 lu1Var = u02.E0;
            if (lu1Var == null) {
                synchronized (u02Var) {
                    lu1Var = u02.E0;
                    if (lu1Var == null) {
                        lu1Var = new lu1(bqVar.c);
                        u02.E0 = lu1Var;
                    }
                }
            }
            uv0 uv0Var = new uv0(new o50(arrayList, ze9Var, lu1Var, (ek1) null), de2.X, -2, xf0.X);
            aw0 aw0Var = new aw0(ks2Var, (bq) this.l0, (rc8) this.m0, kf9VarY);
            this.k0 = null;
            this.j0 = true;
            if (uv0Var.a(aw0Var, this) == jm1Var) {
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

    private final Object y(Object obj) {
        th6 th6Var = ((wp7) this.k0).b;
        boolean z = this.j0;
        ek1 ek1Var = null;
        if (!z) {
            x32.R(obj);
            this.j0 = true;
            obj = th6Var.b();
            if (obj == null) {
                obj = c0a.x(8000L, new jr(th6Var, ek1Var, (byte) 3), this);
            }
            jm1 jm1Var = jm1.X;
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
        dj9 dj9Var = dj9.a;
        if (obj != null) {
            th6Var.l((oc9) this.m0);
            return dj9Var;
        }
        Handler handler = io5.a;
        io5.a((Context) this.l0, R.string.library_msg_player_not_ready, new Object[0], false);
        return dj9Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Throwable {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((i53) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                return ((i53) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 2:
                return ((i53) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                return ((i53) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 4:
                return ((i53) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 5:
                return ((i53) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 6:
                return ((i53) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 7:
                return ((i53) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 8:
                return ((i53) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 9:
                return ((i53) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return ((i53) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.READING /* 11 */:
                return ((i53) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return ((i53) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 13:
                return ((i53) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 14:
                return ((i53) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 15:
                return ((i53) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 16:
                ((i53) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return dj9Var;
            case 17:
                return ((i53) o((ek1) obj2, (oc9) obj)).q(dj9Var);
            case 18:
                return ((i53) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 19:
                return ((i53) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 20:
                return ((i53) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 21:
                return ((i53) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 22:
                return ((i53) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 23:
                return ((i53) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 24:
                return ((i53) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 25:
                return ((i53) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 26:
                return ((i53) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 27:
                return ((i53) o((ek1) obj2, (ks2) obj)).q(dj9Var);
            case 28:
                return ((i53) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((i53) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.m0;
        switch (b) {
            case 0:
                return new i53((hg0) obj2, ek1Var, (byte) 0);
            case 1:
                return new i53(this.k0, this.l0, obj2, ek1Var, (byte) 1);
            case 2:
                return new i53((ic3) this.l0, (r81) obj2, ek1Var, (byte) 2);
            case 3:
                return new i53((xb8) this.l0, (r81) obj2, ek1Var, (byte) 3);
            case 4:
                return new i53((ic3) this.l0, (r81) obj2, ek1Var, (byte) 4);
            case 5:
                return new i53(this.k0, this.l0, obj2, ek1Var, (byte) 5);
            case 6:
                return new i53((Context) this.l0, (Uri) obj2, ek1Var, (byte) 6);
            case 7:
                i53 i53Var = new i53((xo6) this.l0, (Context) obj2, ek1Var, (byte) 7);
                i53Var.k0 = obj;
                return i53Var;
            case 8:
                return new i53(this.k0, this.l0, obj2, ek1Var, (byte) 8);
            case 9:
                i53 i53Var2 = new i53((e14) this.l0, (String) obj2, ek1Var, (byte) 9);
                i53Var2.k0 = obj;
                return i53Var2;
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new i53(this.k0, this.l0, obj2, ek1Var, (byte) 10);
            case DictionaryEntry.READING /* 11 */:
                return new i53(this.k0, this.l0, obj2, ek1Var, (byte) 11);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new i53(this.k0, this.l0, obj2, ek1Var, (byte) 12);
            case 13:
                return new i53(this.k0, this.l0, obj2, ek1Var, (byte) 13);
            case 14:
                i53 i53Var3 = new i53((qf1) this.l0, (kb8) obj2, ek1Var, (byte) 14);
                i53Var3.k0 = obj;
                return i53Var3;
            case 15:
                i53 i53Var4 = new i53((bq) this.l0, (ia8) obj2, ek1Var, (byte) 15);
                i53Var4.k0 = obj;
                return i53Var4;
            case 16:
                return new i53(this.j0, (zq5) this.k0, (zq5) this.l0, (zq5) obj2, ek1Var);
            case 17:
                i53 i53Var5 = new i53((Context) this.l0, (th6) obj2, ek1Var, (byte) 17);
                i53Var5.k0 = obj;
                return i53Var5;
            case 18:
                return new i53((Context) this.l0, (np4) obj2, ek1Var, (byte) 18);
            case 19:
                return new i53((vu4) obj2, ek1Var, (byte) 19);
            case 20:
                return new i53(this.k0, this.l0, obj2, ek1Var, (byte) 20);
            case 21:
                return new i53(this.k0, this.l0, obj2, ek1Var, (byte) 21);
            case 22:
                i53 i53Var6 = new i53((lu1) this.l0, (yc8) obj2, ek1Var, (byte) 22);
                i53Var6.k0 = obj;
                return i53Var6;
            case 23:
                return new i53(this.k0, this.l0, obj2, ek1Var, (byte) 23);
            case 24:
                i53 i53Var7 = new i53((k35) this.l0, (String) obj2, ek1Var, (byte) 24);
                i53Var7.k0 = obj;
                return i53Var7;
            case 25:
                return new i53(this.k0, this.l0, obj2, ek1Var, (byte) 25);
            case 26:
                return new i53(this.k0, this.l0, obj2, ek1Var, (byte) 26);
            case 27:
                i53 i53Var8 = new i53((bq) this.l0, (rc8) obj2, ek1Var, (byte) 27);
                i53Var8.k0 = obj;
                return i53Var8;
            case 28:
                return new i53(this.k0, this.l0, obj2, ek1Var, (byte) 28);
            default:
                i53 i53Var9 = new i53((bq) this.l0, (xb8) obj2, ek1Var, (byte) 29);
                i53Var9.k0 = obj;
                return i53Var9;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:208|(1:(1:211)(2:212|584))(4:213|(2:216|(2:218|585))|223|224)|514|219|220|(1:222)|223|224) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x0998  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x09a2 A[Catch: all -> 0x0976, TryCatch #12 {all -> 0x0976, blocks: (B:474:0x0971, B:484:0x099a, B:486:0x09a2, B:487:0x09af, B:494:0x09bf, B:481:0x098c, B:496:0x09c2, B:498:0x09c7, B:499:0x09c8, B:480:0x0987, B:488:0x09b0, B:490:0x09b6), top: B:531:0x0965, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:500:0x09c9  */
    /* JADX WARN: Type inference failed for: r1v130 */
    /* JADX WARN: Type inference failed for: r1v131 */
    /* JADX WARN: Type inference failed for: r1v86, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v87 */
    /* JADX WARN: Type inference failed for: r1v90 */
    /* JADX WARN: Type inference failed for: r4v0, types: [ek1] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v114 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Throwable, java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r6v2, types: [hg0] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4, types: [rv0] */
    /* JADX WARN: Type inference failed for: r6v53 */
    /* JADX WARN: Type inference failed for: r6v54 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:482:0x0996 -> B:484:0x099a). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        ?? r6;
        zf0 zf0Var;
        Object objB;
        boolean z;
        Object objN;
        Object objH0;
        ic3 ic3Var;
        Object objH02;
        xb8 xb8Var;
        String str;
        Object objH03;
        Object objX0;
        Object objX02;
        u02 u02Var;
        Object tg7Var;
        Object objN0;
        Long l;
        Object objA;
        Object objA2;
        String string;
        Object objA3;
        Context context;
        Object ku4Var;
        vu4 vu4Var;
        Object objB2;
        Object tg7Var2;
        Object objA4;
        Object objG;
        Object tg7Var3;
        Object objU1;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        byte b = 1;
        switch (this.i0) {
            case 0:
                jm1 jm1Var = jm1.X;
                boolean z2 = this.j0;
                try {
                    if (!z2) {
                        x32.R(obj);
                        r6 = (hg0) this.m0;
                        zf0Var = new zf0(r6);
                        this.k0 = r6;
                        this.l0 = zf0Var;
                        this.j0 = true;
                        objB = zf0Var.b(this);
                        r6 = r6;
                        if (objB == jm1Var) {
                        }
                        if (((Boolean) objB).booleanValue()) {
                        }
                    } else {
                        if (!z2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        zf0Var = (zf0) this.l0;
                        rv0 rv0Var = (rv0) this.k0;
                        x32.R(obj);
                        objB = obj;
                        r6 = rv0Var;
                        if (((Boolean) objB).booleanValue()) {
                            j53.b.set(false);
                            synchronized (g98.c) {
                                uq5 uq5Var = g98.j.h;
                                z = uq5Var != null && uq5Var.h();
                            }
                            if (z) {
                                g98.c();
                            }
                            this.k0 = r6;
                            this.l0 = zf0Var;
                            this.j0 = true;
                            objB = zf0Var.b(this);
                            r6 = r6;
                            if (objB == jm1Var) {
                                return jm1Var;
                            }
                            if (((Boolean) objB).booleanValue()) {
                                r6.j(null);
                                return dj9.a;
                            }
                        }
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        cancellationException = th instanceof CancellationException ? th : 0;
                        if (cancellationException == 0) {
                            cancellationException = new CancellationException("Channel was consumed, consumer had failed");
                            cancellationException.initCause(th);
                        }
                        r6.j(cancellationException);
                        throw th2;
                    }
                }
                break;
            case 1:
                nj6 nj6Var = (nj6) this.l0;
                jm1 jm1Var2 = jm1.X;
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    r81 r81Var = (r81) this.k0;
                    ll llVar = new ll((bq) this.m0, nj6Var, cancellationException, (byte) 4);
                    this.j0 = true;
                    objN = r81Var.n(llVar, this);
                    if (objN == jm1Var2) {
                        return jm1Var2;
                    }
                } else {
                    if (!z3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objN = obj;
                }
                pk6 pk6Var = (pk6) objN;
                if (pk6Var == null) {
                    return null;
                }
                nj6 nj6Var2 = pk6Var.a;
                ArrayList arrayList = pk6Var.d;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    if (!((oc9) obj2).k) {
                        arrayList2.add(obj2);
                    }
                }
                if (arrayList2.isEmpty()) {
                    return null;
                }
                nj6Var.getClass();
                String str2 = nj6Var.b;
                if (rp8.e0(str2)) {
                    str2 = nj6Var2.b;
                }
                String str3 = str2;
                fv fvVar = nj6Var.c;
                if (fvVar == null) {
                    fvVar = nj6Var2.c;
                }
                fv fvVar2 = fvVar;
                List list = nj6Var.d;
                if (list.isEmpty()) {
                    list = nj6Var2.d;
                }
                List list2 = list;
                Integer num = pk6Var.g;
                if (num == null) {
                    num = nj6Var.g;
                }
                return new pc1(nj6.b(nj6Var, null, str3, fvVar2, list2, num, 49), i81.m1(arrayList2, 10));
            case 2:
                jm1 jm1Var3 = jm1.X;
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    ic3 ic3Var2 = (ic3) this.l0;
                    r81 r81Var2 = (r81) this.m0;
                    String str4 = ic3Var2.a.b;
                    str4.getClass();
                    pz1 pz1VarI = r81Var2.i(str4);
                    this.k0 = ic3Var2;
                    this.j0 = true;
                    objH0 = pz1VarI.h0(this);
                    if (objH0 == jm1Var3) {
                        return jm1Var3;
                    }
                    ic3Var = ic3Var2;
                } else {
                    if (!z4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ic3Var = (ic3) this.k0;
                    x32.R(obj);
                    objH0 = obj;
                }
                return new g76(ic3Var, objH0);
            case 3:
                jm1 jm1Var4 = jm1.X;
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    xb8 xb8Var2 = (xb8) this.l0;
                    pz1 pz1VarJ = ((r81) this.m0).J(xb8Var2.a);
                    this.k0 = xb8Var2;
                    this.j0 = true;
                    objH02 = pz1VarJ.h0(this);
                    if (objH02 == jm1Var4) {
                        return jm1Var4;
                    }
                    xb8Var = xb8Var2;
                } else {
                    if (!z5) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    xb8Var = (xb8) this.k0;
                    x32.R(obj);
                    objH02 = obj;
                }
                return new g76(xb8Var, objH02);
            case 4:
                ic3 ic3Var3 = (ic3) this.l0;
                jm1 jm1Var5 = jm1.X;
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    str = ic3Var3.a.b;
                    str.getClass();
                    pz1 pz1VarI2 = ((r81) this.m0).i(str);
                    this.k0 = str;
                    this.j0 = true;
                    objH03 = pz1VarI2.h0(this);
                    if (objH03 == jm1Var5) {
                        return jm1Var5;
                    }
                } else {
                    if (!z6) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    String str5 = (String) this.k0;
                    x32.R(obj);
                    objH03 = obj;
                    str = str5;
                }
                lu luVar = (lu) objH03;
                if (luVar == null) {
                    return null;
                }
                yt ytVar = luVar.a;
                List listN1 = i81.n1(3, luVar.c);
                ArrayList arrayList3 = new ArrayList();
                Iterator it = listN1.iterator();
                while (it.hasNext()) {
                    n81.v0(arrayList3, ((m38) it.next()).b);
                }
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayList3.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj3 = arrayList3.get(i4);
                    i4++;
                    sp5 sp5Var = (sp5) obj3;
                    if (!(sp5Var instanceof yt) || !tt3.o0(((yt) sp5Var).a, str)) {
                        arrayList4.add(obj3);
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size3 = arrayList4.size();
                while (i3 < size3) {
                    Object obj4 = arrayList4.get(i3);
                    i3++;
                    if (hashSet.add(q42.H((sp5) obj4))) {
                        arrayList5.add(obj4);
                    }
                }
                List listV1 = i81.v1(arrayList5);
                Collections.shuffle(listV1);
                List listM1 = i81.m1(listV1, 12);
                String str6 = ytVar.b;
                if (rp8.e0(str6)) {
                    str6 = ic3Var3.a.a;
                }
                return new hm5("more:artist:".concat(str), new yt(str, str6, ytVar.c, (String) null, false, 24), listM1);
            case 5:
                gq1 gq1Var = (gq1) this.l0;
                vn3 vn3Var = (vn3) this.k0;
                dj9 dj9Var = dj9.a;
                jm1 jm1Var6 = jm1.X;
                boolean z7 = this.j0;
                if (!z7) {
                    x32.R(obj);
                    int size4 = vn3Var.a.b.size() - (gq1Var.d ? 1 : 0);
                    int i5 = size4 < 1 ? 1 : size4;
                    et etVar = new et();
                    zc7 zc7Var = new zc7();
                    px1 px1Var = w32.a;
                    ld3 ld3Var = new ld3(vn3Var, gq1Var, etVar, zc7Var, i5, (ek1) null);
                    this.j0 = true;
                    objX0 = rr5.x0(px1Var, ld3Var, this);
                    if (objX0 == jm1Var6) {
                        return jm1Var6;
                    }
                } else {
                    if (!z7) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objX0 = obj;
                }
                List list3 = (List) objX0;
                if (list3.isEmpty()) {
                    Handler handler = io5.a;
                    io5.a((Context) this.m0, R.string.backup_csv_empty, new Object[0], true);
                    e86 e86Var = bo3.a;
                    bo3.b(un3.a);
                } else {
                    e86 e86Var2 = bo3.a;
                    bo3.b(new sn3(rn3.X, list3));
                }
                return dj9Var;
            case 6:
                dj9 dj9Var2 = dj9.a;
                un3 un3Var = un3.a;
                Context context2 = (Context) this.l0;
                jm1 jm1Var7 = jm1.X;
                boolean z8 = this.j0;
                try {
                    if (!z8) {
                        x32.R(obj);
                        u02 u02Var2 = u02.F0;
                        e86 e86Var3 = bo3.a;
                        Uri uri = (Uri) this.m0;
                        this.k0 = u02Var2;
                        this.j0 = true;
                        px1 px1Var2 = w32.a;
                        objX02 = rr5.x0(mw1.Z, new c70(context2, uri, cancellationException, (byte) 2), this);
                        if (objX02 == jm1Var7) {
                            return jm1Var7;
                        }
                        u02Var = u02Var2;
                    } else {
                        if (!z8) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        u02Var = (u02) this.k0;
                        x32.R(obj);
                        objX02 = obj;
                    }
                    u02Var.getClass();
                    ArrayList arrayListO = u02.o((String) objX02);
                    if (arrayListO == null || arrayListO.isEmpty()) {
                        Handler handler2 = io5.a;
                        io5.a(context2, R.string.backup_m3u_invalid, new Object[0], true);
                        bo3.b(un3Var);
                    } else {
                        e86 e86Var4 = bo3.a;
                        bo3.b(new sn3(rn3.Y, arrayListO));
                    }
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    Log.w("AuvalysImport", "reading M3U failed", e2);
                    Handler handler3 = io5.a;
                    io5.a(context2, R.string.backup_file_unreadable, new Object[0], false);
                    bo3.b(un3Var);
                }
                return dj9Var2;
            case 7:
                jm1 jm1Var8 = jm1.X;
                boolean z9 = this.j0;
                try {
                    if (!z9) {
                        x32.R(obj);
                        xo6 xo6Var = (xo6) this.l0;
                        Context context3 = (Context) this.m0;
                        this.k0 = null;
                        this.j0 = true;
                        if (cw3.c(xo6Var, context3, this) == jm1Var8) {
                            return jm1Var8;
                        }
                    } else {
                        if (!z9) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                } catch (Throwable unused) {
                }
                return dj9.a;
            case 8:
                jm1 jm1Var9 = jm1.X;
                boolean z10 = this.j0;
                if (!z10) {
                    x32.R(obj);
                    il6 il6Var = il6.a;
                    bq bqVar = (bq) this.k0;
                    String str7 = (String) this.l0;
                    List listY = r55.Y((Integer) this.m0);
                    this.j0 = true;
                    if (il6Var.o(bqVar, str7, listY, this) == jm1Var9) {
                        return jm1Var9;
                    }
                } else {
                    if (!z10) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 9:
                e14 e14Var = (e14) this.l0;
                jm1 jm1Var10 = jm1.X;
                boolean z11 = this.j0;
                try {
                    if (!z11) {
                        x32.R(obj);
                        String str8 = (String) this.m0;
                        aj0 aj0Var = e14Var.b.a.f;
                        this.k0 = null;
                        this.j0 = true;
                        objN0 = aj0Var.N0(str8, this);
                        if (objN0 == jm1Var10) {
                            return jm1Var10;
                        }
                    } else {
                        if (!z11) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objN0 = obj;
                    }
                    tg7Var = (d14) objN0;
                } catch (Throwable th3) {
                    tg7Var = new tg7(th3);
                }
                boolean z12 = tg7Var instanceof tg7;
                Object obj5 = tg7Var;
                if (z12) {
                    obj5 = null;
                }
                d14 d14Var = (d14) obj5;
                if (d14Var != null) {
                    ArrayList arrayListB1 = i81.b1((List) e14Var.d.getValue(), d14Var.b);
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList6 = new ArrayList();
                    int size5 = arrayListB1.size();
                    while (i2 < size5) {
                        Object obj6 = arrayListB1.get(i2);
                        i2++;
                        if (hashSet2.add(a66.s((sp5) obj6))) {
                            arrayList6.add(obj6);
                        }
                    }
                    e14Var.d.setValue(arrayList6);
                }
                e14Var.g = d14Var != null ? d14Var.c : null;
                e14Var.h.setValue(Boolean.FALSE);
                return dj9.a;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ca4 ca4Var = (ca4) this.k0;
                e86 e86Var5 = ca4Var.j;
                jm1 jm1Var11 = jm1.X;
                boolean z13 = this.j0;
                try {
                    if (!z13) {
                        x32.R(obj);
                        um umVar = ca4Var.q;
                        Float f = new Float(0.0f);
                        hq2 hq2Var = (hq2) this.l0;
                        aa4 aa4Var = new aa4((v63) this.m0, ca4Var, b);
                        this.j0 = true;
                        if (um.b(umVar, f, hq2Var, null, aa4Var, this, 4) == jm1Var11) {
                            return jm1Var11;
                        }
                    } else {
                        if (!z13) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                    ca4Var.k.setValue(Boolean.TRUE);
                    e86Var5.setValue(Boolean.FALSE);
                    return dj9.a;
                } catch (Throwable th4) {
                    e86Var5.setValue(Boolean.FALSE);
                    throw th4;
                }
            case DictionaryEntry.READING /* 11 */:
                jm1 jm1Var12 = jm1.X;
                boolean z14 = this.j0;
                if (!z14) {
                    x32.R(obj);
                    js5 js5Var = js5.B0;
                    bq bqVar2 = (bq) this.k0;
                    wm6 wm6Var = (wm6) this.l0;
                    nd6 nd6VarG = js5.G("playlist", wm6Var.a, wm6Var.b, wm6Var.c, wm6Var.d);
                    boolean z15 = !((Boolean) ((pj8) this.m0).getValue()).booleanValue();
                    this.j0 = true;
                    if (js5Var.Q(bqVar2, nd6VarG, z15, this) == jm1Var12) {
                        return jm1Var12;
                    }
                } else {
                    if (!z14) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                wb4 wb4Var = (wb4) this.l0;
                dj9 dj9Var3 = dj9.a;
                jm1 jm1Var13 = jm1.X;
                boolean z16 = this.j0;
                if (!z16) {
                    x32.R(obj);
                    yp4 yp4Var = (yp4) i81.S0((List) this.k0);
                    if (yp4Var != null && (wb4Var.h() <= 1 || tt3.o0(yp4Var.c.a, (String) this.m0))) {
                        this.j0 = true;
                        if (wb4.l(wb4Var, 0, this) == jm1Var13) {
                            return jm1Var13;
                        }
                    }
                } else {
                    if (!z16) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9Var3;
            case 13:
                zq5 zq5Var = (zq5) this.m0;
                jm1 jm1Var14 = jm1.X;
                boolean z17 = this.j0;
                if (!z17) {
                    x32.R(obj);
                    fk7 fk7Var = ym4.a;
                    if (((Boolean) zq5Var.getValue()).booleanValue() && (l = (Long) this.k0) != null) {
                        long jLongValue = l.longValue() - ((Number) ((f13) this.l0).a()).longValue();
                        if (jLongValue > 0) {
                            this.j0 = true;
                            if (s38.z0(jLongValue, this) == jm1Var14) {
                                return jm1Var14;
                            }
                        }
                    }
                    return dj9.a;
                }
                if (!z17) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                fk7 fk7Var2 = ym4.a;
                zq5Var.setValue(Boolean.FALSE);
                return dj9.a;
            case 14:
                dj9 dj9Var4 = dj9.a;
                qf1 qf1Var = (qf1) this.l0;
                im1 im1Var = (im1) this.k0;
                jm1 jm1Var15 = jm1.X;
                boolean z18 = this.j0;
                if (!z18) {
                    x32.R(obj);
                    if (qf1Var.e.h() != 0) {
                        this.k0 = im1Var;
                        this.j0 = true;
                        if (s38.z0(80L, this) == jm1Var15) {
                            return jm1Var15;
                        }
                    }
                    return dj9Var4;
                }
                if (!z18) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                kv2.a(qf1Var.g);
                kb8 kb8Var = (kb8) this.m0;
                if (kb8Var != null) {
                    ((e02) kb8Var).b();
                }
                return dj9Var4;
            case 15:
                jm1 jm1Var16 = jm1.X;
                boolean z19 = this.j0;
                try {
                    if (!z19) {
                        x32.R(obj);
                        bq bqVar3 = (bq) this.l0;
                        ia8 ia8Var = (ia8) this.m0;
                        oa8 oa8Var = oa8.a;
                        this.k0 = null;
                        this.j0 = true;
                        objA = oa8Var.a(bqVar3, ia8Var, ia8Var.f != null, this);
                        if (objA == jm1Var16) {
                            return jm1Var16;
                        }
                    } else {
                        if (!z19) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objA = obj;
                    }
                } catch (Throwable unused2) {
                }
                return dj9.a;
            case 16:
                x32.R(obj);
                if (this.j0) {
                    ((zq5) this.k0).setValue(Boolean.FALSE);
                    ((zq5) this.l0).setValue(null);
                    ((zq5) this.m0).setValue(null);
                }
                return dj9.a;
            case 17:
                fd6 fd6Var = fd6.a;
                Context context4 = (Context) this.l0;
                oc9 oc9Var = (oc9) this.k0;
                jm1 jm1Var17 = jm1.X;
                boolean z20 = this.j0;
                if (!z20) {
                    x32.R(obj);
                    gd7 gd7Var = fq4.a;
                    String str9 = oc9Var.a;
                    String str10 = oc9Var.b;
                    List list4 = oc9Var.c;
                    ArrayList arrayList7 = new ArrayList(j81.r0(list4, 10));
                    Iterator it2 = list4.iterator();
                    while (it2.hasNext()) {
                        arrayList7.add(((fv) it2.next()).a);
                    }
                    e99 e99VarJ0 = o42.j0(300, oc9Var.f);
                    mt4 mt4VarC = fq4.c(str9, str10, arrayList7, e99VarJ0 != null ? o42.q0(e99VarJ0, 544) : null, oc9Var.e);
                    if (mt4VarC == null) {
                        String string2 = context4.getString(R.string.social_err_later);
                        string2.getClass();
                        return new gd6(string2);
                    }
                    gs4 gs4Var = gs4.a;
                    if (gs4.b((js4) gs4.b.getValue())) {
                        int i6 = ((kp4) ln4.m.getValue()).a;
                        bq bqVar4 = lq4.a;
                        Integer numD = lq4.d();
                        if (numD != null && numD.intValue() == 0) {
                            String quantityString = context4.getResources().getQuantityString(R.plurals.live_b57_queue_full, i6, new Integer(i6));
                            quantityString.getClass();
                            return new gd6(quantityString);
                        }
                        if (!lq4.a(r55.Y(mt4VarC), false)) {
                            ((th6) this.m0).a(r55.Y(i52.c0(mt4VarC)));
                            lq4.s();
                        }
                        return fd6Var;
                    }
                    rr4 rr4Var = rr4.a;
                    this.k0 = null;
                    this.j0 = true;
                    objA2 = rr4Var.a(mt4VarC, this);
                    if (objA2 == jm1Var17) {
                        return jm1Var17;
                    }
                } else {
                    if (!z20) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objA2 = obj;
                }
                vr4 vr4Var = (vr4) objA2;
                if (vr4Var instanceof ur4) {
                    rr4 rr4Var2 = rr4.a;
                    ur4 ur4Var = (ur4) vr4Var;
                    Integer num2 = ((kp4) ln4.m.getValue()).d;
                    int iIntValue = num2 != null ? num2.intValue() : 5;
                    context4.getClass();
                    String str11 = ur4Var.a;
                    int iHashCode = str11.hashCode();
                    if (iHashCode != -1625724613) {
                        if (iHashCode != 222585852) {
                            if (iHashCode == 339121795 && str11.equals("user_full")) {
                                string = context4.getResources().getQuantityString(R.plurals.live_b57_req_full, iIntValue, Integer.valueOf(iIntValue));
                                string.getClass();
                            } else {
                                string = context4.getString(str11.equals("forbidden") ? R.string.live_err_suggest_off : str11.equals("full") ? R.string.live_usulan_full : a52.S(str11));
                                string.getClass();
                            }
                        } else if (str11.equals("no_answer")) {
                            string = context4.getString(R.string.live_b57_req_no_answer);
                            string.getClass();
                        }
                    } else if (str11.equals("rate_limited")) {
                        string = context4.getString(R.string.live_err_slow);
                        string.getClass();
                    }
                    return new gd6(string);
                }
                return fd6Var;
            case 18:
                jm1 jm1Var18 = jm1.X;
                boolean z21 = this.j0;
                if (!z21) {
                    x32.R(obj);
                    Context context5 = (Context) this.l0;
                    gs4 gs4Var2 = gs4.a;
                    String str12 = ((np4) this.m0).a;
                    this.k0 = context5;
                    this.j0 = true;
                    objA3 = gs4Var2.a(new k52(str12, (byte) 23), new k52(str12, (byte) 24), this);
                    if (objA3 == jm1Var18) {
                        return jm1Var18;
                    }
                    context = context5;
                } else {
                    if (!z21) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    context = (Context) this.k0;
                    x32.R(obj);
                    objA3 = obj;
                }
                k02.H(context, (vr4) objA3);
                return dj9.a;
            case 19:
                jm1 jm1Var19 = jm1.X;
                ?? r1 = this.j0;
                try {
                    if (r1 == 0) {
                        x32.R(obj);
                        vu4 vu4Var2 = (vu4) this.m0;
                        ll llVar2 = vu4Var2.b;
                        this.k0 = vu4Var2;
                        this.l0 = vu4Var2;
                        this.j0 = true;
                        objB2 = llVar2.b(this);
                        if (objB2 == jm1Var19) {
                            return jm1Var19;
                        }
                        vu4Var = vu4Var2;
                        r1 = vu4Var2;
                    } else {
                        if (r1 != 1) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        vu4Var = (vu4) this.l0;
                        vu4 vu4Var3 = (vu4) this.k0;
                        x32.R(obj);
                        objB2 = obj;
                        r1 = vu4Var3;
                    }
                    ku4Var = new mu4(objB2);
                } catch (CancellationException e3) {
                    throw e3;
                } catch (Exception e4) {
                    String message = e4.getMessage();
                    if (message == null) {
                        message = e4.getClass().getSimpleName();
                    }
                    ku4Var = new ku4(message);
                    vu4Var = r1;
                }
                vu4Var.c.setValue(ku4Var);
                return dj9.a;
            case 20:
                jm1 jm1Var20 = jm1.X;
                boolean z22 = this.j0;
                if (!z22) {
                    x32.R(obj);
                    il6 il6Var2 = il6.a;
                    bq bqVar5 = (bq) this.k0;
                    String str13 = (String) this.l0;
                    List listY2 = r55.Y(new Integer(((rk4) this.m0).c));
                    this.j0 = true;
                    if (il6Var2.o(bqVar5, str13, listY2, this) == jm1Var20) {
                        return jm1Var20;
                    }
                } else {
                    if (!z22) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 21:
                jm1 jm1Var21 = jm1.X;
                boolean z23 = this.j0;
                if (!z23) {
                    x32.R(obj);
                    c12 c12Var = (c12) this.k0;
                    z02 z02Var = (z02) ((pj8) this.m0).getValue();
                    v05 v05Var = (v05) this.l0;
                    this.j0 = true;
                    if (c12Var.a(z02Var, v05Var, this) == jm1Var21) {
                        return jm1Var21;
                    }
                } else {
                    if (!z23) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 22:
                jm1 jm1Var22 = jm1.X;
                boolean z24 = this.j0;
                try {
                    if (!z24) {
                        x32.R(obj);
                        lu1 lu1Var = (lu1) this.l0;
                        yc8 yc8Var = (yc8) this.m0;
                        o45 o45Var = (o45) q65.h0(fe8.s0, (LinkedHashMap) lu1Var.Z);
                        this.k0 = null;
                        this.j0 = true;
                        objA4 = o45Var.a(yc8Var, this);
                        if (objA4 == jm1Var22) {
                            return jm1Var22;
                        }
                    } else {
                        if (!z24) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objA4 = obj;
                    }
                    tg7Var2 = (de8) objA4;
                } catch (Throwable th5) {
                    tg7Var2 = new tg7(th5);
                }
                if (tg7Var2 instanceof tg7) {
                    return null;
                }
                return tg7Var2;
            case 23:
                jm1 jm1Var23 = jm1.X;
                boolean z25 = this.j0;
                if (!z25) {
                    x32.R(obj);
                    k35 k35Var = (k35) this.k0;
                    fc5 fc5Var = (fc5) this.l0;
                    r25 r25Var = r25.Y;
                    this.j0 = true;
                    objG = k35Var.g(fc5Var, r25Var, this);
                    if (objG == jm1Var23) {
                        return jm1Var23;
                    }
                } else {
                    if (!z25) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objG = obj;
                }
                pz4 pz4Var = (pz4) objG;
                if (pz4Var != pz4.X) {
                    rr5.u0((Context) this.m0, pz4Var);
                }
                return dj9.a;
            case 24:
                return s(obj);
            case 25:
                return t(obj);
            case 26:
                return v(obj);
            case 27:
                return w(obj);
            case 28:
                return y(obj);
            default:
                jm1 jm1Var24 = jm1.X;
                boolean z26 = this.j0;
                try {
                    if (!z26) {
                        x32.R(obj);
                        bq bqVar6 = (bq) this.l0;
                        xb8 xb8Var3 = (xb8) this.m0;
                        aj0 aj0Var2 = bqVar6.f;
                        String str14 = xb8Var3.a;
                        this.k0 = null;
                        this.j0 = true;
                        objU1 = aj0Var2.u1(str14, this);
                        if (objU1 == jm1Var24) {
                            return jm1Var24;
                        }
                    } else {
                        if (!z26) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objU1 = obj;
                    }
                    tg7Var3 = (wb8) objU1;
                } catch (Throwable th6) {
                    tg7Var3 = new tg7(th6);
                }
                if (tg7Var3 instanceof tg7) {
                    return null;
                }
                return tg7Var3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i53(Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.m0 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i53(Object obj, Object obj2, Object obj3, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
        this.l0 = obj2;
        this.m0 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i53(Object obj, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.m0 = obj;
    }
}
