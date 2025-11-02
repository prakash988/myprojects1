/**
 * Protocol Type Detail Tab
 *
 * @author bretislav.kindl
 * @since 18.09.2020
 */
Ext.define('PSAFS.view.protocol.type.ProtocolTypeDetailTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsProtocolTypeDetailTab',

	requires: [
		'BC.ToMetadata',
		'BC.component.form.CheckBox',
		'BC.component.form.CheckBoxGroup',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.RadioGroup',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.form.FieldSet',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.component.form.StatusField',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.type.ProtocolTypeDetailOTOModel',
		'PSAFS.view.protocol.type.ProtocolTypeDetailTabController',
		'PSAFS.view.protocol.type.ProtocolTypeDetailTabViewModel'
	],

	viewModel: { type: 'psafsProtocolTypeDetailTabViewModel' },
	controller: /*  */ 'psafsProtocolTypeDetailTabController',

	listeners: {
		render: 'onRender'
	},

	title: PSAFS.i18n.text.PROTOCOL_TYPE1,

	modeHolder: true,
	bind: {
		mode: '{subTabMode}',
		title: PSAFS.i18n.text.PROTOCOL_TYPE1 + ' {protocolDataRecord.protocolTypeCode}',
	},


	bbar: [
		'->',
		PSAFS.component.Button.createButtonEdit({
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			handler: 'onEdit',
			bind: {
				modeBehavior: '{protocolModificationPermission}'
			}
		}),
		PSAFS.component.Button.createButtonDelete({
			handler: 'onDelete',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			bind: {
				modeBehavior: '{protocolDeletePermission}'
			}
		}),
		PSAFS.component.Button.createButtonSave({
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
			handler: 'onSave'
		}),
		PSAFS.component.Button.createButtonCancel({
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
			handler: 'onEditCancel'
		})
	],

	items: [
		{
			xtype: 'bcFormPanel',
			bindToRecord: 'protocolDataRecord',
			itemId: 'protocolTypeDetailForm',
			markEditableFields: true,
			bodyPadding: '0 10',
			modeHolder: false,
			layout: {
				type: 'vbox'
			},
			defaults: {
				xtype: 'fieldset',
				width: 520,
				margin: '0',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				defaults: {
					margin: '3 0 0 0'
				}
			},
			items: [
				{
					title: '<strong>' + PSAFS.i18n.text.DETAIL_OF_PROTOCOL_TYPE + '</strong>',
					margin: '10 0 0 0',
					defaults: {
						labelWidth: 160,
						width: '100%',
						margin: '0 0 3 0'
					},
					items: [
						{
							xtype: 'bcLocalizedEnumCombo',
							enumName: PSAFS.EnumMetadata.system.DataOriginType.systemName,
							fieldLabel: PSAFS.i18n.text.common.field.label.ORIGINTYPE,
							iconMapper: PSAFS.IconClassMap,
							metadata: PSAFS.modelGen.protocol.type.ProtocolTypeDetailOTOModel.metadata.originType,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
						},
						{
							xtype: 'bcTextField',
							fieldLabel: PSAFS.i18n.text.NAME,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
							metadata: PSAFS.modelGen.protocol.type.ProtocolTypeDetailOTOModel.metadata.protocolTypeName
						},
						{
							xtype: 'bcLocalizedEnumCombo',
							fieldLabel: PSAFS.i18n.text.PROTOCOL_LEVEL,
							enumName: PSAFS.EnumMetadata.protocol.ProtocolLevel.systemName,
							metadata: PSAFS.modelGen.protocol.type.ProtocolTypeDetailOTOModel.metadata.protocolLevel,
							permissionLevel: PSAFS.modelGen.protocol.type.ProtocolTypeDetailOTOModel.metadata.protocolLevelFieldPermissionLevel,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
							createPermissionRestrictedModeBehavior: true,
							editable: true,
							bind: {
								selection: '{selectedProtocolLevel}'
							},
							listeners: {
								change: 'changeProtocolLevel'
							}
						},
						{
							xtype: 'bcKeyValueCombo',
							fieldLabel: PSAFS.i18n.text.SALES_TYPE,
							enumName: PSAFS.EnumMetadata.protocol.ProtocolSalesType.systemName,
							metadata: PSAFS.modelGen.protocol.type.ProtocolTypeDetailOTOModel.metadata.protocolSalesType,
							permissionLevel: PSAFS.modelGen.protocol.type.ProtocolTypeDetailOTOModel.metadata.protocolSalesTypeFieldPermissionLevel,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
							createPermissionRestrictedModeBehavior: true,
							forceSelection: true,
							queryCaching: false,
							editable: true,
							bind: {
								store: '{protocolSalesTypeStore}',
								selection: '{selectedSalesType}',
								disabled: '{salesTypeDisabled}'
							}
						},
						{
							xtype: 'bcKeyValueCombo',
							fieldLabel: PSAFS.i18n.text.MARKET,
							metadata: PSAFS.modelGen.protocol.type.ProtocolTypeDetailOTOModel.metadata.market,
							permissionLevel: PSAFS.modelGen.protocol.type.ProtocolTypeDetailOTOModel.metadata.marketFieldPermissionLevel,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
							createPermissionRestrictedModeBehavior: true,
							forceSelection: true,
							editable: true,
							bind: {
								store: '{marketStore}',
								selection: '{selectedMarket}'
							},
							listeners: {
								change: 'changeMarket'
							}
						},
						{
							xtype: 'bcKeyValueCombo',
							fieldLabel: PSAFS.i18n.text.BRAND,
							metadata: PSAFS.modelGen.protocol.type.ProtocolTypeDetailOTOModel.metadata.mandant,
							permissionLevel: PSAFS.modelGen.protocol.type.ProtocolTypeDetailOTOModel.metadata.mandantFieldPermissionLevel,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
							createPermissionRestrictedModeBehavior: true,
							forceSelection: true,
							queryCaching: false,
							editable: true,
							bind: {
								store: '{brandStore}',
								selection: '{selectedBrand}',
								disabled: '{mandantDisabled}',
							}
						},
						{
							xtype: 'psafsStatusField',
							defaults: {
								labelWidth: 160,
								width: '100%',
							}
						},
						{
							xtype: 'bcLocalizedEnumCombo',
							fieldLabel: PSAFS.i18n.text.BUYBACK,
							enumName: PSAFS.EnumMetadata.protocol.ProtocolBuybackType.systemName,
							metadata: PSAFS.modelGen.protocol.type.ProtocolTypeDetailOTOModel.metadata.protocolBuybackType,
							permissionLevel: PSAFS.modelGen.protocol.type.ProtocolTypeDetailOTOModel.metadata.protocolBuybackTypeFieldPermissionLevel,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
							createPermissionRestrictedModeBehavior: true,
							forceSelection: true,
							editable: true,
							bind: {
								modeBehavior: '{protocolBuybackPermission}'
							}
						},
					]
				},
				{
					title: '<strong>' + PSAFS.i18n.text.protocolType.fieldset.PROTOCOL_BEHAVIOR_TITLE + '</strong>',
					margin: '10 0 0 0',
					bind: {
						hidden: '{fieldsHidden}'
					},
					items: [
						{
							xtype: 'fieldset',
							layout: {
								type: 'vbox'
							},
							margin: '10 0 0 0',
							items: [
								{
									xtype: 'bcRadioGroup',
									metadata: PSAFS.modelGen.protocol.type.ProtocolTypeDetailOTOModel.metadata.carModelSetType,
									dataPropertyName: BC.ToMetadata.localizedEnumOTO.fields.id.name,
									margin: '0 0 15 0',
									columns: 1,
									flex: 1, //width issue fix for IE
									vertical: true,
									anchor: '100%',
									allowBlank: false,
									defaults: {
										bind: {
											disabled: '{fieldsPermissionDisabled}',
										},
									},
									listeners: {
										change: 'onChangeCarModelSetType'
									},
									items: [
										{
											boxLabel: PSAFS.i18n.text.protocolType.radio.protocolCarModelSetType.STANDARD,
											inputValue: PSAFS.EnumMetadata.protocol.ProtocolCarModelSetType.constants.STANDARD.name,
											defaultBindProperty: null,
											listeners: {
												change: 'onStandardProtocolCarModelSetTypeChange'
											}
										},
										{
											xtype: 'bcRadioGroup',
											metadata: PSAFS.modelGen.protocol.type.ProtocolTypeDetailOTOModel.metadata.protocolCreationStrategy,
											dataPropertyName: BC.ToMetadata.localizedEnumOTO.fields.id.name,
											margin: '0 0 15 15',
											columns: 1,
											flex: 1, //width issue fix for IE
											vertical: true,
											anchor: '100%',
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
													inputValue: PSAFS.EnumMetadata.protocol.ProtocolCreationStrategy.constants.GENERATE_ALL_CAR_MODELS.name
												},
												{
													boxLabel: PSAFS.i18n.text.CREATE_DISCOUNT_LINES_ON_USER_REQUEST,
													inputValue: PSAFS.EnumMetadata.protocol.ProtocolCreationStrategy.constants.CAR_MODELS_ON_REQUEST.name
												}
											]
										},
										{
											boxLabel: PSAFS.i18n.text.protocolType.radio.protocolCarModelSetType.CUSTOM,
											inputValue: PSAFS.EnumMetadata.protocol.ProtocolCarModelSetType.constants.CUSTOM.name,
											defaultBindProperty: null,
											listeners: {
												change: 'onProtocolCarModelSetTypeChange'
											}
										}
									]
								},
								{
									xtype: 'bcCheckBoxGroup',
									itemId: 'checkboxGroupContainer',

									layout: {
										type: 'vbox'
									},
									margin: '0 0 0 15',
									items: [
										{
											xtype: 'bcCheckBox',
											disabled: true,
											bind: {
												disabled: '{carModelSupportedDisabled}'
											},
											checked: false,
											boxLabel: PSAFS.i18n.text.PER_LCDV_SELECTION,
											metadata: PSAFS.modelGen.protocol.type.ProtocolTypeDetailOTOModel.metadata.importedCarModelSupported,
										},
										{
											xtype: 'bcCheckBox',
											disabled: true,
											bind: {
												disabled: '{carModelSupportedDisabled}'
											},
											checked: false,
											boxLabel: PSAFS.i18n.text.PER__INDIVIDUAL_MODEL_GROUP_DEFINITION_,
											metadata: PSAFS.modelGen.protocol.type.ProtocolTypeDetailOTOModel.metadata.customCarModelSupported
										}
									]
								}
							]
						},
						{
							xtype: 'bcCheckBox',
							disabled: true,
							bind: {
								disabled: '{fieldsPermissionDisabled}'
							},
							boxLabel: PSAFS.i18n.text.VOLUME_MANDATORY,
							metadata: PSAFS.modelGen.protocol.type.ProtocolTypeDetailOTOModel.metadata.carCountRequired,
						}
					]
				}
			]
		}
	]

})
