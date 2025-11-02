/**
 * TODO - add description
 *
 * @author simon.kohout
 * @since 25.05.2021
 */
Ext.define('PSAFS.view.customer.care.utils.CustomerCareTypeModificationDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerCareTypeModificationDialog',

	requires: [
		'BC.component.form.DateField',
		'BC.component.form.DisplayField',
		'BC.component.form.KeyValueCombo',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerCareTypeModificationDataOTOModel',
		'PSAFS.view.customer.care.utils.CustomerAreaAssignment',
		'PSAFS.view.customer.care.utils.CustomerCareTypeModificationDialogController',
		'PSAFS.view.customer.care.utils.CustomerCareTypeModificationDialogViewModel'
	],


	title: PSAFS.i18n.text.customer.dialog.title.CUSTOMERCARETYPEMODIFICATION,
	height: 490,
	width: 700,
	useDefaultPadding: true,
	modal: true,
	validateOnShow: true,

	controller: /*  */ 'psafsCustomerCareTypeModificationDialogController',
	viewModel: { type: 'psafsCustomerCareTypeModificationDialogViewModel' },

	openCustomerCareTypeModification: function (customerId, careType) {
		if (PSAFS.EnumMetadata.customer.CustomerMarketDependentCareType.constants.DEALER.name === careType) {
			this.setHeight(450);
			this.setWidth(440);
		}
		this.getController().openCustomerCareTypeModification(customerId, careType);
	},

	form: {
		bindToRecord: 'customerCareTypeData',
		buttons: [
			PSAFS.component.Button.createButtonSave({
				handler: 'onSave',
				formBind: true
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCancel'
			})],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		bind: {
			fieldDescriptorList: '{customerCareTypeData.fieldDescriptorList}'
		},
		defaults: {
			labelWidth: 250,
		},
		items: [
			{
				xtype: 'bcDisplayField',
				fieldLabel: PSAFS.i18n.text.customer.caretypemodification.field.label.NEWCARETYPE,
				metadata: PSAFS.modelGen.customer.CustomerCareTypeModificationDataOTOModel.metadata.customerCareType
			},
			{
				xtype: 'bcDateField',
				altFormats: '',
				formatText: '',
				metadata: PSAFS.modelGen.customer.CustomerCareTypeModificationDataOTOModel.metadata.protocolValidUntil,
				bindOn: 'both',
				bind: {
					fieldLabel: '{validUntilFieldLabel}',
					minValue: '{customerCareTypeData.' + PSAFS.modelGen.customer.CustomerCareTypeModificationDataOTOModel.metadata.minimalProtocolValidUntil.name + '}',
				}
			},
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMERBUSINESSTYPE,
				metadata: PSAFS.modelGen.customer.CustomerCareTypeModificationDataOTOModel.metadata.customerBusinessType,
				editable: false,
				bind: {
					store: '{customerBusinessTypeStore}',
				},

			},
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMERORIGIN,
				metadata: PSAFS.modelGen.customer.CustomerCareTypeModificationDataOTOModel.metadata.customerOrigin,
				editable: false,
				bind: {
					store: '{customerOriginListStore}',
				},
			},
			{
				xtype: 'psafsCustomerAreaAssignment',
				dialogParentResolver: function () {
					return this.up('psafsCustomerCareTypeModificationDialog').up();
				},
				margin: '15 0 0 0',
				bind: {
					customerAreaAssigmentData: '{customerCareTypeData.customerAreaAssigment}',
					customerId: '{customerCareTypeData.customerId}',
					customerCareType: '{customerCareTypeData.customerCareType}',
					internationalCustomer: '{customerCareTypeData.internationalCustomer}'
				}
			},
			{
				xtype: 'box',
				style: {
					color: 'red'
				},
				margin: '5 0 0 0',
				bind: {
					html: '{message}'
				}
			}
		]
	},
	getCustomerAssigmentCmp: function () {
		return this.down('psafsCustomerAreaAssignment');
	},
});
