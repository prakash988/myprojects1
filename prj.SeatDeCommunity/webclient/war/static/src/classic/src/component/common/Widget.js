/**
 * Widget component.
 *
 * @author jan.milota
 * @since 29.09.2016
 */
Ext.define('SDSC.component.common.Widget', {
	extend: 'Ext.panel.Panel',
	alias: 'widget.sdscWidget',

	border: false,

	bodyCls: 'sdsc-widget-panel',

	tools: [{
		type: 'refresh',
		callback: function (panel) {
			panel.fireEvent('refresh', panel);
		}
	// }, {
	// 	type: 'gear'
	}]
});