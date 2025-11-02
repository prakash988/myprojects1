/**
 * Benutzer browse tab viewModel
 *
 * @author Vladislav Kostka
 * @since 14.01.2019
 */
Ext.define('HDSM.view.admin.benutzer.BenutzerBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmBenutzerBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.GridStore',
		'BC.data.LocalGridStore',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'BC.EnumMetadata',
		'HDSM.EnumMetadata',
		'BC.store.KeyValueStore',
		'HDSM.modelGen.admin.BenutzerBrowseViewItemOTOModel',
		'HDSM.modelGen.admin.BenutzerRolleOTOModel',
		'HDSM.modelGen.admin.DistriktOTOModel',
		'HDSM.modelGen.admin.RegionOTOModel'
	],

	stores: {
		benutzerGridStore: {
			type: 'bcGridStore',
			url: 'admin/readBenutzerBrowse.json',
			tContext: '{tContext}',
			model: 'HDSM.modelGen.admin.BenutzerBrowseViewItemOTOModel',
			listeners: {
				responsedata: 'onBenutzerGridStoreResponseData'
			},
			proxy: {
				extraParams: {
					gridConfigCode: HDSM.EnumMetadata.grid.BenutzerGridViewType.constants.DEFAULT.name
				},
				reader: {
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name,
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name
				}
			}
		},

		dealersStore: {
			type: 'bcKeyValueStore',
			addEmptyValue: true,
			tContext: '{tContext}',
			url: 'admin/readBenutzerBrowseDealers.json'
		},

		rollenGridStore: {
			type: 'bcLocalGridStore',
			batchUpdateMode: 'complete',
			model: 'HDSM.modelGen.admin.BenutzerRolleOTOModel'
		},
		distrikteGridStore: {
			type: 'bcLocalGridStore',
			batchUpdateMode: 'complete',
			model: 'HDSM.modelGen.admin.DistriktOTOModel'
		},
		regionenGridStore: {
			type: 'bcLocalGridStore',
			batchUpdateMode: 'complete',
			model: 'HDSM.modelGen.admin.RegionOTOModel'
		},
	},

	data: {
		gridConfigCode: HDSM.EnumMetadata.grid.BenutzerGridViewType.constants.DEFAULT,
		benutzerRolle: null,
		newsDialogMode: null,
		idBenutzer: null,
		benutzerDetailRecord: null,
		benutzerModificationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN,
	},

	formulas: {
		editButtonBehavior: {
			bind: {
				record: '{selectedBenutzerRecord}'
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
		}
	}
});