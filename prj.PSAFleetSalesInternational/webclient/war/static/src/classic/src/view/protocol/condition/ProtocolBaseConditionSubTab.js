/**
 * Protocol Base Condition Detail Tab
 *
 * @author Vivek.gn
 * @since 14-10-2020
 */
Ext.define('PSAFS.view.protocol.condition.ProtocolBaseConditionSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsProtocolBaseConditionSubTab',

	requires: [
		'BC.ToMetadata',
		'BC.component.form.DateField',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.TagField',
		'BC.component.form.TextField',
		'BC.component.grid.GridPanel',
		'BC.component.multiselector.MultiSelector',
		'BC.model.PrimitiveValueModel',
		'BC.modelGen.KeyValueOTOModel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.form.FieldSet',
		'Ext.grid.column.Check',
		'Ext.layout.container.HBox',
		'Ext.layout.container.Table',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBaseDataOTOModel',
		'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionLeaserItemOTOModel',
		'PSAFS.view.protocol.condition.ProtocolBaseConditionSubTabController',
		'PSAFS.view.protocol.condition.ProtocolBaseConditionSubTabViewModel',
		'PSAFS.view.protocol.condition.ProtocolBehavior'
	],

	uses: [
		'BC.component.form.RadioGroup',
		'PSAFS.view.protocol.condition.ProtocolBaseConditionAddLeaserDialog'
	],

	controller: /* */  'psafsProtocolBaseConditionSubTabController',
	viewModel: { type: 'psafsProtocolBaseConditionSubTabViewModel' },

	listeners: {
		render: 'onRender'
	},

	layout: {
		type: 'fit'
	},

	modeHolder: true,

	bind: {
		mode: '{baseConditionTabMode}'
	},

	closable: false,
	title: PSAFS.i18n.text.BASE_CONDITION,

	lazyItems: [
		{ xtype: 'psafsProtocolBaseConditionAddLeaserDialog', lazyConfigName: 'protocolBaseConditionAddLeaserDialog' }
	],

	tbar: [
		PSAFS.component.Button.createButtonSave({
			handler: 'onBaseConditionSave',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
			formBind: true
		}),
		PSAFS.component.Button.createButtonEdit({
			handler: 'onBaseConditionEditClick',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			bind: {
				modeBehavior: '{baseConditionModificationBtnMb}'
			}
		}),
		PSAFS.component.Button.createButtonCancel({
			handler: 'onBaseConditionCancelClick',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		}),
		/* HPTASK simon.kohout 16.11.2020 18:14 currently hidden - we might need it in the future (copy feature) */
		PSAFS.component.Button.createButtonNew({
			handler: 'onNewBaseConditionClick',
			text: PSAFS.i18n.text.CREATE_BASE_CONDITION,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll
		})
	],


	items: [
		{
			xtype: 'bcFormPanel',
			bindToRecord: 'protocolBaseConditionBaseData',
			markEditableFields: true,
			trackResetOnLoad: true,
			scrollable: true,
			fieldDefaults: {
				labelWidth: 150,
				margin: '0 0 5 0'
			},
			items: [
				{
					xtype: 'fieldset',
					title: PSAFS.i18n.text.BASE_CONDITION1,
					minWidth: 1900,
					items: {
						xtype: 'container',
						layout: {
							type: 'table',
							columns: 5
						},
						items: [
							{
								xtype: 'container',
								layout: {
									type: 'vbox',
									align: 'stretch'
								},
								width: 550,
								margin: '0 10 10 0',
								items: [
									{
										xtype: 'container',
										layout: {
											type: 'hbox'
										},
										items: [
											{
												xtype: 'bcKeyValueCombo',
												fieldLabel: PSAFS.i18n.text.MARKET,
												metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBaseDataOTOModel.metadata.market,
												permissionLevel: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBaseDataOTOModel.metadata.marketFieldPermissionLevel,
												modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
												defaultBindProperty: 'selection',
												bind: {
													store: '{baseConditionMarketStore}'
												},
												listeners: {
													select: 'onMarketSelect'
												},
												width: 380
											},
											{
												xtype: 'bcDisplayField',
												metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBaseDataOTOModel.metadata.marketCode,
												permissionLevel: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBaseDataOTOModel.metadata.marketFieldPermissionLevel,
												modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
												iconMapper: PSAFS.IconClassMap.marketCode,
												margin: '0 0 0 10',
												width: 30
											}
										]
									},
									{
										xtype: 'container',
										layout: {
											type: 'hbox'
										},
										items: [
											{
												xtype: 'bcKeyValueCombo',
												reference: 'baseConditionMandantCombo',
												fieldLabel: PSAFS.i18n.text.BRAND,
												metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBaseDataOTOModel.metadata.mandant,
												defaultBindProperty: 'selection',
												queryCaching: false,
												forceSelection: true,
												bind: {
													store: '{baseConditionMandantStore}',
													behavior: '{mandantBehavior}'
												},
												listeners: {
													select: 'onMandantSelect'
												},
												width: 380

											},
											{
												xtype: 'bcDisplayField',
												metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBaseDataOTOModel.metadata.mandantCode,
												modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
												iconMapper: PSAFS.IconClassMap.mandantCode,
												margin: '0 0 0 10',
												width: 30
											}
										]
									},
									{
										xtype: 'bcTextField',
										fieldLabel: PSAFS.i18n.text.NAME,
										metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBaseDataOTOModel.metadata.protocolBaseConditionName,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
									},
									{
										xtype: 'bcDisplayField',
										fieldLabel: PSAFS.i18n.text.BUY_BACK_TYPE,
										defaultBindProperty: null,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										bind: {
											value: '{protocolBuybackType}'
										},
									},
									{
										xtype: 'fieldcontainer',
										fieldLabel: PSAFS.i18n.text.P_LEVEL_SALES_TYPE,
										height: 24,
										layout: {
											type: 'hbox',
											align: 'stretch'
										},
										items: [
											{
												xtype: 'bcDisplayField',
												defaultBindProperty: null,
												bind: {
													value: '{protocolLevel}'
												},
												flex: 1
											},
											{
												xtype: 'bcDisplayField',
												defaultBindProperty: null,
												bind: {
													value: '{salesType}'
												},
												flex: 1
											}
										]
									},
									{
										xtype: 'bcDateField',
										reference: 'validSinceField',
										fieldLabel: PSAFS.i18n.text.common.field.label.VALIDSINCE,
										metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBaseDataOTOModel.metadata.validSince,
										permissionLevel: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBaseDataOTOModel.metadata.validSinceFieldPermissionLevel,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										createPermissionRestrictedModeBehavior: true,
										bindOn: 'both',
										bind: {
											minValue: '{protocolBaseConditionBaseData.minimalValidSince}',
											maxValue: '{maximalValidSince}'
										},
										listeners: {
											change: 'onValidSinceChange'
										}
									},
									{
										xtype: 'bcDateField',
										reference: 'validUntilField',
										fieldLabel: PSAFS.i18n.text.VALID_TILL,
										metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBaseDataOTOModel.metadata.validUntil,
										permissionLevel: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBaseDataOTOModel.metadata.validUntilFieldPermissionLevel,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										createPermissionRestrictedModeBehavior: true,
										bindOn: 'both',
										bind: {
											minValue: '{minimalValidUntil}',
											maxValue: '{protocolBaseConditionBaseData.maximalValidUntil}'
										},
										listeners: {
											change: 'onValidUntilChange'
										}
									},
									{
										xtype: 'bcKeyValueCombo',
										triggerAction: 'all',
										forceSelection: true,
										editable: false,
										fieldLabel: PSAFS.i18n.text.PROTOCOL_TYPE,
										metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBaseDataOTOModel.metadata.protocolType,
										reference: 'baseConditionProtocolTypeCombo',
										queryCaching: false,
										bind: {
											store: '{baseConditionProtocolType}',
											selection: '{protocolTypeSelection}',
											behavior: '{protocolTypeBehavior}'
										},
										listeners: {
											select: 'onProtocolTypeChange'
										}
									},
									{
										xtype: 'bcKeyValueCombo',
										triggerAction: 'all',
										forceSelection: true,
										editable: false,
										fieldLabel: PSAFS.i18n.text.MODELSET,
										metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBaseDataOTOModel.metadata.carModelSet,
										reference: 'baseConditionModelSetCombo',
										queryCaching: false,
										bind: {
											store: '{baseConditionCarModelSetType}',
											behavior: '{carModelSetBehavior}'
										}
									},
									// {
									// 	xtype: 'bcTextField',
									// 	fieldLabel: PSAFS.i18n.text.protocol.condition.ProtocolBaseConditionSubTab.CCBCODE,
									// 	metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBaseDataOTOModel.metadata.ccbCode,
									// 	permissionLevel: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBaseDataOTOModel.metadata.ccbCodeFieldPermissionLevel,
									// 	modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
									// 	listeners: {
									// 		focusleave: 'onCCBFocusLeave'
									// 	}
									// },
									{
										xtype: 'bcDisplayField',
										fieldLabel: PSAFS.i18n.text.STATUS,
										metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBaseDataOTOModel.metadata.state
									}
								]
							},
							{
								xtype: 'fieldset',
								title: PSAFS.i18n.text.RELATION_TO_PROMO_CODES,
								colspan: 4,
								height: 310,
								margin: '0 0 10 0',
								bind: {
									hidden: '{promoCodeFieldSetHidden}'
								},
								items: [
									{
										xtype: 'container',
										layout: {
											type: 'hbox'
										},
										items: [
											{
												xtype: 'container',
												layout: {
													type: 'vbox',
													align: 'stretch'
												},
												items: [
													{
														xtype: 'bcDisplayField',
														labelWidth: 200,
														fieldLabel: PSAFS.i18n.text.ACCEPTED_PROMO_CODES,
														modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
													},
													{
														xtype: 'bcGridPanel',
														hideHeaders: true,
														scrollable: true,
														width: 400,
														height: 235,
														margin: '0 10 0 0',
														border: true,
														bodyBorder: true,
														modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
														bind: {
															store: '{acceptedPromoCodeStore}'
														},
														columns: function () {
															const getCol = BC.utils.ClassicGridUtils.getColumnByType,
																metaData = BC.model.PrimitiveValueModel.metadata;

															return [
																getCol({
																	metadata: metaData.text,
																	flex: 1,
																	cellTooltip: true
																})
															];
														}
													}
												]
											},
											{
												xtype: 'container',
												layout: {
													type: 'vbox',
													align: 'stretch'
												},
												items: [
													{
														xtype: 'bcDisplayField',
														labelWidth: 200,
														fieldLabel: PSAFS.i18n.text.STANDARD_PROMO_CODES,
														modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
														margin: '0 10 5 10'
													},
													{
														xtype: 'bcGridPanel',
														hideHeaders: true,
														scrollable: true,
														width: 400,
														height: 235,
														border: true,
														bodyBorder: true,
														margin: '0 10 0 10',
														modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
														bind: {
															store: '{defaultPromoCodeStore}'
														},
														columns: function () {
															const getCol = BC.utils.ClassicGridUtils.getColumnByType,
																metaData = BC.model.PrimitiveValueModel.metadata;

															return [
																getCol({
																	metadata: metaData.text,
																	flex: 1,
																	cellTooltip: true
																})
															];
														}
													}
												]
											},
											{
												xtype: 'bcMultiSelector',
												fieldName: BC.modelGen.KeyValueOTOModel.metadata.text.name,
												metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBaseDataOTOModel.metadata.promoCodeList,
												header: false,
												maxHeight: 360,
												width: 462,
												tbar: [
													'->',
													PSAFS.component.Button.createButtonChoose({
														handler: 'onPromoCodeButtonClick',
														bind: {
															behavior: '{promoCodeBtnBehavior}'
														}
													})
												],
												search: {
													field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
													bind: {
														store: '{promoCodeSearchStore}'
													},
													height: 280,
													width: 500
												},
												bind: {
													store: '{promoCodeMultiselectorStore}',
													hidden: '{promoCodeHidden}'
												},
												columns: [
													{
														dataIndex: 'text',
														text: 'Promo codes',
														width: 360
													},
													{
														xtype: 'checkcolumn',
														dataIndex: 'isDefault',
														text: 'is default',
														bind: {
															behavior: '{promoCodeBtnBehavior}'
														},
														width: 100
													}
												]
											},
											{
												xtype: 'container',
												layout: {
													type: 'vbox',
													align: 'stretch'
												},
												bind: {
													hidden: '{leaserFieldHidden}'
												},
												margin: '0 0 0 20',
												items: [
													{
														xtype: 'bcDisplayField',
														labelWidth: 200,
														fieldLabel: PSAFS.i18n.text.protocol.condition.ProtocolBaseConditionBaseDataOTOModel.field.PROTOCOLBASECONDITIONLEASERLIST,
													},
													{
														xtype: 'bcGridPanel',
														scrollable: true,
														width: 500,
														height: 235,
														margin: '0 10 0 0',
														border: true,
														bodyBorder: true,
														bind: {
															store: '{leaserListStore}',
															selection: '{selectedLeaser}'
														},
														tbar: [
															PSAFS.component.Button.createButtonNew({
																text: undefined,
																modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
																handler: 'onNewLeaser',
																hidden: true,
																bind: {
																	permissionLevel: '{protocolBaseConditionBaseData.protocolBaseConditionLeaserListFieldPermissionLevel}'
																}
															}),
															PSAFS.component.Button.createButtonDelete({
																modeBehavior: undefined,
																text: undefined,
																handler: 'onLeaserRemove',
																hidden: true,
																bind: {
																	behavior: '{removeLeaserBehavior}'
																}
															})
														],
														columns: function () {
															const getCol = BC.utils.ClassicGridUtils.getColumnByType,
																metaData = PSAFS.modelGen.protocol.condition.ProtocolBaseConditionLeaserItemOTOModel.metadata;

															return [
																getCol({
																	text: 'National ID',
																	metadata: metaData.customerNationalIdent,
																	width: 160,
																	cellTooltip: true
																}),
																getCol({
																	text: 'name',
																	metadata: metaData.customerLegalName,
																	flex: 1,
																	cellTooltip: true
																})
															];
														}
													}
												]
											},

										]
									}
								]
							},
							{
								xtype: 'psafsProtocolBehavior',
								width: 570,
								bind: {
									value: '{protocolBaseConditionBaseData.protocolBehaviorInfo}'
								}
							},
							{
								xtype: 'fieldset',
								title: PSAFS.i18n.text.PSAFS.view.protocol.condition.ProtocolBaseConditionSubTab.fieldSet.DEFAULT_DISCOUNT_TYPE_SETTINGS,
								height: 256,
								width: 400,
								flex: 1,
								margin: '0 10 10 0',
								layout: {
									// type: 'vbox',
									// align: 'stretch'
								},
								items: [
									{
										xtype: 'bcRadioGroup',
										metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBaseDataOTOModel.metadata.defaultDiscountType,
										dataPropertyName: BC.ToMetadata.localizedEnumOTO.fields.id.name,
										margin: '6 0 0 0',
										columns: 1,
										//flex: 1, //width issue fix for IE
										vertical: true,
										//anchor: '100%',
										width: '100%',
										defaults: {
											defaultBindProperty: null,
											disabled: true,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											bind: {
												permissionLevel: '{protocolBaseConditionBaseData.' + PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBaseDataOTOModel.metadata.defaultDiscountTypeFieldPermissionLevel.name + '}'
											},
										},
										items: [
											{
												boxLabel: PSAFS.i18n.text.PSAFS.view.protocol.condition.ProtocolBaseConditionSubTab.field.DISCOUNT_WITH_OPTIONS,
												inputValue: PSAFS.EnumMetadata.protocol.DiscountType.constants.DISCOUNT_WITH_OPTIONS.name
											},
											{
												boxLabel: PSAFS.i18n.text.PSAFS.view.protocol.condition.ProtocolBaseConditionSubTab.field.DISCOUNT_WITH_OPTIONS1,
												inputValue: PSAFS.EnumMetadata.protocol.DiscountType.constants.DISCOUNT_WITHOUT_OPTIONS.name
											}
										]
									},
								]
							},
							{
								xtype: 'fieldset',
								title: PSAFS.i18n.text.view.protocol.condition.ProtocolBaseConditionSubTab.fieldSet.TCODATA,
								height: 256,
								width: 360,
								margin: '0 10 10 0',
								layout: {
									type: 'vbox',
									align: 'stretch'
								},
								bind: {
									permissionLevel: '{protocolBaseConditionBaseData.' + PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBaseDataOTOModel.metadata.tcoFieldPermissionLevel.name + '}'
								},
								items: [
									{
										xtype: 'bcTagField',
										name: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBaseDataOTOModel.metadata.tcoCodeList.name,
										reference: 'tcoCodeListTagField',
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										tagField: {
											queryMode: 'local',
											autocomplete: 'off',
											createNewOnEnter: true,
											hideTrigger: true,
											maxHeight: 150,
											// maxLength:2,
											//enforceMaxLength:true,
											bind: {
												store: '{tcoCodeStore}'
											}
										},
										forceSelection: false
									},
									{
										xtype: 'bcRadioGroup',
										metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBaseDataOTOModel.metadata.tcoUsageType,
										dataPropertyName: BC.ToMetadata.localizedEnumOTO.fields.id.name,
										margin: '6 0 0 0',
										columns: 1,
										flex: 1, //width issue fix for IE
										vertical: true,
										anchor: '100%',
										defaults: {
											defaultBindProperty: null,
											disabled: true,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
										},
										items: [
											{
												boxLabel: PSAFS.i18n.text.view.protocol.condition.ProtocolBaseConditionSubTab.field.TCO_PROTOCOL_BASE_CONDITION,
												inputValue: PSAFS.EnumMetadata.protocol.ProtocolBaseConditionTcoUsageType.constants.PROTOCOL_BASE_CONDITION.name
											},
											{
												boxLabel: PSAFS.i18n.text.view.protocol.condition.ProtocolBaseConditionSubTab.field.TCO_LEASER,
												inputValue: PSAFS.EnumMetadata.protocol.ProtocolBaseConditionTcoUsageType.constants.LEASER.name

											}
										]
									},
								]
							},
							{
								xtype: 'fieldset',
								title: PSAFS.i18n.text.view.protocol.condition.ProtocolBaseConditionSubTab.TITLE,
								minHeight: 256,
								width: 360,
								margin: '0 10 10 0',
								layout: {
									type: 'vbox',
									align: 'stretch'
								},
								bind: {
									permissionLevel: '{protocolBaseConditionBaseData.' + PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBaseDataOTOModel.metadata.ccbFieldPermissionLevel.name + '}'
								},
								items: [
									{
										xtype: 'bcTagField',
										fieldLabel: PSAFS.i18n.text.view.protocol.condition.ProtocolBaseConditionSubTab.cashCcbCodeList.LABEL,
										name: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBaseDataOTOModel.metadata.cashCcbCodeList.name,
										reference: 'cashCcbCodeList',
										labelAlign: 'top',
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										tagField: {
											queryMode: 'local',
											autocomplete: 'off',
											createNewOnEnter: true,
											hideTrigger: true,
											//maxHeight: 150,
											//enforceMaxLength:true,
											bind: {
												store: '{cashCcbCodeStore}'
											}
										},
										forceSelection: false
									},
									{
										xtype: 'bcRadioGroup',
										metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBaseDataOTOModel.metadata.ccbUsageType,
										dataPropertyName: BC.ToMetadata.localizedEnumOTO.fields.id.name,
										//margin: '6 0 0 0',
										columns: 1,
										//flex: 1, //width issue fix for IE
										vertical: true,
										//anchor: '100%',
										defaults: {
											defaultBindProperty: null,
											disabled: true,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
										},
										items: [
											{
												boxLabel: PSAFS.i18n.text.view.protocol.condition.ProtocolBaseConditionSubTab.ProtocolBaseConditionCcbUsageType.SHARED,
												inputValue: PSAFS.EnumMetadata.protocol.ProtocolBaseConditionCcbUsageType.constants.SHARED.name
											},
											{
												boxLabel: PSAFS.i18n.text.view.protocol.condition.ProtocolBaseConditionSubTab.ProtocolBaseConditionCcbUsageType.SEPARATED,
												inputValue: PSAFS.EnumMetadata.protocol.ProtocolBaseConditionCcbUsageType.constants.SEPARATED.name

											}
										]
									},
									{
										xtype: 'bcTagField',
										fieldLabel: PSAFS.i18n.text.view.protocol.condition.ProtocolBaseConditionSubTab.leaserCcbCodeList.LABEL,
										name: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBaseDataOTOModel.metadata.leaserCcbCodeList.name,
										reference: 'leaserCcbCodeList',
										labelAlign: 'top',
										// modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										bind: {
											behavior: '{leaserCCBBehavior}'
										},
										tagField: {
											queryMode: 'local',
											autocomplete: 'off',
											createNewOnEnter: true,
											hideTrigger: true,
											//maxHeight: 150,
											//enforceMaxLength:true,
											bind: {
												store: '{leaserCcbCodeStore}'
											}
										},
										forceSelection: false
									}
								]
							},
							{
								xtype: 'fieldset',
								title: PSAFS.i18n.text.BASE_CONDITION_FILES,
								height: 256,
								width: 180,
								layout: {
									type: 'vbox'
								},
								items: [
									{
										xtype: 'button',
										handler: 'onBaseConditionDownloadClick',
										iconCls: 'fas fa-file-excel fa-4x greenIcon',
										margin: '10 0 0 20',
										border: '1px solid black',
										hidden: true,
										highlight: true,
										iconAlign: 'top',
										height: 80,
										width: 80,
										bind: {
											permissionLevel: '{protocolBaseConditionBaseData.protocolBaseConditionDataExportPermissionLevel}'
										}
									},
									// {
									// 	xtype: 'bcDisplayField',
									// 	value: PSAFS.i18n.text.DOWNLOAD_CURRENT_BASE_CONDITION,
									// 	bind: {
									// 		hidden: '{baseConditionHidden}'
									// 	}
									// },
									{
										xtype: 'bcDisplayField',
										value: PSAFS.i18n.text.NO_BASE_CONDITION,
										bind: {
											hidden: '{protocolBaseConditionBaseData.protocolBaseConditionAvailable}'
										}
									}
								]
							}
						]
					}
				}
			]
		}
	]
});