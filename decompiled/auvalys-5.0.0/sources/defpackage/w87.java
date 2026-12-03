package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class w87 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ta7 Y;
    public final /* synthetic */ int Z;

    public /* synthetic */ w87(ta7 ta7Var, int i, byte b) {
        this.X = b;
        this.Y = ta7Var;
        this.Z = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Throwable {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.Z;
        ta7 ta7Var = this.Y;
        lf1 lf1Var = (lf1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                s38.a(ta7Var, lf1Var, o42.t0(i | 1));
                break;
            case 1:
                s38.d0(ta7Var, lf1Var, o42.t0(i | 1));
                break;
            case 2:
                s38.b0(ta7Var, lf1Var, o42.t0(i | 1));
                break;
            case 3:
                s38.K(ta7Var, lf1Var, o42.t0(i | 1));
                break;
            case 4:
                s38.I(ta7Var, lf1Var, o42.t0(i | 1));
                break;
            case 5:
                s38.D(ta7Var, lf1Var, o42.t0(i | 1));
                break;
            case 6:
                s38.a0(ta7Var, lf1Var, o42.t0(i | 1));
                break;
            case 7:
                s38.a0(ta7Var, lf1Var, o42.t0(i | 1));
                break;
            case 8:
                s38.B(ta7Var, lf1Var, o42.t0(i | 1));
                break;
            case 9:
                s38.B(ta7Var, lf1Var, o42.t0(i | 1));
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                s38.b(ta7Var, lf1Var, o42.t0(i | 1));
                break;
            case DictionaryEntry.READING /* 11 */:
                s38.i(ta7Var, lf1Var, o42.t0(i | 1));
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                s38.s(ta7Var, lf1Var, o42.t0(i | 1));
                break;
            default:
                s38.a(ta7Var, lf1Var, o42.t0(i | 1));
                break;
        }
        return dj9Var;
    }
}
