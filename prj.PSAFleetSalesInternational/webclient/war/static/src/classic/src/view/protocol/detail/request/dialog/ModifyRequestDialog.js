/**
 * Modify Request Dialog
 *
 * @author bretislav.kindl
 * @since 15.01.2021
 */
Ext.define('PSAFS.view.protocol.detail.request.dialog.ModifyRequestDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsModifyRequestDialog',

	requires: [
		'BC.component.Button',
		'BC.component.form.KeyValueCombo',
		'BC.component.multiselector.MultiSelector',
		'BC.modelGen.KeyValueOTOModel',
		'Ext.form.FieldContainer',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.request.ProtocolRequestAssignmentOTOModel',
		'PSAFS.view.protocol.detail.request.dialog.ModifyRequestDialogController',
		'PSAFS.view.protocol.detail.request.dialog.ModifyRequestDialogViewModel'
	],

	viewModel: { type: 'psafsModifyRequestDialogViewModel' },
	controller: 'psafsModifyRequestDialogController',

	width: 600,
	height: 320,
	title: PSAFS.i18n.text.request.dialog.TITLE,
	validateOnShow: true,

    form:{
		bindToRecord: 'protocolRequestAssignmentData',
		bbar: [
			'->',
			PSAFS.component.Button.createButtonOk({
				handler: 'onOk',
				bind:{
					disabled:'{!promoCodeContainsData}'
				}
			}),
			PSAFS.component.Button.createButtonClose({
				handler: 'onClose'
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		items: [
			{
				xtype: 'bcKeyValueCombo',
				reference: 'protocolTypeField',
				fieldLabel: PSAFS.i18n.text.PROTOCOL_TYPE,
				metadata: PSAFS.modelGen.protocol.request.ProtocolRequestAssignmentOTOModel.metadata.protocolType,
				forceSelection: true,
				queryCaching: false,
				bind: {
					store: '{protocolTypeStore}'
				},
				listeners: {
					select: 'onProtocolTypeSelect'
				}
			},
			{
				xtype: 'fieldcontainer',
				labelStyle: 'vertical-align: top; padding-top: 5px',
				fieldLabel: PSAFS.i18n.text.PROMO_CODE,
				margin: '5 0 0 0',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				items: [
					{
						xtype: 'bcMultiSelector',
						fieldName: BC.modelGen.KeyValueOTOModel.metadata.text.name,
						metadata: PSAFS.modelGen.protocol.request.ProtocolRequestAssignmentOTOModel.metadata.promoCodeList,
						scrollable: 'y',
						selectToolConfig: BC.component.Button.createButtonChoose({
							formLine: true,
							handler: function (button) {
								button.up('bcMultiSelector').onShowSearch.call(button.up('bcMultiSelector'));
							}
						}),
						search: {
							field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
							bind: {
								store: '{searchPromoCodeStore}'
							},
							width: 500
						},
						bind: {
							store: '{promoCodeStore}'
						},
						height: 120
					}
				]
			},
			{
				xtype: 'box',
				html: PSAFS.i18n.text.request.dialog.INFO_TEXT
			}
		]
	},

	/**
	 * @param protocolRequestId
	 */
	initDialog: function (protocolRequestId) {
		this.lookupController().onRefresh(protocolRequestId);
	}
});
