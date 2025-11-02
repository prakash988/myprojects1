/**
 * Security Action View model
 *
 * @author ilja.meleskevic
 * @since 20/07/2023
 */
Ext.define('PSAFS.view.admin.securityAction.browse.SecurityActionBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsSecurityActionBrowseTabViewModel',
	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.EnumMetadata',
		'BC.data.GridStore',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'BC.store.KeyValueStore',
		'PSAFS.modelGen.system.SecurityActionItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'admin/securityAction/readSecurityActionBrowseView.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.system.SecurityActionItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: {
					applicationVersionId: '{applicationVersion.id}',
				},
				reader: {
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name,
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name
				}
			}
		},

		appVersionStore: {
			type: 'bcKeyValueStore',
			url: 'admin/securityAction/readAvailableApplicationVersionList.json',
			tContext: '{tContext}'
		},
	},

	data: {
		selectedRecord: null,
		applicationVersion: { id: null },
		securityActionCreationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		gridConfig: PSAFS.EnumMetadata.grid.SecurityActionGridViewType.constants.DEFAULT.name,
	}
});