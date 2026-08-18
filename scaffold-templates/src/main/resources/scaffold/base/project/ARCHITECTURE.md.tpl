# Architecture

## Dependency direction

```text
interfaces -> application -> domain
                    |           ^
                    v           |
          output ports     repository port
                    ^           ^
                    |           |
              infrastructure adapters
```

- `domain` owns WorkItem rules and the repository abstraction. It has no Spring dependency.
- `application` orchestrates use cases and owns cache/notification ports.
- `interfaces` translates HTTP input/output.
- `infrastructure` implements ports and conditionally selects Memory or real adapters.

## Sample Domain

`WorkItem` is an aggregate root with OPEN and COMPLETED states. Creating, finding, and completing it exercises persistence, caching, notification, HTTP, health, metrics, tracing, and structured logging without turning the domain model into framework code.

## Adapter selection

The default `local` profile sets all adapter modes to `memory`. Optional generated profiles set one mode to `real`. Application and domain code never inspect these switches.
