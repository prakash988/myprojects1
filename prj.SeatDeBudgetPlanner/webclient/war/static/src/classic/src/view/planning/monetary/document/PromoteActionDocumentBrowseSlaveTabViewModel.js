/**
 * PromoteAction Documnent
 *
 * @author priyanka.khatawate
 * @since 03-08-2019
 */
Ext.define('SDBP.view.planning.monetary.document.PromoteActionDocumentBrowseSlaveTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpPromoteActionDocumentBrowseSlaveTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.GridStore',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'SDBP.EnumMetadata',
		'SDBP.modelGen.planning.monetary.action.PromoteActionDocumentItemOTOModel',
		'SDBP.modelGen.planning.monetary.action.document.PromoteActionDocumentDetailOTOModel',
	],
	stores: {
		promoteActionDocumentBrowseStore: {
			type: 'bcGridStore',
			url: 'promoteAction/readPromoteActionDocumentBrowse.json',
			tContext: '{tContext}',
			model: 'SDBP.modelGen.planning.monetary.action.PromoteActionDocumentItemOTOModel',
			proxy: {
				extraParams: {
					promoteActionId: '{promoteActionId}'
				}
			}
		},
		promoteActionVersionStore:{
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'promoteAction/getAvailablePromoteActionVersionList.json',
			proxy: {
				extraParams: {
					promoteActionId: '{promoteActionId}'
				}
			}
		}
	},

	formulas: {

		documentDeletePermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDBP.modelGen.planning.monetary.action.document.PromoteActionDocumentDetailOTOModel.metadata.dataDocumentDeletionPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		documentModificationPermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDBP.modelGen.planning.monetary.action.document.PromoteActionDocumentDetailOTOModel.metadata.dataDocumentModificationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		)
	},

	data: {
		dialogMode: undefined,
		promoteActionId: undefined,
		selectedRecord: undefined,
		gridConfig: SDBP.EnumMetadata.grid.PromoteActionDocumentGridViewType.constants.DEFAULT.name,
		documentDescription: undefined,
		document: undefined,
		documentOriginalName: undefined,
		dataDocumentId: undefined,
		changeTimestamp: undefined,
		promoteActionVersionId: undefined
	}
});