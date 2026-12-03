package defpackage;

import android.os.Handler;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oh1 implements j23 {
    public final /* synthetic */ byte X;
    public boolean Y;
    public boolean Z;
    public Object h0;
    public Object i0;

    public oh1(String str, boolean z, boolean z2, String str2) {
        this.X = (byte) 1;
        this.h0 = str;
        this.Y = z;
        this.Z = z2;
        this.i0 = str2;
    }

    public ph1 a() {
        return new ph1(this.Y, this.Z, (String[]) this.h0, (String[]) this.i0);
    }

    public void b(g21... g21VarArr) {
        if (!this.Y) {
            qi0.n("no cipher suites for cleartext connections");
            return;
        }
        ArrayList arrayList = new ArrayList(g21VarArr.length);
        for (g21 g21Var : g21VarArr) {
            arrayList.add(g21Var.a);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        c((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public void c(String... strArr) {
        if (!this.Y) {
            qi0.n("no cipher suites for cleartext connections");
        } else if (strArr.length != 0) {
            this.h0 = (String[]) strArr.clone();
        } else {
            qi0.n("At least one cipher suite is required");
        }
    }

    public void d(bb9... bb9VarArr) {
        if (!this.Y) {
            qi0.n("no TLS versions for cleartext connections");
            return;
        }
        ArrayList arrayList = new ArrayList(bb9VarArr.length);
        for (bb9 bb9Var : bb9VarArr) {
            arrayList.add(bb9Var.X);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        f((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // defpackage.j23
    public void e(Object obj) {
        final nd5 nd5Var = (nd5) obj;
        tc5 tc5Var = ((se5) this.i0).g;
        Handler handler = tc5Var.l;
        final md5 md5Var = (md5) this.h0;
        final boolean z = this.Y;
        final boolean z2 = this.Z;
        ao9.P(handler, new vp2(tc5Var, md5Var, new Runnable() { // from class: me5
            @Override // java.lang.Runnable
            public final void run() {
                tc5 tc5Var2 = ((se5) this.X.i0).g;
                jj6 jj6Var = tc5Var2.t;
                kg5.f(jj6Var, nd5Var);
                int i = jj6Var.i();
                if (z) {
                    if (i == 1) {
                        if (jj6Var.Q0(2)) {
                            jj6Var.c();
                        }
                    } else if (i == 4 && jj6Var.Q0(4)) {
                        jj6Var.D();
                    }
                }
                boolean z3 = z2;
                if (z3 && jj6Var.Q0(1)) {
                    jj6Var.j();
                }
                SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
                for (int i2 : new int[]{31, 2}) {
                    w02.L(!false);
                    sparseBooleanArray.append(i2, true);
                }
                if (z3) {
                    w02.L(!false);
                    sparseBooleanArray.append(1, true);
                }
                w02.L(!false);
                tc5Var2.u(md5Var);
            }
        }));
    }

    public void f(String... strArr) {
        if (!this.Y) {
            qi0.n("no TLS versions for cleartext connections");
        } else if (strArr.length != 0) {
            this.i0 = (String[]) strArr.clone();
        } else {
            qi0.n("At least one TLS version is required");
        }
    }

    public String toString() {
        switch (this.X) {
            case 1:
                return "CodecInfo{type=" + (this.Y ? "Video" : "Audio").concat(this.Z ? "Decoder" : "Encoder") + ", configurationFormat=" + ((String) this.h0) + ", name=" + ((String) this.i0) + '}';
            default:
                return super.toString();
        }
    }

    public oh1() {
        this.X = (byte) 0;
        this.Y = true;
    }

    public oh1(se5 se5Var, md5 md5Var, boolean z, boolean z2) {
        this.X = (byte) 2;
        this.i0 = se5Var;
        this.h0 = md5Var;
        this.Y = z;
        this.Z = z2;
    }

    @Override // defpackage.j23
    public void i(Throwable th) {
    }
}
