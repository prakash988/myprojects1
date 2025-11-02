/**
 * Protocol Accounting Definition Detail Dialog
 *
 * @author bretislav.kindl
 * @since 24.05.2023
 */
Ext.define('PSAFS.view.protocol.accounting.detail.ProtocolAccountingDefinitionDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsProtocolAccountingDefinitionDetailDialog',

	requires: [
		'BC.component.Button',
		'BC.component.form.DateField',
		'BC.component.form.DisplayField',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionDetailOTOModel',
		'PSAFS.view.protocol.accounting.detail.ProtocolAccountingDefinitionDetailDialogController',
		'PSAFS.view.protocol.accounting.detail.ProtocolAccountingDefinitionDetailDialogViewModel'
	],

	viewModel: { type: 'psafsProtocolAccountingDefinitionDetailDialogViewModel' },
	controller: /*  */ 'psafsProtocolAccountingDefinitionDetailDialogController',

	title: PSAFS.i18n.text.protocol.accounting.detail.ProtocolAccountingDefinitionDetailDialog.TITLE,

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
					permissionLevel: '{dialogData.' + PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionDetailOTOModel.metadata.protocolAccountingDefinitionDeletionPermissionLevel.name + '}'
				}
			}),
			BC.component.Button.createButtonDelete({
				text: PSAFS.i18n.text.protocol.accounting.detail.ProtocolAccountingDefinitionDetailDialog.btn.TERMINATE,
				handler: 'onTerminate',
				iconCls: 'fa fa-terminal',
				hidden: true,
				bind:{
					permissionLevel: '{dialogData.' + PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionDetailOTOModel.metadata.protocolAccountingDefinitionTerminationPermissionLevel.name + '}'
				}
			}),
			'->',
			BC.component.Button.createButtonEdit({
				handler: 'onEdit',
				hidden: true,
				bind: {
					permissionLevel: '{dialogData.' + PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionDetailOTOModel.metadata.protocolAccountingDefinitionModificationPermissionLevel.name + '}'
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
				fieldLabel: PSAFS.i18n.text.protocol.accounting.detail.ProtocolAccountingDefinitionDetailDialog.MARKET,
				metadata: PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionDetailOTOModel.metadata.market,
				permissionLevel: PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionDetailOTOModel.metadata.marketFieldPermissionLevel,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
				defaultBindProperty: 'selection',
				// bind: {
				// 	store: '{marketStore}',
				// }
			},
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.protocol.accounting.detail.ProtocolAccountingDefinitionDetailDialog.MANDANT,
				metadata: PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionDetailOTOModel.metadata.mandant,
				permissionLevel: PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionDetailOTOModel.metadata.mandantFieldPermissionLevel,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
				defaultBindProperty: 'selection',
				// bind: {
				// 	store: '{mandantStore}',
				// }
			},
			{
				xtype: 'bcDisplayField',
				fieldLabel: PSAFS.i18n.text.protocol.accounting.detail.ProtocolAccountingDefinitionDetailDialog.PROMOCODE,
				metadata: PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionDetailOTOModel.metadata.promoCode,
				defaultBindProperty: null,
				bind: {
					value: '{promoCodeValue}'
				},
				renderer: 'protocolAccountingValidityKeyValueRenderer'
			},
			{
				xtype: 'bcDisplayField',
				fieldLabel: PSAFS.i18n.text.protocol.accounting.detail.ProtocolAccountingDefinitionDetailDialog.SUBSUBCHANNEL,
				metadata: PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionDetailOTOModel.metadata.subSubChannel,
				defaultBindProperty: null,
				bind: {
					value: '{subSubChannelValue}'
				},
				renderer: 'protocolAccountingValidityKeyValueRenderer'
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.protocol.accounting.detail.ProtocolAccountingDefinitionDetailDialog.OPECODE,
				metadata: PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionDetailOTOModel.metadata.opeCode,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.protocol.accounting.detail.ProtocolAccountingDefinitionDetailDialog.EOTPCODE,
				metadata: PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionDetailOTOModel.metadata.eotpCode,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
			},
			{
				xtype: 'bcDateField',
				fieldLabel: PSAFS.i18n.text.protocol.accounting.detail.ProtocolAccountingDefinitionDetailDialog.VALIDSINCE,
				metadata: PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionDetailOTOModel.metadata.validSince,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				bind: {
					minValue: '{dialogData.minimalValidSince}',
					maxValue: '{maximalValidSince}'
				}
			},
			{
				xtype: 'bcDateField',
				fieldLabel: PSAFS.i18n.text.protocol.accounting.detail.ProtocolAccountingDefinitionDetailDialog.VALIDUNTIL,
				metadata: PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionDetailOTOModel.metadata.validUntil,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				bind: {
					minValue: '{minimalValidUntil}',
					maxValue: '{dialogData.maximalValidUntil}'
				}
			},
		]
	}
});