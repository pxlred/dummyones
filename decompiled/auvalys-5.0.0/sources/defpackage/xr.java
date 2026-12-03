package defpackage;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class xr {
    public static final Set a = rt.i1(new String[]{"music.apple.com", "embed.music.apple.com", "geo.music.apple.com"});
    public static final gd7 b = new gd7("^pl\\.[A-Za-z0-9._-]+$");
    public static final gd7 c = new gd7("^[0-9]+$");
    public static final gd7 d = new gd7("^[A-Za-z]{2}$");

    public static ms a(String str) {
        Object tg7Var;
        String lowerCase;
        String host;
        String lowerCase2;
        Object objPrevious;
        String str2;
        Object objPrevious2;
        try {
            tg7Var = new URI(rp8.D0(str).toString());
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        URI uri = (URI) tg7Var;
        if (uri != null) {
            Set setI1 = rt.i1(new String[]{"http", "https"});
            String scheme = uri.getScheme();
            if (scheme != null) {
                lowerCase = scheme.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            if (i81.D0(setI1, lowerCase) && uri.getRawUserInfo() == null && (host = uri.getHost()) != null) {
                String lowerCase3 = host.toLowerCase(Locale.ROOT);
                lowerCase3.getClass();
                if (a.contains(lowerCase3)) {
                    String path = uri.getPath();
                    if (path == null) {
                        path = "";
                    }
                    int i = 0;
                    List listR0 = rp8.r0(path, new char[]{'/'});
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listR0) {
                        if (((String) obj).length() > 0) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    if (arrayList2.isEmpty() || !d.d((CharSequence) arrayList2.get(0))) {
                        lowerCase2 = "us";
                    } else {
                        lowerCase2 = ((String) arrayList2.remove(0)).toLowerCase(Locale.ROOT);
                        lowerCase2.getClass();
                    }
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size) {
                            i = -1;
                            break;
                        }
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        String str3 = (String) obj2;
                        if (zp8.G(str3, "playlist") || zp8.G(str3, "album")) {
                            break;
                        }
                        i++;
                    }
                    if (i >= 0) {
                        wr wrVar = zp8.G((String) arrayList2.get(i), "playlist") ? wr.PLAYLIST : wr.ALBUM;
                        List listSubList = arrayList2.subList(i + 1, arrayList2.size());
                        int iOrdinal = wrVar.ordinal();
                        if (iOrdinal == 0) {
                            ListIterator listIterator = listSubList.listIterator(listSubList.size());
                            while (true) {
                                if (!listIterator.hasPrevious()) {
                                    objPrevious = null;
                                    break;
                                }
                                objPrevious = listIterator.previous();
                                if (b.d((String) objPrevious)) {
                                    break;
                                }
                            }
                            str2 = (String) objPrevious;
                        } else {
                            if (iOrdinal != 1) {
                                k91.d();
                                return null;
                            }
                            ListIterator listIterator2 = listSubList.listIterator(listSubList.size());
                            while (true) {
                                if (!listIterator2.hasPrevious()) {
                                    objPrevious2 = null;
                                    break;
                                }
                                objPrevious2 = listIterator2.previous();
                                if (c.d((String) objPrevious2)) {
                                    break;
                                }
                            }
                            str2 = (String) objPrevious2;
                        }
                        if (str2 != null) {
                            return new ms(wrVar, str2, lowerCase2);
                        }
                    }
                }
            }
        }
        return null;
    }
}
