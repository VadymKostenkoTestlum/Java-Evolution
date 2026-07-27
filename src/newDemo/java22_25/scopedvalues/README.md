# Scoped values

What this demo shows:

- context is not bound outside the scope;
- request/user context is bound inside a lexical scope;
- lower layers can read the context without passing parameters everywhere;
- context disappears after the scope.

Main message:

Scoped values are a structured alternative to many `ThreadLocal` context
propagation use cases.

Files:

- `Java22ScopedValuesDemo.java` - presentation scenario.
- `RequestContext.java` - scoped value keys and accessors.
- `RequestPipeline.java` - controller/service/repository flow.
