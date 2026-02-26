#version 150

#moj_import <fog.glsl>

uniform sampler2D Sampler0;
uniform sampler2D Sampler1;
in vec2 texCoord0;
out vec4 fragColor;

void main() {
    vec4 color = texture(Sampler0, texCoord0);
    vec4 height = texture(Sampler1, texCoord0);
    float ligtx = height.r-0.5;
    float ligty = height.g-0.5;

    float f1 = 0.3;
    float f2 = 0.7;
    float lightx =max(-1.0,min(1.0,ligtx*64));
    float lighty =max(-1.0,min(1.0,ligty*64));
    float light = lightx * f1 + lighty * f2 + 0.62;
//    if (color.a < 0.1) {
//        discard;
//    }
    fragColor = vec4(min(1.0,color.r*light),min(1.0,color.g*light),min(1.0,color.b*light),1.0);
//    color.a = 1;
//    fragColor = color;
//    fragColor = color;
//    fragColor = vec4(height.rg ,1,1);
//    fragColor = vec4(1.0);
}
