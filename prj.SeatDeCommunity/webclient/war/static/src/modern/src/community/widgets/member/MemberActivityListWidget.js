/**
 *
 * @author adam.dressler
 * @since 28.11.2018
 */
Ext.define('SDSC.community.widgets.member.MemberActivityListWidget', {
	extend: 'SDSC.component.widget.AbstractListWidget',
	alias: 'widget.sdscMemberActivityListWidget',

	requires: [
		'SDSC.component.community.activity.MemberImageActivityContainer',
		'SDSC.modelGen.community.forum.ForumCategoryViewOTOModel',
		'SDSC.view.community.common.ArticleDialog',
		'SDSC.view.community.member.activityContainers.ForumArticleActivityContainer',
		'SDSC.view.community.member.activityContainers.ForumArticleActivityContainer',
		'SDSC.view.community.member.activityContainers.MemberActivityContainer',
		'SDSC.view.community.member.activityContainers.NewGalleryActivityContainer',
		'SDSC.view.community.member.activityContainers.NewGalleryMediaActivityContainer'
	],

	flex: Ext.ieVersion ? null : 1,
	layout: 'vbox',

	title: 'title',

	cls: 'widget-panel sdsc-activity-list-widget',

	items: [
		{
			xtype: 'container',
			cls: 'list-item-container',
			layout: {
				type: 'vbox'
			}
		}
	],

	config: {
		activityBrowseData: null
	},

	tools: [
		{
			type: 'plus',
			tooltip: SDSC.i18n.text.KEY1,
			hidden: true,
			disabled: true,
			ui: 'white',
			//cls: 'circle-icon-tool-button',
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
			ui: 'white',
			callback: function (panel) {
				panel.fireEvent('refresh', panel);
			}
		}
	],

	bind: {
		widgetStore: '{activityStore}'
	},

	articleDialogCfg: {
		xtype: 'sdscArticleDialog'
	},

	getArticleDialog: function () {
		if (!this.articleDialog || (this.articleDialog && this.articleDialog.destroyed)) {
			this.articleDialog = this.add(this.articleDialogCfg);
		}

		return this.articleDialog;
	},

	lazyItems: [
		{ xtype: "sdscArticleDialog", lazyConfigName: 'articleDialog' }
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

	createArticle: function () {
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
				config = { xtype: 'sdscMemberActivityContainer' };
				break;
			case cCommunityActivityType.MEMBER_IMAGE_UPDATE.name:
				config = { xtype: 'sdscMemberImageActivityContainer' };
				break;
			case cCommunityActivityType.NEW_MEMBER.name:
				config = { xtype: 'sdscMemberActivityContainer' };
				break;
			case cCommunityActivityType.NEW_FORUM_TOPIC_ARTICLE.name:
				config = {
					xtype: 'sdscForumArticleActivityContainer',
					listeners: {
						createarticle: me.createArticle.bind(me)
					}
				};
				break;
			case cCommunityActivityType.NEW_FORUM_TOPIC_RESPONSE.name:
				config = {
					xtype: 'sdscForumArticleActivityContainer',
					listeners: {
						createarticle: me.createArticle.bind(me)
					}
				};
				break;
			case cCommunityActivityType.NEW_GALLERY.name:
				config = { xtype: 'sdscNewGalleryActivityContainer' };
				break;
			case cCommunityActivityType.NEW_GALLERY_MEDIA.name:
				// not implemented now, stopped by Simon Karl
				config = { xtype: 'sdscNewGalleryMediaActivityContainer' };
				break;
			case cCommunityActivityType.NEW_GALLERY_MEDIA_ARTICLE.name:
				config = { xtype: 'sdscMemberActivityContainer' };
				break;
		}

		config.margin = 10;
		config.activityItem = activity;

		return config
	}
});
