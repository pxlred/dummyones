package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public interface e85 extends kt3 {
    default c85 L0(int i, int i2, Map map, h13 h13Var, h13 h13Var2) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            gq3.b("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new d85(i, i2, map, h13Var, this, h13Var2);
    }

    default c85 c0(int i, int i2, Map map, h13 h13Var) {
        return L0(i, i2, map, null, h13Var);
    }
}
