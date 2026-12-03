package defpackage;

import android.os.Looper;
import android.os.MessageQueue;
import android.os.SystemClock;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.feature.downloads.DownloadService;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lv extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public byte j0;
    public /* synthetic */ Object k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lv(Object obj, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((lv) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                return ((lv) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 2:
                return ((lv) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                return ((lv) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 4:
                return ((lv) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 5:
                ((lv) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return jm1Var;
            case 6:
                return ((lv) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 7:
                return ((lv) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 8:
                return ((lv) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 9:
                ((lv) o((ek1) obj2, (ks2) obj)).q(dj9Var);
                return jm1Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                return ((lv) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.READING /* 11 */:
                return ((lv) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((lv) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = 2;
        switch (this.i0) {
            case 0:
                return new lv((uv) this.k0, ek1Var, (byte) 0);
            case 1:
                return new lv((ar0) this.k0, ek1Var, (byte) 1);
            case 2:
                return new lv((DownloadService) this.k0, ek1Var, b);
            case 3:
                return new lv((v53) this.k0, ek1Var, (byte) 3);
            case 4:
                return new lv((aj0) this.k0, ek1Var, (byte) 4);
            case 5:
                return new lv((m55) this.k0, ek1Var, (byte) 5);
            case 6:
                return new lv((ej6) this.k0, ek1Var, (byte) 6);
            case 7:
                return new lv((fn6) this.k0, ek1Var, (byte) 7);
            case 8:
                return new lv((a17) this.k0, ek1Var, (byte) 8);
            case 9:
                lv lvVar = new lv(b, ek1Var);
                lvVar.k0 = obj;
                return lvVar;
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new lv((cu8) this.k0, ek1Var, (byte) 10);
            case DictionaryEntry.READING /* 11 */:
                return new lv((ln9) this.k0, ek1Var, (byte) 11);
            default:
                return new lv((v2a) this.k0, ek1Var, (byte) 12);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x020e, code lost:
    
        if (r2.o() == r1) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x027b, code lost:
    
        if (defpackage.a52.H(r4).o0(r16, new defpackage.g53(r2, r7)) == r3) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0044, code lost:
    
        if (r2.b(r3, r4, true, r16) == r1) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x02dc, code lost:
    
        if (r1.q1(r4, r5, r16) != r3) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0317, code lost:
    
        if (r1 == r3) goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x03b5, code lost:
    
        if (defpackage.s38.A0(r2, r16) == r1) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x0402, code lost:
    
        if (r0 == r9) goto L251;
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0088, code lost:
    
        if (r2.a(r16) != r3) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0117, code lost:
    
        if (r2.u1(r16) == r1) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0120, code lost:
    
        if (r2.v1(r16) == r1) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x017b, code lost:
    
        if (defpackage.rr5.x0(r2, r7, r16) == r4) goto L98;
     */
    /* JADX WARN: Path cross not found for [B:143:0x0253, B:146:0x025c], limit reached: 275 */
    /* JADX WARN: Path cross not found for [B:146:0x025c, B:143:0x0253], limit reached: 275 */
    /* JADX WARN: Removed duplicated region for block: B:129:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0230 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:269:? A[LOOP:0: B:120:0x01d1->B:269:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:147:0x025e -> B:141:0x024f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:149:0x027b -> B:152:0x027f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x00ef -> B:57:0x00d2). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object objX0;
        Object objX02;
        hg0 hg0Var;
        long jUptimeMillis;
        long jC;
        Object objZ0;
        Long l;
        byte b = 12;
        byte b2 = 0;
        int i = 2;
        byte b3 = 1;
        ek1 ek1Var = null;
        switch (this.i0) {
            case 0:
                uv uvVar = (uv) this.k0;
                e86 e86Var = uvVar.e;
                jm1 jm1Var = jm1.X;
                byte b4 = this.j0;
                if (b4 == 0) {
                    x32.R(obj);
                    px1 px1Var = w32.a;
                    mw1 mw1Var = mw1.Z;
                    k0 k0Var = new k0(uvVar, ek1Var, b);
                    this.j0 = (byte) 1;
                    objX0 = rr5.x0(mw1Var, k0Var, this);
                    if (objX0 != jm1Var) {
                    }
                    return jm1Var;
                }
                if (b4 != 1) {
                    if (b4 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objX02 = obj;
                    iv ivVar = (iv) objX02;
                    if (ivVar != null && ((iv) e86Var.getValue()) == null) {
                        e86Var.setValue(ivVar);
                    }
                    return dj9.a;
                }
                x32.R(obj);
                objX0 = obj;
                String str = (String) objX0;
                if (str != null) {
                    px1 px1Var2 = w32.a;
                    kv kvVar = new kv(str, ek1Var, b2);
                    this.j0 = (byte) 2;
                    objX02 = rr5.x0(px1Var2, kvVar, this);
                    break;
                }
                return dj9.a;
            case 1:
                jm1 jm1Var2 = jm1.X;
                byte b5 = this.j0;
                if (b5 == 0) {
                    x32.R(obj);
                    ed1 ed1Var = ((ar0) this.k0).i;
                    this.j0 = (byte) 1;
                    if (ed1Var.g(this) != jm1Var2) {
                    }
                    return jm1Var2;
                }
                if (b5 != 1) {
                    if (b5 == 2) {
                        x32.R(obj);
                        return dj9.a;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                long j = ar0.k;
                this.j0 = (byte) 2;
                break;
            case 2:
                jm1 jm1Var3 = jm1.X;
                byte b6 = this.j0;
                if (b6 == 0) {
                    x32.R(obj);
                    this.j0 = (byte) 1;
                    if (s38.z0(1500L, this) != jm1Var3) {
                    }
                    return jm1Var3;
                }
                if (b6 != 1 && b6 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                do {
                    s52 s52Var = (s52) l62.m.getValue();
                    boolean z = !s52Var.a.isEmpty() || s52Var.b > 0;
                    DownloadService downloadService = (DownloadService) this.k0;
                    if (!z) {
                        int i2 = DownloadService.h0;
                        try {
                            downloadService.stopForeground(1);
                        } catch (Throwable unused) {
                        }
                        downloadService.Z = false;
                        downloadService.stopSelf();
                        return dj9.a;
                    }
                    int i3 = DownloadService.h0;
                    try {
                        new xw5(downloadService).a(4107, downloadService.a(s52Var));
                    } catch (Throwable unused2) {
                    }
                    this.j0 = (byte) 2;
                } while (s38.z0(1000L, this) != jm1Var3);
                return jm1Var3;
            case 3:
                dj9 dj9Var = dj9.a;
                v53 v53Var = (v53) this.k0;
                jm1 jm1Var4 = jm1.X;
                byte b7 = this.j0;
                if (b7 == 0) {
                    x32.R(obj);
                    cd9 cd9Var = v53Var.a;
                    if (cd9Var != null) {
                        this.j0 = (byte) 1;
                        cd9Var.D();
                        if (dj9Var != jm1Var4) {
                        }
                        return jm1Var4;
                    }
                } else {
                    if (b7 != 1) {
                        if (b7 == 2) {
                            x32.R(obj);
                            return dj9Var;
                        }
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                cd9 cd9Var2 = v53Var.b;
                if (cd9Var2 != null) {
                    this.j0 = (byte) 2;
                    cd9Var2.D();
                    break;
                }
                return dj9Var;
            case 4:
                aj0 aj0Var = (aj0) this.k0;
                jm1 jm1Var5 = jm1.X;
                byte b8 = this.j0;
                if (b8 == 0) {
                    x32.R(obj);
                    du6 du6Var = vw3.O;
                    Float f = new Float(0.0f);
                    this.j0 = (byte) 1;
                    if (aj0Var.q1(du6Var, f, this) != jm1Var5) {
                    }
                    return jm1Var5;
                }
                if (b8 == 1) {
                    x32.R(obj);
                } else if (b8 == 2) {
                    x32.R(obj);
                    du6 du6Var2 = vw3.P;
                    Float f2 = new Float(0.0f);
                    this.j0 = (byte) 3;
                    break;
                } else {
                    if (b8 == 3) {
                        x32.R(obj);
                        return dj9.a;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                du6 du6Var3 = vw3.Q;
                Float f3 = new Float(6.0f);
                this.j0 = (byte) 2;
                if (aj0Var.q1(du6Var3, f3, this) != jm1Var5) {
                    du6 du6Var22 = vw3.P;
                    Float f22 = new Float(0.0f);
                    this.j0 = (byte) 3;
                }
                return jm1Var5;
            case 5:
                m55 m55Var = (m55) this.k0;
                jm1 jm1Var6 = jm1.X;
                byte b9 = this.j0;
                if (b9 == 0) {
                    x32.R(obj);
                    hg0Var = m55Var.I0;
                    if (hg0Var != null) {
                    }
                    if (m55Var.D0 == null) {
                    }
                    return jm1Var6;
                }
                if (b9 == 1) {
                    x32.R(obj);
                    if (m55Var.D0 == null) {
                    }
                    return jm1Var6;
                }
                if (b9 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                ge6 ge6Var = m55Var.D0;
                if (ge6Var != null) {
                    ((ie6) ge6Var).d();
                }
                hg0Var = m55Var.I0;
                if (hg0Var != null) {
                    this.j0 = (byte) 1;
                    if (hg0Var.n(this) != jm1Var6) {
                    }
                    return jm1Var6;
                }
                if (m55Var.D0 == null) {
                    n15 n15Var = new n15((byte) 19);
                    this.j0 = (byte) 2;
                    zl1 zl1Var = this.Y;
                    zl1Var.getClass();
                    break;
                } else {
                    hg0Var = m55Var.I0;
                    if (hg0Var != null) {
                    }
                    if (m55Var.D0 == null) {
                    }
                }
                return jm1Var6;
            case 6:
                jm1 jm1Var7 = jm1.X;
                byte b10 = this.j0;
                if (b10 == 0) {
                    x32.R(obj);
                    m6 m6VarO = m52.O(new yi6(b2));
                    b7 b7Var = new b7(i, ek1Var, (byte) 23);
                    this.j0 = (byte) 1;
                    if (y12.V(m6VarO, b7Var, this) != jm1Var7) {
                    }
                    return jm1Var7;
                }
                if (b10 != 1) {
                    if (b10 != 2 && b10 != 3) {
                        if (b10 != 4) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        ((ej6) this.k0).e.setValue(Boolean.TRUE);
                        return dj9.a;
                    }
                    x32.R(obj);
                    while (true) {
                        jUptimeMillis = SystemClock.uptimeMillis() - u02.y0;
                        if (u02.z0 && jUptimeMillis >= 2000) {
                            this.j0 = (byte) 4;
                            dt0 dt0Var = new dt0(1, a52.N(this));
                            dt0Var.q();
                            MessageQueue messageQueueMyQueue = Looper.myQueue();
                            messageQueueMyQueue.getClass();
                            k25 k25Var = new k25(dt0Var, b3);
                            messageQueueMyQueue.addIdleHandler(k25Var);
                            dt0Var.s(new yf4(messageQueueMyQueue, k25Var, (byte) 21));
                            break;
                        } else {
                            jC = v62.C(2000 - jUptimeMillis, 100L, 2000L);
                            this.j0 = (byte) 3;
                            if (s38.z0(jC, this) != jm1Var7) {
                            }
                        }
                    }
                    return jm1Var7;
                }
                x32.R(obj);
                this.j0 = (byte) 2;
                if (s38.z0(2500L, this) != jm1Var7) {
                    while (true) {
                        jUptimeMillis = SystemClock.uptimeMillis() - u02.y0;
                        if (u02.z0) {
                            jC = v62.C(2000 - jUptimeMillis, 100L, 2000L);
                            this.j0 = (byte) 3;
                            if (s38.z0(jC, this) != jm1Var7) {
                            }
                        }
                    }
                }
                return jm1Var7;
            case 7:
                fn6 fn6Var = (fn6) this.k0;
                r98 r98Var = fn6Var.e;
                jm1 jm1Var8 = jm1.X;
                byte b11 = this.j0;
                try {
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    fn6Var.f.setValue(e2);
                }
                if (b11 == 0) {
                    x32.R(obj);
                    aj0 aj0Var2 = fn6Var.b.f;
                    String str2 = fn6Var.c;
                    this.j0 = (byte) 1;
                    objZ0 = aj0Var2.Z0(str2, this);
                    if (objZ0 == jm1Var8) {
                    }
                    return jm1Var8;
                }
                if (b11 != 1) {
                    if (b11 == 2) {
                        x32.R(obj);
                        return dj9.a;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                objZ0 = obj;
                zm6 zm6Var = (zm6) objZ0;
                fn6Var.d.setValue(zm6Var);
                r98Var.clear();
                n81.v0(r98Var, zm6Var.c);
                fn6Var.g = zm6Var.d;
                px1 px1Var3 = w32.a;
                mw1 mw1Var2 = mw1.Z;
                o50 o50Var = new o50(fn6Var, zm6Var, ek1Var, b);
                this.j0 = (byte) 2;
                break;
            case 8:
                jm1 jm1Var9 = jm1.X;
                byte b12 = this.j0;
                if (b12 == 0) {
                    x32.R(obj);
                    a17 a17Var = (a17) this.k0;
                    if (!a17Var.u0) {
                        this.j0 = (byte) 1;
                        break;
                    } else {
                        this.j0 = (byte) 2;
                        break;
                    }
                } else {
                    if (b12 != 1 && b12 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 9:
                ks2 ks2Var = (ks2) this.k0;
                jm1 jm1Var10 = jm1.X;
                byte b13 = this.j0;
                if (b13 != 0) {
                    if (b13 == 1) {
                        x32.R(obj);
                        this.k0 = ks2Var;
                        this.j0 = (byte) 2;
                        if (s38.z0(60000L, this) != jm1Var10) {
                            l = new Long(System.currentTimeMillis() / 60000);
                            this.k0 = ks2Var;
                            this.j0 = (byte) 1;
                            if (ks2Var.h(l, this) != jm1Var10) {
                                this.k0 = ks2Var;
                                this.j0 = (byte) 2;
                                if (s38.z0(60000L, this) != jm1Var10) {
                                }
                            }
                        }
                        return jm1Var10;
                    }
                    if (b13 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                }
                x32.R(obj);
                l = new Long(System.currentTimeMillis() / 60000);
                this.k0 = ks2Var;
                this.j0 = (byte) 1;
                if (ks2Var.h(l, this) != jm1Var10) {
                }
                return jm1Var10;
            case DictionaryEntry.BASE_FORM /* 10 */:
                cu8 cu8Var = (cu8) this.k0;
                jm1 jm1Var11 = jm1.X;
                byte b14 = this.j0;
                if (b14 == 0) {
                    x32.R(obj);
                    PointerInputEventHandler pointerInputEventHandler = cu8Var.v0;
                    this.j0 = (byte) 2;
                    if (pointerInputEventHandler.invoke(cu8Var, this) == jm1Var11) {
                        return jm1Var11;
                    }
                } else {
                    if (b14 != 1 && b14 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case DictionaryEntry.READING /* 11 */:
                dj9 dj9Var2 = dj9.a;
                ln9 ln9Var = (ln9) this.k0;
                jm1 jm1Var12 = jm1.X;
                byte b15 = this.j0;
                if (b15 == 0) {
                    x32.R(obj);
                    if (ln9Var.e()) {
                        ln9Var.i(fn9.a);
                        this.j0 = (byte) 1;
                        if (s38.z0(400L, this) != jm1Var12) {
                            this.j0 = (byte) 2;
                        }
                        return jm1Var12;
                    }
                    return dj9Var2;
                }
                if (b15 == 1) {
                    x32.R(obj);
                    this.j0 = (byte) 2;
                    break;
                } else {
                    if (b15 == 2) {
                        x32.R(obj);
                        return dj9Var2;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            default:
                jm1 jm1Var13 = jm1.X;
                byte b16 = this.j0;
                if (b16 == 0) {
                    x32.R(obj);
                    this.j0 = (byte) 1;
                    if (s38.z0(4000L, this) != jm1Var13) {
                    }
                    return jm1Var13;
                }
                if (b16 != 1) {
                    if (b16 == 2) {
                        x32.R(obj);
                        return dj9.a;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                g8 g8Var = g8.a;
                bq bqVar = ((v2a) this.k0).a;
                vu8 vu8Var = vu8.Z;
                this.j0 = (byte) 2;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lv(int i, ek1 ek1Var) {
        super(i, ek1Var);
        this.i0 = (byte) 9;
    }
}
