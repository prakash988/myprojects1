/**
 * SearchQuery Widget ViewModel
 *
 * @author petr.darbujan
 * @since 14.12.2018
 */
Ext.define('SDSC.community.widgets.search.SearchQueryWidgetViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscSearchQueryWidgetViewModel',

	requires: [
		'BC.store.PrimitiveValueStore'
	],

	stores: {
		searchPhraseStore: {
			type: 'bcPrimitiveValueStore',
			url: 'search/findSearchPhraseModern.json'
		}
	},

	formulas: {
		searchParams: function (get) {
			return {
				// SEASC-1226 simplify search box and disable function to narrow down search
				searchForumArticles: true,
				searchGalleries: true,
				searchMembers: true,  // get('searchMembers'),
				searchPattern: true,  //get('searchQuery'),
				// sent searchQuery as extrparam to avoid store querry encoding bug
				searchQuery: get('searchQuery')
			}
		}
	},

	data: {
		searchForumArticles: true,
		searchMembers: true,
		searchGalleries: true,
		searchQuery: null,
		searchPattern: null
	}
});