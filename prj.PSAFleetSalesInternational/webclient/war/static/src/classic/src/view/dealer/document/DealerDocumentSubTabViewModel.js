/**
 *DealerDocumentSubTab ViewModel
 *
 * @author Sreeraj Rajappan
 * @since 11-12-2017
 */
Ext.define('PSAFS.view.dealer.document.DealerDocumentSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsDealerDocumentSubTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.dealer.DealerDocumentBrowseViewOTOModel',
		'PSAFS.modelGen.dealer.DealerDocumentItemOTOModel',
		'PSAFS.modelGen.resource.DataDocumentDetailOTOModel'
	],

	stores: {
		dealerDocumentBrowseStore: {
			type: 'bcGridStore',
			url: 'dealer/readDealerDocumentBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.dealer.DealerDocumentItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: {
					dealerId: '{dealerId}',
					mandantContext: '{mandantContext}'
				},
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		}
	},

	formulas: {
		documentCreationBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.dealer.DealerDocumentBrowseViewOTOModel.metadata.dataDocumentCreationPermissionLevel.name
		),

		documentDeletePermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.resource.DataDocumentDetailOTOModel.metadata.dataDocumentDeletionPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		documentModificationPermission: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.resource.DataDocumentDetailOTOModel.metadata.dataDocumentModificationPermissionLevel.name
		),

		fileDeleteBtnMB: function (get) {
			var val = get('fileUploadFieldValue');

			return Ext.isEmpty(val) ?
				BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll : BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		},

		fileUploadFieldWidth: {
			bind: {
				fileUploadFieldValue: '{fileUploadFieldValue}'
			},
			get: function (data) {
				return data.fileUploadFieldValue ? 447: '100%';
			}
		}
	},

	data: {
		dialogData: null,
		dealerDocumentId: null,
		selectedRecord: null,

		dialogMode: BC.utils.BehaviorUtils.modes.view,
		gridConfig: PSAFS.EnumMetadata.grid.DealerDocumentGridViewType.constants.DEFAULT.name,

		fileUploadFieldValue: null,
		documentName: null,
		documentId: null,
		documentOriginalName: null
	}
});