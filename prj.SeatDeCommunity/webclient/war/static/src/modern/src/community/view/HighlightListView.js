/**
 * HighlightList View
 *
 * @author petr.darbujan
 * @since 05.03.2019
 */
Ext.define('SDSC.community.view.HighlightListView', {
	extend: 'SDSC.component.view.AbstractView',
	alias: 'widget.sdscHighlightListView',

	viewType: SDSC.EnumMetadata.view.ViewType.constants.HIGHLIGHT_LIST,

	viewConfigurationUrl: 'highlight/readHighlightViewConfiguration.json'
});