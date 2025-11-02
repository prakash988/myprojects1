/**
 * Customer Contact report dialog
 *
 * @author adam.dressler
 * @since 03.01.2018
 */
Ext.define('PSAFS.view.report.CustomerContactReportSetupReport', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerContactReportSetupReport',

	singleton: true,

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.form.DateField',
		'BC.component.form.KeyValueCombo',
		'Ext.form.CheckboxGroup',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.EnumMetadata',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.contact.report.CustomerContactReportFilterITOModel',
		'PSAFS.view.report.CustomerContactReportSetupDialogController',
		'PSAFS.view.report.CustomerContactReportSetupDialogViewModel'
	],

	useDefaultPadding: true,

	listeners: {
		show: 'onDlgShow',
		afterrender: 'onAfterRender'

	},

	viewModel: { type: 'psafsCustomerContactReportSetupDialogViewModel' },
	controller: /*  */ 'psafsCustomerContactReportSetupDialogController',

	title: PSAFS.i18n.text.admin.reports.title.KAMCUSTOMERCONTACT, // "KAM-Kundenbetreuung"

	form: {
		xtype: 'bcFormPanel',
		bindToRecord: 'dialogData',
		layout: {
			type: 'vbox',
			align: 'top'
		},
		markEditableFields: true,
		trackResetOnLoad: true,
		defaults: {
			labelWidth: 140
		},

		bbar: [
			'->',
			PSAFS.component.Button.createButtonGenerate({
				handler: 'onGenerate',
				formBind: true
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCancel'
			})
		],

		items: [
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.common.field.label.KEYACCOUNTMANAGER,
				metadata: PSAFS.modelGen.contact.report.CustomerContactReportFilterITOModel.metadata.responsibleUserId,
				editable: true,
				required: true,
				allowBlank: false,
				minChars: 3,
				queryParam: 'query',
				bind: {
					store: '{kamStore}'
				}
			},
			{
				xtype: 'checkboxgroup',
				fieldLabel: PSAFS.i18n.text.contact.field.label.CONTACTTYPE,
				metadata: PSAFS.modelGen.contact.report.CustomerContactReportFilterITOModel.metadata.contactTypes,
				labelStyle: 'width: 140px !important',
				isFormField: false,
				columns: 1,
				vertical: true,
				items: [
					{
						boxLabel: PSAFS.i18n.text.contact.contacttype.PERSONALLY,
						name: PSAFS.EnumMetadata.contact.ContactType.constants.PERSONALLY.name
					},
					{
						boxLabel: PSAFS.i18n.text.contact.contacttype.PERSONALLYBYDEALER,
						name: PSAFS.EnumMetadata.contact.ContactType.constants.PERSONALLY_BY_DEALER.name
					},
					{
						boxLabel: PSAFS.i18n.text.contact.contacttype.EMAIL,
						name: PSAFS.EnumMetadata.contact.ContactType.constants.EMAIL.name
					},
					{
						boxLabel: PSAFS.i18n.text.contact.contacttype.PHONE,
						name: PSAFS.EnumMetadata.contact.ContactType.constants.PHONE.name
					},
					{
						boxLabel: PSAFS.i18n.text.contact.contacttype.OTHER,
						name: PSAFS.EnumMetadata.contact.ContactType.constants.OTHER.name
					}
				]
			},
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.customer.field.label.CLASSIFICATION,
				metadata: PSAFS.modelGen.contact.report.CustomerContactReportFilterITOModel.metadata.customerClassificationId,
				required: true,
				allowBlank: false,
				editable: true,
				minChars: 3,
				queryParam: 'query',
				bind: {
					store: '{classificationStore}'
				}
			},
			{
				xtype: 'bcBooleanCombo',
				fieldLabel: PSAFS.i18n.text.customer.report.field.label.DIRECTCUSTOMERCARE,
				metadata: PSAFS.modelGen.contact.report.CustomerContactReportFilterITOModel.metadata.isDirectCustomerCare,
				reference: 'directCustomerCareCombo',
				required: true,
				allowBlank: false,
				editable: true,
				addEmptyValue: true,
				emptyValueText: PSAFS.i18n.text.common.text.ALL
			},
			{
				xtype: 'bcDateField',
				fieldLabel: PSAFS.i18n.text.admin.reports.field.label.DATEFROM,
				metadata: PSAFS.modelGen.contact.report.CustomerContactReportFilterITOModel.metadata.dateFrom,
				reference: 'dateFrom'
			},
			{
				xtype: 'bcDateField',
				fieldLabel: PSAFS.i18n.text.admin.reports.field.label.DATETO,
				metadata: PSAFS.modelGen.contact.report.CustomerContactReportFilterITOModel.metadata.dateTo,
				reference: 'dateTo'
			}
		]
	}
});