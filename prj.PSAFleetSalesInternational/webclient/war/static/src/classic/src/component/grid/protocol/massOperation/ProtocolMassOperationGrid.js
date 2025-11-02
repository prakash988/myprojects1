/**
 * Protocol Mass Update grid
 *
 * @author ilja.meleskevic
 * @since 18/04/2024
 */
Ext.define('PSAFS.component.grid.protocol.massOperation.ProtocolMassOperationGrid', {
	extend: 'BC.component.grid.BrowseGridPanel',
	alias: 'widget.psafsProtocolMassOperationGrid',

	requires: [
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'PSAFS.component.Button',
		'PSAFS.component.grid.ColumnFactory',
		'PSAFS.component.grid.plugin.GridToolboxPlugin',
		'PSAFS.component.grid.protocol.massOperation.ProtocolMassOperationGridController',
		'PSAFS.component.grid.protocol.massOperation.ProtocolMassOperationGridViewModel',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationItemOTOModel'
	],

	viewModel: { type: 'psafsProtocolMassOperationGridViewModel' },
	controller: /*  */ 'psafsProtocolMassOperationGridController',

	gridConfig: 'later',
	bind: {
		store: '{gridStore}',
		selection: '{selectedRecord}',
		gridConfig: '{gridConfig}'
	},
	flex: 1,
	listeners: {
		itemdblclick: 'onItemDetail',
		render: 'onGridRender'
	},

	exportConfig: {
		permissionFieldName: PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationBrowseViewOTOModel.metadata.protocolMassOperationListExportPermissionLevel.name
	},

	pagingConfig: {
		buttons: [
			PSAFS.component.Button.createButtonDetail({
				handler: 'onItemDetail',
				bind: {
					disabled: '{!selectedRecord}'
				}
			})
		],
		prependButtons: true,
	},

	columns: function () {
		const metaData = PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationItemOTOModel.metadata,
			getCol = BC.utils.ClassicGridUtils.getColumnByType;

		return [
			PSAFS.component.grid.ColumnFactory.marketFilterColumn(metaData.marketName, 'massOperation/readAvailableFilterMarketNameList.json'),
			PSAFS.component.grid.ColumnFactory.brandFilterColumn(metaData.mandants, 'massOperation/readAvailableFilterMandantList.json'),
			getCol({
				text: PSAFS.i18n.text.component.grid.protocol.massOperation.ProtocolMassOperationGrid.column.operationGroupType.TEXT,
				tooltip: PSAFS.i18n.text.component.grid.protocol.massOperation.ProtocolMassOperationGrid.column.operationGroupType.TOOLTIP,
				cellTooltip: true,
				metadata: metaData.operationGroupType,
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.protocol.massOperation.ProtocolMassOperationGrid.column.operationType.TEXT,
				tooltip: PSAFS.i18n.text.component.grid.protocol.massOperation.ProtocolMassOperationGrid.column.operationType.TOOLTIP,
				cellTooltip: true,
				metadata: metaData.operationType,
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.protocol.massOperation.ProtocolMassOperationGrid.column.promoCodes.TEXT,
				tooltip: PSAFS.i18n.text.component.grid.protocol.massOperation.ProtocolMassOperationGrid.column.promoCodes.TOOLTIP,
				cellTooltip: true,
				metadata: metaData.promoCodes,
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.protocol.massOperation.ProtocolMassOperationGrid.column.protocolBaseConditionName.TEXT,
				tooltip: PSAFS.i18n.text.component.grid.protocol.massOperation.ProtocolMassOperationGrid.column.protocolBaseConditionName.TOOLTIP,
				cellTooltip: true,
				metadata: metaData.protocolBaseConditionName,
				renderer: 'baseConditionNameRenderer'
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.protocol.massOperation.ProtocolMassOperationGrid.column.operationName.TEXT,
				tooltip: PSAFS.i18n.text.component.grid.protocol.massOperation.ProtocolMassOperationGrid.column.operationName.TOOLTIP,
				cellTooltip: true,
				metadata: metaData.operationName,
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.protocol.massOperation.ProtocolMassOperationGrid.column.operationState.TEXT,
				tooltip: PSAFS.i18n.text.component.grid.protocol.massOperation.ProtocolMassOperationGrid.column.operationState.TOOLTIP,
				cellTooltip: true,
				metadata: metaData.operationState,
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.protocol.massOperation.ProtocolMassOperationGrid.column.protocolCount.TEXT,
				tooltip: PSAFS.i18n.text.component.grid.protocol.massOperation.ProtocolMassOperationGrid.column.protocolCount.TOOLTIP,
				cellTooltip: true,
				metadata: metaData.protocolCount,
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.protocol.massOperation.ProtocolMassOperationGrid.column.protocolWithErrorsCount.TEXT,
				tooltip: PSAFS.i18n.text.component.grid.protocol.massOperation.ProtocolMassOperationGrid.column.protocolWithErrorsCount.TOOLTIP,
				cellTooltip: true,
				metadata: metaData.protocolWithErrorsCount,
				renderer: 'protocolWithErrorsRenderer'
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.protocol.massOperation.ProtocolMassOperationGrid.column.protocolWithExecutionErrorCount.TEXT,
				tooltip: PSAFS.i18n.text.component.grid.protocol.massOperation.ProtocolMassOperationGrid.column.protocolWithExecutionErrorCount.TEXT1,
				cellTooltip: true,
				metadata: metaData.protocolWithExecutionErrorCount,
				renderer: 'protocolWithErrorsRenderer'
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.protocol.massOperation.ProtocolMassOperationGrid.column.protocolWithWarningsCount.TEXT,
				tooltip: PSAFS.i18n.text.component.grid.protocol.massOperation.ProtocolMassOperationGrid.column.protocolWithWarningsCount.TOOLTIP,
				cellTooltip: true,
				metadata: metaData.protocolWithWarningsCount,
				renderer: 'protocolWithWarningsRenderer'
			}),
			PSAFS.component.grid.ColumnFactory.createdDateColumn(metaData.createdAt),
			PSAFS.component.grid.ColumnFactory.createdByUserColumn(metaData.createdByUserName),
			PSAFS.component.grid.ColumnFactory.changedDateColumn(metaData.changedAt),
			PSAFS.component.grid.ColumnFactory.changedByUserColumn(metaData.changedByUserName),
			getCol({
				text: PSAFS.i18n.text.component.grid.protocol.massOperation.ProtocolMassOperationGrid.column.executedAt.TEXT,
				tooltip: PSAFS.i18n.text.component.grid.protocol.massOperation.ProtocolMassOperationGrid.column.executedAt.TOOLTIP,
				cellTooltip: true,
				metadata: metaData.executedAt,
				renderer: 'executedAtRenderer'
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.protocol.massOperation.ProtocolMassOperationGrid.column.executedByUserName.TEXT,
				tooltip: PSAFS.i18n.text.component.grid.protocol.massOperation.ProtocolMassOperationGrid.column.executedByUserName.TOOLTIP,
				cellTooltip: true,
				metadata: metaData.executedByUserName,
				renderer: 'executedByRenderer'
			}),
		]
	}  //columns end
});