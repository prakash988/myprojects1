/**
 * Dealer access detail dialog
 *
 * @author adam.dressler
 * @since 06.02.2018
 */
Ext.define('PSAFS.view.customer.dealeraccess.DealerAccessDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsDealerAccessDetailDialog',

	requires: [
		'BC.component.form.ComboBox',
		'BC.i18n',
		'Ext.layout.container.HBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.dealer.DealerInfoOTOModel'
	],

	title: PSAFS.i18n.text.customer.dealeraccess.title.ACCESSIBLEDEALERENTRY + ' - ' + BC.i18n.text.common.btn.neu.LABEL,

	width: 500,

	form: {
		bindToRecord: 'dealerAccessDetailRecord',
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
				fieldLabel: PSAFS.i18n.text.dealer.field.label.DEALERNAME,
				metadata: PSAFS.modelGen.dealer.DealerInfoOTOModel.metadata.dealerName,
				defaultBindProperty: 'selection',
				editable: true,
				forceSelection: true,
				hideTrigger: true,
				minChars: 3,
				flex: 1,
				allowBlank: false,
				queryParam: 'query',
				bind: {
					store: '{dealerAccessComboStore}'
				}
			}
		]
	}
});