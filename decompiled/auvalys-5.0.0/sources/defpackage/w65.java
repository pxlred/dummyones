package defpackage;

import android.os.Looper;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class w65 implements j95, n95, bl4, lb5, ee5, ui1, pf5, of5 {
    public final /* synthetic */ byte X;

    public /* synthetic */ w65(String str) {
        this.X = (byte) 20;
    }

    public static /* synthetic */ void g(int i, String str) {
        throw new IllegalStateException(str + i);
    }

    @Override // defpackage.n95
    public int a(Object obj) {
        String str = ((f95) obj).a;
        return (str.startsWith("OMX.google") || str.startsWith("c2.android")) ? 1 : 0;
    }

    @Override // defpackage.ui1
    public void accept(Object obj) {
        jj6 jj6Var = (jj6) obj;
        switch (this.X) {
            case 13:
                jj6Var.y0();
                break;
            case 14:
                jj6Var.e();
                break;
            case 15:
                jj6Var.c0();
                break;
            case 16:
                jj6Var.A0();
                break;
            case 17:
                jj6Var.H0();
                break;
            case 18:
                jj6Var.S();
                break;
            case 19:
                jj6Var.B();
                break;
            case 20:
            case 23:
            case 25:
            case 26:
            default:
                jj6Var.D();
                break;
            case 21:
                jj6Var.G0();
                break;
            case 22:
                jj6Var.F0();
                break;
            case 24:
                jj6Var.H();
                break;
            case 27:
                jj6Var.stop();
                break;
            case 28:
                jj6Var.a0();
                break;
        }
    }

    @Override // defpackage.bl4
    public void b(Object obj) {
        switch (this.X) {
            case 3:
                ((lh6) obj).s(1);
                break;
            default:
                ((lh6) obj).o(0.0f);
                break;
        }
    }

    @Override // defpackage.lb5
    public void c(db5 db5Var) {
        switch (this.X) {
            case 5:
                if (db5Var.Q0()) {
                    y95 y95Var = db5Var.a;
                    y95Var.getClass();
                    w02.L(Looper.myLooper() == y95Var.e.getLooper());
                    y95Var.d.getClass();
                    return;
                }
                return;
            case 6:
                db5Var.i.g(26, new ju1((byte) 16));
                return;
            case 7:
                y95 y95Var2 = db5Var.a;
                Objects.requireNonNull(y95Var2);
                y95Var2.X0(new ma5(y95Var2));
                return;
            default:
                throw new ClassCastException();
        }
    }

    @Override // defpackage.ee5
    public void d(ld5 ld5Var, int i) {
        switch (this.X) {
            case 9:
                ld5Var.getClass();
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ld5Var.getClass();
                break;
            default:
                ld5Var.c(i);
                break;
        }
    }

    @Override // defpackage.j95
    public List e(String str, boolean z, boolean z2) {
        return o95.e(str, z, z2);
    }

    @Override // defpackage.of5
    public void f(jj6 jj6Var, md5 md5Var, List list) {
        switch (this.X) {
            case 25:
                jj6Var.u0(list);
                break;
            default:
                jj6Var.u0(list);
                break;
        }
    }

    @Override // defpackage.pf5
    public Object i(tc5 tc5Var, md5 md5Var, int i) {
        switch (this.X) {
            case 20:
                gg6 gg6Var = tc5Var.F;
                tc5Var.C(md5Var);
                gg6Var.getClass();
                tl3 tl3Var = new tl3(de4.b(-6));
                tl3Var.a(new rc5(tc5Var, tl3Var, md5Var, (byte) 0), new qc5(tc5Var, (byte) 0));
                return tl3Var;
            default:
                gg6 gg6Var2 = tc5Var.e;
                tc5Var.C(md5Var);
                gg6Var2.getClass();
                return new tl3(new uy7(-6));
        }
    }

    public /* synthetic */ w65(byte b) {
        this.X = b;
    }

    public /* synthetic */ w65(String str, l67 l67Var) {
        this.X = (byte) 23;
    }
}
