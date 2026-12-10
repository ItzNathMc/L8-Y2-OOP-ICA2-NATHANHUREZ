# ICA2 - Help Desk

Aoife Byrne - L8 Year 2 - COMP C8Z03 Object-Oriented Programming

## Overview

## Class diagram

```mermaid
classDiagram
    accTitle: ...
    accDescr: ...
```

**Diagram description.** ...

## Workflow diagram

```mermaid
classDiagram
    accTitle: Diagram
    accDescr: Ticket main class with its sub classes

    class Ticket {
<<sealed abstract>>
-int id
-Status status
-LocalDateTime postedDateTime
-Agent agent
-Set<String> tags
+Ticket()
+getId() String
+getTags() Set<String>
+getStatus() Status
+getPostedDateTime() LocalDateTime
}
class BugReport {
<<final>>
-reproduced boolean
}
class FeatureRequest {
<<final>>
-complexity int
}
class Incident {
<<final>>
+severity int
}
class Priority {
<<enumeration>>
LOW
MEDIUM
HIGH
CRITICAL
}
class Status{
<<enumeration>>
OPEN
IN_PROGRESS
BLOCKED
DONE
}

Ticket <|-- BugReport
Ticket <|-- FeatureRequest
Ticket <|-- Incident
Ticket --> Priority
Ticket --> Status
```

**Diagram description.** ...

## Collection choice table

## Design decisions

## Testing

<img src="docs/images/coverage-summary.png" alt="IntelliJ coverage summary showing 82% line coverage for ica2.model, ica2.api and the help desk classes" width="700">

## Debugging log

<img src="docs/images/debug-1.png" alt="IntelliJ debugger stopped in processIntake, with the Variables pane showing an empty queue" width="700">

## Reflection

## AI declaration