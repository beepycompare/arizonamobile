package com.airbnb.lottie.model.animatable;

import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ColorKeyframeAnimation;
import com.airbnb.lottie.value.Keyframe;
import java.util.List;
public class AnimatableColorValue extends BaseAnimatableValue<Integer, Integer> {
    @Override
    public List getKeyframes() {
        return super.getKeyframes();
    }

    @Override
    public boolean isStatic() {
        return super.isStatic();
    }

    @Override
    public String toString() {
        return super.toString();
    }

    public AnimatableColorValue(List<Keyframe<Integer>> list) {
        super((List) list);
    }

    @Override
    public BaseKeyframeAnimation<Integer, Integer> createAnimation() {
        return new ColorKeyframeAnimation(this.keyframes);
    }
}
