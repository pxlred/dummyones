package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class fe5 implements re5 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ se5 Y;

    public /* synthetic */ fe5(se5 se5Var, l67 l67Var) {
        this.X = (byte) 2;
        this.Y = se5Var;
    }

    @Override // defpackage.re5
    public final void a(md5 md5Var) {
        byte b = this.X;
        se5 se5Var = this.Y;
        switch (b) {
            case 0:
                jj6 jj6Var = se5Var.g.t;
                String str = ao9.a;
                if (jj6Var != null && jj6Var.Q0(1)) {
                    jj6Var.e();
                    break;
                }
                break;
            case 1:
                tc5 tc5Var = se5Var.g;
                jj6 jj6Var2 = tc5Var.t;
                if (!ao9.V(jj6Var2, tc5Var.p)) {
                    if (jj6Var2 != null && jj6Var2.Q0(1)) {
                        jj6Var2.e();
                        break;
                    }
                } else {
                    ao9.B(jj6Var2);
                    break;
                }
                break;
            case 2:
                tc5 tc5Var2 = se5Var.g;
                if (tc5Var2.t.W0() != null) {
                    gg6 gg6Var = tc5Var2.e;
                    tc5Var2.C(md5Var);
                    gg6Var.getClass();
                    new uy7(-6);
                    break;
                }
                break;
            case 3:
                se5Var.g.t.S();
                break;
            case 4:
                se5Var.g.t.B();
                break;
            case 5:
                se5Var.g.t.H0();
                break;
            case 6:
                se5Var.g.g(md5Var, true);
                break;
            case 7:
                se5Var.g.t.c();
                break;
            case 8:
                se5Var.g.t.stop();
                break;
            case 9:
                se5Var.g.t.F0();
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                se5Var.g.t.c0();
                break;
            default:
                se5Var.g.t.G0();
                break;
        }
    }

    public /* synthetic */ fe5(se5 se5Var, byte b) {
        this.X = b;
        this.Y = se5Var;
    }
}
