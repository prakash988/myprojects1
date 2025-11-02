/**
 * Financial Approval Email Configuration Dialog
 *
 * @author bretislav.kindl
 * @since 29.09.2022
 */
Ext.define('PSAFS.view.admin.email.emailTemplateConfiguration.detail.EmailTemplateConfigurationDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsEmailTemplateConfigurationDialog',

	requires: [
		'BC.component.form.ComboBox',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.email.EmailTemplateConfigurationDetailOTOModel',
		'PSAFS.view.admin.email.emailTemplateConfiguration.detail.EmailHtmlEditorField',
		'PSAFS.view.admin.email.emailTemplateConfiguration.detail.EmailHtmlEditorField',
		'PSAFS.view.admin.email.emailTemplateConfiguration.detail.EmailTemplateConfigurationDialogViewModel'
	],


	viewModel: { type: 'psafsEmailTemplateConfigurationDialogModel' },
	controller: /*  */ 'psafsEmailTemplateConfigurationDialogController',

	width: 1000,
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
		bindToRecord: 'emailTemplateConfigurationDetail',
		margin: 0,
		padding: 0,
		markEditableFields: true,
		buttons: [
			PSAFS.component.Button.createButtonDelete({
				handler: 'onDelete',
				bind: {
					permissionLevel: '{emailTemplateConfigurationDetail.' + PSAFS.modelGen.admin.email.EmailTemplateConfigurationDetailOTOModel.metadata.emailTemplateConfigurationDeletionPermissionLevel.name + '}'
				}
			}),
			'->',
			PSAFS.component.Button.createButtonEdit({
				handler: 'onEdit',
				bind: {
					permissionLevel: '{emailTemplateConfigurationDetail.' + PSAFS.modelGen.admin.email.EmailTemplateConfigurationDetailOTOModel.metadata.emailTemplateConfigurationModificationPermissionLevel.name + '}'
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
				xtype: 'bcComboBox',
				fieldLabel: PSAFS.i18n.text.view.admin.financialApproval.emailConfiguration.detail.FinancialApprovalEmailConfigurationDialog.MARKET,
				metadata: PSAFS.modelGen.admin.email.EmailTemplateConfigurationDetailOTOModel.metadata.market,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				defaultBindProperty: 'selection',
				listeners: {
					change: 'onMarketSelect'
				},
				bind: {
					store: '{marketStore}'
				},
			},
			{
				xtype: 'bcComboBox',
				fieldLabel: PSAFS.i18n.text.view.admin.financialApproval.emailConfiguration.detail.FinancialApprovalEmailConfigurationDialog.LANGUAGE,
				metadata: PSAFS.modelGen.admin.email.EmailTemplateConfigurationDetailOTOModel.metadata.language,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				defaultBindProperty: 'selection',
				bind: {
					store: '{languageStore}'
				},
			},
			{
				xtype: 'bcLocalizedEnumCombo',
				fieldLabel: PSAFS.i18n.text.view.admin.financialApproval.emailConfiguration.detail.EmailTemplateConfigurationDialog.EMAILTEMPLATECONTEXT,
				metadata: PSAFS.modelGen.admin.email.EmailTemplateConfigurationDetailOTOModel.metadata.emailTemplateContext,
				//enumName: 'BCnEmailTemplateType',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				allowBlank: false,
				forceSelection: true,
				queryCaching: false,
				defaultBindProperty: 'selection',
				reference: 'emailTemplateContextCombo',
				listeners: {
					change: 'onEmailTemplateContextChanged'
				},
				bind: {
					store: '{emailTemplateContextStore}',
					modeBehavior:'{emailTemplateContextFieldModeBehavior}'
				}
			},
			{
				xtype: 'bcLocalizedEnumCombo',
				fieldLabel: PSAFS.i18n.text.view.admin.financialApproval.emailConfiguration.detail.FinancialApprovalEmailConfigurationDialog.FINANCIALAPPROVALEMAILTYPE,
				metadata: PSAFS.modelGen.admin.email.EmailTemplateConfigurationDetailOTOModel.metadata.emailTemplateType,
				//enumName: 'BCnEmailTemplateType',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				allowBlank: false,
				forceSelection: true,
				queryCaching: false,
				defaultBindProperty: 'selection',
				reference: 'emailTemplateTypeCombo',
				bind: {
					store: '{emailTemplateTypeStore}',
					modeBehavior:'{emailTemplateTypeFieldModeBehavior}'
				}
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.view.admin.financialApproval.emailConfiguration.detail.FinancialApprovalEmailConfigurationDialog.SUBJECT,
				metadata: PSAFS.modelGen.admin.email.EmailTemplateConfigurationDetailOTOModel.metadata.subject,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
			},
			{
				xtype: 'psafsEmailHtmlEditorField',
				reference: 'htmlEditor',
				fieldLabel: PSAFS.i18n.text.view.admin.financialApproval.emailConfiguration.detail.FinancialApprovalEmailConfigurationDialog.BODY,
				name: 'body',
				defaultBindProperty: null,
				labelAlign: 'top',
				margin: '0 0 0 16'
			}
		]
	}
});