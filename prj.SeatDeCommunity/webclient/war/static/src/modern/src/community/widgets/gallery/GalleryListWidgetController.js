/**
 * TODO - add description
 *
 * @author vladislav.kostka
 * @since 10. 4. 2019
 */
Ext.define('SDSC.community.widgets.gallery.GalleryListWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscGalleryListWidgetController',


	requires: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'Ext.menu.Menu',
		'Ext.util.Base64',
		'SDSC.i18n',
		'SDSC.modelGen.community.gallery.GalleryItemOTOModel'
	],

	/**
	 * Called when the view is created
	 */
	init: function () {

	},

	onRefresh: function () {

		var vm = this.getViewModel(),
			store = this.getStore('galleryStore');

		if (!store) {
			vm.notify();
			store = this.getStore('galleryStore');
		}
		if (store) {
			store.reload();
		}
	},

	/**
	 * @param {BC.data.GridStore}store
	 * @param {SDSC.community.gallery.GalleryBrowseViewOTO} responseData
	 */
	onGalleryStoreResponseData: function (store, responseData) {
		var vm = this.getViewModel();
		vm.set('galleryCreationPermissionLevel', responseData ? responseData.data.galleryCreationPermissionLevel : BC.EnumMetadata.permissionLevel.constants.HIDDEN.name);
	},

	onNewGallery: function () {
		var me = this,
			dialog = this.getView().getGalleryDetailDialog();

		dialog.on('galleryChanged', function () {
			me.onRefresh();
		});

		dialog.show();
	},

	/**
	 * @param {SDSC.component.CircleIconButton} button
	 */
	onDetail: function (button) {
		var record = button.lookupViewModel().get('record');
		this.redirectTo(SDSC.EnumMetadata.view.ViewType.constants.GALLERY.routeName + '/' +
			Ext.util.Base64.encode(Ext.JSON.encode({ galleryId: record.get('galleryId') })), true);
	},

	onToggleActivity: function (record) {
		var me = this,
			v = me.getView(),
			m = SDSC.modelGen.community.gallery.GalleryItemOTOModel.metadata,
			params = {
				//galleryId: record.getId(),
				galleryId: record.get(m.galleryId.name),
				changeTimestamp: record.get(m.changeTimestamp.name)
			};

		v.mask(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'gallery/toggleGalleryActivity.json',
				tContext: me.getViewModel().get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success && Ext.isObject(result.data)) {
					record.set(result.data);
				}
			})
			.always(v.unmask, v)
			.done();
	},

	onToggleVisibility: function (record) {
		var me = this,
			v = me.getView(),
			m = SDSC.modelGen.community.gallery.GalleryItemOTOModel.metadata,
			params = {
				//galleryId: record.getId(), //galleryId
				galleryId: record.get(m.galleryId.name),
				changeTimestamp: record.get(m.changeTimestamp.name)
			};

		v.mask(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'gallery/toggleGalleryVisibility.json',
				tContext: me.getViewModel().get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success && Ext.isObject(result.data)) {
					record.set(result.data);
				}
			})
			.always(v.unmask, v)
			.done();
	},

	onToggleFavourite: function (button) {
		var me = this,
			v = me.getView(),
			record = button.lookupViewModel().get('record'),
			m = SDSC.modelGen.community.gallery.GalleryItemOTOModel.metadata,
			params = {
				galleryId: record.get(m.galleryId.name)
			};
		v.mask(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'gallery/toggleGalleryFavouriteFlag.json',
				tContext: me.getViewModel().get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					record.set('favourite', !record.get('favourite'));
				}
			})
			.always(v.unmask, v)
			.done();
	},

	onToggleGalleryMenuCreate: function (button, location) {

		var me = this;
		var items = [];
		var m = SDSC.modelGen.community.gallery.GalleryItemOTOModel.metadata;
		var record = button.lookupViewModel().get('record');
		var galleryModificationPermissionLevel = record.get(m.galleryModificationPermissionLevel.name);
		var galleryDeletionPermissionLevel = record.get(m.galleryDeletionPermissionLevel.name);
		var galleryActivityTogglingPermissionLevel = record.get(m.galleryActivityTogglingPermissionLevel.name);
		var active = record.get(m.active.name);
		var galleryVisibilityTogglingPermissionLevel = record.get(m.galleryVisibilityTogglingPermissionLevel.name);
		var visible = record.get(m.visible.name);

		if (galleryActivityTogglingPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			var text = active ? SDSC.i18n.text.GALERIE_VERSTECKEN : SDSC.i18n.text.GALERIE_ANZEIGEN;
			items.push({
				text: text,
				handler: function () {
					me.onToggleActivity(record);
				}
			});
		}

		if (galleryVisibilityTogglingPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			var text = visible ? SDSC.i18n.text.GALERIE_OFFNEN : SDSC.i18n.text.GALERIE_SPERREN;
			items.push({
				text: text,
				handler: function () {
					me.onToggleVisibility(record);
				}
			});
		}

		if (galleryModificationPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			items.push({
				text: SDSC.i18n.text.GALERIE_BEARBEITEN,
				handler: function () {
					var id = record.getId(),
						dialog = me.getView().getGalleryDetailDialog();

					dialog.galleryId = record.get('galleryId');

					dialog.on('galleryChanged', function () {
						me.onRefresh();
					});

					dialog.show();
				}
			});
		}

		if (galleryDeletionPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			items.push({
				text: SDSC.i18n.text.GALERIE_LOSCHEN,
				handler: function () {
					//return me.lookupController().onExecuteJobMenuClick(arguments);
					BC.utils.MessageUtils.showDeleteConfirmation(function (choice) {
						if (choice === 'yes') {
							me.galleryDelete(record);
						}
					});
				}
			});
		}

		var menu = Ext.create('Ext.menu.Menu', {
			items: items
		});
		menu.showBy(button, 'tl-tr?');
		return false;
	},

	setGalleryVisibility: function (c) {
		var rec = c.lookupViewModel().get('record');
		var galleryVisibilityTogglingPermissionLevel = rec.get('galleryVisibilityTogglingPermissionLevel');
		var galleryModificationPermissionLevel = rec.get('galleryModificationPermissionLevel');
		var galleryActivityTogglingPermissionLevel = rec.get('galleryActivityTogglingPermissionLevel');
		var galleryDeletionPermissionLevel = rec.get('galleryDeletionPermissionLevel');
		var isEnabledPermisson = BC.EnumMetadata.permissionLevel.constants.ENABLED.name;

		if (galleryVisibilityTogglingPermissionLevel !== isEnabledPermisson
			&& galleryModificationPermissionLevel !== isEnabledPermisson
			&& galleryActivityTogglingPermissionLevel !== isEnabledPermisson
			&& galleryDeletionPermissionLevel !== isEnabledPermisson
		) {
			c.hide();
		}
	},

	galleryDelete: function (record) {
		var me = this,
			v = this.getView(),
			m = SDSC.modelGen.community.gallery.GalleryItemOTOModel.metadata,
			params = {
				//galleryId: record.getId(),
				galleryId: record.get(m.galleryId.name),
				changeTimestamp: record.get(m.changeTimestamp.name)
			};

		v.mask(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'gallery/deleteGallery.json',
				tContext: me.getViewModel().get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					v.viewRefreshFn();
				}
			})
			.always(v.unmask, v)
			.done();
	}
});
