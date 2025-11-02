/**
 * Car Model Attribute Container
 *
 * @author bretislav.kindl
 * @since 25.01.2023
 */
Ext.define('PSAFS.component.carModelBody.carModelAttributeContainer.CarModelAttributeContainer', {
	extend: 'Ext.form.FieldContainer',
	alias: 'widget.psafsCarModelAttributeContainer',

	mixins: ['BC.component.form.mixin.FieldMetadataMixin'],

	requires: [
		'BC.component.form.LocalizedEnumCombo',
		'BC.modelGen.KeyValueOTOModel',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.HBox',
		'PSAFS.component.Button',
		'PSAFS.component.carModelBody.carModelAttributeContainer.CarModelAttributeContainerController',
		'PSAFS.component.carModelBody.carModelAttributeContainer.CarModelAttributeContainerViewModel',
		'PSAFS.component.form.panel.MultiSelector',
	],

	uses: [
		'Ext.tip.ToolTip'
	],

	viewModel: { type: 'psafsCarModelAttributeContainerViewModel' },
	controller: /*  */ 'psafsCarModelAttributeContainerController',

	config: {

		/**
		 * Value can be:
		 * A) String - text to be displayed in a tooltip
		 * B) Tooltip Object
		 * C) Boolean - if true then the text of tooltip will be changed according of the value change automatically
		 * @cfg {String/Object/Ext.tip.ToolTip/boolean}
		 * @type {String/Object/Ext.tip.ToolTip/boolean} tooltip
		 */
		tooltip: undefined,
	},
	fieldLabel: '',
	labelWidth: 168,
	labelStyle: 'padding-left: 8px !important;',

	layout: {
		type: 'hbox'
	},
	isFormField: true,
	cls: 'car-model-attribute-container',
	defaultBindProperty: 'value',
	hidden: true,

	bind: {
		behavior: '{attrBehaviour}'
	},

	defaults: {
		padding: '8 0'
	},

	items: [
		{
			xtype: 'bcLocalizedEnumCombo',
			width: 180,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
			enumName: PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.systemName,
			defaultBindProperty: null,
			bind: {
				selection: '{carModelData.carModelAttributeAssignmentType}'
			},
			listeners: {
				select: 'onAttributeAssignmentTypeSelect'
			}
		},
		{
			xtype: 'psafsMultiSelector',
			margin: '0 0 0 15',
			width: 428,
			fieldName: BC.modelGen.KeyValueOTOModel.metadata.text.name,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
			selectToolConfig: PSAFS.component.Button.createButtonChoose({
				handler: function (button) {
					this.lookupController().onShowSearch(button.up('psafsMultiSelector'));
				},
				formLine: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
			}),
			search: {
				field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
				bind: {
					store: '{availableStore}'
				}
			},
			bind: {
				store: '{selectedStore}',
				modeBehavior: '{multiselectorModeBehaviour}'
			}
		}
	],

	setValue: function (value) {
		this.lookupController().setValue(value);
	},

	validate: function () {
		const multiSelector = this.down('psafsMultiSelector'),
			localizedEnumCombo = this.down('bcLocalizedEnumCombo');
		return multiSelector.validate() && localizedEnumCombo.validate();
	},

	isDirty: function () {
		const multiSelector = this.down('psafsMultiSelector'),
			localizedEnumCombo = this.down('bcLocalizedEnumCombo');
		return multiSelector.isDirty() || localizedEnumCombo.isDirty();
	},

	isValid: function () {
		const multiSelector = this.down('bcMultiSelector'),
			localizedEnumCombo = this.down('bcLocalizedEnumCombo');
		if (this.isDisabled() || this.isHidden()) {
			return true;
		}
		return multiSelector.isValid() && localizedEnumCombo.isValid();
	},

	applyTooltip: function (newTooltip, oldTooltip) {

		if (this.rendered) {

			if (!newTooltip) {
				if (oldTooltip) {
					oldTooltip.destroy();
				}
				return newTooltip;
			}

			if (Ext.isBoolean(newTooltip) && newTooltip) {
				// this.isShowValueInToolTip = true;
				newTooltip = this.getFieldLabel() || '';
			}

			if (Ext.isObject(newTooltip) && oldTooltip) {

				oldTooltip.destroy();
				newTooltip.target = this.getEl();

				if (!newTooltip.isComponent) {
					newTooltip = new Ext.tip.ToolTip(newTooltip);
				}

				return newTooltip;
			} else if (Ext.isString(newTooltip)) {

				oldTooltip = oldTooltip || new Ext.tip.ToolTip({
					trackMouse: true,
					target: this.getEl()
				});

				oldTooltip.update(newTooltip);

				return oldTooltip;
			}

			throw 'Bad tooltip config! tooltip: [' + newTooltip + '], name: [' + this.name + '], id: [' + this.id + ']';
		} else {
			var listeners = { render: this.setTooltip.bind(this, newTooltip, oldTooltip) };
			this.un(listeners);
			this.on(listeners);
			return undefined;
		}
	}
});