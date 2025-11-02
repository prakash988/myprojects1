/**
 * Baseline Budget Portlet ViewModel
 *
 * @author Vivek.gn
 * @since 20-04-2021
 */
Ext.define('SDBP.view.dashboard.baselineBudget.BaselineBudgetPortletViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpBaselineBudgetPortletViewModel',

	stores: {},

	data: {
		baselineBudgetPortletData: null,
		completeOverviewName: null
	}
});