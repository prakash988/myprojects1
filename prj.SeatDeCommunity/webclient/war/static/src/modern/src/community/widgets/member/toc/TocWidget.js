/**
 *
 * @author adam.dressler
 * @since 16.01.2019
 */
Ext.define('SDSC.community.widgets.member.toc.TocWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscTocWidget',

	requires: [
		'Ext.layout.HBox',
		'SDSC.i18n'
	],

	title: SDSC.i18n.text.MEINE_TEILNAHME,

	controller: 'sdscTocWidgetController',
	viewModel: { type: 'sdscTocWidgetViewModel' },

	cls: 'widget-panel',

	scrollable: false,

	listeners: {
		refresh: 'onRefresh'
	},

	padding: 20,

	height: 375,

	widgetType: SDSC.EnumMetadata.view.WidgetType.constants.TOC.name,

	// we have to create new iframe so we can refresh it several times without any trouble
	getTocIframe: function (cls) {
		return {
			html: '<iframe class="' + cls + '" style="width: 100%; height: 250px; border: 1px solid #C6C6C6;" srcdoc=""> </iframe>'
		};
	},

	items: [
		{
			scrollable: true,
			reference: 'iframeContainer'
		},
		{
			xtype: 'container',
			layout: 'hbox',
			height: 36,
			items: [
				{
					flex: 1
				},
				{
					bind: {
						html: '{businessConditionsLink}'
					}
				}
			]
		}
	]
});
