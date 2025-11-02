/**
 * Slot Machine Config Periods Detail
 *
 * @author Divya Sharma
 * @since 21-09-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.SlotMachineConfigPeriodsDetail', {
	extend: 'Ext.Container',
	alias: 'widget.sdscSlotMachineConfigPeriodsDetail',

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
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodDetailOTOModel',
		'SDSC.view.slotmachine.config.periods.SlotMachineConfigPeriodsDetailController',
		'SDSC.view.slotmachine.config.periods.SlotMachineConfigPeriodsDetailViewModel',
		'SDSC.view.slotmachine.config.periods.baseData.SlotMachinePeriodBaseDataSubTab',
		'SDSC.view.slotmachine.config.periods.info.SlotMachineInfoSubTab',
		'SDSC.view.slotmachine.config.periods.layout.SlotMachineLayoutSubTab',
		'SDSC.view.slotmachine.config.periods.overview.SlotMachinePeriodOverviewSubTab',
		'SDSC.view.slotmachine.config.periods.preview.SlotMachinePeriodPreviewSubTab',
		'SDSC.view.slotmachine.config.periods.prize.SlotMachinePrizeCategoryBrowseSubTab',
		'SDSC.view.slotmachine.config.periods.prizeOverview.SlotMachinePrizeOverviewSubTab',
		'SDSC.view.slotmachine.config.periods.rules.SlotMachinePeriodRulesSubTab'
	],

	controller: /* */  'sdscSlotMachineConfigPeriodsDetailController',
	viewModel: { type: 'sdscSlotMachineConfigPeriodsDetailViewModel' },

	layout: {
		type: 'vbox',
		align: 'stretch'
	},
	modeHolder: true,
	reference: 'configPeriodDetail',
	bind: {
		mode: '{periodDetailMode}'
	},
	listeners: {
		render: 'onRefresh'
	},
	items: [
		{
			xtype: 'container',
			disabled: true,
			bind: {
				disabled: '{disabledDetailHeader}'
			},
			padding: '5 5 0 5',
			layout: 'hbox',
			defaults: {
				margin: '5 5'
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
					fieldLabel: SDSC.i18n.text.KEY199,
					labelWidth: 90,
					bind: '{periodDetailData.' + SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodDetailOTOModel.metadata.periodName.name + '}'
				},
				{
					xtype: 'box',
					flex: 1
				},
				{
					xtype: 'bcDisplayField',
					fieldLabel: SDSC.i18n.text.KEY164,//Slotmachine mode
					labelWidth: 120,
					bind: '{periodDetailData.' + SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodDetailOTOModel.metadata.slotMachineMode.name + '}',
					renderer: function (value) {
						return Ext.isObject(value) ? value.text : value;
					}
				},
				{
					xtype: 'bcDisplayField',
					fieldLabel: SDSC.i18n.text.KEY127,
					labelWidth: 40,
					bind: '{periodDetailData.' + SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodDetailOTOModel.metadata.state.name + '}',
					renderer: function (val) {
						return Ext.isObject(val) ? val.text : null;
					}
				},
				{
					xtype: 'button',
					text: SDSC.i18n.text.KEY117,
					disabled: false,
					margin: '5 10 5 5',
					bind: {
						behavior: '{periodPublicationBehavior}'
					},
					handler: 'onPeriodPublication'
				},
				{
					xtype: 'button',
					text: SDSC.i18n.text.KEY128,
					disabled: false,
					margin: '5 10 5 5',
					bind: {
						behavior: '{periodWithdrawalBehavior}'
					},
					handler: 'onPeriodWithdrawal'
				},
				{
					xtype: 'button',
					text: SDSC.i18n.text.KEY138,
					disabled: false,
					margin: '5 10 5 5',
					bind: {
						behavior: '{periodValidationBehavior}'
					},
					handler: 'onPeriodValidation'
				},
				{
					xtype: 'button',
					text: SDSC.i18n.text.KEY114,
					hidden: true,
					margin: '5 10 5 5',
					bind: {
						hidden: '{!extraSecurityActionVisible}'
					},
					menu: {
						plain: true,
						items: [
							{
								text: SDSC.i18n.text.KEY122,
								hidden: true,
								bind: {
									behavior: '{drawOverviewReportBehavior}'
								},
								handler: 'onDrawReportGeneration'
							}, {
								text: SDSC.i18n.text.KEY140,
								hidden: true,
								bind: {
									behavior: '{prizeOverviewReportBehavior}'
								},
								handler: 'onPrizesOverviewReportGeneration'
							}, {
								text: SDSC.i18n.text.KEY112,
								hidden: true,
								bind: {
									behavior: '{dailyOverviewReportBehavior}'
								},
								handler: 'onDailyOverviewReportGeneration'
							}, {
								text: SDSC.i18n.text.KEY220,
								hidden: true,
								bind: {
									behavior: '{salesmanReportBehavior}'
								},
								handler: 'onSalesmanReportGeneration'
							}, {
								text: SDSC.i18n.text.KEY123,
								hidden: true,
								bind: {
									behavior: '{newPrizesDistributionBehavior}'
								},
								handler: 'onAllPrizesRedistribution'
							}, {
								text: SDSC.i18n.text.KEY121,
								hidden: true,
								bind: {
									behavior: '{allPrizesRedistributionBehavior}'
								},
								handler: 'onNewPrizesDistribution'
							}
						]
					}
				}
			]
		}, //header end

		{
			xtype: 'bcSlaveTabPanel',
			modalTabModification: true,
			defaultActiveTabPermissionName: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodDetailOTOModel.metadata.viewSlotMachinePeriodBaseDataPermissionLevel.name,
			listeners: {
				activetabmodechange: 'onSlaveTabModeChange'
			},
			flex: 1,
			height: 400,
			header: {
				title: {
					hidden: true,
					flex: 0
				}
			},
			plugins: [
				{
					ptype: 'bcRefreshManagerPlugin',
					xtypeDependencyMap: true,
					eventDependencyMap: {
						refresh: 'refresh',
						datachanged: 'refresh'
					}
				}
			],
			tabItems: [
				{
					xtype: 'sdscConfigPeriodsDetailBaseDataSubTab',
					tabPermissionName: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodDetailOTOModel.metadata.viewSlotMachinePeriodBaseDataPermissionLevel.name
				},
				{
					xtype: 'sdscSlotMachineInfoSubTab',
					tabPermissionName: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodDetailOTOModel.metadata.viewSlotMachineInfoLayoutDefinitionDataPermissionLevel.name
				},
				{
					xtype: 'sdscSlotMachineSubTab',
					tabPermissionName: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodDetailOTOModel.metadata.viewSlotMachinePanelLayoutDefinitionDataPermissionLevel.name
				},
				{
					xtype: 'sdscSlotMachinePeriodOverviewSubTab',
					tabPermissionName: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodDetailOTOModel.metadata.viewSlotMachineOverviewDefinitionDataPermissionLevel.name
				},
				{
					xtype: 'sdscSlotMachinePrizeOverviewSubTab',
					tabPermissionName: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodDetailOTOModel.metadata.viewSlotMachinePrizeOverviewDefinitionDataPermissionLevel.name
				},
				{
					xtype: 'sdscSlotMachinePrizeCategoryBrowseSubTab',
					tabPermissionName: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodDetailOTOModel.metadata.viewSlotMachinePrizeCategoryListPermissionLevel.name
				},
				{
					xtype: 'sdscSlotMachinePeriodRulesSubTab',
					tabPermissionName: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodDetailOTOModel.metadata.viewSlotMachineRulesDefinitionDataPermissionLevel.name
				},
				{
					xtype: 'sdscSlotMachinePeriodPreviewSubTab',
					tabPermissionName: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodDetailOTOModel.metadata.viewSlotMachinePreviewPermissionLevel.name
				}
			],
			bind: {
				tabPermissions: '{periodDetailData}'
			}
		}
	]
});
