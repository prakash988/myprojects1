/**
 *
 * @author adam.dressler
 * @since 13.06.2019
 */
Ext.define('SDSC.community.widgets.trophies.trophyOverview.TrophyOverviewWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscTrophyOverviewWidget',

	controller: 'sdscTrophyOverviewWidgetController',
	viewModel: { type: 'sdscTrophyOverviewWidgetViewModel' },

	listeners: {
		refresh: 'onTrophyOverviewRefresh'
	},

	bind: {
		title: '{widgetTitle}'
	},

	items: []
});