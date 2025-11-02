/**
 *
 * @author vladislav.kostka
 * @since 10. 4. 2019
 */
Ext.define('SDSC.community.widgets.gallery.GalleryListWidgetViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscGalleryListWidgetViewModel',

	requires: [
		'BC.EnumMetadata',
		'BC.data.GridStore',
		'BC.data.Store',
		'SDSC.i18n',
		'SDSC.modelGen.community.gallery.GalleryItemOTOModel'
	],

	stores: {
		galleryStore: {
			type: 'bcGridStore',
			model: 'SDSC.modelGen.community.gallery.GalleryItemOTOModel',
			url: '{widgetStoreUrl}',
			proxy: {
				extraParams: '{galleryStoreParams}',
				reader: {
					rootProperty: 'data.data',
					totalProperty: 'data.totalCount'
				}
			},
			listeners: {
				responsedata: 'onGalleryStoreResponseData'
			}
		}
	},

	formulas: {
		widgetStoreUrl: function (get) {
			switch (get('widgetType')) {
				case SDSC.EnumMetadata.view.WidgetType.constants.GALLERY_LIST.name:
					return 'gallery/readGalleryBrowseView.json';
				case SDSC.EnumMetadata.view.WidgetType.constants.GALLERY_SEARCH_RESULT.name:
					return 'gallery/readGallerySearchResultBrowseView.json';
				default:
					throw 'Unsupported widget type'
			}
		},
		widgetTitle: function (get) {
			switch (get('widgetType')) {
				case SDSC.EnumMetadata.view.WidgetType.constants.GALLERY_LIST.name:
					return SDSC.i18n.text.GALERIEN;
				case SDSC.EnumMetadata.view.WidgetType.constants.GALLERY_SEARCH_RESULT.name:
					return SDSC.i18n.text.SUCHERGEBNISSE_GALERIEN;
				default:
					throw 'Unsupported widget type'
			}
		}
	},

	data: {
		widgetType: null,
		galleryCreationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name
	}
});