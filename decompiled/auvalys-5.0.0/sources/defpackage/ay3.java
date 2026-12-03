package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ay3 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ zq5 Y;

    public /* synthetic */ ay3(zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = zq5Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.Y;
        switch (b) {
            case 0:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 1:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 2:
                Iterable iterable = (List) zq5Var.getValue();
                if (iterable == null) {
                    iterable = ge2.X;
                }
                ArrayList arrayList = new ArrayList(j81.r0(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(n72.d0((xb8) it.next()));
                }
                break;
            case 3:
                zq5Var.setValue(null);
                break;
            case 4:
                zq5Var.setValue(null);
                break;
            case 5:
                zq5Var.setValue(null);
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case DictionaryEntry.READING /* 11 */:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                zq5Var.setValue(null);
                break;
            case 13:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 14:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 15:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 16:
                zq5Var.setValue(null);
                break;
            case 17:
                zq5Var.setValue(null);
                break;
            case 18:
                zq5Var.setValue(null);
                break;
            case 19:
                zq5Var.setValue(null);
                break;
            case 20:
                zq5Var.setValue(null);
                break;
            case 21:
                zq5Var.setValue(null);
                break;
            case 22:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 23:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 24:
                zq5Var.setValue(null);
                break;
            case 25:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 26:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 27:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 28:
                zq5Var.setValue(null);
                break;
            default:
                zq5Var.setValue(null);
                break;
        }
        return dj9Var;
    }
}
