package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class n07 implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ n07(byte b) {
        this.X = b;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        int i;
        int i2;
        String strX;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                r74 r74Var = (r74) obj;
                eq eqVar = r74Var.X.Y;
                long jF = eqVar.F();
                eqVar.z().i();
                try {
                    ((n85) eqVar.Y).x(-3.4028235E38f, 0.0f, Float.MAX_VALUE, Float.MAX_VALUE, 1);
                    r74Var.d();
                    return dj9Var;
                } finally {
                    wl1.t(eqVar, jF);
                }
            case 1:
                Float f = (Float) obj;
                f.getClass();
                return new b17(new um(f, mj7.n, (Object) null, 12));
            case 2:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 3:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 4:
                ww7 ww7Var = (ww7) obj;
                ww7Var.getClass();
                uw7.b(ww7Var);
                return dj9Var;
            case 5:
                ww7 ww7Var2 = (ww7) obj;
                ww7Var2.getClass();
                uw7.b(ww7Var2);
                return dj9Var;
            case 6:
                ((Long) obj).getClass();
                return dj9Var;
            case 7:
                return dj9Var;
            case 8:
                a34 a34Var = (a34) obj;
                a34Var.getClass();
                a34Var.c = true;
                a34Var.a = false;
                return dj9Var;
            case 9:
                xo3 xo3Var = (xo3) obj;
                xo3Var.getClass();
                return Integer.valueOf(((k67) xo3Var.b).b.ordinal());
            case DictionaryEntry.BASE_FORM /* 10 */:
                xo3 xo3Var2 = (xo3) obj;
                xo3Var2.getClass();
                return Integer.valueOf(xo3Var2.a);
            case DictionaryEntry.READING /* 11 */:
                a34 a34Var2 = (a34) obj;
                a34Var2.getClass();
                a34Var2.c = true;
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                String str = (String) entry.getKey();
                o87 o87Var = (o87) entry.getValue();
                return i81.Q0(r55.Z(zp8.K(str, '\t', ' '), String.valueOf(o87Var.a), o87Var.b.name(), i81.Q0(o87Var.c, "|", null, null, new n07((byte) 14), 30)), "\t", null, null, null, 62);
            case 13:
                String str2 = (String) obj;
                str2.getClass();
                return "wd:".concat(str2);
            case 14:
                String str3 = (String) obj;
                str3.getClass();
                String strReplace = str3.replace('\t', ' ');
                strReplace.getClass();
                String strReplace2 = strReplace.replace('|', '/');
                strReplace2.getClass();
                return strReplace2;
            case 15:
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                mj7.w0(n92Var, new q50(-68101482481713152L, -68101482481713152L), (Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) * 0.5f) / 373.0f, 0L, 0.0f, null, 60);
                return dj9Var;
            case 16:
                return rr5.a(((Float) obj).floatValue());
            case 17:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7 rm7VarZ0 = pm7Var.z0("SELECT * FROM recognition ORDER BY recognizedAt DESC");
                try {
                    int iD = d6.D(rm7VarZ0, "id");
                    int iD2 = d6.D(rm7VarZ0, "recognizedAt");
                    int iD3 = d6.D(rm7VarZ0, "title");
                    int iD4 = d6.D(rm7VarZ0, "artist");
                    int iD5 = d6.D(rm7VarZ0, "album");
                    int iD6 = d6.D(rm7VarZ0, "matchedVideoId");
                    int iD7 = d6.D(rm7VarZ0, "artworkUrl");
                    int iD8 = d6.D(rm7VarZ0, "artworkLargeUrl");
                    int iD9 = d6.D(rm7VarZ0, "recordLabel");
                    int iD10 = d6.D(rm7VarZ0, "released");
                    int iD11 = d6.D(rm7VarZ0, "genreName");
                    int iD12 = d6.D(rm7VarZ0, "isrcCode");
                    int iD13 = d6.D(rm7VarZ0, "appleLink");
                    int iD14 = d6.D(rm7VarZ0, "spotifyLink");
                    int iD15 = d6.D(rm7VarZ0, "shazamLink");
                    ArrayList arrayList = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        long j = rm7VarZ0.getLong(iD);
                        long j2 = rm7VarZ0.getLong(iD2);
                        String strX2 = rm7VarZ0.X(iD3);
                        String strX3 = rm7VarZ0.X(iD4);
                        String strX4 = rm7VarZ0.isNull(iD5) ? null : rm7VarZ0.X(iD5);
                        String strX5 = rm7VarZ0.isNull(iD6) ? null : rm7VarZ0.X(iD6);
                        String strX6 = rm7VarZ0.isNull(iD7) ? null : rm7VarZ0.X(iD7);
                        String strX7 = rm7VarZ0.isNull(iD8) ? null : rm7VarZ0.X(iD8);
                        String strX8 = rm7VarZ0.isNull(iD9) ? null : rm7VarZ0.X(iD9);
                        String strX9 = rm7VarZ0.isNull(iD10) ? null : rm7VarZ0.X(iD10);
                        String strX10 = rm7VarZ0.isNull(iD11) ? null : rm7VarZ0.X(iD11);
                        String strX11 = rm7VarZ0.isNull(iD12) ? null : rm7VarZ0.X(iD12);
                        String strX12 = rm7VarZ0.isNull(iD13) ? null : rm7VarZ0.X(iD13);
                        if (rm7VarZ0.isNull(iD14)) {
                            int i3 = iD;
                            i = iD15;
                            i2 = i3;
                            strX = null;
                        } else {
                            int i4 = iD;
                            i = iD15;
                            i2 = i4;
                            strX = rm7VarZ0.X(iD14);
                        }
                        int i5 = i;
                        arrayList.add(new za7(j, j2, strX2, strX3, strX4, strX5, strX6, strX7, strX8, strX9, strX10, strX11, strX12, strX, rm7VarZ0.isNull(i) ? null : rm7VarZ0.X(i)));
                        iD = i2;
                        iD15 = i5;
                    }
                    return arrayList;
                } finally {
                }
            case 18:
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                try {
                    pm7Var2.z0("DELETE FROM recognition").u0();
                    return dj9Var;
                } finally {
                }
            case 19:
                w86 w86Var = (w86) obj;
                um2.q(w86Var, 9.0f, 17.5f, 5.5f);
                w86Var.h(19.0f, 3.8f);
                w86Var.m(15.8f);
                return dj9Var;
            case 20:
                w86 w86Var2 = (w86) obj;
                w86Var2.getClass();
                w86Var2.j(6.5f, 15.0f);
                w86Var2.b(2.5f, 2.5f, true, true, 0.0f, 5.0f);
                w86Var2.b(2.5f, 2.5f, true, true, 0.0f, -5.0f);
                w86Var2.c();
                w86Var2.j(16.5f, 13.3f);
                w86Var2.b(2.5f, 2.5f, true, true, 0.0f, 5.0f);
                w86Var2.b(2.5f, 2.5f, true, true, 0.0f, -5.0f);
                w86Var2.c();
                return dj9Var;
            case 21:
                w86 w86Var3 = (w86) obj;
                w86Var3.getClass();
                w86Var3.j(4.2f, 12.0f);
                w86Var3.b(7.8f, 7.8f, true, false, 2.3f, -5.5f);
                w86Var3.j(6.5f, 3.6f);
                w86Var3.m(6.5f);
                w86Var3.f(9.4f);
                w86Var3.j(12.0f, 8.0f);
                w86Var3.m(12.3f);
                w86Var3.h(14.8f, 14.1f);
                return dj9Var;
            case 22:
                w86 w86Var4 = (w86) obj;
                um2.w(w86Var4, 4.5f, 6.5f, 19.5f);
                w86Var4.j(9.5f, 6.5f);
                w86Var4.m(4.8f);
                w86Var4.b(0.8f, 0.8f, false, true, 0.8f, -0.8f);
                w86Var4.f(13.7f);
                w86Var4.b(0.8f, 0.8f, false, true, 0.8f, 0.8f);
                w86Var4.m(6.5f);
                w86Var4.j(6.5f, 6.5f);
                w86Var4.h(7.4f, 18.6f);
                w86Var4.b(1.6f, 1.6f, false, false, 1.6f, 1.4f);
                w86Var4.f(15.0f);
                w86Var4.b(1.6f, 1.6f, false, false, 1.6f, -1.4f);
                w86Var4.h(17.5f, 6.5f);
                w86Var4.j(10.3f, 10.5f);
                w86Var4.m(16.0f);
                w86Var4.j(13.7f, 10.5f);
                w86Var4.m(16.0f);
                return dj9Var;
            case 23:
                w86 w86Var5 = (w86) obj;
                um2.w(w86Var5, 4.0f, 7.0f, 16.0f);
                w86Var5.j(4.0f, 12.0f);
                fo0.x(w86Var5, 12.0f, 4.0f, 17.0f, 9.5f);
                w86Var5.j(14.0f, 13.5f);
                w86Var5.h(20.0f, 19.5f);
                w86Var5.j(20.0f, 13.5f);
                w86Var5.h(14.0f, 19.5f);
                return dj9Var;
            case 24:
                w86 w86Var6 = (w86) obj;
                w86Var6.getClass();
                w86Var6.j(12.0f, 3.0f);
                w86Var6.b(3.2f, 3.2f, false, true, 3.2f, 3.2f);
                w86Var6.m(11.8f);
                w86Var6.b(3.2f, 3.2f, false, true, -6.4f, 0.0f);
                w86Var6.m(6.2f);
                w86Var6.b(3.2f, 3.2f, false, true, 3.2f, -3.2f);
                w86Var6.c();
                return dj9Var;
            case 25:
                w86 w86Var7 = (w86) obj;
                w86Var7.getClass();
                w86Var7.j(5.8f, 11.2f);
                w86Var7.b(6.2f, 6.2f, false, false, 12.4f, 0.0f);
                w86Var7.j(12.0f, 17.4f);
                w86Var7.m(20.5f);
                w86Var7.j(9.0f, 20.5f);
                w86Var7.f(15.0f);
                return dj9Var;
            case 26:
                za7 za7Var = (za7) obj;
                za7Var.getClass();
                return Long.valueOf(za7Var.a);
            case 27:
                ((jn) obj).getClass();
                return new pj1(qf2.c(rw.h0(180, 0, null, 6), 0.0f, 2), qf2.d(rw.h0(120, 0, null, 6), 0.0f, 2));
            case 28:
                qb7 qb7Var = (qb7) obj;
                qb7Var.getClass();
                return dd7.a(qb7Var.getClass());
            default:
                ((aj5) obj).getClass();
                return dj9Var;
        }
    }
}
