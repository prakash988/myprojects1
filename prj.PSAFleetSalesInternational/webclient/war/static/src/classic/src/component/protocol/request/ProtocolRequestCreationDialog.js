/**
 * Protocol Request Creation Dialog
 *
 * @author petr.darbujan
 * @since 08.12.2022
 */
Ext.define('PSAFS.component.protocol.request.ProtocolRequestCreationDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsProtocolRequestCreationDialog',

	requires: [
		'BC.component.form.DateField',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n'
	],

	config: {
		/**
		 * @cfg {PSAFS.protocol.request.ProtocolRequestCreationResultOTO} protocolRequestCreationResultOTO
		 */
		protocolRequestCreationResult: null,

		/**
		 * @cfg {PSAFS.component.protocol.request.ProtocolRequestCreateButton}
		 */
		owner: null
	},


	/**
	 * Fired when a new protocol request has been created
	 * @event newprotocolrequest
	 * @param {PSAFS.protocol.request.ProtocolRequestViewDescriptorOTO} protocolRequest
	 */

	title: PSAFS.i18n.text.protocol.request.dialog.CREATETITLE,
	modal: true,

	form: {
		markEditableFields: true,
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		bbar: [
			'->',
			PSAFS.component.Button.createButtonOk({
				handler: function () {
					const dialog = this.up('psafsProtocolRequestCreationDialog')
					dialog.getOwner().createProtocolRequest(dialog.down('bcDateField').getValue());
				},
				formBind: true,
				modeBehavior: null
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: function () {
					this.up('psafsProtocolRequestCreationDialog').destroy();
				},
				modeBehavior: null
			})
		],

		items: [
			{
				xtype: 'box',
				html: PSAFS.i18n.text.protocol.request.dialog.newRequestInfo.MSG,
				width: 440,
				margin: '0 0 15 0'
			},
			{
				xtype: 'bcDateField',
				fieldLabel: PSAFS.i18n.text.protocol.request.dialog.VALIDSINCE,
				labelWidth: 270,
				width: 440,
				allowBlank: false,
				margin: '0 0 5 0'
			}
		]
	},

	/**
	 * @param {PSAFS.protocol.request.ProtocolRequestCreationResultOTO} result
	 */
	updateProtocolRequestCreationResult: function (result) {
		if (result) {
			const dateField = this.down('bcDateField');
			dateField.setMaxValue(result.maximalValidSince);
			dateField.setMinValue(result.minimalValidSince);
		}
	}
});