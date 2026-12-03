package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ju3 {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    public static gd7 a(String str, String str2, String str3) {
        Object objPutIfAbsent;
        String strQuote = Pattern.quote(str3);
        strQuote.getClass();
        String strConcat = strQuote.concat("[A-Za-z0-9-]+");
        if (str != null && str2 != null) {
            String strQuote2 = Pattern.quote(str.concat(str2));
            strQuote2.getClass();
            strConcat = um2.k("(?:https?://)?", strQuote2, "[A-Za-z0-9-]+|", strConcat);
        }
        ConcurrentHashMap concurrentHashMap = a;
        Object gd7Var = concurrentHashMap.get(strConcat);
        if (gd7Var == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(strConcat, (gd7Var = new gd7(strConcat, 0)))) != null) {
            gd7Var = objPutIfAbsent;
        }
        return (gd7) gd7Var;
    }
}
