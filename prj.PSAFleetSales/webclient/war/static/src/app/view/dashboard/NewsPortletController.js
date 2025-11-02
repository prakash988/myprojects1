/**
 * News Portlet controller
 *
 * @author Adam Dressler
 * @since 06-12-2017
 */
Ext.define('PSAFS.view.dashboard.NewsPortletController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsNewsPortletController',

	requires: [
		'PSAFS.modelGen.session.UserSessionInfoOTOModel'
	],

	onRefresh: function () {
		var v = this.getView(),
			vm = this.getViewModel(),
			params;

		v.setLoading(true);

		params = {
			mandantContext: BC.User.mandantContext
		};

		BC.utils.RequestUtils
			.ajax({
				url: 'news/readNewsPortletData.json',
				params: params,
				tContext: vm.get('tContext'),
				context: {
					mandantContext: BC.User.mandantContext
				}
			})
			.then(function (result) {
					/** @type {PSAFS.news.NewsOverviewOTO} data */
					var data = result.data;
					if (result.success && data) {

						data.newsItemList = data.newsItemList || [];
						vm.set('newsData', {news: data.newsItemList});
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	onButtonClick: function () {
		if(BC.User[PSAFS.modelGen.session.UserSessionInfoOTOModel.metadata.isCustomerUser.name]){
			return;
		}

		PSAFS.view.main.MainTabPanel.openTab(this.getView().getNewsBrowseTabConfig().xtype);
	}
});