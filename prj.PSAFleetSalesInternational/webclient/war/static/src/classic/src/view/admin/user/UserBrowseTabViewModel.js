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
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.admin.UserItemOTOModel'
	],

	stores: {
		userGridStore: {
			type: 'bcGridStore',
			url: 'admin/readUserBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.admin.UserItemOTOModel',
			proxy: {
				extraParams: {
					gridConfigCode: PSAFS.EnumMetadata.grid.ContactGridViewType.constants.DEFAULT.name
				},
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		}
	},

	data: {
		gridConfigCode: PSAFS.EnumMetadata.grid.ContactGridViewType.constants.ALL,
		readUserRoleParams: {},
		selectedUserRecord: null
	},

	formulas: {
		editButtonBehavior: {
			bind: {
				record: '{selectedUserRecord}'
			},
			get: function (data) {
				return {
					disabled: !Ext.isEmpty(data.record)
				}
			}
		}
	}
});