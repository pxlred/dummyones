package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class as9 {
    public final Context a;
    public final bq b;
    public final gs9 c;
    public final File d;
    public final v13 e;
    public final h13 f;
    public zd9 g;
    public long h;
    public volatile long i;
    public volatile int j;
    public volatile long k;

    public as9(Context context, bq bqVar, gs9 gs9Var, File file, v13 v13Var, h13 h13Var) {
        bqVar.getClass();
        gs9Var.getClass();
        this.a = context;
        this.b = bqVar;
        this.c = gs9Var;
        this.d = file;
        this.e = v13Var;
        this.f = h13Var;
    }

    public final void a() {
        zb5 zb5Var;
        bc5 bc5Var;
        wr9 wr9Var;
        fc5 fc5Var;
        bc5 bc5Var2;
        gs9 gs9Var = this.c;
        int i = gs9Var.a;
        int i2 = gs9Var.b;
        int i3 = gs9Var.f;
        yr9 yr9Var = new yr9(i, i2, gs9Var.d, this, i3);
        long j = gs9Var.c;
        long j2 = 1000 * j;
        wr9 wr9Var2 = new wr9(j);
        ub5 ub5Var = new ub5();
        xb5 xb5Var = new xb5();
        List list = Collections.EMPTY_LIST;
        xt2 xt2Var = fm3.Y;
        jd7 jd7Var = jd7.i0;
        zb5 zb5Var2 = new zb5();
        cc5 cc5Var = cc5.d;
        Uri uri = Uri.parse("auvalys-frame://still.png");
        long j3 = gs9Var.c;
        w02.A(j3 > 0 || j3 == -9223372036854775807L);
        w02.L(((Uri) xb5Var.e) == null || ((UUID) xb5Var.d) != null);
        if (uri != null) {
            yb5 yb5Var = ((UUID) xb5Var.d) != null ? new yb5(xb5Var) : null;
            zb5Var = zb5Var2;
            bc5Var = new bc5(uri, "image/png", yb5Var, null, list, null, jd7Var, j3);
        } else {
            zb5Var = zb5Var2;
            bc5Var = null;
        }
        uc2 uc2Var = new uc2(new fc5("", new wb5(ub5Var), bc5Var, new ac5(zb5Var), wc5.L, cc5Var));
        w02.A(j2 > 0);
        uc2Var.d = j2;
        w02.A(i3 > 0);
        uc2Var.e = i3;
        List listZ = r55.Z(av6.f(i, i2, 2), new th0(r55.Y(yr9Var)));
        ge2 ge2Var = ge2.X;
        uc2Var.f = new gd2(ge2Var, listZ);
        vc2 vc2Var = new vc2(uc2Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(wc2.c(r55.Y(vc2Var)));
        fs9 fs9Var = gs9Var.e;
        if (fs9Var instanceof ds9) {
            ds9 ds9Var = (ds9) fs9Var;
            String str = ds9Var.a;
            long j4 = ds9Var.b;
            long j5 = ds9Var.c;
            str.getClass();
            xb5 xb5Var2 = new xb5();
            List list2 = Collections.EMPTY_LIST;
            xt2 xt2Var2 = fm3.Y;
            jd7 jd7Var2 = jd7.i0;
            zb5 zb5Var3 = new zb5();
            cc5 cc5Var2 = cc5.d;
            List list3 = md8.a;
            wr9Var = wr9Var2;
            Uri uri2 = Uri.parse("auvalys://song/".concat(str));
            ub5 ub5Var2 = new ub5();
            ub5Var2.c(j4);
            ub5Var2.a(j5);
            ub5 ub5VarA = new vb5(ub5Var2).a();
            w02.L(((Uri) xb5Var2.e) == null || ((UUID) xb5Var2.d) != null);
            if (uri2 != null) {
                bc5Var2 = new bc5(uri2, null, ((UUID) xb5Var2.d) != null ? new yb5(xb5Var2) : null, null, list2, null, jd7Var2, -9223372036854775807L);
            } else {
                bc5Var2 = null;
            }
            fc5Var = new fc5(str, new wb5(ub5VarA), bc5Var2, new ac5(zb5Var3), wc5.L, cc5Var2);
        } else {
            wr9Var = wr9Var2;
            if (fs9Var instanceof es9) {
                xb5 xb5Var3 = new xb5();
                List list4 = Collections.EMPTY_LIST;
                xt2 xt2Var3 = fm3.Y;
                jd7 jd7Var3 = jd7.i0;
                zb5 zb5Var4 = new zb5();
                cc5 cc5Var3 = cc5.d;
                es9 es9Var = (es9) fs9Var;
                Uri uri3 = es9Var.a;
                ub5 ub5Var3 = new ub5();
                ub5Var3.c(es9Var.b);
                ub5Var3.a(es9Var.c);
                ub5 ub5VarA2 = new vb5(ub5Var3).a();
                w02.L(((Uri) xb5Var3.e) == null || ((UUID) xb5Var3.d) != null);
                fc5Var = new fc5("", new wb5(ub5VarA2), new bc5(uri3, null, ((UUID) xb5Var3.d) != null ? new yb5(xb5Var3) : null, null, list4, null, jd7Var3, -9223372036854775807L), new ac5(zb5Var4), wc5.L, cc5Var3);
            } else {
                if (!fs9Var.equals(cs9.a)) {
                    k91.d();
                    return;
                }
                fc5Var = null;
            }
        }
        if (fc5Var != null) {
            uc2 uc2Var2 = new uc2(fc5Var);
            uc2Var2.c = true;
            uc2Var2.f = new gd2(r55.Y(wr9Var), ge2Var);
            List listY = r55.Y(new vc2(uc2Var2));
            int i4 = qm3.Z;
            yq3 yq3Var = new yq3(new b68(1));
            ((cm3) yq3Var.Y).d(listY);
            arrayList.add(new wc2(yq3Var));
        }
        yf1 yf1VarA = new yf1(arrayList).a();
        Context context = this.a;
        uv1 uv1Var = new uv1(context.getApplicationContext());
        uv1Var.Y = new kq9(gs9Var.g, 1, -1, -1, 1.0f, -1, -1, -1L, -1, -1, -1);
        uv1Var.Z = new bz(128000);
        jd1 jd1Var = new jd1(new uv1(uv1Var), i3, (byte) 14);
        lu1 lu1Var = new lu1(context.getApplicationContext(), new ii(new yq3(context.getApplicationContext())), jl8.i(this.b, context), new mc0());
        xd9 xd9Var = new xd9(context.getApplicationContext());
        String strK = tj5.k("video/avc");
        w02.C(tj5.j(strK), "Not a video MIME type: %s", strK);
        xd9Var.c = strK;
        String strK2 = tj5.k("audio/mp4a-latm");
        w02.C(tj5.g(strK2), "Not an audio MIME type: %s", strK2);
        xd9Var.b = strK2;
        xd9Var.o = jd1Var;
        xd9Var.l = lu1Var;
        xd9Var.i = 30000L;
        xd9Var.k.a(new zr9(this, i, i2, i3));
        zd9 zd9VarA = xd9Var.a();
        this.g = zd9VarA;
        this.h = SystemClock.elapsedRealtime();
        File file = this.d;
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        zd9VarA.e(yf1VarA, file.getAbsolutePath());
    }
}
