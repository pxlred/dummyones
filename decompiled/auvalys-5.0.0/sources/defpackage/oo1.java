package defpackage;

import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class oo1 implements lp1, qy1, bl4, ee5, re5, gx {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ oo1(oy1 oy1Var, String str, String str2) {
        this.X = (byte) 1;
        this.h0 = oy1Var;
        this.Y = str;
        this.Z = str2;
    }

    @Override // defpackage.re5
    public void a(md5 md5Var) {
        se5 se5Var = (se5) this.Y;
        se5Var.g.p(md5Var, (ey7) this.Z, (Bundle) this.h0);
    }

    @Override // defpackage.gx
    public tk4 apply(Object obj) {
        byte b = this.X;
        Object obj2 = this.h0;
        Object obj3 = this.Z;
        Object obj4 = this.Y;
        switch (b) {
            case 5:
                tc5 tc5Var = (tc5) obj4;
                Handler handler = tc5Var.l;
                vp2 vp2Var = new vp2(tc5Var, (md5) obj3, new g0((Object) tc5Var, obj2, obj, (byte) 21));
                uy7 uy7Var = new uy7(0);
                String str = ao9.a;
                lz7 lz7Var = new lz7();
                ao9.P(handler, new yn9(lz7Var, vp2Var, uy7Var));
                return lz7Var;
            default:
                tc5 tc5Var2 = (tc5) obj4;
                md5 md5Var = (md5) obj3;
                Handler handler2 = tc5Var2.l;
                vp2 vp2Var2 = new vp2(tc5Var2, md5Var, new qm0((Object) tc5Var2, obj2, (Object) md5Var, obj, (byte) 13));
                uy7 uy7Var2 = new uy7(0);
                String str2 = ao9.a;
                lz7 lz7Var2 = new lz7();
                ao9.P(handler2, new yn9(lz7Var2, vp2Var2, uy7Var2));
                return lz7Var2;
        }
    }

    @Override // defpackage.bl4
    public void b(Object obj) {
        byte b = this.X;
        Object obj2 = this.h0;
        Object obj3 = this.Z;
        Object obj4 = this.Y;
        switch (b) {
            case 2:
                ((lh6) obj).D(((Integer) obj2).intValue(), ((zh6) ((w30) obj4).a).c.a, ((zh6) ((w30) obj3).a).c.a);
                break;
            default:
                yf1 yf1Var = ((zd9) ((tc7) obj4).Y).v;
                yf1Var.getClass();
                ((yd9) obj).c(yf1Var, (lm2) obj3, (gm2) obj2);
                break;
        }
    }

    @Override // defpackage.qy1
    public jd7 c(int i, sc9 sc9Var, int[] iArr) {
        oy1 oy1Var = (oy1) this.h0;
        String str = (String) this.Y;
        String str2 = (String) this.Z;
        cm3 cm3VarJ = fm3.j();
        for (int i2 = 0; i2 < sc9Var.a; i2++) {
            cm3VarJ.c(new py1(i, sc9Var, i2, oy1Var, iArr[i2], str, str2));
        }
        return cm3VarJ.f();
    }

    @Override // defpackage.ee5
    public void d(ld5 ld5Var, int i) {
        boolean zC;
        tc5 tc5Var = (tc5) this.Z;
        String str = (String) this.Y;
        hc5 hc5Var = (hc5) this.h0;
        synchronized (tc5Var) {
            zC = tc5Var.H.c(ld5Var, str);
        }
        if (zC) {
            ld5Var.k(i, str, hc5Var);
        }
    }

    @Override // defpackage.lp1
    public int j(byte[] bArr) {
        String str = (String) this.Y;
        String str2 = (String) this.Z;
        sy5 sy5Var = (sy5) this.h0;
        r81 r81Var = new r81((byte) 14);
        r81Var.P(str);
        r81Var.z("User-Agent", str2);
        ig5 ig5Var = po1.b;
        int length = bArr.length;
        zn9.c(bArr.length, 0L, length);
        r81Var.B("POST", new hf7(ig5Var, length, bArr));
        kg7 kg7VarE = new e77(sy5Var, r81Var.m(), false).e();
        try {
            int i = kg7VarE.h0;
            kg7VarE.close();
            return i;
        } finally {
        }
    }

    public /* synthetic */ oo1(tc5 tc5Var, String str, hc5 hc5Var) {
        this.X = (byte) 3;
        this.Z = tc5Var;
        this.Y = str;
        this.h0 = hc5Var;
    }

    public /* synthetic */ oo1(Object obj, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
    }
}
