/**
 * Slot Machine Option Box
 *
 * @author Divya Sharma
 * @since 16-11-2017
 */
Ext.define('SDSC.component.slotmachine.config.SlotMachineOptionBox', {
	extend: 'Ext.Container',
	alias: 'widget.sdscSlotMachineOptionBox',

	requires: [
		'BC.utils.BehaviorUtils',
		'Ext.button.Button',
		'Ext.form.FieldContainer',
		'Ext.form.field.Text',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox'
	],

	defaultBindProperty: 'value',
	publishes: ['value'],
	twoWayBindable: ['value'],

	config: {

		value: [],

		/**
		 * @cfg {Object} addButton Configuration for the button responsible for field removal
		 */
		addButton: {
			xtype: 'button',
			iconCls: 'fa fa-plus',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
			padding: 5,
			width: 28,
			height: 28,
			margin: 5
		}
	},

	layout: {
		type: 'vbox'
	},

	updateValue: function (val) {

		var length = Ext.isEmpty(val)? 0 : val.length;
		if (this.isConfiguring) {
			return
		}
		this.getAddButton().handler = this.onAddOptions;
		if (this.items.length > 0) {
			this.removeAll(true);
		}

		for (var i = 0; i < length; i++) {
			this.add(this.createOption(val[i]));
		}
		this.add(this.getAddButton());
		return val;
	},

	/**
	 *
	 * @param {SDSC.lottery.slotmachine.config.SlotMachinePrizeParameterOptionItemOTO} option
	 * @return {object}
	 */
	createOption: function (option) {

		var me = this,
			labelIndex = me.query('fieldcontainer'),
			container;

		if (!labelIndex) {
			labelIndex = 0;
		}
		else {
			Ext.isObject(labelIndex)
				? labelIndex = 1
				: labelIndex = labelIndex.length;
		}
		return {
			xtype: 'fieldcontainer',
			layout: 'hbox',
			height: 35,
			items: [
				{
					xtype: 'textfield',
					value: Ext.isObject(option) ? option.value : null,
					prizeParameterDefinitionOptionId: Ext.isObject(option) ? option.prizeParameterDefinitionOptionId : null,
					fieldLabel: '#' + (labelIndex + 1),
					labelWidth: 25,
					flex: 1,
					allowBlank: false,
					listeners: {
						change: me.onChangeValue
					},
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
				},
				{
					xtype: 'button',
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
					iconCls: 'fa fa-trash',
					handler: me.onRemoveOptions,
					padding: 5,
					height: 32,
					margin: '0 0 5 20'
				}
			]
		};
	},

	onRemoveOptions: function () {

		var optionBox = this.up('sdscSlotMachineOptionBox'),
			items = optionBox.items.items,
			index = items.indexOf(this.up('fieldcontainer')),
			options = optionBox.value;

		optionBox.remove(this.up('fieldcontainer'));
		options.splice(index, 1);

		optionBox.removeAll();
		optionBox.add(optionBox.updateValue(options));

		optionBox.onBoxReady();

	},

	onAddOptions: function () {

		var me = this,
			optionBox = this.up('sdscSlotMachineOptionBox'),
			len = optionBox.items.items.length,
			fieldContainer = optionBox.createOption(),
			newValue = { value: '', prizeParameterDefinitionOptionId: null };

		fieldContainer.items[0].fieldLabel = '#' + (optionBox.items.items.length - 1);
		optionBox.getValue().push(newValue);

		optionBox.insert(len - 1, optionBox.createOption(newValue));
		me.publishState(optionBox.value, newValue);

	},

	onChangeValue: function (textfield, newVal, oldVal) {

		var option = {
				value: newVal,
				prizeParameterDefinitionOptionId: textfield.prizeParameterDefinitionOptionId
			},
			optionBox = textfield.up('sdscSlotMachineOptionBox'),
			fs = textfield.up('fieldcontainer'),
			optionBoxValue = optionBox.getValue(),
			optionBoxValueIndex = textfield.up('sdscSlotMachineOptionBox').items.items.indexOf(fs);

		optionBoxValue.splice(optionBoxValueIndex, 1, option);

	}
});