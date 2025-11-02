/**
 * User browseTab controller
 *
 * @author Adam Dressler
 * @since 27-11-2017
 */
Ext.define('PSAFS.view.admin.user.UserBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsUserBrowseTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.MandantUserInfoOTOModel',
		'PSAFS.modelGen.admin.NewUserITOModel',
		'PSAFS.modelGen.admin.UserBrowseViewOTOModel',
		'PSAFS.modelGen.admin.UserDetailOTOModel'
	],

	onBtnDetail: function () {
		this.showDetailDlg(BC.utils.BehaviorUtils.modes.view);
	},

	onBtnNew: function () {
		var dlg = this.getView().getNewUserDialog();
		dlg.getForm().reset();
		dlg.show();
	},

	onDelete: function () {
		var me = this,
			vm = this.getViewModel(),
			dlg = this.getView().getUserDetailDialog();

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT,
			function (choice) {
				if (choice === 'yes') {
					dlg.setLoading();

					BC.utils.RequestUtils
						.ajax({
							url: 'admin/deleteUser.json',
							params: { userId: me.getViewModel().get('selectedUserRecord.userId') },
							context: {
								mandantContext: vm.get('mandantContext')
							}
						})
						.then(function (result) {
							if (result.success) {
								me.onRefresh();
								dlg.hide();
							}
						}).always(dlg.setLoading.bind(dlg, false))
						.done();
				}
			}
		);
	},

	onSaveNewUser: function () {
		var me = this,
			vm = this.getViewModel(),
			dlg = this.getView().getNewUserDialog();

		dlg.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'admin/createUser.json',
				params: BC.utils.RecordUtils.getByTOMetadata(this.getViewModel().get('newUserRecord'), PSAFS.modelGen.admin.NewUserITOModel.metadata),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				if (result.success && result.data) {
					me.onRefresh();
					dlg.hide();
				}
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	onCancelNewUser: function () {
		var me = this;

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					me.getView().getNewUserDialog().hide();
				}
			}, {
				mandantContext: me.getViewModel().get('mandantContext')
			}
		);
	},

	onRender: function () {
		this.getViewModel().notify();
		this.onRefresh();
	},

	onRefresh: function () {
		var store = this.getViewModel().getStore('userGridStore');
		if (store) {
			store.reload();
		}
	},

	resolveDlgTitle: function (mode) {
		mode = mode || this.getView().getUserDetailDialog().getMode();
		this.getViewModel().set('modeTitle', ' - ' + BC.utils.BehaviorUtils.getModeLabel(mode));
	},

	showDetailDlg: function (mode) {
		var me = this,
			vm = this.getViewModel(),
			userId = vm.get('selectedUserRecord.userId') || vm.get('userDetailRecord.userId') || this.lastUserId,
			dlg = this.getView().getUserDetailDialog(),
			success = false,
			loadPoeugeotUserRoles = function () {
				vm.getStore('userRoleStorePeugeot').load({
					params: {
						mandant: 'CITROEN',
						userId: userId,
						enumName: 'BCnUserRole'
					}
				});
			},
			loadCitroenUserRoles = function () {
				vm.getStore('userRoleStoreCitroen').load({
					params: {
						mandant: 'PEUGEOT',
						userId: userId,
						enumName: 'BCnUserRole'
					}
				});
			},
			loadDsUserRoles = function () {
				vm.getStore('userRoleStoreDs').load({
					params: {
						mandant: 'DS',
						userId: userId,
						enumName: 'BCnUserRole'
					}
				});
			};

		Ext.suspendLayouts();
		vm.set('newsDialogMode', mode);
		vm.set('citroenDistrictGridHidden', true);
		vm.set('peugeotDistrictGridHidden', true);
		vm.set('dsDistrictGridHidden', true);
		vm.set('modeTitle', ' - ' + PSAFS.i18n.text.admin.user.btn.USERDETAIL);
		vm.getStore('districtGridStoreCitroen').removeAll();
		vm.getStore('districtGridStorePeugeot').removeAll();
		vm.getStore('districtGridStoreDs').removeAll();
		dlg.getForm().reset();

		dlg.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'admin/readUserDetail.json',
				params: { userId: userId },
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				/** @type {PSAFS.admin.UserDetailOTO} */
				var data = result.data;
				success = result.success;
				if (result.success && data) {
					vm.set('userDetailRecord', data);
					vm.set(PSAFS.modelGen.admin.UserDetailOTOModel.metadata.userDeletionPermissionLevel.name, data.userDeletionPermissionLevel);
					me.lastUserId = data.userId;

					var detailMetadata = PSAFS.modelGen.admin.UserDetailOTOModel.metadata,
						mandantMetadata = PSAFS.modelGen.admin.MandantUserInfoOTOModel.metadata,

						citroenDistricts = data.userSalesAreaList.filter(me.citroenFilter),
						peugeotDistricts = data.userSalesAreaList.filter(me.peugeotFilter),
						dsDistricts = data.userSalesAreaList.filter(me.dsFilter),

						peugeotSalesAreastring = peugeotDistricts.reduce(me.reduceSalesArea, ''),
						citroenSalesAreastring = citroenDistricts.reduce(me.reduceSalesArea, ''),
						dsSalesAreastring = dsDistricts.reduce(me.reduceSalesArea, '');

					vm.set(detailMetadata.userMergingPermissionLevel.name, data.userMergingPermissionLevel);
					vm.set(detailMetadata.userModificationPermissionLevel.name, data.userModificationPermissionLevel);

					data.mandantUserList.forEach(function (item) {
						var mandant = item.mandant.id.charAt(0);

						vm.set('userDetailRecord.' + mandantMetadata.customerNameAndNumber.name + mandant, item.customerNameAndNumber);
						vm.set('userDetailRecord.' + mandantMetadata.dealerNameAndNumber.name + mandant, item.dealerNameAndNumber);
						vm.set('userDetailRecord.' + mandantMetadata.ssoUserIdent.name + mandant, item.ssoUserIdent);
					});

					data.userRoleList.forEach(function (item) {
						var mandant = item.mandant.id.charAt(0);
						item.userRole.mandant = item.mandant.id;
						item.userRole.userRole = item.userRole.id;
						me.onRoleSelection(item.mandant.id.toLowerCase(), item.userRole, false);

						vm.set('userRole' + mandant, item.userRole);
						vm.set('userDetailRecord.userRole' + mandant, item.userRole);
					});

					vm.set('userDetailRecord.salesAreaC', citroenSalesAreastring);
					vm.set('userDetailRecord.salesAreaP', peugeotSalesAreastring);
					vm.set('userDetailRecord.salesAreaD', dsSalesAreastring);

					if (citroenDistricts.length) {
						vm.getStore('districtGridStoreCitroen').setData(citroenDistricts);
					}

					if (peugeotDistricts.length) {
						vm.getStore('districtGridStorePeugeot').setData(peugeotDistricts);
					}

					if (dsDistricts.length) {
						vm.getStore('districtGridStoreDs').setData(dsDistricts);
					}

					dlg.show();
				}
				dlg.setLoading(false);
				Ext.resumeLayouts();
			})
			.then(loadCitroenUserRoles)
			.then(loadPoeugeotUserRoles)
			.then(loadDsUserRoles)
			.always(function () {
				if (success) {
					dlg.show();
				}
			})
			.done();
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onUserGridStoreResponseData: function (store, data) {
		var metadata = PSAFS.modelGen.admin.UserBrowseViewOTOModel.metadata,
			/** @type {PSAFS.admin.UserBrowseViewOTO} */
			d = data.data;

		this.getViewModel().set(metadata.userCreationPermissionLevel.name, d.userCreationPermissionLevel);
	},

	onCancel: function (btn) {
		var mode = btn.up('psafsUserDetailDialog').getMode(),
			me = this;

		if (mode === BC.utils.BehaviorUtils.modes.edit) {
			BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
				function (choice) {
					if (choice === 'yes') {
						me.getViewModel().set('newsDialogMode', BC.utils.BehaviorUtils.modes.view);
						me.resolveDlgTitle();
						me.showDetailDlg(BC.utils.BehaviorUtils.modes.view);
					}
				}, {
					mandantContext: me.getViewModel().get('mandantContext')
				}
			);
		} else {
			btn.up('psafsUserDetailDialog').hide();
			this.onRefresh();
		}
	},

	onEdit: function () {
		var mode = BC.utils.BehaviorUtils.modes.edit;
		this.getViewModel().set('newsDialogMode', mode);
		this.resolveDlgTitle(mode);
	},

	getParams: function () {
		var vm = this.getViewModel(),
			citroenDistrictStore = vm.getStore('districtGridStoreCitroen'),
			peugeotDistrictStore = vm.getStore('districtGridStorePeugeot'),
			dsDistrictStore = vm.getStore('districtGridStoreDs'),
			params = {};

		params.changeTimestamp = vm.get('userDetailRecord.changeTimestamp');
		params.email = vm.get('userDetailRecord.email');
		params.phone = vm.get('userDetailRecord.phone');
		params.firstName = vm.get('userDetailRecord.firstName');
		params.lastName = vm.get('userDetailRecord.lastName');
		params.loginName = vm.get('userDetailRecord.loginName');
		params.userId = vm.get('userDetailRecord.userId');
		params.active = vm.get('userDetailRecord.isActive') || false;
		params.userRoleList = [];
		params.userSalesAreaList = [];

		var salesAreaMandatList = citroenDistrictStore.getSimpleDataArray().concat(peugeotDistrictStore.getSimpleDataArray(), dsDistrictStore.getSimpleDataArray());

		params.userSalesAreaList = salesAreaMandatList.map(function (record) {
			return {
				salesAreaId: record.salesArea.id,
				mandant: record.mandant.id
			}
		});

		var userRolePeugeot = vm.get('userDetailRecord.userRoleP');
		if (userRolePeugeot) {
			params.userRoleList.push({
				userRole: userRolePeugeot.get ? userRolePeugeot.get('id') : userRolePeugeot.id,
				mandant: 'PEUGEOT'
			});
		}

		var userRoleCitroen = vm.get('userDetailRecord.userRoleC');
		if (userRoleCitroen) {
			params.userRoleList.push({
				userRole: userRoleCitroen.get ? userRoleCitroen.get('id') : userRoleCitroen.id,
				mandant: 'CITROEN'
			});
		}

		var userRoleDs = vm.get('userDetailRecord.userRoleD');
		if (userRoleDs) {
			params.userRoleList.push({
				userRole: userRoleDs.get ? userRoleDs.get('id') : userRoleDs.id,
				mandant: 'DS'
			});
		}

		return BC.utils.RequestUtils.encodeRequestParams(params)
	},

	onSave: function () {
		var me = this,
			dlg = this.getView().getUserDetailDialog(),
			vm = this.getViewModel();

		dlg.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'admin/updateUser.json',
				params: me.getParams(),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				if (result.success) {
					vm.set('userDetailRecord', null);
					me.showDetailDlg(BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	onPasswordChange: function () {
		this.getView().getPasswordDialog().getForm().reset();
		this.getView().getPasswordDialog().show();
	},

	onSavePassword: function () {
		var me = this,
			dlg = this.getView().getPasswordDialog(),
			formValues = this.getView().getPasswordDialog().getForm().getValues();

		formValues.userId = this.getViewModel().get('userDetailRecord.userId');

		dlg.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'admin/updateUserPassword.json',
				params: formValues,
				context: {
					mandantContext: me.getViewModel().get('mandantContext')
				}
			})
			.then(function (result) {
				if (result.success) {
					dlg.hide();
					me.showDetailDlg(BC.utils.BehaviorUtils.modes.view);
				}
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	onCancelPassword: function () {
		var view = this.getView();

		view.getPasswordDialog().getForm().reset();
		view.getPasswordDialog().hide();
	},

	onPeugeotUserRoleSelectionChange: function (combo, newRecord) {
		if (newRecord && combo.isVisible(true) && this.getViewModel().get('newsDialogMode') !== BC.utils.BehaviorUtils.modes.view) {
			this.onRoleSelection('peugeot', newRecord);
			this.getViewModel().getStore('districtGridStorePeugeot').setData([]);
		}
	},

	onCitroenUserRoleSelectionChange: function (combo, newRecord) {
		if (newRecord && combo.isVisible(true) && this.getViewModel().get('newsDialogMode') !== BC.utils.BehaviorUtils.modes.view) {
			this.onRoleSelection('citroen', newRecord);
			this.getViewModel().getStore('districtGridStoreCitroen').setData([]);
		}
	},

	onDsUserRoleSelectionChange: function (combo, newRecord) {
		if (newRecord && combo.isVisible(true) && this.getViewModel().get('newsDialogMode') !== BC.utils.BehaviorUtils.modes.view) {
			this.onRoleSelection('ds', newRecord);
			this.getViewModel().getStore('districtGridStoreDs').setData([]);
		}
	},

	onRoleSelection: function (mandant, record) {
		var vm = this.getViewModel(),
			id = record.get ? record.get('id') : record.id || record;

		if (!record) {
			vm.set(mandant + 'DistrictGridHidden', true);
			return
		}

		if (id === PSAFS.EnumMetadata.system.UserRole.constants.KEY_ACCOUNT_MANAGER.name ||
			id === PSAFS.EnumMetadata.system.UserRole.constants.B2B_SMALL_FLEET.name) {
			vm.set(mandant + 'DistrictGridHidden', false);
		} else {
			vm.set(mandant + 'DistrictGridHidden', true);
		}
	},

	onNewPeugeotDistrict: function () {
		this.onNewDistrict('P')
	},

	onNewCitroenDistrict: function () {
		this.onNewDistrict('C')
	},

	onNewDsDistrict: function () {
		this.onNewDistrict('D')
	},

	onNewDistrict: function (mandant) {
		var vm = this.getViewModel(),
			role = this.getViewModel().get('userDetailRecord.userRole' + mandant),
			dlg = this.getView().getDistrictDialog(),
			store, mandantName;

		role = role.get ? role.get('id') : role.id || role;

		vm.set('userRole', role);
		if (mandant === 'C') {
			store = vm.getStore('districtGridStoreCitroen');
			mandantName = 'CITROEN';
		} else if (mandant === 'P') {
			store = vm.getStore('districtGridStorePeugeot');
			mandantName = 'PEUGEOT';
		} else {
			store = vm.getStore('districtGridStoreDs');
			mandantName = 'DS';
		}

		vm.set('mandant', mandantName);
		vm.set('userRole', role);

		var excludedSalesAreaIds = store.getSimpleDataArray().slice(0).map(function (salesArea) {
			return salesArea.salesArea.id
		});

		vm.set('excludedSalesAreaIds', excludedSalesAreaIds);
		vm.getStore('districtComboStore').load({
			params: {
				userRole: role,
				mandantContext: vm.get('mandantContext'),
				mandant: mandantName,
				excludedSalesAreaIds: excludedSalesAreaIds
			},
			callback: function () {
				dlg.getForm().reset();
				dlg.show();
			}
		});
	},

	onRemoveDistrictPeugeot: function () {
		var vm = this.getViewModel(),
			record = vm.get('districtSelectionPeugeot'),
			store = vm.getStore('districtGridStorePeugeot');

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (choice) {
			if (choice === 'yes') {
				store.remove(record);
				record.destroy();
				vm.set('districtSelectionPeugeot', null);
			}
		});
	},

	onRemoveDistrictCitroen: function () {
		var vm = this.getViewModel(),
			record = vm.get('districtSelectionCitroen'),
			store = vm.getStore('districtGridStoreCitroen');

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (choice) {
			if (choice === 'yes') {
				store.remove(record);
				record.destroy();
				vm.set('districtSelectionCitroen', null);
			}
		});
	},

	onRemoveDistrictDs: function () {
		var vm = this.getViewModel(),
			record = vm.get('districtSelectionDs'),
			store = vm.getStore('districtGridStoreDs');

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (choice) {
			if (choice === 'yes') {
				store.remove(record);
				record.destroy();
				vm.set('districtSelectionDs', null);
			}
		});
	},

	onCancelDistrict: function () {
		this.getView().getDistrictDialog().hide();
	},

	onAddDistrict: function () {
		var vm = this.getViewModel(),
			dlg = this.getView().getDistrictDialog(),
			selection = this.getViewModel().get('districtComboSelection'),
			mandantId = this.getViewModel().get('mandant'),
			mandant = {
				id: mandantId,
				text: mandantId
			},
			salesArea = selection.getData(),
			salesAretRecord = {
				mandant: mandant,
				salesArea: salesArea
			},
			store;

		if (mandantId === 'CITROEN') {
			store = vm.getStore('districtGridStoreCitroen');
		} else if (mandantId === 'PEUGEOT') {
			store = vm.getStore('districtGridStorePeugeot');
		} else {
			store = vm.getStore('districtGridStoreDs');
		}

		store.add(salesAretRecord);
		dlg.hide();
	},

	onMergeUsers: function () {
		var vm = this.getViewModel(),
			recordPeugeot = vm.get('userDetailRecord.userRoleP'),
			recordCitroen = vm.get('userDetailRecord.userRoleC'),
			recordDs = vm.get('userDetailRecord.userRoleD');

		vm.set('mergeSource', null);

		recordPeugeot = recordPeugeot || {};
		recordCitroen = recordCitroen || {};
		recordDs = recordDs || {};

		var userRolePeugeot = recordPeugeot.get ? recordPeugeot.get('text') : recordPeugeot.text,
			userRoleCitroen = recordCitroen.get ? recordCitroen.get('text') : recordCitroen.text,
			userRoleDs = recordDs.get ? recordDs.get('text') : recordDs.text;

		vm.set('userDetailRecord.userRolePeugeot', userRolePeugeot);
		vm.set('userDetailRecord.userRoleCitroen', userRoleCitroen);
		vm.set('userDetailRecord.userRoleDs', userRoleDs);

		this.getView().getUserMergeDialog().show();
	},

	citroenFilter: function (role) {
		return role.mandant.id === 'CITROEN'
	},

	peugeotFilter: function (role) {
		return role.mandant.id === 'PEUGEOT'
	},

	dsFilter: function (role) {
		return role.mandant.id === 'DS'
	},

	reduceSalesArea: function (prevVal, elem, index) {
		var delimiter = index === 0 ? '' : ', ';
		return prevVal + delimiter + elem.salesArea.text;
	},

	onUserSelect: function (combo, record) {
		if (!record) {
			return
		}

		var me = this,
			vm = this.getViewModel();

		BC.utils.RequestUtils
			.ajax({
				url: 'admin/readUserDetail.json',
				params: { userId: record.get('id') },
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				var data = result.data;
				if (result.success && data) {
					vm.set('sourceUserData', data);

					var peugeotUserRoleData = data.userRoleList.filter(me.peugeotFilter)[0] || {},
						citroenUserRoleData = data.userRoleList.filter(me.citroenFilter)[0] || {},
						dsUserRoleData = data.userRoleList.filter(me.dsFilter)[0] || {},

						peugeotMandantUserData = data.mandantUserList.filter(me.peugeotFilter)[0] || {},
						citroenMandantUserData = data.mandantUserList.filter(me.citroenFilter)[0] || {},
						dsMandantUserData = data.mandantUserList.filter(me.dsFilter)[0] || {},

						peugeotSalesAreaData = data.userSalesAreaList.filter(me.peugeotFilter),
						citroenSalesAreaData = data.userSalesAreaList.filter(me.citroenFilter),
						dsSalesAreaData = data.userSalesAreaList.filter(me.dsFilter),

						peugeotSalesAreastring = peugeotSalesAreaData.reduce(me.reduceSalesArea, ''),
						citroenSalesAreastring = citroenSalesAreaData.reduce(me.reduceSalesArea, ''),
						dsSalesAreastring = dsSalesAreaData.reduce(me.reduceSalesArea, '');

					if (peugeotUserRoleData.userRole) {
						vm.set('sourceUserData.userRoleP', peugeotUserRoleData.userRole.text);
					}

					if (citroenUserRoleData.userRole) {
						vm.set('sourceUserData.userRoleC', citroenUserRoleData.userRole.text);
					}

					if (dsUserRoleData.userRole) {
						vm.set('sourceUserData.userRoleD', dsUserRoleData.userRole.text);
					}

					vm.set('sourceUserData.dealerNameAndNumberP', peugeotMandantUserData.dealerNameAndNumber);
					vm.set('sourceUserData.dealerNameAndNumberC', citroenMandantUserData.dealerNameAndNumber);
					vm.set('sourceUserData.dealerNameAndNumberD', dsMandantUserData.dealerNameAndNumber);

					vm.set('sourceUserData.customerNameAndNumberP', peugeotMandantUserData.customerNameAndNumber);
					vm.set('sourceUserData.customerNameAndNumberC', citroenMandantUserData.customerNameAndNumber);
					vm.set('sourceUserData.customerNameAndNumberD', dsMandantUserData.customerNameAndNumber);

					vm.set('sourceUserData.salesAreaC', citroenSalesAreastring);
					vm.set('sourceUserData.salesAreaP', peugeotSalesAreastring);
					vm.set('sourceUserData.salesAreaD', dsSalesAreastring);

					vm.set('sourceUserData.ssoUserIdentP', peugeotMandantUserData.ssoUserIdent);
					vm.set('sourceUserData.ssoUserIdentC', citroenMandantUserData.ssoUserIdent);
					vm.set('sourceUserData.ssoUserIdentD', dsMandantUserData.ssoUserIdent);
				}
			})
			.done();
	},

	onSaveMergeUsers: function () {
		var me = this,
			vm = this.getViewModel(),
			dlg = this.getView().getUserMergeDialog();

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, PSAFS.i18n.text.admin.user.msg.MERGEUSERSCONFIRMATION, function (choice) {
			if (choice === 'yes') {
				dlg.setLoading(true);
				BC.utils.RequestUtils
					.ajax({
						url: 'admin/mergeUsers.json',
						params: {
							sourceUserId: vm.get('sourceUserData.userId'),
							targetUserId: vm.get('selectedUserRecord.userId')
						},
						context: {
							mandantContext: vm.get('mandantContext')
						}
					})
					.then(function (result) {
						if (result.success) {
							dlg.hide();
							me.showDetailDlg(BC.utils.BehaviorUtils.modes.view);
						}
					}).always(dlg.setLoading.bind(dlg, false))
					.done();
			}
		});
	},

	onCancelMergeUsers: function () {
		this.getViewModel().set('sourceUserData', null);
		this.getView().getUserMergeDialog().hide();
	}
});