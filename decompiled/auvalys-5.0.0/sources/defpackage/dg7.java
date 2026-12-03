package defpackage;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dg7 extends ap2 {
    public static final v86 j0;
    public final ClassLoader Z;
    public final ap2 h0;
    public final sw8 i0;

    static {
        String str = v86.Y;
        j0 = r24.x("/");
    }

    public dg7(ClassLoader classLoader) {
        m44 m44Var = ap2.X;
        m44Var.getClass();
        this.Z = classLoader;
        this.h0 = m44Var;
        this.i0 = new sw8(new vy5(this, (byte) 17));
    }

    @Override // defpackage.ap2
    public final ro2 E(v86 v86Var) {
        v86Var.getClass();
        if (!e32.B(v86Var)) {
            return null;
        }
        v86 v86Var2 = j0;
        v86Var2.getClass();
        String strQ = c.a(v86Var2, v86Var, true).d(v86Var2).X.q();
        for (g76 g76Var : (List) this.i0.getValue()) {
            ro2 ro2VarE = ((ap2) g76Var.X).E(((v86) g76Var.Y).e(strQ));
            if (ro2VarE != null) {
                return ro2VarE;
            }
        }
        return null;
    }

    @Override // defpackage.ap2
    public final l44 H(v86 v86Var) throws FileNotFoundException {
        if (!e32.B(v86Var)) {
            ju1.s("file not found: ", v86Var);
            return null;
        }
        v86 v86Var2 = j0;
        v86Var2.getClass();
        String strQ = c.a(v86Var2, v86Var, true).d(v86Var2).X.q();
        Iterator it = ((List) this.i0.getValue()).iterator();
        while (it.hasNext()) {
            g76 g76Var = (g76) it.next();
            try {
                return ((ap2) g76Var.X).H(((v86) g76Var.Y).e(strQ));
            } catch (FileNotFoundException unused) {
            }
        }
        ju1.s("file not found: ", v86Var);
        return null;
    }

    @Override // defpackage.ap2
    public final c68 K(v86 v86Var, boolean z) throws IOException {
        v86Var.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // defpackage.ap2
    public final zd8 N(v86 v86Var) throws IOException {
        v86Var.getClass();
        if (!e32.B(v86Var)) {
            ju1.s("file not found: ", v86Var);
            return null;
        }
        v86 v86Var2 = j0;
        v86Var2.getClass();
        URL resource = this.Z.getResource(c.a(v86Var2, v86Var, false).d(v86Var2).X.q());
        if (resource == null) {
            ju1.s("file not found: ", v86Var);
            return null;
        }
        URLConnection uRLConnectionOpenConnection = resource.openConnection();
        if (uRLConnectionOpenConnection instanceof JarURLConnection) {
            ((JarURLConnection) uRLConnectionOpenConnection).setUseCaches(false);
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        inputStream.getClass();
        return kz7.C0(inputStream);
    }

    @Override // defpackage.ap2
    public final c68 d(v86 v86Var) throws IOException {
        throw new IOException(this + " is read-only");
    }

    @Override // defpackage.ap2
    public final void j(v86 v86Var, v86 v86Var2) throws IOException {
        v86Var2.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // defpackage.ap2
    public final void p(v86 v86Var) throws IOException {
        v86Var.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // defpackage.ap2
    public final List y(v86 v86Var) throws FileNotFoundException {
        v86 v86Var2 = j0;
        v86Var2.getClass();
        String strQ = c.a(v86Var2, v86Var, true).d(v86Var2).X.q();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z = false;
        for (g76 g76Var : (List) this.i0.getValue()) {
            ap2 ap2Var = (ap2) g76Var.X;
            v86 v86Var3 = (v86) g76Var.Y;
            try {
                List listY = ap2Var.y(v86Var3.e(strQ));
                ArrayList arrayList = new ArrayList();
                for (Object obj : listY) {
                    if (e32.B((v86) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    v86 v86Var4 = (v86) obj2;
                    v86Var4.getClass();
                    String strReplace = rp8.m0(v86Var4.X.q(), v86Var3.X.q()).replace('\\', '/');
                    strReplace.getClass();
                    arrayList2.add(v86Var2.e(strReplace));
                }
                n81.v0(linkedHashSet, arrayList2);
                z = true;
            } catch (IOException unused) {
            }
        }
        if (z) {
            return i81.s1(linkedHashSet);
        }
        ju1.s("file not found: ", v86Var);
        return null;
    }
}
