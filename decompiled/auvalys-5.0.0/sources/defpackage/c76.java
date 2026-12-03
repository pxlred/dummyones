package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class c76 {
    public static final List a = r55.Z("versi lain", "other version");

    public static final h34 a(h34 h34Var) {
        h34Var.getClass();
        h34 h34VarF = ym8.f(h34Var, "contents", "singleColumnBrowseResultsRenderer", "tabs", 0, "tabRenderer", "content", "sectionListRenderer");
        return h34VarF == null ? ym8.f(h34Var, "contents", "twoColumnBrowseResultsRenderer", "secondaryContents", "sectionListRenderer") : h34VarF;
    }

    public static final String b(h34 h34Var) {
        String strX = ym8.x(ym8.f(h34Var, "continuations", 0, "nextContinuationData", "continuation"));
        if (strX != null) {
            return strX;
        }
        String strX2 = ym8.x(ym8.f(h34Var, "continuations", 0, "nextRadioContinuationData", "continuation"));
        if (strX2 == null) {
            h34 h34Var2 = (h34) i81.S0(ym8.r(ym8.f(h34Var, "contents")));
            strX2 = ym8.x(h34Var2 != null ? ym8.f(h34Var2, "continuationItemRenderer", "continuationEndpoint", "continuationCommand", "token") : null);
            if (strX2 == null) {
                h34 h34Var3 = (h34) i81.S0(ym8.r(ym8.f(h34Var, "items")));
                return ym8.x(h34Var3 != null ? ym8.f(h34Var3, "continuationItemRenderer", "continuationEndpoint", "continuationCommand", "token") : null);
            }
        }
        return strX2;
    }

    public static final pk6 c(h34 h34Var, String str) {
        fv fvVar;
        h34 h34Var2;
        Integer numO;
        h34Var.getClass();
        str.getClass();
        h34 h34VarF = ym8.f(h34Var, "contents", "twoColumnBrowseResultsRenderer", "tabs", 0, "tabRenderer", "content", "sectionListRenderer", "contents", 0);
        h34 h34VarF2 = ym8.f(h34VarF, "musicEditablePlaylistDetailHeaderRenderer");
        h34 h34VarF3 = ym8.f(h34VarF, "musicResponsiveHeaderRenderer");
        if (h34VarF3 == null) {
            h34 h34VarF4 = ym8.f(h34VarF2, "header", "musicResponsiveHeaderRenderer");
            h34VarF3 = h34VarF4 == null ? ym8.f(h34Var, "header", "musicDetailHeaderRenderer") : h34VarF4;
        }
        String strY = ym8.y(ym8.f(h34VarF3, "title"));
        if (strY == null && (strY = ym8.x(ym8.f(h34Var, "microformat", "microformatDataRenderer", "title"))) == null) {
            strY = "";
        }
        String str2 = strY;
        fv fvVar2 = (fv) i81.L0((ArrayList) c14.o(ym8.w(ym8.f(h34VarF3, "straplineTextOne"))).a);
        if (fvVar2 != null) {
            fvVar = fvVar2;
        } else {
            String strY2 = ym8.y(ym8.f(h34VarF3, "straplineTextOne"));
            if (strY2 != null) {
                fvVar2 = new fv(strY2, null);
                fvVar = fvVar2;
            } else {
                fvVar = null;
            }
        }
        List listR = ym8.r(ym8.f(h34Var, "contents", "twoColumnBrowseResultsRenderer", "secondaryContents", "sectionListRenderer", "contents"));
        Iterator it = listR.iterator();
        while (true) {
            if (!it.hasNext()) {
                h34Var2 = null;
                break;
            }
            h34 h34Var3 = (h34) it.next();
            h34 h34VarF5 = ym8.f(h34Var3, "musicPlaylistShelfRenderer");
            if (h34VarF5 == null) {
                h34VarF5 = ym8.f(h34Var3, "musicShelfRenderer");
            }
            if (h34VarF5 != null) {
                h34Var2 = h34VarF5;
                break;
            }
        }
        List listR2 = ym8.r(ym8.f(h34Var2, "contents"));
        ArrayList arrayList = new ArrayList();
        Iterator it2 = listR2.iterator();
        while (it2.hasNext()) {
            sp5 sp5VarA = c14.a((h34) it2.next());
            oc9 oc9Var = sp5VarA instanceof oc9 ? (oc9) sp5VarA : null;
            if (oc9Var != null) {
                arrayList.add(oc9Var);
            }
        }
        String strY3 = ym8.y(ym8.f(h34VarF3, "secondSubtitle"));
        nj6 nj6Var = new nj6(str, str2, fvVar, (List) c14.s(h34VarF3), ym8.y(ym8.f(h34VarF3, "subtitle")), false, c14.b(strY3), 32);
        String strY4 = ym8.y(ym8.f(h34VarF3, "description", "musicDescriptionShelfRenderer", "description"));
        String strB = b(h34Var2);
        if (strB == null) {
            strB = b((h34) i81.L0(listR));
        }
        String str3 = strB;
        boolean z = h34VarF2 != null;
        Integer numB = c14.b(strY3);
        if (numB == null) {
            String strX = ym8.x(ym8.f(h34Var2, "collapsedItemCount"));
            numO = strX != null ? zp8.O(10, strX) : null;
        } else {
            numO = numB;
        }
        return new pk6(nj6Var, strY4, strY3, arrayList, str3, z, numO);
    }

    public static final String d(int i, List list) {
        qy8 qy8VarQ = c14.q(ym8.f((h34) i81.M0(i, list), "tabRenderer", "endpoint"));
        my8 my8Var = qy8VarQ instanceof my8 ? (my8) qy8VarQ : null;
        if (my8Var != null) {
            return my8Var.a;
        }
        return null;
    }

    public static final ArrayList e(h34 h34Var) {
        h34Var.getClass();
        h34 h34VarA = a(h34Var);
        if (h34VarA == null) {
            h34VarA = ym8.f(h34Var, "contents", "sectionListRenderer");
        }
        List listR = ym8.r(ym8.f(h34VarA, "contents"));
        ArrayList arrayList = new ArrayList();
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            m38 m38VarF = f((h34) it.next());
            if (m38VarF != null) {
                arrayList.add(m38VarF);
            }
        }
        return arrayList;
    }

    public static final m38 f(h34 h34Var) {
        kj4 kj4Var;
        h34Var.getClass();
        h34 h34VarF = ym8.f(h34Var, "musicCarouselShelfRenderer");
        if (h34VarF == null && (h34VarF = ym8.f(h34Var, "musicShelfRenderer")) == null && (h34VarF = ym8.f(h34Var, "musicPlaylistShelfRenderer")) == null && (h34VarF = ym8.f(h34Var, "gridRenderer")) == null && (h34VarF = ym8.f(h34Var, "musicImmersiveCarouselShelfRenderer")) == null) {
            return null;
        }
        List listR = ym8.r(ym8.f(h34VarF, "contents"));
        if (listR.isEmpty()) {
            listR = ym8.r(ym8.f(h34VarF, "items"));
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            sp5 sp5VarA = c14.a((h34) it.next());
            if (sp5VarA != null) {
                arrayList.add(sp5VarA);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        h34 h34VarF2 = ym8.f(h34VarF, "header", "musicCarouselShelfBasicHeaderRenderer");
        if (h34VarF2 == null) {
            h34VarF2 = ym8.f(h34VarF, "header", "musicImmersiveCarouselShelfBasicHeaderRenderer");
        }
        h34 h34VarF3 = ym8.f(h34VarF, "header", "musicCarouselShelfBasicHeaderRenderer");
        if (h34VarF3 == null) {
            h34VarF3 = ym8.f(h34VarF, "header", "musicImmersiveCarouselShelfBasicHeaderRenderer");
        }
        String strY = ym8.y(ym8.f(h34VarF3, "title"));
        if (strY == null) {
            strY = ym8.y(ym8.f(h34VarF, "title"));
        }
        if (strY == null) {
            strY = ym8.y(ym8.f(h34Var, "gridRenderer", "header", "gridHeaderRenderer", "title"));
        }
        kj4 kj4VarK = c14.k(ym8.f(h34VarF, "header", "musicCarouselShelfBasicHeaderRenderer", "moreContentButton", "buttonRenderer", "navigationEndpoint"));
        if (kj4VarK != null) {
            kj4Var = kj4VarK;
        } else {
            kj4 kj4VarK2 = c14.k(ym8.f(h34VarF, "header", "musicCarouselShelfBasicHeaderRenderer", "title", "runs", 0, "navigationEndpoint"));
            if (kj4VarK2 == null && (kj4VarK2 = c14.k(ym8.f(h34VarF, "bottomEndpoint"))) == null) {
                kj4VarK = c14.k(ym8.f(h34VarF, "title", "runs", 0, "navigationEndpoint"));
                kj4Var = kj4VarK;
            } else {
                kj4Var = kj4VarK2;
            }
        }
        return new m38(strY, arrayList, kj4Var, b(h34VarF), ym8.y(ym8.f(h34VarF2, "strapline")), c14.r(ym8.f(h34VarF2, "thumbnail", "musicThumbnailRenderer", "thumbnail", "thumbnails")));
    }
}
