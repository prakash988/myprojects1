/**
 * Protocol Behavior
 *
 * @author Vivek.gn
 * @since 23-10-2020
 */
Ext.define('PSAFS.view.protocol.condition.ProtocolBehavior', {
	extend: 'Ext.container.Container',
	alias: 'widget.psafsProtocolBehavior',

	requires: [
		'BC.ToMetadata',
		'BC.component.form.CheckBox',
		'BC.component.form.FormPanel',
		'BC.component.form.RadioGroup',
		'BC.utils.BehaviorUtils',
		'Ext.form.CheckboxGroup',
		'Ext.form.FieldSet',
		'Ext.layout.container.VBox',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.common.ProtocolBehaviorInfoOTOModel',
		'PSAFS.view.protocol.condition.ProtocolBehaviorController'
	],

	config: {
		value: null
	},

	controller: /*  */ 'psafsProtocolBehaviorController',

	publishes: ['value'],

	items: [
		{
			xtype: 'bcFormPanel',
			markEditableFields: true,
			trackResetOnLoad: true,
			bodyPadding: 0,
			items: [
				{
					xtype: 'fieldset',
					margin: '0 10 10 0',
					title: PSAFS.i18n.text.protocolBehavior.fieldset.PROTOCOL_BEHAVIOR_TITLE,
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					items: [
						{
							xtype: 'fieldset',
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							items: [
								{
									xtype: 'bcRadioGroup',
									metadata: PSAFS.modelGen.protocol.common.ProtocolBehaviorInfoOTOModel.metadata.carModelSetType,
									dataPropertyName: BC.ToMetadata.localizedEnumOTO.fields.id.name,
									columns: 1,
									flex: 1, //width issue fix for IE
									vertical: true,
									anchor: '100%',
									defaultBindProperty: null,
									items: [
										{
											boxLabel: PSAFS.i18n.text.protocolBehavior.radio.protocolCarModelSetType.STANDARD,
											inputValue: PSAFS.EnumMetadata.protocol.ProtocolCarModelSetType.constants.STANDARD.name,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
											margin: '10 0 0 0',
											defaultBindProperty: null
										},
										{
											xtype: 'bcRadioGroup',
											metadata: PSAFS.modelGen.protocol.common.ProtocolBehaviorInfoOTOModel.metadata.protocolCreationStrategy,
											dataPropertyName: BC.ToMetadata.localizedEnumOTO.fields.id.name,
											margin: '0 0 0 15',
											columns: 1,
											flex: 1, //width issue fix for IE
											vertical: true,
											anchor: '100%',
											defaultBindProperty: null,
											defaults: {
												defaultBindProperty: null,
												disabled: true,
												bind: {
													disabled: '{protocolCreationStrategyDisabled}',
												},
											},
											items: [
												{
													boxLabel: PSAFS.i18n.text.AUTOMATICALY_CREATE_DISCOUNT_LINES_FOR_ALL_MODELS_WITH_DISCOUNTS,
													inputValue: PSAFS.EnumMetadata.protocol.ProtocolCreationStrategy.constants.GENERATE_ALL_CAR_MODELS.name,
													modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll
												},
												{
													boxLabel: PSAFS.i18n.text.CREATE_DISCOUNT_LINES_ON_USER_REQUEST,
													inputValue: PSAFS.EnumMetadata.protocol.ProtocolCreationStrategy.constants.CAR_MODELS_ON_REQUEST.name,
													modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
												}
											]
										},
										{
											boxLabel: PSAFS.i18n.text.protocolBehavior.radio.protocolCarModelSetType.CUSTOM,
											inputValue: PSAFS.EnumMetadata.protocol.ProtocolCarModelSetType.constants.CUSTOM.name,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
											defaultBindProperty: null,
										}
									]
								},
								{
									xtype: 'checkboxgroup',
									itemId: 'checkboxGroupContainer',
									layout: {
										type: 'vbox'
									},
									margin: '0 0 0 15',
									items: [
										{
											xtype: 'bcCheckBox',
											disabled: true,
											defaultBindProperty: null,
											checked: false,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
											boxLabel: PSAFS.i18n.text.PER_LCDV_SELECTION,
											metadata: PSAFS.modelGen.protocol.common.ProtocolBehaviorInfoOTOModel.metadata.importedCarModelSupported
										},
										{
											xtype: 'bcCheckBox',
											disabled: true,
											defaultBindProperty: null,
											checked: false,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
											boxLabel: PSAFS.i18n.text.PER__INDIVIDUAL_MODEL_GROUP_DEFINITION_,
											metadata: PSAFS.modelGen.protocol.common.ProtocolBehaviorInfoOTOModel.metadata.customCarModelSupported
										}
									]
								}
							]
						},
						{
							xtype: 'bcCheckBox',
							bind: {
								value: '{protocolBehaviorInfo.carCountRequired}'
							},
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
							defaultBindProperty: null,
							boxLabel: PSAFS.i18n.text.VOLUME_MANDATORY,
							metadata: PSAFS.modelGen.protocol.common.ProtocolBehaviorInfoOTOModel.metadata.carCountRequired,
							margin: '0 0 0 20'
						}
					]
				}
			]
		}
	],

	/**
	 * @param {SDBP.planning.monetary.action.PromoteActionConditionOTO} val
	 * @returns {SDBP.planning.monetary.action.PromoteActionConditionOTO}
	 */
	applyValue: function (val) {
		if (!val) {
			val = {};
			val.carModelSetType = [];
			val.protocolCreationStrategy = [];
			val.importedCarModelSupported = false;
			val.customCarModelSupported = false;
			val.carCountRequired = false;

		}
		return val;
	},

	updateValue: function (val) {
		const me = this;

		me.down('[name = ' + PSAFS.modelGen.protocol.common.ProtocolBehaviorInfoOTOModel.metadata.carModelSetType.name + ']').setValue(val.carModelSetType);
		me.down('[name = ' + PSAFS.modelGen.protocol.common.ProtocolBehaviorInfoOTOModel.metadata.protocolCreationStrategy.name + ']').setValue(val.protocolCreationStrategy);
		me.down('[name = ' + PSAFS.modelGen.protocol.common.ProtocolBehaviorInfoOTOModel.metadata.importedCarModelSupported.name + ']').setValue(val.importedCarModelSupported);
		me.down('[name = ' + PSAFS.modelGen.protocol.common.ProtocolBehaviorInfoOTOModel.metadata.customCarModelSupported.name + ']').setValue(val.customCarModelSupported);
		me.down('[name = ' + PSAFS.modelGen.protocol.common.ProtocolBehaviorInfoOTOModel.metadata.carCountRequired.name + ']').setValue(val.carCountRequired);

		me.down('bcFormPanel').validate();
	},
});