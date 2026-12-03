package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class nd1 implements po7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nd1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.po7
    public final Bundle a() {
        g76[] g76VarArr;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bundle bundle = new Bundle();
                rd1 rd1Var = ((td1) obj).m0;
                rd1Var.getClass();
                LinkedHashMap linkedHashMap = rd1Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(rd1Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(rd1Var.g));
                return bundle;
            case 1:
                Map mapD = ((rn7) obj).d();
                Bundle bundleR0 = s38.r0((g76[]) Arrays.copyOf(new g76[0], 0));
                bundleR0.putParcelable("androidx.compose.ui.platform.DisposableSaveableStateRegistry", new z76(mapD));
                return bundleR0;
            default:
                r81 r81Var = (r81) obj;
                for (Map.Entry entry : q65.n0((LinkedHashMap) r81Var.h0).entrySet()) {
                    r81Var.M((String) entry.getKey(), ((sj8) entry.getValue()).getValue());
                }
                for (Map.Entry entry2 : q65.n0((LinkedHashMap) r81Var.Y).entrySet()) {
                    r81Var.M((String) entry2.getKey(), ((po7) entry2.getValue()).a());
                }
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) r81Var.X;
                if (linkedHashMap2.isEmpty()) {
                    g76VarArr = new g76[0];
                } else {
                    ArrayList arrayList = new ArrayList(linkedHashMap2.size());
                    for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                        arrayList.add(new g76((String) entry3.getKey(), entry3.getValue()));
                    }
                    g76VarArr = (g76[]) arrayList.toArray(new g76[0]);
                }
                return s38.r0((g76[]) Arrays.copyOf(g76VarArr, g76VarArr.length));
        }
    }
}
