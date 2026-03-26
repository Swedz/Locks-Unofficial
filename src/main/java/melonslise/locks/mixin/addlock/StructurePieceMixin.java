package melonslise.locks.mixin.addlock;

import net.minecraft.world.level.levelgen.structure.StructurePiece;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(StructurePiece.class)
public abstract class StructurePieceMixin {

//    @Inject(method = "placeBlock", at = @At(value = "TAIL"))
//    public void lockPlace(WorldGenLevel level, BlockState blockState, int x, int y, int z, BoundingBox boundingBox, CallbackInfo ci) {
//        LocksUtil.lockChunk(level, level.getLevel(), new BlockPos(x, y, z), RandomSource.create());
//    }
//
//    @Inject(method = "createChest(Lnet/minecraft/world/level/ServerLevelAccessor;Lnet/minecraft/world/level/levelgen/structure/BoundingBox;Lnet/minecraft/util/RandomSource;Lnet/minecraft/core/BlockPos;Lnet/minecraft/resources/ResourceLocation;Lnet/minecraft/world/level/block/state/BlockState;)Z", at = @At(value = "RETURN", ordinal = 0))
//    public void lockChest(ServerLevelAccessor levelAccessor, BoundingBox boundingBox, RandomSource randomSource, BlockPos blockPos, ResourceLocation resourceLocation, BlockState blockState, CallbackInfoReturnable<Boolean> cir) {
//        LocksUtil.lockChunk(levelAccessor, levelAccessor.getLevel(), blockPos, RandomSource.create());
//    }
//
//    @Inject(method = "createDispenser", at = @At(value = "RETURN", ordinal = 0))
//    public void lockDispenser(WorldGenLevel level, BoundingBox boundingBox, RandomSource randomSource, int x, int y, int z, Direction direction, ResourceLocation resourceLocation, CallbackInfoReturnable<Boolean> cir) {
//        LocksUtil.lockChunk(level, level.getLevel(), new BlockPos(x, y, z), RandomSource.create());
//    }
}
