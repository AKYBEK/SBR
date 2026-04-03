package net.arna.jcraft.common.effects;

import net.arna.jcraft.JCraft;
import net.arna.jcraft.api.component.living.CommonStandComponent;
import net.arna.jcraft.api.stand.StandTypeUtil;
import net.arna.jcraft.common.util.JUtils;
import net.arna.jcraft.platform.JComponentPlatformUtils;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeMap;

public class StandAwakeningEffect extends MobEffect {
    public StandAwakeningEffect() {
        super(MobEffectCategory.BENEFICIAL, 0xFFD700);
    }

    @Override
    public boolean isDurationEffectTick(final int duration, final int amplifier) {
        return false;
    }

    @Override
    public void removeAttributeModifiers(final LivingEntity entity, final AttributeMap attributes, final int amplifier) {
        super.removeAttributeModifiers(entity, attributes, amplifier);

        if (entity.level().isClientSide()) {
            return;
        }

        final CommonStandComponent standData = JComponentPlatformUtils.getStandComponent(entity);
        final RandomSource random = RandomSource.create();
        standData.setType(StandTypeUtil.getRandom(random));

        if (entity instanceof ServerPlayer player) {
            JUtils.maySendStandAboutInfo(player);
        }

        entity.unRide();
        JCraft.summon(entity.level(), entity);
    }
}
