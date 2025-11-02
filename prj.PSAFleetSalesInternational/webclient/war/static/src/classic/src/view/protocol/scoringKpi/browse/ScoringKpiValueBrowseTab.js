/**
 * Scoring Group Browse Tab
 *
 * @author petr.dařbujan
 * @since 07.09.2023
 */
Ext.define('PSAFS.view.protocol.scoringKpi.browse.ScoringKpiValueBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsScoringKpiValueBrowseTab',

	requires: [
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Separator',
		'PSAFS.component.grid.ColumnFactory',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.scoring.ScoringKpiValueItemOTOModel',
		'PSAFS.modelGen.protocol.scoring.kpi.ScoringKpiValueBrowseViewOTOModel',
		'PSAFS.view.protocol.scoringKpi.browse.ScoringKpiValueBrowseTabController',
		'PSAFS.view.protocol.scoringKpi.browse.ScoringKpiValueBrowseTabViewModel'
	],

	viewModel: { type: 'psafsScoringKpiValueBrowseTabViewModel' },
	controller: /*  */ 'psafsScoringKpiValueBrowseTabController',

	title: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringKpiValueBrowseTab.TITLE,

	layout: {
		type: 'vbox',
		align: 'stretch'
	},
	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
				gridConfig: '{gridConfig}',
			},
			flex: 1,
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.protocol.scoring.kpi.ScoringKpiValueBrowseViewOTOModel.metadata.kpiValueListExportPermissionLevel.name
			},
			pagingConfig: {
				buttons: [
					BC.component.Button.createButtonDetail({
						handler: 'onScoringKpiValueDetail',
						disabled: true,
						modeBehavior: undefined,
						bind: {
							disabled: '{!selectedRecord}'
						}
					}),
					BC.component.Button.createButtonNew({
						handler: 'onScoringKpiValueCreate',
						text: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringKpiValueBrowseTab.buttonNew.TEXT,
						bind: {
							permissionLevel: '{kpiValueCreationPermissionLevel}'
						}
					}),
					'-'
				],
				prependButtons: true
			},
			listeners: {
				itemdblclick: 'onScoringKpiValueDetail'
			},
			border: true,

			sortableColumns: false,

			columns: function () {
				const m = PSAFS.modelGen.protocol.scoring.ScoringKpiValueItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					PSAFS.component.grid.ColumnFactory.marketFilterColumn(m.marketName, 'scoringGroup/readAvailableFilterMarketNameList.json'),

					getCol({
						text: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringKpiValueBrowseTab.column.scoringKpiType.TEXT,
						tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringKpiValueBrowseTab.column.scoringKpiType.TOOLTIP,
						metadata: m.scoringKpiType,
						cellTooltip: true,
					}),
					{
						text: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringKpiValueBrowseTab.column.scoringRule.TEXT,
						height: 80,
						style: { 'text-align': 'center' },
						columns: [
							getCol({
								text: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringKpiValueBrowseTab.column.volumeFrom.TEXT,
								tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringKpiValueBrowseTab.column.volumeFrom.TOOLTIP,
								metadata: m.volumeFrom,
								style: { 'text-align': 'center' },
								align: 'center',
								cellTooltip: true,
							}),
							getCol({
								text: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringKpiValueBrowseTab.column.volumeTo.TEXT,
								tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringKpiValueBrowseTab.column.volumeTo.TOOLTIP,
								metadata: m.volumeTo,
								style: { 'text-align': 'center' },
								align: 'center',
								cellTooltip: true,
							}),
						]
					},

					getCol({
						text: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringGroupBrowseTab.column.points.TEXT,
						tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringGroupBrowseTab.column.points.TOOLTIP,
						metadata: m.points,
						style: { 'text-align': 'center' },
						align: 'center',
						cellTooltip: true,
					})
				]
			}
		}
	]
});