package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tb5 {
    public String a;
    public Uri b;
    public String c;
    public ub5 d = new ub5();
    public xb5 e = new xb5();
    public List f = Collections.EMPTY_LIST;
    public String g;
    public fm3 h;
    public sb5 i;
    public long j;
    public wc5 k;
    public zb5 l;
    public cc5 m;

    public tb5() {
        xt2 xt2Var = fm3.Y;
        this.h = jd7.i0;
        this.l = new zb5();
        this.m = cc5.d;
        this.j = -9223372036854775807L;
    }

    public final fc5 a() {
        bc5 bc5Var;
        xb5 xb5Var = this.e;
        w02.L(((Uri) xb5Var.e) == null || ((UUID) xb5Var.d) != null);
        Uri uri = this.b;
        if (uri != null) {
            String str = this.c;
            xb5 xb5Var2 = this.e;
            bc5Var = new bc5(uri, str, ((UUID) xb5Var2.d) != null ? new yb5(xb5Var2) : null, this.i, this.f, this.g, this.h, this.j);
        } else {
            bc5Var = null;
        }
        String str2 = this.a;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        ub5 ub5Var = this.d;
        ub5Var.getClass();
        wb5 wb5Var = new wb5(ub5Var);
        zb5 zb5Var = this.l;
        zb5Var.getClass();
        ac5 ac5Var = new ac5(zb5Var);
        wc5 wc5Var = this.k;
        if (wc5Var == null) {
            wc5Var = wc5.L;
        }
        return new fc5(str3, wb5Var, bc5Var, ac5Var, wc5Var, this.m);
    }
}
