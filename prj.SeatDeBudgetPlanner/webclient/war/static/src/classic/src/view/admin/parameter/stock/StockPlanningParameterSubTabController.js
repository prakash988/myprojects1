/**
 * Stock Planning Parameter Sub Tab Controller
 *
 * @author Vivek.gn
 * @since 19-05-2021
 */
Ext.define('SDBP.view.admin.parameter.stock.StockPlanningParameterSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpStockPlanningParameterSubTabController',

	uses: [
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'SDBP.modelGen.admin.planning.StockPlanningParameterBrowseViewOTOModel'
	],

	/**
	 *
	 * @method getView
	 * @return {SDBP.view.admin.parameter.stock.StockPlanningParameterSubTab}
	 */

	onRefresh: function () {
		this.getViewModel().getStore('gridStore').reload();
	},

	onOpenNew: function () {
		const dialog = this.getView().getStockPlanningDetailDialog();
		dialog.initDialog(BC.utils.BehaviorUtils.modes.create);
	},

	onOpenDetail: function () {
		/** @type {SDBP.view.admin.parameter.stock.detail.StockPlanningDetailDialog} */
		const dialog = this.getView().getStockPlanningDetailDialog(),
			selectedRecord = this.getViewModel().get('selectedRecord');

		if (selectedRecord) {
			dialog.initDialog(BC.utils.BehaviorUtils.modes.view, BC.utils.RecordUtils.idOf(selectedRecord));
		}
	},


	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		const vm = this.getViewModel(),
			/** @type {SDBP.admin.planning.StockPlanningParameterBrowseViewOTO} */
			d = data.data;

		vm.set(SDBP.modelGen.admin.planning.StockPlanningParameterBrowseViewOTOModel.metadata.stockPlanningParameterCreationPermissionLevel.name, d.stockPlanningParameterCreationPermissionLevel);
		vm.set(SDBP.modelGen.admin.planning.StockPlanningParameterBrowseViewOTOModel.metadata.stockPlanningParameterListExportPermissionLevel.name, d.stockPlanningParameterListExportPermissionLevel);
	}

});