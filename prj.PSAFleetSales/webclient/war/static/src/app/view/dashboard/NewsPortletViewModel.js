/**
 * News portlet viewModel
 *
 * @author Adam Dressler
 * @since 06-12-2017
 */
Ext.define('PSAFS.view.dashboard.NewsPortletViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsNewsPortletViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	data: {
		newsData: {
			news: []
		}
	}
});