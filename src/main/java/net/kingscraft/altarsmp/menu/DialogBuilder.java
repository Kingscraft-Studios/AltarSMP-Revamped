package net.kingscraft.altarsmp.menu;

import io.papermc.paper.dialog.Dialog;
import io.papermc.paper.dialog.DialogResponseView;
import io.papermc.paper.registry.RegistryBuilderFactory;
import io.papermc.paper.registry.data.dialog.ActionButton;
import io.papermc.paper.registry.data.dialog.DialogBase;
import io.papermc.paper.registry.data.dialog.DialogRegistryEntry;
import io.papermc.paper.registry.data.dialog.action.DialogAction;
import io.papermc.paper.registry.data.dialog.body.DialogBody;
import io.papermc.paper.registry.data.dialog.input.DialogInput;
import io.papermc.paper.registry.data.dialog.input.SingleOptionDialogInput;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickCallback;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class DialogBuilder {

    public final DialogType dialogType;
    public final String inputKey;

    private final String inputName;
    private final List<SingleOptionDialogInput.OptionEntry> options = new ArrayList<>();
    private final List<ActionButton> actionButtons = new ArrayList<>();

    private Component title = Component.text("Dialog");
    private Component description = Component.text("-");
    private Component body = Component.empty();
    private String initialText = "";
    private boolean initialBoolean = false;
    private float initialNumber = 0.0F;
    private float minimumNumber = 0.0F;
    private float maximumNumber = 100.0F;
    private float numberStep = 1.0F;
    private boolean useTextInput = false;
    private boolean useFloatInput = false;
    private int columns = 1;

    public BiConsumer<Player, String> onTextSubmit;
    public BiConsumer<Player, Integer> onIntegerSubmit;
    public BiConsumer<Player, Float> onFloatSubmit;
    public BiConsumer<Player, Boolean> onBooleanSubmit;
    public BiConsumer<Player, String> onOptionSubmit;
    public BiConsumer<Player, Boolean> onConfirmationSubmit;

    public DialogBuilder(DialogType dialogType, String inputKey) {
        this.dialogType = dialogType;
        this.inputKey = inputKey;
        this.inputName = sanitizeInputName(inputKey);
    }

    private static String sanitizeInputName(String input) {
        if (input == null) {
            return "input";
        }

        String lower = input.toLowerCase(Locale.ROOT);
        StringBuilder builder = new StringBuilder(lower.length());

        for (int i = 0; i < lower.length(); i++) {
            char character = lower.charAt(i);
            boolean valid = (character >= 'a' && character <= 'z')
                    || (character >= '0' && character <= '9')
                    || character == '_';

            builder.append(valid && !(i == 0 && character <= '9') ? character : '_');
        }

        String result = builder.toString();
        return result.isEmpty() ? "input" : result;
    }

    public static DialogBuilder text(String inputKey) {
        return new DialogBuilder(DialogType.TEXT, inputKey);
    }

    public static DialogBuilder number(String inputKey) {
        return new DialogBuilder(DialogType.NUMBER, inputKey);
    }

    public static DialogBuilder bool(String inputKey) {
        return new DialogBuilder(DialogType.BOOL, inputKey);
    }

    public static DialogBuilder singleOption(String inputKey) {
        return new DialogBuilder(DialogType.SINGLE_OPTION, inputKey);
    }

    public static DialogBuilder confirmation() {
        return new DialogBuilder(DialogType.CONFIRMATION, null);
    }

    public static DialogBuilder multiAction() {
        return new DialogBuilder(DialogType.MULTI_ACTION, null);
    }

    public DialogBuilder title(Component title) {
        this.title = title;
        return this;
    }

    public DialogBuilder title(String title) {
        return title(Component.text(title));
    }

    public DialogBuilder description(Component description) {
        this.description = description;
        return this;
    }

    public DialogBuilder description(String description) {
        return description(Component.text(description));
    }

    public DialogBuilder body(Component body) {
        this.body = body;
        return this;
    }

    public DialogBuilder body(String body) {
        return body(Component.text(body));
    }

    public DialogBuilder initialText(String initialText) {
        this.initialText = initialText;
        return this;
    }

    public DialogBuilder initialBoolean(boolean initialBoolean) {
        this.initialBoolean = initialBoolean;
        return this;
    }

    public DialogBuilder initialNumber(float initialNumber) {
        this.initialNumber = initialNumber;
        return this;
    }

    public DialogBuilder minimumNumber(float minimumNumber) {
        this.minimumNumber = minimumNumber;
        return this;
    }

    public DialogBuilder maximumNumber(float maximumNumber) {
        this.maximumNumber = maximumNumber;
        return this;
    }

    public DialogBuilder setMinMaxNumber(float minimumNumber, float maximumNumber) {
        this.minimumNumber = minimumNumber;
        this.maximumNumber = maximumNumber;
        return this;
    }

    public DialogBuilder numberStep(float numberStep) {
        this.numberStep = numberStep;
        return this;
    }

    public DialogBuilder useFloatInput(float step) {
        this.numberStep = step;
        this.useFloatInput = true;
        return this;
    }

    public DialogBuilder useTextInput() {
        this.useTextInput = true;
        return this;
    }

    public DialogBuilder columns(int columns) {
        this.columns = Math.max(1, columns);
        return this;
    }

    public DialogBuilder addOption(String key, Component display) {
        this.options.add(SingleOptionDialogInput.OptionEntry.create(key, display, this.options.isEmpty()));
        return this;
    }

    public DialogBuilder addOption(String key, String display) {
        return addOption(key, Component.text(display));
    }

    public DialogBuilder addActionButton(Component label, Consumer<Player> action) {
        this.actionButtons.add(createActionButton(label, action));
        return this;
    }

    public DialogBuilder addActionButton(String label, Consumer<Player> action) {
        return addActionButton(Component.text(label), action);
    }

    public DialogBuilder onTextSubmit(BiConsumer<Player, String> handler) {
        this.onTextSubmit = handler;
        return this;
    }

    public DialogBuilder onIntegerSubmit(BiConsumer<Player, Integer> handler) {
        this.onIntegerSubmit = handler;
        return this;
    }

    public DialogBuilder onFloatSubmit(BiConsumer<Player, Float> handler) {
        this.onFloatSubmit = handler;
        return this;
    }

    public DialogBuilder onBooleanSubmit(BiConsumer<Player, Boolean> handler) {
        this.onBooleanSubmit = handler;
        return this;
    }

    public DialogBuilder onOptionSubmit(BiConsumer<Player, String> handler) {
        this.onOptionSubmit = handler;
        return this;
    }

    public DialogBuilder onConfirmationSubmit(BiConsumer<Player, Boolean> handler) {
        this.onConfirmationSubmit = handler;
        return this;
    }

    public Dialog build() {
        return switch (this.dialogType) {
            case TEXT -> Dialog.create(this::buildTextDialog);
            case NUMBER -> Dialog.create(this::buildNumberDialog);
            case BOOL -> Dialog.create(this::buildBooleanDialog);
            case SINGLE_OPTION -> Dialog.create(this::buildSingleOptionDialog);
            case CONFIRMATION -> Dialog.create(this::buildConfirmationDialog);
            case MULTI_ACTION -> {
                List<ActionButton> buttons = new ArrayList<>(this.actionButtons);
                yield Dialog.create(factory -> buildMultiActionDialog(buttons, factory));
            }
        };
    }

    public void show(Player player) {
        player.showDialog(build());
    }

    public ActionButton createConfirmButton(BiConsumer<DialogResponseView, Player> handler) {
        return ActionButton.create(
                Component.text("Confirm"),
                null,
                100,
                DialogAction.customClick(
                        (response, audience) -> handleConfirmButtonClick(handler, response, audience),
                        ClickCallback.Options.builder().uses(1).build()
                )
        );
    }

    public ActionButton createActionButton(Component label, Consumer<Player> action) {
        return ActionButton.create(
                label,
                null,
                200,
                DialogAction.customClick(
                        (response, audience) -> handleActionButtonClick(action, audience),
                        ClickCallback.Options.builder().uses(1).build()
                )
        );
    }

    public static void handleActionButtonClick(Consumer<Player> action, Audience audience) {
        if (audience instanceof Player player) {
            action.accept(player);
        }
    }

    public static void handleConfirmButtonClick(BiConsumer<DialogResponseView, Player> handler,
                                                DialogResponseView response, Audience audience) {
        if (audience instanceof Player player) {
            handler.accept(response, player);
        }
    }

    public void buildMultiActionDialog(List<ActionButton> buttons, RegistryBuilderFactory<?, ?> factory) {
        ((DialogRegistryEntry.Builder) factory.empty())
                .base(DialogBase.builder(this.title)
                        .body(List.of(DialogBody.plainMessage(this.body)))
                        .build())
                .type(io.papermc.paper.registry.data.dialog.type.DialogType
                        .multiAction(buttons)
                        .columns(this.columns)
                        .build());
    }

    public void buildConfirmationDialog(RegistryBuilderFactory<?, ?> factory) {
        ((DialogRegistryEntry.Builder) factory.empty())
                .base(DialogBase.builder(this.title)
                        .body(List.of(DialogBody.plainMessage(this.body)))
                        .build())
                .type(io.papermc.paper.registry.data.dialog.type.DialogType.confirmation(
                        createActionButton(Component.text("Confirm"), this::handleConfirm),
                        createActionButton(Component.text("Cancel"), this::handleCancel)
                ));
    }

    public void handleCancel(Player player) {
        if (this.onConfirmationSubmit != null) {
            this.onConfirmationSubmit.accept(player, false);
        }
    }

    public void handleConfirm(Player player) {
        if (this.onConfirmationSubmit != null) {
            this.onConfirmationSubmit.accept(player, true);
        }
    }

    public void buildSingleOptionDialog(RegistryBuilderFactory<?, ?> factory) {
        ((DialogRegistryEntry.Builder) factory.empty())
                .base(DialogBase.builder(this.title)
                        .inputs(List.of(DialogInput.singleOption(this.inputName, this.description, this.options).build()))
                        .build())
                .type(io.papermc.paper.registry.data.dialog.type.DialogType.notice(
                        createConfirmButton(this::handleOptionSubmit)
                ));
    }

    public void handleOptionSubmit(DialogResponseView response, Player player) {
        if (this.onOptionSubmit != null) {
            this.onOptionSubmit.accept(player, response.getText(this.inputName));
        }
    }

    public void buildBooleanDialog(RegistryBuilderFactory<?, ?> factory) {
        ((DialogRegistryEntry.Builder) factory.empty())
                .base(DialogBase.builder(this.title)
                        .inputs(List.of(DialogInput.bool(this.inputName, this.description)
                                .initial(this.initialBoolean)
                                .build()))
                        .build())
                .type(io.papermc.paper.registry.data.dialog.type.DialogType.notice(
                        createConfirmButton(this::handleBooleanSubmit)
                ));
    }

    public void handleBooleanSubmit(DialogResponseView response, Player player) {
        if (this.onBooleanSubmit != null) {
            this.onBooleanSubmit.accept(player, response.getBoolean(this.inputName));
        }
    }

    public void buildNumberDialog(RegistryBuilderFactory<?, ?> factory) {
        DialogInput input = this.useTextInput
                ? DialogInput.text(this.inputName, this.description)
                .initial(String.valueOf(this.useFloatInput ? this.initialNumber : (int) this.initialNumber))
                .build()
                : DialogInput.numberRange(this.inputName, this.description, this.minimumNumber, this.maximumNumber)
                .initial(Math.clamp(this.initialNumber, this.minimumNumber, this.maximumNumber))
                .step(this.numberStep)
                .width(500)
                .build();

        ((DialogRegistryEntry.Builder) factory.empty())
                .base(DialogBase.builder(this.title).inputs(List.of(input)).build())
                .type(io.papermc.paper.registry.data.dialog.type.DialogType.notice(
                        createConfirmButton(this::handleNumberSubmit)
                ));
    }

    public void handleNumberSubmit(DialogResponseView response, Player player) {
        if (this.useFloatInput) {
            if (this.onFloatSubmit != null) {
                try {
                    float value = this.useTextInput
                            ? Float.parseFloat(response.getText(this.inputName).trim())
                            : response.getFloat(this.inputName);
                    this.onFloatSubmit.accept(player, value);
                } catch (NumberFormatException ignored) {
                }
            }
            return;
        }

        if (this.onIntegerSubmit != null) {
            try {
                int value = this.useTextInput
                        ? Integer.parseInt(response.getText(this.inputName).trim())
                        : Math.round(response.getFloat(this.inputName));
                this.onIntegerSubmit.accept(player, value);
            } catch (NumberFormatException ignored) {
            }
        }
    }

    public void buildTextDialog(RegistryBuilderFactory<?, ?> factory) {
        ((DialogRegistryEntry.Builder) factory.empty())
                .base(DialogBase.builder(this.title)
                        .inputs(List.of(DialogInput.text(this.inputName, this.description)
                                .initial(this.initialText)
                                .build()))
                        .build())
                .type(io.papermc.paper.registry.data.dialog.type.DialogType.notice(
                        createConfirmButton(this::handleTextSubmit)
                ));
    }

    public void handleTextSubmit(DialogResponseView response, Player player) {
        if (this.onTextSubmit != null) {
            this.onTextSubmit.accept(player, response.getText(this.inputName).trim());
        }
    }
}
