package defpackage;

import android.util.Log;
import androidx.camera.camera2.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cn2 {
    public static final gd7 c = new gd7("^(([a-zA-Z0-9]+)=)?([a-zA-Z0-9_]+:[a-zA-Z0-9_]+)(,\\s*[a-zA-Z0-9_]+:[a-zA-Z0-9_]+)*$");
    public final ExtraSupportedSurfaceCombinationsQuirk a = (ExtraSupportedSurfaceCombinationsQuirk) w12.a().b(ExtraSupportedSurfaceCombinationsQuirk.class);
    public final List b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00a7 A[EDGE_INSN: B:101:0x00a7->B:24:0x00a7 BREAK  A[LOOP:5: B:40:0x0133->B:63:0x01e2], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01e2 A[LOOP:5: B:40:0x0133->B:63:0x01e2, LOOP_END] */
    /* JADX WARN: Type inference failed for: r0v39, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [ge2] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public cn2(String str) {
        ?? arrayList;
        String string;
        String string2;
        ArrayList arrayList2;
        int i;
        bn2 bn2Var;
        String str2;
        Locale locale;
        qs8 qs8VarValueOf;
        rs8 rs8VarB;
        if (str == null || str.length() == 0) {
            arrayList = ge2.X;
        } else {
            int i2 = 6;
            List listS0 = rp8.s0(str, new String[]{"|"}, 6);
            int i3 = 10;
            ArrayList arrayList3 = new ArrayList(j81.r0(listS0, 10));
            Iterator it = listS0.iterator();
            while (it.hasNext()) {
                um2.u((String) it.next(), arrayList3);
            }
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList3.size();
            ?? r6 = 0;
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList3.get(i4);
                i4++;
                if (((String) obj).length() > 0) {
                    arrayList4.add(obj);
                }
            }
            arrayList = new ArrayList();
            int size2 = arrayList4.size();
            int i5 = 0;
            while (i5 < size2) {
                int i6 = i5 + 1;
                String str3 = (String) arrayList4.get(i5);
                if (c.d(str3)) {
                    if (rp8.R(str3, "=", r6)) {
                        ?? S0 = rp8.s0(str3, new String[]{"="}, 2);
                        string2 = rp8.D0((String) S0.get(r6)).toString();
                        string = rp8.D0((String) S0.get(1)).toString();
                    } else {
                        string = str3;
                        string2 = null;
                    }
                    List listS02 = rp8.s0(string, new String[]{","}, i2);
                    ArrayList arrayList5 = new ArrayList(j81.r0(listS02, i3));
                    Iterator it2 = listS02.iterator();
                    while (it2.hasNext()) {
                        um2.u((String) it2.next(), arrayList5);
                    }
                    ArrayList arrayList6 = new ArrayList();
                    int size3 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size3) {
                        Object obj2 = arrayList5.get(i7);
                        i7++;
                        if (((String) obj2).length() > 0) {
                            arrayList6.add(obj2);
                        }
                    }
                    ArrayList arrayList7 = new ArrayList(j81.r0(arrayList6, i3));
                    int size4 = arrayList6.size();
                    int i8 = 0;
                    while (true) {
                        if (i8 < size4) {
                            int i9 = i8 + 1;
                            String str4 = (String) arrayList6.get(i8);
                            List listS03 = rp8.s0(str4, new String[]{":"}, 6);
                            arrayList2 = arrayList4;
                            ArrayList arrayList8 = arrayList6;
                            if (listS03.size() != 2) {
                                if (o32.P(6, "CXCP")) {
                                    Log.e("CXCP", u06.o("Invalid surface config format '", str4, "' in '", str3, "'."));
                                }
                                i = size2;
                            } else {
                                try {
                                    String string3 = rp8.D0((String) listS03.get(0)).toString();
                                    locale = Locale.US;
                                    locale.getClass();
                                    String upperCase = string3.toUpperCase(locale);
                                    upperCase.getClass();
                                    qs8VarValueOf = qs8.valueOf(upperCase);
                                    i = size2;
                                } catch (Exception e) {
                                    e = e;
                                    i = size2;
                                }
                                try {
                                    String upperCase2 = rp8.D0((String) listS03.get(1)).toString().toUpperCase(locale);
                                    upperCase2.getClass();
                                    os8 os8VarValueOf = os8.valueOf(upperCase2);
                                    bp8 bp8Var = rs8.e;
                                    rs8VarB = jm8.b(qs8VarValueOf, os8VarValueOf, rs8.e);
                                } catch (Exception e2) {
                                    e = e2;
                                    if (o32.P(6, "CXCP")) {
                                        dg2 dg2Var = os8.w0;
                                        StringBuilder sbO = um2.o("Failed to parse config '", str4, "' in '", str3, "'. Valid types: ");
                                        sbO.append(qs8.k0);
                                        sbO.append(", Valid sizes: ");
                                        sbO.append(dg2Var);
                                        Log.e("CXCP", sbO.toString(), e);
                                    }
                                    rs8VarB = null;
                                    if (rs8VarB == null) {
                                    }
                                }
                                if (rs8VarB == null) {
                                    break;
                                }
                                arrayList7.add(rs8VarB);
                                i8 = i9;
                                arrayList4 = arrayList2;
                                arrayList6 = arrayList8;
                                size2 = i;
                            }
                            rs8VarB = null;
                            if (rs8VarB == null) {
                            }
                        } else {
                            arrayList2 = arrayList4;
                            i = size2;
                            if (arrayList7.isEmpty()) {
                                break;
                            }
                            ns8 ns8Var = new ns8();
                            int size5 = arrayList7.size();
                            int i10 = 0;
                            while (i10 < size5) {
                                Object obj3 = arrayList7.get(i10);
                                i10++;
                                ns8Var.a((rs8) obj3);
                            }
                            if (o32.P(4, "CXCP")) {
                                if (string2 != null) {
                                    str2 = " for camera " + ((Object) string2);
                                } else {
                                    str2 = "";
                                }
                                Log.i("CXCP", "Parsed extra surface combination '" + ((Object) string) + "'" + str2);
                            }
                            bn2Var = new bn2(string2, ns8Var);
                        }
                    }
                } else {
                    if (o32.P(i2, "CXCP")) {
                        Log.e("CXCP", "Invalid surface combination format: '" + str3 + "'");
                    }
                    arrayList2 = arrayList4;
                    i = size2;
                }
                bn2Var = null;
                if (bn2Var != null) {
                    arrayList.add(bn2Var);
                }
                i5 = i6;
                arrayList4 = arrayList2;
                size2 = i;
                i2 = 6;
                i3 = 10;
                r6 = 0;
            }
        }
        this.b = arrayList;
    }
}
