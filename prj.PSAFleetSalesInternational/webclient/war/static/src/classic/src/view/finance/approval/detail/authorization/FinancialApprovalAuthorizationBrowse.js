/**
 * Financial Approval Authorization Browse
 *
 * @author bretislav.kindl
 * @since 07.06.2022
 */
Ext.define('PSAFS.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationBrowse', {
	extend: 'BC.component.grid.BrowseGridPanel',
	alias: 'widget.psafsFinancialApprovalAuthorizationBrowse',

	requires: [
		'BC.component.FormDialogWindow',
		'BC.component.form.BooleanCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.TextArea',
		'BC.component.grid.plugin.CellEditingPlugin',
		'BC.utils.ClassicGridUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.finance.approval.authorization.FinancialApprovalAuthorizationBrowseViewOTOModel',
		'PSAFS.modelGen.finance.approval.authorization.FinancialApprovalAuthorizationITOModel',
		'PSAFS.modelGen.finance.approval.authorization.FinancialApprovalAuthorizationItemOTOModel',
		'PSAFS.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationBrowseController',
		'PSAFS.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationBrowseModel'
	],


	viewModel: {
		type: 'psafsFinancialApprovalAuthorizationBrowseModel'
	},

	controller: 'psafsFinancialApprovalAuthorizationBrowseController',

	lazyItems: [
		{
			xtype: 'bcFormDialogWindow',
			lazyConfigName: 'approvalWorkflowDialog',
			width: 400,
			title: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationBrowse.approvalWorkflowDialog.TITLE,
			closable: false,
			constrain: true,
			modal: true,
			resetOnShow: true,

			form: {
				margin: 0,
				padding: 0,
				markEditableFields: true,
				trackResetOnLoad: true,
				bindToRecord: 'approvalWorkflowDialogRecord',
				bbar: [
					'->',
					PSAFS.component.Button.createButtonSave({
						handler: 'onApprovalWorkflowDialogSave',
						formBind: true,
						modeBehavior: null
					}),
					PSAFS.component.Button.createButtonCancel({
						handler: 'onApprovalWorkflowDialogCancel',
						modeBehavior: null
					})
				],
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				items: [
					{
						xtype: 'bcBooleanCombo',
						fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationBrowse.approvalWorkflowDialog.APPROVED,
						metadata: PSAFS.modelGen.finance.approval.authorization.FinancialApprovalAuthorizationITOModel.metadata.approved,
						defaultBindProperty: 'value',
						allowBlank: false,
						labelAlign: 'top'
					},
					{
						xtype: 'bcTextArea',
						labelAlign: 'top',
						fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationBrowse.approvalWorkflowDialog.COMMENT,
						metadata: PSAFS.modelGen.finance.approval.authorization.FinancialApprovalAuthorizationITOModel.metadata.comment,
					},
				]
			}
		}
	],

	gridConfig: 'later',
	cls: 'bc-cell-editing bc-mode-edit',
	bind: {
		store: '{gridStore}',
		selection: '{selectedRecord}',
		gridConfig: '{gridConfig}'
	},
	exportConfig: {
		permissionFieldName: PSAFS.modelGen.finance.approval.authorization.FinancialApprovalAuthorizationBrowseViewOTOModel.metadata.financialApprovalAuthorizationListExportPermissionLevel.name
	},
	flex: 1,

	plugins: [{
		ptype: 'bcCellEditingPlugin',
		clicksToEdit: 1,
		listeners: {
			beforeedit: 'onBeforeCellEdit'
		}
	}],

	columns: function () {
		const m = PSAFS.modelGen.finance.approval.authorization.FinancialApprovalAuthorizationItemOTOModel.metadata,
			getCol = BC.utils.ClassicGridUtils.getColumnByType;

		return [
			getCol({
				text: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationBrowse.columns.RANKING,
				tooltip: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationBrowse.columns.tooltip.RANKING,
				metadata: m.ranking,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationBrowse.columns.AUTHORIZATIONGROUPNAME,
				tooltip: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationBrowse.columns.tooltip.AUTHORIZATIONGROUPNAME,
				metadata: m.authorizationGroupName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationBrowse.columns.AUTHORIZATIONLEVEL,
				tooltip: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationBrowse.columns.tooltip.AUTHORIZATIONLEVEL,
				metadata: m.authorizationLevel,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationBrowse.columns.AUTHORIZATIONTYPE,
				tooltip: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationBrowse.columns.tooltip.AUTHORIZATIONTYPE,
				metadata: m.authorizationType,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationBrowse.columns.AUTHORIZATIONSTATE,
				tooltip: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationBrowse.columns.tooltip.AUTHORIZATIONSTATE,
				metadata: m.authorizationState,
				align: 'center',
				renderer: 'authorizationStateRenderer',
				editor: {},
				filter: {
					xtype: 'bcLocalizedEnumCombo',
					iconMapper: PSAFS.IconClassMap,
					addEmptyValue: true
				}
			}),
			getCol({
				text: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationBrowse.columns.CHANGEDBYUSERNAME,
				tooltip: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationBrowse.columns.tooltip.CHANGEDBYUSERNAME,
				metadata: m.changedByUserName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationBrowse.columns.CHANGEDAT,
				tooltip: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationBrowse.columns.tooltip.CHANGEDAT,
				metadata: m.changedAt,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationBrowse.columns.COMMENT,
				tooltip: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationBrowse.columns.tooltip.COMMENT,
				metadata: m.comment,
				cellTooltip: true
			})
		]
	}
});