package defpackage;

import android.view.InputDevice;
import android.view.KeyEvent;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ls7 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ ls7(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = obj2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        Object obj2 = this.Y;
        Object obj3 = this.Z;
        switch (b) {
            case 0:
                return ((vo7) obj3).b(((List) obj2).get(((Number) obj).intValue()));
            case 1:
                ((fs7) obj3).b(((List) obj2).get(((Number) obj).intValue()));
                return "item";
            case 2:
                return ((fs7) obj3).b(((List) obj2).get(((Number) obj).intValue()));
            case 3:
                ((fs7) obj3).b(((List) obj2).get(((Number) obj).intValue()));
                return "item";
            case 4:
                return ((fs7) obj3).b(((List) obj2).get(((Number) obj).intValue()));
            case 5:
                int iIntValue = ((Number) obj).intValue();
                return ((uo7) obj3).l(Integer.valueOf(iIntValue), ((List) obj2).get(iIntValue));
            case 6:
                int iIntValue2 = ((Number) obj).intValue();
                return ((uo7) obj3).l(Integer.valueOf(iIntValue2), ((List) obj2).get(iIntValue2));
            case 7:
                return ((vo7) obj3).b(((List) obj2).get(((Number) obj).intValue()));
            case 8:
                return ((gs7) obj3).b(((List) obj2).get(((Number) obj).intValue()));
            case 9:
                return ((fs7) obj3).b(((List) obj2).get(((Number) obj).intValue()));
            case DictionaryEntry.BASE_FORM /* 10 */:
                int iIntValue3 = ((Number) obj).intValue();
                return ((hs7) obj3).l(Integer.valueOf(iIntValue3), ((List) obj2).get(iIntValue3));
            case DictionaryEntry.READING /* 11 */:
                return ((vo7) obj3).b(((List) obj2).get(((Number) obj).intValue()));
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return ((vo7) obj3).b(((List) obj2).get(((Number) obj).intValue()));
            case 13:
                int iIntValue4 = ((Number) obj).intValue();
                return ((uo7) obj3).l(Integer.valueOf(iIntValue4), ((List) obj2).get(iIntValue4));
            case 14:
                int iIntValue5 = ((Number) obj).intValue();
                return ((uo7) obj3).l(Integer.valueOf(iIntValue5), ((ArrayList) obj2).get(iIntValue5));
            case 15:
                return ((fs7) obj3).b(((List) obj2).get(((Number) obj).intValue()));
            case 16:
                int iIntValue6 = ((Number) obj).intValue();
                return ((hs7) obj3).l(Integer.valueOf(iIntValue6), ((List) obj2).get(iIntValue6));
            case 17:
                return ((hg8) obj3).b(((List) obj2).get(((Number) obj).intValue()));
            case 18:
                int iIntValue7 = ((Number) obj).intValue();
                return ((mh8) obj3).l(Integer.valueOf(iIntValue7), ((List) obj2).get(iIntValue7));
            case 19:
                return ((hg8) obj3).b(((List) obj2).get(((Number) obj).intValue()));
            case 20:
                return ((hg8) obj3).b(((ArrayList) obj2).get(((Number) obj).intValue()));
            case 21:
                int iIntValue8 = ((Number) obj).intValue();
                return ((mh8) obj3).l(Integer.valueOf(iIntValue8), ((List) obj2).get(iIntValue8));
            case 22:
                int iIntValue9 = ((Number) obj).intValue();
                return ((mh8) obj3).l(Integer.valueOf(iIntValue9), ((List) obj2).get(iIntValue9));
            case 23:
                int iIntValue10 = ((Number) obj).intValue();
                return ((mh8) obj3).l(Integer.valueOf(iIntValue10), ((List) obj2).get(iIntValue10));
            case 24:
                return ((hg8) obj3).b(((ArrayList) obj2).get(((Number) obj).intValue()));
            case 25:
                return ((hg8) obj3).b(((ArrayList) obj2).get(((Number) obj).intValue()));
            case 26:
                return ((hg8) obj3).b(((ArrayList) obj2).get(((Number) obj).intValue()));
            case 27:
                int iIntValue11 = ((Number) obj).intValue();
                return ((mh8) obj3).l(Integer.valueOf(iIntValue11), ((List) obj2).get(iIntValue11));
            case 28:
                return ((mu8) obj3).b(((List) obj2).get(((Number) obj).intValue()));
            default:
                KeyEvent keyEvent = ((b54) obj).a;
                xu2 xu2Var = (xu2) obj3;
                InputDevice device = keyEvent.getDevice();
                boolean zH = false;
                if (device != null && device.supportsSource(513) && ((!device.isVirtual() || keyEvent.getSource() == 33554433) && i52.D(keyEvent) == 2 && keyEvent.getSource() != 257)) {
                    if (kl8.o(19, keyEvent)) {
                        zH = ((zu2) xu2Var).h(5, true);
                    } else if (kl8.o(20, keyEvent)) {
                        zH = ((zu2) xu2Var).h(6, true);
                    } else if (kl8.o(21, keyEvent)) {
                        zH = ((zu2) xu2Var).h(3, true);
                    } else if (kl8.o(22, keyEvent)) {
                        zH = ((zu2) xu2Var).h(4, true);
                    } else if (kl8.o(23, keyEvent)) {
                        kb8 kb8Var = ((rc4) obj2).c;
                        if (kb8Var != null) {
                            ((e02) kb8Var).b();
                        }
                        zH = true;
                    }
                }
                return Boolean.valueOf(zH);
        }
    }
}
