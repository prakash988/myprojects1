/**
 *
 * @author adam.dressler
 * @since 04.12.2018
 */
Ext.define('SDSC.community.widgets.member.MemberDetailWidgetViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscMemberDetailWidgetViewModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.Store',
		'SDSC.model.community.member.MemberInfoModel',
		'SDSC.modelGen.community.member.MemberDetailOTOModel',
		'SDSC.modelGen.community.member.MemberViewOTOModel',
		'SDSC.store.community.activity.ActivityStore'
	],

	uses: [
		'BC.EnumMetadata',
		'BC.utils.BehaviorUtils'
	],

	stores: {
		contactListStore: {
			type: 'bcStore',
			model: 'SDSC.model.community.member.MemberInfoModel',
			url: 'member/readMemberBrowseView.json',
			tContext: '{tContext}',
			proxy: {
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		},

		activityStore: {
			type: 'sdscActivityStore',
			tContext: '{tContext}'
		}
	},

	/**
	 * @private
	 */
	getBehavior: function (pl, supplement) {
		var b = Ext.clone(BC.utils.BehaviorUtils.behaviors[pl]);
		b.visible &= !supplement;
		b.disabled = b.disabled || !b.visible;
		return b;
	},

	formulas: {

		contactListExtraParams: {
			bind: '{memberId}',
			get: function (memberId) {
				return {
					memberId: memberId
				};
			}
		},

		contactTableWidgetHidden: {
			bind: '{memberData.' + SDSC.modelGen.community.member.MemberViewOTOModel.metadata.viewMemberContactListPermissionLevel.name + '}',
			get: function (value) {
				return value === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
			}
		},

		memberDetailHidden: {
			bind: '{memberData.' + SDSC.modelGen.community.member.MemberViewOTOModel.metadata.viewMemberDetailPermissionLevel.name + '}',
			get: function (value) {
				return value === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
			}
		},

		memberActivityListHidden: {
			bind: '{memberData.' + SDSC.modelGen.community.member.MemberViewOTOModel.metadata.viewMemberActivityListPermissionLevel.name + '}',
			get: function (value) {
				return value === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
			}
		},

		memberImageEditHidden: {
			bind: '{memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.memberImageModificationPermissionLevel.name + '}',
			get: function (value) {
				return value === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
			}
		},

		memberImageEditButtonBehavior: {
			bind: {
				pl: '{memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.memberImageModificationPermissionLevel.name + '}',
				imageCropData: '{imageCropData}'
			},
			get: function (data) {
				return this.getBehavior(data.pl, data.imageCropData);
			}
		},

		memberHobbiesEditButtonBehavior: {
			bind: {
				pl: '{memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.memberHobbyDescriptionModificationPermissionLevel.name + '}',
				hobbiesEditing: '{hobbiesEditing}'
			},
			get: function (data) {
				return this.getBehavior(data.pl, data.hobbiesEditing);
			}
		},

		memberSignatureEditButtonBehavior: {
			bind: {
				pl: '{memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.memberSignatureModificationPermissionLevel.name + '}',
				signatureEditing: '{signatureEditing}'
			},
			get: function (data) {
				return this.getBehavior(data.pl, data.signatureEditing);
			}
		},

		memberSignatureHidden: {
			bind: '{memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.viewSignaturePermissionLevel.name + '}',
			get: function (pl) {
				return pl === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
			}
		},

		memberSignatureBehavior: {
			bind: {
				pl: '{memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.viewSignaturePermissionLevel.name + '}',
				signatureEditing: '{signatureEditing}'
			},
			get: function (data) {
				return this.getBehavior(data.pl, data.signatureEditing);
			}
		},

		memberEmailNotificationTypeEditButtonBehavior: {
			bind: {
				pl: '{memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.memberEmailNotificationTypeModificationPermissionLevel.name + '}',
				emailNotificationTypeEditing: '{emailNotificationTypeEditing}'
			},
			get: function (data) {
				return this.getBehavior(data.pl, data.emailNotificationTypeEditing);
			}
		},

		memberEmailNotificationTypeHidden: {
			bind: '{memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.viewEmailNotificationTypePermissionLevel.name + '}',
			get: function (pl) {
				return pl === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
			}
		},

		memberEmailNotificationTypeBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			'memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.viewEmailNotificationTypePermissionLevel.name
		),

		contactRequestButtonBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			'memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.memberContactRequestSendingPermissionLevel.name
		),

		contactDeleteButtonBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			'memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.memberContactDeletionPermissionLevel.name
		),

		sendEmailButtonBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			'memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.memberEmailSendingPermissionLevel.name
		)
	},

	data: {
		memberId: null,
		memberData: null,
		memberDetailData: null,

		imageFile: null,
		imageCropData: null,

		hobbiesEditing: false,
		newHobbiesText: null,

		signatureEditing: false,
		newSignatureText: null,

		emailNotificationTypeEditing: false,
		oldEmailNotificationType: null
	}
});