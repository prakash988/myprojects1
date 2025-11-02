/**
 * Protocol State Modification Dialog
 *
 * @author bretislav.kindl
 * @since 18-02-2022
 */
Ext.define('PSAFS.view.finance.approval.detail.stateDialog.FinancialApprovalStateModificationDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsFinancialApprovalStateModificationDialog',

	requires: [
		'BC.component.form.KeyValueCombo',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.view.finance.approval.detail.stateDialog.FinancialApprovalStateModificationDialogController',
		'PSAFS.view.finance.approval.detail.stateDialog.FinancialApprovalStateModificationDialogViewModel'
	],


	title: PSAFS.i18n.text.view.finance.approval.detail.stateDialog.FinancialApprovalStateModificationDialog.TITLE,

	modal: true,
	width: 500,

	viewModel: { type: 'psafsFinancialApprovalStateModificationDialogViewModel' },
	controller: 'psafsFinancialApprovalStateModificationDialogController',

	form: {
		bindToRecord: 'stateRecord',
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		bbar: [
			'->',
			PSAFS.component.Button.createButtonOk({
				handler: 'onStateModificationDialogOk',
				formBind: true,
				modeBehavior: null
			}),
			PSAFS.component.Button.createButtonClose({
				handler: function (btn) {
					btn.up('psafsFinancialApprovalStateModificationDialog').destroy();
				},
				modeBehavior: null
			})
		],
		defaults: {
			labelWidth: 130
		},
		items: [
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.stateDialog.FinancialApprovalStateModificationDialog.FINANCIALAPPROVALSTATE,
				allowBlank: false,
				dataType: 'BCnFinancialApprovalState',
				name: 'financialApprovalState',
				defaultBindProperty: 'selection',
				forceSelection: true,
				queryCaching: false,
				bind: {
					store: '{stateStore}'
				}
			}
		]
	}
});