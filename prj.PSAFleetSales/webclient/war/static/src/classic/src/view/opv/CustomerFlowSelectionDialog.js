/**
 * @author adam.dressler
 * @since 28.03.2018
 */
Ext.define('PSAFS.view.opv.CustomerFlowSelectionDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerFlowSelectionDialog',

	requires: [
		'BC.ToMetadata',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.RadioGroup',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.view.customer.CustomerDetailTab',
		'PSAFS.view.opv.CustomerFlowSelectionDialogController',
		'PSAFS.view.opv.CustomerFlowSelectionDialogViewModel'
	],

	getCustomerDetailTabConfig: function(){
		return {xtype: 'psafsCustomerDetailTab'}
	},

	singleton: true,
	closable: false,
	constrain: true,
	useDefaultPadding: true,
	modal: true,
	width: 600,
	height: 200,

	viewModel: { type: 'psafsCustomerFlowSelectionDialogViewModel' },
	controller: 'psafsCustomerFlowSelectionDialogController',

	title: '',

	listeners: {
		show: 'onCustomerFlowSelectionDialogShow'
	},

	form: {
		xtype: 'bcFormPanel',
		bodyPadding: 10,
		padding: 10,
		bindToRecord: 'customerFlowRecord',
		useDefaultPadding: true,
		markEditableFields: true,
		trackResetOnLoad: true,
		layout: {
			type: 'vbox',
			align: 'stretch'
		},

		bbar: [
			'->',
			PSAFS.component.Button.createButtonOk({
				handler: 'onOk'
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: function () {
					this.up('psafsCustomerFlowSelectionDialog').hide();
				}
			})
		],

		defaults: {
			labelWidth: 60
		},

		items: [
			{
				xtype: 'bcRadioGroup',
				dataPropertyName: BC.ToMetadata.KeyValueOTO.fields.id.name,
				// fieldLabel: PSAFS.i18n.text.contact.field.label.CONTACTTARGETNAME,
				flex: 1,
				columns: 1,
				vertical: true,
				name: 'contactTargetName',
				defaults: {
					flex: 1,
					defaultBindProperty: null,
					height: 15
				},
				items: [
					{
						boxLabel: ' ',
						hidden: true,
						bind: {
							hidden: '{customerDetailHidden}',
							boxLabel: '{openCustomerDetailLabel}'
						},
						inputValue: 'CUSTOMERDETAIL'
					},
					{
						boxLabel: PSAFS.i18n.text.customer.radio.field.label.CREATECUSTOMER,
						inputValue: 'CREATECUSTOMER'
					},
					{
						boxLabel: PSAFS.i18n.text.customer.field.label.LINKEDPSACUSTOMER,
						inputValue: 'LINKEDPSACUSTOMER',
						listeners: {
							change: 'onChange'
						}
					}
				]
			},
			{
				xtype: 'bcKeyValueCombo',
				name: 'customerWhispererName',
				fieldLabel: PSAFS.i18n.keys.customer.title.CUSTOMER,
				emptyText: PSAFS.i18n.text.customer.finding.text.EMPTYTEXT,
				allowBlank: false,
				hideTrigger: true,
				forceSelection: true,
				queryParam: 'query',
				hidden: true,
				defaultBindProperty: 'selection',
				bind: {
					hidden: '{showCombo}',
					store: '{customerMandantStore}'
				},
				listeners: {
					expand: function () {
						var store = this.getStore();

						if (store) {
							store.load();
						}
					}
				}
			}
		]
	}
});