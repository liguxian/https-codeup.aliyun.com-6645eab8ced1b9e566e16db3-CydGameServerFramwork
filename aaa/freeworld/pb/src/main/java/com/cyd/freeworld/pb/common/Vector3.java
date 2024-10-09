package com.cyd.freeworld.pb.common;

import com.baidu.bjf.remoting.protobuf.FieldType;
import com.baidu.bjf.remoting.protobuf.annotation.Protobuf;
import com.baidu.bjf.remoting.protobuf.annotation.ProtobufClass;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

/**
 * 点坐标
 */
@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
@ProtobufClass
public class Vector3 {

    @Protobuf(fieldType = FieldType.FLOAT, description = "x值", order = 1)
    float x;

    @Protobuf(fieldType = FieldType.FLOAT, description = "y值", order = 2)
    float y;

    @Protobuf(fieldType = FieldType.FLOAT, description = "x值", order = 3)
    float z;

    public Vector3 normalize() {
        float length = length();
        if(length > 0) {
            x /= length;
            y /= length;
            z /= length;
        }
        return this;
    }

    public float length() {
        return (float) Math.sqrt(x * x + y * y + z * z);
    }

    public static Vector3 vector3(Vector3 startV, Vector3 endV) {
        float dx = endV.getX() - startV.getX();
        float dy = endV.getY() - startV.getY();
        float dz = endV.getZ() - startV.getZ();
        return new Vector3().setX(dx).setY(dy).setZ(dz);
    }

    public float magnitude() {
        return (float) Math.sqrt(x * x + y * y + z * z);
    }

    public Vector3 multiple(float num) {
        x *= num;
        y *= num;
        z *= num;
        return this;
    }

    public Vector3 add(Vector3 v) {
        x += v.getX();
        y += v.getY();
        z += v.getZ();
        return this;
    }

    public boolean equals(Vector3 v) {
        return x == v.getX() && y == v.getY() && z == v.getZ();
    }

    public static float distance(Vector3 startV, Vector3 endV) {
        float dx = endV.getX() - startV.getX();
        float dy = endV.getY() - startV.getY();
        float dz = endV.getZ() - startV.getZ();
        return (float) Math.sqrt(dx * dx + dy * dy + dz * dz);
    }

    public static Vector3 add(Vector3 v1, Vector3 v2) {
        return new Vector3()
                .setX(v1.getX() + v2.getX())
                .setY(v1.getY() + v2.getY())
                .setZ(v1.getZ() + v2.getZ());
    }

    public static Vector3 multiple(Vector3 v, float num) {
        return new Vector3()
                .setX(v.getX() * num)
                .setY(v.getY() * num)
                .setZ(v.getZ() * num);
    }

    @Override
    public String toString() {
        return "x = " + x
                + "; y = " + y
                + "; z = " + z
                + ";";
    }
}
