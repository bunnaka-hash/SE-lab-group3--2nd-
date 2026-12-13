# UML Diagram Review — library-draft.puml

## Review findings

| # | Mistake | Rule broken (slide checklist) | Concrete fix |
|---|---|---|---|
| 1 | Database is drawn as an actor. | Actors must be external entities interacting with the system. | Remove Database; it is an internal implementation detail. |
| 2 | Kiosk is drawn as an actor. | Actors represent roles, not access channels. | Remove Kiosk; Member uses the system through a kiosk or desk terminal. |
| 3 | Bob is used as an actor. | Actors represent roles, not individual people. | Replace Bob with Librarian. |
| 4 | Student and Staff have no generalization relationship. | Actors sharing common goals can use generalization. | Draw Student --|> Member and Staff --|> Member. |
| 5 | Email Server is on the primary-actor side. | Primary actors should be left; supporting actors should be right. | Move Email Server to the right. |
| 6 | Database is inside the system boundary but also an actor. | Internal components are not external actors. | Remove the Database actor. |
| 7 | There is no proper Campus Library System boundary. | A system use case diagram needs a clearly named boundary. | Draw rectangle "Campus Library System". |
| 8 | Login includes every other use case. | Include direction must be base use case to included subfunction. | Draw UC-01 ..> UC-11 and equivalent relationships for other identity-requiring use cases. |
| 9 | Borrow book extends Scan card. | Use cases must represent user goals, not individual steps. | Remove Scan card and include Authenticate. |
| 10 | Return book includes Pay fine. | Include represents mandatory reused behavior. | Draw Pay fine ..> Return book with <<extend>> and condition [fine outstanding]. |
| 11 | Pay fine, Calculate fine, Update loan table and Send email are chained using include. | Include is not a representation of execution order or database operations. | Keep meaningful user goals and describe internal processing in the specifications. |
| 12 | Generalization triangle points toward Student. | The hollow triangle points to the parent actor. | Draw Student --|> Member and Staff --|> Member. |
| 13 | Click borrow and Print receipt are separate use cases. | Use cases should express actor goals, not UI actions. | Remove them and describe relevant actions in the Borrow book scenario. |
| 14 | Search has no actor association. | Every use case should have meaningful actor associations. | Connect Member and Visitor to Search catalogue. |
| 15 | The diagram has 14 ellipses. | A readable diagram should contain approximately 5–12 use cases. | Remove internal operations and unnecessary use cases. |
| 16 | Use cases have no stable IDs. | Use case identifiers must be consistent across artefacts. | Assign UC-01, UC-02 and subsequent IDs. |
| 17 | Backup database is a use case. | Infrastructure maintenance is not a stated library user goal. | Remove it from this use case diagram. |
| 18 | The dashed Version 3 box is used as the boundary. | The system boundary must identify the system being modelled. | Use rectangle "Campus Library System". |

## Overall assessment

The draft mixes user goals, UI actions, internal operations and infrastructure concerns.

The revised model should:
- Show the Campus Library System boundary.
- Separate primary and supporting actors.
- Use actor generalization correctly.
- Use include for mandatory shared behavior.
- Use extend for optional conditional behavior.
- Assign stable IDs to use cases.
- Keep the diagram focused on user goals.
- Connect all use cases to meaningful actors.
