/**
 * SlotMachineConfigImage extension configured for slotmachine layout subtab image list
 *
 * @author adam.dressler
 * @since 15.11.2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.layout.SlotMachineConfigImageListItem', {
	extend: 'SDSC.component.slotmachine.config.SlotMachineConfigImage',
	alias: 'widget.sdscSlotMachineConfigImageListItem',

	cls: 'sdscSlotMachineConfigImage',
	showTitleField: true,

	modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
	modeHolder: true,

	bind: {
		mode: '{periodRulesMode}'
	},

	isFormField: false,

	labelWidth: 25,

	downloadAllowed: true,
	width: 565,

	titleField: {
		modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
		validate: function () {
			var mode = this.getMode();

			if (mode === BC.utils.BehaviorUtils.modes.view){
				return true;
			}

			var fileField = this.up().getFileField();

			if ((this.up().getValue().id || fileField.getValue()) && !this.getValue()) {
				this.markInvalid([this.blankText]);
				return false
			}

			this.clearInvalid();
			return true;
		},
		listeners: {
			change: function () {
				this.up().validate();
			}
		}
	},

	fileField: {
		publishes: null,
		twoWayBindable: null,
		validate: function () {
			var mode = this.getMode();

			if (mode === BC.utils.BehaviorUtils.modes.view){
				return true;
			}

			var titleField = this.up().getTitleField(),
				value = this.up().getValue(),
				title = titleField.hasFocus ? titleField.getValue() : value.title;

			if (title && !(value.id)) {
				this.markInvalid([this.blankText]);
				return false
			}

			this.clearInvalid();
			return true;
		},
		listeners: {
			change: function () {
				this.up().getTitleField().validate();
			}
		}
	}
});