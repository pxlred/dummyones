package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.Toast;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cj extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public Object k0;
    public Object l0;
    public Object m0;
    public Object n0;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj(String str, Long l, xa7 xa7Var, boolean z, f13 f13Var, zq5 zq5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 21;
        this.k0 = str;
        this.l0 = l;
        this.m0 = xa7Var;
        this.j0 = z;
        this.n0 = f13Var;
        this.o0 = zq5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x018a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0147 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object s(Object obj) throws Throwable {
        t14 t14VarZ;
        sj8 sj8Var;
        cc6 cc6Var;
        cc6 cc6Var2;
        dp5 dp5Var;
        Throwable th;
        List listD;
        fc7 fc7Var;
        sj8 sj8Var2;
        cc6 cc6Var3;
        cc6 cc6VarB;
        fc7 fc7Var2;
        sj8 sj8Var3;
        cc6 cc6Var4;
        cc6 cc6VarB2;
        jm1 jm1Var = jm1.X;
        boolean z = this.j0;
        ek1 ek1Var = null;
        if (z) {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dp5Var = (dp5) this.l0;
            t14VarZ = (t14) this.k0;
            try {
                x32.R(obj);
                dp5Var.b();
                fc7Var2 = (fc7) this.m0;
                synchronized (fc7Var2.c) {
                    try {
                        if (fc7Var2.d == t14VarZ) {
                            fc7Var2.d = null;
                        }
                        if (fc7Var2.y() != null) {
                            pf1.a("called outside of runRecomposeAndApplyChanges");
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                sj8 sj8Var4 = fc7.z;
                ww6 ww6Var = ((fc7) this.m0).y;
                do {
                    sj8Var3 = fc7.z;
                    cc6Var4 = (cc6) sj8Var3.getValue();
                    cc6VarB2 = cc6Var4.b(ww6Var);
                    if (cc6Var4 == cc6VarB2) {
                        break;
                    }
                } while (!sj8Var3.l(cc6Var4, cc6VarB2));
                return dj9.a;
            } catch (Throwable th3) {
                th = th3;
                dp5Var.b();
                fc7Var = (fc7) this.m0;
                synchronized (fc7Var.c) {
                    try {
                        if (fc7Var.d == t14VarZ) {
                            fc7Var.d = null;
                        }
                        if (fc7Var.y() != null) {
                            pf1.a("called outside of runRecomposeAndApplyChanges");
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                sj8 sj8Var5 = fc7.z;
                ww6 ww6Var2 = ((fc7) this.m0).y;
                do {
                    sj8Var2 = fc7.z;
                    cc6Var3 = (cc6) sj8Var2.getValue();
                    cc6VarB = cc6Var3.b(ww6Var2);
                    if (cc6Var3 == cc6VarB) {
                        break;
                    }
                } while (!sj8Var2.l(cc6Var3, cc6VarB));
                throw th;
            }
        }
        x32.R(obj);
        t14VarZ = y12.Z(((im1) this.k0).H());
        fc7 fc7Var3 = (fc7) this.m0;
        sj8 sj8Var6 = fc7.z;
        synchronized (fc7Var3.c) {
            Throwable th5 = fc7Var3.e;
            if (th5 != null) {
                throw th5;
            }
            if (((cc7) fc7Var3.u.getValue()).compareTo(cc7.Y) <= 0) {
                throw new IllegalStateException("Recomposer shut down");
            }
            if (fc7Var3.d != null) {
                throw new IllegalStateException("Recomposer already running");
            }
            fc7Var3.d = t14VarZ;
            if (fc7Var3.y() != null) {
                pf1.a("called outside of runRecomposeAndApplyChanges");
            }
        }
        gk5 gk5Var = new gk5((fc7) this.m0, (byte) 10);
        g98.b(g98.a);
        synchronized (g98.c) {
            g98.h = i81.a1(gk5Var, g98.h);
        }
        dp5 dp5Var2 = new dp5(gk5Var, (byte) 5);
        ww6 ww6Var3 = ((fc7) this.m0).y;
        try {
            do {
                sj8Var = fc7.z;
                cc6Var = (cc6) sj8Var.getValue();
                tb6 tb6Var = cc6Var.Z;
                if (tb6Var.containsKey(ww6Var3)) {
                    cc6Var2 = cc6Var;
                } else if (cc6Var.isEmpty()) {
                    u02 u02Var = u02.k0;
                    cc6Var2 = new cc6(ww6Var3, ww6Var3, tb6Var.c(ww6Var3, new ek4(u02Var, u02Var)));
                } else {
                    Object obj2 = cc6Var.Y;
                    Object obj3 = tb6Var.get(obj2);
                    obj3.getClass();
                    cc6Var2 = new cc6(cc6Var.X, ww6Var3, tb6Var.c(obj2, new ek4(((ek4) obj3).a, ww6Var3)).c(ww6Var3, new ek4(obj2, u02.k0)));
                }
                if (cc6Var != cc6Var2) {
                }
                break;
            } while (!sj8Var.l(cc6Var, cc6Var2));
            break;
            fc7 fc7Var4 = (fc7) this.m0;
            synchronized (fc7Var4.c) {
                listD = fc7Var4.D();
            }
            int size = listD.size();
            for (int i = 0; i < size; i++) {
                for (Object obj4 : ((fg1) listD.get(i)).j0.Z) {
                    zb7 zb7Var = obj4 instanceof zb7 ? (zb7) obj4 : null;
                    if (zb7Var != null) {
                        zb7Var.b();
                    }
                }
            }
            ys5 ys5Var = new ys5(this.n0, this.o0, ek1Var, (byte) 20);
            this.k0 = t14VarZ;
            this.l0 = dp5Var2;
            this.j0 = true;
            if (r55.G(ys5Var, this) == jm1Var) {
                return jm1Var;
            }
            dp5Var = dp5Var2;
            dp5Var.b();
            fc7Var2 = (fc7) this.m0;
            synchronized (fc7Var2.c) {
            }
        } catch (Throwable th6) {
            dp5Var = dp5Var2;
            th = th6;
            dp5Var.b();
            fc7Var = (fc7) this.m0;
            synchronized (fc7Var.c) {
            }
        }
    }

    private final Object t(Object obj) {
        zq5 zq5Var = (zq5) this.l0;
        zq5 zq5Var2 = (zq5) this.o0;
        Context context = (Context) this.n0;
        boolean z = this.j0;
        ek1 ek1Var = null;
        if (!z) {
            x32.R(obj);
            zq5Var.setValue(new Float(0.9f));
            px1 px1Var = w32.a;
            ht6 ht6Var = new ht6((i1a) this.m0, context, zq5Var2, ek1Var, (byte) 14);
            this.j0 = true;
            obj = rr5.x0(px1Var, ht6Var, this);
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
        String str = (String) obj;
        zq5Var.setValue(null);
        if (tt3.o0(str, "")) {
            yd5.n(R.string.poster_se_empty, context);
        } else if (str == null) {
            yd5.n(R.string.poster_msg_save_failed, context);
        } else {
            ((x13) this.k0).d(str, Boolean.valueOf(((am8) zq5Var2.getValue()).e == null), ((am8) zq5Var2.getValue()).a());
        }
        return dj9.a;
    }

    private final Object v(Object obj) {
        boolean z = this.j0;
        dj9 dj9Var = dj9.a;
        if (z) {
            if (z) {
                x32.R(obj);
                return dj9Var;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj);
        ap8 ap8Var = (ap8) this.l0;
        String str = (String) this.m0;
        jz jzVar = (jz) this.n0;
        co8 co8Var = (co8) this.o0;
        kx2 kx2VarQ = ap8Var.d.Y.a().q();
        lx2 lx2Var = new lx2(str, jzVar.a, jzVar.b, jzVar.c, jzVar.f, jzVar.e, co8Var.d);
        this.k0 = null;
        this.j0 = true;
        Object objV = sd0.V(this, new jr2(kx2VarQ, lx2Var, (byte) 4), kx2VarQ.a, false, true);
        jm1 jm1Var = jm1.X;
        if (objV != jm1Var) {
            objV = dj9Var;
        }
        return objV == jm1Var ? jm1Var : dj9Var;
    }

    private final Object w(Object obj) {
        Object tg7Var;
        Context context = (Context) this.o0;
        boolean z = this.j0;
        try {
            if (!z) {
                x32.R(obj);
                bq bqVar = (bq) this.l0;
                String str = (String) this.m0;
                List list = (List) this.n0;
                js5 js5Var = js5.D0;
                this.k0 = null;
                this.j0 = true;
                obj = js5Var.N(bqVar, str, null, list, "temu", this);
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
            tg7Var = (String) obj;
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (!(tg7Var instanceof tg7)) {
            e86 e86Var = jb9.a;
            wl1.x(context, R.string.temu_saved_playlist, null);
        }
        if (ug7.a(tg7Var) != null) {
            e86 e86Var2 = jb9.a;
            String string = context.getString(R.string.social_err_later);
            string.getClass();
            jb9.b(string, Boolean.TRUE);
        }
        return dj9.a;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Throwable {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                ((cj) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return jm1.X;
            case 1:
                return ((cj) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 2:
                return ((cj) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                return ((cj) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 4:
                return ((cj) o((ek1) obj2, (List) obj)).q(dj9Var);
            case 5:
                return ((cj) o((ek1) obj2, (List) obj)).q(dj9Var);
            case 6:
                return ((cj) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 7:
                return ((cj) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 8:
                return ((cj) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 9:
                return ((cj) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return ((cj) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.READING /* 11 */:
                return ((cj) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return ((cj) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 13:
                return ((cj) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 14:
                return ((cj) o((ek1) obj2, (String) obj)).q(dj9Var);
            case 15:
                return ((cj) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 16:
                return ((cj) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 17:
                return ((cj) o((ek1) obj2, (fw6) obj)).q(dj9Var);
            case 18:
                return ((cj) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 19:
                return ((cj) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 20:
                return ((cj) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 21:
                ((cj) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return dj9Var;
            case 22:
                return ((cj) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 23:
                return ((cj) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 24:
                return ((cj) o((ek1) obj2, (fw6) obj)).q(dj9Var);
            case 25:
                return ((cj) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 26:
                return ((cj) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 27:
                return ((cj) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 28:
                return ((cj) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((cj) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.o0;
        switch (b) {
            case 0:
                cj cjVar = new cj(this.l0, this.m0, this.n0, obj2, ek1Var, (byte) 0);
                cjVar.k0 = obj;
                return cjVar;
            case 1:
                return new cj(this.k0, this.l0, this.m0, this.n0, obj2, ek1Var, (byte) 1);
            case 2:
                return new cj(this.k0, this.l0, this.m0, this.n0, obj2, ek1Var, (byte) 2);
            case 3:
                return new cj(this.k0, this.l0, this.m0, this.n0, obj2, ek1Var, (byte) 3);
            case 4:
                cj cjVar2 = new cj(obj2, ek1Var, (byte) 4);
                cjVar2.k0 = obj;
                return cjVar2;
            case 5:
                cj cjVar3 = new cj(obj2, ek1Var, (byte) 5);
                cjVar3.k0 = obj;
                return cjVar3;
            case 6:
                return new cj(this.k0, this.l0, this.m0, this.n0, obj2, ek1Var, (byte) 6);
            case 7:
                return new cj(this.k0, this.l0, this.m0, this.n0, obj2, ek1Var, (byte) 7);
            case 8:
                return new cj(this.k0, this.l0, this.m0, this.n0, obj2, ek1Var, (byte) 8);
            case 9:
                return new cj(this.k0, this.l0, this.m0, this.n0, obj2, ek1Var, (byte) 9);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new cj(this.k0, this.l0, this.m0, this.n0, obj2, ek1Var, (byte) 10);
            case DictionaryEntry.READING /* 11 */:
                return new cj(this.k0, this.l0, this.m0, this.n0, obj2, ek1Var, (byte) 11);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new cj(this.k0, this.l0, this.m0, this.n0, obj2, ek1Var, (byte) 12);
            case 13:
                return new cj(this.k0, this.l0, this.m0, this.n0, obj2, ek1Var, (byte) 13);
            case 14:
                cj cjVar4 = new cj(this.l0, this.m0, this.n0, obj2, ek1Var, (byte) 14);
                cjVar4.k0 = obj;
                return cjVar4;
            case 15:
                return new cj(this.l0, this.m0, this.n0, obj2, ek1Var, (byte) 15);
            case 16:
                cj cjVar5 = new cj((h13) this.m0, (Context) this.n0, (zq5) obj2, ek1Var, (byte) 16);
                cjVar5.k0 = obj;
                return cjVar5;
            case 17:
                cj cjVar6 = new cj((bq) this.n0, ek1Var, (String) obj2);
                cjVar6.k0 = obj;
                return cjVar6;
            case 18:
                cj cjVar7 = new cj(obj2, ek1Var, (byte) 18);
                cjVar7.k0 = obj;
                return cjVar7;
            case 19:
                cj cjVar8 = new cj((ArrayList) this.l0, (List) this.m0, this.j0, (Integer) this.n0, (j27) obj2, ek1Var);
                cjVar8.k0 = obj;
                return cjVar8;
            case 20:
                return new cj(this.k0, this.l0, this.m0, this.n0, obj2, ek1Var, (byte) 20);
            case 21:
                return new cj((String) this.k0, (Long) this.l0, (xa7) this.m0, this.j0, (f13) this.n0, (zq5) obj2, ek1Var);
            case 22:
                cj cjVar9 = new cj((fc7) this.m0, (ec7) this.n0, (ql5) obj2, ek1Var, (byte) 22);
                cjVar9.k0 = obj;
                return cjVar9;
            case 23:
                cj cjVar10 = new cj(this.l0, this.m0, this.n0, obj2, ek1Var, (byte) 23);
                cjVar10.k0 = obj;
                return cjVar10;
            case 24:
                cj cjVar11 = new cj((mb6) this.m0, (bq) this.n0, (pj8) obj2, ek1Var, (byte) 24);
                cjVar11.k0 = obj;
                return cjVar11;
            case 25:
                return new cj(this.k0, this.l0, this.m0, this.n0, obj2, ek1Var, (byte) 25);
            case 26:
                cj cjVar12 = new cj(this.l0, this.m0, this.n0, obj2, ek1Var, (byte) 26);
                cjVar12.k0 = obj;
                return cjVar12;
            case 27:
                cj cjVar13 = new cj(this.l0, this.m0, this.n0, obj2, ek1Var, (byte) 27);
                cjVar13.k0 = obj;
                return cjVar13;
            case 28:
                cj cjVar14 = new cj(this.l0, this.m0, this.n0, obj2, ek1Var, (byte) 28);
                cjVar14.k0 = obj;
                return cjVar14;
            default:
                return new cj(this.k0, this.l0, this.m0, this.n0, obj2, ek1Var, (byte) 29);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:158:0x02dc, B:160:0x02e0], limit reached: 535 */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0283 A[Catch: all -> 0x0265, CancellationException -> 0x0327, TRY_ENTER, TRY_LEAVE, TryCatch #12 {CancellationException -> 0x0327, all -> 0x0265, blocks: (B:136:0x0259, B:144:0x0283), top: B:499:0x0259 }] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x07aa  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x07d0  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x07d4  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0810  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x082e  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x0832  */
    /* JADX WARN: Type inference failed for: r10v0, types: [ek1] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15, types: [ek1, zl1] */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8, types: [ek1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:155:0x02d4 -> B:156:0x02d6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:394:0x07c9 -> B:396:0x07cc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:410:0x0827 -> B:412:0x082a). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        Collection arrayList;
        Iterator it;
        l52 l52Var;
        Collection arrayList2;
        Iterator it2;
        bq bqVar;
        Object objJ;
        Object objL;
        Object objG;
        Object tg7Var;
        zq5 zq5Var;
        Object objX0;
        zq5 zq5Var2;
        Object objX02;
        Object tg7Var2;
        Boolean bool;
        Object objF;
        ad7 ad7VarE;
        ad7 ad7Var;
        ad7 ad7Var2;
        ek1 ek1Var;
        Throwable th;
        Throwable th2;
        Object tg7Var3;
        Object tg7Var4;
        Object objB;
        Object tg7Var5;
        Object objX03;
        byte b = this.i0;
        byte b2 = 4;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        Object obj2 = this.o0;
        j67 j67Var = null;
        switch (b) {
            case 0:
                dj djVar = (dj) this.n0;
                zj zjVar = (zj) this.l0;
                boolean z = this.j0;
                try {
                    if (z) {
                        if (!z) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        throw new id1();
                    }
                    x32.R(obj);
                    im1 im1Var = (im1) this.k0;
                    nc4 nc4Var = oc4.a;
                    View view = zjVar.X;
                    nc4Var.getClass();
                    yq3 yq3Var = new yq3(view);
                    tc4 tc4Var = new tc4(zjVar.X, new k89((jc4) obj2), yq3Var);
                    if (lq8.a) {
                        rr5.Y(im1Var, null, null, new d7(djVar, yq3Var, , (byte) 2), 3);
                    }
                    h13 h13Var = (h13) this.m0;
                    if (h13Var != null) {
                        h13Var.b(tc4Var);
                    }
                    djVar.c = tc4Var;
                    this.j0 = true;
                    zjVar.a(tc4Var, this);
                    return jm1Var;
                } catch (Throwable th3) {
                    djVar.c = null;
                    throw th3;
                }
            case 1:
                boolean z2 = this.j0;
                if (z2) {
                    if (z2) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                nt8 nt8Var = (nt8) this.k0;
                cp0 cp0Var = (cp0) this.l0;
                sm3 sm3Var = (sm3) ((pj8) obj2).getValue();
                ev9 ev9Var = (ev9) this.m0;
                pj8 pj8Var = (pj8) this.n0;
                this.j0 = true;
                return y06.Y(nt8Var, cp0Var, sm3Var, ev9Var, pj8Var, this) == jm1Var ? jm1Var : dj9Var;
            case 2:
                rc4 rc4Var = (rc4) this.k0;
                boolean z3 = this.j0;
                try {
                    if (!z3) {
                        x32.R(obj);
                        m6 m6VarO = m52.O(new za0((zq5) this.l0, (byte) 18));
                        aw0 aw0Var = new aw0(rc4Var, (q69) this.m0, (b69) this.n0, (ol3) obj2, (byte) 1);
                        this.j0 = true;
                        if (m6VarO.a(aw0Var, this) == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (!z3) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                    return dj9Var;
                } finally {
                    l80.I(rc4Var);
                }
            case 3:
                boolean z4 = this.j0;
                if (z4) {
                    if (z4) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                bf0 bf0Var = (bf0) this.k0;
                h69 h69Var = (h69) this.l0;
                t12 t12Var = ((rc4) this.m0).a;
                c79 c79Var = ((d79) this.n0).a;
                this.j0 = true;
                int iN = ((gy5) obj2).n(q79.e(h69Var.b));
                Object objA = bf0Var.a(iN < c79Var.a.a.Y.length() ? c79Var.b(iN) : iN != 0 ? c79Var.b(iN - 1) : new qc7(0.0f, 0.0f, 1.0f, (int) (u49.a((b89) t12Var.c, (r02) t12Var.d, (zv2) t12Var.e) & 4294967295L)), this);
                if (objA != jm1Var) {
                    objA = dj9Var;
                }
                return objA == jm1Var ? jm1Var : dj9Var;
            case 4:
                List list = (List) this.k0;
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    arrayList = new ArrayList();
                    it = list.iterator();
                    l52Var = (l52) obj2;
                    if (it.hasNext()) {
                    }
                } else {
                    if (!z5) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = (Iterator) this.n0;
                    arrayList = (Collection) this.m0;
                    l52Var = (l52) this.l0;
                    x32.R(obj);
                    Object objD = obj;
                    m62 m62Var = (m62) objD;
                    if (m62Var != null) {
                        arrayList.add(m62Var);
                    }
                    if (it.hasNext()) {
                        String str = (String) it.next();
                        this.k0 = null;
                        this.l0 = l52Var;
                        this.m0 = arrayList;
                        this.n0 = it;
                        this.j0 = true;
                        objD = l52Var.d(str, this);
                        if (objD == jm1Var) {
                            return jm1Var;
                        }
                        m62 m62Var2 = (m62) objD;
                        if (m62Var2 != null) {
                        }
                        if (it.hasNext()) {
                            return (List) arrayList;
                        }
                    }
                }
            case 5:
                List list2 = (List) this.k0;
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    arrayList2 = new ArrayList();
                    it2 = list2.iterator();
                    bqVar = (bq) obj2;
                    if (it2.hasNext()) {
                    }
                } else {
                    if (!z6) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it2 = (Iterator) this.n0;
                    arrayList2 = (Collection) this.m0;
                    bqVar = (bq) this.l0;
                    x32.R(obj);
                    Object objD2 = obj;
                    m62 m62Var3 = (m62) objD2;
                    if (m62Var3 != null) {
                        arrayList2.add(m62Var3);
                    }
                    if (it2.hasNext()) {
                        String str2 = (String) it2.next();
                        l52 l52VarP = bqVar.a().p();
                        this.k0 = null;
                        this.l0 = bqVar;
                        this.m0 = arrayList2;
                        this.n0 = it2;
                        this.j0 = true;
                        objD2 = l52VarP.d(str2, this);
                        if (objD2 == jm1Var) {
                            return jm1Var;
                        }
                        m62 m62Var32 = (m62) objD2;
                        if (m62Var32 != null) {
                        }
                        if (it2.hasNext()) {
                            return (List) arrayList2;
                        }
                    }
                }
            case 6:
                boolean z7 = this.j0;
                if (z7) {
                    if (z7) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                js5 js5Var = js5.B0;
                bq bqVar2 = (bq) this.k0;
                nd6 nd6VarG = js5.G("artist", (String) this.l0, (String) this.m0, null, (String) this.n0);
                boolean z8 = !((Boolean) ((pj8) obj2).getValue()).booleanValue();
                this.j0 = true;
                return js5Var.Q(bqVar2, nd6VarG, z8, this) == jm1Var ? jm1Var : dj9Var;
            case 7:
                bq bqVar3 = (bq) this.l0;
                boolean z9 = this.j0;
                if (!z9) {
                    x32.R(obj);
                    this.j0 = true;
                    if (kz7.C(bqVar3, (oc9) this.n0, (zq5) obj2, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z9) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                Context context = (Context) this.k0;
                List listY = r55.Y((String) this.m0);
                context.getClass();
                bqVar3.getClass();
                l62 l62Var = l62.a;
                l62.g(context, bqVar3, listY);
                return dj9Var;
            case 8:
                String str3 = ((gp4) this.l0).a;
                boolean z10 = this.j0;
                if (!z10) {
                    x32.R(obj);
                    gs4 gs4Var = gs4.a;
                    bq bqVar4 = (bq) this.k0;
                    this.j0 = true;
                    objJ = gs4Var.j(bqVar4, str3, this);
                    if (objJ == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z10) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objJ = obj;
                }
                vr4 vr4Var = (vr4) objJ;
                ((mx0) this.m0).c.setValue(null);
                if (vr4Var instanceof tr4) {
                    zt5 zt5Var = (zt5) obj2;
                    fk7 fk7Var = ym4.a;
                    if (zt5Var == null) {
                        return dj9Var;
                    }
                    zt5Var.d(new kk7("live.room"));
                    return dj9Var;
                }
                if (vr4Var instanceof ur4) {
                    String str4 = ((ur4) vr4Var).a;
                    str4.getClass();
                    if (str4.equals("not_found") || str4.equals("room_ended")) {
                        sl4 sl4Var = sl4.a;
                        str3.getClass();
                        sj8 sj8Var = sl4.e;
                        sj8Var.n(null, kz7.t0((Set) sj8Var.getValue(), str3));
                        return dj9Var;
                    }
                }
                k02.H((Context) this.n0, vr4Var);
                return dj9Var;
            case 9:
                boolean z11 = this.j0;
                if (z11) {
                    if (z11) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                ei4 ei4Var = (ei4) this.k0;
                yb ybVar = new yb(this.l0, this.m0, this.n0, obj2, (ek1) null, (byte) 17);
                this.j0 = true;
                return k02.R(ei4Var, oh4.h0, ybVar, this) == jm1Var ? jm1Var : dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                boolean z12 = this.j0;
                if (!z12) {
                    x32.R(obj);
                    bq bqVar5 = (bq) this.k0;
                    Context context2 = (Context) this.l0;
                    zq5 zq5Var3 = (zq5) this.m0;
                    zq5 zq5Var4 = (zq5) this.n0;
                    this.j0 = true;
                    if (dt1.A(bqVar5, context2, zq5Var3, zq5Var4, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z12) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                ((zq5) obj2).setValue(Boolean.FALSE);
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                oc9 oc9Var = (oc9) this.l0;
                boolean z13 = this.j0;
                if (!z13) {
                    x32.R(obj);
                    v13 v13Var = (v13) this.k0;
                    this.j0 = true;
                    objL = v13Var.l(oc9Var, this);
                    if (objL == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z13) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objL = obj;
                }
                hd6 hd6Var = (hd6) objL;
                if (tt3.o0(hd6Var, fd6.a)) {
                    ((t98) this.m0).put(oc9Var.a, Boolean.TRUE);
                } else {
                    if (!(hd6Var instanceof gd6)) {
                        k91.d();
                        return null;
                    }
                    ((zq5) this.n0).setValue(((gd6) hd6Var).a);
                }
                ((zq5) obj2).setValue(null);
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                k67 k67Var = (k67) this.m0;
                boolean z14 = this.j0;
                if (!z14) {
                    x32.R(obj);
                    k35 k35Var = (k35) this.k0;
                    String str5 = ((fc5) this.l0).a;
                    str5.getClass();
                    ht0 ht0Var = k67Var.a;
                    ht0Var.getClass();
                    List list3 = zz4.a;
                    String strI = zz4.i(ht0Var.b);
                    String str6 = k67Var.a.a.X;
                    this.j0 = true;
                    if (k35Var.j(str5, strI, str6, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z14) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                Toast.makeText((Context) this.n0, R.string.lyrics_updated, 0).show();
                ((f13) obj2).a();
                return dj9Var;
            case 13:
                boolean z15 = this.j0;
                if (!z15) {
                    x32.R(obj);
                    k35 k35Var2 = (k35) this.k0;
                    fc5 fc5Var = (fc5) this.l0;
                    this.j0 = true;
                    objG = k35Var2.g(fc5Var, r25.Z, this);
                    if (objG == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z15) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objG = obj;
                }
                pz4 pz4Var = (pz4) objG;
                ((zq5) obj2).setValue(Boolean.FALSE);
                if (pz4Var == pz4.X || pz4Var == pz4.Y) {
                    ((f13) this.m0).a();
                    return dj9Var;
                }
                rr5.u0((Context) this.n0, pz4Var);
                return dj9Var;
            case 14:
                StringBuilder sb = (StringBuilder) this.m0;
                lu1 lu1Var = (lu1) this.l0;
                String str7 = (String) this.k0;
                boolean z16 = this.j0;
                if (z16) {
                    if (z16) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                if (tt3.o0(str7, "[DONE]")) {
                    return dj9Var;
                }
                try {
                    tg7Var = ((p34) lu1Var.j0).d(str7);
                } catch (Throwable th4) {
                    tg7Var = new tg7(th4);
                }
                boolean z17 = tg7Var instanceof tg7;
                Object obj3 = tg7Var;
                if (z17) {
                    obj3 = null;
                }
                x34 x34Var = obj3 instanceof x34 ? (x34) obj3 : null;
                if (x34Var == null) {
                    return dj9Var;
                }
                Object obj4 = x34Var.get("choices");
                w24 w24Var = obj4 instanceof w24 ? (w24) obj4 : null;
                h34 h34Var = w24Var != null ? (h34) i81.M0(0, w24Var) : null;
                x34 x34Var2 = h34Var instanceof x34 ? (x34) h34Var : null;
                h34 h34Var2 = x34Var2 != null ? (h34) x34Var2.get("delta") : null;
                x34 x34Var3 = h34Var2 instanceof x34 ? (x34) h34Var2 : null;
                h34 h34Var3 = x34Var3 != null ? (h34) x34Var3.get("content") : null;
                c44 c44Var = h34Var3 instanceof c44 ? (c44) h34Var3 : null;
                if (c44Var == null) {
                    return dj9Var;
                }
                cq3 cq3Var = i34.a;
                String strA = c44Var instanceof u34 ? null : c44Var.a();
                if (strA == null) {
                    return dj9Var;
                }
                sb.append(strA);
                v13 v13Var2 = (v13) this.n0;
                String string = sb.toString();
                lu1Var.getClass();
                ArrayList arrayListS = lu1.s(((List) obj2).size(), lu1.u(string));
                this.k0 = null;
                this.j0 = true;
                return v13Var2.l(arrayListS, this) == jm1Var ? jm1Var : dj9Var;
            case 15:
                xb8 xb8Var = (xb8) this.l0;
                boolean z18 = this.j0;
                if (!z18) {
                    x32.R(obj);
                    String str8 = xb8Var.a;
                    if (str8 == null || !zp8.N(str8, "local:", false)) {
                        zq5Var = (zq5) this.n0;
                        px1 px1Var = w32.a;
                        mw1 mw1Var = mw1.Z;
                        i53 i53Var = new i53((bq) this.m0, xb8Var, , (byte) 29);
                        this.k0 = zq5Var;
                        this.j0 = true;
                        objX0 = rr5.x0(mw1Var, i53Var, this);
                        if (objX0 == jm1Var) {
                            return jm1Var;
                        }
                    }
                    ((zq5) obj2).setValue(Boolean.TRUE);
                    return dj9Var;
                }
                if (!z18) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                zq5 zq5Var5 = (zq5) this.k0;
                x32.R(obj);
                zq5Var = zq5Var5;
                objX0 = obj;
                zq5Var.setValue((wb8) objX0);
                ((zq5) obj2).setValue(Boolean.TRUE);
                return dj9Var;
            case 16:
                boolean z19 = this.j0;
                if (!z19) {
                    x32.R(obj);
                    zq5 zq5Var6 = (zq5) obj2;
                    h13 h13Var2 = (h13) this.m0;
                    try {
                        px1 px1Var2 = w32.a;
                        mw1 mw1Var2 = mw1.Z;
                        qg5 qg5Var = new qg5(h13Var2, , b2);
                        this.k0 = null;
                        this.l0 = zq5Var6;
                        this.j0 = true;
                        objX02 = rr5.x0(mw1Var2, qg5Var, this);
                        if (objX02 == jm1Var) {
                            return jm1Var;
                        }
                        zq5Var2 = zq5Var6;
                    } catch (Throwable th5) {
                        th = th5;
                        zq5Var2 = zq5Var6;
                        tg7Var2 = new tg7(th);
                        Context context3 = (Context) this.n0;
                        if (ug7.a(tg7Var2) != null) {
                        }
                        zq5Var2.setValue((List) tg7Var2);
                        return dj9Var;
                    }
                } else {
                    if (!z19) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zq5Var2 = (zq5) this.l0;
                    try {
                        x32.R(obj);
                        objX02 = obj;
                    } catch (Throwable th6) {
                        th = th6;
                        tg7Var2 = new tg7(th);
                        Context context32 = (Context) this.n0;
                        if (ug7.a(tg7Var2) != null) {
                        }
                        zq5Var2.setValue((List) tg7Var2);
                        return dj9Var;
                    }
                }
                tg7Var2 = (List) objX02;
                Context context322 = (Context) this.n0;
                if (ug7.a(tg7Var2) != null) {
                    Handler handler = io5.a;
                    io5.a(context322, R.string.library_msg_load_failed, new Object[0], false);
                    tg7Var2 = ge2.X;
                }
                zq5Var2.setValue((List) tg7Var2);
                return dj9Var;
            case 17:
                fw6 fw6Var = (fw6) this.k0;
                boolean z20 = this.j0;
                if (!z20) {
                    x32.R(obj);
                    bool = Boolean.TRUE;
                    this.k0 = null;
                    this.l0 = fw6Var;
                    this.m0 = bool;
                    this.j0 = true;
                    objF = ((bq) this.n0).a().w().f((String) obj2, this);
                    if (objF == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z20) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Boolean bool2 = (Boolean) this.m0;
                    fw6 fw6Var2 = (fw6) this.l0;
                    x32.R(obj);
                    bool = bool2;
                    fw6Var = fw6Var2;
                    objF = obj;
                }
                fw6Var.setValue(new g76(bool, objF));
                return dj9Var;
            case 18:
                w30 w30Var = (w30) obj2;
                et etVar = (et) w30Var.f;
                im1 im1Var2 = (im1) this.k0;
                boolean z21 = this.j0;
                ?? r15 = 0;
                r15 = 0;
                r15 = 0;
                if (!z21) {
                    ad7VarE = yf9.e(obj);
                    ad7Var = new ad7();
                    ad7Var2 = new ad7();
                    ad7 ad7Var3 = ad7VarE;
                    th2 = r15;
                    if (r55.X(im1Var2)) {
                    }
                    th = th2;
                    th = th2;
                    w30Var.c(th);
                    if (th == null) {
                    }
                } else {
                    if (!z21) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ad7 ad7Var4 = (ad7) this.n0;
                    ad7Var = (ad7) this.m0;
                    ad7 ad7Var5 = (ad7) this.l0;
                    try {
                        x32.R(obj);
                        ad7Var2 = ad7Var4;
                        ad7VarE = ad7Var5;
                        ek1Var = null;
                    } catch (CancellationException unused) {
                        Log.d("CXCP", "PruningProcessingQueue: Scope cancelled");
                        th2 = r15;
                        th = th2;
                        th = th2;
                        w30Var.c(th);
                        if (th == null) {
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        Log.e("CXCP", "Encountered exception during processing", th);
                        th = r15;
                        w30Var.c(th);
                        if (th == null) {
                        }
                    }
                    if (etVar.isEmpty() && ad7Var2.X == null) {
                        Object objRemoveFirst = etVar.removeFirst();
                        ed1 ed1Var = new ed1();
                        ?? r152 = ek1Var;
                        qz1 qz1VarV = rr5.v(im1Var2, r152, new ys5(w30Var, objRemoveFirst, ed1Var, r152, (byte) 14), 3);
                        if (qz1VarV.isCancelled()) {
                            Log.i("CXCP", "Unable to process " + ad7VarE.X + " due to Job cancellation");
                            th2 = r152;
                            th = th2;
                            th = th2;
                            w30Var.c(th);
                            if (th == null) {
                                return th;
                            }
                            throw th;
                        }
                        ad7VarE.X = objRemoveFirst;
                        ad7Var.X = ed1Var;
                        ad7Var2.X = qz1VarV;
                        r15 = r152;
                    } else {
                        r15 = ek1Var;
                    }
                    ad7 ad7Var32 = ad7VarE;
                    th2 = r15;
                    if (r55.X(im1Var2)) {
                        try {
                            zl1 zl1Var = this.Y;
                            zl1Var.getClass();
                            xt7 xt7Var = new xt7(zl1Var);
                            ad7 ad7Var6 = ad7Var;
                            xt7Var.g(((hg0) w30Var.e).r(), new h71(w30Var, ad7Var32, ad7Var6, r15, (byte) 10));
                            pz1 pz1Var = (pz1) ad7Var2.X;
                            if (pz1Var != null) {
                                xt7Var.g(pz1Var.p(), new ht6(ad7Var32, ad7Var6, ad7Var2, ek1Var, (byte) 2));
                            }
                            this.k0 = im1Var2;
                            this.l0 = ad7Var32;
                            this.m0 = ad7Var6;
                            this.n0 = ad7Var2;
                            this.j0 = true;
                            if (xt7.d(xt7Var, this) == jm1Var) {
                                return jm1Var;
                            }
                            ad7VarE = ad7Var32;
                            ad7Var = ad7Var6;
                            if (etVar.isEmpty()) {
                            }
                            r15 = ek1Var;
                            ad7 ad7Var322 = ad7VarE;
                            th2 = r15;
                            if (r55.X(im1Var2)) {
                            }
                        } catch (CancellationException unused2) {
                            r15 = ek1Var;
                            Log.d("CXCP", "PruningProcessingQueue: Scope cancelled");
                            th2 = r15;
                            th = th2;
                            th = th2;
                            w30Var.c(th);
                            if (th == null) {
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            r15 = ek1Var;
                            Log.e("CXCP", "Encountered exception during processing", th);
                            th = r15;
                            w30Var.c(th);
                            if (th == null) {
                            }
                        }
                        ek1Var = r15;
                    }
                    th = th2;
                    th = th2;
                    w30Var.c(th);
                    if (th == null) {
                    }
                }
            case 19:
                x32.R(obj);
                ArrayList arrayList3 = (ArrayList) this.l0;
                List list4 = (List) this.m0;
                boolean z22 = this.j0;
                Integer num = (Integer) this.n0;
                try {
                    uk5 uk5Var = uk5.a;
                    x57 x57Var = y57.X;
                    tg7Var3 = uk5.d(arrayList3, list4, z22, num);
                } catch (Throwable th9) {
                    tg7Var3 = new tg7(th9);
                }
                if (tg7Var3 instanceof tg7) {
                    return null;
                }
                return tg7Var3;
            case 20:
                boolean z23 = this.j0;
                if (z23) {
                    if (z23) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                yk3 yk3Var = (yk3) this.k0;
                r77 r77Var = new r77(yk3Var, ((p77) this.l0).d.a, 0, yk3Var, (e68) this.m0, (u02) this.n0, ((ti3) obj2) != null);
                this.j0 = true;
                Object objH = r77Var.h(this);
                return objH == jm1Var ? jm1Var : objH;
            case 21:
                x32.R(obj);
                zq5 zq5Var7 = (zq5) obj2;
                String str9 = (String) zq5Var7.getValue();
                String str10 = (String) this.k0;
                if (!tt3.o0(str9, str10)) {
                    zq5Var7.setValue(str10);
                    Long l = (Long) this.l0;
                    if (l != null) {
                        xa7 xa7Var = (xa7) this.m0;
                        long jLongValue = l.longValue();
                        xa7Var.a();
                        rr5.Y(xa7Var.c, null, null, new se((Object) xa7Var, jLongValue, (ek1) null, (byte) 4), 3);
                    } else if (this.j0) {
                        ((f13) this.n0).a();
                    }
                }
                return dj9Var;
            case 22:
                return s(obj);
            case 23:
                boolean z24 = this.j0;
                try {
                } catch (Throwable th10) {
                    tg7Var4 = new tg7(th10);
                }
                if (!z24) {
                    x32.R(obj);
                    ig8 ig8Var = (ig8) this.l0;
                    String str11 = (String) this.m0;
                    String str12 = (String) this.n0;
                    String str13 = (String) obj2;
                    og8 og8Var = ig8Var.c;
                    String str14 = Build.VERSION.RELEASE;
                    if (str14 == null) {
                        str14 = "14";
                    }
                    this.k0 = null;
                    this.j0 = true;
                    objB = og8Var.b(str11, str12, str13, str14, this);
                    if (objB == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z24) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objB = obj;
                }
                tg7Var4 = (g76) objB;
                if (!(tg7Var4 instanceof tg7)) {
                    return tg7Var4;
                }
                return null;
            case 24:
                fw6 fw6Var3 = (fw6) this.k0;
                boolean z25 = this.j0;
                try {
                } catch (Throwable th11) {
                    tg7Var5 = new tg7(th11);
                }
                if (!z25) {
                    x32.R(obj);
                    mb6 mb6Var = (mb6) this.m0;
                    if (mb6Var != null) {
                        bq bqVar6 = (bq) this.n0;
                        pj8 pj8Var2 = (pj8) obj2;
                        long j = mb6Var.b;
                        long j2 = mb6Var.c;
                        boolean zBooleanValue = ((Boolean) pj8Var2.getValue()).booleanValue();
                        this.k0 = null;
                        this.l0 = fw6Var3;
                        this.j0 = true;
                        px1 px1Var3 = w32.a;
                        objX03 = rr5.x0(mw1.Z, new i67(bqVar6, j, j2, zBooleanValue, true, null), this);
                        if (objX03 == jm1Var) {
                            return jm1Var;
                        }
                    }
                    fw6Var3.setValue(j67Var);
                    return dj9Var;
                }
                if (!z25) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fw6Var3 = (fw6) this.l0;
                x32.R(obj);
                objX03 = obj;
                tg7Var5 = (j67) objX03;
                j67Var = (j67) (tg7Var5 instanceof tg7 ? 0 : tg7Var5);
                fw6Var3.setValue(j67Var);
                return dj9Var;
            case 25:
                return t(obj);
            case 26:
                return v(obj);
            case 27:
                boolean z26 = this.j0;
                if (z26) {
                    if (z26) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                im1 im1Var3 = (im1) this.k0;
                vn6 vn6Var = (vn6) this.l0;
                h82 h82Var = new h82(im1Var3, (q59) this.m0, (xq7) this.n0, (ev6) obj2, null);
                this.j0 = true;
                return n72.k(vn6Var, h82Var, this) == jm1Var ? jm1Var : dj9Var;
            case 28:
                return w(obj);
            default:
                boolean z27 = this.j0;
                try {
                    if (!z27) {
                        x32.R(obj);
                        n29 n29Var = n29.a;
                        bq bqVar7 = (bq) this.k0;
                        String str15 = (String) this.l0;
                        this.j0 = true;
                        if (n29Var.i(bqVar7, str15, this) == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (!z27) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                    rr5.Y((im1) this.m0, null, null, new cw4((wp7) obj2, , b2), 3);
                    return dj9Var;
                } catch (va8 e) {
                    e86 e86Var = jb9.a;
                    Context context4 = (Context) this.n0;
                    gb8 gb8Var = e.X;
                    gb8Var.getClass();
                    wl1.x(context4, (gb8Var == gb8.j0 || gb8Var == gb8.i0) ? R.string.temu_err_gone : gb8Var == gb8.k0 ? R.string.temu_err_full : gb8Var == gb8.l0 ? R.string.temu_err_too_many : ua8.b(gb8Var), null);
                    return dj9Var;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cj(Object obj, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.o0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cj(Object obj, Object obj2, Object obj3, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.m0 = obj;
        this.n0 = obj2;
        this.o0 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cj(Object obj, Object obj2, Object obj3, Object obj4, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.m0 = obj2;
        this.n0 = obj3;
        this.o0 = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cj(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
        this.l0 = obj2;
        this.m0 = obj3;
        this.n0 = obj4;
        this.o0 = obj5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj(bq bqVar, ek1 ek1Var, String str) {
        super(2, ek1Var);
        this.i0 = (byte) 17;
        this.n0 = bqVar;
        this.o0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj(ArrayList arrayList, List list, boolean z, Integer num, j27 j27Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 19;
        this.l0 = arrayList;
        this.m0 = list;
        this.j0 = z;
        this.n0 = num;
        this.o0 = j27Var;
    }
}
