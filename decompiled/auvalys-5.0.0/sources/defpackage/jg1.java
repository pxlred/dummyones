package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class jg1 {
    public static final rb2 A;
    public static final rb2 a = new rb2(new gs0(27), (byte) 1);
    public static final rb2 b;
    public static final rb2 c;
    public static final rb2 d;
    public static final rb2 e;
    public static final rb2 f;
    public static final rb2 g;
    public static final rb2 h;
    public static final rb2 i;
    public static final rb2 j;
    public static final rb2 k;
    public static final rb2 l;
    public static final rb2 m;
    public static final rb2 n;
    public static final rb2 o;
    public static final rb2 p;
    public static final ng1 q;
    public static final rb2 r;
    public static final rb2 s;
    public static final rb2 t;
    public static final ng1 u;
    public static final rb2 v;
    public static final rb2 w;
    public static final rb2 x;
    public static final rb2 y;
    public static final rb2 z;

    static {
        i40 i40Var = i40.Z;
        b = new rb2(i40Var, (byte) 1);
        c = new rb2(i40Var, (byte) 1);
        d = new rb2(new bh("LocalAutofillTree", (byte) 1), (byte) 1);
        e = new rb2(i40Var, (byte) 1);
        f = new rb2(new bh("LocalClipboardManager", (byte) 1), (byte) 1);
        g = new rb2(new bh("LocalClipboard", (byte) 1), (byte) 1);
        h = new rb2(new bh("LocalGraphicsContext", (byte) 1), (byte) 1);
        i = new rb2(new bh("LocalDensity", (byte) 1), (byte) 1);
        j = new rb2(new bh("LocalFocusManager", (byte) 1), (byte) 1);
        k = new rb2(new bh("LocalFontLoader", (byte) 1), (byte) 1);
        l = new rb2(new bh("LocalFontFamilyResolver", (byte) 1), (byte) 1);
        m = new rb2(new bh("LocalHapticFeedback", (byte) 1), (byte) 1);
        n = new rb2(new bh("LocalInputModeManager", (byte) 1), (byte) 1);
        o = new rb2(new bh("LocalLayoutDirection", (byte) 1), (byte) 1);
        p = new rb2(new bh("LocalProvidableLocaleList", (byte) 1), (byte) 1);
        q = new ng1((h13) new aa1((byte) 9));
        r = new rb2(i40Var, (byte) 1);
        s = new rb2(i40Var, (byte) 1);
        t = new rb2(new bh("LocalTextToolbar", (byte) 1), (byte) 1);
        u = new ng1(new aa1((byte) 10));
        v = new rb2(new bh("LocalViewConfiguration", (byte) 1), (byte) 1);
        w = new rb2(new bh("LocalWindowInfo", (byte) 1), (byte) 1);
        x = new rb2(new gs0((byte) 28), (byte) 1);
        y = new rb2(i40Var, (byte) 1);
        z = new rb2(new bv4((byte) 20), (byte) 0);
        A = new rb2(new un1((byte) 22), (byte) 1);
    }

    public static final void a(p46 p46Var, ce1 ce1Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(915119540);
        int i3 = (b33Var.g(p46Var) ? 4 : 2) | i2 | (b33Var.i(ce1Var) ? 32 : 16);
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            b33Var.b0(-2125775525);
            rg rgVar = (rg) p46Var;
            zz6 zz6VarA = b.a(rgVar.getAccessibilityManager());
            zz6 zz6VarA2 = c.a(rgVar.getAutofill());
            zz6 zz6VarA3 = e.a(rgVar.getAutofillManager());
            zz6 zz6VarA4 = d.a(rgVar.getAutofillTree());
            zz6 zz6VarA5 = f.a(rgVar.getClipboardManager());
            zz6 zz6VarA6 = g.a(rgVar.getClipboard());
            zz6 zz6VarA7 = i.a(rgVar.getDensity());
            zz6 zz6VarA8 = j.a(rgVar.getFocusOwner());
            zz6 zz6VarA9 = k.a(rgVar.getFontLoader());
            zz6VarA9.g = false;
            zz6 zz6VarA10 = l.a(rgVar.getFontFamilyResolver());
            zz6VarA10.g = false;
            zz6 zz6VarA11 = m.a(rgVar.getHapticFeedBack());
            int i4 = i3 & 14;
            boolean z2 = i4 == 4;
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (z2 || objP == zh0Var) {
                objP = new cg(rgVar, (byte) 5);
                b33Var.k0(objP);
            }
            zz6 zz6VarC = n.c((h13) objP);
            zz6 zz6VarA12 = o.a(rgVar.getLayoutDirection());
            boolean z3 = i4 == 4;
            Object objP2 = b33Var.P();
            if (z3 || objP2 == zh0Var) {
                objP2 = new cg(rgVar, (byte) 6);
                b33Var.k0(objP2);
            }
            zz6 zz6VarC2 = r.c((h13) objP2);
            boolean z4 = i4 == 4;
            Object objP3 = b33Var.P();
            if (z4 || objP3 == zh0Var) {
                objP3 = new cg(rgVar, (byte) 7);
                b33Var.k0(objP3);
            }
            zz6 zz6VarC3 = s.c((h13) objP3);
            boolean z5 = i4 == 4;
            Object objP4 = b33Var.P();
            if (z5 || objP4 == zh0Var) {
                objP4 = new cg(rgVar, (byte) 8);
                b33Var.k0(objP4);
            }
            zz6 zz6VarC4 = t.c((h13) objP4);
            zz6 zz6VarA13 = u.a(rgVar.getUriHandler());
            zz6 zz6VarA14 = v.a(rgVar.getViewConfiguration());
            zz6 zz6VarA15 = w.a(rgVar.getWindowInfo());
            boolean z6 = i4 == 4;
            Object objP5 = b33Var.P();
            if (z6 || objP5 == zh0Var) {
                objP5 = new cg(rgVar, (byte) 9);
                b33Var.k0(objP5);
            }
            st3.e(new zz6[]{zz6VarA, zz6VarA2, zz6VarA3, zz6VarA4, zz6VarA5, zz6VarA6, zz6VarA7, zz6VarA8, zz6VarA9, zz6VarA10, zz6VarA11, zz6VarC, zz6VarA12, zz6VarC2, zz6VarC3, zz6VarC4, zz6VarA13, zz6VarA14, zz6VarA15, y.c((h13) objP5), h.a(rgVar.getGraphicsContext()), hw4.a.a(rgVar.getRetainedValuesStore()), p.a(rgVar.getLocaleList())}, ce1Var, b33Var, 8 | (i3 & 112));
            b33Var.q(false);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new i(p46Var, ce1Var, i2, (byte) 21);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
