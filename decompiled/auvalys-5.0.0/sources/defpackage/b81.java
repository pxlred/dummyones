package defpackage;

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class b81 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ LinkedHashMap Y;

    public /* synthetic */ b81(LinkedHashMap linkedHashMap, byte b) {
        this.X = b;
        this.Y = linkedHashMap;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        Integer numO;
        byte b = this.X;
        LinkedHashMap linkedHashMap = this.Y;
        switch (b) {
            case 0:
                return (Long) linkedHashMap.get(((xb8) obj).a);
            case 1:
                return (Long) linkedHashMap.get(((xb8) obj).a);
            default:
                String str = (String) obj;
                str.getClass();
                int iB0 = rp8.b0(str, '\t', 0, 6);
                if (iB0 > 0 && (numO = zp8.O(10, rp8.w0(str.substring(iB0 + 1), '\t'))) != null) {
                    linkedHashMap.put(str.substring(0, iB0), Integer.valueOf(v62.B(numO.intValue(), 0, 1000)));
                }
                return dj9.a;
        }
    }
}
