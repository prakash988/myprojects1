/**
 * Request Tab
 *
 * @author bretislav.kindl
 * @since 09.08.2022
 */
Ext.define('PSAFS.view.requestList.RequestListTab', {
	extend: 'PSAFS.component.AbstractView',
	alias: 'widget.psafsRequestListTab',

	requires: [
		'PSAFS.i18n',
		'PSAFS.view.requestList.RequestListTabController',
		'PSAFS.view.requestList.RequestListTabViewModel'
	],

	viewModel: { type: 'psafsRequestListTabViewModel' },
	controller: 'psafsRequestListTabController',

	title: PSAFS.i18n.text.view.requestList.RequestListTab.TITLE,
	bind: {
		title: '{title}'
	},

	listeners: {
		initialize: 'onRefresh'
	}
});