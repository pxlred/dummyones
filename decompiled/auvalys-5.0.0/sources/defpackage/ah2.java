package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.File;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ah2 implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ ah2(byte b) {
        this.X = b;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        switch (this.X) {
            case 0:
                w86 w86Var = (w86) obj;
                um2.q(w86Var, 12.0f, 4.5f, 15.0f);
                w86Var.j(7.5f, 10.8f);
                w86Var.h(12.0f, 15.2f);
                w86Var.h(16.5f, 10.8f);
                w86Var.j(5.0f, 19.5f);
                w86Var.f(19.0f);
                return dj9.a;
            case 1:
                w86 w86Var2 = (w86) obj;
                um2.q(w86Var2, 4.5f, 16.0f, 12.5f);
                w86Var2.b(7.5f, 7.5f, false, true, 15.0f, 0.0f);
                w86Var2.m(16.0f);
                w86Var2.j(4.5f, 14.5f);
                w86Var2.f(6.5f);
                w86Var2.b(1.2f, 1.2f, false, true, 1.2f, 1.2f);
                w86Var2.m(18.8f);
                w86Var2.b(1.2f, 1.2f, false, true, -1.2f, 1.2f);
                w86Var2.f(5.7f);
                w86Var2.b(1.2f, 1.2f, false, true, -1.2f, -1.2f);
                w86Var2.c();
                w86Var2.j(19.5f, 14.5f);
                w86Var2.f(17.5f);
                w86Var2.b(1.2f, 1.2f, false, false, -1.2f, 1.2f);
                w86Var2.m(18.8f);
                w86Var2.b(1.2f, 1.2f, false, false, 1.2f, 1.2f);
                w86Var2.f(18.3f);
                w86Var2.b(1.2f, 1.2f, false, false, 1.2f, -1.2f);
                w86Var2.c();
                return dj9.a;
            case 2:
                w86 w86Var3 = (w86) obj;
                um2.w(w86Var3, 13.5f, 3.8f, 7.5f);
                w86Var3.b(1.7f, 1.7f, false, false, -1.7f, 1.7f);
                w86Var3.m(18.5f);
                w86Var3.b(1.7f, 1.7f, false, false, 1.7f, 1.7f);
                w86Var3.f(16.5f);
                w86Var3.b(1.7f, 1.7f, false, false, 1.7f, -1.7f);
                w86Var3.m(8.5f);
                w86Var3.c();
                w86Var3.j(13.5f, 3.8f);
                w86Var3.m(8.5f);
                fo0.x(w86Var3, 18.2f, 9.0f, 13.0f, 15.0f);
                w86Var3.j(9.0f, 16.5f);
                w86Var3.f(13.0f);
                return dj9.a;
            case 3:
                w86 w86Var4 = (w86) obj;
                um2.q(w86Var4, 12.0f, 5.0f, 19.0f);
                w86Var4.j(5.0f, 12.0f);
                w86Var4.f(19.0f);
                return dj9.a;
            case 4:
                w86 w86Var5 = (w86) obj;
                um2.w(w86Var5, 4.5f, 7.0f, 19.5f);
                w86Var5.j(9.5f, 7.0f);
                w86Var5.m(5.2f);
                w86Var5.b(1.0f, 1.0f, false, true, 1.0f, -1.0f);
                w86Var5.f(13.5f);
                w86Var5.b(1.0f, 1.0f, false, true, 1.0f, 1.0f);
                w86Var5.m(7.0f);
                w86Var5.j(6.5f, 7.0f);
                w86Var5.h(7.4f, 18.6f);
                w86Var5.b(1.6f, 1.6f, false, false, 1.6f, 1.4f);
                w86Var5.f(15.0f);
                w86Var5.b(1.6f, 1.6f, false, false, 1.6f, -1.4f);
                w86Var5.h(17.5f, 7.0f);
                w86Var5.j(10.2f, 10.5f);
                w86Var5.m(16.5f);
                w86Var5.j(13.8f, 10.5f);
                w86Var5.m(16.5f);
                return dj9.a;
            case 5:
                a34 a34Var = (a34) obj;
                a34Var.getClass();
                a34Var.c = true;
                a34Var.a = true;
                return dj9.a;
            case 6:
                u20 u20Var = (u20) obj;
                u20Var.getClass();
                String lowerCase = u20Var.a.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                return "m:".concat(lowerCase);
            case 7:
                s20 s20Var = (s20) obj;
                s20Var.getClass();
                return "e:".concat(s20Var.a);
            case 8:
                kh2.g(((Boolean) obj).booleanValue());
                return dj9.a;
            case 9:
                oh2 oh2Var = (oh2) obj;
                oh2Var.getClass();
                return u06.m("user:", oh2Var.a);
            case DictionaryEntry.BASE_FORM /* 10 */:
                xz7 xz7Var = (xz7) obj;
                xz7Var.getClass();
                return Integer.valueOf(xz7Var.b.ordinal());
            case DictionaryEntry.READING /* 11 */:
                xz7 xz7Var2 = (xz7) obj;
                xz7Var2.getClass();
                return Integer.valueOf(xz7Var2.d);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                File file = (File) obj;
                file.getClass();
                String absolutePath = file.getCanonicalFile().getAbsolutePath();
                absolutePath.getClass();
                return new n58(absolutePath);
            case 13:
                return dj9.a;
            case 14:
                return dj9.a;
            case 15:
                return dj9.a;
            case 16:
                return dj9.a;
            case 17:
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                z63Var.W(1);
                return dj9.a;
            case 18:
                r74 r74Var = (r74) obj;
                r74Var.getClass();
                r74Var.d();
                n92.T0(r74Var, n69.G(new g76[]{new g76(Float.valueOf(0.0f), new p81(-72057594037927936L)), new g76(Float.valueOf(0.6f), new p81(-72057594037927936L)), new g76(Float.valueOf(0.667f), new p81(p81.c(-72057594037927936L, 0.926f))), new g76(Float.valueOf(0.733f), new p81(p81.c(-72057594037927936L, 0.741f))), new g76(Float.valueOf(0.8f), new p81(p81.c(-72057594037927936L, 0.5f))), new g76(Float.valueOf(0.867f), new p81(p81.c(-72057594037927936L, 0.259f))), new g76(Float.valueOf(0.933f), new p81(p81.c(-72057594037927936L, 0.074f))), new g76(Float.valueOf(1.0f), new p81(0L))}, 0.0f, 0.0f, 14), 0L, 0L, 0.0f, null, 6, 62);
                return dj9.a;
            case 19:
                ((jn) obj).getClass();
                return new pj1(qf2.c(rw.h0(150, 0, null, 6), 0.0f, 2).a(qf2.e(rw.h0(150, 0, null, 6), 0.8f, 4)), qf2.d(rw.h0(150, 0, null, 6), 0.0f, 2).a(qf2.f(rw.h0(150, 0, null, 6), 0.8f, 4)));
            case 20:
                ((jn) obj).getClass();
                return new pj1(qf2.c(null, 0.0f, 3), qf2.d(null, 0.0f, 3));
            case 21:
                ((jn) obj).getClass();
                return new pj1(qf2.c(null, 0.0f, 3), qf2.d(null, 0.0f, 3));
            case 22:
                r02 r02Var = (r02) obj;
                r02Var.getClass();
                return Float.valueOf(r02Var.D0(16.0f));
            case 23:
                synchronized (g98.c) {
                    List list = g98.i;
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        ((h13) list.get(i)).b(obj);
                    }
                }
                return dj9.a;
            case 24:
                return dj9.a;
            case 25:
                n92.I0((n92) obj, 0L, 0L, 0L, 0.0f, null, 0, 126);
                return dj9.a;
            case 26:
                ((Integer) obj).getClass();
                return "songs";
            case 27:
                return u06.k(((Integer) obj).intValue(), "moods:");
            case 28:
                ((Integer) obj).getClass();
                return "moods";
            default:
                List list2 = ((m38) obj).b;
                list2.getClass();
                return new tt(list2, (byte) 1);
        }
    }
}
