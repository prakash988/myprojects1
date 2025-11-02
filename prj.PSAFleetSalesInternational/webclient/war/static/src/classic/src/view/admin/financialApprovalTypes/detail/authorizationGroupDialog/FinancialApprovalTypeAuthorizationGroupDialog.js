/**
 * Financial Approval Type Authorization Group Dialog
 *
 * @author bretislav.kindl
 * @since 12.07.2022
 */
Ext.define('PSAFS.view.admin.financialApprovalTypes.detail.authorizationGroupDialog.FinancialApprovalTypeAuthorizationGroupDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsFinancialApprovalTypeAuthorizationGroupDialog',

	requires: [
		'BC.component.Button',
		'BC.component.FormDialogWindow',
		'BC.component.form.CheckBox',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.NumberField',
		'BC.component.grid.GridPanel',
		'BC.component.multiselector.MultiSelector',
		'BC.modelGen.KeyValueOTOModel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.container.Container',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationDetailOTOModel',
		'PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationRestrictionItemOTOModel',
		'PSAFS.view.admin.financialApprovalTypes.detail.authorizationGroupDialog.FinancialApprovalTypeAuthorizationGroupDialogController',
		'PSAFS.view.admin.financialApprovalTypes.detail.authorizationGroupDialog.FinancialApprovalTypeAuthorizationGroupDialogViewModel'
	],

	viewModel: {
		type: 'psafsFinancialApprovalTypeAuthorizationGroupDialogViewModel'
	},

	controller: 'psafsFinancialApprovalTypeAuthorizationGroupDialogController',

	listeners: {
		render: 'onRefresh'
	},

	/**
	 * @event recordchanged
	 */

	width: 500,
	modal: true,
	title: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.authorizationGroupDialog.FinancialApprovalTypeAuthorizationGroupDialog.TITLE,
	validateOnShow: true,
	scrollable: true,

	modeHolder: true,
	bind: {
		mode: '{dialogMode}',
		title: '{title}'
	},

	lazyItems: [
		{
			xtype: 'bcFormDialogWindow',
			lazyConfigName: 'restrictionDialog',
			width: 350,
			title: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.authorizationGroupDialog.FinancialApprovalTypeAuthorizationGroupDialog.restrictionDialog.TITLE,

			closable: false,
			modal: true,
			validateOnShow: true,

			form: {
				xtype: 'bcFormPanel',
				margin: 0,
				padding: 0,
				bindToRecord: 'restrictionDialogData',
				markEditableFields: true,
				trackResetOnLoad: true,
				bbar: [
					PSAFS.component.Button.createButtonSave({
						handler: 'onSaveRestrictionDialog',
						formBind: true,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
					}),
					'->',
					PSAFS.component.Button.createButtonClose({
						handler: 'onCloseRestrictionDialog',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
					})
				],

				layout: {
					type: 'vbox',
					align: 'stretch'
				},

				defaults: {
					margin: '5 0 0 0',
					labelWidth: 150
				},
				items: [
					{
						xtype: 'bcKeyValueCombo',
						fieldLabel: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.authorizationGroupDialog.FinancialApprovalTypeAuthorizationGroupDialog.restrictionGrid.MARKETNAME,
						name: 'market',
						allowBlank: false,
						forceSelection: true,
						editable: false,
						bind: {
							store: '{availableVolumeMarketRestrictionStore}',
							hidden: '{specialAllRecordFlag}',
							allowBlank: '{specialAllRecordFlag}'
						}
					},
					{
						xtype: 'bcNumberField',
						fieldLabel: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.authorizationGroupDialog.FinancialApprovalTypeAuthorizationGroupDialog.restrictionGrid.VOLUMETHRESHOLD,
						metadata: PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationRestrictionItemOTOModel.metadata.volumeThreshold
					},
					{
						xtype: 'bcNumberField',
						fieldLabel: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.authorizationGroupDialog.FinancialApprovalTypeAuthorizationGroupDialog.restrictionGrid.MARKETTHRESHOLD,
						metadata: PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationRestrictionItemOTOModel.metadata.marginThreshold
					}
				]
			}
		}
	],

	form: {
		margin: 0,
		padding: 0,
		markEditableFields: true,
		trackResetOnLoad: true,
		bindToRecord: 'dialogData',
		buttons: [
			BC.component.Button.createButtonDelete({
				handler: 'onDelete',
				hidden: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly,
				bind: {
					permissionLevel: '{dialogData.' + PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationDetailOTOModel.metadata.financialApprovalTypeAuthorizationDeletionPermissionLevel.name + '}',
				}
			}),
			'->',
			BC.component.Button.createButtonSave({
				handler: 'onSave',
				formBind: true
			}),
			BC.component.Button.createButtonClose({
				handler: 'onCloseDialog',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		fieldDefaults: {
			labelWidth: 190,
		},
		items: [
			{
				xtype: 'bcNumberField',
				fieldLabel: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.authorizationGroupDialog.FinancialApprovalTypeAuthorizationGroupDialog.RANKING,
				metadata: PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationDetailOTOModel.metadata.ranking,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
			},
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.authorizationGroupDialog.FinancialApprovalTypeAuthorizationGroupDialog.AUTHORIZATIONGROUP,
				metadata: PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationDetailOTOModel.metadata.authorizationGroup,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				forceSelection: true,
				editable: false,
				bind: {
					store: '{availableFinancialApprovalGroupList}'
				}
			},
			{
				xtype: 'bcLocalizedEnumCombo',
				fieldLabel: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.authorizationGroupDialog.FinancialApprovalTypeAuthorizationGroupDialog.AUTHORIZATIONTYPE,
				metadata: PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationDetailOTOModel.metadata.authorizationType,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				enumName: PSAFS.EnumMetadata.finance.FinancialApprovalAuthorizationType.systemName,
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.authorizationGroupDialog.FinancialApprovalTypeAuthorizationGroupDialog.BUYBACK,
				metadata: PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationDetailOTOModel.metadata.buyback,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.authorizationGroupDialog.FinancialApprovalTypeAuthorizationGroupDialog.F2M,
				metadata: PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationDetailOTOModel.metadata.f2m,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.authorizationGroupDialog.FinancialApprovalTypeAuthorizationGroupDialog.MANDATORY,
				metadata: PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationDetailOTOModel.metadata.mandatory,
				permissionLevel: PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationDetailOTOModel.metadata.mandatoryFieldPermissionLevel
			},
			{
				xtype: 'container',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				bind: {
					behavior: '{marketRestrictionFieldBehavior}'
				},
				items: [
					{
						xtype: 'bcLocalizedEnumCombo',
						fieldLabel: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.authorizationGroupDialog.FinancialApprovalTypeAuthorizationGroupDialog.MARKETRESTRICTIONTYPE,
						metadata: PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationDetailOTOModel.metadata.marketRestrictionType,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
						enumName: PSAFS.EnumMetadata.finance.approval.type.FinancialApprovalTypeAuthorizationMarketRestrictionType.systemName,
						bind: {
							permissionLevel: '{dialogData.' + PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationDetailOTOModel.metadata.marketRestrictionFieldPermissionLevel.name + '}'
						},
						listeners: {
							select: 'onMarketRestrictionTypeSelect'
						}
					},
					{
						xtype: 'bcMultiSelector',
						margin: '4 0 4 195',
						scrollable: 'y',
						fieldName: BC.modelGen.KeyValueOTOModel.metadata.text.name,
						hidden: true,
						selectToolConfig: BC.component.Button.createButtonChoose({
							formLine: true,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
							handler: function (button) {
								const store = button.lookupController().getStore('availableMarketRestrictionStore');
								if (store) {
									store.reload();
								}
								button.up('bcMultiSelector').onShowSearch.call(button.up('bcMultiSelector'));
							},
							reference: 'marketRestrictionListSelectBtn',
							bind: {
								permissionLevel: '{dialogData.' + PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationDetailOTOModel.metadata.marketRestrictionFieldPermissionLevel.name + '}'
							}
						}),
						search: {
							field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
							bind: {
								store: '{availableMarketRestrictionStore}'
							}
						},
						bind: {
							store: '{marketRestrictionStore}',
							hidden: '{isMarketRestrictionListHidden}'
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
				bind: {
					behavior: '{restrictionFieldBehavior}'
				},
				items: [
					{
						xtype: 'bcGridPanel',
						bind: {
							store: '{restrictionListStore}',
							selection: '{selectedRestrictionRecord}'
						},
						padding: '10 0 0 0',
						height: 250,
						sortable: false,
						sortableColumns: false,
						enableColumnMove: false,
						enableColumnResize: false,
						border: true,
						metadata: PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationDetailOTOModel.metadata.restrictionList,
						tbar: [
							PSAFS.component.Button.createButtonNew({
								handler: 'onBtnCreateAddRestriction',
								text: undefined,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
								bind: {
									permissionLevel: '{dialogData.' + PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationDetailOTOModel.metadata.restrictionFieldPermissionLevel.name + '}'
								}
							}),
							PSAFS.component.Button.createButtonEdit({
								handler: 'onBtnEditAddRestriction',
								text: undefined,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
								disabled: true,
								bind: {
									disabled: '{editRestrictionDisabled}'
								}
							}),
							PSAFS.component.Button.createButtonDelete({
								handler: 'onBtnDeleteRestriction',
								text: undefined,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
								disabled: true,
								bind: {
									disabled: '{deleteRestrictionDisabled}'
								}
							})
						],
						columns: function () {
							const m = PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationRestrictionItemOTOModel.metadata,
								getCol = BC.utils.ClassicGridUtils.getColumnByType;

							return [
								getCol({
									text: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.authorizationGroupDialog.FinancialApprovalTypeAuthorizationGroupDialog.restrictionGrid.VOLUMETHRESHOLD,
									metadata: m.volumeThreshold,
									flex: 1
								}),
								getCol({
									text: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.authorizationGroupDialog.FinancialApprovalTypeAuthorizationGroupDialog.restrictionGrid.MARGINTRESHOLD,
									metadata: m.marginThreshold,
									flex: 1
								}),
								getCol({
									text: PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.authorizationGroupDialog.FinancialApprovalTypeAuthorizationGroupDialog.restrictionGrid.MARKETNAME,
									metadata: m.marketName,
									flex: 1
								})
							]
						}
					}
				]
			}
		]
	}
});