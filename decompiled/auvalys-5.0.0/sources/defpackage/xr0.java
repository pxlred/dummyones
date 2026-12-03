package defpackage;

import android.app.Application;
import android.content.Context;
import android.util.ArrayMap;
import android.util.Log;
import androidx.camera.camera2.compat.quirk.PreviewUnderExposureQuirk;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xr0 implements lm9 {
    public final boolean b;
    public final b42 c;

    public xr0(Context context, boolean z) {
        context.getClass();
        this.b = z;
        this.c = b42.h.N(context);
        if ((context instanceof Application) && o32.P(4, "CXCP")) {
            Log.i("CXCP", "The provided context (" + context + ") is application scoped and will be used to infer the default display for computing the default preview size, orientation, and default aspect ratio for UseCase outputs.");
        }
        if (o32.P(3, "CXCP")) {
            Log.d("CXCP", "Created UseCaseConfigurationMap");
        }
    }

    @Override // defpackage.lm9
    public final wg1 a(km9 km9Var, int i) {
        int i2;
        int i3;
        km9Var.getClass();
        if (o32.P(3, "CXCP")) {
            Log.d("CXCP", "Creating config for " + km9Var);
        }
        mq5 mq5VarV = mq5.v();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        HashSet hashSet = new HashSet();
        mq5 mq5VarV2 = mq5.v();
        ArrayList arrayList = new ArrayList();
        br5 br5VarA = br5.a();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int iOrdinal = km9Var.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            i2 = 1;
        } else if (iOrdinal != 3) {
            if (iOrdinal != 4 && iOrdinal != 5) {
                k91.d();
                return null;
            }
            i2 = 1;
        } else {
            i2 = w12.a().b(PreviewUnderExposureQuirk.class) != null ? 1 : 3;
        }
        i30 i30Var = im9.N;
        ArrayList arrayList5 = new ArrayList(linkedHashSet);
        ArrayList arrayList6 = new ArrayList(arrayList2);
        ArrayList arrayList7 = new ArrayList(arrayList3);
        ArrayList arrayList8 = new ArrayList(arrayList4);
        ArrayList arrayList9 = new ArrayList(hashSet);
        k26 k26VarM = k26.m(mq5VarV2);
        ArrayList arrayList10 = new ArrayList(arrayList);
        rx8 rx8Var = rx8.b;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = br5VarA.a;
        for (String str : arrayMap2.keySet()) {
            arrayMap.put(str, arrayMap2.get(str));
            arrayList6 = arrayList6;
        }
        mq5VarV.y(i30Var, new ly7(arrayList5, arrayList6, arrayList7, arrayList8, new ut0(arrayList9, k26VarM, i2, arrayList10, new rx8(arrayMap)), null, null, 0, null));
        HashSet hashSet2 = new HashSet();
        mq5 mq5VarV3 = mq5.v();
        ArrayList arrayList11 = new ArrayList();
        ArrayMap arrayMap3 = br5.a().a;
        int iOrdinal2 = km9Var.ordinal();
        if (iOrdinal2 == 0) {
            i3 = i == 2 ? 5 : 2;
        } else if (iOrdinal2 == 1 || iOrdinal2 == 2) {
            i3 = 1;
        } else if (iOrdinal2 != 3) {
            if (iOrdinal2 != 4 && iOrdinal2 != 5) {
                k91.d();
                return null;
            }
            i3 = 1;
        } else {
            i3 = w12.a().b(PreviewUnderExposureQuirk.class) != null ? 1 : 3;
        }
        i30 i30Var2 = im9.O;
        ArrayList arrayList12 = new ArrayList(hashSet2);
        k26 k26VarM2 = k26.m(mq5VarV3);
        ArrayList arrayList13 = new ArrayList(arrayList11);
        rx8 rx8Var2 = rx8.b;
        ArrayMap arrayMap4 = new ArrayMap();
        for (String str2 : arrayMap3.keySet()) {
            arrayMap4.put(str2, arrayMap3.get(str2));
        }
        mq5VarV.y(i30Var2, new ut0(arrayList12, k26VarM2, i3, arrayList13, new rx8(arrayMap4)));
        mq5VarV.y(im9.Q, km9Var == km9.X ? vr0.b : tr0.a);
        mq5VarV.y(im9.P, ur0.a);
        km9 km9Var2 = km9.Y;
        b42 b42Var = this.c;
        if (km9Var == km9Var2 && !this.b) {
            mq5VarV.y(gk3.z, b42Var.c());
        }
        i30 i30Var3 = gk3.u;
        ww1 ww1Var = b42.h;
        mq5VarV.y(i30Var3, Integer.valueOf(b42Var.b(true).getRotation()));
        return k26.m(mq5VarV);
    }
}
