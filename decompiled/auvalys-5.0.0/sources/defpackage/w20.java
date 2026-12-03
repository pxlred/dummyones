package defpackage;

import android.content.Context;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w20 {
    public static final List f = r55.Z("master", "main");
    public final sy5 a;
    public final File b;
    public final File c;
    public final File d;
    public final File e;

    public w20(Context context, sy5 sy5Var) {
        context.getClass();
        sy5Var.getClass();
        this.a = sy5Var;
        File file = new File(context.getFilesDir(), "eq/autoeq");
        this.b = file;
        this.c = new File(file, "index.txt");
        this.d = new File(file, "index.meta");
        this.e = new File(file, "files");
    }

    public final boolean a() {
        File file = this.c;
        return file.isFile() && file.length() > 0;
    }

    public final Object b(String str, v20 v20Var) {
        Charset charsetA;
        r81 r81Var = new r81((byte) 14);
        r81Var.P("https://api.github.com/repos/jaakkopasanen/AutoEq/git/trees/" + str + "");
        r81Var.z("User-Agent", "Auvalys-Android");
        r81Var.z("Accept", "application/vnd.github+json");
        df7 df7VarM = r81Var.m();
        sy5 sy5Var = this.a;
        sy5Var.getClass();
        kg7 kg7VarE = new e77(sy5Var, df7VarM, false).e();
        try {
            if (!kg7VarE.j()) {
                throw new IOException("HTTP " + kg7VarE.h0);
            }
            t77 t77Var = kg7VarE.k0;
            if (t77Var == null) {
                throw new IOException("no body");
            }
            lg7 lg7Var = t77Var.X;
            if (lg7Var == null) {
                lg0 lg0VarS0 = t77Var.s0();
                ig5 ig5VarP = t77Var.p();
                if (ig5VarP == null || (charsetA = ig5VarP.a(cx0.a)) == null) {
                    charsetA = cx0.a;
                }
                lg7Var = new lg7(lg0VarS0, charsetA);
                t77Var.X = lg7Var;
            }
            as0 as0Var = new as0(lg7Var);
            HashMap map = new HashMap();
            String str2 = null;
            Object obj = null;
            while (true) {
                boolean z = false;
                while (true) {
                    int i = ((Reader) as0Var.Y).read();
                    if (i >= 0) {
                        char c = (char) i;
                        if (c == '\"') {
                            String strR = as0Var.r();
                            if (z && str2 != null) {
                                map.put(str2, strR);
                                break;
                            }
                            str2 = strR;
                        } else {
                            if (c == ',') {
                                break;
                            }
                            if (c != ':') {
                                if (c == '{') {
                                    map = new HashMap();
                                    break;
                                }
                                if (c == '}') {
                                    if (!map.isEmpty() && tt3.o0(map.get("path"), "results") && tt3.o0(map.get("type"), "tree")) {
                                        obj = map.get("sha");
                                    }
                                    map = new HashMap();
                                }
                            } else if (str2 != null) {
                                z = true;
                            }
                        }
                    } else {
                        kg7VarE.close();
                        zl1 zl1Var = v20Var.Y;
                        zl1Var.getClass();
                        y12.T(zl1Var);
                        return obj;
                    }
                }
                str2 = null;
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                s38.w0(kg7VarE, th);
                throw th2;
            }
        }
    }

    public final void c(String str, h13 h13Var, h13 h13Var2, v20 v20Var) {
        zl1 zl1Var = v20Var.Y;
        r81 r81Var = new r81((byte) 14);
        r81Var.P(str);
        r81Var.z("User-Agent", "Auvalys-Android");
        r81Var.z("Accept", "application/vnd.github+json");
        df7 df7VarM = r81Var.m();
        sy5 sy5Var = this.a;
        sy5Var.getClass();
        kg7 kg7VarE = new e77(sy5Var, df7VarM, false).e();
        try {
            if (!kg7VarE.j()) {
                throw new IOException("HTTP " + kg7VarE.h0);
            }
            t77 t77Var = kg7VarE.k0;
            if (t77Var == null) {
                throw new IOException("no body");
            }
            zl1Var.getClass();
            as0 as0Var = new as0(new BufferedReader(new InputStreamReader(new qm1(t77Var.d(), h13Var, new x6((t14) zl1Var.k0(u02.t0), (byte) 10)), cx0.a), 65536));
            while (true) {
                String str2 = null;
                while (true) {
                    int i = ((Reader) as0Var.Y).read();
                    if (i < 0) {
                        kg7VarE.close();
                        zl1Var.getClass();
                        y12.T(zl1Var);
                        return;
                    }
                    char c = (char) i;
                    if (c == '\"') {
                        String strR = as0Var.r();
                        if (tt3.o0(str2, "path") && as0Var.X) {
                            if (zp8.F(strR, " ParametricEQ.txt", false)) {
                                h13Var2.b(strR);
                            }
                            str2 = null;
                        } else {
                            str2 = strR;
                        }
                        as0Var.X = false;
                    } else {
                        if (c == ',') {
                            break;
                        }
                        if (c == ':') {
                            as0Var.X = str2 != null;
                        } else if (c == '[' || c == ']' || c == '{' || c == '}') {
                            break;
                        }
                    }
                }
                as0Var.X = false;
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                s38.w0(kg7VarE, th);
                throw th2;
            }
        }
    }
}
