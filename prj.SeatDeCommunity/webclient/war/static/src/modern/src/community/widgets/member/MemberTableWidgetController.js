/**
 * MemberTable Widget Controller
 *
 * @author adam.dressler
 * @since 03.12.2018
 */
Ext.define('SDSC.community.widgets.member.MemberTableWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscMemberTableWidgetController',

	requires: [
		'BC.utils.RequestUtils',
		'SDSC.modelGen.community.member.MemberItemOTOModel'
	],


	uses: [
		'BC.utils.BehaviorUtils',
		'SDSC.i18n'
	],

	onMemberBrowseResponseData: function (store, result) {
		/** @type {SDSC.community.member.MemberBrowseViewOTO} */
		var data = result.data;

		if (result.success && data) {
			if (this.getView().getWidgetType() === SDSC.EnumMetadata.view.WidgetType.constants.MEMBER_LIST.name) {
				var title = BC.utils.BehaviorUtils.isEnabled(data.memberCountViewingPermissionLevel)
					? this.getWidgetTitle(this.getView().getWidgetType()) + ' (' + Ext.String.format(SDSC.i18n.text.KEY68, data.totalCount, data.loggedInMemberCount) + ')'
					: this.getWidgetTitle(this.getView().getWidgetType());

				this.getView().setTitle(title);
			}

			//hide "MEMBER_PENDING_CONTACT_LIST" widget when there are no data
			if (this.getView().getWidgetType() === SDSC.EnumMetadata.view.WidgetType.constants.MEMBER_PENDING_CONTACT_LIST.name) {
				this.lookupReference('noPendingContactMsg').setHidden(!Ext.isEmpty(data));
			}
		}
	},

	/**
	 *
	 * @param {String} newWidgetType
	 * @return {String}
	 */
	getWidgetTitle: function (newWidgetType) {
		var title;
		switch (newWidgetType) {
			case SDSC.EnumMetadata.view.WidgetType.constants.MEMBER_CONTACT_LIST.name:
				title = SDSC.i18n.text.KONTAKTE;
				break;
			case SDSC.EnumMetadata.view.WidgetType.constants.MEMBER_LIST.name:
				title = SDSC.i18n.text.KEY75;
				break;
			case SDSC.EnumMetadata.view.WidgetType.constants.MEMBER_SEARCH_RESULT.name:
				title = SDSC.i18n.text.SUCHERGEBNISSE_MITGLIEDER;
				break;
			case SDSC.EnumMetadata.view.WidgetType.constants.LOGGED_IN_MEMBER_LIST.name:
				title = SDSC.i18n.text.AKTUELL_ANGEMELDET;
				break;
			case SDSC.EnumMetadata.view.WidgetType.constants.NEW_MEMBER_LIST.name:
				title = SDSC.i18n.text.NEU_DABEI;
				break;
			case SDSC.EnumMetadata.view.WidgetType.constants.MEMBER_PENDING_CONTACT_LIST.name:
				title = SDSC.i18n.text.KONTAKTANFRAGEN;
				break;
			default:
				title = '-- Member table --';
		}
		return title;
	},

	contactRefused: function (member) {
		var me = this,
			vm = this.getViewModel(),
			v = this.getView(),
			mMemberItemOTOModel = SDSC.modelGen.community.member.MemberItemOTOModel.metadata;

		// v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'member/refuseMemberContactRequest.json',
				tContext: vm.get('tContext'),
				params: {
					memberId: member.memberContactId,
					changeTimestamp: member.memberContactChangeTimestamp
				}
			})
			.then(function (result) {
				if (result.success) {
					// me.onRefresh();
					v.updateWidgetStore()
				} else {
					// v.setLoading(false);
				}
			})
			.done();
	},

	contactAccepted: function (member) {
		var me = this,
			vm = this.getViewModel(),
			v = this.getView(),
			mMemberItemOTOModel = SDSC.modelGen.community.member.MemberItemOTOModel.metadata;

		// v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'member/acceptMemberContactRequest.json',
				tContext: vm.get('tContext'),
				params: {
					memberId: member.memberContactId,
					changeTimestamp: member.memberContactChangeTimestamp
				}
			})
			.then(function (result) {
				if (result.success) {
					// me.onRefresh();
					v.updateWidgetStore();
				} else {
					// v.setLoading(false);
				}
			})
			.done();
	}
});
