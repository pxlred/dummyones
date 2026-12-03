package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.database.SQLException;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.SystemClock;
import android.util.Log;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d7 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public byte j0;
    public Object k0;
    public final /* synthetic */ Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(Context context, wc5 wc5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 18;
        this.l0 = context;
        this.k0 = wc5Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x007b, code lost:
    
        if (defpackage.rr5.x0(r13, r14, r12) == r6) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object A(Object obj) {
        d7 d7Var;
        wc5 wc5Var = (wc5) this.k0;
        byte b = this.j0;
        Object obj2 = this.l0;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            s57 s57Var = s57.A0;
            Context context = (Context) obj2;
            CharSequence charSequence = wc5Var.a;
            String string = charSequence != null ? charSequence.toString() : null;
            String str = string == null ? "" : string;
            CharSequence charSequence2 = wc5Var.b;
            String string2 = charSequence2 != null ? charSequence2.toString() : null;
            String str2 = string2 == null ? "" : string2;
            Uri uri = wc5Var.n;
            String string3 = uri != null ? uri.toString() : null;
            this.j0 = (byte) 1;
            d7Var = this;
            obj = s57Var.P(context, str, str2, string3, d7Var);
            if (obj != jm1Var) {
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
        d7Var = this;
        if (!((Boolean) obj).booleanValue()) {
            px1 px1Var = w32.a;
            q83 q83Var = q55.a;
            v7 v7Var = new v7((Context) obj2, ek1Var, (byte) 10);
            d7Var.j0 = (byte) 2;
        }
        return dj9.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005b, code lost:
    
        if (r1.l(r7, r6) != r5) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0053 A[PHI: r1 r7
      0x0053: PHI (r1v1 kh1) = (r1v3 kh1), (r1v5 kh1) binds: [B:13:0x0050, B:9:0x001b] A[DONT_GENERATE, DONT_INLINE]
      0x0053: PHI (r7v6 java.lang.Object) = (r7v14 java.lang.Object), (r7v0 java.lang.Object) binds: [B:13:0x0050, B:9:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005b -> B:18:0x005e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object B(Object obj) {
        kh1 kh1Var;
        aj0 aj0Var = (aj0) this.l0;
        byte b = this.j0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            if (((AtomicInteger) ((n85) aj0Var.h0).Y).get() <= 0) {
                qi0.p("Check failed.");
                return null;
            }
            y12.T(((im1) aj0Var.X).H());
            kh1Var = (kh1) aj0Var.Y;
            hg0 hg0Var = (hg0) aj0Var.Z;
            this.k0 = kh1Var;
            this.j0 = (byte) 1;
            obj = hg0Var.n(this);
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
            if (((AtomicInteger) ((n85) aj0Var.h0).Y).decrementAndGet() == 0) {
                return dj9.a;
            }
            y12.T(((im1) aj0Var.X).H());
            kh1Var = (kh1) aj0Var.Y;
            hg0 hg0Var2 = (hg0) aj0Var.Z;
            this.k0 = kh1Var;
            this.j0 = (byte) 1;
            obj = hg0Var2.n(this);
            if (obj != jm1Var) {
                this.k0 = null;
                this.j0 = (byte) 2;
            }
            return jm1Var;
        }
        kh1Var = (kh1) this.k0;
        x32.R(obj);
        this.k0 = null;
        this.j0 = (byte) 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        if (r7 == r5) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object E(Object obj) {
        im1 im1Var = (im1) this.k0;
        byte b = this.j0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            this.k0 = im1Var;
            this.j0 = (byte) 1;
            if (s38.z0(2500L, this) != jm1Var) {
            }
            return jm1Var;
        }
        if (b != 1) {
            if (b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
            return dj9.a;
        }
        x32.R(obj);
        wq3 wq3Var = (wq3) ((wp7) this.l0).a.f.X;
        this.k0 = null;
        this.j0 = (byte) 2;
        obj = wq3Var.f(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
    
        if (r5.l(r4) == r3) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object F(Object obj) {
        byte b = this.j0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            t14 t14Var = (t14) this.k0;
            this.j0 = (byte) 1;
            if (t14Var.x0(this) != jm1Var) {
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
        ev6 ev6Var = (ev6) this.l0;
        this.j0 = (byte) 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0040, code lost:
    
        if (r7 == r5) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object H(Object obj) {
        Object tg7Var;
        im1 im1Var = (im1) this.k0;
        byte b = this.j0;
        jm1 jm1Var = jm1.X;
        try {
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (b == 0) {
            x32.R(obj);
            this.k0 = im1Var;
            this.j0 = (byte) 1;
            if (s38.z0(20000L, this) != jm1Var) {
            }
            return jm1Var;
        }
        if (b != 1) {
            if (b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
            tg7Var = (Boolean) obj;
            tg7Var.getClass();
            Throwable thA = ug7.a(tg7Var);
            if (thA != null) {
                Log.w("AuvalysTemu", "start upload failed: ".concat(thA.getClass().getSimpleName()));
            }
            return dj9.a;
        }
        x32.R(obj);
        bq bqVar = (bq) this.l0;
        vz8 vz8Var = vz8.a;
        cl9 cl9Var = cl9.Y;
        this.k0 = null;
        this.j0 = (byte) 2;
        obj = vz8Var.b(bqVar, cl9Var, false, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a4, code lost:
    
        if (r0.b(r2, r11, r10) == r8) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object I(Object obj) {
        Map mapSingletonMap;
        o09 o09Var = (o09) this.k0;
        byte b = this.j0;
        int iB = R.string.temu_err_code;
        i09 i09Var = i09.a;
        jm1 jm1Var = jm1.X;
        try {
            try {
                try {
                } catch (va8 e) {
                    gb8 gb8Var = e.X;
                    if (gb8Var == gb8.p0 || gb8Var == gb8.h0) {
                        o09Var.f(i09Var);
                    } else {
                        Context context = o09Var.a.a;
                        gb8Var.getClass();
                        gb8 gb8Var2 = gb8.j0;
                        if (gb8Var != gb8Var2) {
                            if (gb8Var != gb8Var2) {
                                gb8 gb8Var3 = gb8.i0;
                            }
                            if (gb8Var == gb8.k0) {
                                iB = R.string.temu_err_full;
                            } else if (gb8Var == gb8.l0) {
                                iB = R.string.temu_err_too_many;
                            } else if (gb8Var != gb8.Z) {
                                iB = ua8.b(gb8Var);
                            }
                        }
                        o09Var.e(context.getString(iB));
                    }
                }
            } catch (CancellationException e2) {
                throw e2;
            } catch (Exception e3) {
                Log.w("AuvalysTemu", "code failed: ".concat(e3.getClass().getSimpleName()));
                o09Var.e(o09Var.a.a.getString(R.string.social_err_later));
            }
            if (b == 0) {
                x32.R(obj);
                u02 u02Var = u02.u0;
                bq bqVar = o09Var.a;
                m24 m24Var = (m24) this.l0;
                this.j0 = (byte) 1;
                obj = u02Var.t(bqVar, m24Var, this);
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
            l24 l24Var = (l24) obj;
            if (l24Var instanceof j24) {
                o09Var.f(i09Var);
                l0 l0Var = o09Var.c;
                String str = ((j24) l24Var).a;
                String str2 = ((j24) l24Var).b;
                str.getClass();
                if (str2 == null || rp8.e0(str2)) {
                    mapSingletonMap = Collections.singletonMap("join", str);
                    mapSingletonMap.getClass();
                } else {
                    mapSingletonMap = q65.i0(new g76("join", str), new g76("joinName", str2));
                }
                l0Var.b(new kk7("live", mapSingletonMap));
            } else if (l24Var instanceof k24) {
                String str3 = ((k24) l24Var).a;
                v09 v09Var = ((k24) l24Var).b;
                this.j0 = (byte) 2;
            } else {
                if (!tt3.o0(l24Var, i24.a)) {
                    throw new id1();
                }
                o09Var.e(o09Var.a.a.getString(R.string.temu_err_code));
            }
            return dj9.a;
        } finally {
            o09Var.d(false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        if (r1.e(r0, r7, r6) == r5) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object s(Object obj) {
        fc5 fc5Var = (fc5) this.l0;
        k35 k35Var = (k35) this.k0;
        byte b = this.j0;
        jm1 jm1Var = jm1.X;
        try {
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            Log.w("AuvalysLyrics", "prefetch failed", e2);
        }
        if (b == 0) {
            x32.R(obj);
            a15 a15VarB = k35Var.b();
            String str = fc5Var.a;
            str.getClass();
            this.j0 = (byte) 1;
            obj = a15VarB.b(str, this);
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
        if (((c15) obj) == null) {
            r25 r25Var = r25.X;
            this.j0 = (byte) 2;
        }
        return dj9.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0069, code lost:
    
        if (r0.G((defpackage.hn5) r11, r6, r7, r10) != r5) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:7:0x0015, B:17:0x0031, B:19:0x003b, B:23:0x004b, B:14:0x0026), top: B:30:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0069 -> B:8:0x0018). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object t(Object obj) {
        im1 im1Var;
        im1 im1Var2;
        ln5 ln5Var = (ln5) this.l0;
        byte b = this.j0;
        jm1 jm1Var = jm1.X;
        try {
            if (b == 0) {
                x32.R(obj);
                im1Var = (im1) this.k0;
                if (y12.k0(im1Var.H())) {
                }
            } else if (b == 1) {
                im1Var2 = (im1) this.k0;
                x32.R(obj);
                float fD0 = ((r02) ln5Var.d).D0(6.0f);
                float fD02 = ((r02) ln5Var.d).D0(1.0f);
                this.k0 = im1Var2;
                this.j0 = (byte) 2;
            } else {
                if (b != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                im1Var2 = (im1) this.k0;
                x32.R(obj);
                im1Var = im1Var2;
                if (y12.k0(im1Var.H())) {
                    ln5Var.j = null;
                    return dj9.a;
                }
                hg0 hg0Var = ln5Var.i;
                this.k0 = im1Var;
                this.j0 = (byte) 1;
                Object objN = hg0Var.n(this);
                if (objN == jm1Var) {
                    return jm1Var;
                }
                im1Var2 = im1Var;
                obj = objN;
                float fD03 = ((r02) ln5Var.d).D0(6.0f);
                float fD022 = ((r02) ln5Var.d).D0(1.0f);
                this.k0 = im1Var2;
                this.j0 = (byte) 2;
            }
        } catch (Throwable th) {
            ln5Var.j = null;
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
    
        if (defpackage.rr5.x0(r9, r2, r8) == r6) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object v(Object obj) {
        List list = (List) this.l0;
        g9 g9Var = (g9) this.k0;
        byte b = this.j0;
        ek1 ek1Var = null;
        byte b2 = 1;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            bn bnVar = new bn((Object) g9Var, (Object) list, ek1Var, (byte) 12);
            this.j0 = (byte) 1;
            if (rr5.x0(mw1Var, bnVar, this) != jm1Var) {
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
        px1 px1Var2 = w32.a;
        q83 q83Var = q55.a;
        qd6 qd6Var = new qd6(g9Var, list, ek1Var, b2);
        this.j0 = (byte) 2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:18|(1:20)(1:21)|22|41|23|29|(1:31)|32|(1:34)|(3:36|(0)|38)) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a1, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a2, code lost:
    
        android.util.Log.w("AuvalysPoster", "preview failed", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a9, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ab, code lost:
    
        r2.V.b();
        java.lang.System.gc();
        r3.setValue(java.lang.Boolean.TRUE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x003d, code lost:
    
        if (r0 == null) goto L11;
     */
    /* JADX WARN: Path cross not found for [B:11:0x003d, B:36:0x00dc], limit reached: 42 */
    /* JADX WARN: Path cross not found for [B:18:0x0060, B:11:0x003d], limit reached: 42 */
    /* JADX WARN: Path cross not found for [B:34:0x00d5, B:35:0x00da], limit reached: 42 */
    /* JADX WARN: Path cross not found for [B:35:0x00da, B:34:0x00d5], limit reached: 42 */
    /* JADX WARN: Path cross not found for [B:36:0x00dc, B:11:0x003d], limit reached: 42 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0049 A[PHI: r0 r8
      0x0049: PHI (r0v3 java.lang.Object) = (r0v26 java.lang.Object), (r0v29 java.lang.Object) binds: [B:12:0x0045, B:9:0x0025] A[DONT_GENERATE, DONT_INLINE]
      0x0049: PHI (r8v1 zf0) = (r8v2 zf0), (r8v3 zf0) binds: [B:12:0x0045, B:9:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005e -> B:11:0x003d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00ed -> B:11:0x003d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object w(Object obj) {
        zf0 zf0Var;
        Object objB;
        it6 it6Var = (it6) this.l0;
        e86 e86Var = it6Var.t;
        byte b = this.j0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            hg0 hg0Var = it6Var.Z;
            hg0Var.getClass();
            zf0Var = new zf0(hg0Var);
        } else if (b == 1) {
            zf0 zf0Var2 = (zf0) this.k0;
            x32.R(obj);
            zf0Var = zf0Var2;
            objB = obj;
            if (((Boolean) objB).booleanValue()) {
                return dj9.a;
            }
            zf0Var.c();
            if (((wr6) it6Var.d.getValue()) == wr6.h0) {
                fp6 fp6VarS = it6Var.s();
                ne7 ne7VarL = it6Var.L();
                float f = ((Boolean) e86Var.getValue()).booleanValue() ? 760.0f : 1080.0f;
                or6 or6Var = fp6VarS.a;
                float fMin = Math.min(1.0f, f / Math.max((int) or6Var.X, (int) or6Var.Y));
                long jUptimeMillis = SystemClock.uptimeMillis();
                Bitmap bitmapM = it6Var.V.m(fp6VarS, ne7VarL, fMin, false, ((Boolean) e86Var.getValue()).booleanValue());
                long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                it6Var.u.i(jUptimeMillis2);
                if (jUptimeMillis2 > 250) {
                    it6Var.a0++;
                }
                if (it6Var.a0 >= 3) {
                    e86Var.setValue(Boolean.TRUE);
                }
                if (bitmapM != null) {
                    px1 px1Var = w32.a;
                    q83 q83Var = q55.a;
                    is6 is6Var = new is6(it6Var, bitmapM, null);
                    this.k0 = zf0Var;
                    this.j0 = (byte) 2;
                    if (rr5.x0(q83Var, is6Var, this) != jm1Var) {
                    }
                    return jm1Var;
                }
            }
        } else {
            if (b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zf0 zf0Var3 = (zf0) this.k0;
            x32.R(obj);
            zf0Var = zf0Var3;
        }
        this.k0 = zf0Var;
        this.j0 = (byte) 1;
        objB = zf0Var.b(this);
        if (objB != jm1Var) {
            if (((Boolean) objB).booleanValue()) {
            }
        }
        return jm1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
    
        if (r8 == r6) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object y(Object obj) {
        aj5 aj5Var = (aj5) this.k0;
        byte b = this.j0;
        jm1 jm1Var = jm1.X;
        try {
            if (b == 0) {
                x32.R(obj);
                this.j0 = (byte) 1;
                obj = aj5Var.a(264600, this);
                if (obj != jm1Var) {
                }
                return jm1Var;
            }
            if (b != 1) {
                if (b == 2) {
                    x32.R(obj);
                    return (jb7) obj;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
            if (((Boolean) obj).booleanValue()) {
                short[] sArrCopyOf = Arrays.copyOf(aj5Var.a, 264600);
                s57 s57Var = s57.Z;
                bq bqVar = (bq) this.l0;
                this.j0 = (byte) 2;
                obj = s57Var.C(bqVar, sArrCopyOf, 44100, this);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return null;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Throwable {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((d7) o((ek1) obj2, (fw6) obj)).q(dj9Var);
            case 1:
                return ((d7) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 2:
                return ((d7) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                return ((d7) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 4:
                return ((d7) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 5:
                return ((d7) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 6:
                ((d7) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return jm1.X;
            case 7:
                return ((d7) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 8:
                return ((d7) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 9:
                return ((d7) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return ((d7) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.READING /* 11 */:
                return ((d7) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return ((d7) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 13:
                return ((d7) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 14:
                return ((d7) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 15:
                return ((d7) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 16:
                return ((d7) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 17:
                return ((d7) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 18:
                return ((d7) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 19:
                return ((d7) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 20:
                return ((d7) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 21:
                return ((d7) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 22:
                return ((d7) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 23:
                return ((d7) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((d7) o((ek1) obj2, (md9) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.l0;
        switch (b) {
            case 0:
                d7 d7Var = new d7(obj2, ek1Var, (byte) 0);
                d7Var.k0 = obj;
                return d7Var;
            case 1:
                return new d7(obj2, ek1Var, (byte) 1);
            case 2:
                return new d7((dj) this.k0, (yq3) obj2, ek1Var, (byte) 2);
            case 3:
                return new d7((p81) this.k0, (um) obj2, ek1Var, (byte) 3);
            case 4:
                return new d7(obj2, ek1Var, (byte) 4);
            case 5:
                d7 d7Var2 = new d7(obj2, ek1Var, (byte) 5);
                d7Var2.k0 = obj;
                return d7Var2;
            case 6:
                return new d7((t14) this.k0, (qq1) obj2, ek1Var, (byte) 6);
            case 7:
                return new d7((xs1) this.k0, (ci5) obj2, ek1Var, (byte) 7);
            case 8:
                return new d7(obj2, ek1Var, (byte) 8);
            case 9:
                return new d7((Bitmap) this.k0, (uw3) obj2, ek1Var, (byte) 9);
            case DictionaryEntry.BASE_FORM /* 10 */:
                d7 d7Var3 = new d7(obj2, ek1Var, (byte) 10);
                d7Var3.k0 = obj;
                return d7Var3;
            case DictionaryEntry.READING /* 11 */:
                return new d7((zq5) this.k0, (zq5) obj2, ek1Var, (byte) 11);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new d7((k35) this.k0, (fc5) obj2, ek1Var, (byte) 12);
            case 13:
                return new d7((t14) this.k0, (v65) obj2, ek1Var, (byte) 13);
            case 14:
                d7 d7Var4 = new d7(obj2, ek1Var, (byte) 14);
                d7Var4.k0 = obj;
                return d7Var4;
            case 15:
                return new d7((g9) this.k0, (List) obj2, ek1Var, (byte) 15);
            case 16:
                return new d7(obj2, ek1Var, (byte) 16);
            case 17:
                return new d7((aj5) this.k0, (bq) obj2, ek1Var, (byte) 17);
            case 18:
                return new d7((Context) obj2, (wc5) this.k0, ek1Var);
            case 19:
                return new d7(obj2, ek1Var, (byte) 19);
            case 20:
                d7 d7Var5 = new d7(obj2, ek1Var, (byte) 20);
                d7Var5.k0 = obj;
                return d7Var5;
            case 21:
                return new d7((t14) this.k0, (ev6) obj2, ek1Var, (byte) 21);
            case 22:
                d7 d7Var6 = new d7(obj2, ek1Var, (byte) 22);
                d7Var6.k0 = obj;
                return d7Var6;
            case 23:
                return new d7((o09) this.k0, (m24) obj2, ek1Var, (byte) 23);
            default:
                d7 d7Var7 = new d7(obj2, ek1Var, (byte) 24);
                d7Var7.k0 = obj;
                return d7Var7;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x0182, code lost:
    
        if (r1.i("later", true, r19) == r0) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x01dc, code lost:
    
        if (r2 == r1) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0064, code lost:
    
        if (r2 == r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x032e, code lost:
    
        if (r0 == r1) goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0375, code lost:
    
        if (r0 == r1) goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x03e6, code lost:
    
        if (defpackage.s38.z0(500, r19) != r0) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x04c0, code lost:
    
        if (r0 == r6) goto L323;
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x0575, code lost:
    
        if (r4.c(r6, r19) != r13) goto L378;
     */
    /* JADX WARN: Code restructure failed: missing block: B:399:0x05e0, code lost:
    
        if (r2.g(r19, r0) == r13) goto L403;
     */
    /* JADX WARN: Code restructure failed: missing block: B:402:0x05ff, code lost:
    
        if (defpackage.um.b(r2, r1, r0, null, null, r19, 12) == r13) goto L403;
     */
    /* JADX WARN: Code restructure failed: missing block: B:404:0x0602, code lost:
    
        return r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:445:0x06bd, code lost:
    
        if (r8.B(r9, r0, null, r19) == r12) goto L454;
     */
    /* JADX WARN: Code restructure failed: missing block: B:453:0x06f2, code lost:
    
        if (r3.a(r19) == r12) goto L454;
     */
    /* JADX WARN: Code restructure failed: missing block: B:473:0x073e, code lost:
    
        if (r3.b(r0, r19) == r2) goto L474;
     */
    /* JADX WARN: Code restructure failed: missing block: B:507:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00e6, code lost:
    
        if (r2 == r1) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0123, code lost:
    
        if (defpackage.sg0.u(r1, r2, r19) == r0) goto L80;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x03db A[Catch: all -> 0x0399, TryCatch #10 {all -> 0x0399, blocks: (B:251:0x0395, B:276:0x03ea, B:269:0x03d2, B:272:0x03db, B:256:0x039f, B:257:0x03a3, B:258:0x03ab, B:265:0x03c2, B:267:0x03cb), top: B:488:0x038b }] */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0566 A[Catch: all -> 0x050a, Exception -> 0x050d, CancellationException -> 0x0510, PHI: r6 r8
      0x0566: PHI (r6v3 java.lang.Object) = (r6v2 java.lang.Object), (r6v7 java.lang.Object) binds: [B:370:0x0563, B:356:0x051f] A[DONT_GENERATE, DONT_INLINE]
      0x0566: PHI (r8v13 iv) = (r8v12 iv), (r8v17 iv) binds: [B:370:0x0563, B:356:0x051f] A[DONT_GENERATE, DONT_INLINE], TryCatch #14 {CancellationException -> 0x0510, Exception -> 0x050d, blocks: (B:345:0x0505, B:355:0x051c, B:372:0x0566, B:374:0x056a, B:375:0x056d, B:358:0x0527, B:369:0x055b, B:359:0x052b, B:365:0x0546, B:362:0x0534), top: B:483:0x04fb, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:374:0x056a A[Catch: all -> 0x050a, Exception -> 0x050d, CancellationException -> 0x0510, TryCatch #14 {CancellationException -> 0x0510, Exception -> 0x050d, blocks: (B:345:0x0505, B:355:0x051c, B:372:0x0566, B:374:0x056a, B:375:0x056d, B:358:0x0527, B:369:0x055b, B:359:0x052b, B:365:0x0546, B:362:0x0534), top: B:483:0x04fb, outer: #4 }] */
    /* JADX WARN: Type inference failed for: r11v0, types: [ek1] */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:273:0x03e6 -> B:276:0x03ea). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        Exception exc;
        Object objX0;
        Object objX02;
        iv ivVar;
        Object objB;
        iv ivVar2;
        Object tg7Var;
        Object tg7Var2;
        Object tg7Var3;
        Object objX03;
        Object objX04;
        Object objB2;
        Bitmap bitmapB0;
        Object objX05;
        Bitmap bitmap;
        my3 my3Var;
        my3 my3Var2;
        Object objB3;
        ti3 ti3Var;
        Object objX06;
        md9 md9Var;
        Object objB4;
        Object objD;
        byte b = 0;
        byte b2 = 2;
        hn1 hn1Var = null;
        switch (this.i0) {
            case 0:
                Context context = (Context) this.l0;
                fw6 fw6Var = (fw6) this.k0;
                jm1 jm1Var = jm1.X;
                byte b3 = this.j0;
                if (b3 == 0) {
                    x32.R(obj);
                    b8 b8Var = b8.a;
                    this.k0 = fw6Var;
                    this.j0 = (byte) 1;
                    if (b8Var.c(context, this) != jm1Var) {
                    }
                    return jm1Var;
                }
                if (b3 != 1) {
                    if (b3 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    fw6Var.setValue(Boolean.TRUE);
                    return dj9.a;
                }
                x32.R(obj);
                fb8 fb8Var = fb8.a;
                this.k0 = fw6Var;
                this.j0 = (byte) 2;
                break;
            case 1:
                md mdVar = (md) this.l0;
                e86 e86Var = mdVar.g;
                jm1 jm1Var2 = jm1.X;
                byte b4 = this.j0;
                try {
                    try {
                    } finally {
                        e86Var.setValue(Boolean.FALSE);
                    }
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    Log.w("Auvalys", "album " + mdVar.c + " failed", e2);
                    boolean z = e2 instanceof v4a;
                    exc = e2;
                    if (z) {
                        int i = ((v4a) e2).X;
                        exc = e2;
                        if (i == 404) {
                            this.k0 = (v4a) e2;
                            this.j0 = (byte) 3;
                            exc = e2;
                            break;
                        }
                    }
                }
                if (b4 == 0) {
                    x32.R(obj);
                    px1 px1Var = w32.a;
                    mw1 mw1Var = mw1.Z;
                    fd fdVar = new fd(mdVar, , b2);
                    this.j0 = (byte) 1;
                    objX0 = rr5.x0(mw1Var, fdVar, this);
                    if (objX0 == jm1Var2) {
                    }
                    return jm1Var2;
                }
                if (b4 != 1) {
                    if (b4 == 2) {
                        x32.R(obj);
                        return dj9.a;
                    }
                    if (b4 != 3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    v4a v4aVar = (v4a) this.k0;
                    x32.R(obj);
                    exc = v4aVar;
                    mdVar.f.setValue(exc);
                    return dj9.a;
                }
                x32.R(obj);
                objX0 = obj;
                gc gcVar = (gc) objX0;
                mdVar.e.setValue(gcVar);
                n69 n69Var = n69.t0;
                bq bqVar = mdVar.b;
                this.k0 = null;
                this.j0 = (byte) 2;
                break;
            case 2:
                jm1 jm1Var3 = jm1.X;
                byte b5 = this.j0;
                if (b5 == 0) {
                    x32.R(obj);
                    a6 a6Var = new a6((byte) 29);
                    this.j0 = (byte) 1;
                    zl1 zl1Var = this.Y;
                    zl1Var.getClass();
                    if (a52.H(zl1Var).o0(this, new g53(a6Var, (byte) 1)) != jm1Var3) {
                    }
                    return jm1Var3;
                }
                if (b5 != 1) {
                    if (b5 == 2) {
                        throw wl1.d(obj);
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                xq5 xq5VarI = ((dj) this.k0).i();
                if (xq5VarI == null) {
                    return dj9.a;
                }
                bj bjVar = new bj((yq3) this.l0, b);
                this.j0 = (byte) 2;
                f28.n((f28) xq5VarI, bjVar, this);
                return jm1Var3;
            case 3:
                dj9 dj9Var = dj9.a;
                p81 p81Var = (p81) this.k0;
                jm1 jm1Var4 = jm1.X;
                byte b6 = this.j0;
                if (b6 == 0) {
                    x32.R(obj);
                    if (p81Var != null) {
                        float fD = p81.d(((p81) ((um) this.l0).e()).a);
                        um umVar = (um) this.l0;
                        if (fD != 0.0f) {
                            p81 p81Var2 = (p81) this.k0;
                            zg9 zg9VarH0 = rw.h0(700, 0, ec2.a, 2);
                            this.j0 = (byte) 2;
                            break;
                        } else {
                            this.j0 = (byte) 1;
                            break;
                        }
                    }
                } else {
                    if (b6 != 1 && b6 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9Var;
            case 4:
                uv uvVar = (uv) this.l0;
                e86 e86Var2 = uvVar.e;
                e86 e86Var3 = uvVar.g;
                jm1 jm1Var5 = jm1.X;
                byte b7 = this.j0;
                try {
                    try {
                    } finally {
                        e86Var3.setValue(Boolean.FALSE);
                    }
                } catch (CancellationException e3) {
                    throw e3;
                } catch (Exception e4) {
                    Log.w("Auvalys", "artist " + uvVar.c + " failed", e4);
                    uvVar.f.setValue(e4);
                }
                if (b7 == 0) {
                    x32.R(obj);
                    px1 px1Var2 = w32.a;
                    mw1 mw1Var2 = mw1.Z;
                    j9 j9Var = new j9(uvVar, , b2);
                    this.j0 = (byte) 1;
                    objX02 = rr5.x0(mw1Var2, j9Var, this);
                    if (objX02 == jm1Var5) {
                    }
                    return jm1Var5;
                }
                if (b7 == 1) {
                    x32.R(obj);
                    objX02 = obj;
                } else {
                    if (b7 == 2) {
                        ivVar = (iv) this.k0;
                        x32.R(obj);
                        this.k0 = ivVar;
                        this.j0 = (byte) 3;
                        objB = uvVar.b(ivVar, this);
                        if (objB == jm1Var5) {
                            ivVar2 = (iv) objB;
                            if (ivVar2 != ivVar) {
                            }
                            this.k0 = null;
                            this.j0 = (byte) 4;
                        }
                        return jm1Var5;
                    }
                    if (b7 == 3) {
                        iv ivVar3 = (iv) this.k0;
                        x32.R(obj);
                        ivVar = ivVar3;
                        objB = obj;
                        ivVar2 = (iv) objB;
                        if (ivVar2 != ivVar) {
                            e86Var2.setValue(ivVar2);
                        }
                        this.k0 = null;
                        this.j0 = (byte) 4;
                        break;
                    } else {
                        if (b7 == 4) {
                            x32.R(obj);
                            return dj9.a;
                        }
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                }
                lu luVar = (lu) objX02;
                iv ivVarW = y76.W(luVar);
                e86Var2.setValue(ivVarW);
                this.k0 = ivVarW;
                this.j0 = (byte) 2;
                if (uvVar.f(luVar, this) == jm1Var5) {
                    return jm1Var5;
                }
                ivVar = ivVarW;
                this.k0 = ivVar;
                this.j0 = (byte) 3;
                objB = uvVar.b(ivVar, this);
                if (objB == jm1Var5) {
                }
                return jm1Var5;
            case 5:
                a30 a30Var = (a30) this.l0;
                e86 e86Var4 = a30Var.d;
                e86 e86Var5 = a30Var.e;
                w20 w20Var = a30Var.b;
                im1 im1Var = (im1) this.k0;
                jm1 jm1Var6 = jm1.X;
                byte b8 = this.j0;
                try {
                    try {
                    } catch (Throwable th) {
                        tg7Var2 = new tg7(th);
                    }
                } catch (Throwable th2) {
                    tg7Var = new tg7(th2);
                }
                if (b8 == 0) {
                    x32.R(obj);
                    this.k0 = im1Var;
                    this.j0 = (byte) 1;
                    px1 px1Var3 = w32.a;
                    objX04 = rr5.x0(mw1.Z, new c7(w20Var, , (byte) 5), this);
                    if (objX04 == jm1Var6) {
                        return jm1Var6;
                    }
                } else {
                    if (b8 != 1) {
                        if (b8 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objX03 = obj;
                        tg7Var = (t20) objX03;
                        t20 t20Var = (t20) (tg7Var instanceof tg7 ? 0 : tg7Var);
                        if (t20Var != null && t20Var.a.size() > 0) {
                            e86Var5.setValue(t20Var);
                        }
                        return dj9.a;
                    }
                    x32.R(obj);
                    objX04 = obj;
                }
                tg7Var2 = (t20) objX04;
                boolean z2 = tg7Var2 instanceof tg7;
                Object obj2 = tg7Var2;
                if (z2) {
                    obj2 = null;
                }
                t20 t20Var2 = (t20) obj2;
                if (t20Var2 != null && t20Var2.a.size() > 0) {
                    e86Var5.setValue(t20Var2);
                    e86Var4.setValue(to3.h0);
                    if (!w20Var.a() || System.currentTimeMillis() - w20Var.c.lastModified() >= 86400000) {
                        try {
                            Object systemService = a30Var.a.getSystemService("connectivity");
                            systemService.getClass();
                            tg7Var3 = Boolean.valueOf(((ConnectivityManager) systemService).isActiveNetworkMetered());
                        } catch (Throwable th3) {
                            tg7Var3 = new tg7(th3);
                        }
                        Boolean bool = Boolean.TRUE;
                        boolean z3 = tg7Var3 instanceof tg7;
                        Object obj3 = tg7Var3;
                        if (z3) {
                            obj3 = bool;
                        }
                        if (!((Boolean) obj3).booleanValue()) {
                            w10 w10Var = new w10((byte) 13);
                            this.k0 = null;
                            this.j0 = (byte) 2;
                            px1 px1Var4 = w32.a;
                            objX03 = rr5.x0(mw1.Z, new v20(w20Var, w10Var, null), this);
                            break;
                        }
                    }
                } else {
                    e86Var4.setValue(to3.X);
                }
                return dj9.a;
            case 6:
                qq1 qq1Var = (qq1) this.l0;
                jm1 jm1Var7 = jm1.X;
                byte b9 = this.j0;
                try {
                    if (b9 == 0) {
                        x32.R(obj);
                        t14 t14Var = (t14) this.k0;
                        if (t14Var != null) {
                            this.j0 = (byte) 1;
                            if (y12.L(t14Var, this) == jm1Var7) {
                            }
                            return jm1Var7;
                        }
                    } else if (b9 == 1) {
                        x32.R(obj);
                    } else {
                        if (b9 == 2) {
                            x32.R(obj);
                            throw new id1();
                        }
                        if (b9 != 3) {
                            if (b9 != 4) {
                                qi0.p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            x32.R(obj);
                            qq1Var.c.i(1.0f);
                            this.j0 = (byte) 3;
                            if (s38.z0(500L, this) == jm1Var7) {
                                qq1Var.c.i(0.0f);
                                this.j0 = (byte) 4;
                                break;
                            }
                            return jm1Var7;
                        }
                        x32.R(obj);
                        qq1Var.c.i(0.0f);
                        this.j0 = (byte) 4;
                    }
                    qq1Var.c.i(1.0f);
                    if (!qq1Var.a) {
                        this.j0 = (byte) 2;
                        s38.q0(this);
                        return jm1Var7;
                    }
                    this.j0 = (byte) 3;
                    if (s38.z0(500L, this) == jm1Var7) {
                    }
                    return jm1Var7;
                } catch (Throwable th4) {
                    qq1Var.c.i(0.0f);
                    throw th4;
                }
            case 7:
                ci5 ci5Var = (ci5) this.l0;
                xs1 xs1Var = (xs1) this.k0;
                jm1 jm1Var8 = jm1.X;
                byte b10 = this.j0;
                ek1 ek1Var = null;
                if (b10 != 0) {
                    if (b10 != 1) {
                        if (b10 == 2) {
                            x32.R(obj);
                        } else if (b10 != 3) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    x32.R(obj);
                    return obj;
                }
                x32.R(obj);
                lj8 lj8VarB = xs1Var.k0.b();
                if (lj8VarB instanceof sr1) {
                    v13 v13Var = ci5Var.a;
                    zl1 zl1Var2 = ci5Var.d;
                    this.j0 = (byte) 1;
                    objB2 = xs1Var.b().b(new f10((Object) xs1Var, (Object) zl1Var2, (Object) v13Var, ek1Var, (byte) 3), this);
                    break;
                } else {
                    if (!(lj8VarB instanceof r67) && !(lj8VarB instanceof ui9)) {
                        if (lj8VarB instanceof up2) {
                            throw ((up2) lj8VarB).b;
                        }
                        if (lj8VarB instanceof rv5) {
                            qi0.p("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                            return null;
                        }
                        k91.d();
                        return null;
                    }
                    if (lj8VarB != ci5Var.c) {
                        throw ((r67) lj8VarB).b;
                    }
                    this.j0 = (byte) 2;
                    if (xs1Var.e(this) != jm1Var8) {
                    }
                }
                return jm1Var8;
                v13 v13Var2 = ci5Var.a;
                zl1 zl1Var3 = ci5Var.d;
                this.j0 = (byte) 3;
                objB2 = xs1Var.b().b(new f10((Object) xs1Var, (Object) zl1Var3, (Object) v13Var2, ek1Var, (byte) 3), this);
                break;
            case 8:
                jm1 jm1Var9 = jm1.X;
                byte b11 = this.j0;
                try {
                } catch (CancellationException e5) {
                    throw e5;
                } catch (Exception unused) {
                }
                if (b11 == 0) {
                    x32.R(obj);
                    Context context2 = sw3.a;
                    if (context2 == null) {
                        tt3.N0("app");
                        throw null;
                    }
                    vk3 vk3Var = new vk3(context2);
                    vk3Var.c = (Uri) this.l0;
                    vk3Var.c(128);
                    bl3.a(vk3Var);
                    yk3 yk3VarA = vk3Var.a();
                    Context context3 = sw3.a;
                    if (context3 == null) {
                        tt3.N0("app");
                        throw null;
                    }
                    p77 p77VarA = y58.a(context3);
                    this.k0 = null;
                    this.j0 = (byte) 1;
                    objB3 = p77VarA.b(yk3VarA, this);
                    if (objB3 == jm1Var9) {
                        return jm1Var9;
                    }
                } else {
                    if (b11 != 1) {
                        if (b11 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        bitmap = (Bitmap) this.k0;
                        x32.R(obj);
                        objX05 = obj;
                        hn1Var = (hn1) objX05;
                        bitmapB0 = bitmap;
                        sw3.i.j = bitmapB0;
                        sw3.J = hn1Var;
                        sw3.s(false);
                        if (sw3.g.b == ly3.i0) {
                            sw3.p();
                        }
                        my3Var = sw3.k;
                        if (my3Var != null) {
                            my3Var.invalidate();
                        }
                        my3Var2 = sw3.m;
                        if (my3Var2 != null) {
                            my3Var2.invalidate();
                        }
                        return dj9.a;
                    }
                    x32.R(obj);
                    objB3 = obj;
                }
                lr8 lr8Var = objB3 instanceof lr8 ? (lr8) objB3 : null;
                bitmapB0 = (lr8Var == null || (ti3Var = lr8Var.a) == null) ? null : q42.b0(ti3Var);
                if (bitmapB0 != null) {
                    px1 px1Var5 = w32.a;
                    cn1 cn1Var = new cn1(bitmapB0, , b2);
                    this.k0 = bitmapB0;
                    this.j0 = (byte) 2;
                    objX05 = rr5.x0(px1Var5, cn1Var, this);
                    if (objX05 != jm1Var9) {
                        bitmap = bitmapB0;
                        hn1Var = (hn1) objX05;
                        bitmapB0 = bitmap;
                    }
                    return jm1Var9;
                }
                sw3.i.j = bitmapB0;
                sw3.J = hn1Var;
                sw3.s(false);
                if (sw3.g.b == ly3.i0) {
                }
                my3Var = sw3.k;
                if (my3Var != null) {
                }
                my3Var2 = sw3.m;
                if (my3Var2 != null) {
                }
                return dj9.a;
            case 9:
                dj9 dj9Var2 = dj9.a;
                jm1 jm1Var10 = jm1.X;
                byte b12 = this.j0;
                if (b12 == 0) {
                    x32.R(obj);
                    this.j0 = (byte) 1;
                    if (s38.z0(90L, this) != jm1Var10) {
                    }
                    return jm1Var10;
                }
                if (b12 != 1) {
                    if (b12 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objX06 = obj;
                    fk4 fk4Var = (fk4) objX06;
                    if (fk4Var != null) {
                        Bitmap bitmap2 = fk4Var.b;
                        Bitmap bitmap3 = fk4Var.a;
                        tw3 tw3Var = sw3.i;
                        Bitmap bitmap4 = tw3Var.k;
                        if (bitmap3 != bitmap4 || bitmap2 != tw3Var.l) {
                            boolean z4 = bitmap4 == null;
                            tw3Var.m = bitmap4;
                            tw3Var.n = tw3Var.l;
                            tw3Var.k = bitmap3;
                            tw3Var.l = bitmap2;
                            sw3.c0 = SystemClock.uptimeMillis();
                            sw3.d0 = z4 ? 240L : 380L;
                            sw3.k0 = Boolean.valueOf(fk4Var.c);
                            sw3.i();
                            sw3.s(false);
                            my3 my3Var3 = sw3.k;
                            if (my3Var3 != null) {
                                my3Var3.invalidate();
                            }
                            my3 my3Var4 = sw3.m;
                            if (my3Var4 != null) {
                                my3Var4.invalidate();
                            }
                        }
                    }
                    return dj9Var2;
                }
                x32.R(obj);
                boolean zB = sw3.b();
                ew3 ew3Var = sw3.g;
                px1 px1Var6 = w32.a;
                lw3 lw3Var = new lw3((Bitmap) this.k0, (uw3) this.l0, ew3Var, zB, null, (byte) 0);
                this.j0 = (byte) 2;
                objX06 = rr5.x0(px1Var6, lw3Var, this);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                jm1 jm1Var11 = jm1.X;
                byte b13 = this.j0;
                if (b13 == 0) {
                    x32.R(obj);
                    v2a v2aVar = sd0.s;
                    if (v2aVar == null || !v2aVar.d()) {
                        v2aVar = null;
                    }
                    if (v2aVar == null) {
                        v2aVar = null;
                    }
                    if (v2aVar != null) {
                        this.k0 = null;
                        this.j0 = (byte) 1;
                        if (v2aVar.i("podcasts", true, this) == jm1Var11) {
                        }
                        return jm1Var11;
                    }
                } else {
                    if (b13 != 1) {
                        if (b13 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        ((zq5) this.l0).setValue(Boolean.FALSE);
                        return dj9.a;
                    }
                    x32.R(obj);
                }
                v2a v2aVar2 = sd0.s;
                if (v2aVar2 == null || !v2aVar2.d()) {
                    v2aVar2 = null;
                }
                if (v2aVar2 == null) {
                    v2aVar2 = null;
                }
                if (v2aVar2 != null) {
                    this.k0 = null;
                    this.j0 = (byte) 2;
                    break;
                }
                ((zq5) this.l0).setValue(Boolean.FALSE);
                return dj9.a;
            case DictionaryEntry.READING /* 11 */:
                jm1 jm1Var12 = jm1.X;
                byte b14 = this.j0;
                if (b14 == 0) {
                    x32.R(obj);
                    ln4 ln4Var = ln4.a;
                    this.j0 = (byte) 1;
                    if (ln4Var.a(12000L, this) != jm1Var12) {
                    }
                    return jm1Var12;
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
                zq5 zq5Var = (zq5) this.k0;
                zq5 zq5Var2 = (zq5) this.l0;
                this.j0 = (byte) 2;
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return s(obj);
            case 13:
                dj9 dj9Var3 = dj9.a;
                jm1 jm1Var13 = jm1.X;
                byte b15 = this.j0;
                if (b15 == 0) {
                    x32.R(obj);
                    t14 t14Var2 = (t14) this.k0;
                    if (t14Var2 != null) {
                        this.j0 = (byte) 1;
                        if (t14Var2.x0(this) != jm1Var13) {
                        }
                        return jm1Var13;
                    }
                } else {
                    if (b15 != 1) {
                        if (b15 == 2) {
                            x32.R(obj);
                            return dj9Var3;
                        }
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                v65 v65Var = (v65) this.l0;
                this.j0 = (byte) 2;
                if (v65Var.s0 <= 0 || (objX0 = rr5.x0(f32.Z, new j9(v65Var, , (byte) 27), this)) != jm1Var13) {
                    Object objX07 = dj9Var3;
                    break;
                }
                break;
            case 14:
                return t(obj);
            case 15:
                return v(obj);
            case 16:
                return w(obj);
            case 17:
                return y(obj);
            case 18:
                return A(obj);
            case 19:
                return B(obj);
            case 20:
                return E(obj);
            case 21:
                return F(obj);
            case 22:
                return H(obj);
            case 23:
                return I(obj);
            default:
                le2 le2Var = le2.X;
                jm1 jm1Var14 = jm1.X;
                byte b16 = this.j0;
                try {
                    if (b16 == 0) {
                        x32.R(obj);
                        md9Var = (md9) this.k0;
                        this.k0 = md9Var;
                        this.j0 = (byte) 1;
                        objB4 = md9Var.b(this);
                        if (objB4 != jm1Var14) {
                        }
                        return jm1Var14;
                    }
                    if (b16 != 1) {
                        if (b16 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objD = obj;
                        return (Set) objD;
                    }
                    md9Var = (md9) this.k0;
                    x32.R(obj);
                    objB4 = obj;
                    if (!((Boolean) objB4).booleanValue()) {
                        ld9 ld9Var = ld9.Y;
                        ub7 ub7Var = new ub7((ao) this.l0, , (byte) 26);
                        this.k0 = null;
                        this.j0 = (byte) 2;
                        objD = md9Var.d(ld9Var, ub7Var, this);
                        break;
                    }
                } catch (SQLException unused2) {
                }
                return le2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d7(Object obj, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d7(Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
        this.l0 = obj2;
    }
}
