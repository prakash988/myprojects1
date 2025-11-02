/**
 * SearchQuery Widget ViewController
 *
 * @author petr.darbujan
 * @since 14.12.2018
 */
Ext.define('SDSC.community.widgets.search.SearchQueryWidgetViewController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscSearchQueryWidgetViewController',

	uses: [
		'BC.utils.RequestUtils',
		'Ext.util.Base64'
	],

	onRefresh: function () {
	},

	/**
	 * Execute search request (redirects to search result page and logs search query)
	 * Fires event beforeSearch
	 */
	executeSearch: function () {
		var me = this,
			searchCombo = this.getView().down('bcPrimitiveValueCombobox');

		if (me.fireEvent('beforeSearch') === false) {
			return;
		}

		var vm = this.getViewModel(),
			/** @type {SearchQueryContextDataOTOModel} */
			searchParams = vm.get('searchParams');

		// searchPattern is stored in searchQuery to avoid  querry encoding bug
		searchParams.searchPattern = searchParams.searchQuery;

		if (searchParams.searchPattern && searchCombo.getValue() && searchCombo.getSelection()) {
			BC.utils.RequestUtils
				.ajax({
					url: 'search/saveSearchQuery.json',
					//tContext: vm.get('tContext'),
					params: {
						searchQuery: searchParams.searchPattern
					}
				});
		}
		this.redirectTo('search/' + Ext.util.Base64.encode(Ext.JSON.encode(searchParams)), true);
	}
});