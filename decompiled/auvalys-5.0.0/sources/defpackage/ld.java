package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.zip.GZIPInputStream;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ld extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public Object j0;
    public byte k0;
    public boolean l0;
    public Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld(Context context, boolean z, bq bqVar, b86 b86Var, zq5 zq5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 2;
        this.j0 = context;
        this.l0 = z;
        this.m0 = bqVar;
        this.n0 = b86Var;
        this.o0 = zq5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((ld) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.o0;
        Object obj3 = this.n0;
        switch (b) {
            case 0:
                ld ldVar = new ld((dc) this.m0, (gc) obj3, (md) obj2, this.l0, ek1Var);
                ldVar.j0 = obj;
                return ldVar;
            case 1:
                return new ld((bq) obj3, this.l0, (r51) obj2, ek1Var);
            case 2:
                return new ld((Context) this.j0, this.l0, (bq) this.m0, (b86) obj3, (zq5) obj2, ek1Var);
            case 3:
                return new ld((ny0) obj3, (bq) obj2, ek1Var);
            case 4:
                ld ldVar2 = new ld((bq) obj3, (Serializable) obj2, this.l0, ek1Var, (byte) 4);
                ldVar2.j0 = obj;
                return ldVar2;
            default:
                return new ld((bq) obj3, (Serializable) obj2, this.l0, ek1Var, (byte) 5);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x0202, code lost:
    
        if (defpackage.rr5.x0(r0, r10, r1) != r9) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0057, code lost:
    
        if (r3.M(r2, (java.util.List) r4, r5, r1) == r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x02b4, code lost:
    
        if (r1 == r8) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x04e9, code lost:
    
        if (r8.h(r4, r6, r1) == r2) goto L277;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0112  */
    /* JADX WARN: Type inference failed for: r0v81, types: [aj0] */
    /* JADX WARN: Type inference failed for: r13v2, types: [r61] */
    /* JADX WARN: Type inference failed for: r1v0, types: [ek1, fk1, ld, vt8] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r2v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v60 */
    /* JADX WARN: Type inference failed for: r2v7, types: [x51] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v6, types: [s57] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v21, types: [t] */
    /* JADX WARN: Type inference failed for: r4v51, types: [cc] */
    /* JADX WARN: Type inference failed for: r4v57, types: [zg5] */
    /* JADX WARN: Type inference failed for: r6v4, types: [n69] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [v2a] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        gc gcVar;
        File file;
        File file2;
        Object objR;
        y51 y51Var;
        Object objK;
        Object objK2;
        Object tg7Var;
        de3 de3Var;
        boolean zR;
        Object obj2;
        de3 de3Var2;
        Object objG;
        xm6 xm6Var;
        xm6 xm6Var2;
        de3 de3Var3;
        ArrayList arrayList;
        Object obj3;
        Object objD0;
        Object objV;
        List list;
        Object objA;
        Object obj4;
        Object objA2;
        Object tg7Var2;
        bq bqVar;
        Object objQ;
        ?? r3;
        ?? r1 = this;
        ?? r2 = 0;
        byte b = 1;
        ek1 ek1Var = null;
        switch (r1.i0) {
            case 0:
                im1 im1Var = (im1) r1.j0;
                jm1 jm1Var = jm1.X;
                byte b2 = r1.k0;
                if (b2 == 0) {
                    x32.R(obj);
                    if (((dc) r1.m0) != null || (gcVar = (gc) r1.n0) == null) {
                        px1 px1Var = w32.a;
                        mw1 mw1Var = mw1.Z;
                        s6 s6Var = new s6(r1.o0, r1.l0, ek1Var, (byte) 2);
                        r1.j0 = im1Var;
                        r1.k0 = (byte) 2;
                        if (rr5.x0(mw1Var, s6Var, r1) != jm1Var) {
                        }
                        return jm1Var;
                    }
                    ?? r6 = n69.t0;
                    bq bqVar2 = ((md) r1.o0).b;
                    Boolean boolValueOf = Boolean.valueOf(r1.l0);
                    r1.j0 = im1Var;
                    r1.k0 = (byte) 1;
                    if (r6.B(bqVar2, gcVar, boolValueOf, r1) != jm1Var) {
                    }
                    return jm1Var;
                }
                if (b2 != 1 && b2 != 2) {
                    if (b2 == 3) {
                        x32.R(obj);
                        return dj9.a;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                md mdVar = (md) r1.o0;
                if (!mdVar.d) {
                    gc gcVar2 = (gc) r1.n0;
                    dc dcVar = (dc) r1.m0;
                    boolean z = r1.l0;
                    v2a v2aVar = sd0.s;
                    ?? r8 = (v2aVar == null || !v2aVar.d()) ? 0 : v2aVar;
                    if (r8 != 0) {
                        if (gcVar2 == null || (str = gcVar2.b) == null) {
                            String str = dcVar != null ? dcVar.g : null;
                            if (str == null) {
                                str = mdVar.c;
                            }
                        }
                        r1.j0 = null;
                        r1.k0 = (byte) 3;
                        break;
                    }
                }
                return dj9.a;
            case 1:
                q51 q51Var = q51.a;
                bq bqVar3 = (bq) r1.n0;
                jm1 jm1Var2 = jm1.X;
                byte b3 = r1.k0;
                try {
                    try {
                        if (b3 == 0) {
                            x32.R(obj);
                            x51 x51Var = x51.a;
                            file = new File(bqVar3.a.getCacheDir(), "account-restore.json.gz");
                            try {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                h11 h11Var = new h11((byte) 14);
                                il6 il6Var = il6.a;
                                de deVar = new de();
                                String string = bqVar3.a.getString(R.string.migrate_untitled);
                                string.getClass();
                                id2 id2Var = new id2(jCurrentTimeMillis, h11Var, deVar, string);
                                yc7 yc7Var = new yc7();
                                yc7Var.X = -1;
                                ad7 ad7Var = new ad7();
                                ad7Var.X = rj5.X;
                                ?? r61Var = new r61(new aj0(bqVar3), id2Var, r1.l0 || ((r51) r1.o0).c, new i(yc7Var, ad7Var, (byte) 18));
                                GZIPInputStream gZIPInputStream = new GZIPInputStream(new BufferedInputStream(new FileInputStream(file), 65536), 65536);
                                ee9 ee9VarA = n51.a(gZIPInputStream);
                                r1.m0 = file;
                                r1.j0 = gZIPInputStream;
                                r1.k0 = (byte) 1;
                                objR = r61Var.r(ee9VarA, r1);
                                r2 = gZIPInputStream;
                                if (objR == jm1Var2) {
                                }
                                return jm1Var2;
                            } catch (CancellationException e) {
                                e = e;
                                x51 x51Var2 = x51.a;
                                x51.i(q51Var);
                                e86 e86Var = jb9.a;
                                String string2 = bqVar3.a.getString(R.string.account_auvalys_restore_stopped);
                                string2.getClass();
                                jb9.b(string2, null);
                                throw e;
                            } catch (r41 e2) {
                                e = e2;
                                file2 = file;
                                x51 x51Var3 = x51.a;
                                x51.i(q51Var);
                                e86 e86Var2 = jb9.a;
                                String string3 = bqVar3.a.getString(!e.X ? R.string.account_auvalys_restore_newer : R.string.account_auvalys_restore_broken);
                                string3.getClass();
                                jb9.b(string3, Boolean.TRUE);
                                file2.delete();
                                return dj9.a;
                            } catch (Exception e3) {
                                e = e3;
                                file2 = file;
                                Log.w("AuvalysRestore", "restore failed: ".concat(e.getClass().getSimpleName()));
                                x51 x51Var4 = x51.a;
                                x51.i(q51Var);
                                e86 e86Var3 = jb9.a;
                                String string4 = bqVar3.a.getString(R.string.account_auvalys_restore_failed);
                                string4.getClass();
                                jb9.b(string4, Boolean.TRUE);
                                file2.delete();
                                return dj9.a;
                            } catch (Throwable th) {
                                th = th;
                                r1 = file;
                                r1.delete();
                                throw th;
                            }
                        }
                        if (b3 != 1) {
                            if (b3 != 2) {
                                qi0.p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            y51Var = (y51) r1.j0;
                            file2 = (File) r1.m0;
                            try {
                                x32.R(obj);
                                x51 x51Var5 = x51.a;
                                x51.i(new p51(y51Var));
                            } catch (CancellationException e4) {
                                e = e4;
                                x51 x51Var22 = x51.a;
                                x51.i(q51Var);
                                e86 e86Var4 = jb9.a;
                                String string22 = bqVar3.a.getString(R.string.account_auvalys_restore_stopped);
                                string22.getClass();
                                jb9.b(string22, null);
                                throw e;
                            } catch (r41 e5) {
                                e = e5;
                                x51 x51Var32 = x51.a;
                                x51.i(q51Var);
                                e86 e86Var22 = jb9.a;
                                String string32 = bqVar3.a.getString(!e.X ? R.string.account_auvalys_restore_newer : R.string.account_auvalys_restore_broken);
                                string32.getClass();
                                jb9.b(string32, Boolean.TRUE);
                                file2.delete();
                                return dj9.a;
                            } catch (Exception e6) {
                                e = e6;
                                Log.w("AuvalysRestore", "restore failed: ".concat(e.getClass().getSimpleName()));
                                x51 x51Var42 = x51.a;
                                x51.i(q51Var);
                                e86 e86Var32 = jb9.a;
                                String string42 = bqVar3.a.getString(R.string.account_auvalys_restore_failed);
                                string42.getClass();
                                jb9.b(string42, Boolean.TRUE);
                                file2.delete();
                                return dj9.a;
                            }
                            file2.delete();
                            return dj9.a;
                        }
                        Closeable closeable = (Closeable) r1.j0;
                        file = (File) r1.m0;
                        x32.R(obj);
                        objR = obj;
                        r2 = closeable;
                        y51 y51Var2 = (y51) objR;
                        s38.w0(r2, null);
                        ?? r22 = x51.a;
                        r1.m0 = file;
                        r1.j0 = y51Var2;
                        r1.k0 = (byte) 2;
                        if (r22.e(bqVar3, r1) != jm1Var2) {
                            file2 = file;
                            y51Var = y51Var2;
                            x51 x51Var52 = x51.a;
                            x51.i(new p51(y51Var));
                            file2.delete();
                            return dj9.a;
                        }
                        return jm1Var2;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            s38.w0(r2, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
                break;
            case 2:
                zq5 zq5Var = (zq5) r1.o0;
                Context context = (Context) r1.j0;
                jm1 jm1Var3 = jm1.X;
                byte b4 = r1.k0;
                int i = R.string.crash_admin_export_failed;
                try {
                    if (b4 == 0) {
                        x32.R(obj);
                        ?? r4 = t.Y0;
                        w50 w50Var = new w50((bq) r1.m0, ek1Var, b);
                        yn1 yn1Var = new yn1((b86) r1.n0, r2);
                        r1.k0 = (byte) 1;
                        objK = r4.k(w50Var, yn1Var, 30, r1);
                        if (objK == jm1Var3) {
                        }
                        return jm1Var3;
                    }
                    if (b4 != 1) {
                        if (b4 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objK2 = obj;
                        if (!((Boolean) objK2).booleanValue()) {
                            e86 e86Var5 = jb9.a;
                            String string5 = context.getString(R.string.crash_admin_export_failed);
                            string5.getClass();
                            jb9.b(string5, null);
                        }
                        zq5Var.setValue(Boolean.FALSE);
                        return dj9.a;
                    }
                    x32.R(obj);
                    objK = obj;
                    so1 so1Var = (so1) objK;
                    if (so1Var instanceof ro1) {
                        e86 e86Var6 = jb9.a;
                        Exception exc = ((ro1) so1Var).a;
                        va8 va8Var = exc instanceof va8 ? (va8) exc : null;
                        if ((va8Var != null ? va8Var.X : null) == gb8.i0) {
                            i = R.string.crash_admin_forbidden;
                        }
                        String string6 = context.getString(i);
                        string6.getClass();
                        jb9.b(string6, null);
                    } else {
                        if (!(so1Var instanceof qo1)) {
                            throw new id1();
                        }
                        if (!((qo1) so1Var).a.isEmpty()) {
                            ArrayList arrayList2 = ((qo1) so1Var).a;
                            boolean z2 = r1.l0;
                            boolean z3 = ((qo1) so1Var).b;
                            r1.k0 = (byte) 2;
                            objK2 = sd0.K(context, arrayList2, z2, z3, r1);
                            break;
                        } else {
                            e86 e86Var7 = jb9.a;
                            String string7 = context.getString(R.string.crash_admin_empty);
                            string7.getClass();
                            jb9.b(string7, null);
                        }
                    }
                    zq5Var.setValue(Boolean.FALSE);
                    return dj9.a;
                } catch (Throwable th5) {
                    zq5Var.setValue(Boolean.FALSE);
                    throw th5;
                }
            case 3:
                ny0 ny0Var = (ny0) r1.n0;
                bq bqVar4 = (bq) r1.o0;
                jm1 jm1Var4 = jm1.X;
                byte b5 = r1.k0;
                try {
                    try {
                    } catch (CancellationException e7) {
                        throw e7;
                    }
                } catch (CancellationException e8) {
                    throw e8;
                } catch (Exception e9) {
                    tg7Var = new tg7(e9);
                }
                if (b5 == 0) {
                    x32.R(obj);
                    ?? r0 = bqVar4.f;
                    kj4 kj4Var = ny0Var.b;
                    r1.k0 = (byte) 1;
                    objD0 = r0.D0(kj4Var, r1);
                    if (objD0 == jm1Var4) {
                        return jm1Var4;
                    }
                } else if (b5 == 1) {
                    x32.R(obj);
                    objD0 = obj;
                } else {
                    if (b5 != 2) {
                        if (b5 == 3) {
                            x32.R(obj);
                            return dj9.a;
                        }
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zR = r1.l0;
                    de3Var2 = (de3) r1.m0;
                    obj2 = r1.j0;
                    try {
                        x32.R(obj);
                        objG = obj;
                        obj2 = obj2;
                        xm6Var2 = (xm6) objG;
                        obj3 = obj2;
                    } catch (Exception e10) {
                        e = e10;
                        fo0.B("home: ", e.getClass().getSimpleName(), ": ", e.getMessage(), "Auvalys");
                        xm6Var2 = null;
                        obj3 = obj2;
                        de3Var = de3Var2;
                        tg7Var = obj3;
                        xm6Var = xm6Var2;
                        Object obj5 = tg7Var;
                        de3Var3 = de3Var;
                        if (de3Var3 != null) {
                        }
                        px1 px1Var2 = w32.a;
                        q83 q83Var = q55.a;
                        l5 l5Var = new l5((ny0) r1.n0, arrayList, obj5, xm6Var, de3Var3, null, (byte) 5);
                        r1.j0 = null;
                        r1.m0 = null;
                        r1.l0 = zR;
                        r1.k0 = (byte) 3;
                        break;
                    }
                    de3Var = de3Var2;
                    tg7Var = obj3;
                    xm6Var = xm6Var2;
                    Object obj52 = tg7Var;
                    de3Var3 = de3Var;
                    if (de3Var3 != null) {
                        ArrayList arrayListK = de3Var3.a;
                        if (xm6Var != null) {
                            bd3 bd3Var = bd3.a;
                            arrayListK = bd3.k(bqVar4, arrayListK);
                        }
                        arrayList = arrayListK;
                    } else {
                        arrayList = null;
                    }
                    px1 px1Var22 = w32.a;
                    q83 q83Var2 = q55.a;
                    l5 l5Var2 = new l5((ny0) r1.n0, arrayList, obj52, xm6Var, de3Var3, null, (byte) 5);
                    r1.j0 = null;
                    r1.m0 = null;
                    r1.l0 = zR;
                    r1.k0 = (byte) 3;
                }
                tg7Var = (de3) objD0;
                de3Var = (de3) (tg7Var instanceof tg7 ? null : tg7Var);
                zR = rp8.R(ny0Var.a, "podcast", true);
                if (zR) {
                    try {
                        bd3 bd3Var2 = bd3.a;
                        List list2 = de3Var != null ? de3Var.a : null;
                        if (list2 == null) {
                            list2 = ge2.X;
                        }
                        r1.j0 = tg7Var;
                        r1.m0 = de3Var;
                        r1.l0 = zR;
                        r1.k0 = (byte) 2;
                        objG = r55.G(new uc3(bqVar4, null, list2), r1);
                    } catch (Exception e11) {
                        e = e11;
                        obj2 = tg7Var;
                        de3Var2 = de3Var;
                        fo0.B("home: ", e.getClass().getSimpleName(), ": ", e.getMessage(), "Auvalys");
                        xm6Var2 = null;
                        obj3 = obj2;
                        de3Var = de3Var2;
                        tg7Var = obj3;
                        xm6Var = xm6Var2;
                        Object obj522 = tg7Var;
                        de3Var3 = de3Var;
                        if (de3Var3 != null) {
                        }
                        px1 px1Var222 = w32.a;
                        q83 q83Var22 = q55.a;
                        l5 l5Var22 = new l5((ny0) r1.n0, arrayList, obj522, xm6Var, de3Var3, null, (byte) 5);
                        r1.j0 = null;
                        r1.m0 = null;
                        r1.l0 = zR;
                        r1.k0 = (byte) 3;
                    }
                    if (objG != jm1Var4) {
                        obj2 = tg7Var;
                        de3Var2 = de3Var;
                        xm6Var2 = (xm6) objG;
                        obj3 = obj2;
                        de3Var = de3Var2;
                        tg7Var = obj3;
                        xm6Var = xm6Var2;
                        Object obj5222 = tg7Var;
                        de3Var3 = de3Var;
                        if (de3Var3 != null) {
                        }
                        px1 px1Var2222 = w32.a;
                        q83 q83Var222 = q55.a;
                        l5 l5Var222 = new l5((ny0) r1.n0, arrayList, obj5222, xm6Var, de3Var3, null, (byte) 5);
                        r1.j0 = null;
                        r1.m0 = null;
                        r1.l0 = zR;
                        r1.k0 = (byte) 3;
                    }
                    return jm1Var4;
                }
                xm6Var = null;
                Object obj52222 = tg7Var;
                de3Var3 = de3Var;
                if (de3Var3 != null) {
                }
                px1 px1Var22222 = w32.a;
                q83 q83Var2222 = q55.a;
                l5 l5Var2222 = new l5((ny0) r1.n0, arrayList, obj52222, xm6Var, de3Var3, null, (byte) 5);
                r1.j0 = null;
                r1.m0 = null;
                r1.l0 = zR;
                r1.k0 = (byte) 3;
            case 4:
                String str2 = (String) r1.o0;
                bq bqVar5 = (bq) r1.n0;
                im1 im1Var2 = (im1) r1.j0;
                jm1 jm1Var5 = jm1.X;
                byte b6 = r1.k0;
                if (b6 == 0) {
                    x32.R(obj);
                    vb8 vb8VarA = bqVar5.a().A();
                    r1.j0 = im1Var2;
                    r1.k0 = (byte) 1;
                    objV = sd0.V(r1, new sj6(str2, (byte) 27), vb8VarA.a, true, false);
                    if (objV != jm1Var5) {
                    }
                    return jm1Var5;
                }
                if (b6 != 1) {
                    if (b6 != 2) {
                        if (b6 != 3) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj4 = (List) r1.m0;
                        try {
                            x32.R(obj);
                            objA2 = obj;
                            tg7Var2 = (List) objA2;
                        } catch (Throwable th6) {
                            th = th6;
                            tg7Var2 = new tg7(th);
                            if (ug7.a(tg7Var2) != null) {
                            }
                            return (List) tg7Var2;
                        }
                        if (ug7.a(tg7Var2) != null) {
                            tg7Var2 = obj4;
                        }
                        return (List) tg7Var2;
                    }
                    list = (List) r1.m0;
                    x32.R(obj);
                    objA = obj;
                    dc dcVar2 = (dc) objA;
                    Integer num = dcVar2 == null ? dcVar2.h : null;
                    if (!r1.l0 || (!list.isEmpty() && (num == null || list.size() >= num.intValue()))) {
                        return i81.k1(list, new d12((byte) 7));
                    }
                    try {
                        ?? r42 = zg5.a;
                        r1.j0 = null;
                        r1.m0 = list;
                        r1.k0 = (byte) 3;
                        objA2 = r42.a(bqVar5, str2, r1);
                    } catch (Throwable th7) {
                        th = th7;
                        obj4 = list;
                        tg7Var2 = new tg7(th);
                        if (ug7.a(tg7Var2) != null) {
                        }
                        return (List) tg7Var2;
                    }
                    if (objA2 != jm1Var5) {
                        obj4 = list;
                        tg7Var2 = (List) objA2;
                        if (ug7.a(tg7Var2) != null) {
                        }
                        return (List) tg7Var2;
                    }
                    return jm1Var5;
                }
                x32.R(obj);
                objV = obj;
                list = (List) objV;
                ?? M = bqVar5.a().m();
                r1.j0 = im1Var2;
                r1.m0 = list;
                r1.k0 = (byte) 2;
                objA = M.a(str2, r1);
                if (objA != jm1Var5) {
                    dc dcVar22 = (dc) objA;
                    if (dcVar22 == null) {
                    }
                    if (r1.l0) {
                    }
                    return i81.k1(list, new d12((byte) 7));
                }
                return jm1Var5;
            default:
                jm1 jm1Var6 = jm1.X;
                byte b7 = r1.k0;
                if (b7 == 0) {
                    x32.R(obj);
                    s57 s57Var = s57.C0;
                    bqVar = (bq) r1.n0;
                    ArrayList arrayList3 = (ArrayList) r1.o0;
                    r1.j0 = s57Var;
                    r1.m0 = bqVar;
                    r1.k0 = (byte) 1;
                    objQ = s57.Q(bqVar, arrayList3, r1);
                    r3 = s57Var;
                    if (objQ != jm1Var6) {
                    }
                    return jm1Var6;
                }
                if (b7 != 1) {
                    if (b7 == 2) {
                        x32.R(obj);
                        return dj9.a;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                bqVar = (bq) r1.m0;
                s57 s57Var2 = (s57) r1.j0;
                x32.R(obj);
                objQ = obj;
                r3 = s57Var2;
                boolean z4 = true ^ r1.l0;
                r1.j0 = null;
                r1.m0 = null;
                r1.k0 = (byte) 2;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ld(bq bqVar, Serializable serializable, boolean z, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.n0 = bqVar;
        this.o0 = serializable;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld(bq bqVar, boolean z, r51 r51Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 1;
        this.n0 = bqVar;
        this.l0 = z;
        this.o0 = r51Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld(ny0 ny0Var, bq bqVar, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 3;
        this.n0 = ny0Var;
        this.o0 = bqVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld(dc dcVar, gc gcVar, md mdVar, boolean z, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 0;
        this.m0 = dcVar;
        this.n0 = gcVar;
        this.o0 = mdVar;
        this.l0 = z;
    }
}
