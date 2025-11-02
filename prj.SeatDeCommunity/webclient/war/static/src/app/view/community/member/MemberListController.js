/**
 * Member list controller.
 *
 * @author jan.milota
 * @since 22.11.2016
 */
Ext.define('SDSC.view.community.member.MemberListController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscMemberListController',

	requires: [
		'SDSC.i18n'
	],

	uses: [
		'BC.EnumMetadata',
		'BC.utils.RequestUtils',
		'Ext.util.Base64'
	],

	onRefresh: function () {

		var me = this,
			v = me.getView(),
			vm = me.getViewModel();

		if (!v.rendered) {
			v.on({ render: me.onRefresh, scope: me, single: true });
			return;
		}

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'member/readMemberListView.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success && result.data) {
					vm.set('memberListData', result.data);
					me.onMemberListRefresh();
					me.onActivityRefresh();
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	onMemberBrowseResponseData: function (store, result) {
		/** @type {SDSC.community.member.MemberBrowseViewOTO} */
		var data = result.data;
		if (result.success && data) {
			this.getViewModel().set(
				'memberTableTitle',
				data.memberCountViewingPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name
					? SDSC.i18n.text.KEY37 + ' (' + Ext.String.format(SDSC.i18n.text.KEY68, data.totalCount, data.loggedInMemberCount) + ')'
					: SDSC.i18n.text.KEY37);
		}
	},

	onMemberListRefresh: function () {
		/** @type {SDSC.community.member.MemberListViewOTO} */
		var data = this.getViewModel().get('memberListData');
		if (data.viewMemberListPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			this.getViewModel().getStore('memberStore').reload();
		}
	},

	onActivityRefresh: function () {

		var vm = this.getViewModel(),
			/** @type {SDSC.community.member.MemberListViewOTO} */
			data = vm.get('memberListData');

		if (data.viewMemberActivityListPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			vm.getStore('activityStore').reload();
		}
	}
});
