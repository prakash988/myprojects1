/**
 * transport PlanningParameter SubTab Controller
 *
 * @author rulda
 * @date 9/2/2021
 */
Ext.define('SDBP.view.admin.parameter.transport.TransportPlanningParameterSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpTransportPlanningParameterSubTabController',

	uses: [
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'SDBP.modelGen.admin.planning.TransportPlanningParameterBrowseViewOTOModel'
	],

	onRefresh: function () {
		this.getViewModel().getStore('gridStore').reload();
	},

	onBtnNew: function () {
		/** @type {SDBP.view.admin.parameter.Transport.detail.TransportPlanningParameterDetailDialog} */
		const dialog = this.getView().getTransportPlanningParameterDetailDialog();

		dialog.initDialog(BC.utils.BehaviorUtils.modes.create);
	},

	onBtnDetail: function () {
		/** @type {SDBP.view.admin.parameter.Transport.detail.TransportPlanningParameterDetailDialog} */
		const dialog = this.getView().getTransportPlanningParameterDetailDialog(),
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
			/** @type {SDBP.admin.planning.TransportPlanningParameterBrowseViewOTO} */
			d = data.data;

		vm.set(SDBP.modelGen.admin.planning.TransportPlanningParameterBrowseViewOTOModel.metadata.transportPlanningParameterCreationPermissionLevel.name, d.transportPlanningParameterCreationPermissionLevel);
		vm.set(SDBP.modelGen.admin.planning.TransportPlanningParameterBrowseViewOTOModel.metadata.transportPlanningParameterListExportPermissionLevel.name, d.transportPlanningParameterListExportPermissionLevel);
	}
});