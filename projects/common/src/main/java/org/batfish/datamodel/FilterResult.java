package org.batfish.datamodel;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;

/** Represents the result of applying a Filter (ACL, etc.) to a flow. */
@ParametersAreNonnullByDefault
public class FilterResult {
  private final @Nonnull LineAction _action;
  private final @Nullable Integer _matchLine;
  private final @Nullable TraceElement _traceElement;

  public FilterResult(@Nullable Integer matchLine, LineAction action) {
    this(matchLine, action, null);
  }

  public FilterResult(
      @Nullable Integer matchLine, LineAction action, @Nullable TraceElement traceElement) {
    _action = action;
    _matchLine = matchLine;
    _traceElement = traceElement;
  }

  public @Nonnull LineAction getAction() {
    return _action;
  }

  public @Nullable Integer getMatchLine() {
    return _matchLine;
  }

  /** Returns the trace element of the innermost matching line that provides one for flow traces. */
  public @Nullable TraceElement getTraceElement() {
    return _traceElement;
  }
}
