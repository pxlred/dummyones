package defpackage;

import ai.onnxruntime.R;
import android.app.job.JobParameters;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import android.util.LruCache;
import android.widget.Toast;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.core.db.AuvalysDatabase;
import com.auvalys.music.feature.update.UpdateCheckJob;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qo8 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public Object k0;
    public Object l0;
    public final /* synthetic */ Object m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qo8(aj0 aj0Var, oc9 oc9Var, vc7 vc7Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 9;
        this.l0 = aj0Var;
        this.m0 = oc9Var;
        this.k0 = vc7Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((qo8) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                return ((qo8) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 2:
                return ((qo8) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                return ((qo8) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 4:
                return ((qo8) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 5:
                return ((qo8) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 6:
                return ((qo8) o((ek1) obj2, (fw6) obj)).q(dj9Var);
            case 7:
                return ((qo8) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 8:
                return ((qo8) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 9:
                return ((qo8) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return ((qo8) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.READING /* 11 */:
                return ((qo8) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return ((qo8) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 13:
                return ((qo8) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 14:
                return ((qo8) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 15:
                return ((qo8) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((qo8) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.m0;
        switch (b) {
            case 0:
                qo8 qo8Var = new qo8(this.k0, obj2, ek1Var, (byte) 0);
                qo8Var.l0 = obj;
                return qo8Var;
            case 1:
                return new qo8((ap8) this.k0, (ArrayList) this.l0, (String) obj2, ek1Var);
            case 2:
                return new qo8((Context) this.l0, (nv8) this.k0, (Uri) obj2, ek1Var, (byte) 2);
            case 3:
                return new qo8((q59) this.l0, (ev6) this.k0, (rn6) obj2, ek1Var, (byte) 3);
            case 4:
                return new qo8((h13) this.l0, (o09) this.k0, (h13) obj2, ek1Var, (byte) 4);
            case 5:
                return new qo8((v19) this.l0, (Context) this.k0, (zq5) obj2, ek1Var, (byte) 5);
            case 6:
                qo8 qo8Var2 = new qo8((String) obj2, ek1Var, (byte) 6);
                qo8Var2.l0 = obj;
                return qo8Var2;
            case 7:
                return new qo8((Context) this.l0, (UpdateCheckJob) this.k0, (JobParameters) obj2, ek1Var, (byte) 7);
            case 8:
                qo8 qo8Var3 = new qo8(this.k0, obj2, ek1Var, (byte) 8);
                qo8Var3.l0 = obj;
                return qo8Var3;
            case 9:
                return new qo8((aj0) this.l0, (oc9) obj2, (vc7) this.k0, ek1Var);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new qo8((um) this.l0, (zq5) this.k0, (zq5) obj2, ek1Var, (byte) 10);
            case DictionaryEntry.READING /* 11 */:
                qo8 qo8Var4 = new qo8((Context) obj2, ek1Var, (byte) 11);
                qo8Var4.l0 = obj;
                return qo8Var4;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new qo8(ek1Var, (h13) this.k0, this.l0, (String) obj2);
            case 13:
                qo8 qo8Var5 = new qo8(this.k0, obj2, ek1Var, (byte) 13);
                qo8Var5.l0 = obj;
                return qo8Var5;
            case 14:
                return new qo8((aj0) this.l0, (bk4) this.k0, (wp7) obj2, ek1Var, (byte) 14);
            case 15:
                qo8 qo8Var6 = new qo8(this.k0, obj2, ek1Var, (byte) 15);
                qo8Var6.l0 = obj;
                return qo8Var6;
            default:
                return new qo8((f5a) obj2, ek1Var, (byte) 16);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x0199, code lost:
    
        if (r1 == r0) goto L83;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02b9  */
    /* JADX WARN: Type inference failed for: r3v0, types: [ek1] */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v31 */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        Object tg7Var;
        Object objT;
        Object objX0;
        Object objX02;
        Object tg7Var2;
        Object objC;
        Object objN0;
        String str;
        zw5 zw5Var;
        Object objF;
        Object tg7Var3;
        boolean z;
        dn8 dn8Var;
        Object tg7Var4;
        Object tg7Var5;
        Object objB;
        Object objE1;
        Object tg7Var6;
        Object objV;
        Object objB2;
        f5a f5aVar;
        Object b5aVar;
        byte b = 1;
        strK = null;
        String strK = null;
        switch (this.i0) {
            case 0:
                jm1 jm1Var = jm1.X;
                boolean z2 = this.j0;
                try {
                    if (!z2) {
                        x32.R(obj);
                        ap8 ap8Var = (ap8) this.k0;
                        oc9 oc9Var = (oc9) this.m0;
                        xi xiVar = new xi((wq3) ap8Var.a.X, (ArrayList) null, 6);
                        String str2 = oc9Var.a;
                        this.l0 = null;
                        this.j0 = true;
                        objT = xiVar.t(str2, this);
                        if (objT == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (!z2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objT = obj;
                    }
                    tg7Var = (co8) objT;
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (tg7Var instanceof tg7) {
                    return null;
                }
                return tg7Var;
            case 1:
                jm1 jm1Var2 = jm1.X;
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
                xi xiVar2 = new xi((wq3) ((ap8) this.k0).a.X, (ArrayList) this.l0, 4);
                String str3 = (String) this.m0;
                this.j0 = true;
                Object objT2 = xiVar2.t(str3, this);
                return objT2 == jm1Var2 ? jm1Var2 : objT2;
            case 2:
                Context context = (Context) this.l0;
                jm1 jm1Var3 = jm1.X;
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    File file = ((nv8) this.k0).c;
                    Uri uri = (Uri) this.m0;
                    this.j0 = true;
                    px1 px1Var = w32.a;
                    objX0 = rr5.x0(mw1.Z, new h71(context, uri, file, null, (byte) 11), this);
                    if (objX0 == jm1Var3) {
                        return jm1Var3;
                    }
                } else {
                    if (!z4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objX0 = obj;
                }
                Toast.makeText(context, ((Boolean) objX0).booleanValue() ? R.string.sync_backup_saved : R.string.sync_backup_save_failed, 0).show();
                return dj9.a;
            case 3:
                dj9 dj9Var = dj9.a;
                jm1 jm1Var4 = jm1.X;
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    q59 q59Var = (q59) this.l0;
                    ev6 ev6Var = (ev6) this.k0;
                    long j = ((rn6) this.m0).c;
                    this.j0 = true;
                    q59 q59Var2 = new q59(q59Var.l0, q59Var.m0, q59Var.n0, this);
                    q59Var2.j0 = ev6Var;
                    q59Var2.k0 = j;
                    if (q59Var2.q(dj9Var) == jm1Var4) {
                        return jm1Var4;
                    }
                } else {
                    if (!z5) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9Var;
            case 4:
                o09 o09Var = (o09) this.k0;
                bq bqVar = o09Var.a;
                jm1 jm1Var5 = jm1.X;
                boolean z6 = this.j0;
                try {
                    try {
                        if (!z6) {
                            x32.R(obj);
                            h13 h13Var = (h13) this.l0;
                            this.j0 = true;
                            if (h13Var.b(this) == jm1Var5) {
                                return jm1Var5;
                            }
                        } else {
                            if (!z6) {
                                qi0.p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            x32.R(obj);
                        }
                    } finally {
                        o09Var.d(false);
                    }
                } catch (CancellationException e) {
                    throw e;
                } catch (va8 e2) {
                    gb8 gb8Var = e2.X;
                    gb8 gb8Var2 = gb8.p0;
                    if (gb8Var != gb8Var2) {
                        e86 e86Var = jb9.a;
                        String string = bqVar.a.getString(((Number) ((h13) this.m0).b(gb8Var)).intValue());
                        string.getClass();
                        jb9.b(string, null);
                    }
                    gb8 gb8Var3 = e2.X;
                    if (gb8Var3 == gb8.h0 || gb8Var3 == gb8Var2) {
                        o09Var.f(i09.a);
                    }
                } catch (Exception e3) {
                    Log.w("AuvalysTemu", "flow failed: ".concat(e3.getClass().getSimpleName()));
                    e86 e86Var2 = jb9.a;
                    String string2 = bqVar.a.getString(R.string.social_err_later);
                    string2.getClass();
                    jb9.b(string2, Boolean.TRUE);
                }
                return dj9.a;
            case 5:
                v19 v19Var = (v19) this.l0;
                jm1 jm1Var6 = jm1.X;
                boolean z7 = this.j0;
                if (!z7) {
                    x32.R(obj);
                    this.j0 = true;
                    if (v19Var.a(this) == jm1Var6) {
                        return jm1Var6;
                    }
                } else {
                    if (!z7) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                gb8 gb8Var4 = (gb8) v19Var.f.getValue();
                if (gb8Var4 != null) {
                    Context context2 = (Context) this.k0;
                    e86 e86Var3 = jb9.a;
                    wl1.x(context2, (gb8Var4 == gb8.j0 || gb8Var4 == gb8.i0) ? R.string.temu_err_gone : gb8Var4 == gb8.k0 ? R.string.temu_err_full : gb8Var4 == gb8.l0 ? R.string.temu_err_too_many : ua8.b(gb8Var4), null);
                }
                ((zq5) this.m0).setValue(Boolean.FALSE);
                return dj9.a;
            case 6:
                fw6 fw6Var = (fw6) this.l0;
                jm1 jm1Var7 = jm1.X;
                boolean z8 = this.j0;
                if (!z8) {
                    x32.R(obj);
                    px1 px1Var2 = w32.a;
                    kv kvVar = new kv((String) this.m0, , b);
                    this.l0 = null;
                    this.k0 = fw6Var;
                    this.j0 = true;
                    objX02 = rr5.x0(px1Var2, kvVar, this);
                    if (objX02 == jm1Var7) {
                        return jm1Var7;
                    }
                } else {
                    if (!z8) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fw6Var = (fw6) this.k0;
                    x32.R(obj);
                    objX02 = obj;
                }
                fw6Var.setValue(objX02);
                return dj9.a;
            case 7:
                JobParameters jobParameters = (JobParameters) this.m0;
                UpdateCheckJob updateCheckJob = (UpdateCheckJob) this.k0;
                jm1 jm1Var8 = jm1.X;
                boolean z9 = this.j0;
                try {
                    try {
                        if (!z9) {
                            x32.R(obj);
                            n69 n69Var = n69.k0;
                            Context context3 = (Context) this.l0;
                            this.j0 = true;
                            if (n69Var.A(context3, this) == jm1Var8) {
                                return jm1Var8;
                            }
                        } else {
                            if (!z9) {
                                qi0.p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            x32.R(obj);
                        }
                    } finally {
                        updateCheckJob.jobFinished(jobParameters, false);
                    }
                } catch (CancellationException e4) {
                    throw e4;
                } catch (Exception e5) {
                    Log.i("AuvalysUpdate", "background check failed: ".concat(e5.getClass().getSimpleName()));
                }
                return dj9.a;
            case 8:
                jm1 jm1Var9 = jm1.X;
                boolean z10 = this.j0;
                try {
                    if (!z10) {
                        x32.R(obj);
                        bq bqVar2 = (bq) this.k0;
                        fc5 fc5Var = (fc5) this.m0;
                        pq9 pq9Var = pq9.a;
                        this.l0 = null;
                        this.j0 = true;
                        objC = pq9Var.c(bqVar2, fc5Var, this);
                        if (objC == jm1Var9) {
                            return jm1Var9;
                        }
                    } else {
                        if (!z10) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objC = obj;
                    }
                    tg7Var2 = (rt9) objC;
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                Throwable thA = ug7.a(tg7Var2);
                if (thA != null) {
                    Log.w("AuvalysVideo", "video lookup failed", thA);
                }
                rt9 rt9Var = (rt9) (tg7Var2 instanceof tg7 ? 0 : tg7Var2);
                pq9 pq9Var2 = pq9.a;
                fc5 fc5Var2 = (fc5) this.m0;
                synchronized (pq9Var2) {
                    try {
                        if (rt9Var != null) {
                            pq9.b.put(fc5Var2.a, rt9Var);
                        } else {
                            pq9.c.put(fc5Var2.a, new Long(System.currentTimeMillis() + 1800000));
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return rt9Var;
            case 9:
                jm1 jm1Var10 = jm1.X;
                boolean z11 = this.j0;
                if (!z11) {
                    x32.R(obj);
                    aj0 aj0Var = (aj0) this.l0;
                    oc9 oc9Var2 = (oc9) this.m0;
                    this.j0 = true;
                    Set set = is9.a;
                    oc9Var2.getClass();
                    fv fvVar = (fv) i81.L0(oc9Var2.c);
                    if (fvVar != null && (str = fvVar.a) != null) {
                        strK = j79.k(rp8.n0(str, " - Topic"));
                    }
                    if (strK == null) {
                        strK = "";
                    }
                    Map map = j79.a;
                    objN0 = aj0Var.n0(oc9Var2, rp8.D0(strK + " " + j79.b(oc9Var2.b)).toString(), this);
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
                ((vc7) this.k0).X = true;
                return objN0;
            case DictionaryEntry.BASE_FORM /* 10 */:
                jm1 jm1Var11 = jm1.X;
                boolean z12 = this.j0;
                if (!z12) {
                    x32.R(obj);
                    if (((Float) ((zq5) this.k0).getValue()) == null) {
                        um umVar = (um) this.l0;
                        Float f = new Float(((kx8) ((zq5) this.m0).getValue()).a);
                        zg9 zg9VarH0 = rw.h0(200, 0, im5.a, 2);
                        this.j0 = true;
                        if (um.b(umVar, f, zg9VarH0, null, null, this, 12) == jm1Var11) {
                            return jm1Var11;
                        }
                    }
                } else {
                    if (!z12) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case DictionaryEntry.READING /* 11 */:
                im1 im1Var = (im1) this.l0;
                jm1 jm1Var12 = jm1.X;
                boolean z13 = this.j0;
                if (!z13) {
                    x32.R(obj);
                    Handler handler = fy9.a;
                    zw5 zw5VarD = fy9.d;
                    if (zw5VarD == null && (zw5VarD = fy9.d((Context) this.m0)) == null) {
                        String string3 = ((Context) this.m0).getString(R.string.widget_sample_title);
                        string3.getClass();
                        String string4 = ((Context) this.m0).getString(R.string.widget_sample_artist);
                        string4.getClass();
                        zw5VarD = new zw5("sample", string3, string4, null, true, 70000L, 200000L, false);
                    }
                    Context context4 = (Context) this.m0;
                    try {
                        s57 s57Var = s57.F0;
                        AuvalysDatabase auvalysDatabaseA = y76.D(context4).a();
                        this.l0 = im1Var;
                        this.k0 = zw5VarD;
                        this.j0 = true;
                        objF = s57Var.F(auvalysDatabaseA, false, this);
                        if (objF == jm1Var12) {
                            return jm1Var12;
                        }
                        zw5Var = zw5VarD;
                    } catch (Throwable th4) {
                        th = th4;
                        zw5Var = zw5VarD;
                        tg7Var3 = new tg7(th);
                        z = tg7Var3 instanceof tg7;
                        Object obj2 = tg7Var3;
                        if (z) {
                        }
                        dn8Var = (dn8) obj2;
                        if (dn8Var == null) {
                        }
                        dn8 dn8Var2 = dn8Var;
                        Context context5 = (Context) this.m0;
                        LruCache lruCache = qy9.a;
                        tg7Var4 = qy9.c(context5, zw5Var.d);
                        return new ay9(zw5Var, dn8Var2, (Bitmap) (tg7Var4 instanceof tg7 ? null : tg7Var4));
                    }
                } else {
                    if (!z13) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zw5Var = (zw5) this.k0;
                    try {
                        x32.R(obj);
                        objF = obj;
                    } catch (Throwable th5) {
                        th = th5;
                        tg7Var3 = new tg7(th);
                        z = tg7Var3 instanceof tg7;
                        Object obj22 = tg7Var3;
                        if (z) {
                        }
                        dn8Var = (dn8) obj22;
                        if (dn8Var == null) {
                        }
                        dn8 dn8Var22 = dn8Var;
                        Context context52 = (Context) this.m0;
                        LruCache lruCache2 = qy9.a;
                        tg7Var4 = qy9.c(context52, zw5Var.d);
                        return new ay9(zw5Var, dn8Var22, (Bitmap) (tg7Var4 instanceof tg7 ? null : tg7Var4));
                    }
                }
                tg7Var3 = (dn8) objF;
                z = tg7Var3 instanceof tg7;
                Object obj222 = tg7Var3;
                if (z) {
                    obj222 = null;
                }
                dn8Var = (dn8) obj222;
                if (dn8Var == null) {
                    dn8Var = new dn8(7, true);
                } else {
                    if (dn8Var.a <= 0) {
                        dn8Var = null;
                    }
                    if (dn8Var == null) {
                    }
                }
                dn8 dn8Var222 = dn8Var;
                Context context522 = (Context) this.m0;
                try {
                    LruCache lruCache22 = qy9.a;
                    tg7Var4 = qy9.c(context522, zw5Var.d);
                } catch (Throwable th6) {
                    tg7Var4 = new tg7(th6);
                }
                return new ay9(zw5Var, dn8Var222, (Bitmap) (tg7Var4 instanceof tg7 ? null : tg7Var4));
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                Object obj3 = jm1.X;
                boolean z14 = this.j0;
                try {
                    if (!z14) {
                        x32.R(obj);
                        h13 h13Var2 = (h13) this.k0;
                        this.j0 = true;
                        Object objB3 = h13Var2.b(this);
                        if (objB3 != obj3) {
                            obj3 = objB3;
                        }
                    } else {
                        if (!z14) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        obj3 = obj;
                    }
                    return obj3;
                } catch (CancellationException e6) {
                    throw e6;
                } catch (Exception e7) {
                    Log.w("Auvalys", "push " + ((String) this.m0) + " failed", e7);
                    return this.l0;
                }
            case 13:
                Object obj4 = jm1.X;
                boolean z15 = this.j0;
                try {
                    if (!z15) {
                        x32.R(obj);
                        v2a v2aVar = (v2a) this.k0;
                        String str4 = (String) this.m0;
                        Map map2 = v2a.c;
                        f6 f6VarC = v2aVar.c();
                        this.l0 = null;
                        this.j0 = true;
                        objB = f6VarC.b(str4, this);
                        break;
                    } else {
                        if (!z15) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objB = obj;
                    }
                    tg7Var5 = (List) objB;
                } catch (Throwable th7) {
                    tg7Var5 = new tg7(th7);
                }
                obj4 = ge2.X;
                if (!(tg7Var5 instanceof tg7)) {
                    return tg7Var5;
                }
                return obj4;
            case 14:
                wp7 wp7Var = (wp7) this.m0;
                bk4 bk4Var = (bk4) this.k0;
                jm1 jm1Var13 = jm1.X;
                boolean z16 = this.j0;
                try {
                    if (!z16) {
                        x32.R(obj);
                        aj0 aj0Var2 = (aj0) this.l0;
                        String str5 = ((ak4) bk4Var).a;
                        String str6 = ((ak4) bk4Var).b;
                        this.j0 = true;
                        objE1 = aj0.e1(aj0Var2, str5, str6, null, this, 12);
                        if (objE1 == jm1Var13) {
                            return jm1Var13;
                        }
                    } else {
                        if (!z16) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objE1 = obj;
                    }
                    x17 x17Var = (x17) objE1;
                    if (x17Var.a.isEmpty()) {
                        wp7Var.b.l(new oc9(((ak4) bk4Var).a, "", null, null, null, null, false, false, null, null, false, null, null, 131068));
                    } else {
                        th6.j(wp7Var.b, x17Var.a, x17Var.b, 4);
                    }
                } catch (CancellationException e8) {
                    throw e8;
                } catch (Exception unused) {
                    wp7Var.b.l(new oc9(((ak4) bk4Var).a, "", null, null, null, null, false, false, null, null, false, null, null, 131068));
                }
                return dj9.a;
            case 15:
                String str7 = (String) this.m0;
                wp7 wp7Var2 = (wp7) this.k0;
                jm1 jm1Var14 = jm1.X;
                boolean z17 = this.j0;
                try {
                    if (!z17) {
                        x32.R(obj);
                        aj0 aj0Var3 = wp7Var2.a.f;
                        this.l0 = null;
                        this.j0 = true;
                        objV = aj0Var3.V(str7, this);
                        if (objV == jm1Var14) {
                            return jm1Var14;
                        }
                    } else {
                        if (!z17) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objV = obj;
                    }
                    tg7Var6 = (String) objV;
                } catch (Throwable th8) {
                    tg7Var6 = new tg7(th8);
                }
                String str8 = (String) (tg7Var6 instanceof tg7 ? null : tg7Var6);
                wp7Var2.e.b(str8 != null ? new ik7(str8) : new nk7(str7));
                return dj9.a;
            default:
                f5a f5aVar2 = (f5a) this.m0;
                jm1 jm1Var15 = jm1.X;
                boolean z18 = this.j0;
                try {
                    if (!z18) {
                        x32.R(obj);
                        try {
                            h13 h13Var3 = f5aVar2.b;
                            this.l0 = f5aVar2;
                            this.k0 = f5aVar2;
                            this.j0 = true;
                            objB2 = h13Var3.b(this);
                            if (objB2 == jm1Var15) {
                                return jm1Var15;
                            }
                            f5aVar = f5aVar2;
                            b5aVar = new d5a(objB2);
                        } catch (Exception e9) {
                            e = e9;
                            Log.w("Auvalys", "load failed", e);
                            b5aVar = new b5a(e);
                            f5aVar2.c.setValue(b5aVar);
                            return dj9.a;
                        }
                    } else {
                        if (!z18) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        f5aVar2 = (f5a) this.k0;
                        f5a f5aVar3 = (f5a) this.l0;
                        try {
                            x32.R(obj);
                            f5aVar = f5aVar3;
                            objB2 = obj;
                            try {
                                b5aVar = new d5a(objB2);
                            } catch (Exception e10) {
                                e = e10;
                                f5aVar2 = f5aVar;
                                Log.w("Auvalys", "load failed", e);
                                b5aVar = new b5a(e);
                                f5aVar2.c.setValue(b5aVar);
                                return dj9.a;
                            }
                        } catch (Exception e11) {
                            e = e11;
                            f5aVar2 = f5aVar3;
                            Log.w("Auvalys", "load failed", e);
                            b5aVar = new b5a(e);
                            f5aVar2.c.setValue(b5aVar);
                            return dj9.a;
                        }
                    }
                    f5aVar2.c.setValue(b5aVar);
                    return dj9.a;
                } catch (CancellationException e12) {
                    throw e12;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qo8(ek1 ek1Var, h13 h13Var, Object obj, String str) {
        super(2, ek1Var);
        this.i0 = (byte) 12;
        this.k0 = h13Var;
        this.m0 = str;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qo8(ap8 ap8Var, ArrayList arrayList, String str, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 1;
        this.k0 = ap8Var;
        this.l0 = arrayList;
        this.m0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qo8(Object obj, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.m0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qo8(Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
        this.m0 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qo8(Object obj, Object obj2, Object obj3, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.k0 = obj2;
        this.m0 = obj3;
    }
}
