/**
 * Customer Contract Employee Certificate Browse Tab ViewModel
 *
 * @author adam.dressler
 * @since 08.03.2018
 */
Ext.define('PSAFS.view.customerUser.certificate.CustomerContractEmployeeCertificateBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsCustomerContractEmployeeCertificateBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.customer.CustomerContractEmployeeCertificateItemOTOModel',
		'PSAFS.modelGen.customer.contract.CustomerContractEmployeeCertificateBrowseViewOTOModel'
	],

	data: {
		gridConfigCode: PSAFS.EnumMetadata.grid.CustomerContractEmployeeCertificateGridViewType.constants.DEFAULT.name,
		selectedCertificationRecord: null
	},

	formulas: {
		certificateCreationPermission: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.contract.CustomerContractEmployeeCertificateBrowseViewOTOModel.metadata.customerContractEmployeeCertificateListExportPermissionLevel.name
		)
	},

	stores: {
		carModelBonusListStore: {
			type: 'bcGridStore',
			url: 'customer/readCustomerContractEmployeeCertificateBrowse.json',
			model: 'PSAFS.modelGen.customer.CustomerContractEmployeeCertificateItemOTOModel',
			tContext: '{tContext}',
			listeners: {
				responsedata: 'onCarModelBonusListStoreResponseData'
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
	}
});