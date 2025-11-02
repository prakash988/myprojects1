/**
 * CookieContainer
 *
 * @author Sreeraj Rajappan
 * @since 06-06-2018
 */
Ext.define('PSAFS.view.common.component.SessionMessageContainer', {
	extend: 'Ext.panel.Panel',
	alias: 'widget.psafsSessionMessageContainer',

	requires: [
		'Ext.layout.container.VBox'
	],

	margin: 0,
	padding: 0,
	region : 'north',
	layout : {
		type : 'vbox',
		align : 'stretch'
	},
	border : false,
	//height : 112,
	margins : '0 2 0 2',
	items : []
});