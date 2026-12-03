package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ga5 implements ab5, bl4, cl4 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ db5 Y;

    public /* synthetic */ ga5(db5 db5Var, byte b) {
        this.X = b;
        this.Y = db5Var;
    }

    @Override // defpackage.bl4
    public void b(Object obj) {
        byte b = this.X;
        db5 db5Var = this.Y;
        lh6 lh6Var = (lh6) obj;
        switch (b) {
            case 1:
                lh6Var.O(db5Var.z);
                break;
            default:
                lh6Var.O(db5Var.z);
                break;
        }
    }

    @Override // defpackage.ab5
    public void d(ph3 ph3Var, int i) {
        byte b = this.X;
        db5 db5Var = this.Y;
        switch (b) {
            case 0:
                ph3Var.R(db5Var.c, i);
                break;
            case 1:
            case 2:
            case 7:
            default:
                ph3Var.Y(db5Var.c, i);
                break;
            case 3:
                ph3Var.A(db5Var.c, i);
                break;
            case 4:
                ph3Var.V(db5Var.c, i);
                break;
            case 5:
                ph3Var.x0(db5Var.c, i);
                break;
            case 6:
                ph3Var.h(db5Var.c, i);
                break;
            case 8:
                ph3Var.t0(db5Var.c, i);
                break;
            case 9:
                ph3Var.G(db5Var.c, i);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ph3Var.x(db5Var.c, i);
                break;
            case DictionaryEntry.READING /* 11 */:
                ph3Var.z0(db5Var.c, i);
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ph3Var.p(db5Var.c, i);
                break;
            case 13:
                int iG1 = db5Var.g1();
                mb5 mb5Var = db5Var.c;
                if (iG1 < 6) {
                    ph3Var.w(mb5Var, i, 0.0f);
                    break;
                } else {
                    ph3Var.l(mb5Var, i);
                    break;
                }
            case 14:
                ph3Var.c0(db5Var.c, i);
                break;
            case 15:
                ph3Var.u(db5Var.c, i);
                break;
            case 16:
                ph3Var.e0(db5Var.c, i);
                break;
        }
    }

    @Override // defpackage.cl4
    public void g(Object obj, wq2 wq2Var) {
        ((lh6) obj).z(this.Y.a, new kh6(wq2Var));
    }
}
