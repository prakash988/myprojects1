/**
 * Scoring Kpi Browse Tab Controller
 *
 * @author petr.dařbujan
 * @since 07.09.2023
 */
Ext.define('PSAFS.view.protocol.scoringKpi.browse.ScoringKpiValueBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsScoringKpiValueBrowseTabController',

	requires: [
		'PSAFS.view.protocol.scoringKpi.dialog.ScoringKpiValueDialog'
	],

	uses: [
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.protocol.scoring.kpi.ScoringKpiValueBrowseViewOTOModel'
	],

	onRefresh: function () {
		const store = this.getViewModel().getStore('gridStore');

		if (store) {
			store.reload();
		}
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {BC.request.RequestResponseOTO} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		const vm = this.getViewModel(),
			/** @type {PSAFS.protocol.scoring.kpi.ScoringKpiValueBrowseViewOTO} d */
			d = data.data;

		vm.set(PSAFS.modelGen.protocol.scoring.kpi.ScoringKpiValueBrowseViewOTOModel.metadata.kpiValueCreationPermissionLevel.name, d.kpiValueCreationPermissionLevel);
	},

	onScoringKpiValueDetail: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			selectedRecord = vm.get('selectedRecord');

		if (selectedRecord) {
			let dlg = v.add({
				xtype: 'psafsScoringKpiValueDialog',
				viewModel: {
					data: {
						dialogMode: BC.utils.BehaviorUtils.modes.view,
						scoringKpiValueId: BC.utils.RecordUtils.idOf(selectedRecord)
					}
				},
			});
			dlg.on('datachanged', me.onRefresh, me);
			dlg.show();

		}
	},

	onScoringKpiValueCreate: function () {
		const me = this,
			v = me.getView();

		let dlg = v.add({
			xtype: 'psafsScoringKpiValueDialog',
			viewModel: {
				data: {
					dialogMode: BC.utils.BehaviorUtils.modes.create,
				}
			},
		});
		dlg.on('datachanged', me.onRefresh, me);
		dlg.show();
	}
});