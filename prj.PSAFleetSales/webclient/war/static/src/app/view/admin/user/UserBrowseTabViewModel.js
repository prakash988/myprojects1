/**
 * User browse tab viewModel
 *
 * @author Adam Dressler
 * @since 27-11-2017
 */
Ext.define('PSAFS.view.admin.user.UserBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsUserBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.data.Store',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.admin.UserBrowseViewOTOModel',
		'PSAFS.modelGen.admin.UserDetailOTOModel',
		'PSAFS.modelGen.admin.UserItemOTOModel'
	],

	stores: {
		userGridStore: {
			type: 'bcGridStore',
			url: 'admin/readUserBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.admin.UserItemOTOModel',
			listeners: {
				responsedata: 'onUserGridStoreResponseData'
			},
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}',
					gridConfigCode: PSAFS.EnumMetadata.grid.ContactGridViewType.constants.DEFAULT.name
				},
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		},
		userRoleStoreCitroen: {
			type: 'bcKeyValueStore',
			url: 'admin/readUserRole.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					userId: BC.User.userId,
					mandant: 'CITROEN'
				}
			}
		},
		userRoleStorePeugeot: {
			type: 'bcKeyValueStore',
			url: 'admin/readUserRole.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					userId: BC.User.userId,
					mandant: 'PEUGEOT'
				}
			}
		},
		userRoleStoreDs: {
			type: 'bcKeyValueStore',
			url: 'admin/readUserRole.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					userId: BC.User.userId,
					mandant: 'DS'
				}
			}
		},
		districtGridStoreCitroen: {
			type: 'bcStore',
			proxy: 'memory'
		},
		districtGridStorePeugeot: {
			type: 'bcStore',
			proxy: 'memory'
		},
		districtGridStoreDs: {
			type: 'bcStore',
			proxy: 'memory'
		},
		districtComboStore: {
			type: 'bcKeyValueStore',
			url: 'admin/readAvailableSalesAreaList.json',
			proxy: {
				extraParams: {
					userRole: '{userRole}',
					mandantContext: '{mandantContext}',
					mandant: '{mandant}'
				}
			}
		},
		userListComboStore: {
			type: 'bcKeyValueStore',
			url: 'admin/readUsers.json',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}',
					userId: BC.User.userId
				}
			}
		}
	},

	data: {
		gridConfigCode: PSAFS.EnumMetadata.grid.ContactGridViewType.constants.ALL,
		readUserRoleParams: {},
		userRole: null,
		userRoleP: null,
		userRoleC: null,
		userRoleD: null,
		mandant: null,
		excludedSalesAreaIds: [],
		newsDialogMode: null,
		districtSelectionPeugeot: null,
		userId: null,
		mergeSource: null,
		userDetailRecord: null,
		newUserRecord: null
	},

	formulas: {
		deleteBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.admin.UserDetailOTOModel.metadata.userDeletionPermissionLevel.name
		),

		userCreateBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.admin.UserBrowseViewOTOModel.metadata.userCreationPermissionLevel.name
		),

		userDeletePermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.admin.UserDetailOTOModel.metadata.userDeletionPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		userMergePermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.admin.UserDetailOTOModel.metadata.userMergingPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		userModificationPermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.admin.UserDetailOTOModel.metadata.userModificationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		editButtonBehavior: {
			bind: {
				record: '{selectedUserRecord}'
			},
			get: function (data) {
				return {
					disabled: !Ext.isEmpty(data.record)
				}
			}
		},

		validLoginData: {
			bind: {
				cfrm: '{cfrm}',
				password: '{password}'
			},
			get: function (data) {
				return Ext.isEmpty(data.cfrm) || Ext.isEmpty(data.password);
			}
		},

		removePeugeotDistrictDisabled: {
			bind: {
				mode: '{newsDialogMode}',
				selection: '{districtSelectionPeugeot}'
			},
			get: function (data) {
				if (!data.selection) {
					return true;
				}

				return data.mode === 'view';
			}
		},

		removeCitroenDistrictDisabled: {
			bind: {
				mode: '{newsDialogMode}',
				selection: '{districtSelectionCitroen}'
			},
			get: function (data) {
				if (!data.selection) {
					return true;
				}

				return data.mode === 'view';
			}
		},

		removeDsDistrictDisabled: {
			bind: {
				mode: '{newsDialogMode}',
				selection: '{districtSelectionDs}'
			},
			get: function (data) {
				if (!data.selection) {
					return true;
				}

				return data.mode === 'view';
			}
		}
	}
});