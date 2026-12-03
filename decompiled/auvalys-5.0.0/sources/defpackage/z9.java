package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z9 extends s55 {
    public final /* synthetic */ byte v;
    public final /* synthetic */ rd1 w;
    public final /* synthetic */ String x;
    public final /* synthetic */ tt3 y;

    public /* synthetic */ z9(rd1 rd1Var, String str, tt3 tt3Var, byte b) {
        this.v = b;
        this.w = rd1Var;
        this.x = str;
        this.y = tt3Var;
    }

    public final void T(Object obj) throws Exception {
        byte b = this.v;
        tt3 tt3Var = this.y;
        String str = this.x;
        rd1 rd1Var = this.w;
        switch (b) {
            case 0:
                LinkedHashMap linkedHashMap = rd1Var.b;
                ArrayList arrayList = rd1Var.d;
                Object obj2 = linkedHashMap.get(str);
                q9 q9Var = (q9) tt3Var;
                if (obj2 == null) {
                    df5.o("Attempting to launch an unregistered ActivityResultLauncher with contract ", q9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int iIntValue = ((Number) obj2).intValue();
                arrayList.add(str);
                try {
                    rd1Var.b(iIntValue, q9Var, obj);
                    return;
                } catch (Exception e) {
                    arrayList.remove(str);
                    throw e;
                }
            default:
                LinkedHashMap linkedHashMap2 = rd1Var.b;
                ArrayList arrayList2 = rd1Var.d;
                Object obj3 = linkedHashMap2.get(str);
                if (obj3 == null) {
                    df5.o("Attempting to launch an unregistered ActivityResultLauncher with contract ", tt3Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int iIntValue2 = ((Number) obj3).intValue();
                arrayList2.add(str);
                try {
                    rd1Var.b(iIntValue2, tt3Var, obj);
                    return;
                } catch (Exception e2) {
                    arrayList2.remove(str);
                    throw e2;
                }
        }
    }
}
