package androidx.camera.camera2.compat.quirk;

import defpackage.bp8;
import defpackage.d57;
import defpackage.jm8;
import defpackage.ns8;
import defpackage.os8;
import defpackage.qs8;
import defpackage.rs8;
import defpackage.rt;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ExtraSupportedSurfaceCombinationsQuirk implements d57 {
    public static final ns8 a;
    public static final ns8 b;
    public static final Set c;
    public static final Set d;

    static {
        ns8 ns8Var = new ns8();
        bp8 bp8Var = rs8.e;
        os8 os8Var = os8.Z;
        bp8 bp8Var2 = rs8.e;
        qs8 qs8Var = qs8.Y;
        ns8Var.a(jm8.b(qs8Var, os8Var, bp8Var2));
        os8 os8Var2 = os8.j0;
        qs8 qs8Var2 = qs8.X;
        ns8Var.a(jm8.b(qs8Var2, os8Var2, bp8Var2));
        os8 os8Var3 = os8.q0;
        ns8Var.a(jm8.b(qs8Var, os8Var3, bp8Var2));
        a = ns8Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(jm8.b(qs8Var, os8Var, bp8Var2));
        arrayList.add(jm8.b(qs8Var, os8Var2, bp8Var2));
        arrayList.add(jm8.b(qs8Var, os8Var3, bp8Var2));
        ns8 ns8Var2 = new ns8();
        ns8Var2.a(jm8.b(qs8Var2, os8Var2, bp8Var2));
        ns8Var2.a(jm8.b(qs8Var2, os8Var, bp8Var2));
        ns8Var2.a(jm8.b(qs8Var, os8Var3, bp8Var2));
        b = ns8Var2;
        c = rt.i1(new String[]{"PIXEL 6", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO", "PIXEL 9", "PIXEL 9 PRO", "PIXEL 9 PRO XL", "PIXEL 9 PRO FOLD"});
        d = rt.i1(new String[]{"SM-S921", "SC-51E", "SCG25", "SM-S926", "SM-S928", "SC-52E", "SCG26", "SM-S931", "SM-S936", "SM-S937", "SM-S938", "SCG31", "SCG32", "SC-51F", "SC-52F"});
    }
}
