/**
 *
 * @author simon.kohout
 * @since 24.04.2019
 */
Ext.define('SDSC.view.community.gallery.GalleryMediaArticleDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscGalleryMediaArticleDialogController',

	uses: [
		'BC.utils.RequestUtils',
		'SDSC.i18n'
	],

	onShow: function () {
		var vm = this.getViewModel();
		vm.set('editing', true);
	},

	onSave: function () {
		var me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			params;

		v.setMasked(true);
		vm.set('editing', false);
		vm.notify();

		params = this.createGalleryMediaArticleITO();
		if (!params.articleText) {
			//BC.utils.MessageUtils.showWarning(SDSC.i18n.text.KEY71);
			Ext.Msg.alert(BC.i18n.text.common.dlg.warning.TITLE, SDSC.i18n.text.KEY71, Ext.emptyFn);
			v.setMasked(false);
			return;
		}

		BC.utils.RequestUtils
			.ajax({
				url: 'gallery/createArticle.json',
				params: params
			})
			.then(function (result) {
				if (result.success) {
					v.fireEvent('datachanged');
					v.destroy();
				} else {
					vm.set('editing', true);
					v.setMasked(false);
				}
			}, function () {
				vm.set('editing', true);
				v.setMasked(false);
			})
			.done();
	},

	createGalleryMediaArticleITO: function () {
		var vm = this.getViewModel(),
			/** @type {SDSC.community.gallery.NewGalleryMediaArticleITO} */
			r = {};

		r.articleText = vm.get('articleText');
		r.galleryMediaId = vm.get('galleryMediaId');
		return r;
	},

	onCancel: function () {
		var v = this.getView();
		v.destroy();
	}
});