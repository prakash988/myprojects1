/**
 * TocTextBlockPromoteAction Slave Tab view
 *
 * @author ilja.meleskevic
 * @since 10/10/2023
 */
Ext.define('SDBP.view.textBlock.detail.promoteAction.TextBlockPromoteActionSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdbpTocTextBlockPromoteActionBrowseSlaveTab',

	requires: [
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'BC.utils.NumberUtils',
		'EXT.i18n',
		'SDBP.i18n',
		'SDBP.modelGen.admin.planning.monetary.TocTextBlockPromoteActionBrowseViewOTOModel',
		'SDBP.modelGen.planning.monetary.action.TocTextBlockPromoteActionItemOTOModel',
		'SDBP.view.textBlock.detail.promoteAction.TextBlockPromoteActionSubTabController',
		'SDBP.view.textBlock.detail.promoteAction.TextBlockPromoteActionSubTabViewModel'
	],


	viewModel: { type: 'sdbpTextBlockPromoteActionSubTabViewModel' },
	controller: /*  */ 'sdbpTextBlockPromoteActionSubTabController',

	layout: 'fit',

	title: SDBP.i18n.text.view.textBlock.detail.TocTextBlockPromoteActionSlaveTab.TocTextBlockPromoteActionBrowseSlaveTab.TITLE,

	modeHolder: true,

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',

			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
				gridConfig: '{gridConfigCode}',
			},
			exportConfig: {
				permissionFieldName: SDBP.modelGen.admin.planning.monetary.TocTextBlockPromoteActionBrowseViewOTOModel.metadata.tocTextBlockPromoteActionExportListPermissionLevel.name
			},

			columns: function () {
				const metadata = SDBP.modelGen.planning.monetary.action.TocTextBlockPromoteActionItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: SDBP.i18n.text.view.textBlock.detail.TocTextBlockPromoteActionSlaveTab.TocTextBlockPromoteActionBrowseSlaveTab.column.PROMOTEACTIONNAME,
						tooltip: SDBP.i18n.text.view.textBlock.detail.TocTextBlockPromoteActionSlaveTab.TocTextBlockPromoteActionBrowseSlaveTab.column.promoteActionName.TOOLTIP,
						metadata: metadata.promoteActionName,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.view.textBlock.detail.TocTextBlockPromoteActionSlaveTab.TocTextBlockPromoteActionBrowseSlaveTab.column.PROMOTEACTIONCODE,
						tooltip: SDBP.i18n.text.view.textBlock.detail.TocTextBlockPromoteActionSlaveTab.TocTextBlockPromoteActionBrowseSlaveTab.column.promoteActionCode.TOOLTIP,
						metadata: metadata.promoteActionCode,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.view.textBlock.detail.TocTextBlockPromoteActionSlaveTab.TocTextBlockPromoteActionBrowseSlaveTab.column.PROMOTEACTIONVERSIONSTATE,
						tooltip: SDBP.i18n.text.view.textBlock.detail.TocTextBlockPromoteActionSlaveTab.TocTextBlockPromoteActionBrowseSlaveTab.column.promoteActionVersionState.TOOLTIP,
						metadata: metadata.promoteActionVersionState,
						cellTooltip: true
					}), getCol({
						text: SDBP.i18n.text.view.textBlock.detail.TocTextBlockPromoteActionSlaveTab.TocTextBlockPromoteActionBrowseSlaveTab.column.VERSIONNUMBER,
						tooltip: SDBP.i18n.text.view.textBlock.detail.TocTextBlockPromoteActionSlaveTab.TocTextBlockPromoteActionBrowseSlaveTab.column.versionNumber.TOOLTIP,
						metadata: metadata.versionNumber,
						align: 'left',
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.view.textBlock.detail.TocTextBlockPromoteActionSlaveTab.TocTextBlockPromoteActionBrowseSlaveTab.column.YEAR,
						tooltip: SDBP.i18n.text.view.textBlock.detail.TocTextBlockPromoteActionSlaveTab.TocTextBlockPromoteActionBrowseSlaveTab.column.year.TOOLTIP,
						metadata: metadata.year,
						align: 'left',
						renderer: function (value) {
							return BC.utils.NumberUtils.numberFormat(value, BC.utils.NumberUtils.formats.NONE);
						},
						cellTooltip: true
					})
				];
			}
		}
	]
});