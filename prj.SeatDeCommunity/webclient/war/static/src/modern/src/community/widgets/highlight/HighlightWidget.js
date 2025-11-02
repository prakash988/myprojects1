/**
 *
 * @author adam.dressler
 * @since 07.03.2019
 */
Ext.define('SDSC.community.widgets.highlight.HighlightWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscHighlightWidget',

	requires: [
		'Ext.layout.HBox'
	],

	controller: 'sdscHighlightWidgetController',
	viewModel: { type: 'sdscHighlightWidgetViewModel' },

	bind: {
		title: '{highlightData.title}'
	},

	cls: 'widget-panel no-top-border',

	padding: 0,

	listeners: {
		refresh: 'onRefresh'
	},

	items: [
		{
			xtype: 'container',
			layout: 'hbox',
			items: [
				{
					flex: 1
				},
				{
					xtype: 'button',
					cls: 'circle-icon-tool-button-highlight circle-icon-arrow-highlight',
					iconCls: "fal fa-arrow-circle-right",
					//handler: 'onLinkBtnClick'
				}
			],
			listeners: {
				painted: function () {
					var me = this;
					me.lookupViewModel().set('imageContainerWidth', this.el.dom.getBoundingClientRect().width);
					me.el.dom.addEventListener('click', me.lookupController().onLinkBtnClick.bind(me));
				}
			},
			bind: {
				style:
					'cursor: pointer;' +
					'height: {imageCss.newHeight}px;' +
					'width: {imageCss.newWidth}px;' +
					'background-size: contain;' +
					'background-repeat: no-repeat;' +
					'background-image: url(system/readImage.downmedia?imageType=' + SDSC.EnumMetadata.resource.ImageType.constants.MEDIUM.name + '&imageId={highlightData.imageId});'
			}
		},
		{
			padding: 20,
			bind: {
				html: '{highlightData.text}'
			}
		}
	]
});