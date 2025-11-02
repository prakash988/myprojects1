/**
 * AbstractActivityItem
 *
 * @author petr.darbujan
 * @since 23.04.2019
 */
Ext.define('SDSC.component.community.activity.AbstractActivityItem', {
	extend: 'Ext.Container',
	alias: 'widget.sdscAbstractActivityItem',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.RequestUtils',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'SDSC.component.CircleIconButton',
		'SDSC.i18n',
		'SDSC.model.community.member.MemberInfoModel',
		'SDSC.view.component.ImageBox'
	],

	uses: [
		'BC.EnumMetadata',
		'BC.utils.ComponentConstants',
		'BC.utils.DateUtils'
	],

	config: {
		/**
		 * @cfg {SDSC.model.community.activity.ForumArticleActivityItemModel}
		 */
		activityItem: undefined,

		activityTypedContent: null,

		addDetailButton: true
	},

	cls: 'activity-item',

	updateActivityItem: function (activityItem) {
		if (!this.rendered) {
			// if(console){
			// 	console.log('sdscAbstractActivityItem not rendered check');
			// }
			// this.on({ painted: this.updateActivityItem.bind(this, activityItem), single: true });
			// return;
		}

		this.updateMember(activityItem.member);
		this.getTextBox().setHtml(
			"<span>" + BC.utils.DateUtils.formatDate(activityItem.activityAt, BC.utils.ComponentConstants.dateFormat.dateTimeWithoutSeconds) + ' Uhr' + '</span><br/>' +
			"<span class = 'activity-text-dark-grey'>" + activityItem.text + '</span><br/>'
		);

		this.add(this.getSectionSeparatorConfig());
		this.add(this.getActivityTypedContent(activityItem));
		this.addItemSeparator();
	},

	updateAddDetailButton: function (addDetailButton) {
		if (addDetailButton) {
			this.down('#activityDetailButtonContainer').add({
				xtype: 'sdscCircleIconButton',
				handler: 'onButtonDetailClick',
				itemId: 'activityDetailButton',
				ui: 'white'
			})
		}
	},

	getMemberImageBox: function () {
		return (this.memberImageBox)
			? this.memberImageBox
			: this.memberImageBox = this.down('#memberImageBox');
	},

	getContentContainer: function () {
		return (this.contentContainer)
			? this.contentContainer
			: this.contentContainer = this.down('#contentContainer');
	},

	getTextBox: function () {
		return (this.textBox)
			? this.textBox
			: this.textBox = this.down('#textBox');
	},

	/**
	 * @param {SDSC.community.member.MemberInfoOTO} member
	 */
	updateMember: function (member) {
		var box = this.getMemberImageBox();
		if (member) {
			box.setImageId(member.memberImageId);

			(member.memberViewingPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name)
				? box.setStyle({ cursor: 'pointer' })
				: box.setStyle({ cursor: 'auto' });
		}
	},

	/**
	 *
	 * @param {SDSC.community.activity.ForumArticleActivityItemOTO|GalleryMediaArticleActivityItemOTO}activityItem
	 */
	getToolbarConfig: function (activityItem) {
		return {
			xtype: 'container',
			cls: 'default-margin',
			layout: 'hbox',
			items: [
				{
					xtype: 'sdscCircleIconButton',
					ui: 'like',
					text: SDSC.i18n.text.LIKE + ' ' + activityItem.likeCount,
					iconCls: 'base-font-size x-fas fa-thumbs-up',
					handler: 'onArticleLikeClick',
					cls: 'default-button-margin-right',
					disabled: !BC.utils.BehaviorUtils.isEnabled(activityItem.articleLikingPermissionLevel),
					width: 'undefined'
				},
				{
					xtype: 'sdscCircleIconButton',
					ui: 'white',
					text: SDSC.i18n.text.KEY,
					iconCls: 'base-font-size x-far fa-comment-plus',
					cls: 'default-button-margin-right',
					handler: 'onCreateCommentClick',
					width: 'undefined'
				}

			]
		};
	},

	onMemberImageClick: function () {
		var activityItem = this.getActivityItem();

		if (activityItem && activityItem.member.memberViewingPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			var model = SDSC.model.community.member.MemberInfoModel.create(activityItem.member);
			this.lookupController().redirectTo(model, true);
		}
	},

	onButtonDetailClick: function () {

	},

	getSectionSeparatorConfig: function () {
		return {
			xtype: 'component',
			cls: 'section-separator'
		}
	},

	addItemSeparator: function () {
		this.add({
			xtype: 'component',
			cls: 'item-separator'
		});
	},


	defaultListenerScope: true,

	flex: 1,

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	items: [
		{
			xtype: 'container',
			cls: 'default-margin',
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			items: [
				{
					xtype: 'sdscImageBox',
					itemId: 'memberImageBox',
					margin: '0 15 0 0',
					imageSize: 50,
					listeners: {
						click: 'onMemberImageClick',
						element: 'bodyElement'
					}
				},
				{
					xtype: 'component',
					itemId: 'textBox',
					flex: { grow: 1, shrink: 1 }
				},
				{
					xtype: 'container',
					itemId: 'activityDetailButtonContainer'
				}
			]
		}
	],

	/**
	 * @param {Ext.Button} likeButton
	 */
	onArticleLikeClick: function (likeButton) {
		var //v = this.getView(),
			activityItem = this.getActivityItem(),
			controllerName = (activityItem.activityType === 'NEW_GALLERY_MEDIA_ARTICLE')
				? 'gallery'
				: 'forum';

		//v.mask();

		BC.utils.RequestUtils
			.ajax({
				url: controllerName + '/likeArticle.json',
				//tContext: vm.get('tContext'),
				params: { articleId: activityItem.articleInfo.articleId }
			})
			.then(function (result) {
				if (result.success) {
					likeButton.setDisabled(true);
					likeButton.setText(SDSC.i18n.text.LIKE + ' ' + result.data.likeCount);
					//v.unmask();
				}
			})
			.done();
	},

	onCreateCommentClick: function () {
		this.fireEvent('createarticle', this.getActivityItem());
	}
});