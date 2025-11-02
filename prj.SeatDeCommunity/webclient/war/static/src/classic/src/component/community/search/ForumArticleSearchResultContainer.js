/**
 * Search result container
 *
 * @author simon.kohout
 * @since 29.05.2017
 */
Ext.define('SDSC.component.community.search.ForumArticleSearchResultContainer', {
	extend: 'Ext.Container',
	alias: 'widget.sdscForumArticleSearchResultContainer',

	requires: [
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'SDSC.component.community.forum.ForumBreadcrumbs',
		'SDSC.component.community.member.MemberImageBox',
		'SDSC.modelGen.community.member.MemberInfoOTOModel'
	],

	uses: [
		'BC.EnumMetadata',
		'BC.utils.ComponentConstants',
		'BC.utils.DateUtils',
		'BC.utils.LinkUtils',
		'SDSC.i18n',
		'SDSC.modelGen.community.forum.ForumArticleSearchResultItemOTOModel'
	],

	config: {
		/**
		 * @cfg {SDSC.model.community.forum.ForumArticleSearchResultItemModel}
		 */
		forumArticleSearchResultItem: undefined
	},

	/**
	 *
	 * @param {SDSC.community.forum.ForumArticleSearchResultItemOTO} forumArticleSearchResultItem
	 */
	updateForumArticleSearchResultItem: function (forumArticleSearchResultItem) {

		if (!this.rendered) {
			this.on({ afterrender: this.updateForumArticleSearchResultItem.bind(this, forumArticleSearchResultItem), single: true });
			return;
		}

		var imageBox = this.down('#memberImageBox'),
			textBox = this.down('#textBox'),
			forumBreadcrumbs = this.down('#forumBreadcrumbs'),
			snippetBox = this.down('#snippetBox'),
			author = forumArticleSearchResultItem.getAuthor(),
			mMemberInfoOTOModel = SDSC.modelGen.community.member.MemberInfoOTOModel.metadata;

		imageBox.setMemberImageId(author.get(mMemberInfoOTOModel.memberImageId.name));
		forumBreadcrumbs.setForum(forumArticleSearchResultItem.getForum());
		forumBreadcrumbs.setCategory(forumArticleSearchResultItem.getForumCategory());
		forumBreadcrumbs.setTopic(forumArticleSearchResultItem.getForumTopic());

		textBox.update(this.resolveTitle(forumArticleSearchResultItem));
		snippetBox.update(this.resolveText(forumArticleSearchResultItem));
	},

	/**
	 *
	 * @param {SDSC.model.community.forum.ForumArticleSearchResultItemModel} forumArticleSearchResultItem
	 */
	resolveTitle: function (forumArticleSearchResultItem) {

		/**
		 * @type {SDSC.model.community.member.MemberInfoModel} author
		 */
		var author = forumArticleSearchResultItem.getAuthor(),
			displayName = author.get(SDSC.modelGen.community.member.MemberInfoOTOModel.metadata.displayName.name),
			viewMemberPermissionLevel = author.get(SDSC.modelGen.community.member.MemberInfoOTOModel.metadata.memberViewingPermissionLevel.name),
			text = "";

		text += SDSC.i18n.text.KEY17;
		text += " ";

		if (viewMemberPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			text += BC.utils.LinkUtils.generateLink(
				displayName,
				this.lookupController().redirectTo.bind(null, author));
		} else {
			text += displayName;
		}

		text += " ";
		text += SDSC.i18n.text.KEY30;
		text += " ";
		text += BC.utils.DateUtils.formatDate(
			forumArticleSearchResultItem.get(SDSC.modelGen.community.forum.ForumArticleSearchResultItemOTOModel.metadata.createdAt.name),
			BC.utils.ComponentConstants.dateFormat.dateTimeWithoutSeconds
		);

		return text;

	},

	/**
	 *
	 * @param {SDSC.model.community.forum.ForumArticleSearchResultItemModel} forumArticleSearchResultItem
	 */
	resolveText: function (forumArticleSearchResultItem) {
		var text = '';
		text += forumArticleSearchResultItem.get(SDSC.modelGen.community.forum.ForumArticleSearchResultItemOTOModel.metadata.text.name);
		text += ' [ ';
		text += BC.utils.LinkUtils.generateLink(
			SDSC.i18n.text.KEY50,
			this.lookupController().redirectTo.bind(null, forumArticleSearchResultItem));
		text += ' ] <br>';

		return text;
	},

	onMemberImageClick: function () {

		var forumArticleSearchResultItem = this.getForumArticleSearchResultItem();
		if (forumArticleSearchResultItem) {
			this.lookupController().redirectTo(forumArticleSearchResultItem.getAuthor(), false);
		}
	},
	defaultListenerScope: true,

	layout: {
		type: 'hbox',
		align: 'top'
	},
	margin: '10 0 0 10',

	items: [{
		xtype: 'sdscMemberImageBox',
		itemId: 'memberImageBox',
		imageSize: 50,
		style: {
			cursor: 'pointer'
		},
		listeners: {
			click: 'onMemberImageClick',
			element: 'el'
		}
	}, {
		xtype: 'container',
		flex: 1,
		margin: '0 0 0 15',
		itemId: 'contentContainer',
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		items: [
			{
				xtype: 'sdscForumBreadcrumbs',
				itemId: 'forumBreadcrumbs'
			}, {
				xtype: 'box',
				itemId: 'textBox',
				margin: '5 0 0 0'
			}, {
				xtype: 'box',
				cls: 'search_snippet',
				itemId: 'snippetBox',
				margin: '5 0 0 0'
			}]
	}]
});
