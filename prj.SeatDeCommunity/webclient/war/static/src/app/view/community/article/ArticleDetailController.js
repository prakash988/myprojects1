/**
 * Article detail controller.
 *
 * @author jan.milota
 * @since 26.10.2016
 */
Ext.define('SDSC.view.community.article.ArticleDetailController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscArticleDetailController',

	requires: [
		'SDSC.modelGen.community.article.ArticleInfoOTOModel'
	],

	uses: [
		'BC.EnumMetadata',
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'SDSC.modelGen.community.member.MemberExtendedInfoOTOModel'
	],

	init: function () {
		var vm = this.getViewModel();
		vm.bind('{articleData}', function (val) {
			if (val) {
				var proxy = val.getProxy();
				if (proxy.isContextAware) {
					proxy.setTContext(vm.get('tContext'));
				}
			}
		});
	},

	onRefresh: function () {

		var v = this.getView(),
			vm = this.getViewModel(),
			articleData = vm.get('articleData');

		v.setLoading();

		return articleData
			.load({ params: { articleContext: vm.get('articleContext') } })
			.then(null)
			.always(v.setLoading.bind(v, false));
	},

	onMemberLinkClick: function () {
		var vm = this.getViewModel(),
			author = vm.get('articleData').getAuthor(),
			memberViewPermissionLevel = author.get(SDSC.modelGen.community.member.MemberExtendedInfoOTOModel.metadata.memberViewingPermissionLevel.name);

		if (memberViewPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			this.redirectTo(this.getViewModel().get('articleData').getAuthor(), false);
		}
	},

	onEditorChange: function (cmp, ev) {
		var args = ['editorChanged'],
			v = this.getView();
		Array.prototype.push.apply(args, Array.prototype.slice.call(arguments));
		v.fireEvent.apply(v, args);
	},

	onEdit: function () {
		var articleData = this.getViewModel().get('articleData');
		articleData.beginEdit();
	},

	onDelete: function () {

		var me = this,
			vm = this.getViewModel();

		BC.utils.MessageUtils.showDeleteConfirmation(function (choice) {
			if (choice === 'yes') {
				var v = me.getView();
				v.setLoading();
				vm.get('articleData')
					.erase({ params: { articleContext: vm.get('articleContext') } })
					.then(function (result) {
						if (result.success) {
							v.destroy();
						}
					})
					.done();
			}
		});
	},

	onSave: function () {

		var vm = this.getViewModel(),
			articleData = vm.get('articleData');

		this.getView().setLoading();

		articleData.endEdit();
		vm.notify();

		articleData
			.save({ params: { articleContext: vm.get('articleContext') } })
			.then(this.onRefresh.bind(this))
			.done();
	},

	onCancel: function () {
		var vm = this.getViewModel(),
			articleData = vm.get('articleData');
		this.getView().setLoading();
		articleData.cancelEdit();
		vm.notify();
		this.onRefresh().done();
	},

	onArticleLike: function () {

		var vm = this.getViewModel(),
			v = this.getView();

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'forum/likeArticle.json',
				tContext: vm.get('tContext'),
				params: { forumArticleId: vm.get('articleData').getId() }
			})
			.then(this.onRefresh.bind(this))
			.done();
	},

	onQuote: function () {
		var vm = this.getViewModel(),
			articleData = vm.get('articleData'),
			mArticleInfoOTOModel = SDSC.modelGen.community.article.ArticleInfoOTOModel.metadata;
		this.fireViewEvent('quote',
			vm.get('textSelection'),
			vm.get('author'),
			articleData.get(mArticleInfoOTOModel.changedAt.name) || articleData.get(mArticleInfoOTOModel.createdAt.name)
		);
	},

	/**
	 * @param {Ext.button.Button} btn
	 */
	onSendComplaintEmail: function (btn) {

		var vm = this.getViewModel(),
			articleData = vm.get('articleData');

		btn.setIconCls('fa fa-spinner fa-pulse');

		BC.utils.RequestUtils
			.ajax({
				url: 'forum/readForumArticleComplaintEmail.json',
				tContext: vm.get('tContext'),
				params: {
					forumArticleId: articleData.getId()
				}
			})
			.then(function (result) {
				/** @type {SDSC.community.forum.ForumArticleComplaintEmailOTO} */
				var data = result.data;
				if (result.success && data) {
					location.href = 'mailto:' + data.to +
						'?subject=' + encodeURIComponent(data.subject) +
						'&body=' + encodeURIComponent(data.body);
				}
			})
			.always(btn.setIconCls.bind(btn, 'fa fa-flag'))
			.done();
	}
});