/**
 * Member image activity container.
 *
 * @author jan.milota
 * @since 07.12.2016
 */
Ext.define('SDSC.component.community.activity.MemberImageActivityContainer', {
	extend: 'SDSC.component.community.activity.ActivityContainer',
	alias: 'widget.sdscMemberImageActivityContainer',

	requires: [
		'SDSC.modelGen.community.activity.MemberImageActivityItemOTOModel'
	],

	config: {
		/**
		 * @cfg {SDSC.model.community.activity.MemberImageActivityItemModel}
		 */
		activityItem: undefined
	},

	updateActivityItem: function (activityItem) {

		if (!this.rendered) {
			this.on({ afterrender: this.updateActivityItem.bind(this, activityItem), single: true });
			return;
		}

		this.callParent(arguments);

		var newImageBox = this.down('#newImageBox'),
			mMemberImageActivityItemOTOModel = SDSC.modelGen.community.activity.MemberImageActivityItemOTOModel.metadata;

		newImageBox.setMemberImageId(activityItem.get(mMemberImageActivityItemOTOModel.memberImageId.name));
	},

	initComponent: function () {

		this.callParent(arguments);

		this.down('#contentContainer').add({
			xtype: 'sdscMemberImageBox',
			itemId: 'newImageBox',
			imageSize: 80,
			margin: '5 0 0 0'
		});
	}
});