/**
 * Financial Approval Request Browse
 *
 * @author bretislav.kindl
 * @since 07.06.2022
 */
Ext.define('PSAFS.view.finance.approval.detail.request.FinancialApprovalRequestBrowse', {
	extend: 'BC.component.grid.BrowseGridPanel',
	alias: 'widget.psafsFinancialApprovalRequestBrowse',

	requires: [
		'BC.component.Button',
		'BC.utils.ClassicGridUtils',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.finance.approval.request.FinancialApprovalRequestBrowseViewOTOModel',
		'PSAFS.modelGen.finance.approval.request.FinancialApprovalRequestItemOTOModel',
		'PSAFS.view.finance.approval.detail.request.FinancialApprovalRequestBrowseController',
		'PSAFS.view.finance.approval.detail.request.FinancialApprovalRequestBrowseModel'
	],


	viewModel: { type: 'psafsFinancialApprovalRequestBrowseModel' },
	controller: /*  */ 'psafsFinancialApprovalRequestBrowseController',

	pagingConfig: {
		buttons: [
			PSAFS.component.Button.createButtonNew({
				text: PSAFS.i18n.text.view.financialApproval.detail.subTabs.financialApprovalRequest.FinancialApprovalRequestBrowse.buttons.CREATENEWCHAT,
				handler: 'onNewChat',
				bind: {
					permissionLevel: '{financialApprovalRequestCreationPermissionLevel}'
				},
				height: 30
			}),
			BC.component.Button.createButtonDetail({
				handler: 'onBtnDetail',
				highlight: true,
				disabled: true,
				bind: {
					disabled: '{!selectedRecord}'
				}
			})
		],
		prependButtons: true
	},
	gridConfig: 'later',
	bind: {
		store: '{gridStore}',
		selection: '{selectedRecord}',
		gridConfig: '{gridConfig}'
	},
	exportConfig: {
		permissionFieldName: PSAFS.modelGen.finance.approval.request.FinancialApprovalRequestBrowseViewOTOModel.metadata.financialApprovalRequestListExportPermissionLevel.name
	},
	flex: 1,

	listeners: {
		itemdblclick: 'onBtnDetail'
	},

	columns: function () {
		const m = PSAFS.modelGen.finance.approval.request.FinancialApprovalRequestItemOTOModel.metadata,
			getCol = BC.utils.ClassicGridUtils.getColumnByType;

		return [
			getCol({
				text: PSAFS.i18n.text.view.financialApproval.detail.subTabs.financialApprovalRequest.FinancialApprovalRequestBrowse.columns.SUBJECT,
				tooltip: PSAFS.i18n.text.view.financialApproval.detail.subTabs.financialApprovalRequest.FinancialApprovalRequestBrowse.columns.tooltip.SUBJECT,
				metadata: m.subject,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.view.financialApproval.detail.subTabs.financialApprovalRequest.FinancialApprovalRequestBrowse.columns.REQUESTTYPENAME,
				tooltip: PSAFS.i18n.text.view.financialApproval.detail.subTabs.financialApprovalRequest.FinancialApprovalRequestBrowse.columns.tooltip.REQUESTTYPENAME,
				metadata: m.requestTypeName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.view.financialApproval.detail.subTabs.financialApprovalRequest.FinancialApprovalRequestBrowse.columns.CREATEDBYUSERNAME,
				tooltip: PSAFS.i18n.text.view.financialApproval.detail.subTabs.financialApprovalRequest.FinancialApprovalRequestBrowse.columns.tooltip.CREATEDBYUSERNAME,
				metadata: m.createdByUserName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.view.financialApproval.detail.subTabs.financialApprovalRequest.FinancialApprovalRequestBrowse.columns.CREATEDAT,
				tooltip: PSAFS.i18n.text.view.financialApproval.detail.subTabs.financialApprovalRequest.FinancialApprovalRequestBrowse.columns.tooltip.CREATEDAT,
				metadata: m.createdAt,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.view.financialApproval.detail.subTabs.financialApprovalRequest.FinancialApprovalRequestBrowse.columns.CHANGEDAT,
				tooltip: PSAFS.i18n.text.view.financialApproval.detail.subTabs.financialApprovalRequest.FinancialApprovalRequestBrowse.columns.tooltip.CHANGEDAT,
				metadata: m.changedAt,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.view.financialApproval.detail.subTabs.financialApprovalRequest.FinancialApprovalRequestBrowse.columns.CHANGEDBYUSERNAME,
				tooltip: PSAFS.i18n.text.view.financialApproval.detail.subTabs.financialApprovalRequest.FinancialApprovalRequestBrowse.columns.tooltip.CHANGEDBYUSERNAME,
				metadata: m.changedByUserName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.view.financialApproval.detail.subTabs.financialApprovalRequest.FinancialApprovalRequestBrowse.columns.FINANCIALAPPROVALAUTHORIZATIONGROUPS,
				tooltip: PSAFS.i18n.text.view.financialApproval.detail.subTabs.financialApprovalRequest.FinancialApprovalRequestBrowse.columns.tooltip.FINANCIALAPPROVALAUTHORIZATIONGROUPS,
				metadata: m.financialApprovalAuthorizationGroups,
				cellTooltip: true
			})
		]
	}
});