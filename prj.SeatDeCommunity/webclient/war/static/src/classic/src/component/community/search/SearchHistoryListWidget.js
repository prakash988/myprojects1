/**
 * Search history list widget
 *
 * @author simon.kohout
 * @since 02.06.2017
 */
Ext.define('SDSC.component.community.search.SearchHistoryListWidget', {
	extend: 'SDSC.component.common.AbstractListWidget',
	alias: 'widget.sdscSearchHistoryListWidget',

	mixins: ['SDSC.mixin.SearchMixin'],


	uses: [
		'BC.utils.LinkUtils',
		'SDSC.modelGen.community.search.SearchHistoryItemOTOModel'
	],

	config: {
		searchParams: undefined
	},

	publishes: {
		searchParams: 1
	},

	bodyPadding: 10,

	onQueryClick: function (query) {
		var me = this,
			searchParams = me.getSearchParams() || {};
		Ext.apply(searchParams, { searchValue: query });

		me.publishState('searchParams', searchParams);
		me.executeSearch();
	},


	getRecordComponent: function (record) {
		var me = this,
			mSearchHistoryQueryItemOTOModel = SDSC.modelGen.community.search.SearchHistoryItemOTOModel.metadata,
			query = record.get(mSearchHistoryQueryItemOTOModel.query.name);

		var link = BC.utils.LinkUtils.generateLink(
			query,
			me.onQueryClick.bind(me, query));

		return {
			xtype: 'box',
			html: '<span>' + link + '</span>',
			margin: '0 0 5 0'
		}
	}
});