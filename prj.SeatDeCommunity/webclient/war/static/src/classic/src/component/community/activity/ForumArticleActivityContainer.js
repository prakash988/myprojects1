/**
 * Forum article activity container.
 *
 * @author jan.milota
 * @since 06.12.2016
 */
Ext.define('SDSC.component.community.activity.ForumArticleActivityContainer', {
	extend: 'SDSC.component.community.activity.ActivityContainer',
	alias: 'widget.sdscForumArticleActivityContainer',

	requires: [
		'SDSC.i18n'
	],

	uses: [
		'BC.component.Button',
		'BC.utils.LinkUtils',
		'BC.utils.RequestUtils',
		'Ext.button.Button',
		'SDSC.modelGen.community.activity.ForumArticleActivityItemOTOModel',
		'SDSC.modelGen.community.forum.ForumArticleInfoOTOModel'
	],

	updateActivityItem: function (activityItem) {

		if (!this.rendered) {
			this.on({ afterrender: this.updateActivityItem.bind(this, activityItem), single: true });
			return;
		}

		this.callParent(arguments);

		var titleBox = this.down('#titleBox'),
			snippetBox = this.down('#snippetBox'),

			mForumArticleActivityItemOTOModel = SDSC.modelGen.community.activity.ForumArticleActivityItemOTOModel.metadata,
			mForumArticleInfoOTOModel = SDSC.modelGen.community.forum.ForumArticleInfoOTOModel.metadata,
			cCommunityActivityType = SDSC.EnumMetadata.community.CommunityActivityType.constants,

			activityType = activityItem.get(mForumArticleActivityItemOTOModel.activityType.name),
			articleInfo = activityItem.getArticleInfo(),
			title = articleInfo.get(mForumArticleInfoOTOModel.title.name),
			controller = this.lookupController(),
			forumLinkFn = controller.redirectTo.bind(controller, articleInfo),
			moreFn = this.showMore.bind(this, articleInfo);


		if (activityType === cCommunityActivityType.NEW_FORUM_TOPIC_RESPONSE.name || activityType === cCommunityActivityType.NEW_FORUM_TOPIC_ARTICLE.name) {
			titleBox.hide();
			snippetBox.show();
			snippetBox.update(title + '   ' +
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
				articleId: articleInfo.get(SDSC.modelGen.community.forum.ForumArticleInfoOTOModel.metadata.articleId.name),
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
					moreBox.update(result.data.text);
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
			toolBox.add(
				BC.component.Button.createButtonNew({
					text: '',
					tooltip: SDSC.i18n.text.KEY,
					handler: me.onNewArticleButton.bind(me),
					margin: '0 0 0 10'
				}));
		}
		toolBox.add(
			{
				xtype: 'button',
				margin: '0 0 0 5',
				iconCls: 'fa fa-thumbs-up',
				enableToggle: true,
				handler: me.onArticleLikeButton.bind(me),
				disabled: (articleItem.articleLikingPermissionLevel !== 'ENABLED'),
				text: '' + articleItem.likeCount
			}
		);
		// {
		// 	xtype: 'button',
		// 	margin: '0 0 0 2',
		// 	text: '',
		// 	iconCls: 'fa fa-flag',
		// 	handler: 'onSendComplaintEmail',
		// 	hidden: true,
		// 	bind: {
		// 		hidden: '{abuseButtonHidden}'
		// 	}
		// }


		toolBox.show();
	},

	/**
	 * @private
	 */
	onNewArticleButton: function () {
		this.fireEvent('createarticle', this.forumTopicId);
	},

	/**
	 * @private
	 * @param {Ext.button.Button} likeButton
	 */
	onArticleLikeButton: function (likeButton) {
		var me = this;

		this.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'forum/likeArticle.json',
				//tContext: vm.get('tContext'),
				params: { forumArticleId: this.articleId }
			})
			.then(function (result) {
				if (result.success) {
					likeButton.setDisabled(true);
					likeButton.setText(result.data.likeCount);
					me.setLoading(false);
				}
			})
			.done();
	},


	initComponent: function () {

		this.callParent(arguments);

		this.down('#contentContainer').add([
			{
				xtype: 'box',
				itemId: 'titleBox',
				margin: '5 0 0 0',
				hidden: true,
				style: {
					fontSize: '1.5em'
				}
			},
			{
				xtype: 'box',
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
				xtype: 'box',
				itemId: 'moreBox',
				margin: '5 0 0 0',
				hidden: true
			}
		]);
	}
})
;
