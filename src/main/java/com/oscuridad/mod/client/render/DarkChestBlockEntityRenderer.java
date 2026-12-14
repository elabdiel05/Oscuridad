package com.oscuridad.mod.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.oscuridad.mod.OscuridadMod;
import com.oscuridad.mod.block.ModBlocks;
import com.oscuridad.mod.blockentity.DarkChestBlockEntity;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BrightnessCombiner;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.DoubleBlockCombiner;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.ChestType;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public class DarkChestBlockEntityRenderer implements BlockEntityRenderer<DarkChestBlockEntity, DarkChestBlockEntityRenderer.DarkChestRenderState> {
    private final ModelPart single;
    private final ModelPart left;
    private final ModelPart right;

    public DarkChestBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
        this.single = context.bakeLayer(ModelLayers.CHEST);
        this.left = context.bakeLayer(ModelLayers.DOUBLE_CHEST_LEFT);
        this.right = context.bakeLayer(ModelLayers.DOUBLE_CHEST_RIGHT);
    }

    @Override
    public DarkChestRenderState createRenderState() {
        return new DarkChestRenderState();
    }

    @Override
    public void extractRenderState(DarkChestBlockEntity entity, DarkChestRenderState state, float partialTick,
                                   Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        BlockEntityRenderer.super.extractRenderState(entity, state, partialTick, cameraPosition, breakProgress);
        BlockState blockState = entity.getBlockState();
        state.isChest = blockState.getBlock() instanceof ChestBlock;
        if (!state.isChest) return;

        state.type = blockState.getValue(ChestBlock.TYPE);
        state.facing = blockState.getValue(ChestBlock.FACING);
        state.isBloodwood = blockState.is(ModBlocks.BLOODWOOD.chest());

        Level level = entity.getLevel();
        if (level != null && blockState.getBlock() instanceof ChestBlock chest) {
            DoubleBlockCombiner.NeighborCombineResult<? extends ChestBlockEntity> combiner =
                    chest.combine(blockState, level, entity.getBlockPos(), true);
            state.open = combiner.apply(ChestBlock.opennessCombiner(entity)).get(partialTick);
            state.lightCoords = combiner.apply(new BrightnessCombiner<>()).applyAsInt(state.lightCoords);
        } else {
            state.open = entity.getOpenNess(partialTick);
        }
    }

    @Override
    public void submit(DarkChestRenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera) {
        if (!state.isChest) return;

        float open = 1.0f - state.open;
        open = 1.0f - open * open * open;

        String wood = state.isBloodwood ? "bloodwood" : "abyssal";
        ModelPart model = switch (state.type) {
            case LEFT -> left;
            case RIGHT -> right;
            default -> single;
        };
        String suffix = switch (state.type) {
            case LEFT -> "_left";
            case RIGHT -> "_right";
            default -> "";
        };
        Identifier texture = OscuridadMod.id("textures/entity/chest/" + wood + suffix + ".png");

        float degrees = switch (state.facing) {
            case WEST -> 90f;
            case NORTH -> 180f;
            case EAST -> 270f;
            default -> 0f;
        };

        poseStack.pushPose();
        poseStack.translate(0.5f, 0.5f, 0.5f);
        poseStack.mulPose(Axis.YP.rotationDegrees(-degrees));
        poseStack.translate(-0.5f, -0.5f, -0.5f);

        ModelPart lid = model.getChild("lid");
        ModelPart lock = model.getChild("lock");
        lid.xRot = -(open * (float) (Math.PI / 2));
        lock.xRot = lid.xRot;

        RenderType renderType = RenderTypes.entityCutout(texture);
        collector.submitModelPart(model.getChild("bottom"), poseStack, renderType, state.lightCoords, OverlayTexture.NO_OVERLAY, null);
        collector.submitModelPart(lid, poseStack, renderType, state.lightCoords, OverlayTexture.NO_OVERLAY, null);
        collector.submitModelPart(lock, poseStack, renderType, state.lightCoords, OverlayTexture.NO_OVERLAY, null);

        poseStack.popPose();
    }

    public static class DarkChestRenderState extends BlockEntityRenderState {
        public boolean isChest;
        public ChestType type = ChestType.SINGLE;
        public Direction facing = Direction.SOUTH;
        public boolean isBloodwood;
        public float open;
    }
}