/**
 * Activity container.
 *
 * @author jan.milota
 * @since 07.12.2016
 */
Ext.define('SDSC.component.community.activity.ActivityContainer', {
	extend: 'Ext.Container',
	alias: 'widget.sdscActivityContainer',

	requires: [
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'SDSC.component.community.member.MemberImageBox'
	],

	uses: [
		'BC.EnumMetadata',
		'BC.utils.ComponentConstants',
		'BC.utils.DateUtils',
		'SDSC.modelGen.community.activity.CommunityActivityItemOTOModel',
		'SDSC.modelGen.community.member.MemberInfoOTOModel'
	],


	config: {
		/**
		 * @cfg {SDSC.model.community.activity.ForumArticleActivityItemModel}
		 */
		activityItem: undefined
	},

	updateActivityItem: function (activityItem) {

		if (!this.rendered) {
			this.on({ afterrender: this.updateActivityItem.bind(this, activityItem), single: true });
			return;
		}

		var imageBox = this.down('#memberImageBox'),
			textBox = this.down('#textBox'),
			mMemberInfoOTOModel = SDSC.modelGen.community.member.MemberInfoOTOModel.metadata,
			mCommunityActivityItemOTOModel = SDSC.modelGen.community.activity.CommunityActivityItemOTOModel.metadata,
			member = activityItem.getMember();


		imageBox.setMemberImageId(member.get(mMemberInfoOTOModel.memberImageId.name));

		if (member.get(mMemberInfoOTOModel.memberViewingPermissionLevel.name) === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			imageBox.setStyle({
				cursor: 'pointer'
			});
		} else {
			imageBox.setStyle({
				cursor: 'auto'
			});
		}


		textBox.update(
			BC.utils.DateUtils.formatDate(
				activityItem.get(mCommunityActivityItemOTOModel.activityAt.name),
				BC.utils.ComponentConstants.dateFormat.dateTimeWithoutSeconds
			) + '<br/><b>' + activityItem.get(mCommunityActivityItemOTOModel.text.name) + '</b>'
		);
	},

	onMemberImageClick: function () {
		var activityItem = this.getActivityItem(),
			mMemberInfoOTOModel = SDSC.modelGen.community.member.MemberInfoOTOModel.metadata;

		if (activityItem && activityItem.getMember().get(mMemberInfoOTOModel.memberViewingPermissionLevel.name) === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			this.lookupController().redirectTo(activityItem.getMember(), false);
		}
	},

	defaultListenerScope: true,

	layout: {
		type: 'hbox',
		align: 'top'
	},

	items: [{

		xtype: 'sdscMemberImageBox',
		itemId: 'memberImageBox',
		imageSize: 50,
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
		items: [{
			xtype: 'box',
			itemId: 'textBox'
		}]
	}]
});