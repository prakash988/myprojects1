/**
 *SlotMachine Prize Category Detail SubTab view
 *
 * @author Divya Sharma
 * @since 13-10-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.prize.SlotMachinePrizeCategoryDetailSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdscSlotMachinePrizeCategoryDetailSubTab',

	requires: [
		'BC.component.form.DisplayField',
		'BC.plugin.RefreshManagerPlugin',
		'BC.view.panel.SlaveTab',
		'BC.view.tab.SlaveTabPanel',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'SDSC.i18n',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryDetailOTOModel',
		'SDSC.view.slotmachine.config.periods.prize.SlotMachinePrizeCategoryDetailSubTabController',
		'SDSC.view.slotmachine.config.periods.prize.SlotMachinePrizeCategoryDetailSubTabViewModel',
		'SDSC.view.slotmachine.config.periods.prize.baseData.SlotMachinePrizeCategoryBaseDataSubTab',
		'SDSC.view.slotmachine.config.periods.prize.monetaryData.SlotMachinePrizeCategoryMonetaryDataSubTab',
		'SDSC.view.slotmachine.config.periods.prize.parameter.SlotMachinePrizeParameterBrowseSubTab',
		'SDSC.view.slotmachine.config.periods.prize.settings.SlotMachinePrizeCategorySettingsSubTab'
	],

	controller: 'sdscSlotMachinePrizeCategoryDetailSubTabController',
	viewModel: { type: 'sdscSlotMachinePrizeCategoryDetailSubTabViewModel' },
	scrollable: true,
	reference: 'prizeCategoryDetail',
	layout: {
		type: 'vbox',
		align: 'stretch'
	},
	modeHolder: true,
	bind: {
		mode: '{prizeCategoryDetailMode}'
	},
	listeners: {
		render: 'onRefresh'
	},
	items: [
		{
			xtype: 'container',
			padding: '5 5 0 5',
			layout: 'hbox',
			defaults: {
				margin: '5 5'
			},
			disabled: true,
			bind: {
				disabled: '{disabledPrizeCategoryDetailHeader}'
			},
			items: [
				{
					xtype: 'button',
					text: SDSC.i18n.text.KEY130,
					iconCls: 'fa fa-trash',
					handler: 'onDelete',
					margin: '5 5 5 12',
					bind: {
						behavior: '{deleteButtonBehavior}'
					}
				},
				{
					xtype: 'button',
					text: SDSC.i18n.text.KEY113,
					iconCls: 'fa fa-list',
					handler: 'onListClick'
				},
				{
					xtype: 'bcDisplayField',
					fieldLabel: SDSC.i18n.text.title,
					labelWidth: 35,
					bind: '{prizeCategoryDetailData.' + SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryDetailOTOModel.metadata.prizeCategoryName.name + '}'
				}
			]
		}, // header end
		{
			xtype: 'bcSlaveTabPanel',
			modalTabModification: true,
			reference: 'prizeCategoryDetailSlaveTab',
			activeTab: 0,
			flex: 1,
			height: 400,
			header: {
				title: {
					hidden: true,
					flex: 0
				}
			},
			listeners: {
				activetabmodechange: 'onSlaveTabModeChange'
			},
			plugins: [{
				ptype: 'bcRefreshManagerPlugin',
				xtypeDependencyMap: true,
				eventDependencyMap: {
					refresh: 'refresh',
					datachanged: 'refresh'
				}
			}],
			tabItems: [
				{
					xtype: 'sdscSlotMachinePrizeCategoryBaseDataSubTab',
					active: true,
					tabPermissionName: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryDetailOTOModel.metadata.viewSlotMachinePrizeCategoryBaseDataPermissionLevel.name
				},
				{
					xtype: 'sdscSlotMachinePrizeCategoryMonetaryDataSubTab',
					active: true,
					tabPermissionName: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryDetailOTOModel.metadata.viewSlotMachinePrizeCategoryMonetaryDataPermissionLevel.name
				},
				{
					xtype: 'sdscSlotMachinePrizeCategorySettingsSubTab',
					tabPermissionName: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryDetailOTOModel.metadata.viewSlotMachinePrizeCategorySettingsDataPermissionLevel.name
				},
				{
					xtype: 'sdscSlotMachinePrizeParameterBrowseSubTab',
					tabPermissionName: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryDetailOTOModel.metadata.viewSlotMachinePrizeParameterListPermissionLevel.name
				}
			],
			bind: {
				tabPermissions: '{prizeCategoryDetailData}'
			}
		}
	]
});
