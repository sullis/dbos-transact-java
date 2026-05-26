package dev.dbos.transact.json;

import tools.jackson.core.JacksonException;

public class JsonRuntimeException extends RuntimeException {
  public JsonRuntimeException(JacksonException cause) {
    super(cause.getMessage(), cause);
    setStackTrace(cause.getStackTrace());
    for (var suppressed : cause.getSuppressed()) {
      addSuppressed(suppressed);
    }
  }
}
