/**
 * Customer Contact frequency report dialog
 *
 * @author adam.dressler
 * @since 03.01.2018
 */
Ext.define('PSAFS.view.report.customerContactFrequency.CustomerContactFrequencyReport', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerContactFrequencyReport',

	singleton: true,

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.NumberField',
		'Ext.container.Container',
		'Ext.form.CheckboxGroup',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.EnumMetadata',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.contact.report.ContactFrequencyPerCustomerReportFilterITOModel',
		'PSAFS.view.report.customerContactFrequency.CustomerContactFrequencyReportDialogController',
		'PSAFS.view.report.customerContactFrequency.CustomerContactFrequencyReportDialogViewModel'
	],

	useDefaultPadding: true,
	validateOnShow: true,

	listeners: {
		show: 'onDlgShow'
	},

	viewModel: { type: 'psafsCustomerContactFrequencyReportDialogViewModel' },
	controller: 'psafsCustomerContactFrequencyReportDialogController',

	title: PSAFS.i18n.text.admin.report.title.KAMCONTACTFREQUENCYPERCUSTOMER, //Kontaktfrequenz nach Kunden

	form: {
		xtype: 'bcFormPanel',
		bindToRecord: 'customerContactFrequencyData',
		markEditableFields: true,
		trackResetOnLoad: true,
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		defaults: {
			labelWidth: 140,
			defaults: {
				labelWidth: 140
			}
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
				metadata: PSAFS.modelGen.contact.report.ContactFrequencyPerCustomerReportFilterITOModel.metadata.responsibleUserId,
				editable: true,
				required: true,
				allowBlank: false,
				minChars: 3,
				queryParam: 'query',
				forceSelection: true,
				addEmptyValue: true,
				emptyValueText: PSAFS.i18n.text.common.text.ALL,
				bind: {
					store: '{kamStore}'
				}
			},
			{
				xtype: 'checkboxgroup',
				fieldLabel: PSAFS.i18n.text.contact.field.label.CONTACTTYPE,
				metadata: PSAFS.modelGen.contact.report.ContactFrequencyPerCustomerReportFilterITOModel.metadata.contactTypes,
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
				metadata: PSAFS.modelGen.contact.report.ContactFrequencyPerCustomerReportFilterITOModel.metadata.customerClassificationId,
				required: true,
				allowBlank: false,
				editable: true,
				minChars: 3,
				queryParam: 'query',
				bind: {
					store: '{clasificationStore}'
				}
			},
			{
				xtype: 'bcBooleanCombo',
				fieldLabel: PSAFS.i18n.text.customer.report.field.label.DIRECTCUSTOMERCARE+'here',
				metadata: PSAFS.modelGen.contact.report.ContactFrequencyPerCustomerReportFilterITOModel.metadata.isDirectCustomerCare,
				required: true,
				defaultBindProperty: 'value',
				emptyValueText: PSAFS.i18n.text.common.text.ALL,
				addEmptyValue: true,
				allowBlank: false
			},
			{
				xtype: 'container',
				layout: {
					type: 'hbox'
				},
				items: [
					{
						xtype: 'bcKeyValueCombo',
						fieldLabel: PSAFS.i18n.text.admin.report.field.label.CARPARKSIZE,
						metadata: PSAFS.modelGen.contact.report.ContactFrequencyPerCustomerReportFilterITOModel.metadata.vehicleCountComparisonOperator,
						width: 220,
						required: true,
						allowBlank: false,
						editable: true,
						minChars: 3,
						queryParam: 'query',
						bind: {
							store: '{operatorStore}'
						}
					},
					{
						xtype: 'bcNumberField',
						minValue: 0,
						flex: 1,
						metadata: PSAFS.modelGen.contact.report.ContactFrequencyPerCustomerReportFilterITOModel.metadata.vehicleCount
					}
				]
			},
			{
				xtype: 'container',
				// style: 'padding-top: 2px',
				layout: {
					type: 'hbox'
				},
				items: [
					{
						xtype: 'bcKeyValueCombo',
						fieldLabel: PSAFS.i18n.text.admin.report.field.label.CARBONUSAPPLICATIONCOUNT,
						metadata: PSAFS.modelGen.contact.report.ContactFrequencyPerCustomerReportFilterITOModel.metadata.carBonusApplicationCountComparisonOperator,
						width: 220,
						required: true,
						allowBlank: false,
						editable: true,
						minChars: 3,
						queryParam: 'query',
						bind: {
							store: '{operatorStore}'
						}
					},
					{
						xtype: 'bcNumberField',
						minValue: 0,
						flex: 1,
						metadata: PSAFS.modelGen.contact.report.ContactFrequencyPerCustomerReportFilterITOModel.metadata.carBonusApplicationCount
					}
				]
			},
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.admin.report.field.label.EVALUATIONYEAR,
				metadata: PSAFS.modelGen.contact.report.ContactFrequencyPerCustomerReportFilterITOModel.metadata.year,
				// style: 'padding-top: 2px',
				required: true,
				allowBlank: false,
				editable: true,
				minChars: 3,
				queryParam: 'query',
				maskRe: /[0-9]/,
				bind: {
					store: '{evaluationYearStore}'
				}
			}
		]
	}
});