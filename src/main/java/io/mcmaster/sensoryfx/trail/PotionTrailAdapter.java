package io.mcmaster.sensoryfx.trail;

import io.mcmaster.sensoryfx.preset.TrailPreset;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.AbstractThrownPotion;
import net.minecraft.world.item.alchemy.PotionContents;

/** Thrown-potion trail: fade-in color is the POTION_CONTENTS component color. */
public class PotionTrailAdapter extends GenericTrailAdapter {

    public PotionTrailAdapter(Entity entity, TrailPreset cfg) {
        super(entity, cfg);
    }

    @Override
    public int getTrailFadeInColor() {
        PotionContents contents = ((AbstractThrownPotion) entity).getItem()
                .getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY);
        return contents.getColor();
    }
}