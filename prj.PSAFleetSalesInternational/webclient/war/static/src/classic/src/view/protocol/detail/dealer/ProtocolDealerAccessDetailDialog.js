/**
 * Protocol Dealer Access Detail Dialog
 *
 * @author priyanka.khatawate
 * @since 07-10-2020
 */
Ext.define('PSAFS.view.protocol.detail.dealer.ProtocolDealerAccessDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsProtocolDealerAccessDetailDialog',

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

	modal: true,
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
				queryCaching: false,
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