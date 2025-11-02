/**
 * ProtocolLeaserSubTab
 *
 * @author priyanka.khatawate
 * @since 12-10-2020
 */
Ext.define('PSAFS.view.protocol.detail.leaser.ProtocolLeaserSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsProtocolLeaserSubTab',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.FormPanel',
		'BC.component.grid.FilterDateField',
		'BC.component.grid.GridPanel',
		'BC.component.grid.plugin.CellEditingPlugin',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.form.FieldSet',
		'Ext.grid.column.RowNumberer',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.leaser.ProtocolLeaserDataOTOModel',
		'PSAFS.modelGen.protocol.leaser.ProtocolLeaserItemOTOModel',
		'PSAFS.view.protocol.detail.leaser.ProtocolLeaserDialog',
		'PSAFS.view.protocol.detail.leaser.ProtocolLeaserSubTabController',
		'PSAFS.view.protocol.detail.leaser.ProtocolLeaserSubTabViewModel'
	],

	controller: /* */  'psafsProtocolLeaserSubTabController',
	viewModel: { type: 'psafsProtocolLeaserSubTabViewModel' },

	title: PSAFS.i18n.text.LEASER,

	lazyItems: [{ xtype: 'psafsProtocolLeaserDialog', lazyConfigName: 'protocolLeaserDialog' }],

	listeners: {
		render: 'onRefresh'
	},

	modeHolder: true,
	bind: {
		mode: '{subTabMode}'
	},

	layout: 'fit',
	tbar: [
		PSAFS.component.Button.createButtonEdit({
			handler: 'onEdit',
			bind: {
				permissionLevel: '{protocolLeaserData.protocolLeaserDataModificationPermissionLevel}'
				//permissionLevel: '{protocolLeaserData' + PSAFS.modelGen.protocol.leaser.ProtocolLeaserDataOTOModel.metadata.protocolLeaserDataModificationPermissionLevel.name + '}'
			}
		}),
		PSAFS.component.Button.createButtonSave({
			handler: 'onSave',
			formBind: true,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
		}),
		PSAFS.component.Button.createButtonCancel({
			handler: 'onEditCancel',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
		})
	],
	items: [
		{
			xtype: 'bcFormPanel',
			bindToRecord: 'protocolLeaserData',
			markEditableFields: true,
			layout: {
				type: 'vbox'
			},
			items: [
				{
					xtype: 'fieldset',
					minHeight: '300px',
					title: PSAFS.i18n.text.LEASER_THAT_CAN_USE_THE_PROTOCOL,
					items: [
						{
							xtype: 'bcCheckBox',
							fieldLabel: PSAFS.i18n.text.LEASER_MANDATORY,
							metadata: PSAFS.modelGen.protocol.leaser.ProtocolLeaserDataOTOModel.metadata.leaserMandatory,
							padding: '0 0 10px 0',
							labelWidth: 200,
							bind: {
								behavior: '{leaserMandatoryBehavior}'
							}
						},
						{
							xtype: 'bcGridPanel',
							enableColumnMove: false,
							enableColumnHide: false,
							minHeight: 200,
							width: 894,
							border: true,
							bind: {
								store: '{leaserStore}',
								selection: '{selectedRecord}'
							},
							plugins: [{
								ptype: 'bcCellEditingPlugin',
								clicksToEdit: 1,
								listeners: {
									beforeedit: 'onBeforeCellEdit',
									edit: 'onCellEdit'
								}
							}],
							tbar: [
								PSAFS.component.Button.createButtonNew({
									text: undefined,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
									handler: 'onNewLeaser',
									hidden: true,
									bind: {
										permissionLevel: '{protocolLeaserData.protocolLeaserAddingPermissionLevel}'
									}
								}),
								PSAFS.component.Button.createButtonDelete({
									modeBehavior: undefined,
									text: undefined,
									handler: 'onLeaserRemove',
									hidden: true,
									bind: {
										behavior: '{deleteButtonBehavior}'
									}
								})
							],

							columns: function () {
								const m = PSAFS.modelGen.protocol.leaser.ProtocolLeaserItemOTOModel.metadata,
									getCol = BC.utils.ClassicGridUtils.getColumnByType;

								return [
									{ xtype: 'rownumberer' },
									getCol({
										text: PSAFS.i18n.text.NATIONAL_ID,
										metadata: m.leaserNationalIdent,
										width: 120
									}),
									getCol({
										text: PSAFS.i18n.text.NAME,
										metadata: m.leaserLegalName,
										cellTooltip: true,
										width: 260
									}),
									getCol({
										text: PSAFS.i18n.text.VALID_FROM,
										width: 120,
										metadata: m.validSince,
										renderer: 'onCellRenderer',
										editor: {
											xtype: 'bcFilterDateField',
											fieldStyle: 'text-align:center;'
										},
										cellTooltip: true
									}),
									getCol({
										text: PSAFS.i18n.text.VALID_TILL,
										width: 120,
										metadata: m.validUntil,
										renderer: 'onCellRenderer',
										editor: {
											xtype: 'bcFilterDateField',
											fieldStyle: 'text-align:center;'
										},
										cellTooltip: true,
									}),
									getCol({
										text: PSAFS.i18n.text.protocol.detail.leaser.ProtocolLeaserSubTab.column.text.TCOCODE,
										metadata: m.tcoCode,
										bind: {
											hidden: '{tcoCodeColumnHidden}'
										},
										perissionName: PSAFS.modelGen.protocol.leaser.ProtocolLeaserDataOTOModel.metadata.protocolLeaserTcoCodeFieldPermissionLevel,
										cellTooltip: true,
										width: 120
									}),
									getCol({
										text: PSAFS.i18n.text.STATUS,
										metadata: m.state,
										cellTooltip: true,
										width: 120
									})
								]
							}
						}
					]
				}
			]
		}
	]
});