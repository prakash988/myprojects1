/**
 * ArticleDialogController
 *
 * @author Sreeraj Rajappan
 * @since 07-12-2018
 */
Ext.define('SDSC.view.community.common.ArticleDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscArticleDialogController',

	requires: [
		'BC.i18n',
		'SDSC.i18n'
	],

	uses: [
		'BC.utils.RequestUtils'
	],

	onShow: function () {
		var me = this,
			vm = me.getViewModel();

		vm.set('articleTextEditing', true);
	},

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

		v.mask(true);
		vm.set('articleTextEditing', false);
		vm.notify();

		params = (forumTopicId)
			? this.createForumArticleITO()
			: this.createNewForumTopicITO();


		if (!params.articleText) {
			Ext.Msg.alert(BC.i18n.text.common.dlg.warning.TITLE, SDSC.i18n.text.KEY71, Ext.emptyFn);
			vm.set('articleTextEditing', true);
			v.unmask();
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
				v.unmask();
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
	},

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
		var v = this.getView();

		this.getViewModel().set('articleTextEditing', false);
		v.hide();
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