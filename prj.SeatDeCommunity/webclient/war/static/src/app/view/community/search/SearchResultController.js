/**
 * Search result controller
 *
 * @author simon.kohout
 * @since 26.05.2017
 */
Ext.define('SDSC.view.community.search.SearchResultController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscSearchResultController',

	uses: [
		'BC.EnumMetadata',
		'BC.utils.RequestUtils'
	],

	onRefresh: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			searchParams = vm.get('searchParams'),
			params = {};

		if (Ext.isObject(searchParams)) {
			params.searchMembers = searchParams.searchMembers;
			params.searchForumArticles = searchParams.searchForumArticles;

			vm.set('searchValue', searchParams.searchValue);
		}

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'search/readSearchResultView.json',
				tContext: vm.get('tContext'),
				params: params
			})
			.then(function (result) {
				var data = result.data;

				if (result.success) {
					vm.set('searchViewData', data);
					vm.notify();

					me.onForumArticleRefresh();
					me.onMemberRefresh();
					me.onSearchHistoryRefresh();
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();

	},

	onForumArticleRefresh: function () {
		var vm = this.getViewModel(),
			data = vm.get('searchViewData');
		if (data.viewForumArticleSearchResultPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			vm.getStore('forumArticleStore').reload();
		}
	},
	onMemberRefresh: function () {
		var vm = this.getViewModel(),
			data = vm.get('searchViewData');

		if (data.viewMemberSearchResultPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			vm.getStore('memberStore').reload();
		}
	},

	onSearchHistoryRefresh: function () {
		var vm = this.getViewModel(),
			data = vm.get('searchViewData');

		if (data.viewSearchHistoryPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			vm.getStore('searchHistoryStore').reload();
		}
	}
});