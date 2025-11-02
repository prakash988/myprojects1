/**
 * FinancialApprovalTypeAuthorizationUserListDialog
 *
 * @author bretislav.kindl
 * @since 15.01.2024
 */
Ext.define('PSAFS.view.admin.financialApprovalTypes.detail.authorizationUserDialog.FinancialApprovalTypeAuthorizationUserListDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsFinancialApprovalTypeAuthorizationUserListDialog',

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Fill',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationUserItemOTOModel',
		'PSAFS.view.admin.financialApprovalTypes.detail.authorizationUserDialog.FinancialApprovalTypeAuthorizationUserListDialogController',
		'PSAFS.view.admin.financialApprovalTypes.detail.authorizationUserDialog.FinancialApprovalTypeAuthorizationUserListDialogViewModel'
	],

	viewModel: { type: 'psafsFinancialApprovalTypeAuthorizationUserListDialogViewModel' },
	controller: 'psafsFinancialApprovalTypeAuthorizationUserListDialogController',

	width: 850,
	title: PSAFS.i18n.text.admin.financialApprovalTypes.detail.authorizationUserDialog.FinancialApprovalTypeAuthorizationUserListDialog.TITLE,
	closable: false,

	listeners: {
		render: 'onRefresh'
	},

	form: {
		margin: 0,
		padding: 0,
		markEditableFields: true,
		trackResetOnLoad: true,
		bbar: [
			'->',
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCloseButton',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
			})
		],
		items: [
			{
				xtype: 'box',
				flex: 1,
				height: 25,
				bind:{
					html: '{authorizationGroupNameHtml}'
				}
			},
			{
				xtype: 'bcBrowseGridPanel',
				flex: 1,
				maxHeight: 480,
				bind: {
					store: '{gridStore}',
					gridConfig: '{gridConfig}',
					selection: '{selectedRecord}'
				},
				gridConfig: 'later',
				scrollable: 'y',
				exportConfig: null,
				pagingConfig: null,
				columns: function () {
					const metaData = PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationUserItemOTOModel.metadata,
						getCol = BC.utils.ClassicGridUtils.getColumnByType;

					return [
						getCol({
							text: PSAFS.i18n.text.admin.financialApprovalTypes.detail.authorizationUserDialog.FinancialApprovalTypeAuthorizationUserListDialog.column.text.LASTNAME,
							tooltip: PSAFS.i18n.text.admin.financialApprovalTypes.detail.authorizationUserDialog.FinancialApprovalTypeAuthorizationUserListDialog.column.tooltip.LASTNAME,
							metadata: metaData.lastName,
							width: 160,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.admin.financialApprovalTypes.detail.authorizationUserDialog.FinancialApprovalTypeAuthorizationUserListDialog.column.text.FIRSTNAME,
							tooltip: PSAFS.i18n.text.admin.financialApprovalTypes.detail.authorizationUserDialog.FinancialApprovalTypeAuthorizationUserListDialog.column.tooltip.FIRSTNAME,
							metadata: metaData.firstName,
							width: 160,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.admin.financialApprovalTypes.detail.authorizationUserDialog.FinancialApprovalTypeAuthorizationUserListDialog.column.text.MARKETNAME,
							tooltip: PSAFS.i18n.text.admin.financialApprovalTypes.detail.authorizationUserDialog.FinancialApprovalTypeAuthorizationUserListDialog.column.tooltip.MARKETNAME,
							metadata: metaData.marketName,
							width: 200,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.admin.financialApprovalTypes.detail.authorizationUserDialog.FinancialApprovalTypeAuthorizationUserListDialog.column.text.CONFIDENTIALDATAACCESSIBLE,
							tooltip: PSAFS.i18n.text.admin.financialApprovalTypes.detail.authorizationUserDialog.FinancialApprovalTypeAuthorizationUserListDialog.column.tooltip.CONFIDENTIALDATAACCESSIBLE,
							metadata: metaData.confidentialDataAccessible,
							width: 140,
							cellTooltip: true,
							filter: {
								xtype: 'bcBooleanCombo',
								iconMapper: PSAFS.IconClassMap,
								addEmptyValue: true
							},
							iconMapper: PSAFS.IconClassMap,
							iconOnly: true
						})
					]
				}  //columns end
			},
		]
	}
});