package com.iqkv.foundation.servicename.shared.exception;

/**
 * Thrown when a requested resource does not exist.
 *
 * <p>Caught by {@code GlobalExceptionHandler}, which maps it to HTTP 404 with a
 * RFC-7807 problem detail body.
 *
 * <p>Usage:
 * <pre>{@code
 * return mapper.findById(id)
 *     .orElseThrow(() -> new ResourceNotFoundException("Example not found: " + id));
 * }</pre>
 *
 * <p>For domain-specific exceptions (e.g. {@code PageNotFoundException}), extend this class
 * rather than {@link RuntimeException} directly so the global handler picks them up automatically.
 */
public class ResourceNotFoundException extends RuntimeException {

  public ResourceNotFoundException(final String message) {
    super(message);
  }

  public ResourceNotFoundException(final String message, final Throwable cause) {
    super(message, cause);
  }
}
