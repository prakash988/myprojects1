/**
 * Activity list widget
 *
 * @author jan.milota
 * @since 07.12.2016
 */
Ext.define('SDSC.component.community.activity.ActivityListWidget', {
	extend: 'SDSC.component.common.AbstractListWidget',
	alias: 'widget.sdscActivityListWidget',

	mixins: ['Ext.util.StoreHolder'],

	uses: [
		'BC.EnumMetadata',
		'SDSC.component.community.activity.ForumArticleActivityContainer',
		'SDSC.component.community.activity.MemberActivityContainer',
		'SDSC.component.community.activity.MemberImageActivityContainer',
		'SDSC.modelGen.community.activity.CommunityActivityItemOTOModel',
		'SDSC.view.community.common.ArticleDialog'
	],

	bodyPadding: 10,

	tools: [
		{
			type: 'plus',
			tooltip: SDSC.i18n.text.KEY1,
			callback: function (panel) {
				panel.createTopic();
			}
		},
		{
			type: 'refresh',
			tooltip: SDSC.i18n.text.KEY88,
			callback: function (panel) {
				panel.fireEvent('refresh', panel);
			}
		}
	],

	/**
	 *
	 * @param {Ext.data.Model} activityRecord
	 * @returns {Object} component's config
	 */
	getRecordComponent: function (activityRecord) {
		var me = this;

		var cCommunityActivityType = SDSC.EnumMetadata.community.CommunityActivityType.constants,
			config;

		switch (activityRecord.get(SDSC.modelGen.community.activity.CommunityActivityItemOTOModel.metadata.activityType.name)) {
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
						createarticle: this.createArticle.bind(me)
					}
				};
				break;
			case cCommunityActivityType.NEW_FORUM_TOPIC_RESPONSE.name:
				config = {
					xtype: 'sdscForumArticleActivityContainer',
					listeners: {
						createarticle: this.createArticle.bind(me)
					}
				};
				break;
		}

		config = config || {};
		config.margin = 10;
		config.activityItem = activityRecord;
		return config;
	},

	/**
	 * @private
	 */
	createTopic: function () {
		/**
		 * @type {SDSC.view.community.common.ArticleDialog}
		 */
		var d = this.getArticleDialog();
		d.init(null);
		d.show();
	},

	/**
	 * @private
	 * @param {string} forumTopicId
	 */
	createArticle: function (forumTopicId) {
		/**
		 * @type {SDSC.view.community.common.ArticleDialog}
		 */
		var d = this.getArticleDialog();
		d.init(forumTopicId);
		d.show();
	},


	/**
	 * @private
	 * @returns {SDSC.view.community.common.ArticleDialog}
	 */
	getArticleDialog: function () {
		var me = this;
		var view = this.up('component[isTab]');  // parent will be tabPanel to the dialog would be centered on the screen
		if (!view) {
			throw 'The ActivityListWidget has to have "view"-parent !';
		}

		if (!view.__articleDialog || view.__articleDialog.destroyed) {
			view.__articleDialog = view.add({
				xtype: 'sdscArticleDialog',
				listeners: {
					datachanged: me.onNewArticle.bind(me)
				}
			});
		}

		return view.__articleDialog;
	},

	onNewArticle: function () {
		this.fireEvent('refresh', this);
	},

	destroy: function () {
		var view = this.up('component[isTab]');  // parent will tabPanel to the dialog would be centered on the screen
		//HPTASK PDA please check this condition
		if (view && view.__articleDialog && !view.__articleDialog.destroyed) {
			view.__articleDialog.destroy();
		}
		this.callParent([arguments]);
	},

	/**
	 * @param {BC.data.Store} store
	 */
	onBindStore: function (store) {
		var me = this;
		store.on('responsedata',
			/**
			 * @param {BC.data.Store} store
			 * @param {SDSC.community.activity.CommunityActivityBrowseViewOTO} data.data
			 */
			function (store, data) {
				me.tools['plus'].setHidden(data.data.forumTopicCreationPermissionLevel !== BC.EnumMetadata.permissionLevel.constants.ENABLED.name);
			});
	}
});
