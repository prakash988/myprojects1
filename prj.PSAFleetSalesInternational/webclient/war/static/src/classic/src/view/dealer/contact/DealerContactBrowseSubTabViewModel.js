/**
 * DealerContactBrowseSubTabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 18-12-2017
 */
Ext.define('PSAFS.view.dealer.contact.DealerContactBrowseSubTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsDealerContactBrowseSubTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.store.KeyValueStore',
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
					mandantContext: '{mandantContext}',
					dealerId: '{dealerId}'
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

		editBtnBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.contact.ContactBrowseViewOTOModel.metadata.contactsModificationPermissionLevel.name
		),

		editButtonBehavior: function (get) {
			var editBtnBehavior = get('editBtnBehavior'),
			selectedRecord = get('selectedRecord');

			return Ext.isEmpty(selectedRecord) ? BC.utils.BehaviorUtils.behaviors.DISABLED : editBtnBehavior
		}
	},

	data: {
		dialogRecord: null,
		gridConfigCode: PSAFS.EnumMetadata.grid.ContactGridViewType.constants.DEALER_CONTACT.name
	}
});