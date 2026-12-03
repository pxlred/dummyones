package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class wo1 {
    public static final gd7 a = new gd7("^\\s*at\\s+[\\w.$<>\\-/]+\\((?:Native Method|Unknown Source|[\\w$.\\-:<> /]{0,200})\\)\\s*$");
    public static final gd7 b = new gd7("^\\s*\\.\\.\\. (?:\\d+ (?:more|common frames omitted)|\\[cut\\] \\.\\.\\.)\\s*$");
    public static final gd7 c = new gd7("^(\\s*(?:Caused by: |Suppressed: )?)([A-Za-z_$][\\w$]*(?:\\.[A-Za-z_$][\\w$]*)*)(?:: (.*))?$");
    public static final gd7 d = new gd7("^([a-z][a-z0-9_]*(?:\\.[a-z][a-z0-9_]*)+\\.[A-Z][\\w$]*)(?:: (.*))?$");
    public static final gd7 e = new gd7("<path>(?:\\.[A-Za-z0-9]{1,5})?|content://<uri>|\\[(?:removed|ip|hex|b64|jwt|email|cut|text removed)\\]");
    public static final List f = r55.Z(new gd7("^Attempt to (?:invoke (?:virtual|interface|direct|static) method|read from field|write to field) '[\\w.$<>\\[\\];/(), \\-]{1,200}' on a null object reference$"), new gd7("^Attempt to (?:get length of|read from|write to) null array$"), new gd7("^lateinit property [A-Za-z_]\\w* has not been initialized$"), new gd7("^Parameter specified as non-null is null: method [\\w.$<>]+, parameter [\\w$]+$"), new gd7("^[\\w.$]+(?:\\(\\))? must not be null$"), new gd7("^(?:class )?[\\w.$\\[\\];]+ cannot be cast to (?:class )?[\\w.$\\[\\];]+(?: \\([\\w.$\\[\\]; ,'@\\-]{0,300}\\))?$"), new gd7("^(?:UNIQUE|NOT NULL|FOREIGN KEY|CHECK|PRIMARY KEY) constraint failed(?:: [\\w.]+(?:, [\\w.]+)*)?(?: \\(code \\d+(?: SQLITE_[A-Z_]+)?\\))?$"), new gd7("^no such (?:table|column): [\\w.]+(?: \\(code \\d+(?: SQLITE_[A-Z_]+)?\\))?$"));
    public static final Set g = rt.i1(new String[]{"a", "an", "the", "and", "or", "of", "to", "in", "on", "at", "by", "for", "from", "with", "without", "into", "is", "are", "was", "were", "be", "been", "not", "no", "none", "this", "that", "it", "which", "while", "when", "after", "before", "during", "again", "but", "than", "must", "should", "cannot", "can", "could", "unable", "any", "all", "only", "has", "have", "yet", "too", "such", "got", "found", "caused", "index", "indexes", "size", "length", "limit", "offset", "position", "count", "capacity", "range", "bound", "bounds", "out", "max", "min", "nb", "expected", "actual", "less", "greater", "equal", "least", "most", "negative", "positive", "zero", "empty", "null", "invalid", "illegal", "unexpected", "unsupported", "missing", "already", "required", "requirement", "element", "matching", "predicate", "collection", "list", "array", "sequence", "contains", "object", "reference", "attempt", "initialized", "byte", "bytes", "int", "long", "ms", "mb", "kb", "gb", "error", "errors", "exception", "failed", "failure", "fail", "code", "status", "state", "type", "value", "id", "key", "text", "removed", "timeout", "timed", "time", "connect", "connection", "connected", "reset", "refused", "closed", "close", "closing", "abort", "aborted", "cancel", "canceled", "cancelled", "broken", "pipe", "peer", "host", "port", "socket", "stream", "eof", "end", "premature", "software", "read", "write", "open", "opened", "file", "directory", "permission", "denied", "disk", "space", "left", "device", "system", "network", "unreachable", "interrupted", "io", "i", "o", "recvfrom", "sendto", "ssl", "tls", "handshake", "call", "http", "https", "get", "post", "head", "put", "delete", "request", "response", "body", "header", "headers", "dataspec", "content", "uri", "allocate", "allocation", "allocated", "free", "until", "oom", "target", "footprint", "growth", "native", "source", "container", "mime", "audio", "video", "mp3", "mp4", "m4a", "aac", "flac", "ogg", "opus", "webm", "database", "locked", "readonly", "table", "column", "constraint", "transaction", "cursor", "enoent", "eacces", "eperm", "eexist", "eisdir", "enotdir", "enospc", "eio", "erofs", "ebadf", "einval", "eagain", "econnreset", "econnrefused", "etimedout", "epipe", "ehostunreach", "enetunreach", "emfile"});

    public static String a(String str, boolean z) {
        e75 e75VarC = c.c(str);
        if (e75VarC != null) {
            boolean z2 = true;
            String str2 = (String) ((c75) e75VarC.a()).get(1);
            if (!rp8.R(str2, "Caused by:", false) && !rp8.R(str2, "Suppressed:", false)) {
                z2 = false;
            }
            if (z || z2) {
                b75 b75VarB = e75VarC.c.b(3);
                String str3 = b75VarB != null ? b75VarB.a : null;
                if (str3 == null) {
                    str3 = "";
                }
                return str2 + ((c75) e75VarC.a()).get(2) + (str3.length() != 0 ? ": ".concat(b(0, str3)) : "");
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String b(int i, String str) {
        String strF;
        int i2;
        char cCharAt;
        char cCharAt2;
        char cCharAt3;
        char cCharAt4;
        char cCharAt5;
        char cCharAt6;
        String string = rp8.D0(str).toString();
        if (string.length() != 0) {
            e75 e75VarC = d.c(string);
            if (e75VarC != null) {
                b75 b75VarB = e75VarC.c.b(2);
                String str2 = b75VarB != null ? b75VarB.a : null;
                String strM = "";
                if (str2 == null) {
                    str2 = "";
                }
                Object obj = ((c75) e75VarC.a()).get(1);
                if (str2.length() != 0 && i < 6) {
                    strM = u06.m(": ", b(i + 1, str2));
                }
                return obj + strM;
            }
            List list = f;
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((gd7) it.next()).d(string)) {
                        break;
                    }
                }
                strF = e.f(string, " ");
                i2 = 0;
                while (i2 < strF.length()) {
                    char cCharAt7 = strF.charAt(i2);
                    if (y76.L(cCharAt7) || rp8.b0(".,:;=()[]<>/+-%#'\"!?*|&~^@", cCharAt7, 0, 6) >= 0) {
                        i2++;
                    } else if ('0' <= cCharAt7 && cCharAt7 < ':') {
                        while (i2 < strF.length() && (('0' <= (cCharAt4 = strF.charAt(i2)) && cCharAt4 < ':') || (('a' <= (cCharAt5 = strF.charAt(i2)) && cCharAt5 < 'g') || (('A' <= (cCharAt6 = strF.charAt(i2)) && cCharAt6 < 'G') || strF.charAt(i2) == 'x' || strF.charAt(i2) == 'X' || strF.charAt(i2) == '.')))) {
                            i2++;
                        }
                    } else {
                        if (('a' > cCharAt7 || cCharAt7 >= '{') && ('A' > cCharAt7 || cCharAt7 >= '[')) {
                            return "[text removed]";
                        }
                        int i3 = i2;
                        while (i3 < strF.length() && (('a' <= (cCharAt = strF.charAt(i3)) && cCharAt < '{') || (('A' <= (cCharAt2 = strF.charAt(i3)) && cCharAt2 < '[') || (('0' <= (cCharAt3 = strF.charAt(i3)) && cCharAt3 < ':') || strF.charAt(i3) == '_')))) {
                            i3++;
                        }
                        String lowerCase = strF.substring(i2, i3).toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        if (!g.contains(lowerCase) && !zp8.N(lowerCase, "sqlite_", false)) {
                            return "[text removed]";
                        }
                        i2 = i3;
                    }
                }
            } else {
                strF = e.f(string, " ");
                i2 = 0;
                while (i2 < strF.length()) {
                }
            }
        }
        return string;
    }
}
