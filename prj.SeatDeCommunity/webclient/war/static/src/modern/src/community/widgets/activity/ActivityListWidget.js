/**
 * ActivityList Widget
 *
 * @author petr.darbujan
 * @since 23.04.2019
 */
Ext.define('SDSC.community.widgets.activity.ActivityListWidget', {
	extend: 'SDSC.component.widget.AbstractListWidget',
	alias: 'widget.sdscActivityListWidget',

	requires: [
		'SDSC.component.community.activity.ForumArticleActivityItem',
		'SDSC.component.community.activity.GalleryMediaArticleActivityItem',
		'SDSC.component.community.activity.MemberDataActivityItem',
		'SDSC.component.community.activity.NewGalleryActivityItem',
		'SDSC.component.community.activity.NewGalleryMediaActivityItem',
		'SDSC.modelGen.community.forum.ForumCategoryViewOTOModel',
		'SDSC.view.community.common.ArticleDialog',
		'SDSC.view.community.gallery.GalleryMediaArticleDialog',
		// 'SDSC.view.community.member.activityContainers.MemberImageActivityContainer',
		'SDSC.component.community.activity.MemberImageActivityContainer'
	],

	controller: 'sdscActivityListWidgetController',
	viewModel: {
		type: 'sdscActivityListWidgetViewModel'
	},

	constructor: function () {
		this.callParent(arguments);

		switch (this.getWidgetType()) {
			case SDSC.EnumMetadata.view.WidgetType.constants.ACTIVITY_LIST.name:
				this.setTitle(SDSC.i18n.text.NEUESTE_AKTIVITATEN);
				break;
			case SDSC.EnumMetadata.view.WidgetType.constants.MEMBER_ACTIVITY_LIST.name:
				this.setTitle(SDSC.i18n.text.LETZTE_AKTIVITATEN);
				break;

			default:
				this.setTitle('-- Activity list --');
		}
	},

	flex: Ext.ieVersion ? null : 1,

	layout: 'vbox',

	title: 'title',

	config: {
		activityBrowseData: null
	},

	tools: [
		{
			type: 'plus',
			tooltip: SDSC.i18n.text.KEY1,
			hidden: true,
			disabled: true,
			callback: function () {
				var dlg = Ext.create({
					xtype: 'sdscArticleDialog'
				});

				dlg.lookupViewModel().set('enableAll', true);
				dlg.lookupViewModel().set('isForumDetail', false);
				dlg.show();
			},
			bind: {
				hidden: '{!createButtonBehavior.visible}',
				disabled: '{createButtonBehavior.disabled}'
			}
		},
		{
			type: 'refresh',
			tooltip: SDSC.i18n.text.KEY88,
			hidden: true,
			callback: function (panel) {
				panel.fireEvent('refresh', panel);
			}
		}
	],

	bind: {
		widgetStore: '{activityStore}'
	},

	/**
	 * @param {SDSC.community.activity.ForumArticleActivityItemOTO} activityItem
	 * @return {*}
	 */
	getArticleDialog: function (activityItem) {
		var me = this;
		if (!this.articleDialog || (this.articleDialog && this.articleDialog.destroyed)) {
			this.articleDialog = this.add({
				xtype: 'sdscArticleDialog',
				listeners: {
					dataChanged: me.onArticleAdded.bind(me)
				}
			});
		}
		if (activityItem) {
			this.articleDialog.getViewModel().set('enableAll', false);
			this.articleDialog.getViewModel().set('forumTopicId', activityItem.articleInfo.forumTopicId);
		}

		return this.articleDialog;
	},

	/**
	 * @param {SDSC.community.activity.GalleryMediaArticleActivityItemOTO} activityItem
	 * @return {*}
	 */
	getGalleryMediaArticleDialog: function (activityItem) {
		var me = this;
		if (!this.articleDialog || this.articleDialog.isDestroyed) {
			this.articleDialog = this.add({
				xtype: 'sdscGalleryMediaArticleDialog',
				listeners: {
					dataChanged: me.onArticleAdded.bind(me)
				}
			});
		}
		if (activityItem) {
			this.articleDialog.getViewModel().set('galleryMediaArticleId', activityItem.articleInfo.articleId);
			this.articleDialog.getViewModel().set('galleryMediaId', activityItem.articleInfo.galleryMediaId);
		}
		return this.articleDialog;
	},

	onArticleAdded: function () {
		this.getWidgetStore().reload();
	},

	createArticle: function (activityItem) {
		var dlg = (activityItem.activityType === SDSC.EnumMetadata.community.CommunityActivityType.constants.NEW_GALLERY_MEDIA_ARTICLE.name)
				? this.getGalleryMediaArticleDialog(activityItem)
				: this.getArticleDialog(activityItem);

		dlg.show();
	},

	onResponseData: function (store, result) {
		var forumTopicCreationPermissionLevel = SDSC.modelGen.community.forum.ForumCategoryViewOTOModel.metadata.forumTopicCreationPermissionLevel.name;
		this.getViewModel().set(forumTopicCreationPermissionLevel, result.data[forumTopicCreationPermissionLevel])
	},

	getRecordComponent: function (activity) {
		var me = this,
			activity = activity.getData(),
			cCommunityActivityType = SDSC.EnumMetadata.community.CommunityActivityType.constants,
			config = {};

		switch (activity.activityType) {
			case cCommunityActivityType.MEMBER_DATA_UPDATE.name:
				config = {
					xtype: 'sdscMemberDataActivityItem',
					addDetailButton: false
				};
				break;
			case cCommunityActivityType.MEMBER_IMAGE_UPDATE.name:
				config = {
					xtype: 'sdscMemberImageActivityContainer',
					addDetailButton: false
				};
				break;
			case cCommunityActivityType.NEW_MEMBER.name:
				config = {
					xtype: 'sdscMemberDataActivityItem',
					addDetailButton: false
				};
				break;
			case cCommunityActivityType.NEW_FORUM_TOPIC_ARTICLE.name:
				config = {
					xtype: 'sdscForumArticleActivityItem',
					listeners: {
						createarticle: me.createArticle.bind(me)
					}
				};
				break;
			case cCommunityActivityType.NEW_FORUM_TOPIC_RESPONSE.name:
				config = {
					xtype: 'sdscForumArticleActivityItem',
					listeners: {
						createarticle: me.createArticle.bind(me)
					}
				};
				break;
			case cCommunityActivityType.NEW_GALLERY.name:
				config = {
					xtype: 'sdscNewGalleryActivityItem'
				};
				break;
			case cCommunityActivityType.NEW_GALLERY_MEDIA.name:
				config = {
					xtype: 'sdscNewGalleryMediaActivityItem'
				};
				break;
			case cCommunityActivityType.NEW_GALLERY_MEDIA_ARTICLE.name:
				config = {
					xtype: 'sdscGalleryMediaArticleActivityItem',
					listeners: {
						createarticle: me.createArticle.bind(me)
					}
				};
				break;
		}

		config.activityItem = activity;
		config.width = '100%';

		return config
	}
});