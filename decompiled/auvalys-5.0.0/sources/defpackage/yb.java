package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import android.view.Display;
import android.view.ScrollCaptureSession;
import android.view.View;
import android.view.Window;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.function.Consumer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yb extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public /* synthetic */ Object k0;
    public Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb(xz1 xz1Var, ek1 ek1Var, Map map, tl9 tl9Var, vg1 vg1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 7;
        this.l0 = xz1Var;
        this.k0 = map;
        this.m0 = tl9Var;
        this.n0 = vg1Var;
    }

    private final Object A(Object obj) {
        fw6 fw6Var = (fw6) this.k0;
        boolean z = this.j0;
        if (!z) {
            x32.R(obj);
            k35 k35Var = (k35) this.m0;
            fc5 fc5Var = (fc5) this.n0;
            this.k0 = null;
            this.l0 = fw6Var;
            this.j0 = true;
            obj = k35Var.h(fc5Var, this);
            jm1 jm1Var = jm1.X;
            if (obj == jm1Var) {
                return jm1Var;
            }
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fw6Var = (fw6) this.l0;
            x32.R(obj);
        }
        fw6Var.setValue(obj);
        return dj9.a;
    }

    private final Object B(Object obj) {
        zq5 zq5Var;
        boolean z = this.j0;
        if (!z) {
            x32.R(obj);
            zq5 zq5Var2 = (zq5) this.n0;
            fn1 fn1Var = fn1.a;
            Context context = (Context) this.k0;
            Uri uri = ((fc5) this.m0).d.n;
            String string = uri != null ? uri.toString() : null;
            this.l0 = zq5Var2;
            this.j0 = true;
            Object objA = fn1Var.a(context, string, this);
            jm1 jm1Var = jm1.X;
            if (objA == jm1Var) {
                return jm1Var;
            }
            obj = objA;
            zq5Var = zq5Var2;
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zq5Var = (zq5) this.l0;
            x32.R(obj);
        }
        zq5Var.setValue((p81) obj);
        return dj9.a;
    }

    private final Object E(Object obj) {
        fk6 fk6Var;
        m06 m06Var = (m06) this.k0;
        boolean z = this.j0;
        Object obj2 = this.m0;
        if (!z) {
            x32.R(obj);
            fk6 fk6Var2 = (fk6) m06Var.h.X.getValue();
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            l06 l06Var = new l06(m06Var, fk6Var2, (pk6) this.n0, (Context) obj2, null);
            this.l0 = fk6Var2;
            this.j0 = true;
            Object objX0 = rr5.x0(mw1Var, l06Var, this);
            jm1 jm1Var = jm1.X;
            if (objX0 == jm1Var) {
                return jm1Var;
            }
            fk6Var = fk6Var2;
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fk6Var = (fk6) this.l0;
            x32.R(obj);
        }
        x32.P((Context) obj2, fk6Var != null ? R.string.pages_removed : R.string.pages_saved, new Object[0]);
        return dj9.a;
    }

    private final Object F(Object obj) {
        Object tg7Var;
        th6 th6Var = (th6) this.m0;
        im1 im1Var = (im1) this.k0;
        boolean z = this.j0;
        ek1 ek1Var = null;
        byte b = 1;
        if (!z) {
            x32.R(obj);
            jr jrVar = new jr(th6Var, ek1Var, b);
            this.k0 = im1Var;
            this.j0 = true;
            obj = c0a.x(8000L, jrVar, this);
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
        y95 y95Var = (y95) obj;
        dj9 dj9Var = dj9.a;
        if (y95Var == null) {
            x32.P(((b66) this.l0).a, R.string.pages_player_not_ready, new Object[0]);
            return dj9Var;
        }
        try {
            ((h13) this.n0).b(th6Var);
            tg7Var = dj9Var;
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        Throwable thA = ug7.a(tg7Var);
        if (thA != null) {
            Log.w("Auvalys", "player call failed", thA);
        }
        return dj9Var;
    }

    private final Object s(Object obj) {
        boolean z = this.j0;
        if (!z) {
            x32.R(obj);
            wp7 wp7Var = (wp7) this.l0;
            fk6 fk6Var = (fk6) this.k0;
            byte[] bArr = (byte[]) this.m0;
            this.j0 = true;
            px1 px1Var = w32.a;
            obj = rr5.x0(mw1.Z, new fw4(wp7Var, fk6Var, bArr, null), this);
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
        if (!((Boolean) obj).booleanValue()) {
            Handler handler = io5.a;
            io5.a((Context) this.n0, R.string.playlists_cover_failed, new Object[0], false);
        }
        return dj9.a;
    }

    private final Object t(Object obj) {
        fw6 fw6Var = (fw6) this.k0;
        boolean z = this.j0;
        ek1 ek1Var = null;
        if (!z) {
            x32.R(obj);
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            c70 c70Var = new c70((Context) this.m0, (Uri) this.n0, ek1Var, (byte) 3);
            this.k0 = null;
            this.l0 = fw6Var;
            this.j0 = true;
            obj = rr5.x0(mw1Var, c70Var, this);
            jm1 jm1Var = jm1.X;
            if (obj == jm1Var) {
                return jm1Var;
            }
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fw6Var = (fw6) this.l0;
            x32.R(obj);
        }
        fw6Var.setValue(obj);
        return dj9.a;
    }

    private final Object v(Object obj) {
        boolean z = this.j0;
        if (!z) {
            x32.R(obj);
            il6 il6Var = il6.a;
            bq bqVar = (bq) this.m0;
            String str = (String) this.l0;
            int iIntValue = ((Integer) this.k0).intValue();
            int iIntValue2 = ((Integer) this.n0).intValue();
            this.j0 = true;
            Object objL = il6Var.l(bqVar, str, iIntValue, iIntValue2, this);
            jm1 jm1Var = jm1.X;
            if (objL == jm1Var) {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [tg7] */
    /* JADX WARN: Type inference failed for: r8v7, types: [pk6] */
    private final Object w(Object obj) {
        ek1 tg7Var;
        fw6 fw6Var = (fw6) this.k0;
        boolean z = this.j0;
        try {
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (!z) {
            x32.R(obj);
            String str = (String) this.n0;
            if (str != null) {
                bq bqVar = (bq) this.m0;
                px1 px1Var = w32.a;
                mw1 mw1Var = mw1.Z;
                w52 w52Var = new w52(bqVar, str, ek1Var, (byte) 3);
                this.k0 = null;
                this.l0 = fw6Var;
                this.j0 = true;
                obj = rr5.x0(mw1Var, w52Var, this);
                jm1 jm1Var = jm1.X;
                if (obj == jm1Var) {
                    return jm1Var;
                }
            }
            return dj9.a;
        }
        if (!z) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fw6Var = (fw6) this.l0;
        x32.R(obj);
        tg7Var = (pk6) obj;
        fw6Var.setValue(tg7Var instanceof tg7 ? null : tg7Var);
        return dj9.a;
    }

    private final Object y(Object obj) {
        rc8 rc8Var = (rc8) this.l0;
        String str = rc8Var.d;
        boolean z = this.j0;
        if (!z) {
            x32.R(obj);
            fe8.i0.getClass();
            if (ww6.q(str) == null) {
                str = "manual";
            }
            k35 k35Var = (k35) this.k0;
            String str2 = rc8Var.a;
            String string = rp8.D0((String) ((zq5) this.n0).getValue()).toString();
            this.j0 = true;
            Object objJ = k35Var.j(str2, string, str, this);
            jm1 jm1Var = jm1.X;
            if (objJ == jm1Var) {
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

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Throwable {
        byte b = this.i0;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((yb) o((ek1) obj2, (fw6) obj)).q(dj9Var);
            case 1:
                ((yb) o((ek1) obj2, (zj) obj)).q(dj9Var);
                return jm1Var;
            case 2:
                return ((yb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                return ((yb) o((ek1) obj2, (fw6) obj)).q(dj9Var);
            case 4:
                return ((yb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 5:
                return ((yb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 6:
                return ((yb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 7:
                return ((yb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 8:
                return ((yb) o((ek1) obj2, (h13) obj)).q(dj9Var);
            case 9:
                return ((yb) o((ek1) obj2, (fv1) obj)).q(dj9Var);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return ((yb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.READING /* 11 */:
                return ((yb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                Object obj3 = ((iw0) obj).a;
                yb ybVar = new yb(this.m0, this.n0, (ek1) obj2, (byte) 12);
                ybVar.k0 = obj3;
                return ybVar.q(dj9Var);
            case 13:
                return ((yb) o((ek1) obj2, (v28) obj)).q(dj9Var);
            case 14:
                return ((yb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 15:
                return ((yb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 16:
                return ((yb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 17:
                ((yb) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return jm1Var;
            case 18:
                return ((yb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 19:
                return ((yb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 20:
                return ((yb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 21:
                return ((yb) o((ek1) obj2, (fw6) obj)).q(dj9Var);
            case 22:
                return ((yb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 23:
                return ((yb) o((ek1) obj2, (fw6) obj)).q(dj9Var);
            case 24:
                return ((yb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 25:
                return ((yb) o((ek1) obj2, (fw6) obj)).q(dj9Var);
            case 26:
                return ((yb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 27:
                return ((yb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 28:
                return ((yb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((yb) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.n0;
        Object obj3 = this.m0;
        switch (b) {
            case 0:
                yb ybVar = new yb(obj3, obj2, ek1Var, (byte) 0);
                ybVar.k0 = obj;
                return ybVar;
            case 1:
                yb ybVar2 = new yb(this.l0, obj3, obj2, ek1Var, (byte) 1);
                ybVar2.k0 = obj;
                return ybVar2;
            case 2:
                return new yb(this.l0, this.k0, obj3, obj2, ek1Var, (byte) 2);
            case 3:
                yb ybVar3 = new yb(this.l0, obj3, obj2, ek1Var, (byte) 3);
                ybVar3.k0 = obj;
                return ybVar3;
            case 4:
                yb ybVar4 = new yb(this.l0, obj3, obj2, ek1Var, (byte) 4);
                ybVar4.k0 = obj;
                return ybVar4;
            case 5:
                return new yb(this.l0, this.k0, obj3, obj2, ek1Var, (byte) 5);
            case 6:
                return new yb(this.l0, this.k0, obj3, obj2, ek1Var, (byte) 6);
            case 7:
                return new yb((xz1) this.l0, ek1Var, (Map) this.k0, (tl9) obj3, (vg1) obj2);
            case 8:
                yb ybVar5 = new yb(obj3, obj2, ek1Var, (byte) 8);
                ybVar5.k0 = obj;
                return ybVar5;
            case 9:
                yb ybVar6 = new yb(this.l0, obj3, obj2, ek1Var, (byte) 9);
                ybVar6.k0 = obj;
                return ybVar6;
            case DictionaryEntry.BASE_FORM /* 10 */:
                yb ybVar7 = new yb(this.l0, obj3, obj2, ek1Var, (byte) 10);
                ybVar7.k0 = obj;
                return ybVar7;
            case DictionaryEntry.READING /* 11 */:
                yb ybVar8 = new yb(this.l0, obj3, obj2, ek1Var, (byte) 11);
                ybVar8.k0 = obj;
                return ybVar8;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                yb ybVar9 = new yb(obj3, obj2, ek1Var, (byte) 12);
                ybVar9.k0 = ((iw0) obj).a;
                return ybVar9;
            case 13:
                yb ybVar10 = new yb(this.l0, obj3, this.n0, ek1Var, (byte) 13);
                ybVar10.k0 = obj;
                return ybVar10;
            case 14:
                return new yb(this.l0, this.k0, obj3, obj2, ek1Var, (byte) 14);
            case 15:
                yb ybVar11 = new yb((bq) obj3, (String) this.l0, (zq5) obj2, ek1Var);
                ybVar11.k0 = obj;
                return ybVar11;
            case 16:
                return new yb(this.l0, this.k0, obj3, obj2, ek1Var, (byte) 16);
            case 17:
                return new yb(this.l0, this.k0, obj3, obj2, ek1Var, (byte) 17);
            case 18:
                return new yb(this.l0, this.k0, obj3, obj2, ek1Var, (byte) 18);
            case 19:
                return new yb((bq) obj3, this.l0, this.k0, obj2, ek1Var, (byte) 19);
            case 20:
                return new yb(this.l0, this.k0, obj3, obj2, ek1Var, (byte) 20);
            case 21:
                yb ybVar12 = new yb(obj3, obj2, ek1Var, (byte) 21);
                ybVar12.k0 = obj;
                return ybVar12;
            case 22:
                return new yb((bq) obj3, this.l0, this.k0, obj2, ek1Var, (byte) 22);
            case 23:
                yb ybVar13 = new yb((bq) obj3, ek1Var, (String) obj2);
                ybVar13.k0 = obj;
                return ybVar13;
            case 24:
                return new yb(this.l0, this.k0, obj3, obj2, ek1Var, (byte) 24);
            case 25:
                yb ybVar14 = new yb(obj3, obj2, ek1Var, (byte) 25);
                ybVar14.k0 = obj;
                return ybVar14;
            case 26:
                return new yb(this.k0, obj3, obj2, ek1Var, (byte) 26, false);
            case 27:
                return new yb(this.k0, obj3, obj2, ek1Var, (byte) 27, false);
            case 28:
                yb ybVar15 = new yb(this.l0, obj3, obj2, ek1Var, (byte) 28);
                ybVar15.k0 = obj;
                return ybVar15;
            default:
                return new yb(this.l0, this.k0, obj3, obj2, ek1Var, (byte) 29);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:264:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x07dc A[PHI: r22
      0x07dc: PHI (r22v7 ??) = (r22v6 ??), (r22v10 ??) binds: [B:386:0x07fe, B:376:0x07da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:394:0x081a  */
    /* JADX WARN: Type inference failed for: r22v10 */
    /* JADX WARN: Type inference failed for: r22v11 */
    /* JADX WARN: Type inference failed for: r22v2, types: [eq] */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Type inference failed for: r22v7, types: [eq] */
    /* JADX WARN: Type inference failed for: r22v8 */
    /* JADX WARN: Type inference failed for: r22v9 */
    /* JADX WARN: Type inference failed for: r7v16, types: [ka4] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:277:0x0500 -> B:278:0x0502). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:279:0x0505 -> B:280:0x0508). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        Object objX0;
        ?? r22;
        ?? r222;
        Object objJ;
        Object objA;
        h13 h13Var;
        Object obj2;
        Object objX02;
        fc5 fc5VarA;
        ad7 ad7Var;
        ad7 ad7Var2;
        Object objX03;
        Object objB;
        ArrayList arrayList;
        Object objL;
        bb6 bb6Var;
        byte b = 3;
        byte b2 = 0;
        byte b3 = 2;
        byte b4 = 1;
        ek1 ek1Var = null;
        str = null;
        String str = null;
        ek1Var = null;
        ek1Var = null;
        ek1Var = null;
        switch (this.i0) {
            case 0:
                fw6 fw6Var = (fw6) this.k0;
                jm1 jm1Var = jm1.X;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    px1 px1Var = w32.a;
                    mw1 mw1Var = mw1.Z;
                    xb xbVar = new xb((bq) this.m0, null, (List) this.n0);
                    this.k0 = null;
                    this.l0 = fw6Var;
                    this.j0 = true;
                    objX0 = rr5.x0(mw1Var, xbVar, this);
                    if (objX0 == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fw6Var = (fw6) this.l0;
                    x32.R(obj);
                    objX0 = obj;
                }
                fw6Var.setValue(objX0);
                return dj9.a;
            case 1:
                jm1 jm1Var2 = jm1.X;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    cj cjVar = new cj(this.k0, this.l0, this.m0, this.n0, (ek1) null, (byte) 0);
                    this.j0 = true;
                    if (r55.G(cjVar, this) == jm1Var2) {
                        return jm1Var2;
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                ju1.j();
                return null;
            case 2:
                p10 p10Var = p10.a;
                Context context = (Context) this.l0;
                eq eqVar = (eq) this.k0;
                jm1 jm1Var3 = jm1.X;
                boolean z3 = this.j0;
                try {
                    try {
                        if (!z3) {
                            x32.R(obj);
                            File filesDir = context.getFilesDir();
                            filesDir.getClass();
                            w98 w98Var = new w98(new File(new File(filesDir, "migrate"), "done.txt"));
                            xc7 xc7Var = new xc7();
                            xc7Var.X = -1.0f;
                            ad7 ad7Var3 = new ad7();
                            ad7Var3.X = rj5.X;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            r222 = null;
                            try {
                                gk gkVar = new gk((byte) 29);
                                de deVar = new de(0, il6.a, il6.class, "newLocalId", "newLocalId()Ljava/lang/String;", 0, (byte) 4);
                                String string = context.getString(R.string.migrate_untitled);
                                string.getClass();
                                id2 id2Var = new id2(jCurrentTimeMillis, gkVar, deVar, string);
                                xd5 xd5Var = (xd5) eqVar.h0;
                                ?? ka4Var = new ka4((bq) this.m0);
                                m10 m10Var = new m10(xd5Var, ka4Var, ((r10) this.n0).b, (Map) ((aj0) eqVar.Y).h0, id2Var, new i(ad7Var3, xc7Var, (byte) 13), new y(w98Var, eqVar, (byte) 26));
                                this.j0 = true;
                                objJ = m10Var.j(this);
                                ek1Var = ka4Var;
                                if (objJ == jm1Var3) {
                                    return jm1Var3;
                                }
                            } catch (CancellationException e) {
                                e = e;
                                Handler handler = io5.a;
                                io5.a(context, R.string.migrate_stopped, new Object[0], false);
                                v10.e(p10Var);
                                throw e;
                            } catch (Exception e2) {
                                e = e2;
                                Log.e("AuvalysMove", "moving failed", e);
                                Handler handler2 = io5.a;
                                io5.a(context, R.string.migrate_failed, new Object[0], true);
                                v10.e(p10Var);
                                eqVar.n();
                                if (v10.b == eqVar) {
                                }
                                return dj9.a;
                            }
                        } else {
                            if (!z3) {
                                qi0.p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            x32.R(obj);
                            objJ = obj;
                            r222 = null;
                        }
                        kj5 kj5Var = (kj5) objJ;
                        Log.i("AuvalysMove", rp8.A0(400, "moved: " + kj5Var));
                        e86 e86Var = v10.a;
                        v10.e(new o10(kj5Var));
                        eqVar.n();
                    } catch (Throwable th) {
                        th = th;
                        eqVar.n();
                        if (v10.b == eqVar) {
                            v10.b = r22;
                        }
                        throw th;
                    }
                } catch (CancellationException e3) {
                    e = e3;
                } catch (Exception e4) {
                    e = e4;
                    r222 = ek1Var;
                } catch (Throwable th2) {
                    th = th2;
                    r22 = ek1Var;
                    eqVar.n();
                    if (v10.b == eqVar) {
                    }
                    throw th;
                }
                if (v10.b == eqVar) {
                    v10.b = r222;
                }
                return dj9.a;
            case 3:
                zq5 zq5Var = (zq5) this.m0;
                nt8 nt8Var = (nt8) this.l0;
                fw6 fw6Var2 = (fw6) this.k0;
                jm1 jm1Var4 = jm1.X;
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    zq5Var.setValue(null);
                    ss ssVar = new ss((byte) 1);
                    x0 x0Var = new x0((Object) fw6Var2, (byte) 12);
                    zf7 zf7Var = nt8Var.j.c;
                    if (zf7Var != null) {
                        zf7Var.a(x0Var, ssVar);
                    }
                    sj8 sj8VarK = k75.k(null);
                    nt8Var.b(new ss((byte) 2), new tc(sj8VarK, zq5Var, b4));
                    us2 us2Var = new us2(new lt2(m52.O(new za0((zq5) this.n0, b3)), new p41(s22.k(sj8VarK), b3), new ls0(b, ek1Var), b2), new as(new ad7(), nt8Var, ek1Var, (byte) 5), b3);
                    dk0 dk0Var = new dk0(fw6Var2, nt8Var, b3);
                    this.k0 = null;
                    this.j0 = true;
                    if (us2Var.a(dk0Var, this) == jm1Var4) {
                        return jm1Var4;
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
                dj9 dj9Var = dj9.a;
                jm1 jm1Var5 = jm1.X;
                boolean z5 = this.j0;
                try {
                    if (!z5) {
                        x32.R(obj);
                        Context context2 = (Context) this.l0;
                        bq bqVar = (bq) this.m0;
                        this.k0 = null;
                        this.j0 = true;
                        Object objU = l62.a.u(context2, bqVar, this);
                        if (objU != jm1Var5) {
                            objU = dj9Var;
                        }
                        if (objU == jm1Var5) {
                            return jm1Var5;
                        }
                    } else {
                        if (!z5) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                } catch (Throwable unused) {
                }
                ((zq5) this.n0).setValue(Boolean.TRUE);
                return dj9Var;
            case 5:
                jm1 jm1Var6 = jm1.X;
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    af1 af1Var = (af1) this.l0;
                    ScrollCaptureSession scrollCaptureSession = (ScrollCaptureSession) this.k0;
                    Rect rect = (Rect) this.m0;
                    qs3 qs3Var = new qs3(rect.left, rect.top, rect.right, rect.bottom);
                    this.j0 = true;
                    objA = af1Var.a(scrollCaptureSession, qs3Var, this);
                    if (objA == jm1Var6) {
                        return jm1Var6;
                    }
                } else {
                    if (!z6) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objA = obj;
                }
                ((Consumer) this.n0).accept(m52.P((qs3) objA));
                return dj9.a;
            case 6:
                Context context3 = (Context) this.m0;
                long j = ((vo1) this.k0).a;
                wp7 wp7Var = (wp7) this.l0;
                zq5 zq5Var2 = (zq5) this.n0;
                jm1 jm1Var7 = jm1.X;
                boolean z7 = this.j0;
                try {
                    try {
                        if (!z7) {
                            x32.R(obj);
                            t tVar = t.X0;
                            bq bqVar2 = wp7Var.a;
                            this.j0 = true;
                            if (tVar.i(bqVar2, j, this) == jm1Var7) {
                                return jm1Var7;
                            }
                        } else {
                            if (!z7) {
                                qi0.p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            x32.R(obj);
                        }
                        e86 e86Var2 = bo1.a;
                        bo1.a(j);
                        e86 e86Var3 = jb9.a;
                        String string2 = context3.getString(R.string.crash_admin_deleted);
                        string2.getClass();
                        jb9.b(string2, null);
                        wp7Var.f.a();
                    } finally {
                        zq5Var2.setValue(Boolean.FALSE);
                    }
                } catch (va8 e5) {
                    e86 e86Var4 = jb9.a;
                    gb8 gb8Var = e5.X;
                    String string3 = context3.getString(on1.a[gb8Var.ordinal()] == 1 ? R.string.crash_admin_forbidden : ua8.b(gb8Var));
                    string3.getClass();
                    jb9.b(string3, null);
                }
                return dj9.a;
            case 7:
                jm1 jm1Var8 = jm1.X;
                boolean z8 = this.j0;
                if (z8) {
                    if (z8) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                pz1 pz1VarG = ((xz1) this.l0).j().g((Map) this.k0, (tl9) this.m0, (vg1) this.n0);
                this.j0 = true;
                Object objH0 = pz1VarG.h0(this);
                return objH0 == jm1Var8 ? jm1Var8 : objH0;
            case 8:
                ad7 ad7Var4 = (ad7) this.m0;
                jm1 jm1Var9 = jm1.X;
                boolean z9 = this.j0;
                if (!z9) {
                    x32.R(obj);
                    h13Var = (h13) this.k0;
                    obj2 = ad7Var4.X;
                    if (obj2 instanceof x72) {
                    }
                    return dj9.a;
                }
                if (!z9) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ad7 ad7Var5 = (ad7) this.l0;
                h13 h13Var2 = (h13) this.k0;
                x32.R(obj);
                h13 h13Var3 = h13Var2;
                ad7 ad7Var6 = ad7Var5;
                Object objN = obj;
                y72 y72Var = (y72) objN;
                ad7Var6.X = y72Var;
                h13Var = h13Var3;
                obj2 = ad7Var4.X;
                if (!(obj2 instanceof x72) || (obj2 instanceof u72)) {
                    return dj9.a;
                }
                v72 v72Var = obj2 instanceof v72 ? (v72) obj2 : null;
                if (v72Var != null) {
                    h13Var.b(v72Var);
                }
                hg0 hg0Var = ((t82) this.n0).y0;
                if (hg0Var == null) {
                    h13Var3 = h13Var;
                    y72Var = null;
                    ad7Var6 = ad7Var4;
                    ad7Var6.X = y72Var;
                    h13Var = h13Var3;
                    obj2 = ad7Var4.X;
                    if (obj2 instanceof x72) {
                    }
                    return dj9.a;
                }
                this.k0 = h13Var;
                this.l0 = ad7Var4;
                this.j0 = true;
                objN = hg0Var.n(this);
                if (objN == jm1Var9) {
                    return jm1Var9;
                }
                h13Var3 = h13Var;
                ad7Var6 = ad7Var4;
                y72 y72Var2 = (y72) objN;
                ad7Var6.X = y72Var2;
                h13Var = h13Var3;
                obj2 = ad7Var4.X;
                if (obj2 instanceof x72) {
                }
                return dj9.a;
            case 9:
                jm1 jm1Var10 = jm1.X;
                boolean z10 = this.j0;
                if (!z10) {
                    x32.R(obj);
                    fv1 fv1Var = (fv1) this.k0;
                    yb ybVar = (yb) this.l0;
                    p70 p70Var = new p70(fv1Var, (c92) this.m0, (q26) this.n0);
                    this.j0 = true;
                    if (ybVar.l(p70Var, this) == jm1Var10) {
                        return jm1Var10;
                    }
                } else {
                    if (!z10) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case DictionaryEntry.BASE_FORM /* 10 */:
                jm1 jm1Var11 = jm1.X;
                boolean z11 = this.j0;
                if (!z11) {
                    x32.R(obj);
                    im1 im1Var = (im1) this.k0;
                    x13 x13Var = ((c92) this.l0).R0;
                    long jF = gp9.f(((x72) this.m0).a, 1.0f);
                    q26 q26Var = (q26) this.n0;
                    a92 a92Var = b92.a;
                    Float f = new Float(q26Var == q26.X ? gp9.c(jF) : gp9.b(jF));
                    this.j0 = true;
                    if (x13Var.d(im1Var, f, this) == jm1Var11) {
                        return jm1Var11;
                    }
                } else {
                    if (!z11) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case DictionaryEntry.READING /* 11 */:
                dj9 dj9Var2 = dj9.a;
                im1 im1Var2 = (im1) this.k0;
                jm1 jm1Var12 = jm1.X;
                boolean z12 = this.j0;
                if (!z12) {
                    x32.R(obj);
                    px1 px1Var2 = w32.a;
                    mw1 mw1Var2 = mw1.Z;
                    o50 o50Var = new o50((bq) this.m0, this.l0, ek1Var, b);
                    this.k0 = im1Var2;
                    this.j0 = true;
                    objX02 = rr5.x0(mw1Var2, o50Var, this);
                    if (objX02 == jm1Var12) {
                        return jm1Var12;
                    }
                } else {
                    if (!z12) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objX02 = obj;
                }
                Long l = (Long) objX02;
                if (l != null) {
                    el2 el2Var = ig2.c;
                    if (el2Var != null && (fc5VarA = el2Var.a()) != null) {
                        str = fc5VarA.a;
                    }
                    if (tt3.o0(str, (String) this.l0)) {
                        ig2.f = true;
                        ig2.h = (bq) this.m0;
                        if (l.longValue() > 5000) {
                            try {
                                ((el2) this.n0).m1(l.longValue());
                            } catch (Throwable unused2) {
                            }
                        }
                    }
                }
                return dj9Var2;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                Object obj3 = this.k0;
                jm1 jm1Var13 = jm1.X;
                boolean z13 = this.j0;
                if (!z13) {
                    x32.R(obj);
                    ad7Var = (ad7) this.m0;
                    boolean z14 = obj3 instanceof hw0;
                    if (!z14) {
                        ad7Var.X = obj3;
                    }
                    ks2 ks2Var = (ks2) this.n0;
                    if (z14) {
                        gw0 gw0Var = obj3 instanceof gw0 ? (gw0) obj3 : null;
                        Throwable th3 = gw0Var != null ? gw0Var.a : null;
                        if (th3 != null) {
                            throw th3;
                        }
                        Object obj4 = ad7Var.X;
                        if (obj4 != null) {
                            if (obj4 == sd0.k) {
                                obj4 = null;
                            }
                            this.k0 = null;
                            this.l0 = ad7Var;
                            this.j0 = true;
                            if (ks2Var.h(obj4, this) == jm1Var13) {
                                return jm1Var13;
                            }
                            ad7Var2 = ad7Var;
                        }
                        ad7Var.X = sd0.m;
                    }
                    return dj9.a;
                }
                if (!z13) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ad7Var2 = (ad7) this.l0;
                x32.R(obj);
                ad7Var = ad7Var2;
                ad7Var.X = sd0.m;
                return dj9.a;
            case 13:
                xq5 xq5Var = (xq5) this.m0;
                v28 v28Var = (v28) this.k0;
                jm1 jm1Var14 = jm1.X;
                boolean z15 = this.j0;
                if (!z15) {
                    x32.R(obj);
                    int iOrdinal = v28Var.ordinal();
                    if (iOrdinal == 0) {
                        js2 js2Var = (js2) this.l0;
                        this.k0 = null;
                        this.j0 = true;
                        if (js2Var.a(xq5Var, this) == jm1Var14) {
                            return jm1Var14;
                        }
                    } else if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            k91.d();
                            return null;
                        }
                        Object obj5 = this.n0;
                        if (obj5 == eh9.s) {
                            xq5Var.g();
                        } else {
                            xq5Var.i(obj5);
                        }
                    }
                } else {
                    if (!z15) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 14:
                dj9 dj9Var3 = dj9.a;
                jm1 jm1Var15 = jm1.X;
                boolean z16 = this.j0;
                if (!z16) {
                    x32.R(obj);
                    fj6 fj6Var = (fj6) this.l0;
                    if (fj6Var != null) {
                        m6 m6VarO = m52.O(new il1(fj6Var.c, (byte) 9));
                        io ioVar = new io((u15) this.k0, (s47) this.m0, (zq5) this.n0, (byte) 4);
                        this.j0 = true;
                        if (m6VarO.a(ioVar, this) == jm1Var15) {
                            return jm1Var15;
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
            case 15:
                jm1 jm1Var16 = jm1.X;
                boolean z17 = this.j0;
                try {
                    if (!z17) {
                        x32.R(obj);
                        bq bqVar3 = (bq) this.m0;
                        String str2 = (String) this.l0;
                        zq5 zq5Var3 = (zq5) this.n0;
                        px1 px1Var3 = w32.a;
                        mw1 mw1Var3 = mw1.Z;
                        l04 l04Var = new l04(bqVar3, str2, zq5Var3, null, (byte) 0);
                        this.k0 = null;
                        this.j0 = true;
                        objX03 = rr5.x0(mw1Var3, l04Var, this);
                        if (objX03 == jm1Var16) {
                            return jm1Var16;
                        }
                    } else {
                        if (!z17) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objX03 = obj;
                    }
                } catch (Throwable unused3) {
                }
                return dj9.a;
            case 16:
                Context context4 = (Context) this.k0;
                jm1 jm1Var17 = jm1.X;
                boolean z18 = this.j0;
                if (!z18) {
                    x32.R(obj);
                    h13 h13Var4 = (h13) this.l0;
                    this.j0 = true;
                    objB = h13Var4.b(this);
                    if (objB == jm1Var17) {
                        return jm1Var17;
                    }
                } else {
                    if (!z18) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objB = obj;
                }
                vr4 vr4Var = (vr4) objB;
                if (vr4Var instanceof tr4) {
                    zq5 zq5Var4 = (zq5) this.m0;
                    List list = (List) zq5Var4.getValue();
                    if (list != null) {
                        String str3 = (String) this.n0;
                        arrayList = new ArrayList();
                        for (Object obj6 : list) {
                            if (!tt3.o0(((pr4) obj6).a.a, str3)) {
                                arrayList.add(obj6);
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    zq5Var4.setValue(arrayList);
                    e86 e86Var5 = jb9.a;
                    wl1.x(context4, R.string.live_mod_done, null);
                } else {
                    k02.H(context4, vr4Var);
                }
                return dj9.a;
            case 17:
                jm1 jm1Var18 = jm1.X;
                boolean z19 = this.j0;
                if (z19) {
                    if (z19) {
                        throw wl1.d(obj);
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                sj8 sj8Var = zp4.b;
                aw0 aw0Var = new aw0((zq5) this.l0, (zq5) this.k0, (zq5) this.m0, (b86) this.n0, (byte) 3);
                this.j0 = true;
                sj8Var.a(aw0Var, this);
                return jm1Var18;
            case 18:
                zq5 zq5Var5 = (zq5) this.n0;
                dj9 dj9Var4 = dj9.a;
                r98 r98Var = (r98) this.k0;
                jm1 jm1Var19 = jm1.X;
                boolean z20 = this.j0;
                if (!z20) {
                    x32.R(obj);
                    if (((b86) this.m0).h() != 0) {
                        this.j0 = true;
                        if (s38.z0(2000L, this) == jm1Var19) {
                            return jm1Var19;
                        }
                    }
                    return dj9Var4;
                }
                if (!z20) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                if (((String) ((m27) this.l0).a.getValue()) == null) {
                    r98Var.getClass();
                    if (!tt3.o0(l80.W(r98Var).c, (List) zq5Var5.getValue())) {
                        r98Var.clear();
                        r98Var.addAll((List) zq5Var5.getValue());
                    }
                }
                return dj9Var4;
            case 19:
                jm1 jm1Var20 = jm1.X;
                boolean z21 = this.j0;
                if (!z21) {
                    x32.R(obj);
                    bq bqVar4 = (bq) this.m0;
                    Context context5 = (Context) this.l0;
                    zq5 zq5Var6 = (zq5) this.k0;
                    zq5 zq5Var7 = (zq5) this.n0;
                    this.j0 = true;
                    if (dt1.A(bqVar4, context5, zq5Var6, zq5Var7, this) == jm1Var20) {
                        return jm1Var20;
                    }
                } else {
                    if (!z21) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 20:
                return s(obj);
            case 21:
                return t(obj);
            case 22:
                return v(obj);
            case 23:
                return w(obj);
            case 24:
                return y(obj);
            case 25:
                return A(obj);
            case 26:
                return B(obj);
            case 27:
                return E(obj);
            case 28:
                return F(obj);
            default:
                jm1 jm1Var21 = jm1.X;
                boolean z22 = this.j0;
                if (!z22) {
                    x32.R(obj);
                    Display display = ((View) this.l0).getDisplay();
                    float refreshRate = display != null ? display.getRefreshRate() : 60.0f;
                    long jNanoTime = System.nanoTime();
                    zc7 zc7Var = new zc7();
                    ((c39) this.k0).c.i(0.0f);
                    js5 js5Var = js5.A0;
                    Window window = (Window) this.m0;
                    j60 j60Var = new j60(this.k0, jNanoTime, (Object) zc7Var, (byte) 5);
                    this.j0 = true;
                    objL = js5Var.L(window, refreshRate, j60Var, this);
                    if (objL == jm1Var21) {
                        return jm1Var21;
                    }
                } else {
                    if (!z22) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objL = obj;
                }
                vy2 vy2Var = (vy2) objL;
                e86 e86Var6 = hb6.a;
                r12 r12Var = hb6.b;
                r12Var.getClass();
                vy2Var.getClass();
                float f2 = vy2Var.d;
                bb6 bb6VarP = js5.p(r12Var, false);
                bb6 bb6Var2 = bb6.Y;
                if (bb6VarP != bb6Var2) {
                    if (vy2Var.a >= 40) {
                        float f3 = vy2Var.e;
                        boolean z23 = f3 >= 0.2f || (f3 >= 0.1f && f2 >= 25.0f);
                        if (f3 <= 0.05f && f2 <= vy2Var.b * 2.0f) {
                            b2 = 1;
                        }
                        if (!z23) {
                            bb6VarP = (b2 == 0 || r12Var.a < 31 || r12Var.b || r12Var.c < 256 || r12Var.d < 5500) ? bb6.Z : bb6.h0;
                        }
                        bb6Var = bb6Var2;
                    }
                    bb6Var = bb6VarP;
                } else {
                    bb6Var = bb6Var2;
                }
                Log.i("AuvalysPerf", "Tes HP: " + vy2Var + " -> " + bb6Var + " on " + hb6.b);
                bq bqVar5 = hb6.d;
                if (bqVar5 != null) {
                    rr5.Y(bqVar5.b, null, null, new ys5(bqVar5, bb6Var, vy2Var, null, (byte) 4), 3);
                }
                zq5 zq5Var8 = (zq5) this.n0;
                d39 d39Var = new d39(vy2Var, bb6Var);
                kb6 kb6Var = kb6.a;
                zq5Var8.setValue(d39Var);
                return dj9.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yb(bq bqVar, Object obj, Object obj2, Object obj3, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.m0 = bqVar;
        this.l0 = obj;
        this.k0 = obj2;
        this.n0 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb(bq bqVar, String str, zq5 zq5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 15;
        this.m0 = bqVar;
        this.l0 = str;
        this.n0 = zq5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb(bq bqVar, ek1 ek1Var, String str) {
        super(2, ek1Var);
        this.i0 = (byte) 23;
        this.n0 = str;
        this.m0 = bqVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yb(Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.m0 = obj;
        this.n0 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yb(Object obj, Object obj2, Object obj3, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.m0 = obj2;
        this.n0 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yb(Object obj, Object obj2, Object obj3, ek1 ek1Var, byte b, boolean z) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
        this.m0 = obj2;
        this.n0 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yb(Object obj, Object obj2, Object obj3, Object obj4, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.k0 = obj2;
        this.m0 = obj3;
        this.n0 = obj4;
    }
}
