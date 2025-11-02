/**
 * PromoteActionDetail Tab
 *
 * @author vivek.gn
 * @since 7/31/2019
 */
Ext.define('SDBP.view.planning.monetary.PromoteActionDetailTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.sdbpPromoteActionDetailTab',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.grid.GridPanel',
		'BC.plugin.RefreshManagerPlugin',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'BC.utils.CommonUtils',
		'BC.utils.LinkUtils',
		'BC.utils.NumberUtils',
		'BC.view.tab.SlaveTabPanel',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'SDBP.EnumMetadata',
		'SDBP.i18n',
		'SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel',
		'SDBP.modelGen.planning.monetary.action.PromoteActionVersionInfoItemOTOModel',
		'SDBP.view.planning.monetary.PromoteActionDetailTabController',
		'SDBP.view.planning.monetary.PromoteActionDetailTabViewModel',
		'SDBP.view.planning.monetary.baseData.PromoteActionBaseDataSubTab',
		'SDBP.view.planning.monetary.document.PromoteActionDocumentBrowseSlaveTab',
		'SDBP.view.planning.monetary.externalData.ExternalBankActionBrowseSlaveTab',
		'SDBP.view.planning.monetary.externalData.ExternalIncentiveActionBrowseSlaveTab',
		'SDBP.view.planning.monetary.plan.PromoteActionPlanDataSubTab',
		'SDBP.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab',
		'SDBP.view.planning.monetary.statisticsData.PromoteActionStatisticsDataSubTab'
	],

	viewModel: { type: 'sdbpPromoteActionDetailTabViewModel' },
	controller: 'sdbpPromoteActionDetailTabController',

	bbar: [
		'->',
		BC.component.Button.createButtonDelete({
			handler: 'onDelete',
			hidden: true,
			bind: {
				modeBehavior: '{mbBtnDelete}'
			}
		}),
		BC.component.Button.createButtonSave({
			handler: 'onNewSave',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForCreateOnly
		}),
		BC.component.Button.createButtonCancel({
			handler: 'onCreateCancel',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForCreateOnly
		})

	],

	modeHolder: true,
	bind: {
		mode: '{tabMode}',
		title: '{tabTitle}'
	},
	listeners: {
		render: 'onRender'
	},
	layout: {
		type: 'vbox',
		align: 'stretch'
	},
	items: [
		{
			xtype: 'container',
			autoScroll: true,
			padding: 10,
			margin: '5 0 0 5',
			layout: {
				type: 'hbox'
			},
			items: [
				{
					xtype: 'container',
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					width: 460,
					defaults: {
						xtype: 'bcDisplayField',
						labelWidth: 160
					},
					items: [
						{
							fieldLabel: SDBP.i18n.text.NAME,
							bind: '{promoteActionRecord.' + SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel.metadata.promoteActionName.name + '}'
						},
						{
							fieldLabel: SDBP.i18n.text.AKTIONSCODE,
							bind: '{promoteActionRecord.' + SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel.metadata.promoteActionCode.name + '}'
						},
						{
							fieldLabel: SDBP.i18n.text.TYP_FORDERUNG,
							bind: {
								value: '{promoteActionRecord.' + SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel.metadata.promoteActionTypeGroupName.name + '}',
								tooltip: '{promoteActionRecord.' + SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel.metadata.promoteActionTypeGroupName.name + '}'
							}
						},
						{
							fieldLabel: SDBP.i18n.text.DETAILTYP_FORDERUNG,
							bind: '{promoteActionRecord.' + SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel.metadata.promoteActionTypeName.name + '}'
						},
						{
							fieldLabel: SDBP.i18n.text.PLANUNGSJAHR,
							bind: '{promoteActionRecord.' + SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel.metadata.planningYear.name + '}'
						}
					]
				},
				{
					xtype: 'container',
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					width: 300,
					margin: '0 0 0 10',
					defaults: {
						xtype: 'bcDisplayField',
						labelWidth: 90
					},
					items: [
						{
							fieldLabel: SDBP.i18n.text.VOLUMENBASIS,
							bind: '{promoteActionRecord.' + SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel.metadata.dataSourceType.name + '}',
							renderer: BC.utils.CommonUtils.keyValueItemRenderer()
						},
						{
							fieldLabel: SDBP.i18n.text.VERKAUFSART,
							bind: '{promoteActionRecord.' + SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel.metadata.salesType.name + '.text}'
						}
					]
				},
				{
					xtype: 'tbfill'
				},
				{
					xtype: 'bcGridPanel',
					height: 110,
					width: 1060,
					border: true,
					sortableColumns: false,
					enableColumnHide: false,
					listeners: {
						itemdblclick: 'onVersionInfoGridDblClick'
					},
					bind: {
						store: '{promoteActionDetailHeaderGridStore}',
						selection: '{selectedRecord}'
					},
					viewConfig: {
						overflowX: 'hidden',
						getRowClass: function (record) {
							if (record.get('selected') === true) {
								return 'green-grid-row'
							}
						}
					},
					columns: function () {
						var metadata = SDBP.modelGen.planning.monetary.action.PromoteActionVersionInfoItemOTOModel.metadata,
							getCol = BC.utils.ClassicGridUtils.getColumnByType;

						return [
							getCol({
								metadata: metadata.versionNumber,
								text: SDBP.i18n.text.VERSION,
								tooltip: SDBP.i18n.text.VERSION,
								width: 70
							}),
							getCol({
								metadata: metadata.promoteActionVersionState,
								text: SDBP.i18n.text.STATUS,
								tooltip: SDBP.i18n.text.STATUS,
								cellTooltip: true,
								width: 130
							}),
							getCol({
								metadata: metadata.changedByUserName,
								text: SDBP.i18n.text.DURCH,
								tooltip: SDBP.i18n.text.DURCH,
								cellTooltip: true,
								width: 150
							}),
							getCol({
								metadata: metadata.changeAt,
								text: SDBP.i18n.text.DATUM,
								tooltip: SDBP.i18n.text.DATUM,
								width: 90
							}),
							getCol({
								metadata: metadata.publishedSince,
								text: SDBP.i18n.text.PUBLIZIERT_VON,
								tooltip: SDBP.i18n.text.PUBLIZIERT_VON,
								width: 110
							}),
							getCol({
								metadata: metadata.publishedUntil,
								text: SDBP.i18n.text.PUBLIZIERT_BIS,
								tooltip: SDBP.i18n.text.PUBLIZIERT_BIS,
								width: 110
							}),
							getCol({
								metadata: metadata.plannedBudget,
								text: SDBP.i18n.text.PLANUNG_EURO,
								tooltip: SDBP.i18n.text.PLANUNG_EURO,
								format: BC.utils.NumberUtils.formats.DECIMAL_EURO,
								width: 110
							}),
							getCol({
								metadata: metadata.plannedVolumeValue,
								text: SDBP.i18n.text.PLANUNG_STK_,
								tooltip: SDBP.i18n.text.PLANUNG_STK_,
								width: 110
							}),
							getCol({
								metadata: metadata.plannedBudgetPerCar,
								text: SDBP.i18n.text.PLANUNG_OE,
								tooltip: SDBP.i18n.text.PLANUNG_OE,
								width: 110
							})
						]
					}
				}]
		},
		//header end
		{
			xtype: 'bcSlaveTabPanel',
			reference: 'slaveTabPanel',
			modalTabModification: true,
			flex: 1,
			height: 300,
			plugins: [{
				ptype: 'bcRefreshManagerPlugin',
				xtypeDependencyMap: true,
				eventDependencyMap: {
					datachanged: 'refresh'
				}
			}],
			listeners: {
				activetabmodechange: 'onSlaveTabModeChanged'
			},
			tabItems: [
				{
					xtype: 'sdbpPromoteActionBaseDataSubTab',
					tabPermissionName: SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel.metadata.viewPromoteActionDataPermissionLevel.name,
					active: true,
					listeners: {
						render: 'onBaseDataRender',
						datachanged: 'onSlaveTabDataChanged',
						reloadVersionGrid: 'reloadVersionGrid',
						reloadDetailData: 'onRefresh'
					}
				},
				{
					xtype: 'sdbpPromoteActionPlanDataSubTab',
					tabPermissionName: SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel.metadata.viewPromoteActionPlanDataPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'sdbpExternalBankActionBrowseSlaveTab',
					tabPermissionName: SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel.metadata.viewExternalBankActionListPermissionLevel.name
				},
				{
					xtype: 'sdbpPromoteActionTocDataSlaveTab',
					tabPermissionName: SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel.metadata.viewPromoteActionPlanTocDataPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'sdbpExternalIncentiveActionBrowseSlaveTab',
					tabPermissionName: SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel.metadata.viewExternalIncentiveActionListPermissionLevel.name
				},
				{
					xtype: 'sdbpPromoteActionStatisticsDataSubTab',
					tabPermissionName: SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel.metadata.viewPromoteActionStatisticsDataPermissionLevel.name
				},
				{
					xtype: 'sdbpPromoteActionDocumentBrowseSlaveTab',
					tabPermissionName: SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel.metadata.viewPromoteActionDocumentListPermissionLevel.name
				}
			],
			bind: {
				tabPermissions: '{promoteActionRecord}'
			}
		}
	]
}, function (Class) {
	BC.utils.LinkUtils.registerNamedLink(SDBP.EnumMetadata.system.ModuleType.constants.PROMOTE_ACTION_DETAIL.name, function (promoteActionId) {
		SDBP.MainTabPanel.openTab({
			xtype: Class.xtype,
			viewModel: {
				data: {
					promoteActionId: promoteActionId
				}
			}
		})
	})
});
