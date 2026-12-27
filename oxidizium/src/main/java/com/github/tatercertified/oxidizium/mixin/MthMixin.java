package com.github.tatercertified.oxidizium.mixin;

import com.github.tatercertified.oxidizium.utils.annotation.*;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.github.tatercertified.mixinconstraints.annotations.IfBoolean;
import com.github.tatercertified.mixinconstraints.annotations.IfMinecraftVersion;
import net.minecraft.util.Mth;
import org.apache.commons.lang3.math.Fraction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

import static com.github.tatercertified.oxidizium.Oxidizium.NATIVE;

@Mixin(Mth.class)
public class MthMixin {
    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    @IfMinecraftVersion(minVersion = "1.21.11")
    @IfBoolean(booleanPath = "com.github.tatercertified.oxidizium.Config", booleanMethodName = "isLithiumOptimizationEnabled", negate = true)
    @Overwrite(aliases = "method_15374")
    public static float sin(double value) {
        return NATIVE.sin_double(value);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    @IfMinecraftVersion(minVersion = "1.21.11")
    @IfBoolean(booleanPath = "com.github.tatercertified.oxidizium.Config", booleanMethodName = "isLithiumOptimizationEnabled", negate = true)
    @Overwrite
    public static float cos(double value) {
        return NATIVE.cos_double(value);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    @IfMinecraftVersion(maxVersion = "1.21.10")
    @IfBoolean(booleanPath = "com.github.tatercertified.oxidizium.Config", booleanMethodName = "isLithiumOptimizationEnabled", negate = true)
    @Overwrite
    public static float method_15374(float value) {
        return NATIVE.sin_float(value);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    @IfMinecraftVersion(maxVersion = "1.21.10")
    @IfBoolean(booleanPath = "com.github.tatercertified.oxidizium.Config", booleanMethodName = "isLithiumOptimizationEnabled", negate = true)
    @Overwrite
    public static float method_15362(float value) {
        return NATIVE.cos_float(value);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "sqrt")
    @Overwrite
    public static float sqrt(@PositiveOnly float value) {
        return NATIVE.sqrt_float(value);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "float floor")
    @Overwrite
    public static int floor(float value) {
        return NATIVE.floor_float(value);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "double floor")
    @Overwrite
    public static int floor(double value) {
        return NATIVE.floor_double(value);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "double lfloor")
    @Overwrite
    public static long lfloor(double value) {
        return NATIVE.floor_long(value);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "float lfloor")
    @Overwrite
    public static float abs(float value) {
        return NATIVE.abs_float(value);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "abs")
    @Overwrite
    public static int abs(int value) {
        return NATIVE.abs_int(value);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "float ceil")
    @Overwrite
    public static int ceil(float value) {
        return NATIVE.ceil_float(value);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "double ceil")
    @Overwrite
    public static int ceil(double value) {
        return NATIVE.ceil_double(value);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "int clamp")
    @IfMinecraftVersion(maxVersion = "26.3")
    @Overwrite
    public static int clamp(int value, @Min int min, @Max int max) {
        return NATIVE.clamp_int(value, min, max);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "long clamp")
    @IfMinecraftVersion(minVersion = "1.20.2", maxVersion = "26.3")
    @Overwrite
    public static long clamp(long value, @Min long min, @Max long max) {
        return NATIVE.clamp_long(value, min, max);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "float clamp")
    @IfMinecraftVersion(maxVersion = "26.3")
    @Overwrite
    public static float clamp(float value, @Min float min, @Max float max) {
        return NATIVE.clamp_float(value, min, max);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "double clamp")
    @IfMinecraftVersion(maxVersion = "26.3")
    @Overwrite
    public static double clamp(double value, @Min double min, @Max double max) {
        return NATIVE.clamp_double(value, min, max);
    }

    @IfMinecraftVersion(maxVersion = "1.21.10")
    @WrapMethod(method = "clampedLerp(DDD)D")
    private static double oxidizium$clampedLerpD1(double factor, double min, double max, Operation<Double> original) {
        return NATIVE.clamp_lerp_double(factor, min, max);
    }

    @IfMinecraftVersion(minVersion = "1.21.11")
    @WrapMethod(method = "clampedLerp(DDD)D")
    private static double oxidizium$clampedLerpD2(double factor, double min, double max, Operation<Double> original) {
        return NATIVE.clamp_lerp_double(min, max, factor);
    }

    @IfMinecraftVersion(minVersion = "1.17.1", maxVersion = "1.21.10")
    @WrapMethod(method = "clampedLerp(FFF)F")
    private static float oxidizium$clampedLerpF1(float factor, float min, float max, Operation<Float> original) {
        return NATIVE.clamp_lerp_float(factor, min, max);
    }

    @IfMinecraftVersion(minVersion = "1.21.11")
    @WrapMethod(method = "clampedLerp(FFF)F")
    private static float oxidizium$clampedLerpF2(float factor, float min, float max, Operation<Float> original) {
        return NATIVE.clamp_lerp_float(min, max, factor);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    @IfMinecraftVersion(minVersion = "1.21.11")
    @Overwrite
    public static int absMax(int i, int j) {
        return NATIVE.abs_max_int(i, j);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    @IfMinecraftVersion(minVersion = "1.21.11")
    @Overwrite
    public static float absMax(float f, float g) {
        return NATIVE.abs_max_float(f, g);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    @IfMinecraftVersion(minVersion = "1.21.11")
    @Overwrite
    public static int chessboardDistance(int i, int j, int k, int l) {
        return NATIVE.abs_max_difference(i, j, k, l);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "abs max")
    @Overwrite
    public static double absMax(double a, double b) {
        return NATIVE.abs_max(a, b);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "floor div")
    @IfMinecraftVersion(minVersion = "1.19.4")
    @Overwrite
    public static int floorDiv(int dividend, @NonZero int divisor) {
        return NATIVE.floor_div(dividend, divisor);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "float approx eq")
    @IfMinecraftVersion(minVersion = "1.14.4")
    @Overwrite
    public static boolean equal(float a, float b) {
        return NATIVE.approximately_equals_float(a, b);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "double approx eq")
    @IfMinecraftVersion(minVersion = "1.15")
    @Overwrite
    public static boolean equal(double a, double b) {
        return NATIVE.approximately_equals_double(a, b);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "int floor mod")
    @Overwrite
    public static int positiveModulo(int dividend, @NonZero int divisor) {
        return NATIVE.floor_mod_int(dividend, divisor);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "float floor mod")
    @Overwrite
    public static float positiveModulo(float dividend, @NonZero float divisor) {
        return NATIVE.floor_mod_float(dividend, divisor);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "double floor mod")
    @Overwrite
    public static double positiveModulo(double dividend, @NonZero double divisor) {
        return NATIVE.floor_mod_double(dividend, divisor);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "is multiple of")
    @IfMinecraftVersion(minVersion = "1.19.4")
    @Overwrite
    public static boolean isMultipleOf(int a, @NonZero int b) {
        return NATIVE.is_multiple_of(a, b);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "pack degrees")
    @IfMinecraftVersion(minVersion = "1.21.2")
    @Overwrite
    public static byte packDegrees(float degrees) {
        return NATIVE.pack_degrees(degrees);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "unpack degrees")
    @IfMinecraftVersion(minVersion = "1.21.2")
    @Overwrite
    public static float unpackDegrees(byte packedDegrees) {
        return NATIVE.unpack_degrees(packedDegrees);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "int wrap degrees")
    @Overwrite
    public static int wrapDegrees(int degrees) {
        return NATIVE.wrap_degrees_int(degrees);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "long wrap degrees")
    @IfMinecraftVersion(minVersion = "1.21.2")
    @Overwrite
    public static float wrapDegrees(long degrees) {
        return NATIVE.wrap_degrees_long(degrees);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "float wrap degrees")
    @Overwrite
    public static float wrapDegrees(float degrees) {
        return NATIVE.wrap_degrees_float(degrees);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "double wrap degrees")
    @Overwrite
    public static double wrapDegrees(double degrees) {
        return NATIVE.wrap_degrees_double(degrees);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "subtract angles")
    @Overwrite
    public static float degreesDifference(float start, float end) {
        return NATIVE.subtract_angles(start, end);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "angle between")
    @Overwrite
    public static float degreesDifferenceAbs(float first, float second) {
        return NATIVE.angle_between(first, second);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "clamp angle")
    @IfMinecraftVersion(minVersion = "1.18")
    @Overwrite
    public static float rotateIfNecessary(float value, float mean, float delta) {
        return NATIVE.clamp_angle(value, mean, delta);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "step towards")
    @IfMinecraftVersion(minVersion = "1.16")
    @Overwrite
    public static float approach(float from, float to, float step) {
        return NATIVE.step_towards(from, to, step);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "step unwrapped towards")
    @IfMinecraftVersion(minVersion = "1.16")
    @Overwrite
    public static float approachDegrees(float from, float to, float step) {
        return NATIVE.step_unwrapped_angle_towards(from, to, step);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "smallest power of 2")
    @Overwrite
    public static int smallestEncompassingPowerOfTwo(int value) {
        return NATIVE.smallest_encompassing_power_of_two(value);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "smallest square side len")
    @IfMinecraftVersion(minVersion = "1.21.6")
    @Overwrite
    public static int smallestSquareSide(@PositiveOnly int value) {
        return NATIVE.smallest_encompassing_square_side_length(value);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "is power of 2")
    @Overwrite
    public static boolean isPowerOfTwo(int value) {
        return NATIVE.is_power_of_two(value);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "ceil log 2")
    @IfMinecraftVersion(minVersion = "1.18")
    @Overwrite
    public static int ceillog2(int value) {
        return NATIVE.ceil_log_2(value);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "floor log 2")
    @IfMinecraftVersion(minVersion = "1.18.1")
    @Overwrite
    public static int log2(int value) {
        return NATIVE.floor_log_2(value);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    @IfMinecraftVersion(minVersion = "1.21.9")
    @Overwrite
    public static long ceilLong(double value) {
        return NATIVE.ceil_long(value);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    @IfMinecraftVersion(minVersion = "1.19.4", maxVersion = "1.21.1")
    @Overwrite
    public static int method_15353(float r, float g, float b) {
        return NATIVE.pack_rgb(r, g, b);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     * Mojang, if you are reading this, learn how to get the fractional part.
     * Negative values should return negative fractional parts!!!
     */
    // @Config(name = "float fraction")
    @IfMinecraftVersion(minVersion = "1.15")
    @Overwrite
    public static float frac(float value) {
        return NATIVE.fractional_part_float(value);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     * Mojang, if you are reading this, learn how to get the fractional part.
     * Negative values should return negative fractional parts!!!
     */
    // @Config(name = "double fraction")
    @Overwrite
    public static double frac(double value) {
        return NATIVE.fractional_part_double(value);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "hashcode")
    @Deprecated
    @Overwrite
    public static long getSeed(int x, int y, int z) {
        return NATIVE.hash_code(x, y, z);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "double get lerp")
    @IfMinecraftVersion(minVersion = "1.16")
    @Overwrite
    public static double inverseLerp(double value, double start, double end) {
        return NATIVE.get_lerp_progress_double(value, start, end);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "float get lerp")
    @IfMinecraftVersion(minVersion = "1.18")
    @Overwrite
    public static float inverseLerp(float value, float start, float end) {
        return NATIVE.get_lerp_progress_float(value, start, end);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "atan 2")
    @Overwrite
    public static double atan2(double y, double x) {
        return NATIVE.atan_2(y, x);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "float inverse sqrt")
    @IfMinecraftVersion(minVersion = "1.19.4")
    @Overwrite
    public static float invSqrt(float x) {
        return NATIVE.inverse_sqrt_float(x);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "double inverse sqrt")
    @IfMinecraftVersion(minVersion = "1.19.4")
    @Overwrite
    public static double invSqrt(double x) {
        return NATIVE.inverse_sqrt_double(x);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    @Deprecated
    @Overwrite
    public static double fastInvSqrt(double x) {
        return NATIVE.fast_inverse_sqrt(x);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    @IfMinecraftVersion(minVersion = "1.15", maxVersion = "1.19.3")
    @Overwrite
    public static float method_22858(float x) {
        return NATIVE.fast_inverse_sqrt_float(x);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "fast inverse cbrt")
    @IfMinecraftVersion(minVersion = "1.15")
    @Overwrite
    public static float fastInvCubeRoot(float x) {
        return NATIVE.fast_inverse_cbrt(x);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "hsv to rgb")
    @Overwrite
    public static int hsvToRgb(@PositiveOnly float hue, @PositiveOnly float saturation, @PositiveOnly float value) {
        return NATIVE.hsv_to_rgb(hue, saturation, value);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "hsv to argb")
    @IfMinecraftVersion(minVersion = "1.21")
    @Overwrite
    public static int hsvToArgb(@PositiveOnly float hue, @PositiveOnly float saturation, @PositiveOnly float value, @PositiveOnly int alpha) {
        return NATIVE.hsv_to_argb(hue, saturation, value, alpha);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "ideal hash")
    @IfMinecraftVersion(minVersion = "1.15")
    @Overwrite
    public static int murmurHash3Mixer(int value) {
        return NATIVE.ideal_hash(value);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "int lerp")
    @IfMinecraftVersion(minVersion = "1.19.4")
    @Overwrite
    public static int lerpInt(float delta, int start, int end) {
        return NATIVE.lerp_int(delta, start, end);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "lerp positive")
    @IfMinecraftVersion(minVersion = "1.20.2")
    @Overwrite
    public static int lerpDiscrete(float delta, int start, int end) {
        return NATIVE.lerp_positive(delta, start, end);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "float lerp")
    @Overwrite
    public static float lerp(float delta, float start, float end) {
        return NATIVE.lerp_float(delta, start, end);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "double lerp")
    @Overwrite
    public static double lerp(double delta, double start, double end) {
        return NATIVE.lerp_double(delta, start, end);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "lerp 2")
    @Overwrite
    public static double lerp2(double deltaX, double deltaY, double x0y0, double x1y0, double x0y1, double x1y1) {
        return NATIVE.lerp_2(deltaX, deltaY, x0y0, x1y0, x0y1, x1y1);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "lerp 3")
    @Overwrite
    public static double lerp3(
            double deltaX,
            double deltaY,
            double deltaZ,
            double x0y0z0,
            double x1y0z0,
            double x0y1z0,
            double x1y1z0,
            double x0y0z1,
            double x1y0z1,
            double x0y1z1,
            double x1y1z1
    ) {
        return NATIVE.lerp_3(deltaX, deltaY, deltaZ, x0y0z0, x1y0z0, x0y1z0, x1y1z0, x0y0z1, x1y0z1, x0y1z1, x1y1z1);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "catmull rom")
    @IfMinecraftVersion(minVersion = "1.19.2")
    @Overwrite
    public static float catmullrom(float delta, float p0, float p1, float p2, float p3) {
        return NATIVE.catmull_rom(delta, p0, p1, p2, p3);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "perlin fade")
    @IfMinecraftVersion(maxVersion = "26.2")
    @Overwrite
    public static double smoothstep(double value) {
        return NATIVE.perlin_fade_double(value);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    @IfMinecraftVersion(minVersion = "26.3")
    @Overwrite
    public static float smoothstep(final float x) {
        return NATIVE.perlin_fade_float(x);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "perlin fade derive")
    @IfMinecraftVersion(minVersion = "1.17", maxVersion = "26.2")
    @Overwrite
    public static double smoothstepDerivative(double value) {
        return NATIVE.perlin_fade_derivative_double(value);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    @IfMinecraftVersion(minVersion = "26.3")
    @Overwrite
    public static float smoothstepDerivative(final float x) {
        return NATIVE.perlin_fade_derivative_float(x);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "sign")
    @Overwrite
    public static int sign(double value) {
        return NATIVE.sign(value);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "float lerp deg")
    @Overwrite
    public static float rotLerp(float delta, float start, float end) {
        return NATIVE.lerp_angle_degrees_float(delta, start, end);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "double lerp deg")
    @IfMinecraftVersion(minVersion = "1.20.2")
    @Overwrite
    public static double rotLerp(double delta, double start, double end) {
        return NATIVE.lerp_angle_degrees_double(delta, start, end);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "lerp rad")
    @IfMinecraftVersion(minVersion = "1.21.2")
    @Overwrite
    public static float rotLerpRad(float delta, float start, float end) {
        return NATIVE.lerp_angle_radians(delta, start, end);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "wrap")
    @IfMinecraftVersion(minVersion = "1.17")
    @Overwrite
    public static float triangleWave(float value, float maxDeviation) {
        return NATIVE.wrap(value, maxDeviation);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "float square")
    @IfMinecraftVersion(minVersion = "1.16")
    @Overwrite
    public static float square(float n) {
        return NATIVE.square_float(n);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "double square")
    @IfMinecraftVersion(minVersion = "1.17")
    @Overwrite
    public static double square(double n) {
        return NATIVE.square_double(n);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "int square")
    @IfMinecraftVersion(minVersion = "1.17")
    @Overwrite
    public static int square(int n) {
        return NATIVE.square_int(n);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "long square")
    @IfMinecraftVersion(minVersion = "1.18")
    @Overwrite
    public static long square(long n) {
        return NATIVE.square_long(n);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "double clamped map")
    @IfMinecraftVersion(minVersion = "1.19.2")
    @Overwrite
    public static double clampedMap(double value, double oldStart, double oldEnd, double newStart, double newEnd) {
        return NATIVE.clamped_map_double(value, oldStart, oldEnd, newStart, newEnd);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "float clamped map")
    @IfMinecraftVersion(minVersion = "1.19.2")
    @Overwrite
    public static float clampedMap(float value, float oldStart, float oldEnd, float newStart, float newEnd) {
        return NATIVE.clamped_map_float(value, oldStart, oldEnd, newStart, newEnd);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "double map")
    @IfMinecraftVersion(minVersion = "1.19.2")
    @Overwrite
    public static double map(double value, double oldStart, double oldEnd, double newStart, double newEnd) {
        return NATIVE.map_double(value, oldStart, oldEnd, newStart, newEnd);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "float map")
    @IfMinecraftVersion(minVersion = "1.19.2")
    @Overwrite
    public static float map(float value, float oldStart, float oldEnd, float newStart, float newEnd) {
        return NATIVE.map_float(value, oldStart, oldEnd, newStart, newEnd);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "round up")
    @IfMinecraftVersion(minVersion = "1.16")
    @Overwrite
    public static int roundToward(int value, @NonZero int divisor) {
        return NATIVE.round_towards_int(value, divisor);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "ceilDiv")
    @IfMinecraftVersion(minVersion = "1.18")
    @Overwrite
    public static int positiveCeilDiv(int a, @NonZero int b) {
        return NATIVE.positive_ceil_div_int(a, b);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "squared hypot")
    @IfMinecraftVersion(minVersion = "1.18.2")
    @Overwrite
    public static double lengthSquared(double a, double b) {
        return NATIVE.squared_hypot(a, b);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "double hypot")
    @IfMinecraftVersion(minVersion = "1.18")
    @Overwrite
    public static double length(double a, double b) {
        return NATIVE.hypot_double(a, b);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "float hypot")
    @IfMinecraftVersion(minVersion = "1.21.2")
    @Overwrite
    public static float length(float a, float b) {
        return NATIVE.hypot_float(a, b);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "squared mag")
    @IfMinecraftVersion(minVersion = "1.18.2")
    @Overwrite
    public static double lengthSquared(double a, double b, double c) {
        return NATIVE.squared_magnitude(a, b, c);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "double mag")
    @IfMinecraftVersion(minVersion = "1.18")
    @Overwrite
    public static double length(double a, double b, double c) {
        return NATIVE.magnitude_double(a, b, c);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    @IfMinecraftVersion(minVersion = "1.17", maxVersion = "1.17.1")
    @Overwrite
    public static double method_33825(int a, double b, int c) {
        return NATIVE.magnitude_int(a, b, c);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "float mag")
    @IfMinecraftVersion(minVersion = "1.21")
    @Overwrite
    public static float lengthSquared(float a, float b, float c) {
        return NATIVE.magnitude_float(a, b, c);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "round down")
    @IfMinecraftVersion(minVersion = "1.18")
    @Overwrite
    public static int quantize(double a, int b) {
        return NATIVE.round_down_to_multiple(a, b);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    // @Config(name = "multiply fract")
    @IfMinecraftVersion(minVersion = "1.20.5")
    @Overwrite
    public static int mulAndTruncate(Fraction fraction, int multiplier) {
        return NATIVE.multiply_fraction(fraction.getNumerator(), fraction.getDenominator(), multiplier);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    @IfMinecraftVersion(minVersion = "26.2")
    @Overwrite
    public static boolean isPowerOfTwo(long input) {
        return NATIVE.is_power_of_2(input);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    @IfMinecraftVersion(minVersion = "26.2")
    @Overwrite
    public static float wrapDegrees90(float angle) {
        return NATIVE.wrap_degrees_90(angle);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    @IfMinecraftVersion(minVersion = "26.2")
    @Overwrite
    public static long roundToward(long input, long multiple) {
        return NATIVE.round_towards_long(input, multiple);
    }

    /**
     * @author QPCrummer
     * @reason Implement in Rust
     */
    @IfMinecraftVersion(minVersion = "26.2")
    @Overwrite
    public static long positiveCeilDiv(long input, long divisor) {
        return NATIVE.positive_ceil_div_long(input, divisor);
    }
}