/**
 * Financial Approval Email Notification - Dialog
 *
 * @author petr.darbujan
 * @since 17.08.2022
 */
Ext.define('PSAFS.view.admin.financialApproval.emailNotification.dialog.FinancialApprovalEmailNotificationDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsFinancialApprovalEmailNotificationDialog',

	requires: [
		'BC.component.form.ComboBox',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.TextArea',
		'BC.component.form.TextField',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.finance.notification.FinancialApprovalEmailNotificationDetailOTOModel',
		'PSAFS.view.admin.financialApproval.emailNotification.dialog.FinancialApprovalEmailNotificationDialogController',
		'PSAFS.view.admin.financialApproval.emailNotification.dialog.FinancialApprovalEmailNotificationDialogViewModel'
	],


	viewModel: { type: 'psafsFinancialApprovalEmailNotificationDialogViewModel' },
	controller: /*  */ 'psafsFinancialApprovalEmailNotificationDialogController',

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
		bindToRecord: 'emailNotificationDetail',
		margin: 0,
		padding: 0,
		markEditableFields: true,
		buttons: [
			PSAFS.component.Button.createButtonDelete({
				handler: 'onDelete',
				bind: {
					permissionLevel: '{emailNotificationDetail.' + PSAFS.modelGen.admin.finance.notification.FinancialApprovalEmailNotificationDetailOTOModel.metadata.financialApprovalEmailNotificationDeletionPermissionLevel.name + '}'
				}
			}),
			'->',
			PSAFS.component.Button.createButtonEdit({
				handler: 'onEdit',
				bind: {
					permissionLevel: '{emailNotificationDetail.' + PSAFS.modelGen.admin.finance.notification.FinancialApprovalEmailNotificationDetailOTOModel.metadata.financialApprovalEmailNotificationModificationPermissionLevel.name + '}'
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
				fieldLabel: PSAFS.i18n.text.view.admin.financialApproval.emailNotification.dialog.FinancialApprovalEmailNotificationDialog.field.EMAIL,
				metadata: PSAFS.modelGen.admin.finance.notification.FinancialApprovalEmailNotificationDetailOTOModel.metadata.email,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				vtype: 'email'
			},
			{
				xtype: 'bcComboBox',
				fieldLabel: PSAFS.i18n.text.view.admin.financialApproval.emailNotification.dialog.FinancialApprovalEmailNotificationDialog.field.FINANCIALAPPROVALAUTHORIZATIONGROUP,
				metadata: PSAFS.modelGen.admin.finance.notification.FinancialApprovalEmailNotificationDetailOTOModel.metadata.financialApprovalAuthorizationGroup,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				defaultBindProperty: 'selection',
				bind: {
					store: '{financialApprovalAuthorizationGroupStore}'
				}
			},
			{
				xtype: 'bcComboBox',
				fieldLabel: PSAFS.i18n.text.view.admin.financialApproval.emailNotification.dialog.FinancialApprovalEmailNotificationDialog.field.MARKET,
				metadata: PSAFS.modelGen.admin.finance.notification.FinancialApprovalEmailNotificationDetailOTOModel.metadata.market,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				defaultBindProperty: 'selection',
				bind: {
					store: '{marketStore}'
				},
				listeners: {
					select: 'onMarketSelect'
				}
			},
			{
				xtype: 'bcComboBox',
				fieldLabel: PSAFS.i18n.text.view.admin.financialApproval.emailNotification.dialog.FinancialApprovalEmailNotificationDialog.field.MANDANT,
				metadata: PSAFS.modelGen.admin.finance.notification.FinancialApprovalEmailNotificationDetailOTOModel.metadata.mandant,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				defaultBindProperty: 'selection',
				queryCaching: false,
				bind: {
					store: '{mandantStore}'
				}
			},
			{
				xtype: 'bcComboBox',
				fieldLabel: PSAFS.i18n.text.view.admin.financialApproval.emailNotification.dialog.FinancialApprovalEmailNotificationDialog.field.FINANCIALAPPROVALCUSTOMERCATEGORY,
				metadata: PSAFS.modelGen.admin.finance.notification.FinancialApprovalEmailNotificationDetailOTOModel.metadata.financialApprovalCustomerCategory,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				defaultBindProperty: 'selection',
				bind: {
					store: '{financialApprovalCustomerCategoryStore}'
				}
			},
			{
				xtype: 'bcComboBox',
				fieldLabel: PSAFS.i18n.text.view.admin.financialApproval.emailNotification.dialog.FinancialApprovalEmailNotificationDialog.field.FINANCIALAPPROVALCARSEGMENT,
				metadata: PSAFS.modelGen.admin.finance.notification.FinancialApprovalEmailNotificationDetailOTOModel.metadata.financialApprovalCarSegment,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				defaultBindProperty: 'selection',
				bind: {
					store: '{financialApprovalCarSegmentStore}'
				}
			},
			{
				xtype: 'bcLocalizedEnumCombo',
				fieldLabel: PSAFS.i18n.text.view.admin.financialApproval.emailNotification.dialog.FinancialApprovalEmailNotificationDialog.field.BUYBACK,
				metadata: PSAFS.modelGen.admin.finance.notification.FinancialApprovalEmailNotificationDetailOTOModel.metadata.buyback,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
			},
			{
				xtype: 'bcLocalizedEnumCombo',
				fieldLabel: PSAFS.i18n.text.view.admin.financialApproval.emailNotification.dialog.FinancialApprovalEmailNotificationDialog.field.F2M,
				metadata: PSAFS.modelGen.admin.finance.notification.FinancialApprovalEmailNotificationDetailOTOModel.metadata.f2m,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
			},
			{
				xtype: 'bcLocalizedEnumCombo',
				fieldLabel: PSAFS.i18n.text.view.admin.financialApproval.emailNotification.dialog.FinancialApprovalEmailNotificationDialog.field.CONFIDENTIAL,
				metadata: PSAFS.modelGen.admin.finance.notification.FinancialApprovalEmailNotificationDetailOTOModel.metadata.confidential,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
			},
			{
				xtype: 'bcTextArea',
				fieldLabel: PSAFS.i18n.text.view.admin.financialApproval.emailNotification.dialog.FinancialApprovalEmailNotificationDialog.field.COMMENT,
				metadata: PSAFS.modelGen.admin.finance.notification.FinancialApprovalEmailNotificationDetailOTOModel.metadata.comment,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				margin: '24 0 0 0',
				height: 120
			}
		]
	}


});