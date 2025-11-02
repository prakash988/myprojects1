/**
 *
 * @author adam.dressler
 * @since 17.12.2018
 */
Ext.define('SDSC.view.community.article.ArticleDetailController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscArticleDetailController',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.ComponentConstants',
		'BC.utils.DateUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'SDSC.i18n',
		'SDSC.modelGen.community.member.MemberInfoOTOModel'
	],

	onRefresh: function () {
		var v = this.getView(),
			vm = this.getViewModel(),
			articleData = vm.get('article');

		v.setMasked(true);

		return articleData
			.load({ params: { articleContext: vm.get('article.context') } })
			.then(null)
			.always(v.setMasked.bind(v, false));
	},

	onArticleLike: function () {
		var vm = this.getViewModel(),
			v = this.getView();

		v.setMasked(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'article/likeArticle.json',
				tContext: vm.get('tContext'),
				params: {
					articleId: vm.get('article').getId(),
					articleContext: vm.get('article.context')
				}
			})
			.then(this.onRefresh.bind(this))
			.done();
	},

	onSendComplaintEmail: function (btn) {
		var vm = this.getViewModel();

		btn.setIconCls('fa fa-spinner fa-pulse');

		BC.utils.RequestUtils
			.ajax({
				url: 'article/readArticleComplaintEmail.json',
				tContext: vm.get('tContext'),
				params: {
					articleId: vm.get('article').getId(),
					articleContext: vm.get('article.context')
				}
			})
			.then(function (result) {
				/** @type {SDSC.community.common.ContentComplaintEmailOTO} */
				var data = result.data;
				if (result.success && data) {
					location.href = 'mailto:' + data.to +
						'?subject=' + encodeURIComponent(data.subject) +
						'&body=' + encodeURIComponent(data.body);
				}
			})
			.always(btn.setIconCls.bind(btn, 'fa fa-flag'))
			.done();
	},

	onDelete: function () {
		var v = this.getView(),
			vm = this.getViewModel(),
			article = vm.get('article');

		BC.utils.MessageUtils.showDeleteConfirmation(function (choice) {
			if (choice === 'yes') {
				v.mask(true);
				vm.get('article')
					.erase({ params: { articleContext: vm.get('article.context') } })
					.then(function (result) {
						if (result.success) {
							if (v.hasListener("articleDeletion")) {
								v.fireEvent('articleDeletion', v, article);
							} else {
								v.destroy();
							}
						}
						v.unmask();
					})
					.done();
			}
		});
	},

	onEditorChange: function (cmp, ev) {
		var args = ['editorChanged'],
			v = this.getView();

		Array.prototype.push.apply(args, Array.prototype.slice.call(arguments));
		v.fireEvent.apply(v, args);
	},

	onEdit: function () {
		var articleData = this.getViewModel().get('article');
		articleData.beginEdit();
	},

	onSave: function () {
		var v = this.getView(),
			vm = this.getViewModel(),
			articleData = vm.get('article');

		v.setMasked(true);
		articleData.endEdit();
		vm.notify();

		articleData
			.save({ params: { articleContext: vm.get('article.context') } })
			.then(this.onRefresh.bind(this))
			.done();
	},

	onCancel: function () {
		var v = this.getView(),
			vm = this.getViewModel(),
			articleData = vm.get('article');

		v.setMasked(true);
		articleData.cancelEdit();
		vm.notify();
		this.onRefresh().done();
	},

	onQuote: function () {
		var vm = this.getViewModel(),
			v = this.getView(),
			selectedText = vm.get('textSelection'),
			changeDate = vm.get('article.changedAt') || vm.get('article.createdAt'),
			author = vm.get('article').getAuthor(),
			mMemberInfoOTOModel = SDSC.modelGen.community.member.MemberInfoOTOModel.metadata,
			newArticleText;

		if (vm.get('article.articleCreationPermissionLevel') !== BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			BC.utils.MessageUtils.showWarning(SDSC.i18n.text.KEY55);
			return;
		}

		newArticleText = '<a href="#' + author.toUrl() + '">' + author.get(mMemberInfoOTOModel.displayName.name) + '</a> ' + SDSC.i18n.text.KEY48 + ' ' +
			BC.utils.DateUtils.formatDate(changeDate, BC.utils.ComponentConstants.dateFormat.dateTimeWithoutSeconds) + ':' +
			'<blockquote>' + (selectedText || '').replace(/(?:\r\n|\r|\n)/g, '<br/>') + '</blockquote>';


		v.fireEvent('articleReplyPrepared',
			v,
			newArticleText
		);

	}
});