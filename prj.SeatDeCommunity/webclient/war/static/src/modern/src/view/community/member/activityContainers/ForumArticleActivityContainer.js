/**
 *
 * @author adam.dressler
 * @since 30.11.2018
 */
Ext.define('SDSC.view.community.member.activityContainers.ForumArticleActivityContainer', {
	extend: 'SDSC.view.community.member.activityContainers.ActivityContainer',
	alias: 'widget.sdscForumArticleActivityContainer',

	requires: [
		'BC.Button',
		'BC.utils.LinkUtils',
		'BC.utils.RequestUtils',
		'SDSC.i18n',
		'SDSC.model.community.forum.ForumArticleInfoModel',
		'SDSC.view.community.common.ArticleDialog'
	],

	updateActivityItem: function (activityItem) {

		if (!this.rendered) {
			this.on({ painted: this.updateActivityItem.bind(this, activityItem), single: true });
			return;
		}

		this.callParent(arguments);

		var titleBox = this.down('#titleBox'),
			snippetBox = this.down('#snippetBox'),

			cCommunityActivityType = SDSC.EnumMetadata.community.CommunityActivityType.constants,

			activityType = activityItem.activityType,
			articleInfo = activityItem.articleInfo || {},
			title = articleInfo.title,
			controller = this.lookupController(),
			forumLinkFn = function () {
				var model = SDSC.model.community.forum.ForumArticleInfoModel
					.create(articleInfo);

				controller.redirectTo(model, true)
			},
			moreFn = this.showMore.bind(this, articleInfo);

		if (activityType === cCommunityActivityType.NEW_FORUM_TOPIC_RESPONSE.name || activityType === cCommunityActivityType.NEW_FORUM_TOPIC_ARTICLE.name) {
			titleBox.hide();
			snippetBox.show();
			snippetBox.setHtml("<span>" + title + '</span>' + '   ' +
				'[' + BC.utils.LinkUtils.generateLink(SDSC.i18n.text.KEY50, moreFn) + '], ' +
				'[' + BC.utils.LinkUtils.generateLink(SDSC.i18n.text.KEY20, forumLinkFn) + ']');
		}
	},

	/**
	 * @param {SDSC.modelGen.community.forum.ForumArticleInfoOTOModel} articleInfo
	 */
	showMore: function (articleInfo) {
		var me = this,
			snippetBox = this.down('#snippetBox'),
			moreBox = this.down('#moreBox'),
			params = {
				articleId: articleInfo.articleId,
				articleContext: SDSC.EnumMetadata.community.ArticleContext.constants.FORUM.name
			};

		snippetBox.hide();

		BC.utils.RequestUtils
			.ajax({
				url: 'article/readArticleItem.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success && result.data) {
					me.addTools(result.data);
					moreBox.setHtml(result.data.text);
					moreBox.show();
				}
			})
			//.always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	/**
	 * @private
	 * @param {SDSC.community.forum.ForumArticleItemOTO} articleItem
	 */
	addTools: function (articleItem) {
		var me = this,
			toolBox = this.down('#toolBox');

		this.forumTopicId = articleItem.forumTopicId;
		this.articleId = articleItem.articleId;

		if (articleItem.articleCreationPermissionLevel === 'ENABLED') {
			if (BC.Button) {
				toolBox.add(
					BC.Button.createButtonNew({
						text: '',
						ui: 'action',
						iconCls: 'fa fa-plus',
						tooltip: SDSC.i18n.text.KEY,
						handler: me.onNewArticleButton.bind(me),
						margin: '0 0 0 10'
					}));
			}
		}
		toolBox.add(
			BC.Button.createButtonNew({
				text: '' + articleItem.likeCount,
				ui: 'action',
				handler: me.onArticleLikeButton.bind(me),
				margin: '0 0 0 10',
				iconCls: 'fa fa-thumbs-up',
				enableToggle: true,
				disabled: (articleItem.articleLikingPermissionLevel !== 'ENABLED')
			})
		);

		toolBox.show();
	},

	/**
	 * @private
	 */
	onNewArticleButton: function () {
		var me = this,
			dlg = Ext.create({
				xtype: 'sdscArticleDialog'
			});

		dlg.lookupViewModel().set('enableAll', false);
		dlg.lookupViewModel().set('isForumDetail', true);
		dlg.lookupViewModel().set('forumTopicId', this.forumTopicId);
		dlg.show();

		dlg.addListener('datachanged', function () {
			me.up().fireEvent('refresh')
		});
	},

	/**
	 * @private
	 * @param {Ext.button.Button} likeButton
	 */
	onArticleLikeButton: function (likeButton) {
		var me = this;

		// this.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'forum/likeArticle.json',
				//tContext: vm.get('tContext'),
				params: { articleId: this.articleId }
			})
			.then(function (result) {
				if (result.success) {
					likeButton.setDisabled(true);
					likeButton.setText(result.data.likeCount);
					// me.setLoading(false);
				}
			})
			.done();
	},

	constructor: function () {
		this.callParent(arguments);
		this.down('#contentContainer').add([
			{
				xtype: 'container',
				itemId: 'titleBox',
				margin: '5 0 0 0',
				hidden: true,
				style: {
					fontSize: '1.5em'
				}
			},
			{
				xtype: 'container',
				itemId: 'snippetBox',
				margin: '5 0 0 0',
				hidden: true
			},
			{
				xtype: 'container',
				itemId: 'toolBox',
				margin: '5 0 0 0',
				hidden: true
			},
			{
				xtype: 'container',
				itemId: 'moreBox',
				margin: '5 0 0 0',
				hidden: true
			}
		]);
	}
});