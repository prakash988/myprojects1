/**
 * Sub Sub Channel Browse Tab View Model
 *
 * @author bretislav.kindl
 * @since 09.05.2023
 */
Ext.define('PSAFS.view.protocol.subSubChannel.SubSubChannelBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsSubSubChannelBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.protocol.channel.SubSubChannelBrowseViewOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'subSubChannel/readSubSubChannelBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.protocol.channel.SubSubChannelBrowseViewOTOModel',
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

	formulas: {
		btnNewBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.protocol.channel.SubSubChannelBrowseViewOTOModel.metadata.subSubChannelCreationPermissionLevel.name
		)
	},

	data: {
		gridConfig: PSAFS.EnumMetadata.grid.SubSubChannelGridViewType.constants.DEFAULT.name,
		selectedRecord: null,
	}
});