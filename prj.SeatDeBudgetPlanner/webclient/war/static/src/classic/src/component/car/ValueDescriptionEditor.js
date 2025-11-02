/**
 *
 * @author jan.milota
 * @since 20.10.2015
 */
Ext.define('SDBP.component.car.ValueDescriptionEditor', {
	extend: 'Ext.Container',
	alias: 'widget.sdbpValueDescriptionEditor',

	mixins: {
		fieldMixin: 'Ext.form.field.Field',
		metadataMixin: 'BC.component.form.mixin.FieldMetadataMixin'
	},

	requires: [
		'BC.component.form.NumberField',
		'Ext.container.Container',
		'Ext.form.Label',
		'Ext.form.field.Radio',
		'Ext.layout.container.HBox',
		'SDBP.EnumMetadata',
		'SDBP.i18n'
	],

	uses: [
		'BC.utils.BehaviorUtils',
		'Ext.form.field.TextArea'
	],

	config: {
		requireChangeComment: true,
		addEmptyLine: true,
		valueRadioButtonConfig: {},
		deltaRadioButtonConfig: {},
		valueEditorConfig: {},
		deltaEditorConfig: {},
		descriptionEditorConfig: {},
		nullValueAsNull: false,
		labelWidth: undefined
	},

	modeHolder: true,

	/**
	 * @readonly
	 * @property
	 */
	valueEditor: undefined,
	/**
	 * @readonly
	 * @property
	 */
	descriptionEditor: undefined,

	initComponent: function () {
		var me = this,
			valueRadioButton = this.createValueRadioButton(),
			valueEditor = me.createValueEditor(),
			descriptionEditor = me.createDescriptionEditor(),
			deltaRadioButton = this.createDeltaRadioButton(),
			deltaEditor = me.createDeltaEditor(),
			valueFields = [],
			deltaFields = [];

		if (me.dataType === 'BCiDateValueHistoryITO' || me.dataType === 'Date') {
			valueFields.push(valueRadioButton)
		}
		valueFields.push(valueEditor);

		if (me.dataType === 'BCiDateValueHistoryITO' || me.dataType === 'Date') {
			deltaFields.push(deltaRadioButton);
			deltaFields.push(deltaEditor);
			deltaFields.push({
				xtype: 'label',
				style: 'padding-left: 10px; padding-top: 4px;',
				text: SDBP.i18n.text.component.car.ValueDescriptionEditor.field.label.DAYS
			});
			//descriptionEditor.labelWidth = deltaRadioButton.width + deltaEditor.labelWidth;
			descriptionEditor.labelWidth = 106;
		} else if (me.addEmptyLine) {
			deltaFields.push({
				xtype: 'container',
			});
		}

		me.items = [
			{
				xtype: 'container',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
				layout: {
					type: 'hbox',
					align: 'stretch'
				},
				items: valueFields
			},
			{
				xtype: 'container',
				padding: '5 0 5 0',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
				layout: 'hbox',
				items: deltaFields
			},
			descriptionEditor
		];

		me.callParent(arguments);
	},

	createValueRadioButton: function () {
		var me = this,
			valueRadioButton = {
				xtype: 'radiofield',
				isFormField: false,
				inputValue: SDBP.EnumMetadata.common.DateValueModificationType.constants.ABSOLUTE.name,
				listeners: {
					change: function (cmp, value) {
						if (value) {
							me.deltaRadioButton.setValue(false);
							me.valueEditor.enable(false);
							me.deltaEditor.disable(false);
							me.deltaEditor.setValue(null);
						}
					}
				}
			};

		valueRadioButton.modeBehavior = me.getModeBehavior();
		me.valueRadioButton = valueRadioButton = Ext.widget(Ext.apply(valueRadioButton, me.getValueRadioButtonConfig()));

		return valueRadioButton;
	},

	createValueEditor: function () {
		var me = this,
			valueEditor = {
				fieldLabel: SDBP.i18n.text.component.car.ValueDescriptionEditor.field.VALUE,
				flex: 1,
				labelWidth: me.getLabelWidth(),
				margin: '4 0 0 8'
			};

		valueEditor.modeBehavior = me.getModeBehavior();

		switch (me.dataType) {
			case 'BCiDateValueHistoryITO' :
			case 'Date' :
				valueEditor.xtype = 'datefield';
				break;
			// case 'BCiBooleanValueHistoryITO' :
			case 'Boolean' :
				valueEditor.xtype = 'bcBooleanCombo';
				break;
			// case 'BCiDataIdValueHistoryITO' :
			case 'BCiKeyValueOTO':
				valueEditor.xtype = 'bcKeyValueCombo';
				break;
			default :
				throw 'Wrong data type!';
		}

		me.valueEditor = valueEditor = Ext.widget(Ext.apply(valueEditor, me.getValueEditorConfig()));
		valueEditor.getSubmitData = Ext.emptyFn;

		valueEditor.on({
			change: function () {
				me.descriptionEditor.validate();
			}
		});

		return valueEditor;
	},

	createDeltaRadioButton: function () {
		var me = this,
			deltaRadioButton = {
				xtype: 'radiofield',
				isFormField: false,
				inputValue: SDBP.EnumMetadata.common.DateValueModificationType.constants.DELTA.name,
				listeners: {
					change: function (cmp, value) {
						if (value) {
							me.valueRadioButton.setValue(false);
							me.valueEditor.disable(false);
							me.valueEditor.setValue(null);
							me.deltaEditor.enable();
							me.deltaEditor.validate();
						}
					}
				}
			};

		deltaRadioButton.modeBehavior = me.getModeBehavior();
		me.deltaRadioButton = deltaRadioButton = Ext.widget(Ext.apply(deltaRadioButton, me.getDeltaRadioButtonConfig()));

		return deltaRadioButton;
	},

	createDeltaEditor: function () {
		var me = this,
			deltaEditor = {
				fieldLabel: SDBP.i18n.text.component.car.ValueDescriptionEditor.field.DELTA,
				labelWidth: me.getLabelWidth(),
				xtype: 'bcNumberField',
				hideTrigger: false,
				disabled: true,
				allowDecimals: false,
				allowBlank: false,
				step: 1,
				minValue: -1000,
				maxValue: 1000,
				isTextInput: false,
				margin: '4 0 0 8'
			};

		// deltaEditor.modeBehavior = me.getModeBehavior();

		me.deltaEditor = deltaEditor = Ext.widget(Ext.apply(deltaEditor, me.getDeltaEditorConfig()));
		deltaEditor.getSubmitData = Ext.emptyFn;

		deltaEditor.on({
			change: function () {
				me.descriptionEditor.validate();
			}
		});

		return deltaEditor;
	},

	createDescriptionEditor: function () {
		var me = this,
			requireChangeComment = me.getRequireChangeComment(),
			modeBehavior = me.getModeBehavior(),
			descriptionEditor = {
				xtype: 'textarea',
				allowBlank: false,
				fieldLabel: SDBP.i18n.text.component.car.ValueDescriptionEditor.column.label.DESCRIPTION,
				labelWidth: me.getLabelWidth(),
				hidden: !requireChangeComment,
				labelStyle: 'vertical-align: top;'
			};

		if (modeBehavior) {
			descriptionEditor.modeBehavior = requireChangeComment
				? modeBehavior
				: BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll
		}

		me.descriptionEditor = descriptionEditor = Ext.widget(Ext.apply(descriptionEditor, me.getDescriptionEditorConfig()));
		descriptionEditor.getSubmitData = Ext.emptyFn;

		descriptionEditor.on({
			change: function () {
				me.descriptionEditor.validate();
			}
		});

		return descriptionEditor;
	},

	onDisable: function () {
		this.valueEditor.disable();
		this.descriptionEditor.disable();
		this.descriptionEditor.validate();
	},

	onEnable: function () {
		this.lookupViewModel().set('editType' + this.getMetadata().name, SDBP.EnumMetadata.common.DateValueModificationType.constants.ABSOLUTE.name);
		this.deltaRadioButton.enable();
		this.valueEditor.enable();
		this.deltaEditor.disable();
		this.descriptionEditor.validate();
	},

	validate: function () {
		return this.valueEditor.validate() && this.deltaEditor.validate();
	},

	reset: function () {
		this.valueRadioButton.setValue(true);
		this.deltaRadioButton.setValue(false);
		this.valueEditor.setValue(null);
		this.descriptionEditor.setValue(null);
		this.deltaEditor.disable();
		this.descriptionEditor.disable(null);
		this.descriptionEditor.validate(null);
	},

	setValue: function (value) {
		var fValueHistoryOTO = SDBP.ToMetadata.common.ValueHistoryOTO.fields;
		this.valueEditor.setValue(Ext.isObject(value) ? value[fValueHistoryOTO.value.name] : value);
		this.descriptionEditor.setValue(Ext.isObject(value) ? value[fValueHistoryOTO.description.name] : '');
	},

	getResult: function () {
		var result = {},
			value = this.valueEditor.getValue(),
			deltaInDays = this.deltaEditor.getValue(),
			modificationType = this.valueRadioButton.isVisible(true) && this.valueRadioButton.getValue() && this.valueRadioButton.inputValue
				|| this.deltaRadioButton.isVisible(true) && this.deltaRadioButton.getValue() && this.deltaRadioButton.inputValue;

		switch (this.dataType) {
			case 'BCiDateValueHistoryITO' :
			case 'Date' :
				result.value = value;
				result.description = this.descriptionEditor.getValue();
				result.modificationType = modificationType || null;
				result.deltaInDays = deltaInDays;
				break;
			// case 'BCiBooleanValueHistoryITO' :
			case 'Boolean' :
			// case 'BCiDataIdValueHistoryITO' :
			case 'BCiKeyValueOTO':
				result.value = value;
				result.description = this.descriptionEditor.getValue();
				break;
			default :
				throw 'Wrong data type!';
		}

		return result
	},

	getValue: function () {
		var value = this.valueEditor.getValue(),
			description = this.descriptionEditor.getValue(),
			deltaInDays = this.deltaEditor.getValue();

		if (!this.valueRadioButton.isDisabled() && this.valueRadioButton.isVisible(true) && !this.valueRadioButton.isDisabled() && this.deltaRadioButton.isVisible(true)) {
			return this.getResult();
		}

		if (this.nullValueAsNull && Ext.isEmpty(value) && Ext.isEmpty(description) && Ext.isEmpty(deltaInDays)) {
			return null;
		}

		return this.getResult();
	},

	getRawValue: function () {
		var me = this,
			valueEditor = me.valueEditor,
			deltaEditor = me.deltaEditor,
			modificationType = (this.valueRadioButton.getValue() && this.valueRadioButton.inputValue) || (this.deltaRadioButton.getValue() && this.deltaRadioButton.inputValue),
			value;

		if (modificationType === SDBP.EnumMetadata.common.DateValueModificationType.constants.ABSOLUTE.name) {
			if (me.dataType === 'BCiKeyValueOTO' && valueEditor.getSelection) {
				value = valueEditor.getSelection();
				return value ? value.getData() : value;
			} else {
				return valueEditor.getValue();
			}
		} else {
			return deltaEditor.getValue()
		}
	},

	getSubmitData: function () {
		var me = this,
			data = null;
		// Fetch value even if the component is disabled
		if (me.submitValue) {
			data = {};
			data[me.getName()] = me.getValue();
		}
		return data;
	}
});
