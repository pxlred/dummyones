package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xd4 implements as1 {
    public final Context X;
    public final bq Y;
    public final yr1 Z;
    public final yr1 h0;
    public final ArrayList i0;
    public as1 j0;

    public xd4(Context context, bq bqVar, yr1 yr1Var, yr1 yr1Var2) {
        bqVar.getClass();
        yr1Var2.getClass();
        this.X = context;
        this.Y = bqVar;
        this.Z = yr1Var;
        this.h0 = yr1Var2;
        this.i0 = new ArrayList();
    }

    @Override // defpackage.as1
    public final void close() {
        as1 as1Var = this.j0;
        this.j0 = null;
        if (as1Var != null) {
            as1Var.close();
        }
    }

    @Override // defpackage.as1
    public final Map g() {
        Map mapG;
        as1 as1Var = this.j0;
        return (as1Var == null || (mapG = as1Var.g()) == null) ? he2.X : mapG;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00bb  */
    @Override // defpackage.as1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long j(hs1 hs1Var) {
        as1 as1VarA;
        hs1 hs1Var2 = hs1Var;
        Uri uri = hs1Var2.a;
        uri.getClass();
        List list = md8.a;
        if (md8.a(uri.getScheme())) {
            String lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment == null) {
                lastPathSegment = "";
            }
            String str = lastPathSegment;
            if (zp8.N(str, "local:", false)) {
                b72 b72Var = b72.a;
                String strE = b72.e(this.Y, str);
                hs1 hs1Var3 = new hs1(zp8.N(strE, "/", false) ? Uri.fromFile(new File(strE)) : Uri.parse(strE), hs1Var2.b, hs1Var2.c, hs1Var2.d, hs1Var2.e, hs1Var2.f, hs1Var2.g, hs1Var2.h, hs1Var2.i);
                as1VarA = this.Z.a();
                hs1Var2 = hs1Var3;
            } else {
                l62 l62Var = l62.a;
                o52 o52VarD = l62.d(str);
                File file = o52VarD != null ? new File(o52VarD.a) : null;
                if (o52VarD == null || file == null || !file.exists()) {
                    if (o52VarD != null) {
                        Context context = this.X;
                        bq bqVar = l62.b;
                        if (bqVar != null) {
                            l62.c.remove(str);
                            Context applicationContext = context.getApplicationContext();
                            ck1 ck1Var = bqVar.b;
                            px1 px1Var = w32.a;
                            rr5.Y(ck1Var, mw1.Z, null, new bn(str, applicationContext, bqVar, (ek1) null, (byte) 4), 2);
                        }
                    }
                    as1VarA = this.h0.a();
                } else {
                    long length = file.length();
                    long j = o52VarD.b;
                    if (length == j && j > 0) {
                        hs1 hs1Var4 = new hs1(Uri.fromFile(file), hs1Var2.b, hs1Var2.c, hs1Var2.d, hs1Var2.e, hs1Var2.f, hs1Var2.g, hs1Var2.h, hs1Var2.i);
                        as1VarA = this.Z.a();
                        hs1Var2 = hs1Var4;
                    }
                }
            }
        } else {
            as1VarA = (tt3.o0(uri.getScheme(), "content") || tt3.o0(uri.getScheme(), "file")) ? this.Z.a() : this.h0.a();
        }
        Iterator it = this.i0.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            as1VarA.y((wu1) next);
        }
        this.j0 = as1VarA;
        return as1VarA.j(hs1Var2);
    }

    @Override // defpackage.wr1
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        bArr.getClass();
        as1 as1Var = this.j0;
        if (as1Var != null) {
            return as1Var.read(bArr, i, i2);
        }
        ju1.q("not open");
        return 0;
    }

    @Override // defpackage.as1
    public final Uri x() {
        as1 as1Var = this.j0;
        if (as1Var != null) {
            return as1Var.x();
        }
        return null;
    }

    @Override // defpackage.as1
    public final void y(wu1 wu1Var) {
        wu1Var.getClass();
        this.i0.add(wu1Var);
    }
}
