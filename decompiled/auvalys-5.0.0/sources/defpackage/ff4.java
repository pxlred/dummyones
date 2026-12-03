package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ff4 implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ ff4(byte b) {
        this.X = b;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        kk7 kk7Var;
        byte b = this.X;
        byte b2 = 2;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                ((Integer) obj).getClass();
                return "artist";
            case 1:
                ((Integer) obj).getClass();
                return "album";
            case 2:
                ((Integer) obj).getClass();
                return "playlist";
            case 3:
                ((Integer) obj).getClass();
                return "song";
            case 4:
                ((e94) obj).getClass();
                return new i73(o42.n(e94.b));
            case 5:
                String str = (String) obj;
                str.getClass();
                return Long.valueOf(rp8.e0(str) ? 0L : 300L);
            case 6:
                String str2 = (String) obj;
                str2.getClass();
                gd7 gd7Var = fq4.a;
                return fq4.b(4, null, "mod.reports", str2);
            case 7:
                xo4 xo4Var = (xo4) obj;
                xo4Var.getClass();
                return Boolean.valueOf(xo4Var instanceof ro4);
            case 8:
                String str3 = (String) obj;
                str3.getClass();
                y34 y34Var = new y34();
                s22.b0(y34Var, "t", "chat.send");
                s22.b0(y34Var, "ch", "global");
                s22.Z(y34Var, "invite", Boolean.TRUE);
                s22.b0(y34Var, "n", rp8.A0(32, str3));
                return y34Var.a().toString();
            case 9:
                ix0 ix0Var = (ix0) obj;
                ix0Var.getClass();
                return ix0Var.a.a;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ix0 ix0Var2 = (ix0) obj;
                ix0Var2.getClass();
                int iOrdinal = ix0Var2.c.ordinal();
                if (iOrdinal == 0) {
                    return ix0Var2.b ? "own" : "other";
                }
                if (iOrdinal == 1) {
                    return "jumbo";
                }
                if (iOrdinal == 2) {
                    return "invite";
                }
                k91.d();
                return null;
            case DictionaryEntry.READING /* 11 */:
                pr4 pr4Var = (pr4) obj;
                pr4Var.getClass();
                return pr4Var.a.a;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                g9 g9Var = (g9) obj;
                g9Var.getClass();
                if (gs4.c.getValue() != null) {
                    kk7Var = new kk7("live.room");
                } else {
                    Map mapSingletonMap = Collections.singletonMap("start", "1");
                    mapSingletonMap.getClass();
                    kk7Var = new kk7("live", mapSingletonMap);
                }
                u6 u6Var = u6.a;
                u6.c(g9Var.b, new ra4(g9Var, kk7Var, (byte) 14), true);
                return dj9Var;
            case 13:
                a34 a34Var = (a34) obj;
                a34Var.getClass();
                a34Var.c = true;
                a34Var.b = false;
                a34Var.e = true;
                a34Var.a = true;
                return dj9Var;
            case 14:
                gl3 gl3Var = (gl3) obj;
                gl3Var.getClass();
                nb8 nb8Var = new nb8(-72057594037927936L);
                ArrayList arrayList = new ArrayList(32);
                arrayList.add(new d96(12.0f, 10.0f));
                arrayList.add(new h96(2.0f, 2.0f, 0.0f, true, true, 0.0f, 4.0f));
                arrayList.add(new h96(2.0f, 2.0f, 0.0f, true, true, 0.0f, -4.0f));
                arrayList.add(z86.c);
                gl3.c(gl3Var, arrayList, 0, nb8Var, null, 0.0f, 0, 0, 4.0f, 14336);
                sw8 sw8Var = dp4.a;
                dp4.b(gl3Var, new ff4((byte) 17));
                return dj9Var;
            case 15:
                gl3 gl3Var2 = (gl3) obj;
                gl3Var2.getClass();
                nb8 nb8Var2 = new nb8(-72057594037927936L);
                nb8 nb8Var3 = new nb8(-72057594037927936L);
                ArrayList arrayList2 = new ArrayList(32);
                arrayList2.add(new d96(3.5f, 8.0f));
                arrayList2.add(new c96(8.0f, 12.0f));
                arrayList2.add(new c96(12.0f, 5.0f));
                arrayList2.add(new c96(16.0f, 12.0f));
                arrayList2.add(new c96(20.5f, 8.0f));
                arrayList2.add(new c96(18.5f, 18.0f));
                arrayList2.add(new b96(5.5f));
                arrayList2.add(z86.c);
                gl3.c(gl3Var2, arrayList2, 0, nb8Var2, nb8Var3, 1.2f, 0, 1, 4.0f, 14336);
                return dj9Var;
            case 16:
                w86 w86Var = (w86) obj;
                w86Var.getClass();
                w86Var.j(19.0f, 12.0f);
                w86Var.b(7.0f, 7.0f, true, true, -2.05f, -4.95f);
                w86Var.j(19.0f, 4.5f);
                w86Var.m(8.5f);
                w86Var.f(15.0f);
                return dj9Var;
            case 17:
                w86 w86Var2 = (w86) obj;
                w86Var2.getClass();
                w86Var2.j(8.2f, 8.2f);
                w86Var2.b(5.4f, 5.4f, false, false, 0.0f, 7.6f);
                w86Var2.j(15.8f, 8.2f);
                w86Var2.b(5.4f, 5.4f, false, true, 0.0f, 7.6f);
                w86Var2.j(5.2f, 5.2f);
                w86Var2.b(9.6f, 9.6f, false, false, 0.0f, 13.6f);
                w86Var2.j(18.8f, 5.2f);
                w86Var2.b(9.6f, 9.6f, false, true, 0.0f, 13.6f);
                return dj9Var;
            case 18:
                np4 np4Var = (np4) obj;
                np4Var.getClass();
                return Long.valueOf(np4Var.d);
            case 19:
                np4 np4Var2 = (np4) obj;
                np4Var2.getClass();
                return np4Var2.a;
            case 20:
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                z63Var.e(18.0f);
                return dj9Var;
            case 21:
                np4 np4Var3 = (np4) obj;
                np4Var3.getClass();
                return np4Var3.a;
            case 22:
                ((np4) obj).getClass();
                return 0;
            case 23:
                z63 z63Var2 = (z63) obj;
                z63Var2.getClass();
                z63Var2.e(18.0f);
                return dj9Var;
            case 24:
                ((y34) obj).getClass();
                return dj9Var;
            case 25:
                mt4 mt4Var = (mt4) obj;
                mt4Var.getClass();
                return mt4Var.a;
            case 26:
                fk6 fk6Var = (fk6) obj;
                fk6Var.getClass();
                return fk6Var.a;
            case 27:
                jn jnVar = (jn) obj;
                jnVar.getClass();
                boolean z = jnVar.d() != null;
                zg9 zg9VarH0 = rw.h0(260, 0, null, 6);
                x10 x10Var = new x10((byte) 11, z);
                o22 o22Var = qf2.a;
                return new pj1(new vf2(new lf2((kn2) null, new i78(new mi0(x10Var, b2), zg9VarH0), (pv0) null, (bp7) null, (dp9) null, (LinkedHashMap) null, 125)).a(qf2.c(rw.h0(220, 0, null, 6), 0.0f, 2)), qf2.d(rw.h0(120, 0, null, 6), 0.0f, 2));
            case 28:
                String str4 = (String) obj;
                str4.getClass();
                gd7 gd7Var2 = fq4.a;
                return fq4.b(4, null, "room.code", str4);
            default:
                xo4 xo4Var2 = (xo4) obj;
                xo4Var2.getClass();
                return Boolean.valueOf(xo4Var2 instanceof to4);
        }
    }
}
