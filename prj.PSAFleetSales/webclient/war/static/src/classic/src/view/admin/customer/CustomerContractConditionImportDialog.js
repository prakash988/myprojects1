/**
 * CustomerContractConditionImportDialog
 *
 * @author Sreeraj Rajappan
 * @since 14-02-2018
 */
Ext.define('PSAFS.view.admin.customer.CustomerContractConditionImportDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerContractConditionImportDialog',

	singleton: true,

	requires: [
		'BC.component.form.DateField',
		'BC.component.form.FileUploadField',
		'BC.i18n',
		'Ext.button.Button',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.CustomerContractConditionImportDataITOModel',
		'PSAFS.view.admin.customer.CustomerContractConditionImportDialogController',
		'PSAFS.view.admin.customer.CustomerContractConditionImportDialogViewModel'
	],

	viewModel: { type: 'psafsCustomerContractConditionImportDialogViewModel' },
	controller: 'psafsCustomerContractConditionImportDialogController',

	width: 420,
	closable: false,
	constrain: true,
	modal: true,
	resetOnShow: true,

	modeHolder: true,
	autoForceMode: true,
	validateOnShow: true,
	listeners: {
		show: 'onShow'
	},

	title : PSAFS.i18n.text.admin.customer.title.CUSTOMERCONTRACTCONDITIONIMPORT,

	form: {
		bindToRecord: 'dialogRecord',
		margin: 0,
		padding: 0,
		markEditableFields: true,
		trackResetOnLoad: true,
		bbar:  [
			'->',
			{
				xtype: 'button',
				iconCls: 'fa fa-bolt',
				formBind: true,
				bind: {
					text: '{importBtnText}'
				},
				handler: 'onActionBtnClick'
			},
			PSAFS.component.Button.createButtonClose({
				handler: 'onClose'
			})
		],

		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		items: [
			{
				xtype: 'bcDateField',
				fieldLabel: PSAFS.i18n.text.admin.reports.field.label.DATEFROM,
				metadata: PSAFS.modelGen.admin.CustomerContractConditionImportDataITOModel.metadata.conditionStartDate,
				allowBlank : false,
				editable: false,
				bind: {
					maxValue: '{maxDate}'
				}
			},
			{
				xtype: 'bcDateField',
				fieldLabel: PSAFS.i18n.text.admin.reports.field.label.DATETO,
				metadata: PSAFS.modelGen.admin.CustomerContractConditionImportDataITOModel.metadata.conditionEndDate,
				allowBlank : false,
				editable: false,
				bind: {
					minValue: '{minDate}'
				}
			},
			{
				xtype: 'bcFileUploadField',
				reference: 'conditionFileUploadField',
				emptyText : BC.i18n.text.common.msg.attachDocument.TEXT,
				fileField: {
					allowBlank : false
				},
				allowBlank : false,
				metadata: PSAFS.modelGen.admin.CustomerContractConditionImportDataITOModel.metadata.documentId,
				fieldLabel: BC.i18n.text.common.field.document.TEXT
			}
		]
	}
});