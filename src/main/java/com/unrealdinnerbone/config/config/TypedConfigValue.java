package com.unrealdinnerbone.config.config;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.unrealdinnerbone.config.api.Provider;
import com.unrealdinnerbone.config.api.exception.ConfigParseException;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Type;

public class TypedConfigValue<T> extends ConfigValue<T> {

    private final Type type;

    public TypedConfigValue(Provider provider, String id, @Nullable T defaultValue, Type type, String comment) {
        super(provider, id, defaultValue, comment);
        this.type = type;
    }

    public TypedConfigValue(Provider provider, String id, @Nullable T defaultValue, Class<T> type, String comment) {
        super(provider, id, defaultValue, comment);
        this.type = TypeToken.get(type).getType();
    }

    public TypedConfigValue(Provider provider, String id, @Nullable T defaultValue, Type type) {
        this(provider, id, defaultValue, type, null);
    }

    public TypedConfigValue(Provider provider, String id, @Nullable T defaultValue, Class<T> type) {
        this(provider, id, defaultValue, type, null);
    }

    @Override
    protected T serialize(Gson gson, JsonElement jsonElement) {
        return gson.fromJson(jsonElement, type);
    }

    @Override
    protected JsonElement deserialize(Gson gson, T value) {
        return gson.toJsonTree(value);
    }

    public Type getType() {
        return type;
    }
}
