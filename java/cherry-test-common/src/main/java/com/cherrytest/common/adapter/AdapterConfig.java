package com.cherrytest.common.adapter;

import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * A registered adapter; {@code isolate} means it runs only the tests a request names in {@code select}.
 * Without {@code timeoutSecs} the adapter takes the time it takes.
 */
public record AdapterConfig(
        String command, List<String> args, @Nullable Long timeoutSecs, boolean isolate) {
    public AdapterConfig {
        args = List.copyOf(args);
    }

    public AdapterConfig(String command, List<String> args, @Nullable Long timeoutSecs) {
        this(command, args, timeoutSecs, false);
    }
}
