package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class yv implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ wb4 Y;

    public /* synthetic */ yv(wb4 wb4Var, byte b) {
        this.X = b;
        this.Y = wb4Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        wb4 wb4Var = this.Y;
        switch (b) {
            case 0:
                return Float.valueOf(sp8.v(wb4Var));
            case 1:
                rb4 rb4Var = (rb4) i81.S0(wb4Var.j().l);
                return Boolean.valueOf(rb4Var != null && rb4Var.a >= wb4Var.j().o + (-4));
            case 2:
                return Float.valueOf(sp8.v(wb4Var));
            case 3:
                return Float.valueOf(sp8.v(wb4Var));
            case 4:
                rb4 rb4Var2 = (rb4) i81.S0(wb4Var.j().l);
                return Boolean.valueOf(rb4Var2 != null && rb4Var2.a >= wb4Var.j().o + (-4));
            case 5:
                rb4 rb4Var3 = (rb4) i81.S0(wb4Var.j().l);
                return Boolean.valueOf(rb4Var3 != null && rb4Var3.a >= wb4Var.j().o + (-3));
            case 6:
                return Float.valueOf(sp8.v(wb4Var));
            case 7:
                return Integer.valueOf(wb4Var.j().o);
            case 8:
                return Integer.valueOf(((qb4) wb4Var.f.getValue()).k);
            case 9:
                return Integer.valueOf(wb4Var.j().o);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return Integer.valueOf(wb4Var.j().l.size());
            case DictionaryEntry.READING /* 11 */:
                rb4 rb4Var4 = (rb4) i81.S0(wb4Var.j().l);
                return Boolean.valueOf(rb4Var4 != null && rb4Var4.a >= wb4Var.j().o + (-4));
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                rb4 rb4Var5 = (rb4) i81.S0(wb4Var.j().l);
                return Boolean.valueOf(rb4Var5 != null && rb4Var5.a >= wb4Var.j().o + (-3));
            case 13:
                return new g76(Integer.valueOf(wb4Var.h()), Integer.valueOf(wb4Var.i()));
            case 14:
                return Boolean.valueOf(wb4Var.j.a());
            default:
                return Float.valueOf(sp8.v(wb4Var));
        }
    }
}
