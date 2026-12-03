package defpackage;

import ai.onnxruntime.R;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class hg8 implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ hg8(byte b) {
        this.X = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        boolean z;
        Integer numValueOf;
        byte b = this.X;
        boolean z2 = false;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                h34 h34Var = (h34) obj;
                h34Var.getClass();
                h34 h34VarV = i52.V(h34Var, "playlistV2");
                String strX = ym8.x(ym8.f(h34VarV, "__typename"));
                if (tt3.o0(strX, "NotFound") || tt3.o0(strX, "GenericError")) {
                    throw new ug8("playlist not found", null);
                }
                if (strX != null && !strX.equals("Playlist")) {
                    throw new tg8("unexpected playlist type", null);
                }
                List listR = ym8.r(ym8.f(h34VarV, "content", "items"));
                ArrayList arrayList = new ArrayList();
                Iterator it = listR.iterator();
                int i = 0;
                while (it.hasNext()) {
                    h34 h34VarF = ym8.f((h34) it.next(), "itemV2");
                    di8 di8VarD0 = tt3.o0(ym8.x(ym8.f(h34VarF, "__typename")), "TrackResponseWrapper") ? i52.d0(ym8.f(h34VarF, "data")) : null;
                    if (di8VarD0 == null) {
                        i++;
                    }
                    if (di8VarD0 != null) {
                        arrayList.add(di8VarD0);
                    }
                }
                String strX2 = ym8.x(ym8.f(h34VarV, "name"));
                String strX3 = ym8.x(ym8.f(h34VarV, "ownerV2", "data", "name"));
                String strG0 = i52.g0(ym8.f(h34VarV, "images", "items", 0, "sources"));
                Long lU = ym8.u(ym8.f(h34VarV, "content", "totalCount"));
                return new ei8(i, listR.size(), lU != null ? Integer.valueOf((int) lU.longValue()) : null, strX2, strX3, strG0, arrayList);
            case 1:
                a34 a34Var = (a34) obj;
                a34Var.getClass();
                a34Var.c = true;
                a34Var.d = true;
                return dj9Var;
            case 2:
                kh8 kh8Var = (kh8) obj;
                kh8Var.getClass();
                return kh8Var.a;
            case 3:
                Byte b2 = (Byte) obj;
                b2.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b2}, 1));
            case 4:
                e75 e75Var = (e75) obj;
                e75Var.getClass();
                return (String) ((c75) e75Var.a()).get(1);
            case 5:
                e67 e67Var = (e67) obj;
                e67Var.getClass();
                return "fa:".concat(e67Var.a);
            case 6:
                xb8 xb8Var = (xb8) obj;
                xb8Var.getClass();
                return xb8Var.a;
            case 7:
                ((jn) obj).getClass();
                vf2 vf2VarC = qf2.c(null, 0.0f, 3);
                hg8 hg8Var = new hg8((byte) 9);
                Map map = vv9.a;
                return new pj1(vf2VarC.a(new vf2(new lf2((kn2) null, new i78(new mi0(hg8Var, (byte) 2), rw.f0(0.0f, 400.0f, new ms3(4294967297L), 1)), (pv0) null, (bp7) null, (dp9) null, (LinkedHashMap) null, 125))), qf2.d(null, 0.0f, 3).a(new zj2(new lf2((kn2) null, new i78(new mi0(new hg8((byte) 10), (byte) 5), rw.f0(0.0f, 400.0f, new ms3(4294967297L), 1)), (pv0) null, (bp7) null, (dp9) null, (LinkedHashMap) (null == true ? 1 : 0), 125))));
            case 8:
                fk6 fk6Var = (fk6) obj;
                fk6Var.getClass();
                return fk6Var.a;
            case 9:
                return Integer.valueOf(((Integer) obj).intValue() / 4);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return Integer.valueOf((-((Integer) obj).intValue()) / 4);
            case DictionaryEntry.READING /* 11 */:
                nz7 nz7Var = (nz7) obj;
                wl1.w(nz7Var, R.string.downloads_downloaded_songs, null, R.string.playback_auto_download_like, null);
                nz7Var.b(R.string.downloads_clear_all, null);
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                nz7 nz7Var2 = (nz7) obj;
                wl1.w(nz7Var2, R.string.downloads_cache_enabled, null, R.string.downloads_cache_max, null);
                nz7Var2.b(R.string.downloads_cache_clear, null);
                return dj9Var;
            case 13:
                wl1.w((nz7) obj, R.string.downloads_image_max, null, R.string.downloads_image_clear, null);
                return dj9Var;
            case 14:
                List list = (List) obj;
                list.getClass();
                return i81.J0(list);
            case 15:
                List list2 = (List) obj;
                list2.getClass();
                return i81.J0(list2);
            case 16:
                y34 y34Var = (y34) obj;
                y34Var.getClass();
                s22.b0(y34Var, "html5Preference", "HTML5_PREF_WANTS");
                return dj9Var;
            case 17:
                oc9 oc9Var = (oc9) obj;
                oc9Var.getClass();
                return oc9Var.h ? 1 : 0;
            case 18:
                xo3 xo3Var = (xo3) obj;
                xo3Var.getClass();
                return Integer.valueOf(((k67) xo3Var.b).b.ordinal());
            case 19:
                xo3 xo3Var2 = (xo3) obj;
                xo3Var2.getClass();
                return Integer.valueOf(xo3Var2.a);
            case 20:
                a34 a34Var2 = (a34) obj;
                a34Var2.getClass();
                a34Var2.c = true;
                a34Var2.d = true;
                return dj9Var;
            case 21:
                v44[] v44VarArr = uw7.a;
                vw7 vw7Var = tw7.m;
                v44 v44Var = uw7.a[6];
                Boolean bool = Boolean.TRUE;
                vw7Var.getClass();
                ((ww7) obj).a(vw7Var, bool);
                return dj9Var;
            case 22:
                ((nt8) obj).c();
                return dj9Var;
            case 23:
                return dj9Var;
            case 24:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7 rm7VarZ0 = pm7Var.z0("SELECT * FROM album WHERE savedAt IS NOT NULL");
                try {
                    int iD = d6.D(rm7VarZ0, "id");
                    int iD2 = d6.D(rm7VarZ0, "title");
                    int iD3 = d6.D(rm7VarZ0, "artistNames");
                    int iD4 = d6.D(rm7VarZ0, "artistIds");
                    int iD5 = d6.D(rm7VarZ0, "year");
                    int iD6 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD7 = d6.D(rm7VarZ0, "playlistId");
                    int iD8 = d6.D(rm7VarZ0, "songCount");
                    int iD9 = d6.D(rm7VarZ0, "savedAt");
                    int iD10 = d6.D(rm7VarZ0, "updatedAt");
                    int iD11 = d6.D(rm7VarZ0, "uploaded");
                    ArrayList arrayList2 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        String strX4 = rm7VarZ0.X(iD);
                        String strX5 = rm7VarZ0.X(iD2);
                        String strX6 = rm7VarZ0.X(iD3);
                        String strX7 = rm7VarZ0.X(iD4);
                        if (rm7VarZ0.isNull(iD5)) {
                            z = z2;
                            numValueOf = null;
                        } else {
                            z = z2;
                            numValueOf = Integer.valueOf((int) rm7VarZ0.getLong(iD5));
                        }
                        arrayList2.add(new dc(strX4, strX5, strX6, strX7, numValueOf, rm7VarZ0.isNull(iD6) ? null : rm7VarZ0.X(iD6), rm7VarZ0.isNull(iD7) ? null : rm7VarZ0.X(iD7), rm7VarZ0.isNull(iD8) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD8)), rm7VarZ0.isNull(iD9) ? null : Long.valueOf(rm7VarZ0.getLong(iD9)), rm7VarZ0.getLong(iD10), ((int) rm7VarZ0.getLong(iD11)) != 0 ? true : z));
                        z2 = z;
                    }
                    return arrayList2;
                } finally {
                }
            case 25:
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                rm7 rm7VarZ02 = pm7Var2.z0("SELECT MIN(usedAt) FROM search_query");
                try {
                    return (!rm7VarZ02.u0() || rm7VarZ02.isNull(0)) ? null : Long.valueOf(rm7VarZ02.getLong(0));
                } finally {
                }
            case 26:
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                rm7 rm7VarZ03 = pm7Var3.z0("SELECT songId, startedAt FROM play_event");
                try {
                    ArrayList arrayList3 = new ArrayList();
                    while (rm7VarZ03.u0()) {
                        arrayList3.add(new ff6(rm7VarZ03.X(0), rm7VarZ03.getLong(1)));
                    }
                    return arrayList3;
                } finally {
                }
            case 27:
                pm7 pm7Var4 = (pm7) obj;
                pm7Var4.getClass();
                rm7 rm7VarZ04 = pm7Var4.z0("SELECT id FROM song");
                try {
                    ArrayList arrayList4 = new ArrayList();
                    while (rm7VarZ04.u0()) {
                        arrayList4.add(rm7VarZ04.X(0));
                    }
                    return arrayList4;
                } finally {
                }
            case 28:
                pm7 pm7Var5 = (pm7) obj;
                pm7Var5.getClass();
                rm7 rm7VarZ05 = pm7Var5.z0("SELECT id, likedAt FROM song WHERE likedAt IS NOT NULL");
                try {
                    ArrayList arrayList5 = new ArrayList();
                    while (rm7VarZ05.u0()) {
                        arrayList5.add(new ri4(rm7VarZ05.X(0), rm7VarZ05.getLong(1)));
                    }
                    return arrayList5;
                } finally {
                }
            default:
                pm7 pm7Var6 = (pm7) obj;
                pm7Var6.getClass();
                rm7 rm7VarZ06 = pm7Var6.z0("SELECT `query` FROM search_query");
                try {
                    ArrayList arrayList6 = new ArrayList();
                    while (rm7VarZ06.u0()) {
                        arrayList6.add(rm7VarZ06.X(0));
                    }
                    return arrayList6;
                } finally {
                }
        }
    }
}
