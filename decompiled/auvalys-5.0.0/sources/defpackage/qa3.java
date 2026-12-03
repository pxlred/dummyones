package defpackage;

import android.os.Build;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qa3 implements sa3 {
    public final long b;

    public qa3(long j, int i) {
        this.b = (i & 1) != 0 ? p81.c(-4294967296L, 0.5f) : j;
    }

    @Override // defpackage.sa3
    public final long a() {
        return this.b;
    }

    @Override // defpackage.sa3
    public final sk b(n92 n92Var, r08 r08Var, om7 om7Var) {
        om7Var.getClass();
        if (Build.VERSION.SDK_INT < 33) {
            return null;
        }
        sk skVarD = om7Var.d("Default", "\nuniform float2 size;\nuniform float4 cornerRadii;\nlayout(color) uniform half4 color;\nuniform float angle;\nuniform float falloff;\n\n\nfloat radiusAt(float2 coord, float4 radii) {\n    if (coord.x >= 0.0) {\n        if (coord.y <= 0.0) return radii.y;\n        else return radii.z;\n    } else {\n        if (coord.y <= 0.0) return radii.x;\n        else return radii.w;\n    }\n}\n\nfloat sdRoundedRect(float2 coord, float2 halfSize, float radius) {\n    float2 cornerCoord = abs(coord) - (halfSize - float2(radius));\n    float outside = length(max(cornerCoord, 0.0)) - radius;\n    float inside = min(max(cornerCoord.x, cornerCoord.y), 0.0);\n    return outside + inside;\n}\n\nfloat2 gradSdRoundedRect(float2 coord, float2 halfSize, float radius) {\n    float2 cornerCoord = abs(coord) - (halfSize - float2(radius));\n    if (cornerCoord.x >= 0.0 || cornerCoord.y >= 0.0) {\n        return sign(coord) * normalize(max(cornerCoord, 0.0));\n    } else {\n        float gradX = step(cornerCoord.y, cornerCoord.x);\n        return sign(coord) * float2(gradX, 1.0 - gradX);\n    }\n}\n\nhalf4 main(float2 coord) {\n    float2 halfSize = size * 0.5;\n    float2 centeredCoord = coord - halfSize;\n    float radius = radiusAt(coord, cornerRadii);\n    \n    float gradRadius = min(radius * 1.5, min(halfSize.x, halfSize.y));\n    float2 grad = gradSdRoundedRect(centeredCoord, halfSize, gradRadius);\n    float2 normal = float2(cos(angle), sin(angle));\n    float d = dot(grad, normal);\n    float intensity = pow(abs(d), falloff);\n    return color * intensity;\n}");
        skVarD.a.setFloatUniform("size", Float.intBitsToFloat((int) (n92Var.b() >> 32)), Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)));
        skVarD.a.setFloatUniform("cornerRadii", e32.n(n92Var, r08Var));
        skVarD.a.setColorUniform("color", k75.v0(p81.c(this.b, 1.0f)));
        skVarD.a.setFloatUniform("angle", 0.7853982f);
        skVarD.a.setFloatUniform("falloff", 1.0f);
        return skVarD;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qa3) && di9.a(this.b, ((qa3) obj).b) && Float.compare(45.0f, 45.0f) == 0 && Float.compare(1.0f, 1.0f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(1.0f) + yf9.b(45.0f, fo0.d(12, Long.hashCode(this.b) * 31, 31), 31);
    }

    public final String toString() {
        return u06.o("Default(color=", p81.i(this.b), ", blendMode=", ah.Q(12), ", angle=45.0, falloff=1.0)");
    }

    @Override // defpackage.sa3
    public final int w() {
        return 12;
    }
}
