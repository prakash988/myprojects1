/**
 * Financial Approval Request Type - Dialog
 *
 * @author petr.darbujan
 * @since 17.08.2022
 */
Ext.define('PSAFS.view.admin.financialApproval.requestType.dialog.FinancialApprovalRequestTypeDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsFinancialApprovalRequestTypeDialog',

	requires: [
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.finance.request.FinancialApprovalRequestTypeDetailOTOModel',
		'PSAFS.view.admin.financialApproval.requestType.dialog.FinancialApprovalRequestTypeDialogController',
		'PSAFS.view.admin.financialApproval.requestType.dialog.FinancialApprovalRequestTypeDialogViewModel'
	],


	viewModel: { type: 'psafsFinancialApprovalRequestTypeDialogViewModel' },
	controller: /*  */ 'psafsFinancialApprovalRequestTypeDialogController',

	width: 600,
	modal: true,
	modeHolder: true,
	validateOnShow: true,
	bind: {
		mode: '{dialogMode}',
		title: '{dialogTitle}'
	},
	listeners: {
		render: 'onRefresh'
	},


	form: {
		bindToRecord: 'requestTypeDetail',
		margin: 0,
		padding: 0,
		markEditableFields: true,
		buttons: [
			PSAFS.component.Button.createButtonDelete({
				handler: 'onDelete',
				bind: {
					permissionLevel: '{requestTypeDetail.' + PSAFS.modelGen.admin.finance.request.FinancialApprovalRequestTypeDetailOTOModel.metadata.financialApprovalRequestTypeDeletionPermissionLevel.name + '}'
				}
			}),
			'->',
			PSAFS.component.Button.createButtonEdit({
				handler: 'onEdit',
				bind: {
					permissionLevel: '{requestTypeDetail.' + PSAFS.modelGen.admin.finance.request.FinancialApprovalRequestTypeDetailOTOModel.metadata.financialApprovalRequestTypeModificationPermissionLevel.name + '}'
				}
			}),
			PSAFS.component.Button.createButtonSave({
				handler: 'onSave',
				formBind: true
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCancelEdit',
			}),
			PSAFS.component.Button.createButtonClose({
				handler: function () {
					this.up('bcFormDialogWindow').destroy();
				}
			})
		],

		layout: {
			type: 'vbox',
			align: 'stretch'
		},

		fieldDefaults: {
			labelWidth: 170,
		},


		items: [
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.view.admin.financialApproval.requestType.dialog.FinancialApprovalRequestTypeDialog.FINANCIALAPPROVALREQUESTTYPENAME,
				metadata: PSAFS.modelGen.admin.finance.request.FinancialApprovalRequestTypeDetailOTOModel.metadata.financialApprovalRequestTypeName,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
			}
		]
	}


});