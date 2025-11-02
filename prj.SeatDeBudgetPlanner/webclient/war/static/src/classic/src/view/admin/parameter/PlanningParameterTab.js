/**
 * Planning Parameter Tab
 *
 * @author petr.darbujan
 * @since 17.05.2021
 */
Ext.define('SDBP.view.admin.parameter.PlanningParameterTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.sdbpPlanningParameterTab',

	requires: [
		'BC.component.DialogWindow',
		'BC.view.tab.SlaveTabPanel',
		'Ext.button.Button',
		'Ext.toolbar.Fill',
		'SDBP.i18n',
		'SDBP.modelGen.admin.planning.PlanningParameterManagementOTOModel',
		'SDBP.view.admin.parameter.PlanningParameterTabController',
		'SDBP.view.admin.parameter.PlanningParameterTabViewModel'
	],

	uses: [
		'SDBP.view.admin.parameter.correction.CorrectionPlanningParameterSubTab',
		'SDBP.view.admin.parameter.stock.StockPlanningParameterSubTab',
		'SDBP.view.admin.parameter.transport.TransportPlanningParameterSubTab'
	],


	viewModel: { type: 'sdbpPlanningParameterTabViewModel' },
	controller: /*  */ 'sdbpPlanningParameterTabController',

	title: SDBP.i18n.text.PARAMETER_VOLUMENPLANUNG,

	listeners: {
		render: 'onRender'
	},

	layout: 'fit',

	lazyItems: [
		{
			xtype: 'bcDialogWindow',
			lazyConfigName: 'planningParameterStatisticsDialog',
			title: SDBP.i18n.text.PARAMETER_VOLUMENPLANUNG,
			modal: true,
			buttons: [
				'->',
				BC.component.Button.createButtonClose({
					handler: function () {
						this.up('bcDialogWindow').hide();
					}
				})
			],
			items: [
				{
					xtype: 'box',
					margin: '10 10 10 10',
					bind: {
						html: '{transportPlanningParameterStatisticsText}'
					}
				},
				{
					xtype: 'box',
					margin: '10 10 10 10',
					bind: {
						html: '{stockPlanningParameterStatisticsText}'
					}
				},
			]
		},
	],

	bbar: [
		'->',
		{
			xtype: 'button',
			text: SDBP.i18n.text.view.admin.parameter.PlanningParameterTab.SHOWSTATISTICS,
			iconCls: 'btn-icon-check-circle',
			handler: 'onShowPlanningParameterStatistics',
			bind: {
				permissionLevel: '{viewPlanningParametersStatistics}'
			}
		}
	],

	items: [
		{
			xtype: 'bcSlaveTabPanel',
			bind: {
				tabPermissions: '{tabData}',
			},
			tabItems: [
				{
					xtype: 'sdbpTransportPlanningParameterSubTab',
					tabPermissionName: SDBP.modelGen.admin.planning.PlanningParameterManagementOTOModel.metadata.viewTransportPlanningParameterListPermissionLevel.name
				},
				{
					xtype: 'sdbpStockPlanningParameterSubTab',
					tabPermissionName: SDBP.modelGen.admin.planning.PlanningParameterManagementOTOModel.metadata.viewStockPlanningParameterListPermissionLevel.name,
					title: SDBP.i18n.text.STANDZEIT_HLB
				},
				{
					xtype: 'sdbpCorrectionPlanningParameterSubTab',
					tabPermissionName: SDBP.modelGen.admin.planning.PlanningParameterManagementOTOModel.metadata.viewCorrectionPlanningParameterListPermissionLevel.name
				},
			]

		}
	]
});
