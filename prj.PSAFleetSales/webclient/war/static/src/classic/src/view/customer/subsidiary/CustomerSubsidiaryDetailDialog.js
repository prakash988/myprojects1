/**
 * TODO - add description
 *
 * @author adam.dressler
 * @since 06.02.2018
 */
Ext.define('PSAFS.view.customer.subsidiary.CustomerSubsidiaryDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerSubsidiaryDetailDialog',

	requires: [
		'BC.component.form.ComboBox',
		'BC.i18n',
		'Ext.layout.container.HBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerSubsidiaryInfoOTOModel'
	],

	title: PSAFS.i18n.text.customer.field.label.LINKEDPSACUSTOMER + ' - ' + BC.i18n.text.common.btn.neu.LABEL,

	width: 500,

	form: {
		xtype: 'bcFormPanel',
		bindToRecord: 'subsidiaryDetailRecord',
		layout: {
			type: 'hbox',
			align: 'stretch'
		},

		bbar: [
			'->',
			PSAFS.component.Button.createButtonOk({
				handler: 'onDialogOk',
				formBind: true,
				modeBehavior: null
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCancel',
				modeBehavior: null
			})
		],

		items: [
			{
				xtype: 'bcComboBox',
				fieldLabel: PSAFS.i18n.text.customer.title.CUSTOMER,
				metadata: PSAFS.modelGen.customer.CustomerSubsidiaryInfoOTOModel.metadata.customerName,
				emptyText: PSAFS.i18n.keys.customer.finding.text.EMPTYTEXT,
				defaultBindProperty: 'selection',
				editable: true,
				forceSelection: true,
				hideTrigger: true,
				minChars: 3,
				flex: 1,
				allowBlank: false,
				queryParam: 'query',
				bind: {
					store: '{customerStore}'
				}
			}
		]
	}
});