package com.unrealdinnerbone.config.api;

import com.unrealdinnerbone.config.config.*;
import com.unrealdinnerbone.config.config.ConfigCategory;
import com.unrealdinnerbone.config.config.ConfigValue;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public class ConfigCreator {

    protected final ConfigCategory category;
    protected boolean checkForDuplicates;

    public ConfigCreator(ConfigCategory category) {
        this.category = category;
        this.checkForDuplicates = true;
    }

    protected ConfigCreator(ConfigCreator category) {
        this.category = category.category;
        this.checkForDuplicates = category.checkForDuplicates;
    }

    public <D, R extends ConfigValue<D>> R create(R configValue) {
        category.add(configValue, checkForDuplicates);
        return configValue;
    }

    public <D, R extends ConfigValue<D>> R create(R configValue, @Nullable String comment) {
        configValue.setComment(comment);
        category.add(configValue, checkForDuplicates);
        return configValue;
    }

    public <D, R extends ConfigValue<D>> R create(Function<Provider, R> creatorFunction) {
        return create(creatorFunction.apply(category.getProvider()));
    }

    public <D, R extends ConfigValue<D>> R create(Function<Provider, R> creatorFunction, @Nullable String comment) {
        return create(creatorFunction.apply(category.getProvider()), comment);
    }

    public ConfigCategory createCategory(String name) {
        return create(new ConfigCategory(category.getProvider(), name));
    }

    public ConfigCategory createCategory(String name, @Nullable String comment) {
        return create(new ConfigCategory(category.getProvider(), name, comment));
    }

    public <T> T createCategory(String name, Function<ConfigCreator, T> creatorFunction) {
        ConfigCreator group = createCategory(name).getCreator();
        return creatorFunction.apply(group);
    }

    public <T> T createCategory(String name, @Nullable String comment, Function<ConfigCreator, T> creatorFunction) {
        ConfigCreator group = createCategory(name, comment).getCreator();
        return creatorFunction.apply(group);
    }

    public <T> T createCategory(String name, Function<ConfigCreator, T> creatorFunction, @Nullable String comment) {
        return createCategory(name, comment, creatorFunction);
    }

    public <T> ConfigValue<T> createGeneric(String key, @Nullable T defaultValue, Class<T> clazz) {
        return create(new TypedConfigValue<>(category.getProvider(), key, defaultValue, clazz));
    }

    public <T> ConfigValue<T> createGeneric(String key, @Nullable T defaultValue, Class<T> clazz, @Nullable String comment) {
        return create(new TypedConfigValue<>(category.getProvider(), key, defaultValue, clazz, comment));
    }

    public <K, V> MapConfigValue<K, V> createMap(String key, Map<K, V> defaultValue, Class<K> kClass, Class<V> vClass) {
        return create(new MapConfigValue<>(category.getProvider(), key, defaultValue, kClass, vClass));
    }

    public <K, V> MapConfigValue<K, V> createMap(String key, Map<K, V> defaultValue, Class<K> kClass, Class<V> vClass, @Nullable String comment) {
        return create(new MapConfigValue<>(category.getProvider(), key, defaultValue, kClass, vClass, comment));
    }

    public <V> MapConfigValue<String, V> createMap(String key, Map<String, V> defaultValue, Class<V> clazz) {
        return createMap(key, defaultValue, String.class, clazz);
    }

    public <V> MapConfigValue<String, V> createMap(String key, Map<String, V> defaultValue, Class<V> clazz, @Nullable String comment) {
        return createMap(key, defaultValue, String.class, clazz, comment);
    }

    public ConfigValue<Boolean> createBoolean(String key, boolean defaultValue) {
        return createGeneric(key, defaultValue, Boolean.class);
    }

    public ConfigValue<Boolean> createBoolean(String key, boolean defaultValue, @Nullable String comment) {
        return createGeneric(key, defaultValue, Boolean.class, comment);
    }

    public ConfigValue<Double> createDouble(String key, double defaultValue) {
        return createGeneric(key, defaultValue, Double.class);
    }

    public ConfigValue<Double> createDouble(String key, double defaultValue, @Nullable String comment) {
        return createGeneric(key, defaultValue, Double.class, comment);
    }

    public <E extends Enum<E>> ConfigValue<E> createEnum(String key, E defaultValue, Class<E> eClass) {
        return createGeneric(key, defaultValue, eClass);
    }

    public <E extends Enum<E>> ConfigValue<E> createEnum(String key, E defaultValue, Class<E> eClass, @Nullable String comment) {
        return createGeneric(key, defaultValue, eClass, comment);
    }

    public <E> ListConfigValue<E> createList(String key, List<E> defaultValue, Class<E> clazz) {
        return create(new ListConfigValue<>(category.getProvider(), key, defaultValue, clazz));
    }

    public <E> ListConfigValue<E> createList(String key, List<E> defaultValue, Class<E> clazz, @Nullable String comment) {
        return create(new ListConfigValue<>(category.getProvider(), key, defaultValue, clazz, comment));
    }

    public <E> ListConfigValue<E> createList(String key, Class<E> clazz) {
        return createList(key, new ArrayList<>(), clazz);
    }

    public <E> ListConfigValue<E> createList(String key, Class<E> clazz, @Nullable String comment) {
        return createList(key, new ArrayList<>(), clazz, comment);
    }

    public ConfigValue<Float> createFloat(String key, float defaultValue) {
        return createGeneric(key, defaultValue, Float.class);
    }

    public ConfigValue<Float> createFloat(String key, float defaultValue, @Nullable String comment) {
        return createGeneric(key, defaultValue, Float.class, comment);
    }

    public ConfigValue<Integer> createInteger(String key, int defaultValue) {
        return createGeneric(key, defaultValue, Integer.class);
    }

    public ConfigValue<Integer> createInteger(String key, int defaultValue, @Nullable String comment) {
        return createGeneric(key, defaultValue, Integer.class, comment);
    }

    public ConfigValue<String> createString(String key, String defaultValue) {
        return createGeneric(key, defaultValue, String.class);
    }

    public ConfigValue<String> createString(String key, String defaultValue, @Nullable String comment) {
        return createGeneric(key, defaultValue, String.class, comment);
    }
    public void setCheckForDuplicates(boolean checkForDuplicates) {
        this.checkForDuplicates = checkForDuplicates;
    }
}
