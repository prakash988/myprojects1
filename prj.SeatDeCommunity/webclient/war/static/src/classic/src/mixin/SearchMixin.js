/**
 * Search mixin
 *
 * @author simon.kohout
 * @since 05.06.2017
 */
Ext.define('SDSC.mixin.SearchMixin', {
	extend: 'Ext.Mixin',

	uses: [
		'BC.utils.RequestUtils',
		'Ext.util.Base64'
	],

	mixinConfig: {
		before: {
			constructor: 'onBeforeConstruct'
		}
	},

	/**
	 * @event beforeSearch
	 * Fires when the mixin is going to execute the search for searchParams {@link #config searchParams}.
	 * The process of execution can be cancelled via returning false by event handler
	 */

	onBeforeConstruct: function () {
		if (!this.isComponent) {
			throw 'SDSC.mixin.SearchMixin` can be used only with component classes!';
		}
	},

	config: {
		/**
		 * Search params used for redirect to search result page.
		 *
		 * searchParams:{searchValue: String,
		 				searchForumArticles: Bool,
					    searchMembers:Bool }
		 */
		searchParams: undefined
	},

	/**
	 * Execute search request (redirects to search result page and logs search query)
	 * Fires event beforeSearch
	 */
	executeSearch: function () {
		var me = this;

		if (me.fireEvent('beforeSearch') === false) {
			return;
		}

		var searchParams = me.getSearchParams(),
			searchValue = searchParams.searchValue,
			vm = me.lookupViewModel(),
			params = { searchParams: searchParams };

		if (searchValue) {
			BC.utils.RequestUtils
				.ajax({
					url: 'search/saveSearchQuery.json',
					tContext: vm.get('tContext'),
					params: {
						searchQuery: searchValue
					}
				});
		}
		me.lookupController().redirectTo('search/' + Ext.util.Base64.encode(Ext.JSON.encode(params)), false);

	}
});