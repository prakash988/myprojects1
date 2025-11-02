/**
 * Sub Sub Channel Detail Dialog
 *
 * @author bretislav.kindl
 * @since 09.05.2023
 */
Ext.define('PSAFS.view.protocol.subSubChannel.detail.SubSubChannelDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsSubSubChannelDetailDialog',

	requires: [
		'BC.component.Button',
		'BC.component.form.CheckBox',
		'BC.component.form.DateField',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.channel.SubSubChannelDetailOTOModel',
		'PSAFS.view.protocol.subSubChannel.detail.SubSubChannelDetailDialogController',
		'PSAFS.view.protocol.subSubChannel.detail.SubSubChannelDetailDialogViewModel'
	],

	viewModel: { type: 'psafsSubSubChannelDetailDialogViewModel' },
	controller: /*  */ 'psafsSubSubChannelDetailDialogController',

	title: PSAFS.i18n.text.view.protocol.subSubChannel.detail.SubSubChannelDetailDialog.TITLE,

	bind: {
		mode: '{dialogMode}',
		title: '{dialogTitle}'
	},

	modal: true,
	modeHolder: true,
	width: 600,

	listeners: {
		render: 'onRefresh'
	},

	form: {
		bindToRecord: 'dialogData',
		margin: 0,
		padding: 0,
		markEditableFields: true,
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		fieldDefaults: {
			labelWidth: 200
		},
		buttons: [
			BC.component.Button.createButtonDelete({
				handler: 'onDelete',
				hidden: true,
				bind:{
					permissionLevel: '{dialogData.' + PSAFS.modelGen.protocol.channel.SubSubChannelDetailOTOModel.metadata.subSubChannelDeletionPermissionLevel.name + '}'
				}
			}),
			BC.component.Button.createButtonDelete({
				text: PSAFS.i18n.text.protocol.subSubChannel.detail.SubSubChannelDetailDialog.btn.terminate.TEXT,
				handler: 'onTerminate',
				iconCls: 'fa fa-terminal',
				hidden: true,
				bind:{
					permissionLevel: '{dialogData.' + PSAFS.modelGen.protocol.channel.SubSubChannelDetailOTOModel.metadata.subSubChannelTerminationPermissionLevel.name + '}'
				}
			}),
			'->',
			BC.component.Button.createButtonEdit({
				handler: 'onEdit',
				hidden: true,
				bind: {
					permissionLevel: '{dialogData.' + PSAFS.modelGen.protocol.channel.SubSubChannelDetailOTOModel.metadata.subSubChannelModificationPermissionLevel.name + '}'
				}
			}),
			BC.component.Button.createButtonSave({
				handler: 'onSave',
				formBind: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}),
			BC.component.Button.createButtonCancel({
				handler: 'onCancel',
				hidden: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
			}),
			BC.component.Button.createButtonClose({
				handler: 'onCloseDialog',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForEditOnly
			})
		],

		items: [
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.view.protocol.subSubChannel.detail.SubSubChannelDetailDialog.MARKET,
				metadata: PSAFS.modelGen.protocol.channel.SubSubChannelDetailOTOModel.metadata.market,
				permissionLevel: PSAFS.modelGen.protocol.channel.SubSubChannelDetailOTOModel.metadata.marketFieldPermissionLevel,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				defaultBindProperty: 'selection',
				bind: {
					store: '{marketStore}',
				}
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: PSAFS.i18n.text.view.protocol.subSubChannel.detail.SubSubChannelDetailDialog.ACTIVE,
				metadata: PSAFS.modelGen.protocol.channel.SubSubChannelDetailOTOModel.metadata.active,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.view.protocol.subSubChannel.detail.SubSubChannelDetailDialog.SUBSUBCHANNELNAME,
				metadata: PSAFS.modelGen.protocol.channel.SubSubChannelDetailOTOModel.metadata.subSubChannelName,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.view.protocol.subSubChannel.detail.SubSubChannelDetailDialog.SUBSUBCHANNELCODE,
				metadata: PSAFS.modelGen.protocol.channel.SubSubChannelDetailOTOModel.metadata.subSubChannelCode,
				permissionLevel: PSAFS.modelGen.protocol.channel.SubSubChannelDetailOTOModel.metadata.subSubChannelCodeFieldPermissionLevel,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
			},
			{
				xtype: 'bcDateField',
				fieldLabel: PSAFS.i18n.text.view.protocol.subSubChannel.detail.SubSubChannelDetailDialog.VALIDSINCE,
				metadata: PSAFS.modelGen.protocol.channel.SubSubChannelDetailOTOModel.metadata.validSince,
				permissionLevel: PSAFS.modelGen.protocol.channel.SubSubChannelDetailOTOModel.metadata.validSinceFieldPermissionLevel,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				bind: {
					minValue: '{dialogData.minimalValidSince}',
					maxValue: '{maximalValidSince}'
				}
			},
			{
				xtype: 'bcDateField',
				fieldLabel: PSAFS.i18n.text.view.protocol.subSubChannel.detail.SubSubChannelDetailDialog.VALIDUNTIL,
				metadata: PSAFS.modelGen.protocol.channel.SubSubChannelDetailOTOModel.metadata.validUntil,
				permissionLevel: PSAFS.modelGen.protocol.channel.SubSubChannelDetailOTOModel.metadata.validUntilFieldPermissionLevel,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				bind: {
					minValue: '{minimalValidUntil}',
					maxValue: '{dialogData.maximalValidUntil}'
				}
			},
		]
	}
});