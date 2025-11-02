/**
 * save change request dialog
 *
 * @author priyanka.khatawate
 * @since 14-12-2020
 */
Ext.define('PSAFS.view.protocol.detail.request.dialog.SaveChangeRequestDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsSaveChangeRequestDialog',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.TextArea',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.request.ProtocolRequestDetailOTOModel'
	],

	width: 500,
	//height: 200,
	title: PSAFS.i18n.text.SAVE_CHANGE_DISCOUNT_LINES_REQUEST,
	closable: false,
	constrain: true,
	modal: true,
	autoForceMode: true,
	validateOnShow: true,

	form: {
		bindToRecord: 'saveChangeRequestDialogData',
		margin: 0,
		padding: 0,
		markEditableFields: true,
		trackResetOnLoad: true,
		bbar: [
			'->',
			PSAFS.component.Button.createButtonOk({
				handler: 'onModifyProtocolRequestState',
				formBind: true
			}),
			PSAFS.component.Button.createButtonClose({
				handler: 'onSaveChangeRequestDialogClose',
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},

		defaults: {
			margin: '5 0 0 0',
			labelWidth: 140
		},
		items: [
			{
				xtype: 'bcDisplayField',
				fieldLabel: PSAFS.i18n.text.VALID_FROM1,
				metadata: PSAFS.modelGen.protocol.request.ProtocolRequestDetailOTOModel.metadata.validSince
			},
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.CHOOSE_STATUS,
				metadata: PSAFS.modelGen.protocol.request.ProtocolRequestDetailOTOModel.metadata.protocolRequestState,
				editable: true,
				forceSelection: true,
				minChars: 1,
				queryMode: 'local',
				bind: {
					store: '{availableStateListStore}'
				},
				listeners: {
					select: 'onSaveDialogProtocolRequestStateSelect'
				}
			},
			{
				xtype: 'bcLocalizedEnumCombo',
				fieldLabel: PSAFS.i18n.text.RESPONSIBLE,
				metadata: PSAFS.modelGen.protocol.request.ProtocolRequestDetailOTOModel.metadata.responsibleUserGroup,
				enumName: PSAFS.EnumMetadata.protocol.ProtocolRequestResponsibleUserGroup.systemName,
				forceSelection: true,
				editable: true,
				allowBlank: false,
			},
			{
				xtype: 'bcTextArea',
				metadata: PSAFS.modelGen.protocol.request.ProtocolRequestDetailOTOModel.metadata.comment,
				fieldLabel: PSAFS.i18n.text.protocol.request.saveChangeRequestDialog.COMMENT,
				labelStyle: 'vertical-align: top; padding-top: 5px'
			},
			{
				xtype: 'box',
				name: 'messageBox'
			}
		]
	}
});