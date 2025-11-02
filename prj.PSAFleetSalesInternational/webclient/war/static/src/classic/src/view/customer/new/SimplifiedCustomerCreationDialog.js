/**
 * Simplified Customer Creation Dialog
 *
 * @author bretislav.kindl
 * @since 13.05.2022
 */
Ext.define('PSAFS.view.customer.new.SimplifiedCustomerCreationDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsSimplifiedCustomerCreationDialog',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.component.form.TextField',
		'Ext.form.FieldContainer',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.SimplifiedCustomerCreationDataOTOModel',
		'PSAFS.view.customer.new.SimplifiedCustomerCreationDialogController',
		'PSAFS.view.customer.new.SimplifiedCustomerCreationDialogViewModel'
	],

	controller: /*  */ 'psafsSimplifiedCustomerCreationDialogController',
	viewModel: { type: 'psafsSimplifiedCustomerCreationDialogViewModel' },

	/**
	 * Fired when a new client has been created
	 * @event newclient
	 * @param {PSAFS.customer.CustomerCreationResultOTO} customerCreationResult
	 */

	title: PSAFS.i18n.text.view.customer.new.SimplifiedCustomerCreationDialog.TITLE,

	width: 450,

	listeners: {
		render: 'onDialogRender'
	},

	form: {
		markEditableFields: true,
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		defaults: {
			labelWidth: 170,
		},
		bbar: [
			'->',
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCancelDialog',
				modeBehavior: null
			}),
			PSAFS.component.Button.createButtonSave({
				handler: 'onCreateClient',
				formBind: true,
				modeBehavior: null
			})
		],
		bindToRecord: 'newClientData',

		items: [
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMER_NATIONAL_IDENT,
				metadata: PSAFS.modelGen.customer.SimplifiedCustomerCreationDataOTOModel.metadata.customerNationalIdent,
				fieldStyle: 'font-weight: bold;',
				reference: 'customerNationalIdentTextField',
				bindOn: 'both',
				regex: /^\S*$/,
				regexText: PSAFS.i18n.text.view.customer.address.CustomerAddressBody.CUSTOMER_NATIONAL_IDENT_VALIDATION
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.customer.field.label.CLIENT_LEGAL_NAME,
				metadata: PSAFS.modelGen.customer.SimplifiedCustomerCreationDataOTOModel.metadata.customerLegalName,
				reference: 'customerLegalNameField',
				fieldStyle: 'font-weight: bold;'
			},
			{
				xtype: 'fieldcontainer',
				layout: 'hbox',
				margin: '0',
				defaults: {
					margin: '3 0 0 0',
					bindOn: 'both',
				},
				items: [
					{
						xtype: 'bcTextField',
						metadata: PSAFS.modelGen.customer.SimplifiedCustomerCreationDataOTOModel.metadata.street,
						fieldLabel: PSAFS.i18n.text.common.field.label.STREETANDNUMBER,
						flex: 1,
						labelWidth: 170
					},
					{
						xtype: 'bcTextField',
						margin: '3 0 0 3',
						metadata: PSAFS.modelGen.customer.SimplifiedCustomerCreationDataOTOModel.metadata.streetNumber,
						width: 80
					}
				]
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMER_ADDRESS_1,
				metadata: PSAFS.modelGen.customer.SimplifiedCustomerCreationDataOTOModel.metadata.customerAddress1
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMER_ADDRESS_2,
				metadata: PSAFS.modelGen.customer.SimplifiedCustomerCreationDataOTOModel.metadata.customerAddress2
			},
			{
				xtype: 'fieldcontainer',
				layout: 'hbox',
				margin: '0',
				defaults: {
					margin: '3 0 0 0',
					bindOn: 'both',
				},
				items: [
					{
						xtype: 'bcTextField',
						fieldLabel: PSAFS.i18n.text.common.field.label.CITYANDZIP,
						metadata: PSAFS.modelGen.customer.SimplifiedCustomerCreationDataOTOModel.metadata.zip,
						//maskRe: /[0-9.]/,  //TODO PDA 2021-03-01: the format of zipCode can vary across countries: RKU decided to use only numeric format now
						maskRe: /[0-9]/,
						labelWidth: 170,
						width: 250
					},
					{
						xtype: 'bcTextField',
						margin: '3 0 0 3',
						metadata: PSAFS.modelGen.customer.SimplifiedCustomerCreationDataOTOModel.metadata.city,
						flex: 1
					}
				]
			},
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.customer.field.label.COUNTRY,
				metadata: PSAFS.modelGen.customer.SimplifiedCustomerCreationDataOTOModel.metadata.country,
				editable: true,
				forceSelection: true,
				bind: {
					store: '{customerCountryStore}',
					selection: '{selectedCustomerCountry}'
				}
			},
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.view.customer.new.SimplifiedCustomerCreationDialog.field.preferredKamDistrict.LABEL,
				metadata: PSAFS.modelGen.customer.SimplifiedCustomerCreationDataOTOModel.metadata.preferredKamDistrictId,
				editable: true,
				forceSelection: true,
				defaultBindProperty: 'selection',
				minChars: 3,
				bind: {
					store: '{preferredKamDistrictStore}'
				}
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.common.field.label.PHONE,
				metadata: PSAFS.modelGen.customer.SimplifiedCustomerCreationDataOTOModel.metadata.phone,
			}
		]
	}
});