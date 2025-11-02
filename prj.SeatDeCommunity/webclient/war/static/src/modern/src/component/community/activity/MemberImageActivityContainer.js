/**
 * TODO - add description
 *
 * @author adam.dressler
 * @since 30.11.2018
 */
Ext.define('SDSC.component.community.activity.MemberImageActivityContainer', {
	extend: 'SDSC.component.community.activity.AbstractActivityItem',
	alias: 'widget.sdscMemberImageActivityContainer',

	/**
	 *
	 * @param {SDSC.community.activity.MemberImageActivityItemOTO} activityItem
	 */
	updateActivityItem: function (activityItem) {
		this.callParent(arguments);
		this.down('#newMemberImageBox') || this.add({
			xtype: 'container',
			cls: 'image-activity-margin',
			layout: {
				type: 'hbox',
				align: 'stretch',
				pack: 'center'
			},
			items: [
				{
					xtype: 'sdscImageBox',
					itemId: 'newMemberImageBox',
					flex: 1,
					imageSize: 50
				}
			]
		});

		var box = this.down('#newMemberImageBox');

		if (activityItem && activityItem.memberImageId && box) {
			box.setImageId(activityItem.memberImageId);
		}
	}
});