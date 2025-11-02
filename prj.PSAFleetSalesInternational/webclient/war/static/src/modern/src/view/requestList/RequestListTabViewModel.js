/**
 * Request Tab View Model
 *
 * @author bretislav.kindl
 * @since 17.08.2022
 */
Ext.define('PSAFS.view.requestList.RequestListTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsRequestListTabViewModel',

	uses: [
		'PSAFS.utils.FinancialApprovalUtils'
	],

	stores: {},

	formulas: {
		title: {
			bind: {
				filterType: '{filterType}',
				requestCount: '{requestCount}'
			},
			get: function (data) {
				let output = PSAFS.utils.FinancialApprovalUtils.getRequestFilterTypeName(data.filterType);

				if (data.requestCount) {
					output += ' (' + data.requestCount + ')';
				}
				return output;
			}
		},
	},

	data: {
		filterType: null,
		requestCount: null
	}
});