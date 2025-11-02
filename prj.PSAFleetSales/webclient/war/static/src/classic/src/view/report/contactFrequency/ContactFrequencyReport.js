/**
 * Customer Contact frequency report dialog
 *
 * @author adam.dressler
 * @since 03.01.2018
 */
Ext.define('PSAFS.view.report.contactFrequency.ContactFrequencyReport', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsContactFrequencyReport',

	singleton: true,

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.modelGen.KeyValueOTOModel',
		'Ext.form.CheckboxGroup',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.EnumMetadata',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.contact.report.ContactFrequencyReportFilterITOModel',
		'PSAFS.view.report.contactFrequency.ContactFrequencyReportController',
		'PSAFS.view.report.contactFrequency.ContactFrequencyReportViewModel'
	],

	useDefaultPadding: true,
	validateOnShow: true,

	listeners: {
		show: 'onDlgShow'
	},

	defaultContext: 'mandant',

	viewModel: { type: 'psafsContactFrequencyReportViewModel' },
	controller: 'psafsContactFrequencyReportController',

	title: PSAFS.i18n.text.admin.reports.title.KAMCONTACTFREQUENCY, // "Kontaktfrequenz KAM"
	// width: 370,
	// height: 375,

	form: {
		xtype: 'bcFormPanel',
		bindToRecord: 'contactFrequencyData',
		markEditableFields: true,
		trackResetOnLoad: true,
		flex: 1,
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
				metadata: PSAFS.modelGen.contact.report.ContactFrequencyReportFilterITOModel.metadata.responsibleUserId,
				editable: true,
				required: true,
				allowBlank: false,
				forceSelection: true,
				minChars: 3,
				queryParam: 'query',
				bind: {
					store: '{kamStore}'
				}
			},
			{
				xtype: 'bcLocalizedEnumCombo',
				fieldLabel: PSAFS.i18n.text.contact.report.field.label.CONTACTWITH,
				metadata: PSAFS.modelGen.contact.report.ContactFrequencyReportFilterITOModel.metadata.contactTargetType,
				enumName: PSAFS.EnumMetadata.contact.ContactTargetType.systemName,
				editable: false,
				allowBlank: false,
				autoLoadOnValue: true,
				forceSelection: true,
				bind: {
					selection: '{contactSelection}'
				},
				store: {
					addEmptyValue: true,
					emptyValueText: PSAFS.i18n.text.common.text.ALL
				}
			},
			{
				xtype: 'checkboxgroup',
				fieldLabel: PSAFS.i18n.text.contact.field.label.CONTACTTYPE,
				metadata: PSAFS.modelGen.contact.report.ContactFrequencyReportFilterITOModel.metadata.contactTypes,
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
				metadata: PSAFS.modelGen.contact.report.ContactFrequencyReportFilterITOModel.metadata.customerClassificationId,
				required: true,
				allowBlank: false,
				editable: true,
				minChars: 3,
				queryParam: 'query',
				bind: {
					store: '{classificationStore}',
					disabled: '{comboDisabled}'
				},
				listeners: {
					disable: 'onClassificationComboDisable'
				}
			},
			{
				xtype: 'bcBooleanCombo',
				fieldLabel: PSAFS.i18n.text.customer.report.field.label.DIRECTCUSTOMERCARE,
				metadata: PSAFS.modelGen.contact.report.ContactFrequencyReportFilterITOModel.metadata.isDirectCustomerCare,
				reference: 'directCustomerCareCombo',
				required: true,
				defaultBindProperty: 'value',
				allowBlank: false,
				editable: true,
				addEmptyValue: true,
				emptyValueText: PSAFS.i18n.text.common.text.ALL,
				bind: {
					disabled: '{comboDisabled}'
				},
				listeners: {
					disable: 'onDirectCustomerCareComboDisable'
				}
			},
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.admin.report.field.label.EVALUATIONYEAR,
				metadata: PSAFS.modelGen.contact.report.ContactFrequencyReportFilterITOModel.metadata.year,
				required: true,
				allowBlank: false,
				editable: true,
				maskRe: /[0-9]/,
				queryMode: 'local',
				bind: {
					store: '{evaluationYearStore}'
				}
			}
		]
	}
});