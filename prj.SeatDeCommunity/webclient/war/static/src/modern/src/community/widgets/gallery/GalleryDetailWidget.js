/**
 *
 * @author vladislav.kostka
 * @since 15. 4. 2019
 */
Ext.define('SDSC.community.widgets.gallery.GalleryDetailWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscGalleryDetailWidget',

	requires: [
		'BC.i18n',
		'BC.i18n.Localizator',
		'Ext.dataview.Component',
		'Ext.layout.Float',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'Ext.layout.VBox',
		'SDSC.community.dataview.plugin.ListPaging', //already used
		'SDSC.view.component.ImageContainer',
		'SDSC.component.CircleIconButton',
		'SDSC.component.article.ArticleListPanel',
		'SDSC.i18n',
		'SDSC.i18n',
		'SDSC.view.community.gallery.GalleryMediaArticleDialog',
		'SDSC.view.component.ImageBox',
		'SDSC.view.component.ImageContainer'
	],

	onResize: function () {
		var scrollbarSize = Ext.getScrollbarSize(),
			layoutWidth = this.element.getWidth() - scrollbarSize.width - 40;
		var img = this.lookupReference('detail-image');
		if (img) {
			var width = Math.round(layoutWidth / 4);
			img.setWidth(width * 4 + 1);
			img.setHeight(width * 3);
		}
	},

	controller: /*  */ 'sdscGalleryDetailWidgetController',
	viewModel: { type: 'sdscGalleryDetailWidgetViewModel' },

	cls: 'widget-panel bread-scrums-panel',

	getGalleryDetailDialog: function () {
		if (!this.galleryDetailDialog || this.galleryDetailDialog.isDestroyed) {
			this.galleryDetailDialog = this.add({
				xtype: 'sdscGalleryDialog',
				listeners: {
					galleryChanged: 'onWidgetInit'
				}
			});
		}
		return this.galleryDetailDialog;
	},

	getGalleryImageUploadDialog: function () {
		if (!this.galleryImageUploadDialog || this.galleryImageUploadDialog.isDestroyed) {
			this.galleryImageUploadDialog = this.add({
				xtype: 'sdscGalleryImageUploadDialog'
			});
		}
		return this.galleryImageUploadDialog;
	},

	getGalleryMediaDetailDialog: function () {
		if (!this.galleryMediaDetailDialog || this.galleryMediaDetailDialog.isDestroyed) {
			this.galleryMediaDetailDialog = this.add({
				xtype: 'sdscGalleryMediaDialog',
				listeners: {
					galleryMediaChanged: 'onGalleryRefresh',
					galleryMediaDeleted: 'onGalleryMediaDeleted'
				}
			});
		}
		return this.galleryMediaDetailDialog;
	},

	getArticleDialog: function () {
		if (!this.articleDialog || this.articleDialog.isDestroyed) {
			this.articleDialog = this.add({
				xtype: 'sdscGalleryMediaArticleDialog',
				listeners: {
					dataChanged: 'onArticleAdded'
				}
			});
		}
		return this.articleDialog;
	},

	layout: 'vbox',
	//padding: '0 10 10 10',

	listeners: {
		onWidgetInit: 'onWidgetInit',
		refresh: 'onGalleryRefresh'
	},

	items: [
		{
			xtype: 'container',
			cls: 'bread-scrums-container',
			margin: '0 20 0 20',
			layout: 'float',
			items: [
				{
					xtype: 'container',
					layout: 'float',
					items: [
						{
							bind: {
								html: '{galleryLink}',
								hidden: '{!galleryLink}'
							}
						},
						{
							bind: {
								html: '<p class="bread-scrums">{galleryName}</p>',
								hidden: '{!galleryName}'
							}
						}
					]
				},
				{
					xtype: 'container',
					cls: 'float-right-container',
					margin: '10 0 0 0',
					items: [
						{
							xtype: 'sdscCircleIconButton',
							iconCls: 'x-fas fa-plus base-font-size',
							handler: 'onGalleryImageUpload',
							tooltip: SDSC.i18n.text.BILD_HINZUFUGEN,
							bind: {
								permissionLevel: '{galleryDetail.galleryMediaCreationPermissionLevel}'
							}
						},
						{
							xtype: 'sdscCircleIconButton',
							tooltip: SDSC.i18n.text.GALERIE_BEARBEITEN,
							iconCls: 'x-fas fa-pencil base-font-size',
							handler: 'onEditGallery',
							bind: {
								permissionLevel: '{galleryDetail.galleryModificationPermissionLevel}'
							}
						},
						{
							xtype: 'sdscCircleIconButton',
							handler: 'onToggleGalleryFavourite',
							iconCls: 'base-font-size',
							defaultIconCls: 'x-fal fa-heart',
							pressedIconCls: 'x-fas fa-heart',
							tooltip: SDSC.i18n.text.GEFALLT_MIR,
							bind: {
								permissionLevel: '{galleryDetail.galleryFavouriteFlagTogglingPermissionLevel}',
								pressed: '{galleryDetail.favourite}'
							}
						},
						{
							xtype: 'sdscCircleIconButton',
							handler: 'onToggleGalleryActivity',
							defaultTooltip: SDSC.i18n.text.GALERIE_ANZEIGEN,
							pressedTooltip: SDSC.i18n.text.GALERIE_VERSTECKEN,
							defaultIconCls: 'x-fas fa-lock',
							pressedIconCls: 'x-fas fa-unlock',
							bind: {
								permissionLevel: '{galleryDetail.galleryActivityTogglingPermissionLevel}',
								pressed: '{galleryDetail.active}'
							}
						},
						{
							xtype: 'sdscCircleIconButton',
							handler: 'onToggleGalleryVisibility',
							defaultTooltip: SDSC.i18n.text.GALERIE_SPERREN,
							pressedTooltip: SDSC.i18n.text.GALERIE_OFFNEN,
							defaultIconCls: 'x-fas fa-eye-slash',
							pressedIconCls: 'x-fal fa-eye',
							bind: {
								permissionLevel: '{galleryDetail.galleryVisibilityTogglingPermissionLevel}',
								pressed: '{galleryDetail.visible}'
							}
						},
						{
							xtype: 'sdscCircleIconButton',
							handler: 'onGalleryDelete',
							tooltip: SDSC.i18n.text.GALERIE_LOSCHEN,
							iconCls: 'x-fas fa-trash',
							bind: {
								permissionLevel: '{galleryDetail.galleryDeletionPermissionLevel}',
								pressed: '{galleryDetail.visible}'
							}
						}
					]
				}
			]
		},

		//separator
		{
			xtype: 'component',
			cls: 'section-separator'
		},

		//detail
		{
			xtype: 'container',
			layout: 'vbox',
			margin: '20 10 0 10',
			items: [
				// image list
				{
					xtype: 'componentdataview',
					reference: 'galleryDetailImageList',
					cls: 'dataview-horizontal gallery-component-dataview gallery-hide-scrollbar',
					inline: {
						wrap: false
					},
					listeners: {
						select: 'onDataViewSelect'
					},
					margin: '10 10 0 11',
					bind: {
						store: '{galleryBrowseStore}'
					},
					scrollable: true,
					itemConfig: {
						layout: 'vbox',
						viewModel: true,
						margin: '0 5 0 0',
						listeners: {
							painted: 'setImageTooltip'
						},
						items: [
							{
								xtype: 'sdscImageContainer',
								width: 120,
								height: 90,
								imageType: SDSC.EnumMetadata.resource.ImageType.constants.SMALL.name,
								bind: {
									imageInfo: '{record.thumbnailImage}',
									style:
										'cursor: pointer;' +
										'margin: auto;' +
										'border: unset;'
								},
								layout: 'hbox',
								style: {
									'text-align': 'center',
									'background-color': 'black'
								}
							}
						]
					}
				},

				//detail img
				{
					//xtype: 'container',
					xtype: 'sdscImageContainer',
					imageType: SDSC.EnumMetadata.resource.ImageType.constants.LARGE.name,
					bind: {
						imageInfo: '{selectedRecord.image}'
					},

					reference: 'detail-image',
					cls: 'gallery-detail-image',
					margin: '10 10 0 10',
					style: {
						'background-color': 'black'
					},
					layout: 'hbox',
					flex: {
						grow: 1
					},
					height: 600,
					width: 800,
					items:
						[{
							xtype: 'container',
							layout: 'hbox',
							flex: { grow: 1 },
							items: [
								{
									xtype: 'container',
									reference: 'prevlink',
									cls: 'image-link',
									hidden: true,
									layout: 'vbox',
									flex: {
										grow: 0
									},
									style: {
										'cursor': 'pointer'
									},
									listeners: {
										painted: function () {
											var me = this;
											me.el.dom.onclick = function () {
												me.lookupController().onGalleryPrevImage(me);
											}
										}
									},
									items: [{
										flex: {
											grow: 1
										}
									}, {
										xtype: 'component',
										padding: '0 15 0 15',
										flex: {
											grow: 0
										},
										html: '<i class="x-fas fa-caret-left fa-5x image-icon-link"></i>'
									}, {
										flex: {
											grow: 1
										}
									}]
								},
								{
									flex: {
										grow: 1
									}
								},
								{
									xtype: 'container',
									reference: 'nextlink',
									cls: 'image-link',
									hidden: true,
									layout: 'vbox',
									flex: {
										grow: 0
									},
									style: {
										'cursor': 'pointer'
									},
									listeners: {
										painted: function () {
											var me = this;
											me.el.dom.onclick = function () {
												me.lookupController().onGalleryNextImage(me);
											}
										}
									},
									items: [{
										flex: {
											grow: 1
										}
									}, {
										xtype: 'component',
										padding: '0 15 0 15',
										flex: {
											grow: 0
										},
										html: '<i class="x-fas fa-caret-right fa-5x image-icon-link"></i>'

									}, {
										flex: {
											grow: 1
										}
									}]
								}
							]
						}]
				},

				{
					xtype: 'container',
					margin: '20 10 0 10',
					padding: '0 0 10 0',
					layout: 'float',
					items: [
						{
							xtype: 'sdscImageBox',
							imageSize: 60,
							bind: {
								imageId: '{selectedRecord.author.memberImageId}'
							}
						},
						{
							xtype: 'component',
							reference: 'contentBox',
							margin: '0 0 0 15',
							bind: {
								html: '{bottomMemberText}'
							}
						},
						{
							xtype: 'container',
							cls: 'float-right-container',
							margin: '0 0 0 50',
							items: [{
								xtype: 'button',
								reference: 'medialikingbtn',
								iconCls: 'fa fa-thumbs-up',
								handler: 'onGalleryMediaLike',
								tooltip: SDSC.i18n.text.GEFALLT_MIR,
								enableToggle: true,
								disabled: false,
								bind: {
									permissionLevel: '{selectedRecord.galleryMediaLikingPermissionLevel}',
									text: '{selectedRecord.likeCount}'
								}
							}, {
								xtype: 'sdscCircleIconButton',
								margin: '0 0 0 -2',
								handler: 'onGalleryMediaArticleCreate',
								tooltip: SDSC.i18n.text.KOMMENTAR_HINZUFUGEN,
								iconCls: 'x-fas fa-comment-plus',
								bind: {
									permissionLevel: '{selectedRecord.galleryMediaArticleCreationPermissionLevel}'
								}
							}, {
								xtype: 'sdscCircleIconButton',
								iconCls: 'fa fa-flag',
								handler: 'onGalleryMediaSendComplaintEmail',
								tooltip: SDSC.i18n.text.BEDENKLICHEN_INHALT_MELDEN,
								enableToggle: false
							}]
						},
						{
							xtype: 'container',
							//margin: '0 0 0 50',
							cls: 'float-right-container',
							items: [
								{
									xtype: 'sdscCircleIconButton',
									handler: 'onToggleGalleryMediaVisibility',
									defaultIconCls: 'x-fas fa-eye-slash',
									pressedIconCls: 'x-fal fa-eye',
									bind: {
										permissionLevel: '{selectedRecord.galleryMediaVisibilityTogglingPermissionLevel}',
										pressed: '{selectedRecord.visible}'
									}
								}, {
									xtype: 'sdscCircleIconButton',
									iconCls: 'x-fas fa-pencil',
									handler: 'onEditGalleryMedia',
									bind: {
										permissionLevel: '{selectedRecord.galleryMediaModificationPermissionLevel}'
									}
								}, {
									xtype: 'sdscCircleIconButton',
									handler: 'onGalleryMediaDelete',
									iconCls: 'x-fas fa-trash',
									bind: {
										permissionLevel: '{selectedRecord.galleryMediaDeletionPermissionLevel}'
									}
								}]
						}
					]
				}]
		},

		//separator
		{
			xtype: 'component',
			cls: 'section-separator',
			style: 'border: 6px solid #eff2f0; height: 0px;',
			bind: {
				hidden: '{!showGetArticlesArea}'
			}
		}, {
			xtype: 'container',
			reference: 'galleryarticles',
			layout: 'vbox',
			bind: {
				hidden: '{!showGetArticlesArea}'
			},
			items: [
				{
					xtype: 'button',
					ui: 'white',
					margin: 20,
					bind: {
						hidden: '{areCommentsLoaded}',
						html: '{getArticlesText}'
					},
					handler: 'onGalleryCommentsRead'
				},
				{
					xtype: 'sdscArticleListPanel',
					bind: {
						store: '{articleStore}',
						articleRecordPosition: '{articleRecordPosition}',
						hidden: '{!areCommentsLoaded}'
					},
					listeners: {
						articleReplyPrepared: 'onArticleReply',
						articleDeleted: 'onArticleDelete'
					}
				}]
		}]
});
