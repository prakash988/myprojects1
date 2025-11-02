/**
 * CorrectionPlanningParameter BrowseTab Controller
 *
 * @author rulda
 * @date 9/2/2021
 */
Ext.define('SDBP.view.admin.parameter.correction.CorrectionPlanningParameterSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpCorrectionPlanningParameterSubTabController',

	uses: [
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'SDBP.modelGen.admin.planning.CorrectionPlanningParameterBrowseViewOTOModel'
	],

	onRefresh: function () {
		this.getViewModel().getStore('gridStore').reload();
	},

	onBtnNew: function () {
		const dialog = this.getView().getCorrectionPlanningParameterDetailDialog();
		dialog.initDialog(BC.utils.BehaviorUtils.modes.create);
	},

	onBtnDetail: function () {
		const dialog = this.getView().getCorrectionPlanningParameterDetailDialog(),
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
			/** @type {SDBP.admin.planning.CorrectionPlanningParameterBrowseViewOTO} */
			d = data.data;

		vm.set(SDBP.modelGen.admin.planning.CorrectionPlanningParameterBrowseViewOTOModel.metadata.correctionPlanningParameterCreationPermissionLevel.name, d.correctionPlanningParameterCreationPermissionLevel);
		vm.set(SDBP.modelGen.admin.planning.CorrectionPlanningParameterBrowseViewOTOModel.metadata.correctionPlanningParameterListExportPermissionLevel.name, d.correctionPlanningParameterListExportPermissionLevel);
	}
});