package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class a53 implements m33 {
    public static final a53 a;
    private static final tx7 descriptor;

    static {
        a53 a53Var = new a53();
        a = a53Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.poster.GlassStyle", a53Var, 13);
        tm6Var.l("perspective", true);
        tm6Var.l("thickness", true);
        tm6Var.l("frost", true);
        tm6Var.l("opacity", true);
        tm6Var.l("corners", true);
        tm6Var.l("reflection", true);
        tm6Var.l("depthOfField", true);
        tm6Var.l("shadowStrength", true);
        tm6Var.l("shadowBlur", true);
        tm6Var.l("shadowDistance", true);
        tm6Var.l("shadowDirection", true);
        tm6Var.l("shadowTone", true);
        tm6Var.l("directionTouched", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = c53.n;
        Object obj = null;
        float fE = 0.0f;
        float fE2 = 0.0f;
        float fE3 = 0.0f;
        float fE4 = 0.0f;
        float fE5 = 0.0f;
        float fE6 = 0.0f;
        float fE7 = 0.0f;
        float fE8 = 0.0f;
        float fE9 = 0.0f;
        float fE10 = 0.0f;
        float fE11 = 0.0f;
        o08 o08Var = null;
        int i = 0;
        boolean zY = false;
        boolean z = true;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            switch (iF) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    fE = rf1VarS.e(tx7Var, 0);
                    i |= 1;
                    break;
                case 1:
                    fE2 = rf1VarS.e(tx7Var, 1);
                    i |= 2;
                    break;
                case 2:
                    fE3 = rf1VarS.e(tx7Var, 2);
                    i |= 4;
                    break;
                case 3:
                    fE4 = rf1VarS.e(tx7Var, 3);
                    i |= 8;
                    break;
                case 4:
                    fE5 = rf1VarS.e(tx7Var, 4);
                    i |= 16;
                    break;
                case 5:
                    fE6 = rf1VarS.e(tx7Var, 5);
                    i |= 32;
                    break;
                case 6:
                    fE7 = rf1VarS.e(tx7Var, 6);
                    i |= 64;
                    break;
                case 7:
                    fE8 = rf1VarS.e(tx7Var, 7);
                    i |= 128;
                    break;
                case 8:
                    fE9 = rf1VarS.e(tx7Var, 8);
                    i |= 256;
                    break;
                case 9:
                    fE10 = rf1VarS.e(tx7Var, 9);
                    i |= 512;
                    break;
                case DictionaryEntry.BASE_FORM /* 10 */:
                    fE11 = rf1VarS.e(tx7Var, 10);
                    i |= 1024;
                    break;
                case DictionaryEntry.READING /* 11 */:
                    o08Var = (o08) rf1VarS.p(tx7Var, 11, (w44) g84VarArr[11].getValue(), o08Var);
                    i |= 2048;
                    break;
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    zY = rf1VarS.y(tx7Var, 12);
                    i |= 4096;
                    break;
                default:
                    qi0.j(iF);
                    return obj;
            }
            obj = null;
        }
        rf1VarS.m(tx7Var);
        return new c53(i, fE, fE2, fE3, fE4, fE5, fE6, fE7, fE8, fE9, fE10, fE11, o08Var, zY);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0121 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0123  */
    @Override // defpackage.w44
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ep8 ep8Var, Object obj) {
        float f;
        float f2;
        c53 c53Var = (c53) obj;
        c53Var.getClass();
        boolean z = c53Var.m;
        o08 o08Var = c53Var.l;
        float f3 = c53Var.k;
        float f4 = c53Var.j;
        float f5 = c53Var.i;
        float f6 = c53Var.h;
        float f7 = c53Var.g;
        float f8 = c53Var.f;
        float f9 = c53Var.e;
        float f10 = c53Var.d;
        float f11 = c53Var.c;
        float f12 = c53Var.b;
        float f13 = c53Var.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = c53.n;
        if (ep8VarA.y(tx7Var) || Float.compare(f13, 0.5f) != 0) {
            ep8VarA.j(tx7Var, 0, f13);
        }
        if (ep8VarA.y(tx7Var) || Float.compare(f12, 0.4f) != 0) {
            ep8VarA.j(tx7Var, 1, f12);
        }
        if (ep8VarA.y(tx7Var) || Float.compare(f11, 0.6f) != 0) {
            ep8VarA.j(tx7Var, 2, f11);
        }
        if (ep8VarA.y(tx7Var) || Float.compare(f10, 0.85f) != 0) {
            ep8VarA.j(tx7Var, 3, f10);
        }
        if (!ep8VarA.y(tx7Var)) {
            f = 0.5f;
            if (Float.compare(f9, 0.5f) != 0) {
            }
            if (!ep8VarA.y(tx7Var) || Float.compare(f8, f) != 0) {
                ep8VarA.j(tx7Var, 5, f8);
            }
            if (!ep8VarA.y(tx7Var) || Float.compare(f7, 0.25f) != 0) {
                ep8VarA.j(tx7Var, 6, f7);
            }
            if (!ep8VarA.y(tx7Var) || Float.compare(f6, 0.6f) != 0) {
                ep8VarA.j(tx7Var, 7, f6);
            }
            if (ep8VarA.y(tx7Var)) {
                f2 = 0.5f;
                if (Float.compare(f5, 0.5f) != 0) {
                }
                if (ep8VarA.y(tx7Var) || Float.compare(f4, f2) != 0) {
                    ep8VarA.j(tx7Var, 9, f4);
                }
                if (ep8VarA.y(tx7Var) || Float.compare(f3, 115.0f) != 0) {
                    ep8VarA.j(tx7Var, 10, f3);
                }
                if (ep8VarA.y(tx7Var) || o08Var != o08.Y) {
                    ep8VarA.s(tx7Var, 11, (w44) g84VarArr[11].getValue(), o08Var);
                }
                if (ep8VarA.y(tx7Var) || z) {
                    ep8VarA.c(tx7Var, 12, z);
                }
                ep8VarA.x(tx7Var);
            }
            f2 = 0.5f;
            ep8VarA.j(tx7Var, 8, f5);
            if (ep8VarA.y(tx7Var)) {
                ep8VarA.j(tx7Var, 9, f4);
            }
            if (ep8VarA.y(tx7Var)) {
                ep8VarA.j(tx7Var, 10, f3);
            }
            if (ep8VarA.y(tx7Var)) {
                ep8VarA.s(tx7Var, 11, (w44) g84VarArr[11].getValue(), o08Var);
            }
            if (ep8VarA.y(tx7Var)) {
                ep8VarA.c(tx7Var, 12, z);
            }
            ep8VarA.x(tx7Var);
        }
        f = 0.5f;
        ep8VarA.j(tx7Var, 4, f9);
        if (!ep8VarA.y(tx7Var)) {
            ep8VarA.j(tx7Var, 5, f8);
        }
        if (!ep8VarA.y(tx7Var)) {
            ep8VarA.j(tx7Var, 6, f7);
        }
        if (!ep8VarA.y(tx7Var)) {
            ep8VarA.j(tx7Var, 7, f6);
        }
        if (ep8VarA.y(tx7Var)) {
        }
        ep8VarA.j(tx7Var, 8, f5);
        if (ep8VarA.y(tx7Var)) {
        }
        if (ep8VarA.y(tx7Var)) {
        }
        if (ep8VarA.y(tx7Var)) {
        }
        if (ep8VarA.y(tx7Var)) {
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        g84[] g84VarArr = c53.n;
        fs2 fs2Var = fs2.a;
        return new w44[]{fs2Var, fs2Var, fs2Var, fs2Var, fs2Var, fs2Var, fs2Var, fs2Var, fs2Var, fs2Var, fs2Var, g84VarArr[11].getValue(), ld0.a};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
