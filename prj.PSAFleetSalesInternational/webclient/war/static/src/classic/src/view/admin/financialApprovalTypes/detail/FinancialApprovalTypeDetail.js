/**
 * Financial Approval Type Detail
 *
 * @author bretislav.kindl
 * @since 07.07.2022
 */
Ext.define('PSAFS.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsFinancialApprovalTypeDetail',

	requires: [
		'BC.EnumMetadata',
		'BC.component.form.BooleanCombo',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.TextField',
		'BC.component.grid.BrowseGridPanel',
		'BC.component.multiselector.MultiSelector',
		'BC.modelGen.KeyValueOTOModel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.form.FieldSet',
		'Ext.grid.column.Widget',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'Ext.toolbar.Separator',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationBrowseViewOTOModel',
		'PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationItemOTOModel',
		'PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeDetailOTOModel',
		'PSAFS.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetailController',
		'PSAFS.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetailModel'
	],


	viewModel: {
		type: 'psafsFinancialApprovalTypeDetailModel'
	},

	controller: 'psafsFinancialApprovalTypeDetailController',

	title: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.TITLE,

	listeners: {
		render: 'onRender'
	},

	modeHolder: true,
	bind: {
		mode: '{tabMode}'
	},

	bbar: [
		'->',
		PSAFS.component.Button.createButtonEdit({
			handler: 'onEdit',
			bind: {
				permissionLevel: '{financialApprovalTypeData.financialApprovalTypeModificationPermissionLevel}'
			}
		}),
		PSAFS.component.Button.createButtonNew({
			handler: 'onCopy',
			text: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.COPYBUTTON,
			bind: {
				permissionLevel: '{financialApprovalTypeData.financialApprovalNationalTypeCreationPermissionLevel}'
			}
		}),
		BC.component.Button.createButtonDelete({
			handler: 'onDelete',
			hidden: true,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			bind: {
				permissionLevel: '{financialApprovalTypeData.financialApprovalTypeDeletionPermissionLevel}',
			}
		})
	],

	items: [
		{
			xtype: 'bcFormPanel',
			bindToRecord: 'financialApprovalTypeData',
			markEditableFields: true,
			layout: {
				type: 'hbox',
				// align: 'stretch'
			},
			scrollable: true,
			fieldDefaults: {
				labelWidth: 150,
				width: 350,
				margin: '0 0 5 0'
			},
			tbar: [
				PSAFS.component.Button.createButtonSave({
					handler: 'onSave',
					formBind: true
				}),
				PSAFS.component.Button.createButtonCancel({
					handler: 'onCancel',
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
				}),
				'->'
			],
			items: [
				{
					xtype: 'fieldset',
					title: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.fieldset.FINANCIAL_APPROVAL_TYPE,
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					width: 500,
					items: [
						{
							xtype: 'bcKeyValueCombo',
							fieldLabel: PSAFS.i18n.text.MARKET,
							metadata: PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeDetailOTOModel.metadata.market,
							permissionLevel: PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeDetailOTOModel.metadata.marketFieldPermissionLevel,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
							defaultBindProperty: 'selection',
						},
						{
							xtype: 'bcKeyValueCombo',
							fieldLabel: PSAFS.i18n.text.BRAND,
							metadata: PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeDetailOTOModel.metadata.mandant,
							permissionLevel: PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeDetailOTOModel.metadata.mandantFieldPermissionLevel,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
							defaultBindProperty: 'selection',
							bind: {
								store: '{mandantStore}'
							},
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.FINANCIALAPPROVALTYPECODE,
							metadata: PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeDetailOTOModel.metadata.financialApprovalTypeCode,
							//modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForCreateOnly
						},
						{
							xtype: 'bcTextField',
							fieldLabel: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.FINANCIALAPPROVALTYPENAME,
							metadata: PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeDetailOTOModel.metadata.financialApprovalTypeName,
							permissionLevel: PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeDetailOTOModel.metadata.financialApprovalTypeNameFieldPermissionLevel,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
						},
						{
							xtype: 'bcKeyValueCombo',
							fieldLabel: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.FINANCIALAPPROVALTYPESTATE,
							metadata: PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeDetailOTOModel.metadata.financialApprovalTypeState,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
							forceSelection: true,
							editable: false,
							defaultBindProperty: 'selection',
							bind: {
								store: '{stateStore}'
							},
						},
						{
							xtype: 'fieldset',
							title: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.fieldset.IDENTIFICATION_RULES,
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							items: [
								{
									xtype: 'bcLocalizedEnumCombo',
									fieldLabel: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.fieldset.CARUTILIZATIONTYPE,
									labelWidth: 180,
									metadata: PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeDetailOTOModel.metadata.carUtilizationType,
									permissionLevel: PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeDetailOTOModel.metadata.carUtilizationTypeFieldPermissionLevel,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
									enumName: PSAFS.EnumMetadata.finance.FinancialApprovalTypeCarUtilizationType.systemName,
								},
								{
									xtype: 'fieldcontainer',
									labelStyle: 'vertical-align: top; padding-top: 5px',
									fieldLabel: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.fieldset.FINANCIALAPPROVALCUSTOMERCATEGORYLIST,
									labelWidth: 180,
									layout: {
										type: 'vbox',
										align: 'stretch'
									},
									items: [
										{
											xtype: 'bcMultiSelector',
											metadata: PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeDetailOTOModel.metadata.financialApprovalCustomerCategoryList,
											permissionLevel: PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeDetailOTOModel.metadata.financialApprovalCustomerCategoryFieldPermissionLevel,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											scrollable: 'y',
											fieldName: BC.modelGen.KeyValueOTOModel.metadata.text.name,
											allowBlank: false,
											selectToolConfig: BC.component.Button.createButtonChoose({
												modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
												formLine: true,
												bind: {
													permissionLevel: '{financialApprovalTypeData.' + PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeDetailOTOModel.metadata.financialApprovalCustomerCategoryFieldPermissionLevel.name + '}'
												},
												handler: function (button) {
													const store = button.lookupController().getStore('availableCustomerCategoryStore');
													if (store) {
														store.reload();
													}
													button.up('bcMultiSelector').onShowSearch.call(button.up('bcMultiSelector'));
												}
											}),
											search: {
												field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
												bind: {
													store: '{availableCustomerCategoryStore}'
												}
											},
											bind: {
												store: '{customerCategoryStore}'
											},
											height: 100,
											listeners: {
												afterSetMode: function (cmp, mode) {
													if (cmp.rendered) {
														if (mode === BC.utils.BehaviorUtils.modes.view) {
															cmp.header.setHidden(true);
														} else {
															if (cmp.behavior.name === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name) {
																cmp.header.setHidden(true);
															} else {
																cmp.header.setHidden(false);
															}
														}
													}
												}
											}
										}
									]
								}
							]
						}
					]
				},
				{
					xtype: 'fieldset',
					title: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.fieldset.WORKFLOW_CONFIGURATION,
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					width: 1300,
					margin: '0 0 0 10',
					items: [
						{
							xtype: 'fieldset',
							title: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.fieldset.NATIONAL_APPROVAL_WORKFLOW,
							bind: {
								permissionLevel: '{financialApprovalTypeData.' + PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeDetailOTOModel.metadata.viewFinancialApprovalTypeNationalAuthorizationListPermissionLevel.name + '}',

							},
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							items: [
								{
									xtype: 'bcBrowseGridPanel',
									gridConfig: 'later',
									bind: {
										store: '{nationalGridStore}',
										gridConfig: '{gridNationalConfig}',
										selection: '{selectedNationalRecord}'
									},
									fit: 1,
									exportConfig: {
										permissionFieldName: 'national' + PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationBrowseViewOTOModel.metadata.financialApprovalTypeAuthorizationListExportPermissionLevel.name
									},
									pagingConfig: {
										buttons: [
											BC.component.Button.createButtonNew({
												handler: 'onBtnCreateNationalGrid',
												modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
												bind: {
													permissionLevel: '{national.' + PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationBrowseViewOTOModel.metadata.financialApprovalTypeAuthorizationCreationPermissionLevel.name + '}'
												}
											}),
											BC.component.Button.createButtonDetail({
												handler: 'onBtnDetailNationalGrid',
												modeBehavior: undefined,
												disabled: true,
												bind: {
													disabled: '{!selectedNationalRecord}'
												}
											}),
											BC.component.Button.createButtonDelete({
												handler: 'onBtnDeleteNationalGrid',
												modeBehavior: undefined,
												bind: {
													behavior: '{selectedNationalRecordDeleteBtnBehavior}'
												}
											}),
											'-'
										],
										prependButtons: true
									},
									listeners: {
										itemdblclick: 'onBtnDetailNationalGrid'
									},
									columns: function () {
										const m = PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationItemOTOModel.metadata,
											getCol = BC.utils.ClassicGridUtils.getColumnByType;

										return [
											getCol({
												text: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.financialApprovalTypeNationalAuthorizationGrid.column.RANKING,
												metadata: m.ranking,
											}),
											getCol({
												text: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.financialApprovalTypeNationalAuthorizationGrid.column.AUTHORIZATIONGROUPNAME,
												metadata: m.authorizationGroupName,
											}),
											getCol({
												text: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.financialApprovalTypeNationalAuthorizationGrid.column.AUTHORIZATIONLEVEL,
												metadata: m.authorizationLevel,
											}),
											getCol({
												text: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.financialApprovalTypeNationalAuthorizationGrid.column.AUTHORIZATIONTYPE,
												metadata: m.authorizationType,
											}),
											getCol({
												text: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.financialApprovalTypeNationalAuthorizationGrid.column.ISBUYBACK,
												metadata: m.isBuyback,
												filter: {
													xtype: 'bcBooleanCombo',
													iconMapper: PSAFS.IconClassMap,
													addEmptyValue: true
												},
												iconMapper: PSAFS.IconClassMap,
												iconOnly: true
											}),
											getCol({
												text: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.financialApprovalTypeNationalAuthorizationGrid.column.ISF2M,
												metadata: m.isF2M,
												filter: {
													xtype: 'bcBooleanCombo',
													iconMapper: PSAFS.IconClassMap,
													addEmptyValue: true
												},
												iconMapper: PSAFS.IconClassMap,
												iconOnly: true
											}),
											getCol({
												text: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.financialApprovalTypeNationalAuthorizationGrid.column.ISMANDATORY,
												metadata: m.isMandatory,
												filter: {
													xtype: 'bcBooleanCombo',
													iconMapper: PSAFS.IconClassMap,
													addEmptyValue: true
												},
												iconMapper: PSAFS.IconClassMap,
												iconOnly: true
											}),
											getCol({
												text: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.financialApprovalTypeNationalAuthorizationGrid.column.ISVOLUMERESTRICTION,
												metadata: m.isVolumeRestriction,
												filter: {
													xtype: 'bcBooleanCombo',
													iconMapper: PSAFS.IconClassMap,
													addEmptyValue: true
												},
												iconMapper: PSAFS.IconClassMap,
												iconOnly: true
											}),
											getCol({
												text: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.financialApprovalTypeNationalAuthorizationGrid.column.ISMARGINRESTRICTION,
												metadata: m.isMarginRestriction,
												filter: {
													xtype: 'bcBooleanCombo',
													iconMapper: PSAFS.IconClassMap,
													addEmptyValue: true
												},
												iconMapper: PSAFS.IconClassMap,
												iconOnly: true
											}),
											{
												xtype: 'widgetcolumn',
												formLine: true,
												width: 80,
												widget: {
													xtype: 'container',
													bind: {
														hidden: '{!record}'  //This binding must be here otherwise button's binding will not work
													},
													items: [
														PSAFS.component.Button.createButton({
															text: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.financialApprovalTypeNationalAuthorizationGrid.column.USERS_BUTTON,
															tooltip: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.financialApprovalTypeNationalAuthorizationGrid.column.tooltip.USERS_BUTTON,
															actionButtonName: 'usersActionButton',
															formLine: true,
															listeners: {
																buffer: 1,
																click: 'onUsersActionBtnClick'
															},
															bind: {
																permissionLevel: '{record.financialApprovalTypeAuthorizationUserListViewingPermissionLevel}'
															}
														})
													]
												}
											}
										]
									}
								}
							]
						},
						{
							xtype: 'fieldset',
							title: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.fieldset.INTERNATIONAL_APPROVAL_WORKFLOW,
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							bind: {
								permissionLevel: '{financialApprovalTypeData.' + PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeDetailOTOModel.metadata.viewFinancialApprovalTypeInternationalAuthorizationListPermissionLevel.name + '}',

							},
							items: [
								{
									xtype: 'bcBrowseGridPanel',
									gridConfig: 'later',
									bind: {
										store: '{internationalGridStore}',
										gridConfig: '{gridInternationalConfig}',
										selection: '{selectedInternationalRecord}'
									},
									fit: 1,
									exportConfig: {
										permissionFieldName: 'international' + PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationBrowseViewOTOModel.metadata.financialApprovalTypeAuthorizationListExportPermissionLevel.name
									},
									pagingConfig: {
										buttons: [
											BC.component.Button.createButtonNew({
												handler: 'onBtnCreateInternationalGrid',
												modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
												bind: {
													permissionLevel: '{international.' + PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationBrowseViewOTOModel.metadata.financialApprovalTypeAuthorizationCreationPermissionLevel.name + '}'
												}
											}),
											BC.component.Button.createButtonDetail({
												handler: 'onBtnDetailInternationalGrid',
												modeBehavior: undefined,
												disabled: true,
												bind: {
													disabled: '{!selectedInternationalRecord}'
												}
											}),
											BC.component.Button.createButtonDelete({
												handler: 'onBtnDeleteInternationalGrid',
												modeBehavior: undefined,
												bind: {
													behavior: '{selectedInternationalRecordDeleteBtnBehavior}'
												}
											}),
											'-'
										],
										prependButtons: true
									},
									listeners: {
										itemdblclick: 'onBtnDetailInternationalGrid'
									},
									columns: function () {
										const m = PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationItemOTOModel.metadata,
											getCol = BC.utils.ClassicGridUtils.getColumnByType;

										return [
											getCol({
												text: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.financialApprovalTypeNationalAuthorizationGrid.column.RANKING,
												metadata: m.ranking,
											}),
											getCol({
												text: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.financialApprovalTypeNationalAuthorizationGrid.column.AUTHORIZATIONGROUPNAME,
												metadata: m.authorizationGroupName,
											}),
											getCol({
												text: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.financialApprovalTypeNationalAuthorizationGrid.column.AUTHORIZATIONLEVEL,
												metadata: m.authorizationLevel,
											}),
											getCol({
												text: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.financialApprovalTypeNationalAuthorizationGrid.column.AUTHORIZATIONTYPE,
												metadata: m.authorizationType,
											}),
											getCol({
												text: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.financialApprovalTypeNationalAuthorizationGrid.column.ISBUYBACK,
												metadata: m.isBuyback,
												filter: {
													xtype: 'bcBooleanCombo',
													iconMapper: PSAFS.IconClassMap,
													addEmptyValue: true
												},
												iconMapper: PSAFS.IconClassMap,
												iconOnly: true
											}),
											getCol({
												text: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.financialApprovalTypeNationalAuthorizationGrid.column.ISF2M,
												metadata: m.isF2M,
												filter: {
													xtype: 'bcBooleanCombo',
													iconMapper: PSAFS.IconClassMap,
													addEmptyValue: true
												},
												iconMapper: PSAFS.IconClassMap,
												iconOnly: true
											}),
											getCol({
												text: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.financialApprovalTypeNationalAuthorizationGrid.column.INCLUDEDMARKETCODES,
												metadata: m.includedMarketCodes,
											}),
											getCol({
												text: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.financialApprovalTypeNationalAuthorizationGrid.column.EXCLUDEDMARKETCODES,
												metadata: m.excludedMarketCodes,
											}),
											{
												xtype: 'widgetcolumn',
												formLine: true,
												width: 80,
												widget: {
													xtype: 'container',
													bind: {
														hidden: '{!record}'  //This binding must be here otherwise button's binding will not work
													},
													items: [
														PSAFS.component.Button.createButton({
															text: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.financialApprovalTypeNationalAuthorizationGrid.column.USERS_BUTTON,
															tooltip: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail.financialApprovalTypeNationalAuthorizationGrid.column.tooltip.USERS_BUTTON,
															actionButtonName: 'usersActionButton',
															formLine: true,
															listeners: {
																buffer: 1,
																click: 'onUsersActionBtnClick'
															},
															bind: {
																permissionLevel: '{record.financialApprovalTypeAuthorizationUserListViewingPermissionLevel}'
															}
														})
													]
												}
											}
										]
									}
								}
							]
						}
					]
				}
			]
		}
	]
});