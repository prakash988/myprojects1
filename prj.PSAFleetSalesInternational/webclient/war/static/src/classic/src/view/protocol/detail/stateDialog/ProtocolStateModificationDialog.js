/**
 * Protocol State Modification Dialog
 *
 * @author bretislav.kindl
 * @since 18-02-2022
 */
Ext.define('PSAFS.view.protocol.detail.stateDialog.ProtocolStateModificationDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsProtocolStateModificationDialog',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.TextArea',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.ProtocolStateModificationDataOTOModel',
		'PSAFS.view.protocol.detail.stateDialog.ProtocolStateModificationDialogController',
		'PSAFS.view.protocol.detail.stateDialog.ProtocolStateModificationDialogViewModel'
	],


	title: PSAFS.i18n.text.protocol.detail.ProtocolStateModificationDialog.TITLE,

	modal: true,
	width: 500,

	viewModel: { type: 'psafsProtocolStateModificationDialogViewModel' },
	controller: 'psafsProtocolStateModificationDialogController',

	form: {
		bindToRecord: 'protocolStateRecord',
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		bbar: [
			'->',
			PSAFS.component.Button.createButtonOk({
				handler: 'onProtocolStateModificationDialogOk',
				formBind: true,
				modeBehavior: null
			}),
			PSAFS.component.Button.createButtonClose({
				handler: function (btn) {
					btn.up('psafsProtocolStateModificationDialog').destroy();
				},
				modeBehavior: null
			})
		],
		defaults: {
			labelWidth: 130
		},
		items: [
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.protocol.detail.ProtocolStateModificationDialog.PROTOCOLSTATE,
				metadata: PSAFS.modelGen.protocol.ProtocolStateModificationDataOTOModel.metadata.protocolState,
				permissionLevel: PSAFS.modelGen.protocol.ProtocolStateModificationDataOTOModel.metadata.protocolStatePermissionLevel.name,
				defaultBindProperty: 'selection',
				forceSelection: true,
				queryCaching: false,
				bind: {
					store: '{protocolStateStore}'
				},
				listeners: {
					select: 'onProtocolStateSelect'
				}
			},
			{
				xtype: 'bcLocalizedEnumCombo',
				fieldLabel: PSAFS.i18n.text.protocol.detail.ProtocolStateModificationDialog.RESPONSIBLEUSERGROUP,
				metadata: PSAFS.modelGen.protocol.ProtocolStateModificationDataOTOModel.metadata.responsibleUserGroup,
				permissionLevel: PSAFS.modelGen.protocol.ProtocolStateModificationDataOTOModel.metadata.responsibleUserGroupPermissionLevel.name,
				// enumName: PSAFS.EnumMetadata.protocol.ProtocolResponsibleUserGroup.systemName,
				defaultBindProperty: 'selection',
				forceSelection: true,
				queryMode: 'local',
				itemId: 'responsibleGroupCombo',
				bind: {
					store: '{responsibleGroupStore}'
				}
			},
			{
				xtype: 'bcTextArea',
				fieldLabel: PSAFS.i18n.text.protocol.detail.ProtocolStateModificationDialog.INTERNALCOMMENT,
				metadata: PSAFS.modelGen.protocol.ProtocolStateModificationDataOTOModel.metadata.internalComment,
				permissionLevel: PSAFS.modelGen.protocol.ProtocolStateModificationDataOTOModel.metadata.internalCommentPermissionLevel.name,
				height: 100
			}
		]
	},

	/**
	 * @param protocolId protocol id
	 */
	initDialog: function (protocolId) {
		this.lookupController().onRefresh(protocolId);
	}
});