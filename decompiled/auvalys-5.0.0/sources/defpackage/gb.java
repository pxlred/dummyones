package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import android.util.Log;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.core.db.AuvalysDatabase;
import com.auvalys.music.playback.PlaybackService;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gb extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public byte j0;
    public Object k0;
    public Object l0;
    public Object m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(Context context, bq bqVar, zq5 zq5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 10;
        this.l0 = context;
        this.k0 = bqVar;
        this.m0 = zq5Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003c, code lost:
    
        if (r10 == r6) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0074, code lost:
    
        if (r10 == r6) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0076, code lost:
    
        return r6;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0074 -> B:21:0x0077). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object A(Object obj) {
        Iterator it;
        it6 it6Var = (it6) this.m0;
        t98 t98Var = it6Var.s;
        byte b = this.j0;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            xs6 xs6Var = new xs6(it6Var, ek1Var, (byte) 0);
            this.j0 = (byte) 1;
            obj = rr5.x0(mw1Var, xs6Var, this);
        } else {
            if (b != 1) {
                if (b != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                gm8 gm8Var = (gm8) this.l0;
                it = (Iterator) this.k0;
                x32.R(obj);
                Bitmap bitmap = (Bitmap) obj;
                if (bitmap != null) {
                    t98Var.put(gm8Var.a, new ti(bitmap));
                }
                while (it.hasNext()) {
                    gm8Var = (gm8) it.next();
                    if (!t98Var.containsKey(gm8Var.a)) {
                        px1 px1Var2 = w32.a;
                        mw1 mw1Var2 = mw1.Z;
                        qd6 qd6Var = new qd6(it6Var, gm8Var, ek1Var, (byte) 6);
                        this.k0 = it;
                        this.l0 = gm8Var;
                        this.j0 = (byte) 2;
                        obj = rr5.x0(mw1Var2, qd6Var, this);
                    }
                }
                return dj9.a;
            }
            x32.R(obj);
        }
        List list = (List) obj;
        it6Var.r.setValue(list);
        it = list.iterator();
        while (it.hasNext()) {
        }
        return dj9.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0073, code lost:
    
        if (r1.e(r0, r12, r11) == r8) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object B(Object obj) {
        bq bqVar = (bq) this.l0;
        d70 d70Var = (d70) this.k0;
        Bitmap bitmap = d70Var.a;
        AtomicInteger atomicInteger = d70Var.b;
        byte b = this.j0;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        try {
            try {
                try {
                } finally {
                    sj8 sj8Var = ox6.a;
                    Boolean bool = Boolean.FALSE;
                    sj8Var.getClass();
                    sj8Var.n(null, bool);
                }
            } finally {
                if (atomicInteger.decrementAndGet() == 0) {
                    bitmap.recycle();
                }
            }
        } catch (CancellationException e) {
            throw e;
        } catch (va8 e2) {
            sj8 sj8Var2 = ox6.a;
            int iA = ox6.a(e2.X);
            e86 e86Var = jb9.a;
            String string = bqVar.a.getString(iA);
            string.getClass();
            jb9.b(string, null);
        }
        if (b == 0) {
            x32.R(obj);
            px1 px1Var = w32.a;
            qd6 qd6Var = new qd6(d70Var, (rp1) this.m0, ek1Var, (byte) 10);
            this.j0 = (byte) 1;
            obj = rr5.x0(px1Var, qd6Var, this);
            if (obj == jm1Var) {
            }
            return jm1Var;
        }
        if (b != 1) {
            if (b == 2) {
                x32.R(obj);
                return dj9.a;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj);
        byte[] bArr = (byte[]) obj;
        if (bArr == null) {
            sj8 sj8Var3 = ox6.a;
            e86 e86Var2 = jb9.a;
            String string2 = bqVar.a.getString(R.string.profile_photo_unreadable);
            string2.getClass();
            jb9.b(string2, null);
        } else {
            sw6 sw6Var = sw6.a;
            this.j0 = (byte) 2;
        }
        return dj9.a;
    }

    /* JADX WARN: Path cross not found for [B:19:0x005b, B:16:0x0041], limit reached: 22 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0074 -> B:11:0x001f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object E(Object obj) {
        zq5 zq5Var;
        pj8 pj8Var = (pj8) this.k0;
        byte b = this.j0;
        ek1 ek1Var = null;
        int i = 2;
        jm1 jm1Var = jm1.X;
        if (b != 0) {
            if (b == 1) {
                x32.R(obj);
                zq5 zq5Var2 = (zq5) this.m0;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                rb2 rb2Var = o47.a;
                zq5Var2.setValue(Long.valueOf(jElapsedRealtime));
                this.j0 = (byte) 2;
                if (s38.z0(1000L, this) != jm1Var) {
                    zq5Var = (zq5) this.l0;
                    rb2 rb2Var2 = o47.a;
                    if (tt3.o0((e78) zq5Var.getValue(), d78.a)) {
                        return dj9.a;
                    }
                    if (pj8Var != null && ((Boolean) pj8Var.getValue()).booleanValue()) {
                        m6 m6VarO = m52.O(new hq(pj8Var, (byte) 6));
                        b7 b7Var = new b7(i, ek1Var, (byte) 28);
                        this.j0 = (byte) 1;
                        if (y12.V(m6VarO, b7Var, this) != jm1Var) {
                        }
                    }
                    zq5 zq5Var22 = (zq5) this.m0;
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    rb2 rb2Var3 = o47.a;
                    zq5Var22.setValue(Long.valueOf(jElapsedRealtime2));
                    this.j0 = (byte) 2;
                    if (s38.z0(1000L, this) != jm1Var) {
                    }
                }
                return jm1Var;
            }
            if (b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }
        x32.R(obj);
        zq5Var = (zq5) this.l0;
        rb2 rb2Var22 = o47.a;
        if (tt3.o0((e78) zq5Var.getValue(), d78.a)) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0077, code lost:
    
        if (r9 == r5) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object F(Object obj) {
        tr7 tr7Var = (tr7) this.l0;
        byte b = this.j0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            this.j0 = (byte) 1;
            if (s38.z0(200L, this) != jm1Var) {
            }
            return jm1Var;
        }
        if (b != 1) {
            if (b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tr7Var = (tr7) this.k0;
            x32.R(obj);
            pr7 pr7Var = tr7.p;
            tr7Var.k.setValue((x12) obj);
            return dj9.a;
        }
        x32.R(obj);
        String strL = zp8.L(zp8.L(zp8.L((String) this.m0, "!", "!!"), "%", "!%"), "_", "!_");
        a76 a76VarE = tr7Var.b.a().E();
        boolean zBooleanValue = ((Boolean) tr7Var.d.T0(ij1.d)).booleanValue();
        px1 px1Var = w32.a;
        mw1 mw1Var = mw1.Z;
        gj6 gj6Var = new gj6(a76VarE, strL, zBooleanValue, null);
        this.k0 = tr7Var;
        this.j0 = (byte) 2;
        obj = rr5.x0(mw1Var, gj6Var, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003a, code lost:
    
        if (r0.a(r1, r7) == r6) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
    
        if (defpackage.rr5.x0(r1, r2, r7) == r6) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004c, code lost:
    
        return r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object H(Object obj) {
        js2 js2Var = (js2) this.m0;
        zl1 zl1Var = (zl1) this.l0;
        byte b = this.j0;
        ek1 ek1Var = null;
        if (b == 0) {
            x32.R(obj);
            fw6 fw6Var = (fw6) this.k0;
            boolean zO0 = tt3.o0(zl1Var, de2.X);
            jm1 jm1Var = jm1.X;
            if (zO0) {
                o04 o04Var = new o04(fw6Var, (byte) 2);
                this.j0 = (byte) 1;
            } else {
                ub7 ub7Var = new ub7((Object) js2Var, (Object) fw6Var, ek1Var, (byte) 13);
                this.j0 = (byte) 2;
            }
        } else {
            if (b != 1 && b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x004f, code lost:
    
        if (r0.g(r12, r13) == r4) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0068, code lost:
    
        if (defpackage.um.b(r5, r6, null, null, null, r12, 14) == r4) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006a, code lost:
    
        return r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object I(Object obj) {
        um umVar = (um) this.k0;
        byte b = this.j0;
        if (b == 0) {
            x32.R(obj);
            float fAbs = Math.abs(((Number) umVar.e()).floatValue());
            float fH = ((a86) this.m0).h() * 0.98f;
            jm1 jm1Var = jm1.X;
            if (fAbs >= fH) {
                ((f13) this.l0).a();
                Float f = new Float(0.0f);
                this.j0 = (byte) 1;
            } else {
                um umVar2 = (um) this.k0;
                Float f2 = new Float(0.0f);
                this.j0 = (byte) 2;
            }
        } else {
            if (b != 1 && b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
    
        if (r6 == r0) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object J(Object obj) throws Throwable {
        ba3 ba3Var;
        jm1 jm1Var = jm1.X;
        byte b = this.j0;
        if (b == 0) {
            x32.R(obj);
            eq eqVar = ((ig8) this.k0).e;
            String str = (String) this.m0;
            this.j0 = (byte) 1;
            obj = eqVar.v(str, this);
            if (obj != jm1Var) {
            }
            return jm1Var;
        }
        if (b != 1) {
            if (b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
            ba3Var = (ba3) obj;
            if (ba3Var instanceof aa3) {
                ba3Var.getClass();
                Throwable vg8Var = !ba3Var.equals(x93.a) ? ba3Var.equals(z93.a) ? new vg8(null) : new ug8("could not sign in", null) : new wg8();
                ((ig8) this.k0).k = new hg9((String) this.l0, new Long(System.currentTimeMillis()), vg8Var);
                throw vg8Var;
            }
            aa3 aa3Var = (aa3) ba3Var;
            ((ig8) this.k0).f = new ka4(aa3Var.a, (String) this.l0);
            ((ig8) this.k0).k = null;
            return aa3Var.a;
        }
        x32.R(obj);
        ba3Var = (ba3) obj;
        if (ba3Var instanceof y93) {
            eq eqVar2 = ((ig8) this.k0).e;
            String str2 = (String) this.m0;
            this.j0 = (byte) 2;
            obj = eqVar2.v(str2, this);
        }
        if (ba3Var instanceof aa3) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:6|(3:98|7|8)|93|50|57|(1:59)|60|(4:62|81|86|87)(11:63|(2:64|(3:66|(2:68|101)(1:102)|69)(1:100))|70|(6:73|(1:75)|76|(3:104|78|107)(1:106)|105|71)|103|79|43|(4:95|45|46|47)|81|86|87)) */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ce, code lost:
    
        if (r0 == r11) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d4, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e9 A[Catch: all -> 0x0040, CancellationException -> 0x0048, Exception -> 0x008e, TryCatch #4 {CancellationException -> 0x0048, blocks: (B:57:0x00de, B:60:0x00e4, B:63:0x00e9, B:64:0x0100, B:66:0x0109, B:68:0x0113, B:69:0x0115, B:70:0x0119, B:71:0x0126, B:73:0x012c, B:75:0x0137, B:76:0x0139, B:78:0x013f, B:79:0x0143, B:43:0x00bb, B:56:0x00d8, B:13:0x003a, B:25:0x005e, B:27:0x007c, B:29:0x0087, B:31:0x008b, B:34:0x0091, B:36:0x0097, B:38:0x009f, B:42:0x00b3, B:22:0x004e), top: B:91:0x001b, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0158 A[Catch: all -> 0x0040, TRY_LEAVE, TryCatch #0 {all -> 0x0040, blocks: (B:57:0x00de, B:60:0x00e4, B:63:0x00e9, B:64:0x0100, B:66:0x0109, B:68:0x0113, B:69:0x0115, B:70:0x0119, B:71:0x0126, B:73:0x012c, B:75:0x0137, B:76:0x0139, B:78:0x013f, B:79:0x0143, B:43:0x00bb, B:56:0x00d8, B:13:0x003a, B:25:0x005e, B:27:0x007c, B:29:0x0087, B:31:0x008b, B:34:0x0091, B:36:0x0097, B:82:0x0150, B:84:0x0158, B:38:0x009f, B:42:0x00b3, B:88:0x0161, B:22:0x004e), top: B:91:0x001b, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00ce -> B:93:0x00d1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x00d8 -> B:57:0x00de). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object s(Object obj) {
        e86 e86Var;
        Object objW0;
        ad7 ad7Var;
        Throwable th;
        Object tg7Var;
        Object obj2;
        Object objY0;
        g76 g76Var;
        m06 m06Var = (m06) this.m0;
        e86 e86Var2 = m06Var.d;
        bq bqVar = m06Var.b;
        e86 e86Var3 = m06Var.g;
        r98 r98Var = m06Var.e;
        im1 im1Var = (im1) this.l0;
        byte b = this.j0;
        jm1 jm1Var = jm1.X;
        try {
            try {
                try {
                    try {
                    } finally {
                        e86Var3.setValue(Boolean.FALSE);
                    }
                } catch (Exception e) {
                    e = e;
                    if (((pk6) e86Var.getValue()) == null) {
                        m06Var.f.setValue(e);
                    }
                    return dj9.a;
                }
            } catch (CancellationException e2) {
                throw e2;
            }
        } catch (Exception e3) {
            e = e3;
            e86Var = e86Var2;
            if (((pk6) e86Var.getValue()) == null) {
            }
            return dj9.a;
        }
        if (b == 0) {
            x32.R(obj);
            aj0 aj0Var = bqVar.f;
            String str = m06Var.c;
            this.l0 = im1Var;
            this.j0 = (byte) 1;
            objW0 = aj0Var.W0(str, this);
            if (objW0 == jm1Var) {
                return jm1Var;
            }
        } else {
            if (b != 1) {
                if (b != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ad7Var = (ad7) this.k0;
                try {
                    x32.R(obj);
                    objY0 = obj;
                    e86Var = e86Var2;
                } catch (Throwable th2) {
                    th = th2;
                    e86Var = e86Var2;
                    tg7Var = new tg7(th);
                    if (tg7Var instanceof tg7) {
                    }
                    g76Var = (g76) tg7Var;
                    if (g76Var != null) {
                    }
                }
                tg7Var = (g76) objY0;
                if (tg7Var instanceof tg7) {
                    tg7Var = null;
                }
                g76Var = (g76) tg7Var;
                if (g76Var != null) {
                    return dj9.a;
                }
                List list = (List) g76Var.X;
                String str2 = (String) g76Var.Y;
                ArrayList arrayList = new ArrayList(j81.r0(r98Var, 10));
                ListIterator listIterator = r98Var.listIterator();
                while (true) {
                    uj8 uj8Var = (uj8) listIterator;
                    if (!uj8Var.hasNext()) {
                        break;
                    }
                    oc9 oc9Var = (oc9) uj8Var.next();
                    String str3 = oc9Var.i;
                    if (str3 == null) {
                        str3 = oc9Var.a;
                    }
                    arrayList.add(str3);
                }
                HashSet hashSetQ1 = i81.q1(arrayList);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : list) {
                    oc9 oc9Var2 = (oc9) obj3;
                    String str4 = oc9Var2.i;
                    if (str4 == null) {
                        str4 = oc9Var2.a;
                    }
                    if (!hashSetQ1.contains(str4)) {
                        arrayList2.add(obj3);
                    }
                }
                n81.v0(r98Var, arrayList2);
                ad7Var.X = str2;
                obj2 = ad7Var.X;
                if (obj2 != null) {
                    try {
                    } catch (Throwable th3) {
                        th = th3;
                        tg7Var = new tg7(th);
                        if (tg7Var instanceof tg7) {
                        }
                        g76Var = (g76) tg7Var;
                        if (g76Var != null) {
                        }
                    }
                    aj0 aj0Var2 = bqVar.f;
                    String str5 = (String) obj2;
                    this.l0 = im1Var;
                    this.k0 = ad7Var;
                    this.j0 = (byte) 2;
                    objY0 = aj0Var2.Y0(str5, this);
                }
                return dj9.a;
            }
            x32.R(obj);
            objW0 = obj;
        }
        pk6 pk6Var = (pk6) objW0;
        e86Var2.setValue(pk6Var);
        r98Var.clear();
        ArrayList arrayList3 = pk6Var.d;
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList3.size();
        int i = 0;
        while (i < size) {
            Object obj4 = arrayList3.get(i);
            i++;
            oc9 oc9Var3 = (oc9) obj4;
            e86 e86Var4 = e86Var2;
            String str6 = oc9Var3.i;
            if (str6 == null) {
                str6 = oc9Var3.a;
            }
            if (hashSet.add(str6)) {
                arrayList4.add(obj4);
            }
            e86Var2 = e86Var4;
        }
        e86Var = e86Var2;
        n81.v0(r98Var, arrayList4);
        ad7 ad7Var2 = new ad7();
        String str7 = pk6Var.e;
        ad7Var2.X = str7;
        e86Var3.setValue(Boolean.valueOf(str7 != null));
        ad7Var = ad7Var2;
        obj2 = ad7Var.X;
        if (obj2 != null) {
        }
        return dj9.a;
    }

    private final Object t(Object obj) {
        fk6 fk6Var;
        String str = (String) this.m0;
        PlaybackService playbackService = (PlaybackService) this.l0;
        byte b = this.j0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            tj6 tj6VarW = y76.D(playbackService).a().w();
            this.j0 = (byte) 1;
            obj = tj6VarW.f(str, this);
            if (obj != jm1Var) {
            }
            return jm1Var;
        }
        if (b != 1) {
            if (b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fk6Var = (fk6) this.k0;
            x32.R(obj);
            return new g76(fk6Var, (List) obj);
        }
        x32.R(obj);
        fk6 fk6Var2 = (fk6) obj;
        lt2 lt2VarI = y76.D(playbackService).a().w().i(str);
        this.k0 = fk6Var2;
        this.j0 = (byte) 2;
        Object objU = y12.U(lt2VarI, this);
        if (objU != jm1Var) {
            obj = objU;
            fk6Var = fk6Var2;
            return new g76(fk6Var, (List) obj);
        }
        return jm1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b8 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object v(Object obj) {
        vb8 vb8VarA;
        Object objC;
        fc5 fc5Var = (fc5) this.m0;
        String str = fc5Var.a;
        byte b = this.j0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            vb8VarA = y76.D((PlaybackService) this.l0).a().A();
            str.getClass();
            this.k0 = vb8VarA;
            this.j0 = (byte) 1;
            objC = vb8VarA.c(str, this);
            if (objC != jm1Var) {
            }
        }
        if (b != 1) {
            if (b == 2) {
                x32.R(obj);
                return dj9Var;
            }
            if (b == 3) {
                x32.R(obj);
                return dj9Var;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        vb8VarA = (vb8) this.k0;
        x32.R(obj);
        objC = obj;
        xb8 xb8Var = (xb8) objC;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (xb8Var == null) {
            xb8 xb8VarA = xb8.a(n72.c0(fc5Var), null, null, null, null, null, null, null, false, false, null, new Long(jCurrentTimeMillis), null, false, false, false, 522239);
            this.k0 = null;
            this.j0 = (byte) 2;
            return vb8VarA.j(xb8VarA, this) == jm1Var ? jm1Var : dj9Var;
        }
        str.getClass();
        Long l = xb8Var.l == null ? new Long(jCurrentTimeMillis) : null;
        this.k0 = null;
        this.j0 = (byte) 3;
        Object objV = sd0.V(this, new b6(l, str, (byte) 6), vb8VarA.a, false, true);
        if (objV != jm1Var) {
            objV = dj9Var;
        }
        if (objV == jm1Var) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object w(Object obj) {
        im6 im6Var;
        Context context;
        Object objA;
        bq bqVar = (bq) this.m0;
        byte b = this.j0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        try {
            if (b == 0) {
                x32.R(obj);
                u6 u6Var = u6.a;
                Context context2 = bqVar.a;
                this.j0 = (byte) 1;
                obj = u6Var.e(context2, this);
                if (obj == jm1Var) {
                }
            }
            if (b != 1) {
                if (b != 2) {
                    if (b == 3) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                context = (Context) this.l0;
                im6Var = (im6) this.k0;
                x32.R(obj);
                this.k0 = null;
                this.l0 = null;
                this.j0 = (byte) 3;
                im6Var.getClass();
                objA = im6Var.a(context, new kc((List) obj, (byte) 5), this);
                if (objA != jm1Var) {
                    objA = dj9Var;
                }
                return objA != jm1Var ? jm1Var : dj9Var;
            }
            x32.R(obj);
            if (((Boolean) obj).booleanValue()) {
                im6Var = im6.a;
                Context context3 = bqVar.a;
                js5 js5Var = js5.E0;
                this.k0 = im6Var;
                this.l0 = context3;
                this.j0 = (byte) 2;
                Serializable serializableD = js5Var.D(bqVar, this);
                if (serializableD != jm1Var) {
                    context = context3;
                    obj = serializableD;
                    this.k0 = null;
                    this.l0 = null;
                    this.j0 = (byte) 3;
                    im6Var.getClass();
                    objA = im6Var.a(context, new kc((List) obj, (byte) 5), this);
                    if (objA != jm1Var) {
                    }
                    if (objA != jm1Var) {
                    }
                }
            }
        } catch (CancellationException e) {
            throw e;
        } catch (z08 e2) {
            Log.i("AuvalysPlShare", "own list not read: " + e2.X);
            return dj9Var;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e3, code lost:
    
        if (r13.c(r4, r2, r12) != r9) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c8 A[Catch: all -> 0x0022, z08 -> 0x0025, CancellationException -> 0x0028, TRY_ENTER, TryCatch #1 {CancellationException -> 0x0028, blocks: (B:8:0x001d, B:56:0x00e6, B:19:0x0035, B:53:0x00d7, B:22:0x003e, B:44:0x00a9, B:50:0x00c8, B:23:0x0042, B:34:0x0076, B:40:0x008f, B:31:0x0064), top: B:87:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object y(Object obj) {
        int iB;
        Object value;
        Object value2;
        sj8 sj8Var;
        Set set;
        String str;
        Object value3;
        dm6 dm6Var;
        Object value4;
        Object value5;
        bq bqVar = (bq) this.l0;
        String str2 = (String) this.k0;
        byte b = this.j0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        try {
            try {
                try {
                } catch (CancellationException e) {
                    throw e;
                }
            } catch (z08 e2) {
                e86 e86Var = jb9.a;
                Context context = bqVar.a;
                switch (e2.X.ordinal()) {
                    case 0:
                        iB = R.string.share_pl_err_too_old;
                        break;
                    case 1:
                        iB = R.string.share_pl_gone_line;
                        break;
                    case 2:
                        iB = R.string.social_err_offline;
                        break;
                    case 3:
                        iB = R.string.share_pl_err_failed;
                        break;
                    case 4:
                        iB = R.string.share_pl_err_limit;
                        break;
                    case 5:
                        iB = R.string.share_pl_err_rate;
                        break;
                    case 6:
                        p34 p34Var = ua8.a;
                        iB = ua8.b(gb8.p0);
                        break;
                    case 7:
                        p34 p34Var2 = ua8.a;
                        iB = ua8.b(gb8.h0);
                        break;
                    case 8:
                        p34 p34Var3 = ua8.a;
                        iB = ua8.b(gb8.t0);
                        break;
                    case 9:
                        iB = R.string.share_pl_none_shareable;
                        break;
                    case DictionaryEntry.BASE_FORM /* 10 */:
                        iB = R.string.share_pl_err_rejected;
                        break;
                    default:
                        throw new id1();
                }
                String string = context.getString(iB);
                string.getClass();
                jb9.b(string, null);
                sj8 sj8Var2 = nl6.d;
                do {
                    value = sj8Var2.getValue();
                } while (!sj8Var2.l(value, kz7.n0((Set) value, str2)));
            }
            if (b == 0) {
                x32.R(obj);
                nl6 nl6Var = nl6.a;
                do {
                    sj8Var = nl6.d;
                    set = (Set) sj8Var.getValue();
                    if (set.contains(str2)) {
                        return dj9Var;
                    }
                } while (!sj8Var.l(set, kz7.t0(set, str2)));
                tj6 tj6VarW = bqVar.a().w();
                this.j0 = (byte) 1;
                obj = tj6VarW.f(str2, this);
                if (obj == jm1Var) {
                }
                return jm1Var;
            }
            if (b == 1) {
                x32.R(obj);
            } else {
                if (b == 2) {
                    str = (String) this.m0;
                    x32.R(obj);
                    dm6Var = (dm6) ((Map) obj).get(str);
                    if (dm6Var != null) {
                        sj8 sj8Var3 = nl6.d;
                        do {
                            value4 = sj8Var3.getValue();
                        } while (!sj8Var3.l(value4, kz7.n0((Set) value4, str2)));
                        return dj9Var;
                    }
                    js5 js5Var = js5.E0;
                    String str3 = dm6Var.a;
                    this.m0 = str;
                    this.j0 = (byte) 3;
                    if (js5Var.S(bqVar, str3, this) != jm1Var) {
                        im6 im6Var = im6.a;
                        Context context2 = bqVar.a;
                        this.m0 = null;
                        this.j0 = (byte) 4;
                    }
                    return jm1Var;
                }
                if (b != 3) {
                    if (b != 4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    e86 e86Var2 = jb9.a;
                    String string2 = bqVar.a.getString(R.string.share_pl_stopped);
                    string2.getClass();
                    jb9.b(string2, null);
                    sj8 sj8Var4 = nl6.d;
                    do {
                        value5 = sj8Var4.getValue();
                    } while (!sj8Var4.l(value5, kz7.n0((Set) value5, str2)));
                    return dj9Var;
                }
                str = (String) this.m0;
                x32.R(obj);
                im6 im6Var2 = im6.a;
                Context context22 = bqVar.a;
                this.m0 = null;
                this.j0 = (byte) 4;
            }
            fk6 fk6Var = (fk6) obj;
            if (fk6Var == null) {
                sj8 sj8Var5 = nl6.d;
                do {
                    value3 = sj8Var5.getValue();
                } while (!sj8Var5.l(value3, kz7.n0((Set) value3, str2)));
                return dj9Var;
            }
            xl6 xl6Var = xl6.a;
            String strF = xl6.f(fk6Var.a);
            im6 im6Var3 = im6.a;
            Context context3 = bqVar.a;
            this.m0 = strF;
            this.j0 = (byte) 2;
            Object objB = im6Var3.b(context3, this);
            if (objB == jm1Var) {
                return jm1Var;
            }
            str = strF;
            obj = objB;
            dm6Var = (dm6) ((Map) obj).get(str);
            if (dm6Var != null) {
            }
        } catch (Throwable th) {
            sj8 sj8Var6 = nl6.d;
            do {
                value2 = sj8Var6.getValue();
            } while (!sj8Var6.l(value2, kz7.n0((Set) value2, str2)));
            throw th;
        }
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((gb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                return ((gb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 2:
                return ((gb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                return ((gb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 4:
                return ((gb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 5:
                return ((gb) o((ek1) obj2, (ks2) obj)).q(dj9Var);
            case 6:
                return ((gb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 7:
                return ((gb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 8:
                return ((gb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 9:
                return ((gb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return ((gb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.READING /* 11 */:
                return ((gb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return ((gb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 13:
                return ((gb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 14:
                return ((gb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 15:
                return ((gb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 16:
                return ((gb) o((ek1) obj2, (Float) obj)).q(dj9Var);
            case 17:
                return ((gb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 18:
                return ((gb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 19:
                return ((gb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 20:
                return ((gb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 21:
                return ((gb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 22:
                return ((gb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 23:
                return ((gb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 24:
                return ((gb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 25:
                return ((gb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 26:
                return ((gb) o((ek1) obj2, (fw6) obj)).q(dj9Var);
            case 27:
                return ((gb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 28:
                return ((gb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((gb) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new gb(this.l0, this.m0, ek1Var, (byte) 0);
            case 1:
                return new gb(this.l0, this.m0, ek1Var, (byte) 1);
            case 2:
                gb gbVar = new gb(this.l0, this.m0, ek1Var, (byte) 2);
                gbVar.k0 = obj;
                return gbVar;
            case 3:
                return new gb(this.m0, ek1Var, (byte) 3);
            case 4:
                gb gbVar2 = new gb(this.l0, this.m0, ek1Var, (byte) 4);
                gbVar2.k0 = obj;
                return gbVar2;
            case 5:
                gb gbVar3 = new gb(this.m0, ek1Var, (byte) 5);
                gbVar3.l0 = obj;
                return gbVar3;
            case 6:
                return new gb(this.l0, this.m0, ek1Var, (byte) 6);
            case 7:
                return new gb(this.m0, ek1Var, (byte) 7);
            case 8:
                return new gb(this.l0, this.m0, ek1Var, (byte) 8);
            case 9:
                return new gb(this.l0, this.m0, ek1Var, (byte) 9);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new gb((Context) this.l0, (bq) this.k0, (zq5) this.m0, ek1Var);
            case DictionaryEntry.READING /* 11 */:
                return new gb((fk6) this.k0, (bq) this.l0, (String) this.m0, ek1Var, (byte) 11);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                gb gbVar4 = new gb(this.l0, this.m0, ek1Var, (byte) 12);
                gbVar4.k0 = obj;
                return gbVar4;
            case 13:
                return new gb((Uri) this.k0, (Context) this.l0, (zq5) this.m0, ek1Var, (byte) 13);
            case 14:
                return new gb((String) this.m0, (fj6) this.k0, (zq5) this.l0, ek1Var);
            case 15:
                return new gb((k35) this.k0, (fc5) this.m0, (Context) this.l0, ek1Var, (byte) 15, false);
            case 16:
                gb gbVar5 = new gb(this.m0, ek1Var, (byte) 16);
                gbVar5.l0 = obj;
                return gbVar5;
            case 17:
                gb gbVar6 = new gb(this.m0, ek1Var, (byte) 17);
                gbVar6.l0 = obj;
                return gbVar6;
            case 18:
                return new gb(this.l0, this.m0, ek1Var, (byte) 18);
            case 19:
                return new gb(this.l0, this.m0, ek1Var, (byte) 19);
            case 20:
                return new gb(this.m0, ek1Var, (byte) 20);
            case 21:
                return new gb((bq) this.l0, ek1Var, (String) this.k0);
            case 22:
                return new gb(this.m0, ek1Var, (byte) 22);
            case 23:
                return new gb((d70) this.k0, (bq) this.l0, (rp1) this.m0, ek1Var, (byte) 23);
            case 24:
                return new gb((pj8) this.k0, (zq5) this.l0, (zq5) this.m0, ek1Var, (byte) 24);
            case 25:
                return new gb((String) this.m0, (tr7) this.l0, ek1Var);
            case 26:
                gb gbVar7 = new gb(this.l0, this.m0, ek1Var, (byte) 26);
                gbVar7.k0 = obj;
                return gbVar7;
            case 27:
                return new gb((um) this.k0, (f13) this.l0, (a86) this.m0, ek1Var, (byte) 27);
            case 28:
                return new gb((ig8) this.k0, (String) this.m0, (String) this.l0, ek1Var, (byte) 28, false);
            default:
                gb gbVar8 = new gb(this.m0, ek1Var, (byte) 29);
                gbVar8.l0 = obj;
                return gbVar8;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x01e9, code lost:
    
        if (defpackage.rr5.x0(r2, r3, r5) == r0) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0243, code lost:
    
        if (defpackage.rr5.w(r5) != r0) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x02c9, code lost:
    
        if (r0 == r3) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0356, code lost:
    
        if (r9 == r10) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0067, code lost:
    
        if (r1.q1(r2, r3, r5) == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x03cb, code lost:
    
        if (r0.h(r1, null, r3, r5) == r9) goto L218;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x040d, code lost:
    
        if (defpackage.dt1.p(r1, r2, r3, r5) == r0) goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x04bb, code lost:
    
        if (r3.c(r2, r1, r0, r5) == r4) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x0553, code lost:
    
        if (r2 == r1) goto L316;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x0633, code lost:
    
        if (r1 == r4) goto L337;
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x06f5, code lost:
    
        if (defpackage.k02.s(r11, r2, r5) != r10) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:406:0x0784, code lost:
    
        if (defpackage.rr5.x0(r2, r4, r5) == r1) goto L407;
     */
    /* JADX WARN: Code restructure failed: missing block: B:426:0x07ec, code lost:
    
        if (r3 == r0) goto L436;
     */
    /* JADX WARN: Code restructure failed: missing block: B:435:0x0851, code lost:
    
        if (r4.g(r5) == r0) goto L436;
     */
    /* JADX WARN: Code restructure failed: missing block: B:461:0x08c2, code lost:
    
        if (r0 != r12) goto L463;
     */
    /* JADX WARN: Code restructure failed: missing block: B:492:0x093b, code lost:
    
        if (r0 == r2) goto L497;
     */
    /* JADX WARN: Code restructure failed: missing block: B:525:0x09e4, code lost:
    
        if (r0 == r1) goto L526;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0188, code lost:
    
        if (r10.g(r5, r0) != r11) goto L61;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x07c8  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x0810  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x095f  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0972  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x017a A[Catch: all -> 0x00ec, PHI: r0 r5
      0x017a: PHI (r0v187 java.lang.Object) = (r0v186 java.lang.Object), (r0v191 java.lang.Object) binds: [B:79:0x0177, B:63:0x00e8] A[DONT_GENERATE, DONT_INLINE]
      0x017a: PHI (r5v5 gb) = (r5v4 gb), (r5v0 gb) binds: [B:79:0x0177, B:63:0x00e8] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #6 {all -> 0x00ec, blocks: (B:62:0x00e5, B:81:0x017a, B:78:0x0167), top: B:538:0x00c5 }] */
    /* JADX WARN: Type inference failed for: r8v0, types: [ek1] */
    /* JADX WARN: Type inference failed for: r8v5, types: [d76] */
    /* JADX WARN: Type inference failed for: r8v53 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:426:0x07ec -> B:428:0x07ef). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        tj6 tj6VarW;
        boolean z;
        Object objF;
        Object objE;
        Object objB;
        qx qxVar;
        Object objA;
        px pxVar;
        cl3 cl3Var;
        px mxVar;
        Object objX0;
        Object tg7Var;
        Object objX02;
        LinkedHashSet linkedHashSet;
        Iterator it;
        Object tg7Var2;
        Object objU;
        ks2 ks2Var;
        Object objX03;
        lj8 lj8Var;
        Object objX04;
        Object objU2;
        Set setX1;
        Iterator it2;
        Object objN;
        Object objN2;
        List list;
        Object objV;
        List list2;
        Object objX05;
        Object objX06;
        Object objB2;
        ti3 ti3Var;
        Object objG;
        Float f;
        qo qoVarJ;
        Object objB3;
        Object tg7Var3;
        bq bqVar;
        gb gbVar = this;
        byte b = 5;
        byte b2 = 9;
        boolean z2 = false;
        z2 = false;
        byte b3 = 2;
        Object tg7Var4 = null;
        Boolean bool = null;
        switch (gbVar.i0) {
            case 0:
                String str = (String) gbVar.m0;
                jm1 jm1Var = jm1.X;
                byte b4 = gbVar.j0;
                if (b4 == 0) {
                    x32.R(obj);
                    tj6VarW = y76.D((Context) gbVar.l0).a().w();
                    gbVar.k0 = tj6VarW;
                    z = true;
                    gbVar.j0 = (byte) 1;
                    objF = tj6VarW.f(str, gbVar);
                    if (objF != jm1Var) {
                    }
                    return jm1Var;
                }
                if (b4 != 1) {
                    if (b4 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objE = obj;
                    z = true;
                    if (!((Collection) objE).isEmpty()) {
                        z2 = z;
                    }
                    return Boolean.valueOf(z2);
                }
                tj6VarW = (tj6) gbVar.k0;
                x32.R(obj);
                objF = obj;
                z = true;
                if (objF != null) {
                    gbVar.k0 = null;
                    gbVar.j0 = (byte) 2;
                    objE = tj6VarW.e(str, gbVar);
                    break;
                }
                return Boolean.valueOf(z2);
            case 1:
                kx kxVar = (kx) gbVar.m0;
                qx qxVar2 = (qx) gbVar.l0;
                jm1 jm1Var2 = jm1.X;
                byte b5 = gbVar.j0;
                if (b5 == 0) {
                    x32.R(obj);
                    tx txVar = qxVar2.s0;
                    if (txVar != null) {
                        yk3 yk3VarM = qxVar2.m(kxVar.b, true);
                        p77 p77Var = kxVar.a;
                        gbVar.j0 = (byte) 1;
                        objA = txVar.a(p77Var, yk3VarM, gbVar);
                        break;
                    } else {
                        yk3 yk3VarM2 = qxVar2.m(kxVar.b, false);
                        p77 p77Var2 = kxVar.a;
                        gbVar.k0 = qxVar2;
                        gbVar.j0 = (byte) 2;
                        objB = p77Var2.b(yk3VarM2, gbVar);
                        if (objB != jm1Var2) {
                            qxVar = qxVar2;
                            cl3Var = (cl3) objB;
                            qxVar.getClass();
                            if (!(cl3Var instanceof lr8)) {
                            }
                            pxVar = mxVar;
                        }
                    }
                    return jm1Var2;
                }
                if (b5 == 1) {
                    x32.R(obj);
                    objA = obj;
                    pxVar = (px) objA;
                } else {
                    if (b5 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    qx qxVar3 = (qx) gbVar.k0;
                    x32.R(obj);
                    qxVar = qxVar3;
                    objB = obj;
                    cl3Var = (cl3) objB;
                    qxVar.getClass();
                    if (!(cl3Var instanceof lr8)) {
                        lr8 lr8Var = (lr8) cl3Var;
                        mxVar = new ox(t32.l(lr8Var.a, lr8Var.b.a), lr8Var);
                    } else {
                        if (!(cl3Var instanceof pi2)) {
                            k91.d();
                            return null;
                        }
                        pi2 pi2Var = (pi2) cl3Var;
                        ti3 ti3Var2 = pi2Var.a;
                        mxVar = new mx(ti3Var2 != null ? t32.l(ti3Var2, pi2Var.b.a) : 0, pi2Var);
                    }
                    pxVar = mxVar;
                }
                qxVar2.n(pxVar);
                return dj9.a;
            case 2:
                to3 to3Var = to3.h0;
                a30 a30Var = (a30) gbVar.l0;
                e86 e86Var = a30Var.e;
                w20 w20Var = a30Var.b;
                e86 e86Var2 = a30Var.d;
                im1 im1Var = (im1) gbVar.k0;
                jm1 jm1Var3 = jm1.X;
                byte b6 = gbVar.j0;
                try {
                    try {
                    } catch (Throwable th) {
                        tg7Var = new tg7(th);
                    }
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused) {
                    gbVar.k0 = null;
                    gbVar.j0 = (byte) 2;
                    px1 px1Var = w32.a;
                    objX0 = rr5.x0(mw1.Z, new c7(w20Var, , b), gbVar);
                    break;
                }
                if (b6 == 0) {
                    x32.R(obj);
                    x20 x20Var = new x20(a30Var, z2 ? (byte) 1 : (byte) 0);
                    gbVar.k0 = im1Var;
                    gbVar.j0 = (byte) 1;
                    px1 px1Var2 = w32.a;
                    objX02 = rr5.x0(mw1.Z, new v20(w20Var, x20Var, null), gbVar);
                    if (objX02 == jm1Var3) {
                        return jm1Var3;
                    }
                } else {
                    if (b6 != 1) {
                        if (b6 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objX0 = obj;
                        tg7Var = (t20) objX0;
                        t20 t20Var = (t20) (tg7Var instanceof tg7 ? null : tg7Var);
                        if (t20Var == null || t20Var.a.size() <= 0) {
                            e86Var2.setValue(to3.i0);
                        } else {
                            e86Var.setValue(t20Var);
                            e86Var2.setValue(to3Var);
                        }
                        ((eb) gbVar.m0).a();
                        return dj9.a;
                    }
                    x32.R(obj);
                    objX02 = obj;
                }
                e86Var.setValue((t20) objX02);
                e86Var2.setValue(to3Var);
                return dj9.a;
            case 3:
                jm1 jm1Var4 = jm1.X;
                byte b7 = gbVar.j0;
                if (b7 == 0) {
                    x32.R(obj);
                    bk0 bk0Var = (bk0) gbVar.m0;
                    synchronized (bk0Var.f) {
                        linkedHashSet = bk0Var.g;
                    }
                    it = linkedHashSet.iterator();
                    if (!it.hasNext()) {
                    }
                    return jm1Var4;
                }
                if (b7 != 1) {
                    if (b7 == 2) {
                        x32.R(obj);
                        return dj9.a;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                nk0 nk0Var = (nk0) gbVar.l0;
                it = (Iterator) gbVar.k0;
                x32.R(obj);
                Object objA2 = obj;
                if (!((Boolean) objA2).booleanValue()) {
                    Log.w("CXCP", "Failed to await closure from " + nk0Var + "!");
                }
                if (!it.hasNext()) {
                    nk0Var = (nk0) it.next();
                    Log.d("CXCP", "Camera2Backend#shutdownAsync: Awaiting closure from " + nk0Var);
                    gbVar.k0 = it;
                    gbVar.l0 = nk0Var;
                    gbVar.j0 = (byte) 1;
                    objA2 = nk0Var.a(gbVar);
                    break;
                } else {
                    Log.d("CXCP", "Camera2Backend#shutdownAsync: Closing all cameras (if any)");
                    dm0 dm0Var = ((bk0) gbVar.m0).d;
                    dj9 dj9Var = dj9.a;
                    dm0Var.a.a.i.X(dj9Var);
                    jf7 jf7Var = new jf7();
                    ed1 ed1Var = jf7Var.a;
                    if (((hg0) dm0Var.f.e).b(jf7Var) instanceof hw0) {
                        Log.e("CXCP", "Camera close all request failed!");
                        ed1Var.X(dj9Var);
                    }
                    gbVar.k0 = null;
                    gbVar.l0 = null;
                    gbVar.j0 = (byte) 2;
                    break;
                }
                return jm1Var4;
            case 4:
                jm1 jm1Var5 = jm1.X;
                byte b8 = gbVar.j0;
                try {
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                if (b8 == 0) {
                    x32.R(obj);
                    bq bqVar2 = (bq) gbVar.l0;
                    String str2 = (String) gbVar.m0;
                    aj0 aj0Var = bqVar2.f;
                    gbVar.k0 = null;
                    gbVar.j0 = (byte) 1;
                    objU = aj0Var.U(str2, gbVar);
                    if (objU == jm1Var5) {
                        return jm1Var5;
                    }
                } else {
                    if (b8 != 1) {
                        if (b8 == 2) {
                            x32.R(obj);
                            return dj9.a;
                        }
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objU = obj;
                }
                tg7Var2 = ((gc) objU).c;
                boolean z3 = tg7Var2 instanceof tg7;
                Object obj2 = tg7Var2;
                if (z3) {
                    obj2 = null;
                }
                List list3 = (List) obj2;
                if (list3 == null) {
                    list3 = ge2.X;
                }
                if (!list3.isEmpty()) {
                    px1 px1Var3 = w32.a;
                    q83 q83Var = q55.a;
                    mc1 mc1Var = new mc1(list3, , z2 ? (byte) 1 : (byte) 0);
                    gbVar.k0 = null;
                    gbVar.j0 = (byte) 2;
                    break;
                }
                return dj9.a;
            case 5:
                dj9 dj9Var2 = dj9.a;
                xs1 xs1Var = (xs1) gbVar.m0;
                jm1 jm1Var6 = jm1.X;
                byte b9 = gbVar.j0;
                if (b9 == 0) {
                    x32.R(obj);
                    ks2Var = (ks2) gbVar.l0;
                    gbVar.l0 = ks2Var;
                    gbVar.j0 = (byte) 1;
                    objX03 = rr5.x0(xs1Var.Y.H(), new rs1(xs1Var, , (byte) 1), gbVar);
                    if (objX03 != jm1Var6) {
                    }
                    return jm1Var6;
                }
                if (b9 == 1) {
                    ks2Var = (ks2) gbVar.l0;
                    x32.R(obj);
                    objX03 = obj;
                } else if (b9 == 2) {
                    lj8Var = (sr1) gbVar.k0;
                    ks2Var = (ks2) gbVar.l0;
                    x32.R(obj);
                    ss2 ss2Var = new ss2(new m6(new us2(new us2(new us2(new j9(xs1Var, , b2), xs1Var.k0.a), new i9(b3, , b), b3), new c7(lj8Var, , (byte) 14), (byte) 1), b3), new pr(xs1Var, null), (byte) 0);
                    gbVar.l0 = null;
                    gbVar.k0 = null;
                    gbVar.j0 = (byte) 3;
                    break;
                } else {
                    if (b9 == 3) {
                        x32.R(obj);
                        return dj9Var2;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                lj8 lj8Var2 = (lj8) objX03;
                if (lj8Var2 instanceof sr1) {
                    sr1 sr1Var = (sr1) lj8Var2;
                    Object obj3 = sr1Var.b;
                    gbVar.l0 = ks2Var;
                    gbVar.k0 = sr1Var;
                    gbVar.j0 = (byte) 2;
                    if (ks2Var.h(obj3, gbVar) != jm1Var6) {
                        lj8Var = lj8Var2;
                        ss2 ss2Var2 = new ss2(new m6(new us2(new us2(new us2(new j9(xs1Var, , b2), xs1Var.k0.a), new i9(b3, , b), b3), new c7(lj8Var, , (byte) 14), (byte) 1), b3), new pr(xs1Var, null), (byte) 0);
                        gbVar.l0 = null;
                        gbVar.k0 = null;
                        gbVar.j0 = (byte) 3;
                    }
                    return jm1Var6;
                }
                if (lj8Var2 instanceof ui9) {
                    qi0.p("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                    return null;
                }
                if (lj8Var2 instanceof r67) {
                    throw ((r67) lj8Var2).b;
                }
                if (!(lj8Var2 instanceof up2)) {
                    if (lj8Var2 instanceof rv5) {
                        qi0.p("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    k91.d();
                    return null;
                }
                return dj9Var2;
            case 6:
                dj9 dj9Var3 = dj9.a;
                t20 t20Var2 = (t20) gbVar.l0;
                a30 a30Var2 = (a30) gbVar.m0;
                e86 e86Var3 = a30Var2.g;
                jm1 jm1Var7 = jm1.X;
                byte b10 = gbVar.j0;
                if (b10 == 0) {
                    x32.R(obj);
                    if (t20Var2 != null) {
                        if (((String) e86Var3.getValue()).length() > 0) {
                            gbVar.j0 = (byte) 1;
                            if (s38.z0(300L, gbVar) != jm1Var7) {
                            }
                            return jm1Var7;
                        }
                    }
                    return dj9Var3;
                }
                if (b10 != 1) {
                    if (b10 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    a30Var2 = (a30) gbVar.k0;
                    x32.R(obj);
                    objX04 = obj;
                    List list4 = (List) objX04;
                    a30Var2.getClass();
                    list4.getClass();
                    a30Var2.h.setValue(list4);
                    return dj9Var3;
                }
                x32.R(obj);
                String str3 = (String) e86Var3.getValue();
                px1 px1Var4 = w32.a;
                c7 c7Var = new c7((Object) t20Var2, (Object) str3, (ek1) , (byte) 15);
                gbVar.k0 = a30Var2;
                gbVar.j0 = (byte) 2;
                objX04 = rr5.x0(px1Var4, c7Var, gbVar);
                break;
            case 7:
                aj0 aj0Var2 = (aj0) gbVar.m0;
                jm1 jm1Var8 = jm1.X;
                byte b11 = gbVar.j0;
                if (b11 == 0) {
                    x32.R(obj);
                    p41 p41Var = new p41((y67) aj0Var2.Z, (byte) 2);
                    gbVar.j0 = (byte) 1;
                    objU2 = y12.U(p41Var, gbVar);
                    break;
                } else {
                    if (b11 != 1) {
                        if (b11 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        it2 = (Iterator) gbVar.l0;
                        setX1 = (Set) gbVar.k0;
                        x32.R(obj);
                        while (it2.hasNext()) {
                            String str4 = (String) it2.next();
                            if (setX1.contains(str4)) {
                                str4.getClass();
                                gu6 gu6Var = new gu6(str4);
                                du6 du6Var = new du6(str4, null, new cu6(gu6Var, z2 ? (byte) 1 : (byte) 0), new bu6(gu6Var, (byte) 1));
                                gbVar.k0 = setX1;
                                gbVar.l0 = it2;
                                gbVar.j0 = (byte) 2;
                                if (aj0Var2.q1(du6Var, null, gbVar) == jm1Var8) {
                                    return jm1Var8;
                                }
                            }
                        }
                        return dj9.a;
                    }
                    x32.R(obj);
                    objU2 = obj;
                }
                Set setKeySet = ((qq5) objU2).a().keySet();
                ArrayList arrayList = new ArrayList(j81.r0(setKeySet, 10));
                Iterator it3 = setKeySet.iterator();
                while (it3.hasNext()) {
                    arrayList.add(((gu6) it3.next()).a);
                }
                setX1 = i81.x1(arrayList);
                it2 = sl2.c.iterator();
                while (it2.hasNext()) {
                }
                return dj9.a;
            case 8:
                String str5 = (String) gbVar.m0;
                r81 r81Var = (r81) gbVar.l0;
                jm1 jm1Var9 = jm1.X;
                byte b12 = gbVar.j0;
                if (b12 == 0) {
                    x32.R(obj);
                    kc3 kc3Var = new kc3(r81Var, str5, , z2 ? (byte) 1 : (byte) 0);
                    gbVar.j0 = (byte) 1;
                    objN = r81Var.n(kc3Var, gbVar);
                    if (objN != jm1Var9) {
                    }
                    return jm1Var9;
                }
                if (b12 != 1) {
                    if (b12 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    lu luVar = (lu) gbVar.k0;
                    x32.R(obj);
                    return luVar;
                }
                x32.R(obj);
                objN = obj;
                lu luVar2 = (lu) objN;
                if (luVar2 == null) {
                    return luVar2;
                }
                bd3 bd3Var = bd3.a;
                bq bqVar3 = (bq) r81Var.X;
                gbVar.k0 = luVar2;
                gbVar.j0 = (byte) 2;
                if (bd3Var.i(bqVar3, str5, luVar2, gbVar) != jm1Var9) {
                    return luVar2;
                }
                return jm1Var9;
            case 9:
                String str6 = (String) gbVar.m0;
                r81 r81Var2 = (r81) gbVar.l0;
                bq bqVar4 = (bq) r81Var2.X;
                jm1 jm1Var10 = jm1.X;
                byte b13 = gbVar.j0;
                try {
                    if (b13 == 0) {
                        x32.R(obj);
                        kc3 kc3Var2 = new kc3(r81Var2, str6, , (byte) 1);
                        gbVar.j0 = (byte) 1;
                        objN2 = r81Var2.n(kc3Var2, gbVar);
                        if (objN2 != jm1Var10) {
                        }
                        return jm1Var10;
                    }
                    if (b13 != 1) {
                        if (b13 != 2) {
                            if (b13 != 3) {
                                qi0.p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            list2 = (List) gbVar.k0;
                            x32.R(obj);
                            return list2;
                        }
                        list = (List) gbVar.k0;
                        try {
                            x32.R(obj);
                            objV = obj;
                            Boolean bool2 = (Boolean) objV;
                            bool2.getClass();
                            bool = bool2;
                        } catch (Exception e2) {
                            e = e2;
                            fo0.B("home: ", e.getClass().getSimpleName(), ": ", e.getMessage(), "Auvalys");
                            list2 = list;
                            if (tt3.o0(bool, Boolean.FALSE)) {
                            }
                            return list2;
                        }
                        list2 = list;
                        if (tt3.o0(bool, Boolean.FALSE)) {
                            ae7 ae7Var = ae7.a;
                            gbVar.k0 = list2;
                            gbVar.j0 = (byte) 3;
                            break;
                        }
                        return list2;
                    }
                    x32.R(obj);
                    objN2 = obj;
                    List list5 = (List) objN2;
                    if (list5 == null) {
                        return list5;
                    }
                    try {
                        id3 id3VarD = bqVar4.a().D();
                        gbVar.k0 = list5;
                        gbVar.j0 = (byte) 2;
                        objV = sd0.V(gbVar, new k52(str6, (byte) 6), id3VarD.a, true, false);
                    } catch (Exception e3) {
                        e = e3;
                        list = list5;
                        fo0.B("home: ", e.getClass().getSimpleName(), ": ", e.getMessage(), "Auvalys");
                        list2 = list;
                        if (tt3.o0(bool, Boolean.FALSE)) {
                        }
                        return list2;
                    }
                    if (objV != jm1Var10) {
                        list = list5;
                        Boolean bool22 = (Boolean) objV;
                        bool22.getClass();
                        bool = bool22;
                        list2 = list;
                        if (tt3.o0(bool, Boolean.FALSE)) {
                        }
                        return list2;
                    }
                    return jm1Var10;
                } catch (CancellationException e4) {
                    throw e4;
                }
            case DictionaryEntry.BASE_FORM /* 10 */:
                jm1 jm1Var11 = jm1.X;
                byte b14 = gbVar.j0;
                if (b14 == 0) {
                    x32.R(obj);
                    x51 x51Var = x51.a;
                    gbVar.j0 = (byte) 1;
                    if (x51Var.c(20000L, gbVar) != jm1Var11) {
                    }
                    return jm1Var11;
                }
                if (b14 != 1) {
                    if (b14 == 2) {
                        x32.R(obj);
                        return dj9.a;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Context context = (Context) gbVar.l0;
                bq bqVar5 = (bq) gbVar.k0;
                zq5 zq5Var = (zq5) gbVar.m0;
                gbVar.j0 = (byte) 2;
                break;
            case DictionaryEntry.READING /* 11 */:
                jm1 jm1Var12 = jm1.X;
                byte b15 = gbVar.j0;
                if (b15 == 0) {
                    x32.R(obj);
                    il6 il6Var = il6.a;
                    File fileE = il6.e(((fk6) gbVar.k0).d);
                    if (fileE != null) {
                        px1 px1Var5 = w32.a;
                        mw1 mw1Var = mw1.Z;
                        hr hrVar = new hr(fileE, (ek1) , b2);
                        gbVar.j0 = (byte) 1;
                        objX05 = rr5.x0(mw1Var, hrVar, gbVar);
                        if (objX05 != jm1Var12) {
                            if (((Boolean) objX05).booleanValue()) {
                            }
                        }
                        return jm1Var12;
                    }
                    return dj9.a;
                }
                if (b15 != 1) {
                    if (b15 == 2) {
                        x32.R(obj);
                        return dj9.a;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                objX05 = obj;
                if (((Boolean) objX05).booleanValue()) {
                    tj6 tj6VarW2 = ((bq) gbVar.l0).a().w();
                    String str7 = (String) gbVar.m0;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    gbVar.j0 = (byte) 2;
                    break;
                }
                return dj9.a;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                dj9 dj9Var4 = dj9.a;
                im1 im1Var2 = (im1) gbVar.k0;
                jm1 jm1Var13 = jm1.X;
                byte b16 = gbVar.j0;
                try {
                } catch (Throwable th3) {
                    tg7Var4 = new tg7(th3);
                }
                if (b16 == 0) {
                    x32.R(obj);
                    il6 il6Var2 = il6.a;
                    File fileE2 = il6.e(((fk6) gbVar.l0).d);
                    if (fileE2 != null) {
                        fileE2.delete();
                    }
                    tj6 tj6VarW3 = ((wp7) gbVar.m0).a.a().w();
                    String str8 = ((fk6) gbVar.l0).a;
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    gbVar.k0 = im1Var2;
                    gbVar.j0 = (byte) 1;
                    if (tj6VarW3.h(str8, null, jCurrentTimeMillis2, gbVar) != jm1Var13) {
                    }
                    return jm1Var13;
                }
                if (b16 != 1) {
                    if (b16 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    tg7Var4 = dj9Var4;
                    return new ug7(tg7Var4);
                }
                x32.R(obj);
                if (((fk6) gbVar.l0).e == null) {
                    return null;
                }
                v2a v2aVar = sd0.s;
                if (v2aVar == null || !v2aVar.d()) {
                    v2aVar = null;
                }
                if (v2aVar == null) {
                    v2aVar = null;
                }
                if (v2aVar != null) {
                    gbVar.k0 = null;
                    gbVar.j0 = (byte) 2;
                    break;
                }
                return new ug7(tg7Var4);
            case 13:
                Context context2 = (Context) gbVar.l0;
                Uri uri = (Uri) gbVar.k0;
                dj9 dj9Var5 = dj9.a;
                jm1 jm1Var14 = jm1.X;
                byte b17 = gbVar.j0;
                try {
                } catch (CancellationException e5) {
                    throw e5;
                } catch (Exception unused2) {
                }
                if (b17 == 0) {
                    x32.R(obj);
                    if (uri != null) {
                        vk3 vk3Var = new vk3(context2);
                        vk3Var.c = uri;
                        vk3Var.c(128);
                        bl3.a(vk3Var);
                        yk3 yk3VarA = vk3Var.a();
                        p77 p77VarA = y58.a(context2);
                        gbVar.j0 = (byte) 1;
                        objB2 = p77VarA.b(yk3VarA, gbVar);
                        if (objB2 == jm1Var14) {
                            return jm1Var14;
                        }
                    }
                    return dj9Var5;
                }
                if (b17 != 1) {
                    if (b17 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objX06 = obj;
                    g80 g80Var = (g80) objX06;
                    if (g80Var != null) {
                        ((zq5) gbVar.m0).setValue(g80Var);
                    }
                    return dj9Var5;
                }
                x32.R(obj);
                objB2 = obj;
                lr8 lr8Var2 = objB2 instanceof lr8 ? (lr8) objB2 : null;
                Bitmap bitmapB0 = (lr8Var2 == null || (ti3Var = lr8Var2.a) == null) ? null : q42.b0(ti3Var);
                if (bitmapB0 != null) {
                    px1 px1Var6 = w32.a;
                    cn1 cn1Var = new cn1(bitmapB0, , (byte) 3);
                    gbVar.j0 = (byte) 2;
                    objX06 = rr5.x0(px1Var6, cn1Var, gbVar);
                    break;
                }
                return dj9Var5;
            case 14:
                jm1 jm1Var15 = jm1.X;
                byte b18 = gbVar.j0;
                if (b18 == 0) {
                    x32.R(obj);
                    m6 m6VarO = m52.O(new an((fj6) gbVar.k0, (byte) 2));
                    b7 b7Var = new b7(b3, , (byte) 18);
                    gbVar.j0 = (byte) 1;
                    if (y12.V(m6VarO, b7Var, gbVar) != jm1Var15) {
                    }
                    return jm1Var15;
                }
                if (b18 == 1) {
                    x32.R(obj);
                } else if (b18 == 2) {
                    x32.R(obj);
                    gbVar.j0 = (byte) 3;
                    break;
                } else {
                    if (b18 != 3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    ((zq5) gbVar.l0).setValue((String) gbVar.m0);
                    return dj9.a;
                }
                gbVar.j0 = (byte) 2;
                if (s38.z0(1200L, gbVar) != jm1Var15) {
                    gbVar.j0 = (byte) 3;
                }
                return jm1Var15;
            case 15:
                jm1 jm1Var16 = jm1.X;
                byte b19 = gbVar.j0;
                if (b19 == 0) {
                    x32.R(obj);
                    k35 k35Var = (k35) gbVar.k0;
                    fc5 fc5Var = (fc5) gbVar.m0;
                    r25 r25Var = r25.Y;
                    gbVar.j0 = (byte) 1;
                    objG = k35Var.g(fc5Var, r25Var, gbVar);
                    if (objG != jm1Var16) {
                    }
                    return jm1Var16;
                }
                if (b19 != 1) {
                    if (b19 == 2) {
                        x32.R(obj);
                        return dj9.a;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                objG = obj;
                px1 px1Var7 = w32.a;
                q83 q83Var2 = q55.a;
                c7 c7Var2 = new c7(gbVar.l0, objG, (ek1) , (byte) 29);
                gbVar.j0 = (byte) 2;
                break;
            case 16:
                dj9 dj9Var6 = dj9.a;
                v65 v65Var = (v65) gbVar.m0;
                um umVar = v65Var.D0;
                jm1 jm1Var17 = jm1.X;
                byte b20 = gbVar.j0;
                try {
                } catch (Throwable th4) {
                    Float f2 = new Float(0.0f);
                    gbVar.l0 = th4;
                    gbVar.k0 = null;
                    gbVar.j0 = (byte) 4;
                    if (umVar.g(gbVar, f2) != jm1Var17) {
                        throw th4;
                    }
                }
                if (b20 == 0) {
                    x32.R(obj);
                    f = (Float) gbVar.l0;
                    if (f != null) {
                        int i = v65Var.s0;
                        float fFloatValue = f.floatValue();
                        int i2 = v65Var.u0;
                        short s = v65Var.t0;
                        zg9 zg9Var = new zg9((int) Math.ceil(fFloatValue / (Math.abs(eh9.A0(v65Var).C0.D0(v65Var.v0)) / 1000.0f)), s, ec2.c);
                        long j = ((-s) + i2) * (-1);
                        qoVarJ = i == Integer.MAX_VALUE ? rw.J(zg9Var, null, j, 2) : new xe7(i, zg9Var, ve7.X, j);
                        Float f3 = new Float(0.0f);
                        gbVar = this;
                        gbVar.l0 = f;
                        gbVar.k0 = qoVarJ;
                        gbVar.j0 = (byte) 1;
                        if (umVar.g(gbVar, f3) != jm1Var17) {
                            Float f4 = f;
                            qo qoVar = qoVarJ;
                            um umVar2 = v65Var.D0;
                            gbVar.l0 = null;
                            gbVar.k0 = null;
                            gbVar.j0 = (byte) 2;
                            objB3 = um.b(umVar2, f4, qoVar, null, null, gbVar, 12);
                            if (objB3 == jm1Var17) {
                            }
                        }
                        return jm1Var17;
                    }
                    return dj9Var6;
                }
                if (b20 == 1) {
                    qoVarJ = (qo) gbVar.k0;
                    f = (Float) gbVar.l0;
                    x32.R(obj);
                    Float f42 = f;
                    qo qoVar2 = qoVarJ;
                    um umVar22 = v65Var.D0;
                    gbVar.l0 = null;
                    gbVar.k0 = null;
                    gbVar.j0 = (byte) 2;
                    objB3 = um.b(umVar22, f42, qoVar2, null, null, gbVar, 12);
                    if (objB3 == jm1Var17) {
                        Float f5 = new Float(0.0f);
                        gbVar.j0 = (byte) 3;
                    }
                    return jm1Var17;
                }
                if (b20 == 2) {
                    x32.R(obj);
                    objB3 = obj;
                    Float f52 = new Float(0.0f);
                    gbVar.j0 = (byte) 3;
                    break;
                } else {
                    if (b20 == 3) {
                        x32.R(obj);
                        return dj9Var6;
                    }
                    if (b20 != 4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Throwable th5 = (Throwable) gbVar.l0;
                    x32.R(obj);
                    throw th5;
                }
            case 17:
                return s(obj);
            case 18:
                return t(obj);
            case 19:
                return v(obj);
            case 20:
                return w(obj);
            case 21:
                return y(obj);
            case 22:
                return A(obj);
            case 23:
                return B(obj);
            case 24:
                return E(obj);
            case 25:
                return F(obj);
            case 26:
                return H(obj);
            case 27:
                return I(obj);
            case 28:
                return J(obj);
            default:
                jm1 jm1Var18 = jm1.X;
                byte b21 = gbVar.j0;
                try {
                } catch (Throwable th6) {
                    tg7Var3 = new tg7(th6);
                }
                if (b21 == 0) {
                    x32.R(obj);
                    bqVar = (bq) gbVar.m0;
                    AuvalysDatabase auvalysDatabaseA = bqVar.a();
                    sv svVar = new sv(auvalysDatabaseA, null);
                    gbVar.l0 = null;
                    gbVar.k0 = bqVar;
                    gbVar.j0 = (byte) 1;
                    if (mj7.T0(auvalysDatabaseA, svVar, gbVar) == jm1Var18) {
                    }
                    return jm1Var18;
                }
                if (b21 != 1) {
                    if (b21 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    tg7Var3 = dj9.a;
                    return new ug7(tg7Var3);
                }
                bqVar = (bq) gbVar.k0;
                x32.R(obj);
                aj0 aj0Var3 = bqVar.e;
                du6 du6Var2 = i2a.f;
                Long l = new Long(0L);
                gbVar.l0 = null;
                gbVar.k0 = null;
                gbVar.j0 = (byte) 2;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(bq bqVar, ek1 ek1Var, String str) {
        super(2, ek1Var);
        this.i0 = (byte) 21;
        this.k0 = str;
        this.l0 = bqVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gb(Object obj, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.m0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gb(Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.m0 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gb(Object obj, Object obj2, Object obj3, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
        this.l0 = obj2;
        this.m0 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gb(Object obj, Object obj2, Object obj3, ek1 ek1Var, byte b, boolean z) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
        this.m0 = obj2;
        this.l0 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(String str, fj6 fj6Var, zq5 zq5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 14;
        this.m0 = str;
        this.k0 = fj6Var;
        this.l0 = zq5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(String str, tr7 tr7Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 25;
        this.m0 = str;
        this.l0 = tr7Var;
    }
}
