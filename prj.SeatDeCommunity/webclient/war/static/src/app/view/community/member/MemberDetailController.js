/**
 * Member detail controller
 *
 * @author jan.milota
 * @since 24.11.2016
 */
Ext.define('SDSC.view.community.member.MemberDetailController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscMemberDetailController',

	uses: [
		'BC.EnumMetadata',
		'BC.utils.RequestUtils',
		'SDSC.modelGen.community.member.MemberDetailOTOModel',
		'SDSC.modelGen.community.member.MemberItemOTOModel'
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
				url: 'member/readMemberView.json',
				tContext: vm.get('tContext'),
				params: {
					memberId: vm.get('memberId')
				}
			})
			.then(function (result) {
				/** @type {SDSC.community.member.MemberViewOTO} */
				var data = result.data;
				if (result.success && data) {
					vm.set('memberData', data);
					vm.set('memberId', data.memberId);
					vm.notify();
					me.onContactListRefresh();
					me.onActivityRefresh();
					me.onMemberDetailRefresh(v);
				}
				else {
					v.setLoading(false);
				}
			})
			// .always(v.setLoading.bind(v, false))
			.done();
	},

	onContactListRefresh: function () {

		var vm = this.getViewModel(),
			/** @type {SDSC.community.member.MemberViewOTO} */
			data = vm.get('memberData');

		if (data.viewMemberContactListPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			vm.getStore('contactListStore').reload();
		}
	},

	onMemberDetailRefresh: function (cmp) {

		var vm = this.getViewModel(),
			/** @type {SDSC.community.member.MemberViewOTO} */
			data = vm.get('memberData');

		if (data.viewMemberDetailPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {

			cmp.setLoading();

			BC.utils.RequestUtils
				.ajax({
					url: 'member/readMemberDetail.json',
					tContext: vm.get('tContext'),
					params: {
						memberId: vm.get('memberId')
					}
				})
				.then(function (result) {
					if (result.success) {
						vm.set('hobbiesEditing', false);
						vm.set('signatureEditing', false);
						vm.set('emailNotificationTypeEditing', false);
						vm.set('imageFile', null);
						vm.set('imageCropData', null);
						vm.set('memberDetailData', result.data);
					}
				})
				.always(cmp.setLoading.bind(cmp, false))
				.done();
		}
		else {
			cmp.setLoading(false);
		}
	},

	onActivityRefresh: function () {

		var vm = this.getViewModel(),
			/** @type {SDSC.community.member.MemberViewOTO} */
			data = vm.get('memberData');

		if (data.viewMemberDetailPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			vm.getStore('activityStore').reload();
		}
	},

	onContactAccepted: function (member) {

		var me = this,
			vm = this.getViewModel(),
			v = this.getView(),
			mMemberItemOTOModel = SDSC.modelGen.community.member.MemberItemOTOModel.metadata;

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'member/acceptMemberContactRequest.json',
				tContext: vm.get('tContext'),
				params: {
					memberId: member.get(mMemberItemOTOModel.memberContactId.name),
					changeTimestamp: member.get(mMemberItemOTOModel.memberContactChangeTimestamp.name)
				}
			})
			.then(function (result) {
				if (result.success) {
					me.onRefresh();
				}
				else {
					v.setLoading(false);
				}
			}, v.setLoading.bind(v, false))
			.done();
	},

	onContactRefused: function (member) {

		var me = this,
			vm = this.getViewModel(),
			v = this.getView(),
			mMemberItemOTOModel = SDSC.modelGen.community.member.MemberItemOTOModel.metadata;

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'member/refuseMemberContactRequest.json',
				tContext: vm.get('tContext'),
				params: {
					memberId: member.get(mMemberItemOTOModel.memberContactId.name),
					changeTimestamp: member.get(mMemberItemOTOModel.memberContactChangeTimestamp.name)
				}
			})
			.then(function (result) {
				if (result.success) {
					me.onRefresh();
				}
				else {
					v.setLoading(false);
				}
			}, v.setLoading.bind(v, false))
			.done();
	},

	onImageSave: function () {

		var me = this,
			v = this.getView(),
			vm = this.getViewModel();

		v.setLoading();

		BC.utils.RequestUtils
			.uploadFile(
				vm.get('imageFile'),
				'image',
				'member/updateMemberImage.json',
				BC.utils.RequestUtils.encodeRequestParams({
					memberId: vm.get('memberId'),
					imageCropData: vm.get('imageCropData'),
					changeTimestamp: vm.get('memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.changeTimestamp.name)
				})
			)
			.then(function (result) {
				if (result.success) {
					me.onRefresh(v);
				}
				else {
					v.setLoading(false);
				}
			}, v.setLoading.bind(v, false))
			.done();
	},

	onImageModifyCancel: function () {
		var vm = this.getViewModel();
		vm.set('imageFile', null);
		vm.set('imageCropData', null);
	},

	onHobbiesEdit: function () {
		var vm = this.getViewModel();
		vm.set('newHobbiesText', vm.get('memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.hobbyDescription.name));
		vm.set('hobbiesEditing', true);
	},

	onHobbiesEditSave: function () {

		var me = this,
			vm = this.getViewModel(),
			v = this.getView();

		BC.utils.RequestUtils
			.ajax({
				url: 'member/updateMemberHobbies.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams({
					memberId: vm.get('memberId'),
					hobbyDescription: vm.get('newHobbiesText'),
					changeTimestamp: vm.get('memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.changeTimestamp.name)
				})
			})
			.then(function (result) {
				if (result.success) {
					me.onActivityRefresh();
					me.onMemberDetailRefresh(v);
				}
				else {
					v.setLoading(false);
				}
			}, v.setLoading.bind(v, false))
			.done();
	},

	onHobbiesEditCancel: function () {
		this.getViewModel().set('hobbiesEditing', false);
	},

	onSignatureEdit: function () {
		var vm = this.getViewModel();
		vm.set('newSignatureText', vm.get('memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.signature.name));
		vm.set('signatureEditing', true);
	},

	onSignatureEditSave: function () {

		var me = this,
			vm = this.getViewModel(),
			v = this.getView();

		BC.utils.RequestUtils
			.ajax({
				url: 'member/updateMemberSignature.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams({
					memberId: vm.get('memberId'),
					signature: vm.get('newSignatureText'),
					changeTimestamp: vm.get('memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.changeTimestamp.name)
				})
			})
			.then(function (result) {
				if (result.success) {
					me.onActivityRefresh();
					me.onMemberDetailRefresh(v);
				}
				else {
					v.setLoading(false);
				}
			}, v.setLoading.bind(v, false))
			.done();
	},

	onSignatureEditCancel: function () {
		this.getViewModel().set('signatureEditing', false);
	},

	onEmailNotificationTypeEdit: function () {
		var vm = this.getViewModel();
		vm.set('oldEmailNotificationType', vm.get('memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.emailNotificationType.name));
		vm.set('emailNotificationTypeEditing', true);
	},

	onEmailNotificationTypeEditSave: function () {

		var me = this,
			vm = this.getViewModel(),
			v = this.getView();

		BC.utils.RequestUtils
			.ajax({
				url: 'member/updateMemberEmailNotificationType.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams({
					memberId: vm.get('memberId'),
					emailNotificationType: vm.get('memberDetailData')[SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.emailNotificationType.name],
					changeTimestamp: vm.get('memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.changeTimestamp.name)
				})
			})
			.then(function (result) {
				if (result.success) {
					me.onActivityRefresh();
					me.onMemberDetailRefresh(v);
				}
				else {
					v.setLoading(false);
				}
			}, v.setLoading.bind(v, false))
			.done();
	},

	onEmailNotificationTypeEditCancel: function () {
		var vm = this.getViewModel();
		vm.set('memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.emailNotificationType.name, vm.get('oldEmailNotificationType'));
		vm.set('emailNotificationTypeEditing', false);
	},

	onSendContactRequest: function () {

		var me = this,
			vm = this.getViewModel(),
			v = this.getView();

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'member/sendMemberContactRequest.json',
				tContext: vm.get('tContext'),
				params: {
					memberId: vm.get('memberId'),
					changeTimestamp: vm.get('memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.changeTimestamp.name)
				}
			})
			.then(function (result) {
				if (result.success) {
					me.onRefresh();
				}
				else {
					v.setLoading(false);
				}
			}, v.setLoading.bind(v, false))
			.done();
	},

	onDeleteContact: function () {

		var me = this,
			vm = this.getViewModel(),
			v = this.getView();

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'member/deleteMemberContact.json',
				tContext: vm.get('tContext'),
				params: {
					memberId: vm.get('memberId'),
					changeTimestamp: vm.get('memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.changeTimestamp.name)
				}
			})
			.then(function (result) {
				if (result.success) {
					me.onRefresh();
				}
				else {
					v.setLoading(false);
				}
			}, v.setLoading.bind(v, false))
			.done();
	},

	onSendEmail: function () {
		location.href = 'mailto:' + this.getViewModel().get('memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.email.name);
	},

	onCropDialogShow: function (dlg) {
		dlg.center();
	},

	onImageCrop: function () {
		this.getView().getCropDialog().show();
	},

	onImageCropOk: function () {
		this.getView().getCropDialog().hide();
	}
});