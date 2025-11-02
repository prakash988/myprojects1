/**
 *
 * @author adam.dressler
 * @since 28.11.2018
 */
Ext.define('SDSC.community.view.MemberListViewController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscMemberListViewController',

	// move to common controller. Do callParent() and then viewSpecific stuff()
	onActivate: function () {
		var me = this,
			v = me.getView();

		if (!v.getIsActivated()) {
			v.fireEvent('layoutReconfigure');
			v.setIsActivated(true);
		}
	}
});