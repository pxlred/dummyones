package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lu6 extends l33 {
    private static final lu6 DEFAULT_INSTANCE;
    private static volatile l86 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private f65 preferences_ = f65.Y;

    static {
        lu6 lu6Var = new lu6();
        DEFAULT_INSTANCE = lu6Var;
        l33.j(lu6.class, lu6Var);
    }

    public static ju6 n() {
        return (ju6) ((j33) DEFAULT_INSTANCE.c(5));
    }

    public static lu6 o(FileInputStream fileInputStream) {
        lu6 lu6Var = DEFAULT_INSTANCE;
        c71 c71Var = new c71(fileInputStream);
        qm2 qm2VarA = qm2.a();
        l33 l33VarI = lu6Var.i();
        try {
            uz6 uz6Var = uz6.c;
            uz6Var.getClass();
            op7 op7VarA = uz6Var.a(l33VarI.getClass());
            h21 h21Var = (h21) c71Var.Y;
            if (h21Var == null) {
                h21Var = new h21(c71Var);
            }
            op7VarA.h(l33VarI, h21Var, qm2VarA);
            op7VarA.b(l33VarI);
            if (l33.f(l33VarI, true)) {
                return (lu6) l33VarI;
            }
            throw new cu3(new aj9().getMessage());
        } catch (aj9 e) {
            throw new cu3(e.getMessage());
        } catch (cu3 e2) {
            if (e2.X) {
                throw new cu3(e2.getMessage(), e2);
            }
            throw e2;
        } catch (IOException e3) {
            if (e3.getCause() instanceof cu3) {
                throw ((cu3) e3.getCause());
            }
            throw new cu3(e3.getMessage(), e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof cu3) {
                throw ((cu3) e4.getCause());
            }
            throw e4;
        }
    }

    @Override // defpackage.l33
    public final Object c(int i) {
        l86 k33Var;
        switch (wl1.D(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new o67(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", ku6.a});
            case 3:
                return new lu6();
            case 4:
                return new ju6(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                l86 l86Var = PARSER;
                if (l86Var != null) {
                    return l86Var;
                }
                synchronized (lu6.class) {
                    try {
                        k33Var = PARSER;
                        if (k33Var == null) {
                            k33Var = new k33();
                            PARSER = k33Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return k33Var;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final Map l() {
        return Collections.unmodifiableMap(this.preferences_);
    }

    public final f65 m() {
        f65 f65Var = this.preferences_;
        if (f65Var.X) {
            return f65Var;
        }
        f65 f65VarB = f65Var.b();
        this.preferences_ = f65VarB;
        return f65VarB;
    }
}
