/**
 * BaselineBudget BrowseTab Controller
 *
 * @author rulda
 * @date 9/2/2021
 */
Ext.define('SDBP.view.planning.monetary.budget.BaselineBudgetBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpBaselineBudgetBrowseTabController',

	uses: [
		'BC.utils.BehaviorUtils'
	],

	onRefresh: function () {
		this.getViewModel().getStore('gridStore').reload();
	},

	onBtnNew: function () {
		SDBP.MainTabPanel.openBaselineBudgetDetail(null);
	},

	onBtnCopy: function () {
		const id = this.getViewModel().get('selectedRecord.baselineBudgetId');
		SDBP.MainTabPanel.openBaselineBudgetDetail(id, true);
	},


	onBtnDetail: function () {
		const id = this.getViewModel().get('selectedRecord.baselineBudgetId');
		if (!Ext.isEmpty(id)) {
			SDBP.MainTabPanel.openBaselineBudgetDetail(id, undefined, BC.utils.BehaviorUtils.modes.view);
		}
	},
});