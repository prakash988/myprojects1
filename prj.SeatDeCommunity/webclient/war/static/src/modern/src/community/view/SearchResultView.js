/**
 * SearchResultView - "Gloabal search"
 *
 * @author petr.darbujan
 * @since 27.11.2018
 */
Ext.define('SDSC.community.view.SearchResultView', {
	extend: 'SDSC.component.view.AbstractView',
	alias: 'widget.sdscSearchResultView',

	viewType: SDSC.EnumMetadata.view.ViewType.constants.SEARCH_RESULT,

	viewConfigurationUrl: 'search/readSearchViewConfiguration.json'
});