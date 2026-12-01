package net.bret06.snow_golem_beta.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.model.Vertex;
import net.minecraft.client.render.platform.MemoryTracker;
import net.minecraft.client.render.vertex.Tesselator;
import org.lwjgl.opengl.GL11;

@Environment(EnvType.CLIENT)
public class SGModelPart {
    private Vertex[] vertices;
    private SGPolygon[] polygons;
    private int u;
    private int v;
    public float x;
    public float y;
    public float z;
    public float rotationX;
    public float rotationY;
    public float rotationZ;
    private boolean compiled = false;
    private int glList = 0;
    public boolean flipped = false;
    public boolean visible = true;
    public boolean invisible = false;

    public SGModelPart(int u, int v) {
        this.u = u;
        this.v = v;
    }

    public void addBox(float x, float y, float z, int sizeX, int sizeY, int sizeZ) {
        this.addBox(x, y, z, sizeX, sizeY, sizeZ, 0.0F);
    }

    public void addBox(float x, float y, float z, int sizeX, int sizeY, int sizeZ, float increase) {
        this.vertices = new Vertex[8];
        this.polygons = new SGPolygon[6];
        float f = x + (float) sizeX;
        float g = y + (float) sizeY;
        float h = z + (float) sizeZ;
        x -= increase;
        y -= increase;
        z -= increase;
        f += increase;
        g += increase;
        h += increase;
        if (this.flipped) {
            float i11 = f;
            f = x;
            x = i11;
        }

        Vertex vertex12 = new Vertex(x, y, z, 0.0F, 0.0F);
        Vertex vertex13 = new Vertex(f, y, z, 0.0F, 8.0F);
        Vertex vertex14 = new Vertex(f, g, z, 8.0F, 8.0F);
        Vertex vertex15 = new Vertex(x, g, z, 8.0F, 0.0F);
        Vertex vertex16 = new Vertex(x, y, h, 0.0F, 0.0F);
        Vertex vertex17 = new Vertex(f, y, h, 0.0F, 8.0F);
        Vertex vertex18 = new Vertex(f, g, h, 8.0F, 8.0F);
        Vertex vertex19 = new Vertex(x, g, h, 8.0F, 0.0F);
        this.vertices[0] = vertex12;
        this.vertices[1] = vertex13;
        this.vertices[2] = vertex14;
        this.vertices[3] = vertex15;
        this.vertices[4] = vertex16;
        this.vertices[5] = vertex17;
        this.vertices[6] = vertex18;
        this.vertices[7] = vertex19;
        this.polygons[0] = new SGPolygon(new Vertex[] { vertex17, vertex13, vertex14, vertex18 },
                this.u + sizeZ + sizeX,
                this.v + sizeZ, this.u + sizeZ + sizeX + sizeZ, this.v + sizeZ + sizeY);
        this.polygons[1] = new SGPolygon(new Vertex[] { vertex12, vertex16, vertex19, vertex15 }, this.u + 0,
                this.v + sizeZ, this.u + sizeZ, this.v + sizeZ + sizeY);
        this.polygons[2] = new SGPolygon(new Vertex[] { vertex17, vertex16, vertex12, vertex13 }, this.u + sizeZ,
                this.v + 0, this.u + sizeZ + sizeX, this.v + sizeZ);
        this.polygons[3] = new SGPolygon(new Vertex[] { vertex14, vertex15, vertex19, vertex18 },
                this.u + sizeZ + sizeX,
                this.v + 0, this.u + sizeZ + sizeX + sizeX, this.v + sizeZ);
        this.polygons[4] = new SGPolygon(new Vertex[] { vertex13, vertex12, vertex15, vertex14 }, this.u + sizeZ,
                this.v + sizeZ, this.u + sizeZ + sizeX, this.v + sizeZ + sizeY);
        this.polygons[5] = new SGPolygon(new Vertex[] { vertex16, vertex17, vertex18, vertex19 },
                this.u + sizeZ + sizeX + sizeZ, this.v + sizeZ, this.u + sizeZ + sizeX + sizeZ + sizeX,
                this.v + sizeZ + sizeY);
        if (this.flipped) {
            for (int i20 = 0; i20 < this.polygons.length; ++i20) {
                this.polygons[i20].flip();
            }
        }

    }

    public void setPos(float x, float y, float z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public void render(float scale) {
        if (!this.invisible) {
            if (this.visible) {
                if (!this.compiled) {
                    this.compile(scale);
                }

                if (this.rotationX == 0.0F && this.rotationY == 0.0F && this.rotationZ == 0.0F) {
                    if (this.x == 0.0F && this.y == 0.0F && this.z == 0.0F) {
                        GL11.glCallList(this.glList);
                    } else {
                        GL11.glTranslatef(this.x * scale, this.y * scale, this.z * scale);
                        GL11.glCallList(this.glList);
                        GL11.glTranslatef(-this.x * scale, -this.y * scale, -this.z * scale);
                    }
                } else {
                    GL11.glPushMatrix();
                    GL11.glTranslatef(this.x * scale, this.y * scale, this.z * scale);
                    if (this.rotationZ != 0.0F) {
                        GL11.glRotatef(this.rotationZ * 57.295776F, 0.0F, 0.0F, 1.0F);
                    }

                    if (this.rotationY != 0.0F) {
                        GL11.glRotatef(this.rotationY * 57.295776F, 0.0F, 1.0F, 0.0F);
                    }

                    if (this.rotationX != 0.0F) {
                        GL11.glRotatef(this.rotationX * 57.295776F, 1.0F, 0.0F, 0.0F);
                    }

                    GL11.glCallList(this.glList);
                    GL11.glPopMatrix();
                }

            }
        }
    }

    public void renderForceTransform(float scale) {
        if (!this.invisible) {
            if (this.visible) {
                if (!this.compiled) {
                    this.compile(scale);
                }

                GL11.glPushMatrix();
                GL11.glTranslatef(this.x * scale, this.y * scale, this.z * scale);
                if (this.rotationY != 0.0F) {
                    GL11.glRotatef(this.rotationY * 57.295776F, 0.0F, 1.0F, 0.0F);
                }

                if (this.rotationX != 0.0F) {
                    GL11.glRotatef(this.rotationX * 57.295776F, 1.0F, 0.0F, 0.0F);
                }

                if (this.rotationZ != 0.0F) {
                    GL11.glRotatef(this.rotationZ * 57.295776F, 0.0F, 0.0F, 1.0F);
                }

                GL11.glCallList(this.glList);
                GL11.glPopMatrix();
            }
        }
    }

    public void transform(float scale) {
        if (!this.invisible) {
            if (this.visible) {
                if (!this.compiled) {
                    this.compile(scale);
                }

                if (this.rotationX == 0.0F && this.rotationY == 0.0F && this.rotationZ == 0.0F) {
                    if (this.x != 0.0F || this.y != 0.0F || this.z != 0.0F) {
                        GL11.glTranslatef(this.x * scale, this.y * scale, this.z * scale);
                    }
                } else {
                    GL11.glTranslatef(this.x * scale, this.y * scale, this.z * scale);
                    if (this.rotationZ != 0.0F) {
                        GL11.glRotatef(this.rotationZ * 57.295776F, 0.0F, 0.0F, 1.0F);
                    }

                    if (this.rotationY != 0.0F) {
                        GL11.glRotatef(this.rotationY * 57.295776F, 0.0F, 1.0F, 0.0F);
                    }

                    if (this.rotationX != 0.0F) {
                        GL11.glRotatef(this.rotationX * 57.295776F, 1.0F, 0.0F, 0.0F);
                    }
                }

            }
        }
    }

    private void compile(float scale) {
        this.glList = MemoryTracker.getLists(1);
        GL11.glNewList(this.glList, 4864);
        Tesselator tesselator = Tesselator.INSTANCE;

        for (int i = 0; i < this.polygons.length; ++i) {
            this.polygons[i].compile(tesselator, scale);
        }

        GL11.glEndList();
        this.compiled = true;
    }
}
