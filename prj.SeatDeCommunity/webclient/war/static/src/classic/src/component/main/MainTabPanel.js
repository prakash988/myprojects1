/**
 * Main tab panel component.
 *
 * @author jan.milota
 * @since 12.02.2016
 */
Ext.define('SDSC.component.main.MainTabPanel', {
	extend: 'BC.view.tab.TabPanel',
	alias: 'widget.sdscMainTabPanel',

	singleton: true,

	flex: 1,

	header: {
		hidden: true
	},

	layout: {
		type: 'card'
	}

}, function () {
	// Shortcut
	SDSC.MainTabPanel = this;
});