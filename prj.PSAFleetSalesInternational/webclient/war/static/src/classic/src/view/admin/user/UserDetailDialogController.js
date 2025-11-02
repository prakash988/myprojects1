/**
 * User Detail Dialog Controller
 *
 * @author bretislav.kindl
 * @since 07.09.2020
 */
Ext.define('PSAFS.view.admin.user.UserDetailDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsUserDetailDialogController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.RequestUtils',
	],

	onRefresh: function () {
		const me = this,
			vm = this.getViewModel(),
			mode = this.getView().getMode() || vm.get('newsDialogMode');
		me.resolveDlgTitle(mode);
		this.loadUser(vm.get('userId'));
	},

	/** Function that loads and shows UserDetailDialog
	 * @param userId {PSAFS.admin.UserDetailOTO}
	 * @param mode {Object} modes
	 */
	showUserDetail: function (userId, mode) {
		const me = this,
			vm = me.getViewModel(),
			dlg = me.getView();
		vm.set('newsDialogMode', mode);
		vm.set('userId', userId);
		dlg.show();
		me.onRefresh();
	},

	loadUser: function (userId) {
		const me = this,
			v = me.getView(),
			vm = this.getViewModel(),
			dlg = this.getView();

		dlg.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'admin/readUserDetail.json',
				params: {
					userId: userId,
					tContext: vm.get('tContext')
				}
			})
			.then(function (result) {
				if (result.success) {
					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						vm.set('userDetailRecord', result.data);
						v.appendUserRoleSection(result.data);
					})
				}
			}).always(function () {
			dlg.setLoading(false)
		}).done();
	},

	resolveDlgTitle: function (mode) {
		mode = mode || this.getView().getMode();
		this.getViewModel().set('modeTitle', ' - ' + BC.utils.BehaviorUtils.getModeLabel(mode));
	},

	onCancel: function () {
		const me = this,
			mode = me.getView().getMode(),
			v = me.getView();

		if (mode === BC.utils.BehaviorUtils.modes.edit) {
			BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
				function (choice) {
					if (choice === 'yes') {
						me.getViewModel().set('newsDialogMode', BC.utils.BehaviorUtils.modes.view);
						v.getComponent('userDetailRecordSection').getComponent('userRoleSection').removeAll();
						me.onRefresh();
					}
				}
			);
		} else {
			me.getView().hide();
			me.getView().up('psafsUserBrowseTab').getController().onRefresh();
		}
	},

	onEdit: function () {
		this.getViewModel().set('newsDialogMode', BC.utils.BehaviorUtils.modes.edit);
		this.resolveDlgTitle(BC.utils.BehaviorUtils.modes.edit);
	},

	/**
	 * @returns {PSAFS.admin.ChangedUserITO}
	 */
	createChangedUserITO: function () {
		const me = this,
			vm = me.getViewModel(),
			userRecord = vm.get('userDetailRecord'),
			lightUserRoleList = [];

		for (let i = 0; i < userRecord.userRoleList.length; i++) {
			let lightKamDistrictList = [];
			for (let y = 0; y < userRecord.userRoleList[i].kamDistrictList.length; y++) {
				lightKamDistrictList.push(BC.utils.RecordUtils.idOf(userRecord.userRoleList[i].kamDistrictList[y]));
			}
			let lightSalesAreaList = [];
			for (let z = 0; z < userRecord.userRoleList[i].userSalesAreaList.length; z++) {
				let lightSalesAreaIdList = [];
				for (let a = 0; a < userRecord.userRoleList[i].userSalesAreaList[z].salesAreaList.length; a++) {
					lightSalesAreaIdList.push(BC.utils.RecordUtils.idOf(userRecord.userRoleList[i].userSalesAreaList[z].salesAreaList[a]))
				}

				lightSalesAreaList.push({
					mandantId: userRecord.userRoleList[i].userSalesAreaList[z].mandantId,
					lkam: userRecord.userRoleList[i].userSalesAreaList[z].lkam,
					salesAreaIdList: lightSalesAreaIdList
				})
			}

			const newUserRole = {
				userRoleId: userRecord.userRoleList[i].userRoleId,
				confidentialDataAccessible: userRecord.userRoleList[i].confidentialDataAccessible,
				kamDistrictIdList: lightKamDistrictList,
				salesAreaList: lightSalesAreaList
			}

			lightUserRoleList.push(newUserRole);
		}

		return {
			userId: userRecord.userId,
			email: userRecord.email,
			phone: userRecord.phone,
			changeTimestamp: userRecord.changeTimestamp,
			userRoleList: lightUserRoleList
		};
	},

	onSave: function () {
		const me = this,
			dlg = this.getView(),
			params = me.createChangedUserITO();

		dlg.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'admin/modifyUserDetail.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				if (result.success) {
					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						me.getViewModel().set('newsDialogMode', BC.utils.BehaviorUtils.modes.view);
						me.resolveDlgTitle(BC.utils.BehaviorUtils.modes.edit);
						me.onRefresh();
					})
				}
			}).always(function () {
			dlg.setLoading(false)
		})
			.done();
	},

	onClose: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		vm.set('userDetailRecord', null);
		v.getComponent('userDetailRecordSection').getComponent('userRoleSection').removeAll();
		v.hide();
		v.up('bcTab').getController().onRefresh();
	}

});