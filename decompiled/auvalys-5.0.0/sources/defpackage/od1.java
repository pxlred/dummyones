package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class od1 {
    public final /* synthetic */ td1 a;

    public /* synthetic */ od1(td1 td1Var) {
        this.a = td1Var;
    }

    public final void a(Context context) {
        context.getClass();
        td1 td1Var = this.a;
        Bundle bundleF = ((ya4) td1Var.h0.Z).F("android:support:activity-result");
        if (bundleF != null) {
            rd1 rd1Var = td1Var.m0;
            LinkedHashMap linkedHashMap = rd1Var.b;
            LinkedHashMap linkedHashMap2 = rd1Var.a;
            Bundle bundle = rd1Var.g;
            ArrayList<Integer> integerArrayList = bundleF.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = bundleF.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList == null || integerArrayList == null) {
                return;
            }
            ArrayList<String> stringArrayList2 = bundleF.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
            if (stringArrayList2 != null) {
                rd1Var.d.addAll(stringArrayList2);
            }
            Bundle bundle2 = bundleF.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            int size = stringArrayList.size();
            for (int i = 0; i < size; i++) {
                String str = stringArrayList.get(i);
                if (linkedHashMap.containsKey(str)) {
                    Integer num = (Integer) linkedHashMap.remove(str);
                    if (!bundle.containsKey(str)) {
                        eh9.T(linkedHashMap2).remove(num);
                    }
                }
                Integer num2 = integerArrayList.get(i);
                num2.getClass();
                int iIntValue = num2.intValue();
                String str2 = stringArrayList.get(i);
                str2.getClass();
                String str3 = str2;
                linkedHashMap2.put(Integer.valueOf(iIntValue), str3);
                rd1Var.b.put(str3, Integer.valueOf(iIntValue));
            }
        }
    }
}
