/**
 * Available Financial Approval Dialog
 *
 * @author petr.darbujan
 * @since 28.08.2024
 */
Ext.define('PSAFS.view.finance.approval.detail.baseData.availableFA.AvailableFinancialApprovalDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.psafsAvailableFinancialApprovalDialog',

	requires: [
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.component.grid.ColumnFactory',
		'PSAFS.i18n',
		'PSAFS.modelGen.finance.approval.AvailableFinancialApprovalItemOTOModel',
		'PSAFS.view.finance.approval.detail.baseData.availableFA.AvailableFinancialApprovalDialogModel'
	],

	viewModel: { type: 'psafsAvailableFinancialApprovalDialogModel' },

	title: PSAFS.i18n.text.view.finance.approval.detail.baseData.availableFA.AvailableFinancialApprovalDialog.TITLE,

	/**
	 * @event select
	 * @param {string} fawId
	 */

	maxWidth: 1280,
	maxHeight: 700,

	autoWidth: true,
	autoHeight: true,

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			// exportConfig: {
			// 	permissionFieldName: PSAFS.modelGen.finance.approval.AvailableFinancialApprovalBrowseViewOTOModel.metadata..name,
			// },
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
				gridConfig: '{gridConfig}'
			},

			listeners: {
				//itemdblclick: 'onApprovalDetail'
			},
			flex: 1,
			columns: function () {
				const m = PSAFS.modelGen.finance.approval.AvailableFinancialApprovalItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					PSAFS.component.grid.ColumnFactory.customerNationalIdentColumn(m.customerNationalIdent, m.customerId),
					PSAFS.component.grid.ColumnFactory.customerLegalNameColumn(m.customerLegalName, m.customerId),
					PSAFS.component.grid.ColumnFactory.financialApprovalCodeColumn(m.financialApprovalCode, m.financialApprovalId),
					PSAFS.component.grid.ColumnFactory.protocolCodeColumn(m.protocolCode, m.protocolId),
					PSAFS.component.grid.ColumnFactory.profitabilityStudyCodeColumn(m.profitabilityStudyCode),
					PSAFS.component.grid.ColumnFactory.changedDateColumn(m.changedAt),
					PSAFS.component.grid.ColumnFactory.changedByUserColumn(m.changedByUserName)
				]
			}
		}
	],

	bbar: [
		'->',
		PSAFS.component.Button.createButtonNext({
			text: PSAFS.i18n.text.view.finance.approval.detail.baseData.availableFA.AvailableFinancialApprovalDialog.button.SELECT,
			handler: function (btn) {
				const selectedRecord = btn.lookupViewModel().get('selectedRecord');
				if (selectedRecord) {
					const dialog = btn.up('bcDialogWindow');
					dialog.fireEvent("select", selectedRecord.getId());
					dialog.destroy();
				}
			},
			formBind: true,
			modeBehavior: null,
			bind: {
				disabled: '{!selectedRecord}'
			}
		}),
		PSAFS.component.Button.createButtonClose({
			handler: function (btn) {
				btn.up('bcDialogWindow').destroy();
			},
			modeBehavior: null
		})
	]
});