/**
 * ProtocolLeaserDialog
 *
 * @author priyanka.khatawate
 * @since 15-10-2020
 */
Ext.define('PSAFS.view.protocol.detail.leaser.ProtocolLeaserDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsProtocolLeaserDialog',

	requires: [
		'BC.component.form.ComboBox',
		'BC.i18n',
		'Ext.layout.container.HBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n'
	],

	title: PSAFS.i18n.text.SEARCH_CLIENT_IN_FLEET_SALES_AND_ESTABLISH_LINK + ' - ' + BC.i18n.text.common.btn.neu.LABEL,

	resetOnShow: true,
	modal: true,
	width: 500,

	form: {
		layout: {
			type: 'hbox',
			align: 'stretch'
		},

		bbar: [
			'->',
			PSAFS.component.Button.createButtonOk({
				handler: 'onAddLeaser',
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
				emptyText: PSAFS.i18n.text.ENTER_FLEETID__COMPANY_NAME_OR_CITY,
				fieldLabel: PSAFS.i18n.text.CLIENT,
				//metadata: PSAFS.modelGen.protocol.leaser.ProtocolLeaserItemOTOModel.metadata.leaserLegalName,
				defaultBindProperty: 'selection',
				editable: true,
				forceSelection: true,
				hideTrigger: true,
				minChars: 3,
				flex: 1,
				allowBlank: false,
				queryParam: 'query',
				bind: {
					store: '{leaserComboStore}',
					selection: '{leaser}'
				}
			}
		]
	}
});