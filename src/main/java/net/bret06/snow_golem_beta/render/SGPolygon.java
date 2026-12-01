package net.bret06.snow_golem_beta.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.model.Vertex;
import net.minecraft.client.render.vertex.Tesselator;
import net.minecraft.util.math.Vec3d;

@Environment(EnvType.CLIENT)
public class SGPolygon {
    public Vertex[] vertices;
    public int vertexCount;
    private boolean flipNormal;

    public SGPolygon(Vertex[] vertices) {
        this.vertexCount = 0;
        this.flipNormal = false;
        this.vertices = vertices;
        this.vertexCount = vertices.length;
    }

    public SGPolygon(Vertex[] vertices, int u1, int v1, int u2, int v2) {
        this(vertices);
        float f = 0.0015625F;
        float g = 0.003125F;
        vertices[0] = vertices[0].remap((float) u2 / 64.0F - f, (float) v1 / 64.0F + g);
        vertices[1] = vertices[1].remap((float) u1 / 64.0F + f, (float) v1 / 64.0F + g);
        vertices[2] = vertices[2].remap((float) u1 / 64.0F + f, (float) v2 / 64.0F - g);
        vertices[3] = vertices[3].remap((float) u2 / 64.0F - f, (float) v2 / 64.0F - g);
    }

    public void flip() {
        Vertex[] vertexs = new Vertex[this.vertices.length];

        for (int i = 0; i < this.vertices.length; ++i) {
            vertexs[i] = this.vertices[this.vertices.length - i - 1];
        }

        this.vertices = vertexs;
    }

    public void compile(Tesselator tesselator, float scale) {
        Vec3d vec3d3 = this.vertices[1].pos.subtractFrom(this.vertices[0].pos);
        Vec3d vec3d4 = this.vertices[1].pos.subtractFrom(this.vertices[2].pos);
        Vec3d vec3d5 = vec3d4.cross(vec3d3).normalize();
        tesselator.begin();
        if (this.flipNormal) {
            tesselator.normal(-((float) vec3d5.x), -((float) vec3d5.y), -((float) vec3d5.z));
        } else {
            tesselator.normal((float) vec3d5.x, (float) vec3d5.y, (float) vec3d5.z);
        }

        for (int i = 0; i < 4; ++i) {
            Vertex vertex = this.vertices[i];
            tesselator.vertex((double) ((float) vertex.pos.x * scale), (double) ((float) vertex.pos.y * scale),
                    (double) ((float) vertex.pos.z * scale), (double) vertex.u, (double) vertex.v);
        }

        tesselator.end();
    }
}
