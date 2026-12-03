package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cg7 implements as1 {
    public final as1 X;
    public final nv5 Y;
    public boolean Z;

    public cg7(as1 as1Var, nv5 nv5Var) {
        this.X = as1Var;
        this.Y = nv5Var;
    }

    @Override // defpackage.as1
    public final void close() {
        if (this.Z) {
            this.Z = false;
            this.X.close();
        }
    }

    @Override // defpackage.as1
    public final Map g() {
        return this.X.g();
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x015f  */
    @Override // defpackage.as1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long j(hs1 hs1Var) throws IOException {
        hs1 hs1VarZ;
        Object tg7Var;
        b58 b58Var;
        String str;
        Object tg7Var2;
        b58 b58VarD;
        nv5 nv5Var = this.Y;
        Context context = (Context) nv5Var.Y;
        bq bqVar = (bq) nv5Var.Z;
        List list = md8.a;
        if (md8.a(hs1Var.a.getScheme()) && tt3.o0(hs1Var.a.getHost(), "song")) {
            String lastPathSegment = hs1Var.a.getLastPathSegment();
            if (lastPathSegment == null) {
                ju1.q("no song id");
                return 0L;
            }
            if (zp8.N(lastPathSegment, "local:", false)) {
                throw new rc6(lastPathSegment.concat(" is a file on the phone that could not be opened"));
            }
            ek1 ek1Var = null;
            if (((Double) vd8.g.get(lastPathSegment)) == null) {
                try {
                    tg7Var = (lx2) y06.f0(de2.X, new w52(bqVar, lastPathSegment, ek1Var, (byte) 6));
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (tg7Var instanceof tg7) {
                    tg7Var = null;
                }
                lx2 lx2Var = (lx2) tg7Var;
                if (lx2Var != null) {
                    vg2 vg2Var = vd8.a;
                    Double d = lx2Var.g;
                    if (d != null && Math.abs(d.doubleValue()) <= Double.MAX_VALUE) {
                        vd8.g.put(lastPathSegment, d);
                    }
                }
            }
            mo8 mo8VarO = bqVar.g.o(lastPathSegment);
            if (mo8VarO != null) {
                hs1VarZ = f72.Z(context, hs1Var, lastPathSegment, mo8VarO);
            } else {
                String strC = ((Boolean) bqVar.e.T0(dg6.K)).booleanValue() ? bqVar.g.c().c() : null;
                qb8 qb8Var = qb8.a;
                String strG = qb8.g(lastPathSegment, strC);
                if (!qb8.e()) {
                    hs1VarZ = f72.Z(context, hs1Var, lastPathSegment, (mo8) y06.f0(de2.X, new w52(bqVar, lastPathSegment, ek1Var, (byte) 7)));
                } else if (qb8.c(lastPathSegment, strC) != null) {
                    gs1 gs1VarA = hs1Var.a();
                    List list2 = md8.a;
                    gs1VarA.a = Uri.parse("auvalys://cached/".concat(lastPathSegment));
                    gs1VarA.h = strG;
                    hs1VarZ = gs1VarA.a();
                } else {
                    fv5 fv5Var = fv5.a;
                    if (!((su5) fv5.b.getValue()).a) {
                        try {
                            b58VarD = qb8Var.d(context);
                        } catch (Throwable th2) {
                            th = th2;
                            b58Var = strG;
                        }
                        synchronized (b58VarD) {
                            long j = 0;
                            long j2 = 0;
                            b58Var = b58VarD;
                            while (j < 1) {
                                String str2 = strG;
                                b58 b58Var2 = b58Var;
                                try {
                                    try {
                                        long jE = b58Var2.e(j, 1 - j, str2);
                                        if (jE > 0) {
                                            j2 += jE;
                                        } else {
                                            jE = -jE;
                                        }
                                        j += jE;
                                        strG = str2;
                                        b58Var = b58Var2;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        while (true) {
                                            try {
                                                throw th;
                                            } catch (Throwable th4) {
                                                th = th4;
                                            }
                                        }
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    tg7Var2 = new tg7(th);
                                    str = b58Var;
                                    Object obj = Boolean.FALSE;
                                    if (tg7Var2 instanceof tg7) {
                                    }
                                    if (!((Boolean) tg7Var2).booleanValue()) {
                                    }
                                    this.Z = true;
                                    return this.X.j(hs1VarZ);
                                }
                            }
                            String str3 = strG;
                            b58 b58Var3 = b58Var;
                            str = str3;
                            tg7Var2 = Boolean.valueOf(j2 > 0);
                            Object obj2 = Boolean.FALSE;
                            if (tg7Var2 instanceof tg7) {
                                tg7Var2 = obj2;
                            }
                            if (!((Boolean) tg7Var2).booleanValue()) {
                                gs1 gs1VarA2 = hs1Var.a();
                                List list3 = md8.a;
                                gs1VarA2.a = Uri.parse("auvalys://cached/".concat(lastPathSegment));
                                gs1VarA2.h = str;
                                hs1VarZ = gs1VarA2.a();
                            }
                        }
                    }
                }
            }
        } else {
            hs1VarZ = hs1Var;
        }
        this.Z = true;
        return this.X.j(hs1VarZ);
    }

    @Override // defpackage.wr1
    public final int read(byte[] bArr, int i, int i2) {
        return this.X.read(bArr, i, i2);
    }

    @Override // defpackage.as1
    public final Uri x() {
        Uri uriX = this.X.x();
        if (uriX == null) {
            return null;
        }
        return uriX;
    }

    @Override // defpackage.as1
    public final void y(wu1 wu1Var) {
        wu1Var.getClass();
        this.X.y(wu1Var);
    }
}
