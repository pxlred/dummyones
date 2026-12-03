package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class yz9 {
    public static final b0a b;
    public final b0a a;

    static {
        int i = Build.VERSION.SDK_INT;
        b = (i >= 36 ? new oz9() : i >= 35 ? new nz9() : i >= 34 ? new mz9() : i >= 31 ? new lz9() : i >= 30 ? new kz9() : i >= 29 ? new jz9() : new iz9()).b().a.a().a.b().a.c();
    }

    public yz9(b0a b0aVar) {
        this.a = b0aVar;
    }

    public b0a a() {
        return this.a;
    }

    public b0a b() {
        return this.a;
    }

    public b0a c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yz9)) {
            return false;
        }
        yz9 yz9Var = (yz9) obj;
        return t() == yz9Var.t() && s() == yz9Var.s() && Objects.equals(n(), yz9Var.n()) && Objects.equals(l(), yz9Var.l()) && Objects.equals(h(), yz9Var.h());
    }

    public List<Rect> f(int i) {
        return Collections.EMPTY_LIST;
    }

    public List<Rect> g(int i) {
        return Collections.EMPTY_LIST;
    }

    public z32 h() {
        return null;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(t()), Boolean.valueOf(s()), n(), l(), h());
    }

    public lr3 i(int i) {
        return lr3.e;
    }

    public lr3 j(int i) {
        if ((i & 8) == 0) {
            return lr3.e;
        }
        qi0.n("Unable to query the maximum insets for IME");
        return null;
    }

    public lr3 k() {
        return n();
    }

    public lr3 l() {
        return lr3.e;
    }

    public lr3 m() {
        return n();
    }

    public lr3 n() {
        return lr3.e;
    }

    public lr3 o() {
        return n();
    }

    public b0a r(int i, int i2, int i3, int i4) {
        return b;
    }

    public boolean s() {
        return false;
    }

    public boolean t() {
        return false;
    }

    public boolean u(int i) {
        return true;
    }

    public void q() {
    }

    public void A(int i) {
    }

    public void B(Rect[][] rectArr) {
    }

    public void C(Rect[][] rectArr) {
    }

    public void d(View view) {
    }

    public void e(b0a b0aVar) {
    }

    public void p(View view) {
    }

    public void v(d42 d42Var) {
    }

    public void w(lr3[] lr3VarArr) {
    }

    public void x(lr3 lr3Var) {
    }

    public void y(b0a b0aVar) {
    }

    public void z(lr3 lr3Var) {
    }
}
