package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ka5 implements ab5, bl4 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ db5 Y;
    public final /* synthetic */ int Z;

    public /* synthetic */ ka5(db5 db5Var, int i, byte b) {
        this.X = b;
        this.Y = db5Var;
        this.Z = i;
    }

    @Override // defpackage.bl4
    public void b(Object obj) {
        byte b = this.X;
        int i = this.Z;
        db5 db5Var = this.Y;
        lh6 lh6Var = (lh6) obj;
        switch (b) {
            case 1:
                lh6Var.B(i, db5Var.q.u);
                break;
            case 2:
                lh6Var.B(i, db5Var.q.u);
                break;
            case 3:
                lh6Var.B(i, db5Var.q.u);
                break;
            case 4:
            case 6:
            case 7:
            default:
                lh6Var.B(i, db5Var.q.u);
                break;
            case 5:
                lh6Var.B(i, db5Var.q.u);
                break;
            case 8:
                lh6Var.B(i, db5Var.q.u);
                break;
        }
    }

    @Override // defpackage.ab5
    public void d(ph3 ph3Var, int i) {
        byte b = this.X;
        int i2 = this.Z;
        db5 db5Var = this.Y;
        switch (b) {
            case 0:
                ph3Var.J(db5Var.c, i, i2);
                break;
            case 4:
                ph3Var.F(db5Var.c, i, i2);
                break;
            case 6:
                ph3Var.A0(db5Var.c, i, i2);
                break;
            case 7:
                ph3Var.o0(db5Var.c, i, i2);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ph3Var.d0(db5Var.c, i, i2);
                break;
            default:
                ph3Var.N(db5Var.c, i, i2);
                break;
        }
    }
}
