/**
 * Financial Approval Customer Selection Dialog
 *
 * @author bretislav.kindl
 * @since 13.05.2022
 */
Ext.define('PSAFS.view.finance.approval.browse.FinancialApprovalCustomerSelectionDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsFinancialApprovalCustomerSelectionDialog',

	requires: [
		'BC.component.form.ComboBox',
		'Ext.layout.container.HBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
	],


	title: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalCustomerSelectionDialog.TITLE,

	resetOnShow: true,
	modal: true,
	width: 700,

	form: {
		layout: {
			type: 'hbox',
			align: 'stretch'
		},

		bbar: [
			PSAFS.component.Button.createButtonNew({
				text: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalCustomerSelectionDialog.btn.CREATE_NEW_CLIENT,
				handler: 'onCreateNewClient',
				modeBehavior: null,
				disabled: true,
				bind: {
					//disabled: '{createNewClientBtnDisabled}'
					permissionLevel: '{simplifiedCustomerCreationPermissionLevel}'
				}
			}),
			'->',
			PSAFS.component.Button.createButtonOk({
				handler: 'onSelectClient',
				formBind: true,
				modeBehavior: null
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCancelDialog',
				modeBehavior: null
			})
		],

		items: [
			{
				xtype: 'bcComboBox',
				emptyText: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalCustomerSelectionDialog.searchComboBox.EMPTYTEXT,
				fieldLabel: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalCustomerSelectionDialog.searchComboBox.FIELDLABEL,
				labelWidth: 180,
				defaultBindProperty: 'selection',
				editable: true,
				forceSelection: true,
				hideTrigger: true,
				minChars: 3,
				flex: 1,
				allowBlank: false,
				queryCaching: false,
				queryParam: 'query',
				bind: {
					store: '{clientComboStore}',
					selection: '{selectedClient}'
				}
			}
		]
	}
});