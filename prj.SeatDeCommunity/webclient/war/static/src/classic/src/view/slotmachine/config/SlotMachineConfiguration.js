/**
 * Slot machine configuration
 *
 * @author simon.kohout
 * @since 12.09.2017
 */
Ext.define('SDSC.view.slotmachine.config.SlotMachineConfiguration', {
	extend: 'Ext.Container',
	alias: 'widget.sdscSlotMachineConfiguration',

	requires: [
		'BC.view.tab.SlaveTabPanel',
		'Ext.container.Container',
		'Ext.layout.container.VBox',
		'SDSC.i18n',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachineConfigurationViewOTOModel',
		'SDSC.view.slotmachine.config.SlotMachineConfigurationController',
		'SDSC.view.slotmachine.config.periods.SlotMachineConfigPeriodsTab',
		'SDSC.view.slotmachine.config.restriction.SlotMachineRestrictionTab'
	],

	uses: [
		'BC.view.panel.SlaveTab',
		'SDSC.view.slotmachine.config.SlotMachineConfigurationViewModel'
	],

	controller: 'sdscSlotMachineConfigurationController',
	viewModel: { type: 'sdscSlotMachineConfigurationViewModel' },

	listeners: {
		render: 'onRefresh'
	},

	layout: {
		type: 'vbox',
		align: 'stretch'
	},


	items: [
		{
			xtype: 'box',
			margin: '0 0 10 15',
			bind: {
				html: '{configurationName}'
			}
		},
		//header end
		{
			xtype: 'bcSlaveTabPanel',
			reference: 'slaveTabPanel',
			modalTabModification: true,
			flex: 1,
			header: {
				title: {
					hidden: true,
					flex: 0
				}
			},
			// plugins: [{
			// 	ptype: 'bcRefreshManagerPlugin',
			// 	xtypeDependencyMap: true,
			// 	eventDependencyMap: {
			// 		refresh: 'refresh'
			// 		//datachanged: 'refresh'
			// 	}
			// }],
			tabItems: [
				{
					xtype: 'sdscSlotMachineConfigPeriodsTab',
					active: true,
					tabPermissionName: SDSC.modelGen.lottery.slotmachine.config.SlotMachineConfigurationViewOTOModel.metadata.viewSlotMachinePeriodListPermissionLevel.name
				}, {
					xtype: 'sdscSlotMachineRestrictionTab',
					tabPermissionName: SDSC.modelGen.lottery.slotmachine.config.SlotMachineConfigurationViewOTOModel.metadata.viewSlotMachineRestrictionListPermissionLevel.name
				}
			],
			bind: {
				// defaultActiveTabPermissionName: '{defaultActiveTabPermissionName}',
				tabPermissions: '{slotMachineConfigData}'
			}
		}
	]
});
