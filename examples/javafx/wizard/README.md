# WizardPane

A compact multi-step flow with retained step content, Back/Next/Finish/Cancel actions, and a `BooleanSupplier` guard for each step.

```java
WizardPane wizard = new WizardPane(List.of(
    new WizardPane.Step("Details", detailsForm, detailsForm::isValid),
    new WizardPane.Step("Review", reviewPane, () -> true)
), this::saveAndClose, this::cancelSetup);
```

Add `wizard.css` to the scene. The `canContinue` function is called when Next/Finish is pressed; use it to validate and update the step UI. Step nodes are moved into the wizard's content area, so do not attach them to another parent simultaneously. This baseline does not implement async validation, step-specific focus management, or a confirmation dialog on cancellation.
