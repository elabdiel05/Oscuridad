package com.oscuridad.mobs.client.model;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;

import java.util.ArrayList;
import java.util.List;

public class OrganicMobModel<T extends LivingEntityRenderState> extends EntityModel<T> {
    private final int variant;
    private final List<ModelPart> animLeft = new ArrayList<>();
    private final List<ModelPart> animRight = new ArrayList<>();
    private final List<ModelPart> pulseParts = new ArrayList<>();
    private ModelPart armL, armR, headPart;

    public OrganicMobModel(ModelPart root, int variant) {
        super(root);
        this.variant = variant;
        if (root.hasChild("arm_l")) this.armL = root.getChild("arm_l");
        if (root.hasChild("arm_r")) this.armR = root.getChild("arm_r");
        if (root.hasChild("head")) this.headPart = root.getChild("head");

        String[] leftNames = {"arm_l", "leg_l", "mand_l", "tent_a0", "tent_a1", "tent_b0", "tent_b1", "tend_a", "tend_c", "leg0", "leg2", "leg4", "claw_a"};
        String[] rightNames = {"arm_r", "leg_r", "mand_r", "tent_a2", "tent_a3", "tent_b2", "tent_b3", "tend_b", "tend_d", "leg1", "leg3", "leg5", "claw_b"};
        String[] pulseNames = {"ring_a", "ring_b", "ring_c", "valve_a", "valve_b", "seg1", "seg2", "seg3", "seg4", "seg5", "cereb"};

        for (String n : leftNames) if (root.hasChild(n)) animLeft.add(root.getChild(n));
        for (String n : rightNames) if (root.hasChild(n)) animRight.add(root.getChild(n));
        for (String n : pulseNames) if (root.hasChild(n)) pulseParts.add(root.getChild(n));
    }

    public static LayerDefinition createBodyLayer(int variant) {
        MeshDefinition data = new MeshDefinition();
        PartDefinition root = data.getRoot();

        switch (variant) {
            case 0 -> {
                root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 16).addBox(-6.0f, -26.0f, -3.0f, 12.0f, 14.0f, 6.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
                root.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-4.0f, -8.0f, -4.0f, 8.0f, 8.0f, 8.0f)
                        .texOffs(32, 0).addBox(-6.0f, -12.0f, -1.0f, 2.0f, 5.0f, 2.0f)
                        .texOffs(40, 0).addBox(4.0f, -12.0f, -1.0f, 2.0f, 5.0f, 2.0f), PartPose.offset(0.0f, -2.0f, 0.0f));
                root.addOrReplaceChild("spike_l", CubeListBuilder.create().texOffs(0, 52).addBox(-8.0f, -29.0f, -2.0f, 4.0f, 4.0f, 4.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
                root.addOrReplaceChild("spike_r", CubeListBuilder.create().texOffs(16, 52).addBox(4.0f, -29.0f, -2.0f, 4.0f, 4.0f, 4.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
                root.addOrReplaceChild("arm_l", CubeListBuilder.create().texOffs(36, 16).addBox(-4.0f, -1.0f, -2.0f, 4.0f, 14.0f, 4.0f), PartPose.offset(-6.0f, 0.0f, 0.0f));
                root.addOrReplaceChild("arm_r", CubeListBuilder.create().texOffs(36, 34).addBox(0.0f, -1.0f, -2.0f, 4.0f, 14.0f, 4.0f), PartPose.offset(6.0f, 0.0f, 0.0f));
                root.addOrReplaceChild("leg_l", CubeListBuilder.create().texOffs(0, 36).addBox(-2.0f, 0.0f, -2.0f, 4.0f, 12.0f, 4.0f), PartPose.offset(-3.0f, 12.0f, 0.0f));
                root.addOrReplaceChild("leg_r", CubeListBuilder.create().texOffs(16, 36).addBox(-2.0f, 0.0f, -2.0f, 4.0f, 12.0f, 4.0f), PartPose.offset(3.0f, 12.0f, 0.0f));
            }
            case 1 -> {
                root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0f, -6.0f, -11.0f, 6.0f, 6.0f, 6.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
                root.addOrReplaceChild("mand_l", CubeListBuilder.create().texOffs(24, 0).addBox(-3.0f, -2.0f, -15.0f, 2.0f, 1.0f, 4.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
                root.addOrReplaceChild("mand_r", CubeListBuilder.create().texOffs(36, 0).addBox(1.0f, -2.0f, -15.0f, 2.0f, 1.0f, 4.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
                root.addOrReplaceChild("seg1", CubeListBuilder.create().texOffs(0, 12).addBox(-2.5f, -5.0f, -5.0f, 5.0f, 5.0f, 5.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
                root.addOrReplaceChild("seg2", CubeListBuilder.create().texOffs(20, 12).addBox(-2.5f, -5.0f, 0.0f, 5.0f, 5.0f, 5.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
                root.addOrReplaceChild("seg3", CubeListBuilder.create().texOffs(40, 12).addBox(-2.5f, -5.0f, 5.0f, 5.0f, 5.0f, 5.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
                root.addOrReplaceChild("seg4", CubeListBuilder.create().texOffs(0, 22).addBox(-2.0f, -4.0f, 10.0f, 4.0f, 4.0f, 4.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
                root.addOrReplaceChild("seg5", CubeListBuilder.create().texOffs(16, 22).addBox(-2.0f, -4.0f, 14.0f, 4.0f, 4.0f, 4.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
                root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(32, 22).addBox(-1.5f, -3.0f, 18.0f, 3.0f, 3.0f, 6.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
            }
            case 2 -> {
                root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0f, -4.0f, -8.0f, 8.0f, 16.0f, 8.0f), PartPose.offsetAndRotation(0.0f, 20.0f, 0.0f, 1.5708f, 0.0f, 0.0f));
                root.addOrReplaceChild("body2", CubeListBuilder.create().texOffs(32, 0).addBox(-4.0f, -8.0f, 8.0f, 8.0f, 8.0f, 8.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
                root.addOrReplaceChild("ring_a", CubeListBuilder.create().texOffs(0, 24).addBox(-5.0f, -9.0f, -6.0f, 10.0f, 2.0f, 10.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
                root.addOrReplaceChild("ring_b", CubeListBuilder.create().texOffs(0, 36).addBox(-5.0f, -9.0f, 2.0f, 10.0f, 2.0f, 10.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
                root.addOrReplaceChild("valve_a", CubeListBuilder.create().texOffs(40, 24).addBox(-3.0f, -7.0f, -14.0f, 6.0f, 6.0f, 6.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
                root.addOrReplaceChild("valve_b", CubeListBuilder.create().texOffs(40, 36).addBox(-3.0f, -7.0f, 16.0f, 6.0f, 6.0f, 6.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
            }
            case 3 -> {
                root.addOrReplaceChild("brain", CubeListBuilder.create().texOffs(0, 0).addBox(-6.0f, -19.0f, -7.0f, 12.0f, 10.0f, 14.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
                root.addOrReplaceChild("cereb", CubeListBuilder.create().texOffs(0, 24).addBox(-4.0f, -13.0f, 4.0f, 8.0f, 6.0f, 8.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
                root.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 38).addBox(-2.0f, -9.0f, -2.0f, 4.0f, 6.0f, 4.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
                float[][] tPos = {{-5, -5}, {-5, 3}, {3, -5}, {3, 3}};
                for (int i = 0; i < 4; i++) {
                    root.addOrReplaceChild("tent_a" + i, CubeListBuilder.create().texOffs(32 + 8 * i, 24).addBox(-1.0f, 0.0f, -1.0f, 2.0f, 10.0f, 2.0f), PartPose.offset(tPos[i][0] + 1.0f, 14.0f, tPos[i][1] + 1.0f));
                    root.addOrReplaceChild("tent_b" + i, CubeListBuilder.create().texOffs(32 + 8 * i, 36).addBox(-1.0f, 0.0f, -1.0f, 2.0f, 10.0f, 2.0f), PartPose.offset(tPos[i][0] * 0.5f, 15.0f, tPos[i][1] * 0.5f));
                }
            }
            case 4 -> {
                root.addOrReplaceChild("eye", CubeListBuilder.create().texOffs(0, 0).addBox(-6.0f, -18.0f, -6.0f, 12.0f, 12.0f, 12.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
                root.addOrReplaceChild("nerve", CubeListBuilder.create().texOffs(0, 24).addBox(-2.0f, -14.0f, 6.0f, 4.0f, 4.0f, 10.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
                root.addOrReplaceChild("tend_a", CubeListBuilder.create().texOffs(28, 24).addBox(-5.0f, -16.0f, 6.0f, 2.0f, 2.0f, 8.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
                root.addOrReplaceChild("tend_b", CubeListBuilder.create().texOffs(28, 34).addBox(3.0f, -16.0f, 6.0f, 2.0f, 2.0f, 8.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
                root.addOrReplaceChild("tend_c", CubeListBuilder.create().texOffs(0, 38).addBox(-5.0f, -10.0f, 6.0f, 2.0f, 2.0f, 8.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
                root.addOrReplaceChild("tend_d", CubeListBuilder.create().texOffs(20, 38).addBox(3.0f, -10.0f, 6.0f, 2.0f, 2.0f, 8.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
            }
            default -> {
                root.addOrReplaceChild("shell", CubeListBuilder.create().texOffs(0, 0).addBox(-7.0f, -13.0f, -8.0f, 14.0f, 6.0f, 16.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
                root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 22).addBox(-3.0f, -11.0f, -13.0f, 6.0f, 5.0f, 6.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
                root.addOrReplaceChild("claw_a", CubeListBuilder.create().texOffs(24, 22).addBox(-7.0f, -9.0f, -17.0f, 3.0f, 3.0f, 9.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
                root.addOrReplaceChild("claw_b", CubeListBuilder.create().texOffs(0, 34).addBox(4.0f, -9.0f, -17.0f, 3.0f, 3.0f, 9.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
                root.addOrReplaceChild("spike_a", CubeListBuilder.create().texOffs(48, 34).addBox(-4.0f, -17.0f, -2.0f, 2.0f, 4.0f, 2.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
                root.addOrReplaceChild("spike_b", CubeListBuilder.create().texOffs(56, 34).addBox(2.0f, -17.0f, 2.0f, 2.0f, 4.0f, 2.0f), PartPose.offset(0.0f, 24.0f, 0.0f));
                float[][] legs = {{-8, -5}, {8, -5}, {-8, 0}, {8, 0}, {-8, 5}, {8, 5}};
                for (int i = 0; i < 6; i++) {
                    float dir = (i % 2 == 0) ? -0.35f : 0.35f;
                    root.addOrReplaceChild("leg" + i, CubeListBuilder.create().texOffs(8 * i, 46).addBox(-1.0f, 0.0f, -1.0f, 2.0f, 8.0f, 2.0f),
                            PartPose.offsetAndRotation(legs[i][0], 16.0f, legs[i][1], 0.0f, 0.0f, dir));
                }
            }
        }
        return LayerDefinition.create(data, 64, 64);
    }

    @Override
    public void setupAnim(T state) {
        super.setupAnim(state);
        float swing = Mth.cos(state.walkAnimationPos * 0.9f) * 0.65f * state.walkAnimationSpeed;
        float idle = Mth.sin(state.ageInTicks * 0.14f) * 0.12f;

        for (ModelPart p : animLeft) p.xRot = swing + idle;
        for (ModelPart p : animRight) p.xRot = -swing - idle;

        if (headPart != null) {
            headPart.yRot = state.yRot * 0.017453292f;
            headPart.xRot = state.xRot * 0.017453292f;
        }

        if (variant == 0 && armL != null && armR != null && state.walkAnimationSpeed > 0.1f) {
            float lunge = Mth.sin(state.ageInTicks * 0.35f) * 0.55f * state.walkAnimationSpeed;
            armL.xRot = -0.85f + lunge;
            armR.xRot = -0.85f - lunge;
        }

        for (int i = 0; i < pulseParts.size(); i++) {
            pulseParts.get(i).yRot = Mth.sin(state.ageInTicks * 0.22f + i) * 0.18f;
        }
    }
}