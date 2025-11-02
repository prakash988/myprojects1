/**
 * Financial Approval Document Type - Dialog
 *
 * @author petr.darbujan
 * @since 17.08.2022
 */
Ext.define('PSAFS.view.admin.financialApproval.documentType.dialog.FinancialApprovalDocumentTypeDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsFinancialApprovalDocumentTypeDialog',

	requires: [
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.finance.document.FinancialApprovalDocumentTypeDetailOTOModel',
		'PSAFS.view.admin.financialApproval.documentType.dialog.FinancialApprovalDocumentTypeDialogController',
		'PSAFS.view.admin.financialApproval.documentType.dialog.FinancialApprovalDocumentTypeDialogViewModel'
	],


	viewModel: { type: 'psafsFinancialApprovalDocumentTypeDialogViewModel' },
	controller: /*  */ 'psafsFinancialApprovalDocumentTypeDialogController',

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
		bindToRecord: 'documentTypeDetail',
		margin: 0,
		padding: 0,
		markEditableFields: true,
		buttons: [
			PSAFS.component.Button.createButtonDelete({
				handler: 'onDelete',
				bind: {
					permissionLevel: '{documentTypeDetail.' + PSAFS.modelGen.admin.finance.document.FinancialApprovalDocumentTypeDetailOTOModel.metadata.financialApprovalDocumentTypeDeletionPermissionLevel.name + '}'
				}
			}),
			'->',
			PSAFS.component.Button.createButtonEdit({
				handler: 'onEdit',
				bind: {
					permissionLevel: '{documentTypeDetail.' + PSAFS.modelGen.admin.finance.document.FinancialApprovalDocumentTypeDetailOTOModel.metadata.financialApprovalDocumentTypeModificationPermissionLevel.name + '}'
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
				fieldLabel: PSAFS.i18n.text.view.admin.financialApproval.documentType.dialog.FinancialApprovalDocumentTypeDialog.FINANCIALAPPROVALDOCUMENTTYPENAME,
				metadata: PSAFS.modelGen.admin.finance.document.FinancialApprovalDocumentTypeDetailOTOModel.metadata.financialApprovalDocumentTypeName,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
			}
		]
	}


});