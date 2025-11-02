/**
 * Protocol Base Condition Browse Tab ViewModel
 *
 * @author Vivek.gn
 * @since 26-08-2020
 */
Ext.define('PSAFS.view.protocol.condition.ProtocolBaseConditionBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolBaseConditionBrowseTabViewModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionItemOTOModel'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'protocolBaseCondition/readProtocolBaseConditionBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionItemOTOModel',
			proxy: {
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			},
			listeners: {
				responsedata: 'onGridStoreResponseData'
			}
		}
	},

	data: {
		gridConfig: PSAFS.EnumMetadata.grid.ProtocolBaseConditionGridViewType.constants.DEFAULT.name,
		protocolBaseConditionListExportPermissionLevel: null,
		protocolBaseConditionCreationPermissionLevel: null,
		selectedBaseConditionRecord: null
	}
});