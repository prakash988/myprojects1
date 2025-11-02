/**
 *
 * @author vladislav.kostka
 * @since 15. 4. 2019
 */
Ext.define('SDSC.community.widgets.gallery.GalleryDetailWidgetViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscGalleryDetailWidgetViewModel',

	requires: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.utils.ComponentConstants',
		'BC.utils.DateUtils',
		'BC.utils.LinkUtils',
		'Ext.util.Base64',
		'SDSC.i18n',
		'SDSC.model.community.article.ArticleItemModel',
		'SDSC.modelGen.community.gallery.GalleryMediaItemOTOModel',
		//'SDSC.modelGen.community.gallery.GalleryMediaBrowseViewOTOModel',
		'SDSC.store.InfiniteStore'
	],

	stores: {
		galleryBrowseStore: {
			type: 'InfiniteStore',
			model: 'SDSC.modelGen.community.gallery.GalleryMediaItemOTOModel',
			url: 'gallery/readGalleryMediaBrowseView.json',
			autoLoad: true,
			pageSize: '{galleryBrowseStorePageSize}',
			proxy: {
				extraParams: {
					galleryId: '{galleryId}'
				},
				reader: {
					//totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					//rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
					rootProperty: 'data.data',
					totalProperty: 'data.totalCount'
				}
			},
			listeners: {
				beforeload: 'onGalleryBeforeLoad',
				load: 'onGalleryLoad'
			}
		},
		articleStore: {
			type: 'InfiniteStore',
			url: 'gallery/readArticleBrowseView.json',
			model: 'SDSC.model.community.article.ArticleItemModel',
			// tContext: '{tContext}',
			pageSize: '{articleStorageSize}',
			autoLoad: false,
			proxy: {
				extraParams: {
					galleryMediaId: '{selectedRecord.galleryMediaId}'
				}
			},
			listeners: {
				beforeload: 'onArticleBeforeLoad',
				load: 'onArticleLoad'
			}
		}

	},

	formulas: {
		bottomMemberText: {
			bind: '{selectedRecord}',
			/** @type {SDSC.community.gallery.GalleryMediaItemOTO} */
			get: function (record) {
				var me = this;
				var view = me.getView();
				var controller = view.lookupController();
				if (record) {
					var author = record.author;
					var authorName = author.displayName;
					var permissionLevel = author.memberViewingPermissionLevel;
					var userProfileLink = '';

					if (permissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {

						userProfileLink = BC.utils.LinkUtils.generateLink(authorName, function () {
							controller.redirectTo(SDSC.EnumMetadata.view.ViewType.constants.MEMBER.routeName + '/' +
								Ext.util.Base64.encode(Ext.JSON.encode({ memberId: author.memberId })), true)
						});

					} else {
						userProfileLink = '<span style="color:gray; font-weight: 300;">' + authorName + '</span></span>';
					}

					var html = '<span style="font-size: 1.2em; margin-top: 5px;">' + userProfileLink + '<br/>'
						+ SDSC.i18n.text.BEITRAG_ERSTELLT_AM
						+ ' '
						+ BC.utils.DateUtils.formatDate(record.createdAt, BC.utils.ComponentConstants.dateFormat.dateTimeWithoutSeconds)
						+ ' '
						+ SDSC.i18n.text.UHR + '</span>';
					return html;
				}
			}
		},
		getArticlesText: {
			bind: { selectedRecord: '{selectedRecord}', areCommentsLoaded: '{areCommentsLoaded}' },
			get: function (record) {
				var text = null;
				if (!record.areCommentsLoaded) {
					if (record.selectedRecord && record.selectedRecord.articleCount > 0) {
						text = SDSC.i18n.text.KOMMENTARE_LADEN + ' (' + record.selectedRecord.articleCount + ')';
					}
				}
				return text;
			}
		},
		showGetArticlesArea: {
			bind: { selectedRecord: '{selectedRecord}', areCommentsLoaded: '{areCommentsLoaded}' },
			get: function (record) {
				var result = false;
				if (record.areCommentsLoaded || (record.selectedRecord && record.selectedRecord.articleCount > 0)) {
					result = true;
				}
				return result;
			}
		}
	},

	data: {
		galleryId: null,
		galleryMediaIdFromLink: null,
		galleryName: null,
		galleryLink: null,
		galleryDetail: null,
		selectedRecord: null,
		areCommentsLoaded: false,
		articleWasAdded: false,
		galleryBrowseStorePageSize: 7,
		articleIdFromLink: null,
		articleStorageSize: 20,
		articleRecordPosition: null
	}
});