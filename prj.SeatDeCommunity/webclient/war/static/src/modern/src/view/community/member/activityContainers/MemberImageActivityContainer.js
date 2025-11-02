// /**
//  * TODO - add description
//  *
//  * @author adam.dressler
//  * @since 30.11.2018
//  */
// Ext.define('SDSC.view.community.member.activityContainers.MemberImageActivityContainer', {
// 	extend: 'SDSC.view.community.member.activityContainers.ActivityContainer',
// 	alias: 'widget.sdscMemberImageActivityContainer',
//
// 	/**
// 	 *
// 	 * @param {SDSC.community.activity.MemberImageActivityItemOTO} activityItem
// 	 */
// 	updateActivityItem: function (activityItem) {
// 		this.callParent(arguments);
// 		var box = this.getPrevImageBox();
// 		if (activityItem && activityItem.memberImageId && box) {
// 			box.setImageId(activityItem.memberImageId);
// 		}
// 	}
// });