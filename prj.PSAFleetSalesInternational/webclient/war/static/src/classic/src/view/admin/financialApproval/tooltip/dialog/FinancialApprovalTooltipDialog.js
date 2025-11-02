/**
 * Financial Approval Tooltip Dialog
 *
 * @author bretislav.kindl
 * @since 11.10.2022
 */
Ext.define('PSAFS.view.admin.financialApproval.tooltip.dialog.FinancialApprovalTooltipDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsFinancialApprovalTooltipDialog',

	requires: [
		'BC.component.Button',
		'BC.component.form.ComboBox',
		'BC.component.form.TextArea',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.finance.tooltip.FinancialApprovalTooltipDetailOTOModel',
		'PSAFS.view.admin.financialApproval.tooltip.dialog.FinancialApprovalTooltipDialogController',
		'PSAFS.view.admin.financialApproval.tooltip.dialog.FinancialApprovalTooltipDialogModel'
	],


	viewModel: {
		type: 'psafsFinancialApprovalTooltipDialogModel'
	},

	controller: 'psafsFinancialApprovalTooltipDialogController',

	listeners: {
		render: 'onRefresh'
	},

	/**
	 * @event recordchanged
	 */

	width: 500,
	modal: true,
	title: PSAFS.i18n.text.admin.financialApproval.tooltip.dialog.FinancialApprovalTooltipDialog.TITLE,
	validateOnShow: true,
	scrollable: true,

	modeHolder: true,
	bind: {
		mode: '{dialogMode}',
		title: '{title}'
	},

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
					permissionLevel: '{dialogData.' + PSAFS.modelGen.admin.finance.tooltip.FinancialApprovalTooltipDetailOTOModel.metadata.financialApprovalTooltipDeletionPermissionLevel.name + '}',
				}
			}),
			'->',
			BC.component.Button.createButtonEdit({
				handler: 'onEdit',
				hidden: true,
				bind: {
					permissionLevel: '{dialogData.' + PSAFS.modelGen.admin.finance.tooltip.FinancialApprovalTooltipDetailOTOModel.metadata.financialApprovalTooltipModificationPermissionLevel.name + '}'
				}
			}),
			BC.component.Button.createButtonSave({
				handler: 'onSave',
				formBind: true
			}),
			BC.component.Button.createButtonCancel({
				handler: 'onCancelEdit',
				hidden: true
			}),
			BC.component.Button.createButtonClose({
				handler: 'onCancelEdit',
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		defaults: {
			labelWidth: 190,
			width: 300,
		},
		items: [
			{
				xtype: 'bcComboBox',
				fieldLabel: PSAFS.i18n.text.admin.financialApproval.tooltip.dialog.FinancialApprovalTooltipDialog.FINANCIALAPPROVALFIELDTYPE,
				metadata: PSAFS.modelGen.admin.finance.tooltip.FinancialApprovalTooltipDetailOTOModel.metadata.financialApprovalFieldType,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				defaultBindProperty: 'selection',
				forceSelection: true,
				bind: {
					store: '{availableFinancialApprovalFieldTypeStore}'
				},
			},
			{
				xtype: 'bcTextArea',
				fieldLabel: PSAFS.i18n.text.admin.financialApproval.tooltip.dialog.FinancialApprovalTooltipDialog.TOOLTIP,
				metadata: PSAFS.modelGen.admin.finance.tooltip.FinancialApprovalTooltipDetailOTOModel.metadata.tooltip,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				labelAlign: 'top',
			},
		]
	}
});