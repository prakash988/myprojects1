/**
 * ContactBrowseTabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 12-12-2017
 */
Ext.define('PSAFS.view.contact.ContactBrowseTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsContactBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.contact.ContactBrowseViewOTOModel',
		'PSAFS.modelGen.contact.ContactItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'contact/readContactBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.contact.ContactItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: {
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
		createBtnBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.contact.ContactBrowseViewOTOModel.metadata.contactCreationPermissionLevel.name
		),

		editBtnBehavior: {
			bind: {
				contactsModificationPermissionLevel: '{contactsModificationPermissionLevel}',
				selectedRecord: '{selectedRecord}'
			},
			get: function (data) {
				if (data.contactsModificationPermissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name){
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}

				if (data.contactsModificationPermissionLevel === BC.utils.BehaviorUtils.behaviors.DISABLED.name || !data.selectedRecord){
					return BC.utils.BehaviorUtils.behaviors.DISABLED
				}

				if (data.contactsModificationPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name && data.selectedRecord){
					return BC.utils.BehaviorUtils.behaviors.ENABLED
				}
			}
		}
	},

    data: {
		dialogRecord: null,
		selectedRecord: null,
		gridConfig: {
			gridConfigCode: PSAFS.EnumMetadata.grid.ContactGridViewType.constants.ALL.name
		}
	}
});