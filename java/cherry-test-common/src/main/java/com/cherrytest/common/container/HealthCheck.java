package com.cherrytest.common.container;

import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * How Cherry Test decides that an image service is ready: a command inside the service container that exits
 * with status 0, or, when {@code exec} is empty, a socket listening on the port. Without {@code timeoutSecs}
 * the job waits until the service is healthy or stops.
 */
public record HealthCheck(List<String> exec, @Nullable Long timeoutSecs) {
    public HealthCheck {
        exec = List.copyOf(exec);
    }
}
