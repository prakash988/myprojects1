/**
 * TODO - add description
 *
 * @author jaroslav.rulisek
 * @since 15.10.2021
 */
Ext.define('SDBP.view.planning.PlanningTabSubgrid', {
	extend: 'BC.component.grid.GridPanel',
	alias: 'widget.sdbpPlanningTabSubgrid',

	uses: [
		'BC.utils.ClassicGridUtils',
		'SDBP.modelGen.planning.common.FavouritePlanningSheetItemOTOModel'
	],
	listeners: {
		celldblclick: 'onGridCellDoubleClick'
	},
	cls: 'planning-tab-subgrid',
	margin: '0 0 0 5',

	columns: function () {
		const getCol = BC.utils.ClassicGridUtils.getColumnByType,
			meta = SDBP.modelGen.planning.common.FavouritePlanningSheetItemOTOModel.metadata;

		return [
			getCol({
				metadata: meta.planningSheetFullName,
				flex: 1,
				renderer: 'gridItemRenderer',
			}),
		];
	}
});