/**
 *
 * @author adam.dressler
 * @since 30.11.2018
 */
Ext.define('SDSC.view.community.member.activityContainers.ActivityContainer', {
	extend: 'Ext.Container',
	alias: 'widget.sdscActivityContainer',

	cls: 'default-margin',

	requires: [
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'SDSC.model.community.member.MemberInfoModel',
		'SDSC.view.component.ImageBox'
	],

	listeners: {},

	uses: [
		'BC.EnumMetadata',
		'BC.utils.ComponentConstants',
		'BC.utils.DateUtils'
	],

	config: {
		/**
		 * @cfg {SDSC.model.community.activity.ForumArticleActivityItemModel}
		 */
		activityItem: undefined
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

	getPrevImageBox: function() {
		return (this.memberPrevImageBox)
			? this.memberPrevImageBox
			: this.memberPrevImageBox = this.down('#memberPrevImageBox');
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

	updateActivityItem: function (activityItem) {
		if (!this.rendered) {
			this.on({ painted: this.updateActivityItem.bind(this, activityItem), single: true });
			return;
		}

		//var imageBox = this.getMemberImageBox(), //this.down('#memberImageBox'),
		var	textBox = this.down('#textBox');
		//var	member = activityItem.member;

		this.updateMember(activityItem.member);

		// if (member) {
		// 	imageBox.setImageId(member.memberImageId);
		//
		// 	if (member.memberViewingPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
		// 		imageBox.setStyle({
		// 			cursor: 'pointer'
		// 		});
		// 	} else {
		// 		imageBox.setStyle({
		// 			cursor: 'auto'
		// 		});
		// 	}
		// }

		textBox.setHtml(
			"<span>" + BC.utils.DateUtils.formatDate(
			activityItem.activityAt,
			BC.utils.ComponentConstants.dateFormat.dateTimeWithoutSeconds
			) + ' Uhr' + '</span>' + '<br/>' + "<span class = 'activity-text-dark-grey'>" + activityItem.text + '</span>'
		);
	},

	onMemberImageClick: function () {
		var activityItem = this.getActivityItem();

		var model = SDSC.model.community.member.MemberInfoModel.create(activityItem.member);

		if (activityItem && activityItem.member.memberViewingPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			this.lookupController().redirectTo(model, true);
		}
	},


	defaultListenerScope: true,

	layout: {
		type: 'hbox',
		align: 'top'
	},

	items: [{
		xtype: 'sdscImageBox',
		itemId: 'memberImageBox',

		imageSize: 50,
		listeners: {
			click: 'onMemberImageClick',
			element: 'bodyElement'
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
			xtype: 'container',
			itemId: 'textBox'
		}, {
			xtype: 'sdscImageBox',
			itemId: 'memberPrevImageBox',
			imageSize: 50
		}]
	}]
});