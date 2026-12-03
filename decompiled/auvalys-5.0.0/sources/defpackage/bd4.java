package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class bd4 implements f13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ bd4(byte b) {
        this.X = b;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return cd4.d;
            case 1:
                return cd4.e;
            case 2:
                return cd4.m;
            case 3:
                return cd4.l;
            case 4:
                return cd4.s;
            case 5:
                return cd4.b;
            case 6:
                return cd4.c;
            case 7:
                return cd4.r;
            case 8:
                return cd4.i;
            case 9:
                Map mapSingletonMap = Collections.singletonMap("library", j.r);
                mapSingletonMap.getClass();
                return q65.j0(q65.j0(mapSingletonMap, q65.i0(new g76("playlist", j.y), new g76("auto_playlist", j.z), new g76("cached", j.A), new g76("my_top", j.B), new g76("online_playlist", j.C), new g76("shared_playlist", j.D))), q65.i0(new g76("local", j.v), new g76("local_album", j.w), new g76("local_artist", j.x)));
            case DictionaryEntry.BASE_FORM /* 10 */:
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                pi4[] pi4VarArrValues = pi4.values();
                pi4VarArrValues.getClass();
                return new eg2("com.auvalys.music.feature.poster.LightColor", pi4VarArrValues);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return dj9Var;
            case 13:
                return Float.valueOf(1.0f);
            case 14:
                sw8 sw8Var = dp4.a;
                ff4 ff4Var = new ff4((byte) 14);
                gl3 gl3Var = new gl3("live_listen", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
                ff4Var.b(gl3Var);
                return gl3Var.d();
            case 15:
                sw8 sw8Var2 = dp4.a;
                ff4 ff4Var2 = new ff4((byte) 15);
                gl3 gl3Var2 = new gl3("live_crown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
                ff4Var2.b(gl3Var2);
                return gl3Var2.d();
            case 16:
                sw8 sw8Var3 = dp4.a;
                gl3 gl3Var3 = new gl3("live_follow", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
                dp4.b(gl3Var3, new ff4((byte) 16));
                return gl3Var3.d();
            case 17:
                return new ht(kt4.a);
            case 18:
                return n62.N(null);
            case 19:
                return new ht(np8.a);
            case 20:
                return new ht(lp4.a);
            case 21:
                return Float.valueOf(1.0f);
            case 22:
                sj8 sj8Var = gs4.i;
                Boolean bool = Boolean.TRUE;
                sj8Var.getClass();
                sj8Var.n(null, bool);
                return dj9Var;
            case 23:
                return Float.valueOf(0.0f);
            case 24:
                return Float.valueOf(1.0f);
            case 25:
                return dj9Var;
            case 26:
                return new ht(np8.a);
            case 27:
                nb8 nb8Var = new nb8(-72057594037927936L);
                gl3 gl3Var4 = new gl3("live_requests", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
                ArrayList arrayList = new ArrayList(32);
                arrayList.add(new d96(10.4f, 8.0f));
                arrayList.add(new h96(2.1f, 2.1f, 0.0f, true, true, 0.0f, 4.2f));
                arrayList.add(new h96(2.1f, 2.1f, 0.0f, true, true, 0.0f, -4.2f));
                arrayList.add(z86.c);
                gl3.c(gl3Var4, arrayList, 0, nb8Var, null, 0.0f, 0, 0, 0.0f, 16374);
                w86 w86Var = new w86();
                w86Var.j(12.5f, 10.1f);
                w86Var.m(3.6f);
                w86Var.d(14.1f, 4.0f, 15.5f, 4.8f, 16.1f, 6.2f);
                w86Var.j(3.8f, 13.4f);
                w86Var.f(8.1f);
                w86Var.h(9.5f, 15.6f);
                w86Var.f(14.5f);
                w86Var.h(15.9f, 13.4f);
                w86Var.f(20.2f);
                w86Var.j(3.8f, 13.4f);
                w86Var.m(17.9f);
                e96 e96Var = new e96(3.8f, 20.1f, 6.0f, 20.1f);
                ArrayList arrayList2 = w86Var.a;
                arrayList2.add(e96Var);
                w86Var.f(18.0f);
                arrayList2.add(new e96(20.2f, 20.1f, 20.2f, 17.9f));
                w86Var.m(13.4f);
                gl3.c(gl3Var4, arrayList2, 0, null, nb8Var, 1.9f, 1, 1, 0.0f, 15454);
                return gl3Var4.d();
            case 28:
                return Float.valueOf(0.0f);
            default:
                return null;
        }
    }
}
