package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kh4 {
    public static final kh4 a = new kh4();
    public static final List b = r55.Z(new g76("library", Integer.valueOf(R.string.look_licences_libraries)), new g76("icons", Integer.valueOf(R.string.look_licences_icons)), new g76("font", Integer.valueOf(R.string.look_licences_fonts)), new g76("data", Integer.valueOf(R.string.look_licences_data)));
    public static volatile jh4 c;

    public static jh4 c(Context context) {
        Object tg7Var;
        jh4 jh4Var = c;
        if (jh4Var != null) {
            return jh4Var;
        }
        try {
            InputStream inputStreamOpen = context.getAssets().open("licenses/NOTICES.txt");
            inputStreamOpen.getClass();
            Charset charset = cx0.a;
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, charset), 8192);
            try {
                String strH = yr8.h(bufferedReader);
                bufferedReader.close();
                InputStream inputStreamOpen2 = context.getAssets().open("licenses/index.json");
                inputStreamOpen2.getClass();
                bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen2, charset), 8192);
                try {
                    String strH2 = yr8.h(bufferedReader);
                    bufferedReader.close();
                    JSONObject jSONObject = new JSONObject(strH2);
                    JSONArray jSONArray = jSONObject.getJSONArray("components");
                    ps3 ps3VarN0 = v62.n0(0, jSONArray.length());
                    ArrayList arrayList = new ArrayList(j81.r0(ps3VarN0, 10));
                    Iterator it = ps3VarN0.iterator();
                    while (((os3) it).Z) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(((os3) it).nextInt());
                        JSONArray jSONArray2 = jSONObject2.getJSONArray("shared");
                        String string = jSONObject2.getString("id");
                        string.getClass();
                        String string2 = jSONObject2.getString("name");
                        string2.getClass();
                        String string3 = jSONObject2.getString("group");
                        string3.getClass();
                        String string4 = jSONObject2.getString("licence");
                        string4.getClass();
                        int iOptInt = jSONObject2.optInt("libraries");
                        int i = jSONObject2.getInt("start");
                        int i2 = jSONObject2.getInt("end");
                        ps3 ps3VarN02 = v62.n0(0, jSONArray2.length());
                        ArrayList arrayList2 = new ArrayList(j81.r0(ps3VarN02, 10));
                        Iterator it2 = ps3VarN02.iterator();
                        while (((os3) it2).Z) {
                            arrayList2.add(jSONArray2.getString(((os3) it2).nextInt()));
                        }
                        arrayList.add(new ih4(string, string2, string3, string4, iOptInt, i, i2, arrayList2));
                    }
                    JSONObject jSONObject3 = jSONObject.getJSONObject("texts");
                    Iterator<String> itKeys = jSONObject3.keys();
                    itKeys.getClass();
                    gx7 gx7VarA0 = nx7.a0(itKeys);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator it3 = ((pi1) gx7VarA0).iterator();
                    while (it3.hasNext()) {
                        Object next = it3.next();
                        JSONObject jSONObject4 = jSONObject3.getJSONObject((String) next);
                        linkedHashMap.put(next, v62.n0(jSONObject4.getInt("start"), jSONObject4.getInt("end")));
                    }
                    tg7Var = new jh4(strH, arrayList, linkedHashMap);
                } finally {
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        jh4 jh4Var2 = (jh4) tg7Var;
        if (jh4Var2 == null) {
            return null;
        }
        c = jh4Var2;
        return jh4Var2;
    }

    public final void a(yz7 yz7Var, lf1 lf1Var, int i) {
        il5 il5Var = il5.b;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-724217696);
        int i2 = (i & 6) == 0 ? ((i & 8) == 0 ? b33Var.g(yz7Var) : b33Var.i(yz7Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= b33Var.g(this) ? 32 : 16;
        }
        byte b2 = 0;
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            Context context = (Context) b33Var.k(ch.b);
            k76 k76Var = (k76) b33Var.k(i89.a);
            jh4 jh4Var = c;
            boolean zI = b33Var.i(context);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                objP = new hh4(context, null, b2);
                b33Var.k0(objP);
            }
            zq5 zq5VarO = i52.O(b33Var, (v13) objP, jh4Var);
            ll5 ll5VarJ0 = rr5.j0(st3.N(l68.c, st3.E(b33Var), false, 14), 0.0f, 0.0f, 0.0f, yz7Var.a.h.a(), 7);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
            ff1.l.getClass();
            do3 do3Var = p74.W0;
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, ka1VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            am7.h(0, b33Var);
            z69.b(un9.i(R.string.look_licences_intro, b33Var), rr5.j0(il5Var, 32.0f, 8.0f, 32.0f, 0.0f, 8), k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, am7.p(b33Var), b33Var, 0, 0, 131064);
            b33Var = b33Var;
            jh4 jh4Var2 = (jh4) zq5VarO.getValue();
            if (jh4Var2 != null) {
                b33Var.b0(-603557508);
                b33Var.b0(-989300562);
                for (g76 g76Var : b) {
                    b33Var.b0(-603516557);
                    String str = (String) g76Var.X;
                    int iIntValue = ((Number) g76Var.Y).intValue();
                    ArrayList arrayList = jh4Var2.b;
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        if (((ih4) obj).c.equals(str)) {
                            arrayList2.add(obj);
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        b33Var.q(false);
                    } else {
                        am7.j(Integer.valueOf(iIntValue), 0.0f, rw.Y(904028741, new cy1(arrayList2, yz7Var, (byte) 28), b33Var), b33Var, 384);
                        b33Var.q(false);
                    }
                }
                b33Var.q(false);
                z69.b(un9.i(R.string.look_licences_trademarks, b33Var), rr5.j0(il5Var, 32.0f, 20.0f, 32.0f, 0.0f, 8), k76Var.g, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).j, b33Var, 0, 0, 131064);
                b33Var = b33Var;
                b33Var.q(false);
            } else {
                b33Var.b0(-602761800);
                b33Var.q(false);
            }
            u06.x(il5Var, 48.0f, b33Var, true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new r(this, yz7Var, i, (byte) 13);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(wp7 wp7Var, lf1 lf1Var, int i) {
        wp7 wp7Var2;
        ih4 ih4Var;
        Object obj;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(809231821);
        int i2 = (b33Var.i(wp7Var) ? 4 : 2) | i;
        byte b2 = 1;
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            Context context = (Context) b33Var.k(ch.b);
            k76 k76Var = (k76) b33Var.k(i89.a);
            String str = (String) wp7Var.d.get("id");
            jh4 jh4Var = c;
            boolean zI = b33Var.i(context);
            Object objP = b33Var.P();
            boolean z = false;
            if (!zI) {
                Object obj2 = objP;
                if (objP == kf1.a) {
                    hh4 hh4Var = new hh4(context, z ? 1 : 0, b2);
                    b33Var.k0(hh4Var);
                    obj2 = hh4Var;
                }
                jh4 jh4Var2 = (jh4) i52.O(b33Var, (v13) obj2, jh4Var).getValue();
                if (jh4Var2 != null) {
                    ArrayList arrayList = jh4Var2.b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size) {
                            obj = null;
                            break;
                        }
                        obj = arrayList.get(i3);
                        i3++;
                        if (((ih4) obj).a.equals(str)) {
                            break;
                        }
                    }
                    ih4Var = (ih4) obj;
                } else {
                    ih4Var = null;
                }
                String strH = ih4Var != null ? ih4Var.b : null;
                if (strH == null) {
                    strH = um2.h(b33Var, 282711795, R.string.look_licences, b33Var, false);
                } else {
                    b33Var.b0(282711361);
                    b33Var.q(false);
                }
                wp7Var2 = wp7Var;
                mj7.d0(strH, wp7Var.f, null, rw.Y(-1679286011, new gh4(jh4Var2, ih4Var, wp7Var2, k76Var, (byte) 0), b33Var), b33Var, 3456);
            }
        } else {
            wp7Var2 = wp7Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new cy1(this, wp7Var2, i, (byte) 27);
        }
    }
}
