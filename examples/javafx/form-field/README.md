# ValidatedTextField

A text field with explicit validation, inline error text, and an `invalid` CSS pseudo-class. Validation is shown after the first call to `validate()` and then updates as the user edits.

```java
ValidatedTextField email = new ValidatedTextField("Email", value ->
    value.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")
        ? null : "Enter a valid email address");

Button submit = new Button("Continue");
submit.setOnAction(event -> {
    if (email.validate()) continueFlow(email.getText());
});
```

Add `validated-field.css` to the scene. The validator returns `null` or a blank string for valid input, otherwise a user-facing error. Replace the sample email rule with domain-specific validation; production applications should also localize messages.
