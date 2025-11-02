/**
 * UserAccountGroupList Widget ViewModel
 *
 * @author simon.kohout
 * @since 03.12.2019
 */
Ext.define('SDSC.community.widgets.admin.UserAccountGroupListWidgetViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscUserAccountGroupListWidgetViewModel',

	requires: [
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'BC.store.KeyValueStore',
		'SDSC.modelGen.admin.UserAccountGroupItemOTOModel',
		'SDSC.store.InfiniteStore'
	],


	stores: {
		userAccountGroupListStore: {
			type: 'InfiniteStore',
			model: 'SDSC.modelGen.admin.UserAccountGroupItemOTOModel',
			url: 'admin/readUserAccountGroupListBrowseView.json',
			proxy: {
				reader: {
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name,
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name
				}
			},
			listeners: {
				responsedata: 'onUserAccountGroupListResponseData'
			}
		},
		activeSalesmanStore: {
			type: 'bcKeyValueStore',
			url: 'admin/readUserAccountGroupCreationAvailableSalesmanList.json',
			proxy: {
				extraParams: {
					active: true,
				}
			}
		},
		inactiveSalesmanStore: {
			type: 'bcKeyValueStore',
			url: 'admin/readUserAccountGroupCreationAvailableSalesmanList.json',
			proxy: {
				extraParams: {
					active: false,
				}
			}
		}
	},

	data: {
		userAccountGroupListExportPermissionLevel: null,
		newUserGroup: null
	}
});