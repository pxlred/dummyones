package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class gk implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ gk(byte b) {
        this.X = b;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        rm7 rm7VarZ0;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                v44[] v44VarArr = uw7.a;
                ((ww7) obj).a(tw7.y, dj9Var);
                return dj9Var;
            case 1:
                ((Long) obj).getClass();
                return dj9Var;
            case 2:
                return dj9Var;
            case 3:
                return dj9Var;
            case 4:
                km kmVar = (km) obj;
                kmVar.getHandler().post(new gg(kmVar.y0, (byte) 3));
                return dj9Var;
            case 5:
                return dj9Var;
            case 6:
                return dj9Var;
            case 7:
                return new pj1(qf2.c(rw.h0(220, 90, null, 4), 0.0f, 2).a(qf2.e(rw.h0(220, 90, null, 4), 0.92f, 4)), qf2.d(rw.h0(90, 0, null, 6), 0.0f, 2));
            case 8:
                return obj;
            case 9:
                return null;
            case DictionaryEntry.BASE_FORM /* 10 */:
                a34 a34Var = (a34) obj;
                a34Var.getClass();
                a34Var.c = true;
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                Byte b2 = (Byte) obj;
                b2.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b2}, 1));
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 13:
                return Boolean.valueOf(!(((yo) obj) instanceof s76));
            case 14:
                qq5 qq5Var = (qq5) obj;
                if (cz4.c.c.b(qq5Var) == null) {
                    v13 v13Var = cz4.b.d;
                    e42 e42Var = (e42) cz4.a.c.b(qq5Var);
                    e42Var.getClass();
                    v13Var.l(qq5Var, e42Var == e42.Y ? gi3.Y : gi3.Z);
                }
                return dj9Var;
            case 15:
                e75 e75Var = (e75) obj;
                e75Var.getClass();
                return (String) ((c75) e75Var.a()).get(1);
            case 16:
                a34 a34Var2 = (a34) obj;
                a34Var2.getClass();
                a34Var2.c = true;
                a34Var2.d = true;
                return dj9Var;
            case 17:
                a34 a34Var3 = (a34) obj;
                a34Var3.getClass();
                a34Var3.c = true;
                return dj9Var;
            case 18:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("SELECT * FROM artist WHERE followedAt IS NOT NULL ORDER BY followedAt DESC");
                try {
                    int iD = d6.D(rm7VarZ0, "id");
                    int iD2 = d6.D(rm7VarZ0, "name");
                    int iD3 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD4 = d6.D(rm7VarZ0, "isChannel");
                    int iD5 = d6.D(rm7VarZ0, "followedAt");
                    int iD6 = d6.D(rm7VarZ0, "updatedAt");
                    int iD7 = d6.D(rm7VarZ0, "podcastChannel");
                    ArrayList arrayList = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList.add(new bu(rm7VarZ0.X(iD), rm7VarZ0.X(iD2), rm7VarZ0.isNull(iD3) ? null : rm7VarZ0.X(iD3), ((int) rm7VarZ0.getLong(iD4)) != 0, rm7VarZ0.isNull(iD5) ? null : Long.valueOf(rm7VarZ0.getLong(iD5)), rm7VarZ0.getLong(iD6), ((int) rm7VarZ0.getLong(iD7)) != 0));
                    }
                    return arrayList;
                } finally {
                }
            case 19:
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                rm7VarZ0 = pm7Var2.z0("SELECT * FROM artist WHERE followedAt IS NOT NULL AND podcastChannel = 1");
                try {
                    int iD8 = d6.D(rm7VarZ0, "id");
                    int iD9 = d6.D(rm7VarZ0, "name");
                    int iD10 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD11 = d6.D(rm7VarZ0, "isChannel");
                    int iD12 = d6.D(rm7VarZ0, "followedAt");
                    int iD13 = d6.D(rm7VarZ0, "updatedAt");
                    int iD14 = d6.D(rm7VarZ0, "podcastChannel");
                    ArrayList arrayList2 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList2.add(new bu(rm7VarZ0.X(iD8), rm7VarZ0.X(iD9), rm7VarZ0.isNull(iD10) ? null : rm7VarZ0.X(iD10), ((int) rm7VarZ0.getLong(iD11)) != 0, rm7VarZ0.isNull(iD12) ? null : Long.valueOf(rm7VarZ0.getLong(iD12)), rm7VarZ0.getLong(iD13), ((int) rm7VarZ0.getLong(iD14)) != 0));
                    }
                    return arrayList2;
                } finally {
                }
            case 20:
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                rm7VarZ0 = pm7Var3.z0("SELECT * FROM artist");
                try {
                    int iD15 = d6.D(rm7VarZ0, "id");
                    int iD16 = d6.D(rm7VarZ0, "name");
                    int iD17 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD18 = d6.D(rm7VarZ0, "isChannel");
                    int iD19 = d6.D(rm7VarZ0, "followedAt");
                    int iD20 = d6.D(rm7VarZ0, "updatedAt");
                    int iD21 = d6.D(rm7VarZ0, "podcastChannel");
                    ArrayList arrayList3 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList3.add(new bu(rm7VarZ0.X(iD15), rm7VarZ0.X(iD16), rm7VarZ0.isNull(iD17) ? null : rm7VarZ0.X(iD17), ((int) rm7VarZ0.getLong(iD18)) != 0, rm7VarZ0.isNull(iD19) ? null : Long.valueOf(rm7VarZ0.getLong(iD19)), rm7VarZ0.getLong(iD20), ((int) rm7VarZ0.getLong(iD21)) != 0));
                    }
                    return arrayList3;
                } finally {
                }
            case 21:
                pm7 pm7Var4 = (pm7) obj;
                pm7Var4.getClass();
                rm7VarZ0 = pm7Var4.z0("SELECT * FROM artist WHERE id LIKE 'local:%'");
                try {
                    int iD22 = d6.D(rm7VarZ0, "id");
                    int iD23 = d6.D(rm7VarZ0, "name");
                    int iD24 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD25 = d6.D(rm7VarZ0, "isChannel");
                    int iD26 = d6.D(rm7VarZ0, "followedAt");
                    int iD27 = d6.D(rm7VarZ0, "updatedAt");
                    int iD28 = d6.D(rm7VarZ0, "podcastChannel");
                    ArrayList arrayList4 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList4.add(new bu(rm7VarZ0.X(iD22), rm7VarZ0.X(iD23), rm7VarZ0.isNull(iD24) ? null : rm7VarZ0.X(iD24), ((int) rm7VarZ0.getLong(iD25)) != 0, rm7VarZ0.isNull(iD26) ? null : Long.valueOf(rm7VarZ0.getLong(iD26)), rm7VarZ0.getLong(iD27), ((int) rm7VarZ0.getLong(iD28)) != 0));
                    }
                    return arrayList4;
                } finally {
                }
            case 22:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return entry.getKey() + "=" + String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{entry.getValue()}, 1));
            case 23:
                Map.Entry entry2 = (Map.Entry) obj;
                entry2.getClass();
                return um2.j(((d64) entry2.getKey()).name(), "=", String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{entry2.getValue()}, 1)));
            case 24:
                return u06.k(((Integer) obj).intValue(), "ls");
            case 25:
                ((Integer) obj).getClass();
                return "song";
            case 26:
                ((Integer) obj).getClass();
                return "song";
            case 27:
                ((e94) obj).getClass();
                return new i73(o42.n(e94.b));
            case 28:
                return (px) obj;
            default:
                return Long.valueOf(Math.floorDiv(((Long) obj).longValue() + TimeZone.getDefault().getOffset(r0), 86400000L));
        }
    }
}
