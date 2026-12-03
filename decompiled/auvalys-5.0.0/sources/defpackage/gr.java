package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class gr implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ th6 Y;

    public /* synthetic */ gr(th6 th6Var, byte b) {
        this.X = b;
        this.Y = th6Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        th6 th6Var = this.Y;
        switch (b) {
            case 0:
                th6Var.getClass();
                th6.r(th6Var, "auvalys.STOP_CLEAR", null, null, 6);
                return dj9Var;
            case 1:
                th6Var.getClass();
                th6.r(th6Var, "auvalys.RETRY", null, null, 6);
                return dj9Var;
            case 2:
                th6Var.v(8000L, new vg6((byte) 6));
                return dj9Var;
            case 3:
                th6Var.v(4000L, new vg6((byte) 8));
                return dj9Var;
            case 4:
                m52.K(th6Var);
                return dj9Var;
            case 5:
                y95 y95VarB = th6Var.b();
                if (y95VarB == null || !(y95VarB.i() == 1 || y95VarB.i() == 4)) {
                    th6Var.g();
                } else {
                    y95VarB.c();
                    y95VarB.F0();
                    y95VarB.j();
                }
                return dj9Var;
            case 6:
                th6Var.v(8000L, new vg6((byte) 7));
                return dj9Var;
            case 7:
                th6Var.g();
                lq4.s();
                return dj9Var;
            case 8:
                th6Var.g();
                bq bqVar = lq4.a;
                lq4.s();
                return dj9Var;
            case 9:
                th6Var.g();
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                y95 y95VarB2 = th6Var.b();
                if (y95VarB2 == null || (y95VarB2.K0() <= 3000 && y95VarB2.J())) {
                    th6Var.v(4000L, new vg6((byte) 8));
                } else {
                    y95VarB2.P(0L);
                }
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                th6Var.u();
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                th6Var.g();
                return dj9Var;
            case 13:
                m52.K(th6Var);
                return dj9Var;
            case 14:
                return th6Var.b();
            case 15:
                return th6Var.b();
            case 16:
                th6Var.getClass();
                th6.r(th6Var, "auvalys.UNDO_REMOVE", null, null, 6);
                return dj9Var;
            case 17:
                th6Var.getClass();
                th6.r(th6Var, "auvalys.UNDO_REMOVE", null, null, 6);
                return dj9Var;
            case 18:
                return th6Var.b();
            default:
                th6Var.v(8000L, new vg6((byte) 7));
                return dj9Var;
        }
    }
}
