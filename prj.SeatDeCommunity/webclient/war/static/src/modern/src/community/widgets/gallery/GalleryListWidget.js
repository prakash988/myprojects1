/**
 * @author vladislav.kostka
 * @since 10. 4. 2019
 */
Ext.define('SDSC.community.widgets.gallery.GalleryListWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscGalleryListWidget',

	requires: [
		'BC.i18n',
		'BC.i18n.Localizator',
		'Ext.dataview.Component',
		'Ext.layout.Float',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'SDSC.component.CircleIconButton',
		'SDSC.i18n',
		'SDSC.view.component.ImageContainer'
	],

	controller: /*  */ 'sdscGalleryListWidgetController',
	viewModel: { type: 'sdscGalleryListWidgetViewModel' },

	bind: {
		title: '{widgetTitle}'
	},
	tools: [
		{
			type: 'plus',
			handler: 'onNewGallery',
			tooltip: SDSC.i18n.text.GALERIE_ANLEGEN,
			bind: {
				permissionLevel: '{galleryCreationPermissionLevel}'
			}
		}
	],

	getGalleryDetailDialog: function () {
		if (!this.galleryDetailDialog || this.galleryDetailDialog.isDestroyed) {
			this.galleryDetailDialog = this.add({
				xtype: 'sdscGalleryDialog',
				listeners: {
					highlightChanged: 'onRefresh'
				}
			});
		}
		return this.galleryDetailDialog;
	},


	padding: '0 0 10 10',
	listeners: {
		refresh: 'onRefresh'
	},

	/**
	 *
	 * @param {String} newWidgetType
	 */
	updateWidgetType: function (newWidgetType) {
		this.getViewModel().set('widgetType', newWidgetType);
	},

	updateWidgetContextData: function (widgetContextData) {
		var params = widgetContextData || {};

		this.getViewModel().set('galleryStoreParams', params);
	},

	items: [
		{
			xtype: 'componentdataview',
			margin: '10 0 0 10',
			layout: {
				type: 'float'
			},
			plugins: {
				sdscListPaging: true
			},
			bind: {
				store: '{galleryStore}'
			},
			itemConfig: {
				layout: 'vbox',
				viewModel: true,
				margin: '10 20 10 0',
				style: 'border: 1px solid #d8d8d8;',
				items: [
					{
						xtype: 'container',
						layout: 'hbox',
						style: {
							'text-align': 'center',
							'background-color': 'black'
						},
						listeners: {
							painted: function () {
								var me = this;
								var record = me.lookupViewModel().get('record');
								me.el.dom.onclick = function () {
									me.lookupController().onDetail(me);
								};
								if (record) {
									var tooltip = record.get('galleryDescription');
									if (!tooltip) {
										tooltip = record.get('galleryName');
									}
									me.setTooltip(tooltip);
								}
							}
						},
						items: [
							{
								xtype: 'sdscImageContainer',
								width: 252,
								height: 189,
								imageType: SDSC.EnumMetadata.resource.ImageType.constants.MEDIUM.name,
								bind: {
									imageInfo: '{record.thumbnailImage}',
									style:
										'cursor: pointer;' +
										'margin: auto;' +
										'border: unset;'
								},
								layout: 'hbox',
								flex: {
									grow: 1
								},
								items: [{
									flex: 1
								}, {
									xtype: 'button',
									cls: 'circle-icon-tool-button-highlight circle-icon-arrow-highlight',
									iconCls: "fal fa-arrow-circle-right"
								}]
							}]
					},
					{
						xtype: 'container',
						style: 'max-width:250px',
						layout: 'vbox',
						items: [
							{
								xtype: 'container',
								margin: '5 5 0 0',
								padding: '2 5 2 5',
								layout: 'hbox',
								items: [
									{
										xtype: 'container',
										width: 235,
										flex: { grow: 1 },
										margin: '5 5 0 5',
										style: {
											fontWeight: 'bold',
											fontSize: '1.2em'
										},
										bind: {
											tooltip: '{record.galleryName}',
											html: "<span style='display: inline-block;overflow: hidden;white-space: nowrap;text-overflow: ellipsis;width: 100%; color: grey'>{record.galleryName}</span>"
										}
									}]
							}, {
								xtype: 'container',
								margin: '5 5 0 5',
								padding: 5,
								style: {
									fontWeight: 'bold'
								},
								layout: 'hbox',
								items: [{
									xtype: 'container',
									margin: '10 0 0 0',
									bind: {
										html: '{record.mediaCount}' + ' ' + SDSC.i18n.text.DATEIEN
									}
								}, {
									flex: { grow: 1 }
								}, {
									xtype: 'component',
									margin: '0 0 0 5',
									height: 36,
									width: 36,
									tooltip: SDSC.i18n.text.KOMMENTARE,
									cls: 'circle-icon-with-border list-icon-container',
									bind: {
										html: '<i style="position:absolute; left:5px; top:7px;" class="x-fas fa-comment fa-2x"></i>'
											+ '<span style="position:absolute; text-align:center; left:7px; top:8px; font-size: 0.7em; color: white; width: 20px;">'
											+ '<span style="margin: 0 auto;">'
											+ '{record.articleCount}'
											+ '</span>'
											+ '</span>'
									}
								}, {
									xtype: 'sdscCircleIconButton',
									margin: '0 0 0 5',
									handler: 'onToggleFavourite',
									enableToggle: true,
									tooltip: SDSC.i18n.text.GEFALLT_MIR,
									iconCls: 'base-font-size',
									defaultIconCls: 'x-fal fa-heart',
									pressedIconCls: 'x-fas fa-heart',
									bind: {
										permissionLevel: '{record.galleryFavouriteFlagTogglingPermissionLevel}',
										pressed: '{record.favourite}'
									}
								}, {
									xtype: 'button',
									margin: '0 0 0 5',
									height: 36,
									width: 36,
									cls: 'circle-icon-with-border list-icon-container',
									iconCls: 'x-fas fa-ellipsis-h base-font-size',
									handler: 'onToggleGalleryMenuCreate',
									listeners: {
										painted: 'setGalleryVisibility'
									}
								}]
							}]
					}
				]
			}
		}
	]
});
