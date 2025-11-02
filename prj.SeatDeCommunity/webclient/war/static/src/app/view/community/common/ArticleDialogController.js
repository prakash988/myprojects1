/**
 * ArticleDialog Controller
 *
 * @author petr.darbujan
 * @since 09.08.2017
 */
Ext.define('SDSC.view.community.common.ArticleDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscArticleDialogController',

	requires: [
		'SDSC.i18n'
	],

	uses: [
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils'
	],

	onSave: function () {

		var me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			forumTopicId = vm.get('forumTopicId'),
			url = (forumTopicId)
				? 'forum/createArticle.json'
				: 'forum/createTopic.json',
			/** @type {SDSC.community.forum.NewForumArticleITO} */
			params;

		v.setLoading(true);

		vm.set('articleTextEditing', false);
		vm.notify();

		params = (forumTopicId)
			? this.createForumArticleITO()
			: this.createNewForumTopicITO();


		if (!params.articleText) {
			BC.utils.MessageUtils.showWarning(SDSC.i18n.text.KEY71);
			vm.set('articleTextEditing', true);
			v.setLoading(false);
			return;
		}

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: params,
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					v.hide();
					v.fireEvent('datachanged');
				} else {
					vm.set('articleTextEditing', true);
				}
			})
			.always(function () {
				v.setLoading(false);
			})
			.done();
	},


	/**
	 * @private
	 * @returns {SDSC.community.forum.NewForumArticleITO}
	 */
	createForumArticleITO: function () {
		var vm = this.getViewModel(),
			/** @type {SDSC.community.forum.NewForumArticleITO} */
			r = {};

		r.articleText = vm.get('newArticleText');
		r.forumTopicId = vm.get('forumTopicId');
		return r;
	}
	,

	/**
	 * @private
	 * @returns {SDSC.community.forum.NewForumTopicITO}
	 */
	createNewForumTopicITO: function () {
		var vm = this.getViewModel(),
			/** @type {SDSC.community.forum.NewForumTopicITO} */
			r = {};

		r.articleText = vm.get('newArticleText');
		r.forumTopicName = vm.get('forumTopicName');
		r.forumCategoryId = vm.get('forumCategoryId');
		return r;
	},

	onCancel: function () {
		this.getView().hide();
		this.getViewModel().set('articleTextEditing', false);
	},

	onBeforeImageCropDialogShow: function () {
		this.getView().hide();
	},

	onImageCropDialogHide: function () {
		this.getView().show();
	},

	onForumChange: function (cmp, newValue) {
		var vm = this.getViewModel();

		if (newValue) {
			vm.set('forumId', newValue);
			vm.set('forumCategoryId', null);
			vm.notify();
			vm.getStore('availableForumCategoryListStore').reload();
		}
	}
});