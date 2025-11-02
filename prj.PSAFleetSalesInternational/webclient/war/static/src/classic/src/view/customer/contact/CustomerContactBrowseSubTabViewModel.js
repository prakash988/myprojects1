/**
 * CustomerContactBrowseTabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 15-12-2017
 */
Ext.define('PSAFS.view.customer.contact.CustomerContactBrowseSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerContactBrowseSubTabViewModel',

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
					mandantContext: '{mandantContext}',
					customerId: '{customerId}'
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
			const permission = get('contactsModificationPermissionLevel'),
				selectedRecord = get('selectedRecord');

			const behavior = BC.utils.BehaviorUtils.isEnabled(permission)
				? (selectedRecord)
					? BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.DISABLED
				: permission;

			return behavior || BC.utils.BehaviorUtils.behaviors.HIDDEN;
		}
	},

	data: {
		dialogRecord: null,
		gridConfigCode: PSAFS.EnumMetadata.grid.ContactGridViewType.constants.CUSTOMER_CONTACT.name,
		selectedRecord: null
	}
});