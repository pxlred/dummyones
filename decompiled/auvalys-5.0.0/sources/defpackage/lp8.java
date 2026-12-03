package defpackage;

import ai.onnxruntime.R;
import android.view.View;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class lp8 {
    public static hl3 a;

    public static final kp8 a(u24 u24Var, String str) {
        u24Var.getClass();
        str.getClass();
        return new kp8(str, u24Var.a);
    }

    public static int b(nz8 nz8Var) {
        byte[] bytes = ez8.a.c(nz8.Companion.serializer(), nz8Var).getBytes(cx0.a);
        bytes.getClass();
        return bytes.length;
    }

    public static f0a c(lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        View view = (View) b33Var.k(ch.f);
        f0a f0aVarF = f(view);
        boolean zI = b33Var.i(f0aVarF) | b33Var.i(view);
        Object objP = b33Var.P();
        if (zI || objP == kf1.a) {
            objP = new rm8((Object) f0aVarF, (Object) view, (byte) 27);
            b33Var.k0(objP);
        }
        mj7.R(f0aVarF, (h13) objP, b33Var);
        return f0aVarF;
    }

    public static String d(bi0 bi0Var) {
        StringBuilder sb = new StringBuilder(bi0Var.size());
        for (int i = 0; i < bi0Var.size(); i++) {
            byte bA = bi0Var.a(i);
            if (bA == 34) {
                sb.append("\\\"");
            } else if (bA == 39) {
                sb.append("\\'");
            } else if (bA != 92) {
                switch (bA) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case DictionaryEntry.BASE_FORM /* 10 */:
                        sb.append("\\n");
                        break;
                    case DictionaryEntry.READING /* 11 */:
                        sb.append("\\v");
                        break;
                    case DictionaryEntry.PRONUNCIATION /* 12 */:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bA < 32 || bA > 126) {
                            sb.append('\\');
                            sb.append((char) (((bA >>> 6) & 3) + 48));
                            sb.append((char) (((bA >>> 3) & 7) + 48));
                            sb.append((char) ((bA & 7) + 48));
                            break;
                        } else {
                            sb.append((char) bA);
                            break;
                        }
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static final pu9 e(View view) {
        view.getClass();
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_view_model_store_owner);
            pu9 pu9Var = tag instanceof pu9 ? (pu9) tag : null;
            if (pu9Var != null) {
                return pu9Var;
            }
            Object objD = lo8.d(view);
            view = objD instanceof View ? (View) objD : null;
        }
        return null;
    }

    public static f0a f(View view) {
        f0a f0aVar;
        WeakHashMap weakHashMap = f0a.v;
        synchronized (weakHashMap) {
            try {
                Object f0aVar2 = weakHashMap.get(view);
                if (f0aVar2 == null) {
                    f0aVar2 = new f0a(view);
                    weakHashMap.put(view, f0aVar2);
                }
                f0aVar = (f0a) f0aVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return f0aVar;
    }

    public static final hl3 g() {
        hl3 hl3Var = a;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Timer", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new d96(10.0f, 3.0f));
        arrayList.add(new j96(4.0f));
        arrayList.add(new i96(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f));
        arrayList.add(new i96(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f));
        arrayList.add(new j96(-4.0f));
        arrayList.add(new a96(9.45f, 1.0f, 9.0f, 1.45f, 9.0f, 2.0f));
        arrayList.add(new a96(9.0f, 2.55f, 9.45f, 3.0f, 10.0f, 3.0f));
        arrayList.add(z86.c);
        gl3.c(gl3Var, arrayList, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        nb8 nb8Var2 = new nb8(-72057594037927936L);
        w86 w86VarE = um2.e(19.03f, 7.39f, 0.75f, -0.75f);
        w86VarE.e(0.38f, -0.38f, 0.39f, -1.01f, 0.0f, -1.4f);
        w86VarE.e(0.0f, 0.0f, -0.01f, -0.01f, -0.01f, -0.01f);
        w86VarE.e(-0.39f, -0.39f, -1.01f, -0.38f, -1.4f, 0.0f);
        w86VarE.i(-0.75f, 0.75f);
        w86VarE.d(16.07f, 4.74f, 14.12f, 4.0f, 12.0f, 4.0f);
        w86VarE.e(-4.8f, 0.0f, -8.88f, 3.96f, -9.0f, 8.76f);
        w86VarE.d(2.87f, 17.84f, 6.94f, 22.0f, 12.0f, 22.0f);
        w86VarE.e(4.98f, 0.0f, 9.0f, -4.03f, 9.0f, -9.0f);
        w86VarE.d(21.0f, 10.88f, 20.26f, 8.93f, 19.03f, 7.39f);
        w86VarE.c();
        w86VarE.j(13.0f, 13.0f);
        w86VarE.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        w86VarE.l(-1.0f, -0.45f, -1.0f, -1.0f);
        w86VarE.m(9.0f);
        w86VarE.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        w86VarE.l(1.0f, 0.45f, 1.0f, 1.0f);
        w86VarE.m(13.0f);
        w86VarE.c();
        gl3.c(gl3Var, w86VarE.a, 0, nb8Var2, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        a = hl3VarD;
        return hl3VarD;
    }

    public static boolean h(byte b) {
        return b > -65;
    }

    public static xg9 i(xg9 xg9Var, String[] strArr, Map map) {
        int i = 0;
        if (xg9Var == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (xg9) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                xg9 xg9Var2 = new xg9();
                int length = strArr.length;
                while (i < length) {
                    xg9Var2.a((xg9) map.get(strArr[i]));
                    i++;
                }
                return xg9Var2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                xg9Var.a((xg9) map.get(strArr[0]));
                return xg9Var;
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    xg9Var.a((xg9) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return xg9Var;
    }

    public static ko9 j(int i, String str) {
        return new ko9(new ur3(0, 0, 0, 0), str);
    }
}
