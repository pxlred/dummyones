package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class hq implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ pj8 Y;

    public /* synthetic */ hq(pj8 pj8Var, byte b) {
        this.X = b;
        this.Y = pj8Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        pj8 pj8Var = this.Y;
        switch (b) {
            case 1:
                break;
            case 2:
                List<m62> list = (List) pj8Var.getValue();
                int iG0 = r65.g0(j81.r0(list, 10));
                if (iG0 < 16) {
                    iG0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
                for (m62 m62Var : list) {
                    linkedHashMap.put(m62Var.a, o42.s0(m62Var));
                }
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                Boolean bool = (Boolean) pj8Var.getValue();
                bool.getClass();
                break;
            case 6:
                Boolean bool2 = (Boolean) pj8Var.getValue();
                bool2.getClass();
                break;
            case 7:
                dy5 dy5Var = (dy5) pj8Var.getValue();
                long j = dy5Var.a;
                break;
            case 8:
                to toVar = mv7.a;
                dy5 dy5Var2 = (dy5) pj8Var.getValue();
                long j2 = dy5Var2.a;
                break;
            case 9:
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                break;
            case DictionaryEntry.READING /* 11 */:
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                break;
            case 13:
                break;
        }
        return Float.valueOf(((Number) pj8Var.getValue()).floatValue());
    }
}
